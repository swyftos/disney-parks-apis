package p275v0;

import Xa.L;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p288w0.a;
import p288w0.b;
import p314y0.e;

/* JADX INFO: renamed from: v0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreFactory.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lv0/i;", "", "<init>", "()V", "T", "Lv0/D;", "storage", "Lw0/b;", "corruptionHandler", "", "Lv0/f;", "migrations", "LXa/L;", "scope", "Lv0/h;", "a", "(Lv0/D;Lw0/b;Ljava/util/List;LXa/L;)Lv0/h;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C5349i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5349i f56861a = new C5349i();

    private C5349i() {
    }

    public final <T> InterfaceC5348h<T> a(D<T> storage, b<T> corruptionHandler, List<? extends InterfaceC5346f<T>> migrations, L scope) {
        C4448t.f(storage, "storage");
        C4448t.f(migrations, "migrations");
        C4448t.f(scope, "scope");
        if (corruptionHandler == null) {
            corruptionHandler = (b<T>) new a();
        }
        return new C5350j(storage, C4423q.e(C5347g.INSTANCE.b(migrations)), corruptionHandler, scope);
    }
}
