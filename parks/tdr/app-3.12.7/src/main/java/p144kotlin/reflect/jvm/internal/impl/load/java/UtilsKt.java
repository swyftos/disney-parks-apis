package p144kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import p144kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p144kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import p144kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import p144kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class UtilsKt {
    public static final AnnotationDescriptor extractNullabilityAnnotationOnBoundedWildcard(LazyJavaResolverContext c10, JavaWildcardType wildcardType) {
        AnnotationDescriptor next;
        C4448t.f(c10, "c");
        C4448t.f(wildcardType, "wildcardType");
        if (wildcardType.getBound() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<AnnotationDescriptor> it = new LazyJavaAnnotations(c10, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            AnnotationDescriptor annotationDescriptor = next;
            for (FqName fqName : JavaNullabilityAnnotationSettingsKt.getRXJAVA3_ANNOTATIONS()) {
                if (C4448t.a(annotationDescriptor.getFqName(), fqName)) {
                    return next;
                }
            }
        }
        next = null;
        return next;
    }

    public static final boolean hasErasedValueParameters(CallableMemberDescriptor memberDescriptor) {
        C4448t.f(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof FunctionDescriptor) && C4448t.a(memberDescriptor.getUserData(JavaMethodDescriptor.HAS_ERASED_VALUE_PARAMETERS), Boolean.TRUE);
    }

    public static final boolean isJspecifyEnabledInStrictMode(JavaTypeEnhancementState javaTypeEnhancementState) {
        C4448t.f(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(JavaNullabilityAnnotationSettingsKt.getJSPECIFY_ANNOTATIONS_PACKAGE()) == ReportLevel.STRICT;
    }

    public static final DescriptorVisibility toDescriptorVisibility(Visibility visibility) {
        C4448t.f(visibility, "<this>");
        DescriptorVisibility descriptorVisibility = JavaDescriptorVisibilities.toDescriptorVisibility(visibility);
        C4448t.e(descriptorVisibility, "toDescriptorVisibility(...)");
        return descriptorVisibility;
    }
}
