package com.disney.wdpro.ma.support.time;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0005"}, d2 = {"measureTimedResult", "Lcom/disney/wdpro/ma/support/time/MATimedResult;", "T", "block", "Lkotlin/Function0;", "ma-time_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMATimedResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MATimedResult.kt\ncom/disney/wdpro/ma/support/time/MATimedResultKt\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,22:1\n29#2,3:23\n*S KotlinDebug\n*F\n+ 1 MATimedResult.kt\ncom/disney/wdpro/ma/support/time/MATimedResultKt\n*L\n18#1:23,3\n*E\n"})
public final class MATimedResultKt {
    @NotNull
    public static final <T> MATimedResult<T> measureTimedResult(@NotNull Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objInvoke = function0.invoke();
        Duration durationOfMillis = Duration.ofMillis(System.currentTimeMillis() - jCurrentTimeMillis);
        Intrinsics.checkNotNullExpressionValue(durationOfMillis, "ofMillis(...)");
        return new MATimedResult<>(durationOfMillis, objInvoke);
    }
}
