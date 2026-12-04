package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import Ua.s;
import java.util.Set;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {
    private final ClassLoader classLoader;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        C1346t.f(classLoader, "classLoader");
        this.classLoader = classLoader;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaClass findClass(JavaClassFinder.Request request) {
        C1346t.f(request, "request");
        ClassId classId = request.getClassId();
        FqName packageFqName = classId.getPackageFqName();
        String strG = s.G(classId.getRelativeClassName().asString(), '.', '$', false, 4, null);
        if (!packageFqName.isRoot()) {
            strG = packageFqName.asString() + '.' + strG;
        }
        Class<?> clsTryLoadClass = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, strG);
        if (clsTryLoadClass != null) {
            return new ReflectJavaClass(clsTryLoadClass);
        }
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaPackage findPackage(FqName fqName, boolean z) {
        C1346t.f(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public Set<String> knownClassNamesInPackage(FqName packageFqName) {
        C1346t.f(packageFqName, "packageFqName");
        return null;
    }
}
