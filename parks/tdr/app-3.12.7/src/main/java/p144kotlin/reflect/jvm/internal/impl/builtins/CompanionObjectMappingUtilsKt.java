package p144kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;
import p144kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import p144kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class CompanionObjectMappingUtilsKt {
    public static final boolean isMappedIntrinsicCompanionObject(CompanionObjectMapping companionObjectMapping, ClassDescriptor classDescriptor) {
        C4448t.f(companionObjectMapping, "<this>");
        C4448t.f(classDescriptor, "classDescriptor");
        if (!DescriptorUtils.isCompanionObject(classDescriptor)) {
            return false;
        }
        Set<ClassId> classIds = companionObjectMapping.getClassIds();
        ClassId classId = DescriptorUtilsKt.getClassId(classDescriptor);
        return C4423q.Z(classIds, classId != null ? classId.getOuterClassId() : null);
    }
}
