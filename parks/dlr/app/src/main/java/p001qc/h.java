package p001qc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import com.adobe.marketing.mobile.assurance.internal.d;
import com.adobe.marketing.mobile.assurance.internal.d0;
import com.adobe.marketing.mobile.assurance.internal.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.e;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/g;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,69:1\n76#2:70\n81#3,11:71\n25#4:82\n1114#5,6:83\n*S KotlinDebug\n*F\n+ 1 QuickConnectScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenKt\n*L\n34#1:70\n46#1:71,11\n53#1:82\n53#1:83,6\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<g, Unit> {
        final /* synthetic */ k l;
        final /* synthetic */ Activity p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, Activity activity) {
            super(1);
            this.l = kVar;
            this.p = activity;
        }

        public final void a(@NotNull g gVar) {
            Activity activity;
            Intrinsics.checkNotNullParameter(gVar, "it");
            this.l.s(gVar);
            if (!(gVar instanceof g.a) || (activity = this.p) == null) {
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
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ g l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, int i) {
            super(2);
            this.l = gVar;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            h.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ g l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g gVar, int i) {
            super(2);
            this.l = gVar;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            h.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull g gVar, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(gVar, "environment");
        m mVarA = mVar.A(-1150088121);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(-1150088121, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectScreen (QuickConnectScreen.kt:32)");
            }
            Activity activityA = e.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
            d0 d0VarA = d.a.a();
            if (d0VarA == null) {
                t.b("Assurance", "QuickConnectScreen", "AssuranceStateManager is not initialized. Cannot proceed with Quick Connect.", new Object[0]);
                if (activityA != null) {
                    activityA.finish();
                }
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                w3VarC.a(new c(gVar, i));
                return;
            }
            i iVar = new i(d0VarA, gVar);
            mVarA.L(1729797275);
            s sVarC = a6.b.a.c(mVarA, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarB = a6.d.b(k.class, sVarC, (String) null, iVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 36936, 0);
            mVarA.X();
            k kVar = (k) r1VarB;
            mVarA.L(-492369756);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = kVar.r();
                mVarA.G(objN);
            }
            mVarA.X();
            v4 v4Var = (v4) objN;
            if ((v4Var.getValue() instanceof jc.c.a) && activityA != null) {
                activityA.finish();
            }
            v4.a(v4Var, new a(kVar, activityA), mVarA, 6);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 == null) {
            return;
        }
        w3VarC2.a(new b(gVar, i));
    }
}
