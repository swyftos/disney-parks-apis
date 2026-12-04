package K;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class f implements D.a<e, g, f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f1504a;

    f() {
        this(s.b0());
    }

    @Override // p098u.InterfaceC1403y
    public r a() {
        return this.f1504a;
    }

    @Override // androidx.camera.core.impl.D.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g b() {
        return new g(t.a0(this.f1504a));
    }

    public f d(E.b bVar) {
        a().r(D.f7393F, bVar);
        return this;
    }

    public f e(Class<e> cls) {
        a().r(B.k.f155c, cls);
        if (a().g(B.k.f154b, null) == null) {
            f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public f f(String str) {
        a().r(B.k.f154b, str);
        return this;
    }

    f(s sVar) {
        this.f1504a = sVar;
        Class cls = (Class) sVar.g(B.k.f155c, null);
        if (cls == null || cls.equals(e.class)) {
            d(E.b.STREAM_SHARING);
            e(e.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
