package p032kotlin.reflect.jvm.internal.impl.load.java.structure;

import Ka.l;
import java.util.Collection;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: javaElements.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface JavaPackage extends JavaAnnotationOwner {
    Collection<JavaClass> getClasses(l<? super Name, Boolean> lVar);

    FqName getFqName();

    Collection<JavaPackage> getSubPackages();
}
