package fc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import com.adobe.marketing.mobile.assurance.internal.f;
import com.adobe.marketing.mobile.assurance.internal.g;
import d.m;
import k1.d3;
import k1.k2;
import k1.n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "sessionId", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "", "a", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/g;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,66:1\n76#2:67\n81#3,11:68\n36#4:79\n36#4:86\n1114#5,6:80\n1114#5,6:87\n*S KotlinDebug\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n*L\n32#1:67\n34#1:68,11\n54#1:79\n57#1:86\n54#1:80,6\n57#1:87,6\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ fc.d a;
        final /* synthetic */ Activity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(fc.d dVar, Activity activity) {
            super(0);
            this.a = dVar;
            this.b = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m213invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m213invoke() {
            this.a.H(fc.a.C0043a.a);
            this.b.finish();
        }
    }

    /* JADX INFO: renamed from: fc.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0044b extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ fc.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0044b(fc.d dVar) {
            super(1);
            this.a = dVar;
        }

        public final void a(fc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            this.a.H(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((fc.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ fc.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(fc.d dVar) {
            super(1);
            this.a = dVar;
        }

        public final void a(fc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            this.a.H(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((fc.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ g b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, g gVar, int i) {
            super(2);
            this.a = str;
            this.b = gVar;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            b.a(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ g b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, g gVar, int i) {
            super(2);
            this.a = str;
            this.b = gVar;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            b.a(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(String str, g gVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "sessionId");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        Composer composerD = composer.D(2013467546);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerD.changed(gVar) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2013467546, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreen (PinScreen.kt:30)");
            }
            Activity activityA = bc.e.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                }
                d3VarF.a(new e(str, gVar, i));
                return;
            }
            fc.e eVar = new fc.e(str, gVar);
            composerD.N(1729797275);
            s sVarC = u5.b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            r1 r1VarB = u5.d.b(fc.d.class, sVarC, (String) null, eVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 36936, 0);
            composerD.Z();
            fc.d dVar = (fc.d) r1VarB;
            m.g(false, new a(dVar, activityA), composerD, 0, 1);
            PinScreenState pinScreenState = (PinScreenState) dVar.G().getValue();
            cc.c connectionState = pinScreenState.getConnectionState();
            if (connectionState instanceof cc.c.Disconnected) {
                composerD.N(1324538324);
                cc.c.Disconnected disconnected = (cc.c.Disconnected) pinScreenState.getConnectionState();
                if (disconnected.getError() == null) {
                    composerD.N(1324538430);
                    n3<PinScreenState> n3VarG = dVar.G();
                    composerD.N(1157296644);
                    boolean zChanged = composerD.changed(dVar);
                    Object objO = composerD.O();
                    if (zChanged || objO == Composer.a.a()) {
                        objO = new C0044b(dVar);
                        composerD.I(objO);
                    }
                    composerD.Z();
                    kotlin.n3.a(n3VarG, (Function1) objO, composerD, 0);
                    composerD.Z();
                } else {
                    composerD.N(1324538610);
                    f error = disconnected.getError();
                    composerD.N(1157296644);
                    boolean zChanged2 = composerD.changed(dVar);
                    Object objO2 = composerD.O();
                    if (zChanged2 || objO2 == Composer.a.a()) {
                        objO2 = new c(dVar);
                        composerD.I(objO2);
                    }
                    composerD.Z();
                    hc.e.a(error, (Function1) objO2, composerD, 0);
                    composerD.Z();
                }
                composerD.Z();
            } else if (connectionState instanceof cc.c.b) {
                composerD.N(1324538828);
                ic.a.a(composerD, 0);
                composerD.Z();
            } else if (connectionState instanceof cc.c.a) {
                composerD.N(1324538898);
                composerD.Z();
                activityA.finish();
            } else {
                composerD.N(1324538912);
                composerD.Z();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new d(str, gVar, i));
    }
}
