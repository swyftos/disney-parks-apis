package t30;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u0004*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroid/widget/LinearLayout;", "", "shouldEnable", "clickable", "", "a", "(Landroid/widget/LinearLayout;ZZ)V", "Landroid/widget/RelativeLayout;", "b", "(Landroid/widget/RelativeLayout;ZZ)V", "Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "enable", "c", "(Lcom/disney/wdpro/paymentsui/view/CardLineItem;ZZ)V", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;", "d", "(Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;ZZ)V", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class u {
    public static final void a(LinearLayout linearLayout, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (linearLayout.getChildAt(i) instanceof LinearLayout) {
                View childAt = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                a((LinearLayout) childAt, z, z2);
            } else if (linearLayout.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                b((RelativeLayout) childAt2, z, z2);
            }
            linearLayout.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                linearLayout.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static final void b(RelativeLayout relativeLayout, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<this>");
        int childCount = relativeLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (relativeLayout.getChildAt(i) instanceof LinearLayout) {
                View childAt = relativeLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                a((LinearLayout) childAt, z, z2);
            } else if (relativeLayout.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = relativeLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                b((RelativeLayout) childAt2, z, z2);
            }
            relativeLayout.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                relativeLayout.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static final void c(CardLineItem cardLineItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(cardLineItem, "<this>");
        int childCount = cardLineItem.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (cardLineItem.getChildAt(i) instanceof LinearLayout) {
                View childAt = cardLineItem.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                a((LinearLayout) childAt, z, z2);
            } else if (cardLineItem.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = cardLineItem.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                b((RelativeLayout) childAt2, z, z2);
            }
            cardLineItem.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                cardLineItem.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static final void d(CreditCardTileView creditCardTileView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creditCardTileView, "<this>");
        int childCount = creditCardTileView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (creditCardTileView.getChildAt(i) instanceof LinearLayout) {
                View childAt = creditCardTileView.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                a((LinearLayout) childAt, z, z2);
            } else if (creditCardTileView.getChildAt(i) instanceof RelativeLayout) {
                View childAt2 = creditCardTileView.getChildAt(i);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RelativeLayout");
                b((RelativeLayout) childAt2, z, z2);
            }
            creditCardTileView.getChildAt(i).setAlpha(z ? 1.0f : 0.7f);
            if (!z2) {
                creditCardTileView.getChildAt(i).setEnabled(z);
            }
        }
    }

    public static /* synthetic */ void e(LinearLayout linearLayout, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        a(linearLayout, z, z2);
    }

    public static /* synthetic */ void f(RelativeLayout relativeLayout, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        b(relativeLayout, z, z2);
    }

    public static /* synthetic */ void g(CardLineItem cardLineItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        c(cardLineItem, z, z2);
    }

    public static /* synthetic */ void h(CreditCardTileView creditCardTileView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        d(creditCardTileView, z, z2);
    }
}
