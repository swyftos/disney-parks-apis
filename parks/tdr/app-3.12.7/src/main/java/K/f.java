package K;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class f implements D.a<e, g, f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f4386a;

    f() {
        this(s.b0());
    }

    @Override // p261u.InterfaceC5152y
    public r a() {
        return this.f4386a;
    }

    @Override // androidx.camera.core.impl.D.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g b() {
        return new g(t.a0(this.f4386a));
    }

    public f d(E.b bVar) {
        a().r(D.f16745F, bVar);
        return this;
    }

    public f e(Class<e> cls) {
        a().r(B.k.f429c, cls);
        if (a().g(B.k.f428b, null) == null) {
            f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public f f(String str) {
        a().r(B.k.f428b, str);
        return this;
    }

    f(s sVar) {
        this.f4386a = sVar;
        Class cls = (Class) sVar.g(B.k.f429c, null);
        if (cls == null || cls.equals(e.class)) {
            d(E.b.STREAM_SHARING);
            e(e.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
