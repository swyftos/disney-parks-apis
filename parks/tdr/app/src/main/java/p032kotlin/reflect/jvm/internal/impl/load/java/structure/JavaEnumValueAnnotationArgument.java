package p032kotlin.reflect.jvm.internal.impl.load.java.structure;

import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: annotationArguments.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface JavaEnumValueAnnotationArgument extends JavaAnnotationArgument {
    Name getEntryName();

    ClassId getEnumClassId();
}
