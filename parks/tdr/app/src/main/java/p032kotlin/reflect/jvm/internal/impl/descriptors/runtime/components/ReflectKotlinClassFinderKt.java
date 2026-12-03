package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import Ua.s;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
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
