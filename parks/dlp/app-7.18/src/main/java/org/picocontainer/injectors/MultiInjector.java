package org.picocontainer.injectors;

import org.picocontainer.ComponentMonitor;
import org.picocontainer.Parameter;
import org.picocontainer.annotations.Inject;
import org.picocontainer.paranamer.AnnotationParanamer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class MultiInjector extends CompositeInjector {
    public MultiInjector(Object obj, Class cls, Parameter[] parameterArr, ComponentMonitor componentMonitor, String str, boolean z) {
        super(obj, cls, parameterArr, componentMonitor, z, componentMonitor.newInjector(new ConstructorInjector(obj, cls, parameterArr, componentMonitor, z)), componentMonitor.newInjector(new SetterInjector(obj, cls, parameterArr, componentMonitor, str, AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, false, z)), componentMonitor.newInjector(new AnnotatedMethodInjector(obj, cls, parameterArr, componentMonitor, Inject.class, z)), componentMonitor.newInjector(new AnnotatedFieldInjector(obj, cls, parameterArr, componentMonitor, Inject.class, z)));
    }

    @Override // org.picocontainer.injectors.CompositeInjector, org.picocontainer.injectors.AbstractInjector, org.picocontainer.ComponentAdapter
    public String getDescriptor() {
        return "MultiInjector";
    }
}
