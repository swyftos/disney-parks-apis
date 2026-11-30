package com.disney.wdpro.park.dashboard;

import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/dashboard/g;", "Lcom/disney/wdpro/park/dashboard/f;", "<init>", "()V", "Lcom/disney/wdpro/support/dashboard/CardSource;", "source", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lkotlin/Function0;", "", "onComplete", "a", "(Lcom/disney/wdpro/support/dashboard/CardSource;Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;Lkotlin/jvm/functions/Function0;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements f {
    public static final int $stable = 0;

    @Override // com.disney.wdpro.park.dashboard.f
    public void a(@NotNull CardSource source, @NotNull CardsWriter writer, @NotNull Constraints constraints, @NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        try {
            source.onRefreshRequested(writer, constraints);
        } catch (Exception unused) {
        } finally {
            onComplete.invoke();
        }
    }
}
