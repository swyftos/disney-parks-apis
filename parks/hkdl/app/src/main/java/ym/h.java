package ym;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.r1;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lym/h;", "Landroidx/lifecycle/r1;", "Lkotlin/Function0;", "", "onExit", "F", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "H", "()V", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSalesForceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceViewModel.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class h extends r1 {
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(h hVar, Function0 function0, int i, Composer composer, int i2) {
        hVar.F(function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public final void F(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onExit");
        Composer composerD = composer.D(-197219928);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(this) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-197219928, i2, -1, "com.disney.wdpro.async_messaging.salesforce.SalesForceViewModel.SalesForceUi (SalesForceViewModel.kt:100)");
            }
            throw null;
        }
        composerD.r();
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ym.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.G(this.a, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void H() {
        throw null;
    }
}
