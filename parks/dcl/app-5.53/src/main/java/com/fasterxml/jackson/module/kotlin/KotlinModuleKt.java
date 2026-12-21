package com.fasterxml.jackson.module.kotlin;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0002\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"metadataFqName", "", "isKotlinClass", "", "Ljava/lang/Class;", "jackson-module-kotlin"}, k = 2, mv = {1, 1, 9})
public final class KotlinModuleKt {
    private static final String metadataFqName = "kotlin.Metadata";

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003d A[RETURN] */
    public static final boolean isKotlinClass(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "$receiver");
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        Intrinsics.checkExpressionValueIsNotNull(declaredAnnotations, "this.declaredAnnotations");
        Annotation annotation = null;
        Annotation annotation2 = null;
        boolean z = false;
        for (Annotation annotation3 : declaredAnnotations) {
            if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation3)).getName(), metadataFqName)) {
                if (z) {
                    if (annotation != null) {
                        return true;
                    }
                    return false;
                }
                z = true;
                annotation2 = annotation3;
            }
        }
        if (z) {
            annotation = annotation2;
        }
        if (annotation != null) {
            return true;
        }
        return false;
    }
}
