package com.disney.wdpro.support.util;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.accessibility.LazyContentDescriptionProvider;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AccessibilityUtil {
    private static final int FIRST_POSITION = 0;
    private static AccessibilityUtil instance;
    private final AccessibilityManager accessibilityManager;
    private final Map<String, AccessibilityManager.TouchExplorationStateChangeListener> listeners = new HashMap();

    public interface AccessibilityStateChangeListener {
        void onTouchExplorationStateChanged(boolean enabled);
    }

    private static int getEventTypeBySDK() {
        return 16384;
    }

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

    public String addTouchExplorationListener(final AccessibilityStateChangeListener touchExplorationStateChangeListener) {
        String string = UUID.randomUUID().toString();
        Objects.requireNonNull(touchExplorationStateChangeListener);
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener2 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.disney.wdpro.support.util.AccessibilityUtil$$ExternalSyntheticLambda1
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                touchExplorationStateChangeListener.onTouchExplorationStateChanged(z);
            }
        };
        this.accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener2);
        this.listeners.put(string, touchExplorationStateChangeListener2);
        return string;
    }

    public void removeTouchExplorationListener(String eventUuid) {
        this.accessibilityManager.removeTouchExplorationStateChangeListener(this.listeners.get(eventUuid));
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

    public static void setTextViewContentDescription(TextView textView, String contentDescription) {
        setTextViewContentDescription(textView, contentDescription, (Boolean) false);
    }

    public static void setTextViewContentDescription(TextView textView, String contentDescription, final Boolean isHeading) {
        textView.setContentDescription(contentDescription);
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.1
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                super.onPopulateAccessibilityEvent(host, event);
                CharSequence contentDescription2 = host.getContentDescription();
                if (TextUtils.isEmpty(contentDescription2)) {
                    return;
                }
                event.getText().add(contentDescription2);
            }

            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setHeading(isHeading.booleanValue());
            }
        });
    }

    public static void setTextViewContentDescription(TextView textView, Spannable contentDescription) {
        setTextViewContentDescription(textView, contentDescription, (Boolean) false);
    }

    public static void setTextViewContentDescription(TextView textView, Spannable contentDescription, final Boolean isHeading) {
        textView.setContentDescription(contentDescription);
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.2
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                super.onPopulateAccessibilityEvent(host, event);
                CharSequence contentDescription2 = host.getContentDescription();
                if (TextUtils.isEmpty(contentDescription2)) {
                    return;
                }
                event.getText().add(contentDescription2);
            }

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

    public static void setTabsSuffix(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getText() != null) {
                ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(tabLayout.getContext());
                contentDescriptionBuilder.appendWithSeparator(tabAt.getText().toString()).appendWithSeparator(R.string.accessibility_tab_suffix).appendPosition(i + 1, tabCount);
                tabAt.setContentDescription(contentDescriptionBuilder.toString());
            }
        }
    }

    private static void addButtonSuffix(View view, String text, int stringRes, boolean selected) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        if (text != null) {
            contentDescriptionBuilder.append(text);
        } else {
            contentDescriptionBuilder.append(stringRes);
        }
        contentDescriptionBuilder.append(R.string.accessibility_button_suffix);
        if (selected) {
            contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_selected);
        }
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    public static void addButtonSuffix(View view, int stringRes, boolean selected) {
        addButtonSuffix(view, null, stringRes, selected);
    }

    public static void addButtonSuffix(View view, int stringRes) {
        addButtonSuffix(view, stringRes, false);
    }

    public static void addButtonSuffix(View view, String text, boolean selected) {
        addButtonSuffix(view, text, -1, selected);
    }

    public static void addButtonSuffix(View view, String name) {
        addButtonSuffix(view, name, false);
    }

    public static String getContent(View view) {
        CharSequence contentDescription = view.getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            return contentDescription.toString();
        }
        if (view instanceof TextView) {
            return ((TextView) view).getText().toString();
        }
        return null;
    }

    public static String getChildrenContent(Context context, View view) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setImportantForAccessibility(2);
                String content = getContent(childAt);
                if (!TextUtils.isEmpty(content)) {
                    contentDescriptionBuilder.appendWithSeparator(content);
                }
            }
        } else {
            contentDescriptionBuilder.appendWithSeparator(getContent(view));
        }
        return contentDescriptionBuilder.toString();
    }

    public static String getDescendantsContent(Context context, View view) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        if (view.getVisibility() == 0) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    String descendantsContent = getDescendantsContent(context, viewGroup.getChildAt(i));
                    if (!TextUtils.isEmpty(descendantsContent)) {
                        contentDescriptionBuilder.appendWithSeparator(descendantsContent);
                    }
                }
            } else {
                contentDescriptionBuilder.appendWithSeparator(getContent(view));
            }
        }
        return contentDescriptionBuilder.toString();
    }

    public static void addHint(Context context, View view, int hintId) {
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        ViewCompat.setAccessibilityDelegate(view, new HintAccessibilityDelegate(context, hintId));
    }

    public static class HintAccessibilityDelegate extends AccessibilityDelegateCompat {
        private Context context;
        private int hintId;

        public HintAccessibilityDelegate(Context context, int hintId) {
            this.context = context;
            this.hintId = hintId;
        }

        public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
            if (event.getEventType() == 32768) {
                ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
                String childrenContent = AccessibilityUtil.getChildrenContent(this.context, host);
                int i = R.string.accessibility_hint_separator;
                contentDescriptionBuilder.append(childrenContent, i).append(this.hintId, i);
                event.setContentDescription(contentDescriptionBuilder.toString());
            }
            super.onPopulateAccessibilityEvent(host, event);
        }
    }

    public void announceAccessibilityWithDelegates(final View view, final String contentDescription) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.3
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(host, action, args);
                if (AccessibilityUtil.this.isAccessibilityFocusAction(action)) {
                    AccessibilityUtil.this.accessibilityManager.sendAccessibilityEvent(AccessibilityUtil.this.createAccessibilityEvent(view, contentDescription));
                }
                return zPerformAccessibilityAction;
            }
        });
    }

    public void announceAccessibilityWithDelegates(final View view, final LazyContentDescriptionProvider provider) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.4
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(host, action, args);
                if (AccessibilityUtil.this.isAccessibilityFocusAction(action)) {
                    AccessibilityManager accessibilityManager = AccessibilityUtil.this.accessibilityManager;
                    AccessibilityUtil accessibilityUtil = AccessibilityUtil.this;
                    View view2 = view;
                    accessibilityManager.sendAccessibilityEvent(accessibilityUtil.createAccessibilityEvent(view2, provider.getDescription(view2.getContext())));
                }
                return zPerformAccessibilityAction;
            }
        });
    }

    public void preAnnounceAccessibilityWithDelegates(final View view, final LazyContentDescriptionProvider provider) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.5
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int action, Bundle args) {
                if (AccessibilityUtil.this.isAccessibilityFocusAction(action)) {
                    AccessibilityUtil.this.accessibilityManager.sendAccessibilityEvent(AccessibilityUtil.this.createAccessibilityEvent(view2, provider.getDescription(view2.getContext()), true));
                }
                return super.performAccessibilityAction(view2, action, args);
            }
        });
    }

    public void preAnnounceAccessibilityWithDelegates(final View view, final String contentDescription) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.6
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int action, Bundle args) {
                if (AccessibilityUtil.this.isAccessibilityFocusAction(action)) {
                    AccessibilityUtil.this.accessibilityManager.sendAccessibilityEvent(AccessibilityUtil.this.createAccessibilityEvent(view2, contentDescription, true));
                }
                return super.performAccessibilityAction(view2, action, args);
            }
        });
    }

    public AccessibilityEvent createAccessibilityEvent(View view, String contentDescription) {
        return createAccessibilityEvent(view, contentDescription, false);
    }

    public AccessibilityEvent createAccessibilityEvent(View view, String contentDescription, boolean prepend) {
        Context context = view.getContext();
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(getEventTypeBySDK());
        accessibilityEventObtain.setClassName(getClass().getName());
        accessibilityEventObtain.setPackageName(context.getPackageName());
        if (prepend) {
            accessibilityEventObtain.getText().add(0, contentDescription);
        } else {
            accessibilityEventObtain.getText().add(contentDescription);
        }
        accessibilityEventObtain.setSource(view);
        return accessibilityEventObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAccessibilityFocusAction(int action) {
        return isVoiceOverEnabled() && 64 == action;
    }

    public void sendPostDelayForFocus(final View view, int delay) {
        if (isScreenReaderEnabled()) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.AccessibilityUtil$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibilityUtil.lambda$sendPostDelayForFocus$0(view);
                }
            }, delay);
        }
    }

    static /* synthetic */ void lambda$sendPostDelayForFocus$0(View view) {
        if (view != null) {
            view.sendAccessibilityEvent(8);
        }
    }

    public void sendPostForFocus(final View view) {
        sendPostDelayForFocus(view, 0);
    }

    public boolean isScreenReaderEnabled() {
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public static void addAmountSuffix(View view, int pluralId, int guestNumber) {
        Context context = view.getContext();
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        if (view.getContentDescription() != null) {
            contentDescriptionBuilder.appendWithSeparator(view.getContentDescription().toString());
        }
        contentDescriptionBuilder.appendWithSeparator(String.format(context.getResources().getQuantityString(pluralId, guestNumber), Integer.valueOf(guestNumber)));
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    public static void addItemNumberSuffix(View view, int itemId, int position, int total) {
        addItemNumberSuffix(view, itemId, position, total, -1);
    }

    public static void addItemNumberSuffix(View view, int itemId, int position, int total, int suffixId) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        if (view.getContentDescription() != null) {
            contentDescriptionBuilder.appendWithSeparator(view.getContentDescription().toString());
        }
        contentDescriptionBuilder.appendWithSeparator(itemId).appendPosition(position, total);
        if (suffixId > 0) {
            contentDescriptionBuilder.appendWithSeparator(suffixId);
        }
        view.setContentDescription(contentDescriptionBuilder.toString());
    }
}
