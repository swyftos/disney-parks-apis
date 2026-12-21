package org.junit.runners.model;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.runners.model.FrameworkMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public abstract class FrameworkMember<T extends FrameworkMember<T>> implements Annotatable {
    public abstract Class<?> getDeclaringClass();

    protected abstract int getModifiers();

    public abstract String getName();

    public abstract Class<?> getType();

    abstract boolean isBridgeMethod();

    abstract boolean isShadowedBy(FrameworkMember frameworkMember);

    FrameworkMember handlePossibleBridgeMethod(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FrameworkMember frameworkMember = (FrameworkMember) list.get(size);
            if (isShadowedBy(frameworkMember)) {
                if (!frameworkMember.isBridgeMethod()) {
                    return null;
                }
                list.remove(size);
                return frameworkMember;
            }
        }
        return this;
    }

    public boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }

    public boolean isPublic() {
        return Modifier.isPublic(getModifiers());
    }
}
