package p144kotlin.reflect.jvm.internal.impl.load.java;

import p144kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public /* synthetic */ class JavaClassFinder$$Util {
    public static /* synthetic */ JavaPackage findPackage$default(JavaClassFinder javaClassFinder, FqName fqName, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return javaClassFinder.findPackage(fqName, z10);
    }
}
