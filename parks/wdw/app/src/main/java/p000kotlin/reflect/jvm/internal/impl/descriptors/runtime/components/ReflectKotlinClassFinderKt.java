package p000kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import p000kotlin.reflect.jvm.internal.impl.name.ClassId;
import p000kotlin.text.StringsKt;
import p000kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRuntimeFqName(ClassId classId) {
        String strReplace$default = StringsKt.replace$default(classId.getRelativeClassName().asString(), '.', Typography.dollar, false, 4, (Object) null);
        if (classId.getPackageFqName().isRoot()) {
            return strReplace$default;
        }
        return classId.getPackageFqName() + '.' + strReplace$default;
    }
}
