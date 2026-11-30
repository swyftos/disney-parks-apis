package ak;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.contentsquare.android.survey.SurveyModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class pg {

    @NotNull
    public static final a k = new a();

    @Nullable
    public static pg l;

    @NotNull
    public static final yj m;

    @NotNull
    public static final cj.c n;
    public static boolean o;

    @Nullable
    public static x4.b<String> p;

    @NotNull
    public static final ArrayList q;

    @Nullable
    public static ah r;

    @Nullable
    public static vm s;

    @NotNull
    public final n2 a;

    @NotNull
    public final v6 b;

    @NotNull
    public final sb c;

    @NotNull
    public final l8 d;

    @NotNull
    public final s5 e;

    @NotNull
    public final vd f;

    @NotNull
    public final s0 g;

    @NotNull
    public final x2 h;

    @NotNull
    public final oa i;

    @NotNull
    public final Object j;

    @SourceDebugExtension({"SMAP\nSessionReplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplay.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplay$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,675:1\n1855#2,2:676\n*S KotlinDebug\n*F\n+ 1 SessionReplay.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplay$Companion\n*L\n206#1:676,2\n*E\n"})
    public static final class a {
        public static d5 a(uk ukVar, a9 a9Var, fj.e eVar, Application application, i6 i6Var, yj yjVar, jb jbVar, ec ecVar, oa oaVar, ah ahVar, List list, di.a aVar, t tVar) {
            pi.a aVarC = pi.a.INSTANCE.c(application);
            b4 b4Var = new b4(eVar, a9Var);
            a2 a2Var = new a2(a9Var);
            return new d5(application, ahVar, yjVar, ukVar, eVar, i6Var, jbVar, androidx.view.x0.INSTANCE.a(), new w4(aVarC.getPreferencesStore(), aVarC.getConfiguration(), eVar, b4Var), new rb(ecVar), a9Var, list, tVar, new jn(a9Var, aVarC.getPreferencesStore()), a2Var, new l0(aVarC.getPreferencesStore()), oaVar, aVar);
        }

        public static ml b(uk ukVar, a9 a9Var, fj.e eVar, Application application, yj yjVar, ec ecVar, oa oaVar, ah ahVar, List list, di.a aVar, t tVar, gj.t tVar2) {
            pi.a aVarC = pi.a.INSTANCE.c(application);
            b4 b4Var = new b4(eVar, a9Var);
            a2 a2Var = new a2(a9Var);
            jn jnVar = new jn(a9Var, aVarC.getPreferencesStore());
            hm hmVar = new hm(tVar2, new bm(tVar2, new Handler(Looper.getMainLooper()), 50L), new n0(aVarC.e()), a9Var);
            vh vhVar = new vh(application, null, a9Var);
            return new ml(application, ahVar, ukVar, yjVar, eVar, androidx.view.x0.INSTANCE.a(), aVar, new l0(aVarC.getPreferencesStore()), new w4(aVarC.getPreferencesStore(), aVarC.getConfiguration(), eVar, b4Var), new rb(ecVar), a2Var, vhVar, a9Var, list, tVar, jnVar, hmVar, oaVar);
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [ak.vk, java.lang.Object] */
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

        public static void d(@NotNull Application application, @NotNull pi.a aVar) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(aVar, "module");
            ah ahVar = new ah(aVar.getPreferencesStore(), aVar.getConfiguration(), new gj.d(application));
            a aVar2 = pg.k;
            vm vmVar = new vm(application, aVar.getPreferencesStore(), new zl(application, aVar.getPreferencesStore(), ahVar));
            aVar2.getClass();
            pg.s = vmVar;
            pg.r = ahVar;
        }
    }

    static {
        dj.d preferencesStore;
        pi.a aVarA = pi.a.INSTANCE.a();
        if (aVarA == null || (preferencesStore = aVarA.getPreferencesStore()) == null) {
            throw new IllegalStateException("PreferencesStore should not be null!");
        }
        m = new yj(preferencesStore);
        n = new cj.c("SessionReplay");
        o = true;
        q = new ArrayList();
    }

    public pg(@NotNull n2 n2Var, @NotNull v6 v6Var, @NotNull sb sbVar, @NotNull l8 l8Var, @NotNull s5 s5Var, @NotNull vd vdVar, @NotNull s0 s0Var, @NotNull x2 x2Var, @NotNull oa oaVar, @NotNull vk vkVar) {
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
