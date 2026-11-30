package com.disney.wdpro.ticketsandpasses.utils;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesAccessibilityUtil {
    public static final String LABEL_SEPARATOR = ", ";
    public static final int SCREEN_ANNOUNCE_DELAY = 1500;
    public static final String STRING_SPACE = " ";
    private static Map<Integer, String> hashContentDescription = new HashMap();

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ View val$rootView;
        final /* synthetic */ String val$screenName;

        AnonymousClass1(View view, String str) {
            this.val$rootView = view;
            this.val$screenName = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$rootView.announceForAccessibility(this.val$screenName);
        }
    }

    public static void addDisableSuffix(View view, String str) {
        d dVar = new d(view.getContext());
        dVar.f(str);
        dVar.k(R.string.tickets_and_passes_disable_suffix);
        view.setContentDescription(dVar.toString());
    }

    private static String extractContentDescriptionFromLayout(LinearLayout linearLayout) {
        if (linearLayout == null || linearLayout.getVisibility() == 8) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof LinearLayout) {
                int i2 = 0;
                while (true) {
                    LinearLayout linearLayout2 = (LinearLayout) childAt;
                    if (i2 >= linearLayout2.getChildCount()) {
                        break;
                    }
                    View childAt2 = linearLayout2.getChildAt(i2);
                    if (childAt2 instanceof TextView) {
                        sb.append(((TextView) childAt2).getText().toString());
                        sb.append(StringUtilsKt.DELIMITER);
                    }
                    i2++;
                }
                sb.append(LABEL_SEPARATOR);
            }
        }
        return sb.toString();
    }

    private static AccessibilityManager getAccessibilityManager(Activity activity) {
        return (AccessibilityManager) activity.getSystemService("accessibility");
    }

    public static String getContentDescription(int i) {
        return !hashContentDescription.isEmpty() ? hashContentDescription.get(Integer.valueOf(i)) : "";
    }

    public static String getEntitlementBrickContentDescription(Context context, CouchbaseResourceManager couchbaseResourceManager, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, String str10, String str11, String str12, boolean z, String str13, String str14) {
        String string;
        String str15 = "";
        if (TextUtils.isEmpty(str6)) {
            string = "";
        } else {
            string = z ? context.getString(R.string.tickets_and_passes_barcode_content_description_barcode_hidden, getTextWithIndividualDigits(str6)) : context.getString(R.string.tickets_and_passes_barcode_content_description, getTextWithIndividualDigits(str6));
        }
        String strReplace = couchbaseResourceManager.getEntitlementCarouselString("paginationFormatter").replace("{{currentEntitlement}}", String.valueOf(i2 + 1)).replace("{{totalEntitlement}}", String.valueOf(i));
        String strReplace2 = str11.replace(LocationModel.DELIMITER, context.getString(R.string.a11y_hyphen_replacement_value_for_date));
        String strReplace3 = str4.replace(LocationModel.DELIMITER, context.getString(R.string.a11y_hyphen_replacement_value_for_date));
        String strReplace4 = str14.replace(LocationModel.DELIMITER, context.getString(R.string.a11y_hyphen_replacement_value_for_date));
        String string2 = context.getString(R.string.validity_date_content_description, str10, strReplace2);
        String str16 = TextUtils.isEmpty(str7.trim()) ? "" : str7;
        String str17 = TextUtils.isEmpty(str8.trim()) ? "" : str8;
        String str18 = TextUtils.isEmpty(str9.trim()) ? "" : str9;
        String str19 = TextUtils.isEmpty(str5.trim()) ? "" : str5;
        if (!y.b(str13) && !y.b(str14)) {
            str15 = String.format("%1$s %2$s", str13, strReplace4);
        }
        String strExtractContentDescriptionFromLayout = extractContentDescriptionFromLayout(linearLayout);
        return new d(context).f(strReplace).m(getTextWithIndividualDigits(str)).f(str2).m(str3).m(strReplace3).m(str19).m(string).m(strExtractContentDescriptionFromLayout).m(str16).m(extractContentDescriptionFromLayout(linearLayout2)).m(str17).m(extractContentDescriptionFromLayout(linearLayout3)).m(str18).m(string2).m(str15).m(str12).toString();
    }

    public static String getTextWithIndividualDigits(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() <= 1) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                sb.append(STRING_SPACE + str.charAt(i));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString() + LABEL_SEPARATOR;
    }

    public static boolean isAccessibilityEnabled(Activity activity) {
        return isAccessibilityEnabled(getAccessibilityManager(activity));
    }

    public static void saveContentDescription(int i, String str) {
        hashContentDescription.put(Integer.valueOf(i), str);
    }

    public static void sendAccessibilityEvent(AccessibilityManager accessibilityManager, String str, int i) {
        if (isAccessibilityEnabled(accessibilityManager)) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.getText().add(str);
            accessibilityEventObtain.setEventType(i);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public static void sendPostDelayForFocus(Activity activity, final View view, int i) {
        if (isAccessibilityEnabled(activity)) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    view.sendAccessibilityEvent(8);
                }
            }, i);
        }
    }

    public static void sendPostForFocus(Activity activity, final View view) {
        if (isAccessibilityEnabled(activity)) {
            view.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    view.sendAccessibilityEvent(8);
                }
            });
        }
    }

    public static void sendPostForFocusSettingDescription(Activity activity, final View view, String str, String str2, String str3) {
        d dVar = new d(activity);
        dVar.f(str);
        dVar.f(str2);
        dVar.f(str3);
        view.setContentDescription(dVar.toString());
        view.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil.4
            @Override // java.lang.Runnable
            public void run() {
                view.sendAccessibilityEvent(8);
            }
        });
    }

    public static void setContainerDescription(Activity activity, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        d dVar = new d(activity);
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            CharSequence contentDescription = childAt.getContentDescription();
            if (contentDescription != null) {
                dVar.m(contentDescription.toString());
            } else {
                if (childAt instanceof TextView) {
                    contentDescription = ((TextView) childAt).getText();
                }
                dVar.m(TextUtils.isEmpty(contentDescription.toString()) ? activity.getString(R.string.tickets_and_passes_empty_string) : contentDescription.toString());
            }
        }
        viewGroup.setContentDescription(dVar.toString());
    }

    public static void setHeadingFocusAndDescription(Activity activity, View view, String str) {
        view.setContentDescription(str);
        activity.setTitle((CharSequence) null);
        sendPostDelayForFocus(activity, view, SCREEN_ANNOUNCE_DELAY);
    }

    public static void setTitleAndAnnounceScreen(Activity activity, String str) {
        if (isAccessibilityEnabled(activity)) {
            activity.setTitle((CharSequence) null);
            sendAccessibilityEvent(getAccessibilityManager(activity), str, 16384);
        }
    }

    public static boolean isAccessibilityEnabled(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }
}
