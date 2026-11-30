package ak;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import com.contentsquare.android.survey.SurveyModule;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class zl {

    @NotNull
    public final Application a;

    @NotNull
    public final a b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final ah d;

    @NotNull
    public final j6 e;

    @NotNull
    public final gj.d f;

    @NotNull
    public final ol g;

    @NotNull
    public final cj.c h;

    public static final class a {
    }

    public zl(@NotNull Application application, @NotNull dj.d dVar, @NotNull ah ahVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        a aVar = new a();
        j6 j6Var = new j6();
        gj.d dVar2 = new gj.d(application);
        ol olVar = new ol();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(aVar, "sessionReplayNonStatic");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        Intrinsics.checkNotNullParameter(j6Var, "randomGenerator");
        Intrinsics.checkNotNullParameter(dVar2, "buildInformation");
        Intrinsics.checkNotNullParameter(olVar, "samplingModeTracker");
        this.a = application;
        this.b = aVar;
        this.c = dVar;
        this.d = ahVar;
        this.e = j6Var;
        this.f = dVar2;
        this.g = olVar;
        this.h = new cj.c("SessionReplayRulesCoordinator");
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        int i;
        String str;
        List listListOf;
        vk vkVarA;
        this.h.f("Starting evaluate with canRestartSessionReplay = " + z + " and newSession = " + z2 + "and isLowMemoryTriggered = " + z3);
        xj xjVar = xj.EVALUATE;
        Intrinsics.checkNotNullParameter(xjVar, "<this>");
        xj xjVarA = km.a(xjVar, "OnDemandStartEnabledRule", q1.l);
        Intrinsics.checkNotNullParameter(xjVarA, "<this>");
        xj xjVarA2 = km.a(xjVarA, "LowMemoryRule", new f1(z3));
        dj.d dVar = this.c;
        Intrinsics.checkNotNullParameter(xjVarA2, "<this>");
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        xj xjVarA3 = km.a(xjVarA2, "FirstScreenViewRule", new m(dVar));
        dj.d dVar2 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA3, "<this>");
        Intrinsics.checkNotNullParameter(dVar2, "preferenceStore");
        xj xjVarA4 = km.a(xjVarA3, "FirstScreenViewAfterPauseRule", new d(dVar2));
        dj.d dVar3 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA4, "<this>");
        Intrinsics.checkNotNullParameter(dVar3, "preferenceStore");
        xj xjVarA5 = km.a(xjVarA4, "ForceStartRule", new h0(dVar3));
        ah ahVar = this.d;
        Intrinsics.checkNotNullParameter(xjVarA5, "<this>");
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        xj xjVarA6 = km.a(xjVarA5, "WaitingForConfigurationRule", new k3(ahVar));
        dj.d dVar4 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA6, "<this>");
        Intrinsics.checkNotNullParameter(dVar4, "preferenceStore");
        xj xjVarA7 = km.a(xjVarA6, "TrackingEnableRule", new m2(dVar4));
        dj.d dVar5 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA7, "<this>");
        Intrinsics.checkNotNullParameter(dVar5, "preferenceStore");
        xj xjVarA8 = km.a(xjVarA7, "ForgetMeRule", new t0(dVar5));
        dj.d dVar6 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA8, "<this>");
        Intrinsics.checkNotNullParameter(dVar6, "preferenceStore");
        xj xjVarA9 = km.a(xjVarA8, "PauseTrackingRule", new d2(dVar6));
        dj.d dVar7 = this.c;
        Intrinsics.checkNotNullParameter(xjVarA9, "<this>");
        Intrinsics.checkNotNullParameter(dVar7, "preferenceStore");
        xj xjVarA10 = km.a(xjVarA9, "ForceStartRule", new x(dVar7));
        ah ahVar2 = this.d;
        gj.d dVar8 = this.f;
        Intrinsics.checkNotNullParameter(xjVarA10, "<this>");
        Intrinsics.checkNotNullParameter(ahVar2, "configuration");
        Intrinsics.checkNotNullParameter(dVar8, "buildInformation");
        xj xjVarA11 = km.a(xjVarA10, "BlockedAppRule", new ug(ahVar2, dVar8));
        ah ahVar3 = this.d;
        Intrinsics.checkNotNullParameter(xjVarA11, "<this>");
        Intrinsics.checkNotNullParameter(ahVar3, "configuration");
        xj xjVarA12 = km.a(xjVarA11, "FeatureFlagRule", new va(ahVar3));
        Intrinsics.checkNotNullParameter(xjVarA12, "<this>");
        xj xjVarA13 = km.a(xjVarA12, "CanRestartRule", new dn(z));
        ah ahVar4 = this.d;
        dj.d dVar9 = this.c;
        j6 j6Var = this.e;
        ol olVar = this.g;
        cj.c cVar = i7.a;
        Intrinsics.checkNotNullParameter(xjVarA13, "<this>");
        Intrinsics.checkNotNullParameter(ahVar4, "configuration");
        Intrinsics.checkNotNullParameter(dVar9, "preferenceStore");
        Intrinsics.checkNotNullParameter(j6Var, "randomGenerator");
        Intrinsics.checkNotNullParameter(olVar, "samplingModeTracker");
        int iOrdinal = km.a(xjVarA13, "RecordingRateRule", new x6(dVar9, ahVar4, j6Var, olVar, z2)).ordinal();
        if (iOrdinal == 0) {
            i = 1;
        } else if (iOrdinal == 1) {
            i = 2;
        } else {
            if (iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = 3;
        }
        cj.c cVar2 = this.h;
        int iA = q4.a(i);
        if (iA == 0) {
            str = "start the session replay";
        } else if (iA == 1) {
            str = "stop the session replay";
        } else {
            if (iA != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "do nothing";
        }
        cVar2.f("Evaluation done, will ".concat(str));
        if (i != 1) {
            if (i == 2) {
                this.g.a = uk.RANDOM_SAMPLING;
                this.b.getClass();
                pg.k.getClass();
                pg.a.c();
                return;
            }
            return;
        }
        a aVar = this.b;
        Application application = this.a;
        uk ukVar = this.g.a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
        pg.k.getClass();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
        if (pg.r == null) {
            pg.n.h("SessionReplay.init need to be called before start.");
            return;
        }
        try {
            if (pg.l == null) {
                ContentsquareModule contentsquareModuleC = ContentsquareModule.c(application);
                Intrinsics.checkNotNullExpressionValue(contentsquareModuleC, "getInstance(application)");
                pi.a.Companion companion = pi.a.INSTANCE;
                pi.a aVarC = companion.c(application);
                gj.t tVar = new gj.t();
                pl plVarE = contentsquareModuleC.e();
                Intrinsics.checkNotNullExpressionValue(plVarE, "csModule.sessionReplayProperties");
                oa oaVar = new oa(tVar, plVarE);
                a9 a9Var = new a9();
                n2 n2Var = new n2(a9Var);
                v6 v6Var = new v6(a9Var);
                sb sbVar = new sb(a9Var);
                l8 l8Var = new l8(a9Var);
                vd vdVar = new vd(a9Var);
                s5 s5Var = new s5(a9Var);
                ah ahVar5 = pg.r;
                Intrinsics.checkNotNull(ahVar5);
                s0 s0Var = new s0(a9Var, tVar, ahVar5);
                ah ahVar6 = pg.r;
                Intrinsics.checkNotNull(ahVar6);
                x2 x2Var = new x2(a9Var, tVar, ahVar6);
                di.a aVarC2 = wj.b.j(application).c();
                Intrinsics.checkNotNullExpressionValue(aVarC2, "getInstance(application).bridgeManager");
                Handler handler = new Handler(Looper.getMainLooper());
                bm bmVar = new bm(tVar, handler, 50L);
                bl blVarA = contentsquareModuleC.a();
                Intrinsics.checkNotNullExpressionValue(blVarA, "csModule.captureTouchEvent");
                d0 d0Var = new d0(application, tVar, bmVar, blVarA, new n0(aVarC.e()), a9Var);
                t hcVar = aVarC2.n() ? new hc(aVarC2, handler) : new pj(aVarC.e());
                if (aVarC2.n()) {
                    listListOf = CollectionsKt.listOf(new i3[]{hcVar, d0Var});
                } else {
                    listListOf = (pg.r == null || !zi.c.a(companion.a(), "sr_multiwindow")) ? CollectionsKt.listOf(new i3[]{hcVar, d0Var, new vh(application, contentsquareModuleC.a(), a9Var)}) : CollectionsKt.listOf(hcVar);
                }
                List list = listListOf;
                ah ahVar7 = pg.r;
                Intrinsics.checkNotNull(ahVar7);
                ahVar7.getClass();
                if (zi.c.a(companion.a(), "sr_multiwindow")) {
                    fj.e eVarE = aVarC.e();
                    yj yjVar = pg.m;
                    String absolutePath = application.getApplicationContext().getFilesDir().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "application.applicationC…ext.filesDir.absolutePath");
                    ec ecVar = new ec(absolutePath);
                    ah ahVar8 = pg.r;
                    Intrinsics.checkNotNull(ahVar8);
                    vkVarA = pg.a.b(ukVar, a9Var, eVarE, application, yjVar, ecVar, oaVar, ahVar8, list, aVarC2, hcVar, tVar);
                } else {
                    fj.e eVarE2 = aVarC.e();
                    i6 i6Var = new i6();
                    yj yjVar2 = pg.m;
                    jb jbVarD = contentsquareModuleC.d();
                    Intrinsics.checkNotNullExpressionValue(jbVarD, "csModule.liveActivityProvider");
                    String absolutePath2 = application.getApplicationContext().getFilesDir().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "application.applicationC…ext.filesDir.absolutePath");
                    ec ecVar2 = new ec(absolutePath2);
                    ah ahVar9 = pg.r;
                    Intrinsics.checkNotNull(ahVar9);
                    vkVarA = pg.a.a(ukVar, a9Var, eVarE2, application, i6Var, yjVar2, jbVarD, ecVar2, oaVar, ahVar9, list, aVarC2, hcVar);
                }
                pl plVarE2 = contentsquareModuleC.e();
                Intrinsics.checkNotNullExpressionValue(plVarE2, "csModule.sessionReplayProperties");
                vk vkVar = vkVarA;
                pg.l = new pg(n2Var, v6Var, sbVar, l8Var, s5Var, vdVar, s0Var, x2Var, new oa(tVar, plVarE2), vkVar);
                vkVar.a(z2);
                pg.n.j("Session Replay is starting");
                Iterator it = pg.q.iterator();
                while (it.hasNext()) {
                    try {
                        ((Function0) it.next()).invoke();
                    } catch (Exception e) {
                        pg.k.getClass();
                        pg.n.i(e, "Error executing SessionReplay availability callback");
                    }
                }
                pg.q.clear();
                pg pgVar = pg.l;
                Intrinsics.checkNotNull(pgVar);
                String strA = pgVar.i.a();
                x4.b<String> bVar = pg.p;
                if (bVar != null) {
                    bVar.accept(strA);
                }
                SurveyModule.INSTANCE.a().d(strA);
                pg.n.j("SessionReplay link updated: " + strA);
            }
            pg.n.f("Session Replay already started.");
        } catch (Exception e2) {
            wd.a(pg.n, "Something went wrong, Session Replay couldn't be started.", e2);
        }
    }
}
