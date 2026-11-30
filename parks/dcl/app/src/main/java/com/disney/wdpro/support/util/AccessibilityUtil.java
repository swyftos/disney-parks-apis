package com.disney.wdpro.support.util;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AccessibilityUtil {
    private static AccessibilityUtil instance;
    private final AccessibilityManager accessibilityManager;
    private final Map<String, AccessibilityManager.TouchExplorationStateChangeListener> listeners = new HashMap();

    public static AccessibilityUtil getInstance(Context context) {
        if (instance == null) {
            instance = new AccessibilityUtil(context);
        }
        return instance;
    }

    private AccessibilityUtil(Context context) {
        this.accessibilityManager = getAccessibilityManager(context);
    }

    private AccessibilityManager getAccessibilityManager(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    public boolean isVoiceOverEnabled() {
        return isEnabled() && isTouchExplorationEnabled();
    }

    public boolean isTouchExplorationEnabled() {
        return this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean isEnabled() {
        return this.accessibilityManager.isEnabled();
    }

    public static void setTitleAndAnnounceScreen(Activity activity, final String screenName) {
        activity.setTitle(screenName);
    }

    public static void setTextViewContentDescription(TextView textView, String contentDescription, final Boolean isHeading) {
        textView.setContentDescription(contentDescription);
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                super.onPopulateAccessibilityEvent(host, event);
                CharSequence contentDescription2 = host.getContentDescription();
                if (TextUtils.isEmpty(contentDescription2)) {
                    return;
                }
                event.getText().add(contentDescription2);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setHeading(isHeading.booleanValue());
            }
        });
    }

    public static void setCompositeViewContentDescription(View compositeView, String... contentDescriptions) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(compositeView.getContext());
        for (String str : contentDescriptions) {
            contentDescriptionBuilder.appendWithSeparator(str);
        }
        compositeView.setContentDescription(contentDescriptionBuilder.toString());
    }

    private static void addButtonSuffix(View view, String text, int stringRes, boolean selected) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        if (text != null) {
            contentDescriptionBuilder.append(text);
        } else {
            contentDescriptionBuilder.append(stringRes);
        }
        contentDescriptionBuilder.append(R$string.accessibility_button_suffix);
        if (selected) {
            contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_selected);
        }
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    public static void addButtonSuffix(View view, String text, boolean selected) {
        addButtonSuffix(view, text, -1, selected);
    }

    public static void addButtonSuffix(View view, String name) {
        addButtonSuffix(view, name, false);
    }

    public void sendPostDelayForFocus(final View view, int delay) {
        if (isScreenReaderEnabled()) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.AccessibilityUtil$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibilityUtil.m3866$r8$lambda$elf0VO0qCp45Ifkz6SiiTlv0FI(view);
                }
            }, delay);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$elf-0VO0qCp45Ifkz6SiiTlv0FI, reason: not valid java name */
    public static /* synthetic */ void m3866$r8$lambda$elf0VO0qCp45Ifkz6SiiTlv0FI(View view) {
        if (view != null) {
            view.sendAccessibilityEvent(8);
        }
    }

    public boolean isScreenReaderEnabled() {
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }
}
