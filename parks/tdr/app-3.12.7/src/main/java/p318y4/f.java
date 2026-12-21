package p318y4;

import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p292w4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f60921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p318y4.a f60922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f60923c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f60924a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p318y4.a f60925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f60926c;

        public a a(b bVar) {
            this.f60924a.add(bVar);
            return this;
        }

        public f b() {
            return new f(this.f60924a, this.f60925b, this.f60926c, true, null);
        }
    }

    /* synthetic */ f(List list, p318y4.a aVar, Executor executor, boolean z10, k kVar) {
        C2608m.m(list, "APIs must not be null.");
        C2608m.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            C2608m.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f60921a = list;
        this.f60922b = aVar;
        this.f60923c = executor;
    }

    public static a d() {
        return new a();
    }

    public List<b> a() {
        return this.f60921a;
    }

    public p318y4.a b() {
        return this.f60922b;
    }

    public Executor c() {
        return this.f60923c;
    }
}
