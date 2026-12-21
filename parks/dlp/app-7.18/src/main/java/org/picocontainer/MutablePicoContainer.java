package org.picocontainer;

import java.util.Properties;
import org.picocontainer.lifecycle.LifecycleState;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface MutablePicoContainer extends PicoContainer, Startable, Disposable {
    MutablePicoContainer addAdapter(ComponentAdapter<?> componentAdapter);

    MutablePicoContainer addChildContainer(PicoContainer picoContainer);

    MutablePicoContainer addComponent(Object obj);

    MutablePicoContainer addComponent(Object obj, Object obj2, Parameter... parameterArr);

    MutablePicoContainer addConfig(String str, Object obj);

    MutablePicoContainer as(Properties... propertiesArr);

    MutablePicoContainer change(Properties... propertiesArr);

    LifecycleState getLifecycleState();

    String getName();

    MutablePicoContainer makeChildContainer();

    boolean removeChildContainer(PicoContainer picoContainer);

    <T> ComponentAdapter<T> removeComponent(Object obj);

    <T> ComponentAdapter<T> removeComponentByInstance(T t);

    void setLifecycleState(LifecycleState lifecycleState);

    void setName(String str);
}
