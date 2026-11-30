package m9;

import androidx.collection.b0;
import androidx.coroutines.f0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aE\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"V", "Landroidx/collection/b0;", "map", ResidentOffersDataFactory.EMPTY_STRING, "isRelationCollection", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, "fetchBlock", "a", "(Landroidx/collection/b0;ZLkotlin/jvm/functions/Function1;)V", ResidentOffersDataFactory.EMPTY_STRING, "MAX_BIND_PARAMETER_CNT", "I", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/RelationUtil")
final /* synthetic */ class l {
    public static final <V> void a(@NotNull b0<V> b0Var, boolean z, @NotNull Function1<? super b0<V>, Unit> function1) {
        Intrinsics.checkNotNullParameter(b0Var, "map");
        Intrinsics.checkNotNullParameter(function1, "fetchBlock");
        b0 b0Var2 = new b0(f0.MAX_BIND_PARAMETER_CNT);
        int iM = b0Var.m();
        int i = 0;
        int i2 = 0;
        while (i < iM) {
            if (z) {
                b0Var2.h(b0Var.g(i), b0Var.n(i));
            } else {
                b0Var2.h(b0Var.g(i), (Object) null);
            }
            i++;
            i2++;
            if (i2 == 999) {
                function1.invoke(b0Var2);
                if (!z) {
                    b0Var.i(b0Var2);
                }
                b0Var2.a();
                i2 = 0;
            }
        }
        if (i2 > 0) {
            function1.invoke(b0Var2);
            if (z) {
                return;
            }
            b0Var.i(b0Var2);
        }
    }
}
