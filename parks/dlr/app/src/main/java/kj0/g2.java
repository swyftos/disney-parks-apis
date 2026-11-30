package kj0;

import androidx.compose.foundation.layout.f3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import i1.jg;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import l2.SMIStringResource;
import n1.b3;
import n1.w3;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import p003jj0.Function1;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lzi0/a0;", "stringResource", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "failureType", "", "d", "(Lzi0/a0;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;Ln1/m;I)V", "", TextBundle.TEXT_ENTRY, "f", "(Ljava/lang/String;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void d(@Nullable final SMIStringResource sMIStringResource, @NotNull final RoutingFailureType routingFailureType, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(routingFailureType, "failureType");
        n1.m mVarA = mVar.A(-2142963381);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(sMIStringResource) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(routingFailureType.ordinal()) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2142963381, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageRoutingResultEntry (SystemMessageRoutingResultEntry.kt:20)");
            }
            if (sMIStringResource == null) {
                mVarA.s(-628039076);
            } else {
                mVarA.s(-628039075);
                int i3 = a.a[routingFailureType.ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    mVarA.s(-738239231);
                    k2.d(sMIStringResource.getPrimaryText(), null, null, null, mVarA, 0, 14);
                    mVarA.q();
                } else {
                    if (i3 != 4 && i3 != 5) {
                        mVarA.s(-738243686);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1410418262);
                    if (sMIStringResource.getSecondaryText() == null) {
                        mVarA.s(-738232582);
                        f(sMIStringResource.getPrimaryText(), mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-738229547);
                        k2.d(sMIStringResource.getPrimaryText(), null, sMIStringResource.getSecondaryText(), null, mVarA, 0, 10);
                        mVarA.q();
                    }
                    mVarA.q();
                }
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.d2
                public final Object invoke(Object obj, Object obj2) {
                    return g2.e(sMIStringResource, routingFailureType, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(SMIStringResource sMIStringResource, RoutingFailureType routingFailureType, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        d(sMIStringResource, routingFailureType, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void f(final String str, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(1483899482);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1483899482, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TransferRequestedEntry (SystemMessageRoutingResultEntry.kt:43)");
            }
            Function1.b(v1.v.e(-621808291, true, new Function3() { // from class: kj0.e2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g2.g(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.f2
                public final Object invoke(Object obj, Object obj2) {
                    return g2.h(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$PageBreak");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-621808291, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TransferRequestedEntry.<anonymous> (SystemMessageRoutingResultEntry.kt:45)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(str, (androidx.compose.ui.e) null, androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVar, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, z7Var.e(mVar, i2).g(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, int i, n1.m mVar, int i2) {
        f(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
