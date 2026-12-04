package p064m2;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.c;
import java.util.UUID;
import p019d2.f;
import p019d2.g;
import p019d2.l;
import p019d2.u;
import p059l2.q;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18278d = l.f("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p068n2.a f18279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p054k2.a f18280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final q f18281c;

    /* JADX INFO: compiled from: WorkForegroundUpdater.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f18282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f18283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f18284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f18285d;

        a(c cVar, UUID uuid, f fVar, Context context) {
            this.f18282a = cVar;
            this.f18283b = uuid;
            this.f18284c = fVar;
            this.f18285d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f18282a.isCancelled()) {
                    String string = this.f18283b.toString();
                    u.a aVarD = m.this.f18281c.d(string);
                    if (aVarD == null || aVarD.a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    m.this.f18280b.a(string, this.f18284c);
                    this.f18285d.startService(androidx.work.impl.foreground.a.a(this.f18285d, string, this.f18284c));
                }
                this.f18282a.q(null);
            } catch (Throwable th) {
                this.f18282a.r(th);
            }
        }
    }

    public m(WorkDatabase workDatabase, p054k2.a aVar, p068n2.a aVar2) {
        this.f18280b = aVar;
        this.f18279a = aVar2;
        this.f18281c = workDatabase.D();
    }

    @Override // p019d2.g
    public com.google.common.util.concurrent.f<Void> a(Context context, UUID uuid, f fVar) {
        c cVarU = c.u();
        this.f18279a.b(new a(cVarU, uuid, fVar, context));
        return cVarU;
    }
}
