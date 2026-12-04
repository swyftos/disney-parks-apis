package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.util.Collection;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ReflectJavaPackage extends ReflectJavaElement implements JavaPackage {
    private final FqName fqName;

    public ReflectJavaPackage(FqName fqName) {
        C1346t.f(fqName, "fqName");
        this.fqName = fqName;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaPackage) && C1346t.a(getFqName(), ((ReflectJavaPackage) obj).getFqName());
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public JavaAnnotation findAnnotation(FqName fqName) {
        C1346t.f(fqName, "fqName");
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    public Collection<JavaClass> getClasses(l<? super Name, Boolean> nameFilter) {
        C1346t.f(nameFilter, "nameFilter");
        return C1321q.k();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    public FqName getFqName() {
        return this.fqName;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    public Collection<JavaPackage> getSubPackages() {
        return C1321q.k();
    }

    public int hashCode() {
        return getFqName().hashCode();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    public String toString() {
        return ReflectJavaPackage.class.getName() + ": " + getFqName();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public List<JavaAnnotation> getAnnotations() {
        return C1321q.k();
    }
}
