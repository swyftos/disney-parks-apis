package x8;

import androidx.activity.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d.d0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aV\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002;\u0010\f\u001a7\b\u0001\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\f\b\u0000\u0010\u0012\"\u00020\u00042\u00020\u0004¨\u0006\u0013"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "enabled", "Lkotlin/Function2;", "Lpo0/i;", "Landroidx/activity/e;", "Landroidx/navigation/compose/internal/BackEventCompat;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "onBack", "b", "(ZLkotlin/jvm/functions/Function2;Ln1/m;II)V", ResidentOffersDataFactory.EMPTY_STRING, "d", "()Ljava/lang/String;", "BackEventCompat", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final void b(final boolean z, @NotNull final Function2<? super i<e>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        m mVarA = mVar.A(1818896922);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            if (i4 != 0) {
                z = true;
            }
            if (w.P()) {
                w.Y(1818896922, i3, -1, "androidx.navigation.compose.internal.PredictiveBackHandler (NavComposeUtils.android.kt:30)");
            }
            d0.g(z, function2, mVarA, i3 & 126, 0);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: x8.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(z, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(boolean z, Function2 function2, int i, int i2, m mVar, int i3) {
        b(z, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final String d() {
        return UUID.randomUUID().toString();
    }
}
