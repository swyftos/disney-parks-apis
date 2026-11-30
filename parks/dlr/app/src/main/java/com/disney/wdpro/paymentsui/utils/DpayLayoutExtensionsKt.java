package com.disney.wdpro.paymentsui.utils;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"disableAllChildren", "", "Landroid/widget/LinearLayout;", "shouldEnable", "", "clickable", "Landroid/widget/RelativeLayout;", "Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "enable", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;", "toggle", "Landroid/widget/Button;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DpayLayoutExtensionsKt {
    public static final void disableAllChildren(@NotNull LinearLayout linearLayout, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (linearLayout.getChildAt(i) instanceof LinearLayout) {
                View childAt = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                disableAllChildren((LinearLayout) childAt, z, z2);
            } else if (linearLayout.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                disableAllChildren((RelativeLayout) childAt2, z, z2);
            }
            linearLayout.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                linearLayout.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static /* synthetic */ void disableAllChildren$default(LinearLayout linearLayout, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        disableAllChildren(linearLayout, z, z2);
    }

    public static final void toggle(@NotNull Button button, boolean z) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        button.setAlpha(z ? 1.0f : 0.25f);
        button.setEnabled(z);
    }

    public static /* synthetic */ void disableAllChildren$default(RelativeLayout relativeLayout, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        disableAllChildren(relativeLayout, z, z2);
    }

    public static /* synthetic */ void disableAllChildren$default(CardLineItem cardLineItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        disableAllChildren(cardLineItem, z, z2);
    }

    public static /* synthetic */ void disableAllChildren$default(CreditCardTileView creditCardTileView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        disableAllChildren(creditCardTileView, z, z2);
    }

    public static final void disableAllChildren(@NotNull RelativeLayout relativeLayout, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<this>");
        int childCount = relativeLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (relativeLayout.getChildAt(i) instanceof LinearLayout) {
                View childAt = relativeLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                disableAllChildren((LinearLayout) childAt, z, z2);
            } else if (relativeLayout.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = relativeLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                disableAllChildren((RelativeLayout) childAt2, z, z2);
            }
            relativeLayout.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                relativeLayout.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static final void disableAllChildren(@NotNull CardLineItem cardLineItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(cardLineItem, "<this>");
        int childCount = cardLineItem.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (cardLineItem.getChildAt(i) instanceof LinearLayout) {
                View childAt = cardLineItem.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                disableAllChildren((LinearLayout) childAt, z, z2);
            } else if (cardLineItem.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = cardLineItem.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                disableAllChildren((RelativeLayout) childAt2, z, z2);
            }
            cardLineItem.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                cardLineItem.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static final void disableAllChildren(@NotNull CreditCardTileView creditCardTileView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creditCardTileView, "<this>");
        int childCount = creditCardTileView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (creditCardTileView.getChildAt(i) instanceof LinearLayout) {
                View childAt = creditCardTileView.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                disableAllChildren((LinearLayout) childAt, z, z2);
            } else if (creditCardTileView.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = creditCardTileView.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                disableAllChildren((RelativeLayout) childAt2, z, z2);
            }
            creditCardTileView.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                creditCardTileView.getChildAt(i).setEnabled(z);
            }
        }
    }
}
