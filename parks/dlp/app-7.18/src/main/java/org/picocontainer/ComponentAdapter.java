package org.picocontainer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface ComponentAdapter<T> {

    public static class NOTHING {
    }

    void accept(PicoVisitor picoVisitor);

    <U extends ComponentAdapter> U findAdapterOfType(Class<U> cls);

    Class<? extends T> getComponentImplementation();

    T getComponentInstance(PicoContainer picoContainer) throws PicoCompositionException;

    T getComponentInstance(PicoContainer picoContainer, Type type) throws PicoCompositionException;

    Object getComponentKey();

    ComponentAdapter<T> getDelegate();

    String getDescriptor();

    void verify(PicoContainer picoContainer) throws PicoCompositionException;
}
