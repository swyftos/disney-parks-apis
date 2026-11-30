package yj;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.contentsquare.android.survey.SurveyModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class pg {
    public static final a k = new a();
    public static pg l;
    public static final yj m;
    public static final aj.c n;
    public static boolean o;
    public static t4.b<String> p;
    public static final ArrayList q;
    public static ah r;
    public static vm s;
    public final n2 a;
    public final v6 b;
    public final sb c;
    public final l8 d;
    public final s5 e;
    public final vd f;
    public final s0 g;
    public final x2 h;
    public final oa i;
    public final Object j;

    @SourceDebugExtension({"SMAP\nSessionReplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplay.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplay$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,675:1\n1855#2,2:676\n*S KotlinDebug\n*F\n+ 1 SessionReplay.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplay$Companion\n*L\n206#1:676,2\n*E\n"})
    public static final class a {
        public static d5 a(uk ukVar, a9 a9Var, dj.e eVar, Application application, i6 i6Var, yj yjVar, jb jbVar, ec ecVar, oa oaVar, ah ahVar, List list, bi.a aVar, t tVar) {
            ni.a aVarC = ni.a.INSTANCE.c(application);
            b4 b4Var = new b4(eVar, a9Var);
            a2 a2Var = new a2(a9Var);
            return new d5(application, ahVar, yjVar, ukVar, eVar, i6Var, jbVar, androidx.lifecycle.x0.i.a(), new w4(aVarC.getPreferencesStore(), aVarC.getConfiguration(), eVar, b4Var), new rb(ecVar), a9Var, list, tVar, new jn(a9Var, aVarC.getPreferencesStore()), a2Var, new l0(aVarC.getPreferencesStore()), oaVar, aVar);
        }

        public static ml b(uk ukVar, a9 a9Var, dj.e eVar, Application application, yj yjVar, ec ecVar, oa oaVar, ah ahVar, List list, bi.a aVar, t tVar, ej.t tVar2) {
            ni.a aVarC = ni.a.INSTANCE.c(application);
            b4 b4Var = new b4(eVar, a9Var);
            a2 a2Var = new a2(a9Var);
            jn jnVar = new jn(a9Var, aVarC.getPreferencesStore());
            hm hmVar = new hm(tVar2, new bm(tVar2, new Handler(Looper.getMainLooper()), 50L), new n0(aVarC.e()), a9Var);
            vh vhVar = new vh(application, null, a9Var);
            return new ml(application, ahVar, ukVar, yjVar, eVar, androidx.lifecycle.x0.i.a(), aVar, new l0(aVarC.getPreferencesStore()), new w4(aVarC.getPreferencesStore(), aVarC.getConfiguration(), eVar, b4Var), new rb(ecVar), a2Var, vhVar, a9Var, list, tVar, jnVar, hmVar, oaVar);
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, yj.vk] */
        @JvmStatic
        public static void c() {
            try {
                pg pgVar = pg.l;
                if (pgVar != null) {
                    pgVar.j.a();
                    pg.k.getClass();
                    pg.l = null;
                    pg.n.j("Session Replay stopped");
                    pg.q.clear();
                }
                SurveyModule.INSTANCE.a().d(null);
            } catch (Exception e) {
                wd.a(pg.n, "Something went wrong. Session Replay couldn't be stopped.", e);
            }
        }

        public static void d(Application application, ni.a aVar) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(aVar, "module");
            ah ahVar = new ah(aVar.getPreferencesStore(), aVar.getConfiguration(), new ej.d(application));
            a aVar2 = pg.k;
            vm vmVar = new vm(application, aVar.getPreferencesStore(), new zl(application, aVar.getPreferencesStore(), ahVar));
            aVar2.getClass();
            pg.s = vmVar;
            pg.r = ahVar;
        }
    }

    static {
        bj.d preferencesStore;
        ni.a aVarA = ni.a.INSTANCE.a();
        if (aVarA == null || (preferencesStore = aVarA.getPreferencesStore()) == null) {
            throw new IllegalStateException("PreferencesStore should not be null!");
        }
        m = new yj(preferencesStore);
        n = new aj.c("SessionReplay");
        o = true;
        q = new ArrayList();
    }

    public pg(n2 n2Var, v6 v6Var, sb sbVar, l8 l8Var, s5 s5Var, vd vdVar, s0 s0Var, x2 x2Var, oa oaVar, vk vkVar) {
        Intrinsics.checkNotNullParameter(n2Var, "networkEventPublisher");
        Intrinsics.checkNotNullParameter(v6Var, "jsErrorEventPublisher");
        Intrinsics.checkNotNullParameter(sbVar, "customErrorEventPublisher");
        Intrinsics.checkNotNullParameter(l8Var, "webViewEventPublisher");
        Intrinsics.checkNotNullParameter(s5Var, "webViewAssetHashesPublisher");
        Intrinsics.checkNotNullParameter(vdVar, "flutterSrEventPublisher");
        Intrinsics.checkNotNullParameter(s0Var, "etrScreenEventPublisher");
        Intrinsics.checkNotNullParameter(x2Var, "etrSessionEventPublisher");
        Intrinsics.checkNotNullParameter(oaVar, "srQuickLink");
        Intrinsics.checkNotNullParameter(vkVar, "sessionReplayProcessor");
        this.a = n2Var;
        this.b = v6Var;
        this.c = sbVar;
        this.d = l8Var;
        this.e = s5Var;
        this.f = vdVar;
        this.g = s0Var;
        this.h = x2Var;
        this.i = oaVar;
        this.j = vkVar;
    }
}
