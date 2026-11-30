package hp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0018"}, d2 = {"Lhp/j;", "T", "Ljs/e;", "Lhp/i;", "publicDao", "Lhp/k;", "semiPrivateDao", "Lhp/h;", "privateDao", "<init>", "(Lhp/i;Lhp/k;Lhp/h;)V", "Ldp/g;", "a", "()Ldp/g;", "c", "d", "Ljs/g;", "b", "()Ljs/g;", "Lhp/i;", "getPublicDao", "()Lhp/i;", "Lhp/k;", "Lhp/h;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class j<T> implements js.e<T> {
    private final h<T> privateDao;
    private final i<T> publicDao;
    private final k<T> semiPrivateDao;

    public j(i<T> iVar, k<T> kVar, h<T> hVar) {
        Intrinsics.checkNotNullParameter(iVar, "publicDao");
        this.publicDao = iVar;
        this.semiPrivateDao = kVar;
        this.privateDao = hVar;
    }

    @Override // js.e
    public dp.g<T> a() {
        return this.publicDao.b();
    }

    @Override // js.e
    public js.g<T> b() {
        return this.publicDao;
    }

    @Override // js.e
    public dp.g<T> c() {
        k<T> kVar = this.semiPrivateDao;
        if (kVar != null) {
            return kVar.b();
        }
        return null;
    }

    @Override // js.e
    public dp.g<T> d() {
        h<T> hVar = this.privateDao;
        if (hVar != null) {
            return hVar.c();
        }
        return null;
    }
}
