package ab;

import Xa.J;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import p113x0.a;
import p113x0.b;
import p123z0.e;

/* JADX INFO: renamed from: w0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreFactory.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw0/i;", "", "<init>", "()V", "T", "Lw0/D;", "storage", "Lx0/b;", "corruptionHandler", "", "Lw0/f;", "migrations", "LXa/J;", "scope", "Lw0/h;", "a", "(Lw0/D;Lx0/b;Ljava/util/List;LXa/J;)Lw0/h;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C1438i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1438i f20631a = new C1438i();

    private C1438i() {
    }

    public final <T> InterfaceC1437h<T> a(D<T> storage, b<T> corruptionHandler, List<? extends InterfaceC1435f<T>> migrations, J scope) {
        t.f(storage, "storage");
        t.f(migrations, "migrations");
        t.f(scope, "scope");
        if (corruptionHandler == null) {
            corruptionHandler = (b<T>) new a();
        }
        return new C1439j(storage, q.e(C1436g.INSTANCE.b(migrations)), corruptionHandler, scope);
    }
}
