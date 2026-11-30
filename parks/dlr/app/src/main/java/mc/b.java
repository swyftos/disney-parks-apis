package mc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import com.adobe.marketing.mobile.assurance.internal.f;
import com.adobe.marketing.mobile.assurance.internal.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "sessionId", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "", "a", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/g;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,66:1\n76#2:67\n81#3,11:68\n36#4:79\n36#4:86\n1114#5,6:80\n1114#5,6:87\n*S KotlinDebug\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n*L\n32#1:67\n34#1:68,11\n54#1:79\n57#1:86\n54#1:80,6\n57#1:87,6\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ mc.d l;
        final /* synthetic */ Activity p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(mc.d dVar, Activity activity) {
            super(0);
            this.l = dVar;
            this.p = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m225invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m225invoke() {
            this.l.u(mc.a.C0062a.a);
            this.p.finish();
        }
    }

    /* JADX INFO: renamed from: mc.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0063b extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ mc.d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0063b(mc.d dVar) {
            super(1);
            this.l = dVar;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            this.l.u(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ mc.d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(mc.d dVar) {
            super(1);
            this.l = dVar;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            this.l.u(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ String l;
        final /* synthetic */ g p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, g gVar, int i) {
            super(2);
            this.l = str;
            this.p = gVar;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            b.a(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ String l;
        final /* synthetic */ g p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, g gVar, int i) {
            super(2);
            this.l = str;
            this.p = gVar;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            b.a(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull String str, @NotNull g gVar, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "sessionId");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        m mVarA = mVar.A(2013467546);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= mVarA.changed(gVar) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(2013467546, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreen (PinScreen.kt:30)");
            }
            Activity activityA = u8.e.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                w3VarC.a(new e(str, gVar, i));
                return;
            }
            mc.e eVar = new mc.e(str, gVar);
            mVarA.L(1729797275);
            s sVarC = a6.b.a.c(mVarA, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarB = a6.d.b(mc.d.class, sVarC, (String) null, eVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 36936, 0);
            mVarA.X();
            mc.d dVar = (mc.d) r1VarB;
            d.m.g(false, new a(dVar, activityA), mVarA, 0, 1);
            PinScreenState pinScreenState = (PinScreenState) dVar.t().getValue();
            jc.c connectionState = pinScreenState.getConnectionState();
            if (connectionState instanceof jc.c.Disconnected) {
                mVarA.L(1324538324);
                jc.c.Disconnected disconnected = (jc.c.Disconnected) pinScreenState.getConnectionState();
                if (disconnected.getError() == null) {
                    mVarA.L(1324538430);
                    v4<PinScreenState> v4VarT = dVar.t();
                    mVarA.L(1157296644);
                    boolean zChanged = mVarA.changed(dVar);
                    Object objN = mVarA.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new C0063b(dVar);
                        mVarA.G(objN);
                    }
                    mVarA.X();
                    kotlin.v4.a(v4VarT, (Function1) objN, mVarA, 0);
                    mVarA.X();
                } else {
                    mVarA.L(1324538610);
                    f error = disconnected.getError();
                    mVarA.L(1157296644);
                    boolean zChanged2 = mVarA.changed(dVar);
                    Object objN2 = mVarA.N();
                    if (zChanged2 || objN2 == m.a.a()) {
                        objN2 = new c(dVar);
                        mVarA.G(objN2);
                    }
                    mVarA.X();
                    oc.e.a(error, (Function1) objN2, mVarA, 0);
                    mVarA.X();
                }
                mVarA.X();
            } else if (connectionState instanceof jc.c.b) {
                mVarA.L(1324538828);
                pc.a.a(mVarA, 0);
                mVarA.X();
            } else if (connectionState instanceof jc.c.a) {
                mVarA.L(1324538898);
                mVarA.X();
                activityA.finish();
            } else {
                mVarA.L(1324538912);
                mVarA.X();
            }
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 == null) {
            return;
        }
        w3VarC2.a(new d(str, gVar, i));
    }
}
