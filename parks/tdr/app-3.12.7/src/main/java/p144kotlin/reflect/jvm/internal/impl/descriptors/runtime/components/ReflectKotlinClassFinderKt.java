package p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import Ua.s;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRuntimeFqName(ClassId classId) {
        String strG = s.G(classId.getRelativeClassName().asString(), '.', '$', false, 4, null);
        if (classId.getPackageFqName().isRoot()) {
            return strG;
        }
        return classId.getPackageFqName() + '.' + strG;
    }
}
