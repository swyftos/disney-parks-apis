package org.picocontainer.injectors;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Set;
import org.picocontainer.ComponentMonitor;
import org.picocontainer.Parameter;
import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public abstract class AbstractFieldInjector<T> extends IterativeInjector<T> {
    public AbstractFieldInjector(Object obj, Class cls, Parameter[] parameterArr, ComponentMonitor componentMonitor, boolean z) throws AbstractInjector.NotConcreteRegistrationException {
        super(obj, cls, parameterArr, componentMonitor, z);
    }

    @Override // org.picocontainer.injectors.IterativeInjector
    protected final void unsatisfiedDependencies(PicoContainer picoContainer, Set<Type> set, List<AccessibleObject> list) {
        StringBuilder sb = new StringBuilder(getComponentImplementation().getName());
        sb.append(" has unsatisfied dependency for fields [");
        for (int i = 0; i < list.size(); i++) {
            Field field = (Field) list.get(i);
            sb.append(field.getType().getName());
            sb.append(".");
            sb.append(field.getName());
        }
        throw new AbstractInjector.UnsatisfiableDependenciesException(sb.toString() + "] from " + picoContainer.toString());
    }
}
