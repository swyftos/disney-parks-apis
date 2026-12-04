package p077y7;

import G8.f;
import I8.q0;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.di.modules.C1770o3;
import jp.tokyodisneyresort.portalapp.di.modules.C1789q4;
import jp.tokyodisneyresort.portalapp.di.modules.C1799r6;
import jp.tokyodisneyresort.portalapp.di.modules.C1822u2;
import jp.tokyodisneyresort.portalapp.di.modules.C2;
import jp.tokyodisneyresort.portalapp.di.modules.K0;
import jp.tokyodisneyresort.portalapp.di.modules.M1;
import jp.tokyodisneyresort.portalapp.di.modules.Q1;
import jp.tokyodisneyresort.portalapp.di.modules.U1;
import jp.tokyodisneyresort.portalapp.di.modules.V7;
import jp.tokyodisneyresort.portalapp.di.modules.W0;
import jp.tokyodisneyresort.portalapp.di.modules.Y1;
import jp.tokyodisneyresort.portalapp.di.modules.Z4;
import jp.tokyodisneyresort.portalapp.ui.common.map.G;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ApplicationComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010\r\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010\r\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020-H&¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010\r\u001a\u000201H&¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u0002062\u0006\u0010\r\u001a\u000205H&¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u0010\r\u001a\u000209H&¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=H&¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH&¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00042\u0006\u0010J\u001a\u00020IH&¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"Ly7/a;", "", "Ljp/tokyodisneyresort/portalapp/OlcApplication;", "olcApplication", "Lza/G;", "l", "(Ljp/tokyodisneyresort/portalapp/OlcApplication;)V", "Ljp/tokyodisneyresort/portalapp/di/modules/C2;", "mainMapModule", "Ly7/k;", "q", "(Ljp/tokyodisneyresort/portalapp/di/modules/C2;)Ly7/k;", "Ljp/tokyodisneyresort/portalapp/di/modules/K0;", "module", "Ly7/b;", "e", "(Ljp/tokyodisneyresort/portalapp/di/modules/K0;)Ly7/b;", "Ljp/tokyodisneyresort/portalapp/di/modules/o3;", "Ly7/l;", "c", "(Ljp/tokyodisneyresort/portalapp/di/modules/o3;)Ly7/l;", "Ljp/tokyodisneyresort/portalapp/di/modules/q4;", "Ly7/m;", "g", "(Ljp/tokyodisneyresort/portalapp/di/modules/q4;)Ly7/m;", "Ljp/tokyodisneyresort/portalapp/di/modules/u2;", "Ly7/j;", "m", "(Ljp/tokyodisneyresort/portalapp/di/modules/u2;)Ly7/j;", "Ljp/tokyodisneyresort/portalapp/di/modules/V7;", "Ly7/p;", "a", "(Ljp/tokyodisneyresort/portalapp/di/modules/V7;)Ly7/p;", "Ljp/tokyodisneyresort/portalapp/di/modules/Q1;", "Ly7/g;", "p", "(Ljp/tokyodisneyresort/portalapp/di/modules/Q1;)Ly7/g;", "Ljp/tokyodisneyresort/portalapp/di/modules/U1;", "Ly7/h;", "n", "(Ljp/tokyodisneyresort/portalapp/di/modules/U1;)Ly7/h;", "Ljp/tokyodisneyresort/portalapp/di/modules/M1;", "Ly7/f;", "b", "(Ljp/tokyodisneyresort/portalapp/di/modules/M1;)Ly7/f;", "Ljp/tokyodisneyresort/portalapp/di/modules/Y1;", "Ly7/i;", "i", "(Ljp/tokyodisneyresort/portalapp/di/modules/Y1;)Ly7/i;", "Ljp/tokyodisneyresort/portalapp/di/modules/Z4;", "Ly7/n;", "o", "(Ljp/tokyodisneyresort/portalapp/di/modules/Z4;)Ly7/n;", "Ljp/tokyodisneyresort/portalapp/di/modules/W0;", "Ly7/e;", "k", "(Ljp/tokyodisneyresort/portalapp/di/modules/W0;)Ly7/e;", "Ljp/tokyodisneyresort/portalapp/di/modules/r6;", "Ly7/o;", "d", "(Ljp/tokyodisneyresort/portalapp/di/modules/r6;)Ly7/o;", "LI8/q0;", "baseActivity", "f", "(LI8/q0;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/G;", "tileProvider", "r", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/G;)V", "Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity;", "filterActivity", "j", "(Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity;)V", "LG8/f;", "requestWorker", "h", "(LG8/f;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: y7.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ApplicationComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ly7/a$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/OlcApplication;", "application", "Ly7/a;", "b", "(Ljp/tokyodisneyresort/portalapp/OlcApplication;)Ly7/a;", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Ly7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public final a a(Context context) {
            t.f(context, "context");
            Context applicationContext = context.getApplicationContext();
            t.d(applicationContext, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.OlcApplication");
            return b((OlcApplication) applicationContext);
        }

        public final a b(OlcApplication application) {
            t.f(application, "application");
            return application.k();
        }
    }

    p a(V7 module);

    f b(M1 module);

    l c(C1770o3 module);

    o d(C1799r6 module);

    b e(K0 module);

    void f(q0 baseActivity);

    m g(C1789q4 module);

    void h(f requestWorker);

    i i(Y1 module);

    void j(FilterActivity filterActivity);

    e k(W0 module);

    void l(OlcApplication olcApplication);

    j m(C1822u2 module);

    h n(U1 module);

    n o(Z4 module);

    g p(Q1 module);

    k q(C2 mainMapModule);

    void r(G tileProvider);
}
