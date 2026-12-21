package org.picocontainer;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface PicoContainer {
    void accept(PicoVisitor picoVisitor);

    <T> T getComponent(Class<T> cls);

    <T> T getComponent(Class<T> cls, Class<? extends Annotation> cls2);

    Object getComponent(Object obj);

    Object getComponent(Object obj, Type type);

    <T> ComponentAdapter<T> getComponentAdapter(Class<T> cls, Class<? extends Annotation> cls2);

    <T> ComponentAdapter<T> getComponentAdapter(Class<T> cls, NameBinding nameBinding);

    ComponentAdapter<?> getComponentAdapter(Object obj);

    Collection<ComponentAdapter<?>> getComponentAdapters();

    <T> List<ComponentAdapter<T>> getComponentAdapters(Class<T> cls);

    <T> List<ComponentAdapter<T>> getComponentAdapters(Class<T> cls, Class<? extends Annotation> cls2);

    List<Object> getComponents();

    <T> List<T> getComponents(Class<T> cls);

    PicoContainer getParent();
}
