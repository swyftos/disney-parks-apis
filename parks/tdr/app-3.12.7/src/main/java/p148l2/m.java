package p148l2;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.c;
import java.util.UUID;
import p030c2.f;
import p030c2.g;
import p030c2.l;
import p030c2.u;
import p134k2.q;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f47400d = l.f("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p161m2.a f47401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p121j2.a f47402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final q f47403c;

    /* JADX INFO: compiled from: WorkForegroundUpdater.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f47404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f47405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f47406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f47407d;

        a(c cVar, UUID uuid, f fVar, Context context) {
            this.f47404a = cVar;
            this.f47405b = uuid;
            this.f47406c = fVar;
            this.f47407d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f47404a.isCancelled()) {
                    String string = this.f47405b.toString();
                    u.a aVarE = m.this.f47403c.e(string);
                    if (aVarE == null || aVarE.a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    m.this.f47402b.b(string, this.f47406c);
                    this.f47407d.startService(androidx.work.impl.foreground.a.a(this.f47407d, string, this.f47406c));
                }
                this.f47404a.q(null);
            } catch (Throwable th) {
                this.f47404a.r(th);
            }
        }
    }

    public m(WorkDatabase workDatabase, p121j2.a aVar, p161m2.a aVar2) {
        this.f47402b = aVar;
        this.f47401a = aVar2;
        this.f47403c = workDatabase.D();
    }

    @Override // p030c2.g
    public com.google.common.util.concurrent.f<Void> a(Context context, UUID uuid, f fVar) {
        c cVarU = c.u();
        this.f47401a.b(new a(cVarU, uuid, fVar, context));
        return cVarU;
    }
}
