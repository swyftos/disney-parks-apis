package com.disney.wdpro.recommender.services.model;

import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.r;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a`\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001c\b\u0004\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u001c\b\u0004\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00010\u0007H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"addCallback", "", "T", "Ljava/util/concurrent/Future;", "url", "", "success", "Lkotlin/Function2;", "error", "", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FutureExtKt {
    public static final <T> void addCallback(@NotNull Future<T> future, @NotNull final String str, @NotNull final Function2<? super String, ? super T, Unit> function2, @NotNull final Function2<? super String, ? super Throwable, Unit> function3) {
        Intrinsics.checkNotNullParameter(future, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(function2, "success");
        Intrinsics.checkNotNullParameter(function3, "error");
        i.a(n.a(future), new h<T>() { // from class: com.disney.wdpro.recommender.core.utils.FutureExtKt.addCallback.1
            public void onFailure(Throwable t) {
                function3.invoke(str, t);
            }

            public void onSuccess(T result) {
                function2.invoke(str, result);
            }
        }, r.a());
    }
}
