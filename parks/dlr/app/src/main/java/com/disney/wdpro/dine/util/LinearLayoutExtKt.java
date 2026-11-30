package com.disney.wdpro.dine.util;

import android.view.View;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¨\u0006\b"}, d2 = {"applyToAllViews", "", "Landroid/widget/LinearLayout;", "inRange", "Lkotlin/ranges/IntRange;", "block", "Lkotlin/Function1;", "Landroid/view/View;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LinearLayoutExtKt {
    public static final void applyToAllViews(@NotNull LinearLayout linearLayout, @NotNull IntRange intRange, @NotNull Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(intRange, "inRange");
        Intrinsics.checkNotNullParameter(function1, "block");
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            View childAt = linearLayout.getChildAt(first);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            function1.invoke(childAt);
            if (first == last) {
                return;
            } else {
                first++;
            }
        }
    }

    public static /* synthetic */ void applyToAllViews$default(LinearLayout linearLayout, IntRange intRange, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            intRange = RangesKt.until(0, linearLayout.getChildCount());
        }
        applyToAllViews(linearLayout, intRange, function1);
    }
}
