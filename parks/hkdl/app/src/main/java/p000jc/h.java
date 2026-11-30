package p000jc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import bc.e;
import com.adobe.marketing.mobile.assurance.internal.d0;
import com.adobe.marketing.mobile.assurance.internal.g;
import ed.t;
import k1.d3;
import k1.k2;
import k1.n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/g;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,69:1\n76#2:70\n81#3,11:71\n25#4:82\n1114#5,6:83\n*S KotlinDebug\n*F\n+ 1 QuickConnectScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenKt\n*L\n34#1:70\n46#1:71,11\n53#1:82\n53#1:83,6\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<g, Unit> {
        final /* synthetic */ k a;
        final /* synthetic */ Activity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, Activity activity) {
            super(1);
            this.a = kVar;
            this.b = activity;
        }

        public final void a(g gVar) {
            Activity activity;
            Intrinsics.checkNotNullParameter(gVar, "it");
            this.a.F(gVar);
            if (!(gVar instanceof g.a) || (activity = this.b) == null) {
                return;
            }
            activity.finish();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ g a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, int i) {
            super(2);
            this.a = gVar;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            h.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ g a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g gVar, int i) {
            super(2);
            this.a = gVar;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            h.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(g gVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(gVar, "environment");
        Composer composerD = composer.D(-1150088121);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
        } else {
            if (d.P()) {
                d.Y(-1150088121, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectScreen (QuickConnectScreen.kt:32)");
            }
            Activity activityA = e.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g()));
            d0 d0VarA = com.adobe.marketing.mobile.assurance.internal.d.a.a();
            if (d0VarA == null) {
                t.b("Assurance", "QuickConnectScreen", "AssuranceStateManager is not initialized. Cannot proceed with Quick Connect.", new Object[0]);
                if (activityA != null) {
                    activityA.finish();
                }
                if (d.P()) {
                    d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                }
                d3VarF.a(new c(gVar, i));
                return;
            }
            i iVar = new i(d0VarA, gVar);
            composerD.N(1729797275);
            s sVarC = u5.b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarB = u5.d.b(k.class, sVarC, (String) null, iVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 36936, 0);
            composerD.Z();
            k kVar = (k) r1VarB;
            composerD.N(-492369756);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = kVar.E();
                composerD.I(objO);
            }
            composerD.Z();
            n3 n3Var = (n3) objO;
            if ((n3Var.getValue() instanceof cc.c.a) && activityA != null) {
                activityA.finish();
            }
            n3.a(n3Var, new a(kVar, activityA), composerD, 6);
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new b(gVar, i));
    }
}
