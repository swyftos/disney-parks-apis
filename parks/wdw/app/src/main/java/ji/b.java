package ji;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.w2;
import androidx.compose.ui.e;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d0.w0;
import g3.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;
import n1.m;
import n1.w;
import n1.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lji/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "d", "()Z", "Landroidx/compose/ui/e;", "Landroidx/compose/foundation/w2;", f.KEY_TRACK_STATE, "enabled", "Ld0/w0;", "flingBehavior", "reverseScrolling", "c", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/w2;ZLd0/w0;Z)Landroidx/compose/ui/e;", "Lcj/c;", "b", "Lcj/c;", "()Lcj/c;", "swLogger", "Lgj/f;", "<set-?>", "Lgj/f;", "a", "()Lgj/f;", "debouncer", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final cj.c swLogger = new cj.c("ScrollWatchersHeapI");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static gj.f debouncer = new gj.f(250, q0.b());
    public static final int d = 8;

    @SourceDebugExtension({"SMAP\nHeapInstrumentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeapInstrumentation.kt\ncom/contentsquare/android/compose/analytics/instrumentation/HeapInstrumentation$instrumentModifierVerticalScrollInternal$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,390:1\n36#2:391\n36#2:398\n1097#3,6:392\n1097#3,6:399\n*S KotlinDebug\n*F\n+ 1 HeapInstrumentation.kt\ncom/contentsquare/android/compose/analytics/instrumentation/HeapInstrumentation$instrumentModifierVerticalScrollInternal$1\n*L\n89#1:391\n96#1:398\n89#1:392,6\n96#1:399,6\n*E\n"})
    public static final class a extends Lambda implements Function3<e, m, Integer, e> {
        public final /* synthetic */ w2 l;
        public final /* synthetic */ boolean p;
        public final /* synthetic */ w0 q;
        public final /* synthetic */ boolean r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w2 w2Var, boolean z, w0 w0Var, boolean z2) {
            super(3);
            this.l = w2Var;
            this.p = z;
            this.q = w0Var;
            this.r = z2;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3) {
            m mVar = (m) obj2;
            int iIntValue = ((Number) obj3).intValue();
            Intrinsics.checkNotNullParameter((e) obj, "$this$composed");
            mVar.L(-1960540534);
            if (w.P()) {
                w.Y(-1960540534, iIntValue, -1, "com.contentsquare.android.compose.analytics.instrumentation.HeapInstrumentation.instrumentModifierVerticalScrollInternal.<anonymous> (HeapInstrumentation.kt:83)");
            }
            w2 w2Var = this.l;
            mVar.L(1157296644);
            boolean zChanged = mVar.changed(w2Var);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                b bVar = b.a;
                objN = bVar.d() ? new hi.d(w2Var, bVar.a()) : null;
                mVar.G(objN);
            }
            mVar.X();
            hi.d dVar = (hi.d) objN;
            if (dVar == null) {
                dVar = null;
            } else {
                Integer numValueOf = Integer.valueOf(this.l.p());
                mVar.L(1157296644);
                boolean zChanged2 = mVar.changed(dVar);
                Object objN2 = mVar.N();
                if (zChanged2 || objN2 == m.a.a()) {
                    objN2 = new d(dVar, null);
                    mVar.G(objN2);
                }
                mVar.X();
                z0.g(numValueOf, (Function2) objN2, mVar, 64);
            }
            e eVarF = u.f(l2.h(e.a, this.l, this.p, this.q, this.r), false, new c(dVar), 1, (Object) null);
            if (w.P()) {
                w.X();
            }
            mVar.X();
            return eVarF;
        }
    }

    private b() {
    }

    @NotNull
    public final gj.f a() {
        return debouncer;
    }

    @NotNull
    public final cj.c b() {
        return swLogger;
    }

    @NotNull
    public final e c(e eVar, w2 w2Var, boolean z, w0 w0Var, boolean z2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(w2Var, f.KEY_TRACK_STATE);
        try {
            return androidx.compose.ui.c.c(eVar, (Function1) null, new a(w2Var, z, w0Var, z2), 1, (Object) null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return l2.h(e.a, w2Var, z, w0Var, z2);
        }
    }

    public final boolean d() {
        pi.a aVarA = pi.a.INSTANCE.a();
        if (zi.c.a(aVarA, "exposure_metrics")) {
            return true;
        }
        return zi.c.a(aVarA, "heatmap") && zi.c.a(aVarA, "heatmap_compose");
    }
}
