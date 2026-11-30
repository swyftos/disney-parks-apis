package hi;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import c0.w0;
import com.baidu.platform.comapi.map.MapController;
import d3.u;
import ej.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lhi/b;", "", "<init>", "()V", "", com.baidu.mapsdkplatform.comapi.d.a, "()Z", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/v2;", "state", "enabled", "Lc0/w0;", "flingBehavior", "reverseScrolling", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/v2;ZLc0/w0;Z)Landroidx/compose/ui/Modifier;", "Laj/c;", "b", "Laj/c;", "()Laj/c;", "swLogger", "Lej/f;", "<set-?>", "Lej/f;", "a", "()Lej/f;", "debouncer", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final aj.c swLogger = new aj.c("ScrollWatchersHeapI");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static f debouncer = new f(250, q0.b());
    public static final int d = 8;

    @SourceDebugExtension({"SMAP\nHeapInstrumentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeapInstrumentation.kt\ncom/contentsquare/android/compose/analytics/instrumentation/HeapInstrumentation$instrumentModifierVerticalScrollInternal$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,390:1\n36#2:391\n36#2:398\n1097#3,6:392\n1097#3,6:399\n*S KotlinDebug\n*F\n+ 1 HeapInstrumentation.kt\ncom/contentsquare/android/compose/analytics/instrumentation/HeapInstrumentation$instrumentModifierVerticalScrollInternal$1\n*L\n89#1:391\n96#1:398\n89#1:392,6\n96#1:399,6\n*E\n"})
    public static final class a extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
        public final /* synthetic */ v2 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ w0 c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v2 v2Var, boolean z, w0 w0Var, boolean z2) {
            super(3);
            this.a = v2Var;
            this.b = z;
            this.c = w0Var;
            this.d = z2;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            Intrinsics.checkNotNullParameter((Modifier) obj, "$this$composed");
            composer.N(-1960540534);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1960540534, iIntValue, -1, "com.contentsquare.android.compose.analytics.instrumentation.HeapInstrumentation.instrumentModifierVerticalScrollInternal.<anonymous> (HeapInstrumentation.kt:83)");
            }
            v2 v2Var = this.a;
            composer.N(1157296644);
            boolean zChanged = composer.changed(v2Var);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                b bVar = b.a;
                objO = bVar.d() ? new fi.d(v2Var, bVar.a()) : null;
                composer.I(objO);
            }
            composer.Z();
            fi.d dVar = (fi.d) objO;
            if (dVar == null) {
                dVar = null;
            } else {
                Integer numValueOf = Integer.valueOf(this.a.n());
                composer.N(1157296644);
                boolean zChanged2 = composer.changed(dVar);
                Object objO2 = composer.O();
                if (zChanged2 || objO2 == Composer.a.a()) {
                    objO2 = new d(dVar, null);
                    composer.I(objO2);
                }
                composer.Z();
                k1.q0.g(numValueOf, (Function2) objO2, composer, 64);
            }
            Modifier modifierF = u.f(k2.h(Modifier.a, this.a, this.b, this.c, this.d), false, new c(dVar), 1, (Object) null);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.Z();
            return modifierF;
        }
    }

    private b() {
    }

    public final f a() {
        return debouncer;
    }

    public final aj.c b() {
        return swLogger;
    }

    public final Modifier c(Modifier modifier, v2 v2Var, boolean z, w0 w0Var, boolean z2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(v2Var, "state");
        try {
            return androidx.compose.ui.c.c(modifier, (Function1) null, new a(v2Var, z, w0Var, z2), 1, (Object) null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return k2.h(Modifier.a, v2Var, z, w0Var, z2);
        }
    }

    public final boolean d() {
        ni.a aVarA = ni.a.INSTANCE.a();
        if (xi.c.a(aVarA, "exposure_metrics")) {
            return true;
        }
        return xi.c.a(aVarA, MapController.HEATMAP_LAYER_TAG) && xi.c.a(aVarA, "heatmap_compose");
    }
}
