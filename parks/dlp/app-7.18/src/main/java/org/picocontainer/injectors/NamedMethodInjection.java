package org.picocontainer.injectors;

import java.util.Properties;
import org.picocontainer.ComponentAdapter;
import org.picocontainer.ComponentMonitor;
import org.picocontainer.LifecycleStrategy;
import org.picocontainer.Parameter;
import org.picocontainer.PicoCompositionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class NamedMethodInjection extends AbstractInjectionFactory {
    private final boolean optional;
    private final String prefix;

    public NamedMethodInjection(String str) {
        this(str, true);
    }

    public NamedMethodInjection() {
        this("set");
    }

    public NamedMethodInjection(boolean z) {
        this("set", z);
    }

    public NamedMethodInjection(String str, boolean z) {
        this.prefix = str;
        this.optional = z;
    }

    @Override // org.picocontainer.ComponentFactory
    public <T> ComponentAdapter<T> createComponentAdapter(ComponentMonitor componentMonitor, LifecycleStrategy lifecycleStrategy, Properties properties, Object obj, Class<T> cls, Parameter... parameterArr) throws PicoCompositionException {
        return wrapLifeCycle(componentMonitor.newInjector(new NamedMethodInjector(obj, cls, parameterArr, componentMonitor, this.prefix, this.optional)), lifecycleStrategy);
    }
}
