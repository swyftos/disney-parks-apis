package wj;

import ak.bg;
import ak.e7;
import ak.i1;
import ak.ik;
import ak.j3;
import ak.jb;
import ak.lc;
import ak.n4;
import ak.nd;
import ak.o5;
import ak.p3;
import ak.p7;
import ak.q7;
import ak.rc;
import ak.t6;
import ak.ub;
import ak.vj;
import ak.wa;
import ak.zf;
import android.app.Application;
import android.util.DisplayMetrics;
import androidx.view.x0;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import fj.e;
import gj.f;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q0;
import zi.d;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class c {
    public static c g;
    public final bg a;
    public final wa b;
    public final t6 c;
    public final o5 d;
    public final ik e;
    public final d f;

    public c(Application application) {
        b bVarJ = b.j(application);
        pi.a aVarH = pi.a.h(application);
        bg bgVar = new bg(application, bVarJ.q());
        this.a = bgVar;
        p7 p7Var = new p7(bVarJ.l(), application, new DisplayMetrics());
        i1 i1Var = new i1(bVarJ.d(), bVarJ.a(), aVarH.e());
        Intrinsics.checkNotNullParameter(i1Var, "listener");
        if (!p7Var.d.contains(i1Var)) {
            p7Var.d.add(i1Var);
        }
        wa waVar = new wa(application, bVarJ.f(), bVarJ.a(), aVarH.getConfiguration(), bVarJ.e(), p7Var, aVarH.getPreferencesStore());
        this.b = waVar;
        ContentsquareModule contentsquareModuleC = ContentsquareModule.c(application);
        rc rcVarA = bVarJ.a();
        n4 n4Var = n4.a;
        o5 o5Var = new o5(bgVar, rcVarA, bVarJ.d(), bVarJ.h(), contentsquareModuleC.d(), aVarH.getPreferencesStore());
        this.d = o5Var;
        cj.c cVar = e7.e;
        e7 e7VarA = e7.a.a(application);
        dj.a aVarF = bVarJ.f();
        rc rcVarA2 = bVarJ.a();
        e7VarA.c.getClass();
        List listSingletonList = Collections.singletonList(new vh.a.b());
        q7 q7VarD = bVarJ.d();
        p3 p3VarH = bVarJ.h();
        jb jbVarD = contentsquareModuleC.d();
        e eVarE = aVarH.e();
        Intrinsics.checkNotNullParameter(waVar, "legacyComponentsHolder");
        Intrinsics.checkNotNullParameter(aVarF, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(rcVarA2, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(listSingletonList, "notToBeTrackedActivityFilters");
        Intrinsics.checkNotNullParameter(n4Var, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(q7VarD, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(p3VarH, "gesturesInterceptor");
        Intrinsics.checkNotNullParameter(o5Var, "screenViewHandler");
        Intrinsics.checkNotNullParameter(jbVarD, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(eVarE, "deviceInfo");
        this.c = new t6(waVar, aVarF, rcVarA2, listSingletonList, q7VarD, p3VarH, o5Var, jbVarD, eVarE, new lc(new nd(new f(250L, q0.b())), new j3((ui.a) vj.c.getValue())));
        ik ikVar = new ik(waVar, new zf(application, bVarJ.o(), bVarJ.m(), bVarJ.f(), waVar), bVarJ.l());
        this.e = ikVar;
        this.f = new d(x0.k(), application, new aj.a(), ikVar.a(), aVarH.getConfiguration(), ub.a);
    }

    public static c c() {
        return g;
    }

    public static c d(Application application) {
        if (g == null) {
            g = new c(application);
        }
        return g;
    }

    public d a() {
        return this.f;
    }

    public t6 b() {
        return this.c;
    }

    public wa e() {
        return this.b;
    }

    public ik f() {
        return this.e;
    }

    public o5 g() {
        return this.d;
    }
}
