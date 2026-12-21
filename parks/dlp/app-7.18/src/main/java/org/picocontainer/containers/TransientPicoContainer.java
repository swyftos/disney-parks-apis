package org.picocontainer.containers;

import org.picocontainer.ComponentFactory;
import org.picocontainer.DefaultPicoContainer;
import org.picocontainer.PicoContainer;
import org.picocontainer.behaviors.Caching;
import org.picocontainer.injectors.ConstructorInjection;
import org.picocontainer.lifecycle.NullLifecycleStrategy;
import org.picocontainer.monitors.NullComponentMonitor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class TransientPicoContainer extends DefaultPicoContainer {
    public TransientPicoContainer() {
        super(new Caching().wrap(new ConstructorInjection()), new NullLifecycleStrategy(), null, new NullComponentMonitor());
    }

    public TransientPicoContainer(PicoContainer picoContainer) {
        super(new Caching().wrap(new ConstructorInjection()), new NullLifecycleStrategy(), picoContainer, new NullComponentMonitor());
    }

    public TransientPicoContainer(ComponentFactory componentFactory, PicoContainer picoContainer) {
        super(componentFactory, new NullLifecycleStrategy(), picoContainer, new NullComponentMonitor());
    }
}
