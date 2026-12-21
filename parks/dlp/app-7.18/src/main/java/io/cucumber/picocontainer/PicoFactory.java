package io.cucumber.picocontainer;

import cucumber.runtime.Utils;
import io.cucumber.core.backend.ObjectFactory;
import java.lang.reflect.Constructor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.apiguardian.api.API;
import org.picocontainer.MutablePicoContainer;
import org.picocontainer.PicoBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@API(status = API.Status.STABLE)
public final class PicoFactory implements ObjectFactory {
    private final Set classes = new HashSet();
    private MutablePicoContainer pico;

    @Override // io.cucumber.core.backend.ObjectFactory
    public void start() {
        this.pico = new PicoBuilder().withCaching().withLifecycle().build();
        Iterator it = this.classes.iterator();
        while (it.hasNext()) {
            this.pico.addComponent((Class) it.next());
        }
        this.pico.start();
    }

    @Override // io.cucumber.core.backend.ObjectFactory
    public void stop() {
        this.pico.stop();
        this.pico.dispose();
    }

    @Override // io.cucumber.core.backend.ObjectFactory
    public boolean addClass(Class<?> cls) {
        if (!Utils.isInstantiable(cls) || !this.classes.add(cls)) {
            return true;
        }
        addConstructorDependencies(cls);
        return true;
    }

    @Override // io.cucumber.core.backend.ObjectFactory
    public <T> T getInstance(Class<T> cls) {
        return (T) this.pico.getComponent(cls);
    }

    private void addConstructorDependencies(Class cls) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            for (Class<?> cls2 : constructor.getParameterTypes()) {
                addClass(cls2);
            }
        }
    }
}
