package ak0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import g1.af;
import g1.u7;
import i2.SMIStringResource;
import k1.d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import o0.i3;
import p003zj0.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lpj0/a0;", "stringResource", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "failureType", "", "d", "(Lpj0/a0;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;Landroidx/compose/runtime/Composer;I)V", "", "text", "f", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoutingFailureType.values().length];
            try {
                iArr[RoutingFailureType.SubmissionError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingFailureType.RoutingError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingFailureType.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoutingFailureType.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoutingFailureType.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void d(final SMIStringResource sMIStringResource, final RoutingFailureType routingFailureType, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(routingFailureType, "failureType");
        Composer composerD = composer.D(-2142963381);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(sMIStringResource) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.z(routingFailureType.ordinal()) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2142963381, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageRoutingResultEntry (SystemMessageRoutingResultEntry.kt:20)");
            }
            if (sMIStringResource == null) {
                composerD.v(-628039076);
            } else {
                composerD.v(-628039075);
                int i3 = a.a[routingFailureType.ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    composerD.v(-738239231);
                    k2.d(sMIStringResource.getPrimaryText(), null, null, null, composerD, 0, 14);
                    composerD.t();
                } else {
                    if (i3 != 4 && i3 != 5) {
                        composerD.v(-738243686);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-1410418262);
                    if (sMIStringResource.getSecondaryText() == null) {
                        composerD.v(-738232582);
                        f(sMIStringResource.getPrimaryText(), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-738229547);
                        k2.d(sMIStringResource.getPrimaryText(), null, sMIStringResource.getSecondaryText(), null, composerD, 0, 10);
                        composerD.t();
                    }
                    composerD.t();
                }
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.d2
                public final Object invoke(Object obj, Object obj2) {
                    return g2.e(sMIStringResource, routingFailureType, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(SMIStringResource sMIStringResource, RoutingFailureType routingFailureType, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        d(sMIStringResource, routingFailureType, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void f(final String str, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1483899482);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1483899482, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TransferRequestedEntry (SystemMessageRoutingResultEntry.kt:43)");
            }
            Function1.b(s1.v.e(-621808291, true, new Function3() { // from class: ak0.e2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g2.g(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.f2
                public final Object invoke(Object obj, Object obj2) {
                    return g2.h(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$PageBreak");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-621808291, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TransferRequestedEntry.<anonymous> (SystemMessageRoutingResultEntry.kt:45)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            af.g(str, (Modifier) null, androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composer, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, u7Var.e(composer, i2).e(), composer, 0, 0, 131066);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, int i, Composer composer, int i2) {
        f(str, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
