package org.picocontainer.injectors;

import java.util.Properties;
import org.picocontainer.Characteristics;
import org.picocontainer.ComponentAdapter;
import org.picocontainer.ComponentMonitor;
import org.picocontainer.LifecycleStrategy;
import org.picocontainer.Parameter;
import org.picocontainer.PicoCompositionException;
import org.picocontainer.behaviors.AbstractBehaviorFactory;
import org.picocontainer.paranamer.AnnotationParanamer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class SetterInjection extends AbstractInjectionFactory {
    private String notThisOneThough;
    private boolean optional;
    private final String prefix;

    public SetterInjection(String str) {
        this.prefix = str;
    }

    public SetterInjection() {
        this("set");
    }

    public SetterInjection(String str, String str2) {
        this(str);
        this.notThisOneThough = str2;
    }

    @Override // org.picocontainer.ComponentFactory
    public <T> ComponentAdapter<T> createComponentAdapter(ComponentMonitor componentMonitor, LifecycleStrategy lifecycleStrategy, Properties properties, Object obj, Class<T> cls, Parameter... parameterArr) throws PicoCompositionException {
        boolean zArePropertiesPresent = AbstractBehaviorFactory.arePropertiesPresent(properties, Characteristics.USE_NAMES, true);
        String str = this.prefix;
        String str2 = this.notThisOneThough;
        if (str2 == null) {
            str2 = AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA;
        }
        return wrapLifeCycle(componentMonitor.newInjector(new SetterInjector(obj, cls, parameterArr, componentMonitor, str, str2, this.optional, zArePropertiesPresent)), lifecycleStrategy);
    }

    public SetterInjection withInjectionOptional() {
        this.optional = true;
        return this;
    }
}
