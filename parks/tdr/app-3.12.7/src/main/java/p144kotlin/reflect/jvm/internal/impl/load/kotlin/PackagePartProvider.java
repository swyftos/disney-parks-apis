package p144kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface PackagePartProvider {

    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class Empty implements PackagePartProvider {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider
        public List<String> findPackageParts(String packageFqName) {
            C4448t.f(packageFqName, "packageFqName");
            return C4423q.k();
        }
    }

    List<String> findPackageParts(String str);
}
