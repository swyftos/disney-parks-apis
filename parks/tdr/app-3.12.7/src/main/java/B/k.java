package B;

import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface k<T> extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<String> f428b = androidx.camera.core.impl.k.a.a("camerax.core.target.name", String.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<Class<?>> f429c = androidx.camera.core.impl.k.a.a("camerax.core.target.class", Class.class);

    default String R() {
        return (String) a(f428b);
    }

    default String u(String str) {
        return (String) g(f428b, str);
    }
}
