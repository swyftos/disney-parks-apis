package p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import Ua.s;
import java.util.Set;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import p144kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import p144kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import p144kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {
    private final ClassLoader classLoader;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        C4448t.f(classLoader, "classLoader");
        this.classLoader = classLoader;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaClass findClass(JavaClassFinder.Request request) {
        C4448t.f(request, "request");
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

    @Override // p144kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaPackage findPackage(FqName fqName, boolean z10) {
        C4448t.f(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public Set<String> knownClassNamesInPackage(FqName packageFqName) {
        C4448t.f(packageFqName, "packageFqName");
        return null;
    }
}
