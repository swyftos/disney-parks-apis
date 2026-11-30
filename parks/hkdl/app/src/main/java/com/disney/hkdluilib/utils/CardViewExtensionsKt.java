package com.disney.hkdluilib.utils;

import android.graphics.drawable.GradientDrawable;
import androidx.cardview.widget.CardView;
import androidx.core.content.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"setBorder", "", "Landroidx/cardview/widget/CardView;", "stroke", "", "color", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CardViewExtensionsKt {
    public static final void setBorder(CardView cardView, int i, int i2) {
        Intrinsics.checkNotNullParameter(cardView, "<this>");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(cardView.getRadius());
        gradientDrawable.setStroke(i, a.getColor(cardView.getContext(), i2));
        cardView.setForeground(gradientDrawable);
    }
}
