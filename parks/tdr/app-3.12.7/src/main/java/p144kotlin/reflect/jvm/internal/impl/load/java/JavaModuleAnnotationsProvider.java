package p144kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import p144kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: compiled from: JavaModuleAnnotationsProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface JavaModuleAnnotationsProvider {
    List<JavaAnnotation> getAnnotationsForModuleOwnerOfClass(ClassId classId);
}
