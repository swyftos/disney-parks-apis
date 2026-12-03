package B;

import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface k<T> extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<String> f154b = androidx.camera.core.impl.k.a.a("camerax.core.target.name", String.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<Class<?>> f155c = androidx.camera.core.impl.k.a.a("camerax.core.target.class", Class.class);

    default String R() {
        return (String) a(f154b);
    }

    default String u(String str) {
        return (String) g(f154b, str);
    }
}
