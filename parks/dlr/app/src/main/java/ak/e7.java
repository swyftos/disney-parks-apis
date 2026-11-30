package ak;

import android.app.Application;
import android.view.View;
import android.view.WindowManager;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e7 {

    @NotNull
    public static final cj.c e = new cj.c("CsClientModeModule");

    @Nullable
    public static e7 f;

    @NotNull
    public final s7 a;

    @NotNull
    public final u0 b;

    @NotNull
    public final vh.a c;

    @NotNull
    public final xd d;

    public static final class a {
        @JvmStatic
        @NotNull
        public static e7 a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (e7.f == null) {
                e7.f = new e7(application);
                e7.e.f("CsClientModeModule singleton is now initialized.");
            }
            e7 e7Var = e7.f;
            Intrinsics.checkNotNull(e7Var);
            return e7Var;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<ui.a> {
        public b(a6 a6Var) {
            super(0, a6Var, a6.class, "get", "get()Lcom/contentsquare/android/core/communication/compose/ComposeInterface;", 0);
        }

        public final Object invoke() {
            ((a6) ((CallableReference) this).receiver).getClass();
            return (ui.a) vj.c.getValue();
        }
    }

    public e7(Application application) {
        ContentsquareModule contentsquareModuleC = ContentsquareModule.c(application);
        Intrinsics.checkNotNullExpressionValue(contentsquareModuleC, "getInstance(application)");
        pi.a aVarC = pi.a.INSTANCE.c(application);
        zm0.d0 d0VarA = zm0.s0.a(t1.c.a);
        Object systemService = application.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        jb jbVarD = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD, "csModule.liveActivityProvider");
        s7 s7Var = new s7(d0VarA, application, (WindowManager) systemService, jbVarD);
        this.a = s7Var;
        u0 u0Var = new u0(application, s7Var, aVarC.getPreferencesStore(), new cl());
        this.b = u0Var;
        wj.b bVarJ = wj.b.j(application);
        Intrinsics.checkNotNullExpressionValue(bVarJ, "getInstance(application)");
        androidx.view.e0 e0VarA = androidx.view.x0.INSTANCE.a();
        jb jbVarD2 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD2, "csModule.liveActivityProvider");
        this.c = new vh.a(u0Var, application, e0VarA, jbVarD2);
        le leVar = new le(new ze());
        v2 v2VarR = bVarJ.r();
        Intrinsics.checkNotNullExpressionValue(v2VarR, "csAppModule.webViewAssetCache");
        y9 y9Var = new y9(leVar, new o6(v2VarR));
        fj.e eVarE = aVarC.e();
        gj.u uVarP = bVarJ.p();
        Intrinsics.checkNotNullExpressionValue(uVarP, "csAppModule.threadExecutor");
        vg vgVar = new vg(eVarE, new um(uVarP, d0VarA, aVarC.getPreferencesStore(), new jm(aVarC.e())), aVarC.getPreferencesStore(), aVarC.getConfiguration());
        a6 a6Var = new a6();
        ye yeVar = new ye();
        x4.k<View> kVar = xc.e;
        j2 j2Var = new j2(kVar, a6Var);
        j2 j2Var2 = new j2(kVar, yeVar);
        v vVar = new v(a6Var);
        v vVar2 = new v(yeVar);
        jb jbVarD3 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD3, "csModule.liveActivityProvider");
        w0 w0Var = new w0(y9Var, d0VarA, j2Var, new gg(jbVarD3));
        p3 p3VarH = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH, "csAppModule.gesturesInterceptor");
        og ogVar = new og(w0Var, d0VarA, vgVar, p3VarH, vVar);
        i8 i8Var = new i8();
        jh jhVar = new jh();
        xg xgVar = new xg(jhVar);
        y6 y6Var = new y6();
        oc ocVar = new oc();
        jb jbVarD4 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD4, "csModule.liveActivityProvider");
        gg ggVar = new gg(jbVarD4);
        p3 p3VarH2 = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH2, "csAppModule.gesturesInterceptor");
        mb mbVar = new mb(new sf(d0VarA, xgVar, y9Var, j2Var2, ggVar, vgVar, p3VarH2, y6Var, ocVar, vVar2), new m1(), jhVar);
        jb jbVarD5 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD5, "csModule.liveActivityProvider");
        gg ggVar2 = new gg(jbVarD5);
        p3 p3VarH3 = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH3, "csAppModule.gesturesInterceptor");
        ma maVar = new ma(new ed(d0VarA, y9Var, j2Var2, ggVar2, vgVar, p3VarH3, vVar2, new v0(), new jj()), new af(), i8Var, aVarC.getPreferencesStore());
        jb jbVarD6 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD6, "csModule.liveActivityProvider");
        gg ggVar3 = new gg(jbVarD6);
        p3 p3VarH4 = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH4, "csAppModule.gesturesInterceptor");
        cb cbVar = new cb(d0VarA, y9Var, j2Var2, ggVar3, vgVar, p3VarH4, vVar2, y6Var, ocVar);
        jb jbVarD7 = contentsquareModuleC.d();
        Intrinsics.checkNotNullExpressionValue(jbVarD7, "csModule.liveActivityProvider");
        gg ggVar4 = new gg(jbVarD7);
        p3 p3VarH5 = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH5, "csAppModule.gesturesInterceptor");
        r5 r5Var = new r5(d0VarA, y9Var, j2Var2, ggVar4, vgVar, p3VarH5, new v0(), new jj(), yeVar);
        bc bcVar = new bc(cbVar, i8Var);
        h9 h9Var = new h9(r5Var, i8Var, aVarC.getPreferencesStore());
        b bVar = new b(a6Var);
        qk qkVarG = bVarJ.g();
        Intrinsics.checkNotNullExpressionValue(qkVarG, "csAppModule.gestureStorage");
        z6 z6Var = new z6(bVar, qkVarG, new l1(new x4.k() { // from class: ak.d7
            public final boolean test(Object obj) {
                return e7.a((View) obj);
            }
        }));
        lh lhVar = new lh(ogVar);
        p3 p3VarH6 = bVarJ.h();
        Intrinsics.checkNotNullExpressionValue(p3VarH6, "csAppModule.gesturesInterceptor");
        this.d = new xd(lhVar, mbVar, maVar, bcVar, h9Var, p3VarH6, z6Var, u0Var, d0VarA, i8Var);
    }

    public static final boolean a(View view) {
        return false;
    }
}
