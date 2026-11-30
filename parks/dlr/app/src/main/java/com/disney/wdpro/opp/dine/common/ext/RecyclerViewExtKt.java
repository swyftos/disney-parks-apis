package com.disney.wdpro.opp.dine.common.ext;

import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"", "Lcom/disney/wdpro/commons/adapter/g;", "model", "Lkotlin/Function1;", "", "", "block", "onModelPosition", "(Ljava/util/List;Lcom/disney/wdpro/commons/adapter/g;Lkotlin/jvm/functions/Function1;)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RecyclerViewExtKt {
    public static final void onModelPosition(@NotNull List<? extends g> list, @NotNull g gVar, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "model");
        Intrinsics.checkNotNullParameter(function1, "block");
        int iIndexOf = list.indexOf(gVar);
        if (iIndexOf != -1) {
            function1.invoke(Integer.valueOf(iIndexOf));
        }
    }
}
