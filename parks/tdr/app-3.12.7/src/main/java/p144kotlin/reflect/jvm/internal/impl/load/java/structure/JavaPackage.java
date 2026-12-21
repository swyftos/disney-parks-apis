package p144kotlin.reflect.jvm.internal.impl.load.java.structure;

import Ka.l;
import java.util.Collection;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;
import p144kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: javaElements.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface JavaPackage extends JavaAnnotationOwner {
    Collection<JavaClass> getClasses(l<? super Name, Boolean> lVar);

    FqName getFqName();

    Collection<JavaPackage> getSubPackages();
}
