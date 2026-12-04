package p078z4;

import com.google.android.gms.common.internal.C0819m;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p070x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f {
    private final List a;
    private final p078z4.a b;
    private final Executor c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {
        private final List a = new ArrayList();
        private p078z4.a b;
        private Executor c;

        public a a(b bVar) {
            this.a.add(bVar);
            return this;
        }

        public f b() {
            return new f(this.a, this.b, this.c, true, null);
        }
    }

    /* synthetic */ f(List list, p078z4.a aVar, Executor executor, boolean z, k kVar) {
        C0819m.m(list, "APIs must not be null.");
        C0819m.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            C0819m.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.a = list;
        this.b = aVar;
        this.c = executor;
    }

    public static a d() {
        return new a();
    }

    public List<b> a() {
        return this.a;
    }

    public p078z4.a b() {
        return this.b;
    }

    public Executor c() {
        return this.c;
    }
}
