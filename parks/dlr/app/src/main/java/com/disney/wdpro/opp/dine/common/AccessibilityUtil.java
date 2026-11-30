package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import com.disney.wdpro.support.accessibility.d;
import com.google.common.base.y;
import h70.l;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class AccessibilityUtil {
    private static final int ACCESSIBILITY_FOCUS_EVENT_DELAY_MILLIS = 1000;
    public static final String BUTTON_ROLE = "button";

    private AccessibilityUtil() {
    }

    public static d appendPriceDescription(Context context, d dVar, int i, boolean z) {
        ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(i);
        int iAbs = Math.abs(priceInDollarsAndCentsFormat.getDollars());
        int iAbs2 = Math.abs(priceInDollarsAndCentsFormat.getCents());
        if (z) {
            dVar.a(l.accessibility_label_separator);
        }
        if (i < 0) {
            dVar.a(R.string.opp_dine_cart_minus_sign);
        }
        dVar.f(String.valueOf(iAbs));
        dVar.f(context.getResources().getQuantityString(R.plurals.opp_dine_accessibility_dollars_suffix, iAbs));
        if (iAbs2 > 0) {
            dVar.a(R.string.opp_dine_accessibility_and).f(String.valueOf(iAbs2)).f(context.getResources().getQuantityString(R.plurals.opp_dine_accessibility_cents_suffix, iAbs2));
        }
        return dVar;
    }

    public static d appendPriceDescriptionWithSeparator(Context context, d dVar, int i) {
        return appendPriceDescription(context, dVar, i, true);
    }

    public static /* synthetic */ void b(View view) {
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
        view.sendAccessibilityEvent(16384);
    }

    public static /* synthetic */ void c(View view) {
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
        view.sendAccessibilityEvent(16384);
    }

    private static CharSequence getContentDescriptionFromModifiers(Context context, List<ReceiptModifierRecyclerModel> list) {
        d dVar = new d(context);
        for (ReceiptModifierRecyclerModel receiptModifierRecyclerModel : list) {
            dVar.m(receiptModifierRecyclerModel.getLabel(context));
            if (!y.b(receiptModifierRecyclerModel.getPriceOrDetail(context))) {
                dVar.a(R.string.opp_dine_accessibility_cart_item_modifier_price_for);
                dVar = appendPriceDescription(context, dVar, receiptModifierRecyclerModel.getPrice());
            }
        }
        return dVar.p();
    }

    public static String getContentPositionInSection(Context context, String str, int i, int i2, String str2) {
        d dVar = new d(context);
        dVar.f(str);
        dVar.m(String.valueOf(i));
        dVar.a(R.string.opp_dine_accessibility_of);
        dVar.f(String.valueOf(i2));
        dVar.m(str2);
        return dVar.n();
    }

    public static d getFacilityContentDescription(Context context, String str, String str2) {
        d dVar = new d(context);
        dVar.m(str).m(str2);
        return dVar;
    }

    public static d getOrderNumberAndFacilityContentDescription(Context context, String str, String str2) {
        d dVar = new d(context);
        dVar.m(getFacilityContentDescription(context, str, str2).toString());
        return dVar;
    }

    public static boolean isAccessibilityManagerEnabled(Context context) {
        AccessibilityManager accessibilityManager;
        return (context == null || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null || !accessibilityManager.isEnabled() || accessibilityManager.getEnabledAccessibilityServiceList(1).isEmpty()) ? false : true;
    }

    public static void sendAccessibilityFocusedEventDelayed(final View view) {
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.util.a
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtil.c(view);
            }
        }, 1000L);
    }

    public static void sendAccessibilityFocusedEventDelayedWithMultipleText(final View view, String... strArr) {
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        if (strArr != null && strArr.length > 0) {
            d dVar = new d(view.getContext());
            for (String str : strArr) {
                dVar.f(str);
            }
            view.setContentDescription(dVar.p());
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.util.c
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtil.b(view);
            }
        }, 1000L);
    }

    public static void setAccessibilityForModifier(Context context, View view, ReceiptModifierRecyclerModel receiptModifierRecyclerModel) {
        if (!receiptModifierRecyclerModel.hasToAnnounceAccessibility()) {
            view.setImportantForAccessibility(2);
        } else {
            view.setImportantForAccessibility(1);
            view.setContentDescription(getContentDescriptionFromModifiers(context, receiptModifierRecyclerModel.getAllModifiersInCurrentCardForAccessibility()));
        }
    }

    public static void setDescriptionToModifiers(ViewGroup viewGroup, int i) {
        setDescriptionToModifiers(viewGroup, i, R.id.button_actual_text);
    }

    public static void setImportantForAccessibilityDelayed(final View view) {
        if (view == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.util.b
            @Override // java.lang.Runnable
            public final void run() {
                view.setImportantForAccessibility(0);
            }
        }, 1000L);
    }

    public static void setDescriptionToModifiers(ViewGroup viewGroup, int i, int i2) {
        View viewFindViewById;
        int i3 = 0;
        while (i3 < i) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof ViewGroup) {
                viewFindViewById = childAt.findViewById(i2);
            } else {
                if (!(childAt instanceof TextView)) {
                    throw new IllegalArgumentException("modifiersContainer must contain ViewGroups or TextViews");
                }
                viewFindViewById = childAt;
            }
            String string = ((TextView) viewFindViewById).getText().toString();
            d dVar = new d(viewGroup.getContext());
            i3++;
            dVar.f(string).m(String.valueOf(i3)).a(R.string.opp_dine_accessibility_of_suffix).f(String.valueOf(i)).k(R.string.opp_dine_accessibility_button_suffix);
            childAt.setContentDescription(dVar.p());
        }
    }

    public static d appendPriceDescription(Context context, d dVar, int i) {
        return appendPriceDescription(context, dVar, i, false);
    }

    public static void setDescriptionToModifiers(ViewGroup viewGroup) {
        setDescriptionToModifiers(viewGroup, viewGroup.getChildCount());
    }
}
