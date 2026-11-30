package v00;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import java.util.List;
import t00.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b {
    public static k70.d b(Context context, k70.d dVar, int i) {
        return c(context, dVar, i, false);
    }

    public static k70.d c(Context context, k70.d dVar, int i, boolean z) {
        yz.a aVarC = h.c(i);
        int iAbs = Math.abs(aVarC.getDollars());
        int iAbs2 = Math.abs(aVarC.getCents());
        if (z) {
            dVar.a(j70.l.accessibility_label_separator);
        }
        if (i < 0) {
            dVar.a(rx.j.opp_dine_cart_minus_sign);
        }
        dVar.e(String.valueOf(iAbs));
        dVar.e(context.getResources().getQuantityString(rx.i.opp_dine_accessibility_dollars_suffix, iAbs));
        if (iAbs2 > 0) {
            dVar.a(rx.j.opp_dine_accessibility_and).e(String.valueOf(iAbs2)).e(context.getResources().getQuantityString(rx.i.opp_dine_accessibility_cents_suffix, iAbs2));
        }
        return dVar;
    }

    public static k70.d d(Context context, k70.d dVar, int i) {
        return c(context, dVar, i, true);
    }

    private static CharSequence e(Context context, List<v> list) {
        k70.d dVar = new k70.d(context);
        for (v vVar : list) {
            dVar.l(vVar.e(context));
            if (!com.google.common.base.v.b(vVar.g(context))) {
                dVar.a(rx.j.opp_dine_accessibility_cart_item_modifier_price_for);
                dVar = b(context, dVar, vVar.f());
            }
        }
        return dVar.o();
    }

    public static String f(Context context, String str, int i, int i2, String str2) {
        k70.d dVar = new k70.d(context);
        dVar.e(str);
        dVar.l(String.valueOf(i));
        dVar.a(rx.j.opp_dine_accessibility_of);
        dVar.e(String.valueOf(i2));
        dVar.l(str2);
        return dVar.m();
    }

    public static boolean g(Context context) {
        AccessibilityManager accessibilityManager;
        return (context == null || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null || !accessibilityManager.isEnabled() || accessibilityManager.getEnabledAccessibilityServiceList(1).isEmpty()) ? false : true;
    }

    public static void h(Context context, View view, v vVar) {
        if (!vVar.j()) {
            view.setImportantForAccessibility(2);
        } else {
            view.setImportantForAccessibility(1);
            view.setContentDescription(e(context, vVar.d()));
        }
    }

    public static void i(final View view) {
        if (view == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: v00.a
            @Override // java.lang.Runnable
            public final void run() {
                view.setImportantForAccessibility(0);
            }
        }, 1000L);
    }
}
