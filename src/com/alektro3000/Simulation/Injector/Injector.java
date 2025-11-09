package com.alektro3000.Simulation.Injector;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.IdentityHashMap;

public class Injector {
    IdentityHashMap<Class<?>, Object> classes = new IdentityHashMap<>();
    public <T> T initObject(T input) throws IllegalAccessException {
        Class<?> cls = input.getClass();
        while (cls != null) {
            for (Field x : cls.getDeclaredFields()) {
                if (x.isAnnotationPresent(Inject.class)) {
                    x.setAccessible(true);
                    x.set(
                            input,
                            findObjectToInject(x.getType()));


                }
            }
            cls = cls.getSuperclass();
        }
        return input;
    }

    public <T> T findObjectToInject(Class<? extends T> cls) {
        return (T) classes.get(cls);
    }
    public void registerInjection(Class<?> cls, Object object)
    {
        if(!cls.isAssignableFrom(object.getClass()))
            throw new IllegalArgumentException();
        classes.put(cls, object);
    }
    public <T> T buildObject(Class<? extends T> cls) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException, InstantiationException {
        return initObject(cls.getDeclaredConstructor().newInstance());
    }

    public static Injector instance() {
        return injector;
    }
    private static final Injector injector = new Injector();
}
