package com.disney.wdpro.ticketsandpasses.linking.utils;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.ticketsandpasses.linking.R;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingAccessibilityUtil {
    public static final int SCREEN_ANNOUNCE_DELAY = 1500;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil$1, reason: invalid class name */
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

    private static AccessibilityManager getAccessibilityManager(Activity activity) {
        return (AccessibilityManager) activity.getSystemService("accessibility");
    }

    public static String getTextWithIndividualDigits(String str) {
        return StringUtils.getTextWithIndividualDigits(str);
    }

    public static boolean isAccessibilityEnabled(Activity activity) {
        return isAccessibilityEnabled(getAccessibilityManager(activity));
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
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    view.sendAccessibilityEvent(8);
                }
            }, i);
        }
    }

    public static void sendPostForFocus(Activity activity, final View view) {
        if (isAccessibilityEnabled(activity)) {
            view.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil.3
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
        view.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil.4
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
