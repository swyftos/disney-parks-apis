package com.disney.wdpro.support.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebViewClient;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.accessibility.LazyContentDescriptionProvider;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AccessibilityUtil {
    private static final int FIRST_POSITION = 0;
    private static AccessibilityUtil instance;
    private final AccessibilityManager accessibilityManager;
    private boolean popupShowUp = false;
    private final Map<String, AccessibilityManager.TouchExplorationStateChangeListener> listeners = new HashMap();

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AccessibilityUtil$2, reason: invalid class name */
    @NBSInstrumented
    class AnonymousClass2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$rootView;
        final /* synthetic */ String val$screenName;

        AnonymousClass2(View view, String str) {
            this.val$rootView = view;
            this.val$screenName = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$rootView.announceForAccessibility(this.val$screenName);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public interface AccessibilityStateChangeListener {
        void onTouchExplorationStateChanged(boolean z);
    }

    public interface DialogButtonCallback {
        void onNegativeButtonClick();
    }

    public static class HintAccessibilityDelegate extends AccessibilityDelegateCompat {
        private Context context;
        private int hintId;

        public HintAccessibilityDelegate(Context context, int i) {
            this.context = context;
            this.hintId = i;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32768) {
                ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
                String childrenContent = AccessibilityUtil.getChildrenContent(this.context, view);
                int i = R.string.accessibility_hint_separator;
                contentDescriptionBuilder.append(childrenContent, i).append(this.hintId, i);
                accessibilityEvent.setContentDescription(contentDescriptionBuilder.toString());
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    private AccessibilityUtil(Context context) {
        this.accessibilityManager = getAccessibilityManager(context);
    }

    public static void addButtonSuffix(View view, int i) {
        addButtonSuffix(view, i, false);
    }

    public static void addButtonSuffix(View view, int i, boolean z) {
        addButtonSuffix(view, null, i, z);
    }

    public static void addButtonSuffix(View view, String str) {
        addButtonSuffix(view, str, false);
    }

    private static void addButtonSuffix(View view, String str, int i, boolean z) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        if (str != null) {
            contentDescriptionBuilder.append(str);
        } else {
            contentDescriptionBuilder.append(i);
        }
        contentDescriptionBuilder.append(R.string.accessibility_button_suffix);
        if (z) {
            contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_selected);
        }
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    public static void addButtonSuffix(View view, String str, boolean z) {
        addButtonSuffix(view, str, -1, z);
    }

    public static void addHint(Context context, View view, int i) {
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        ViewCompat.setAccessibilityDelegate(view, new HintAccessibilityDelegate(context, i));
    }

    private AccessibilityManager getAccessibilityManager(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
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

    /* JADX INFO: Access modifiers changed from: private */
    public static int getEventTypeBySDK() {
        return 16384;
    }

    public static AccessibilityUtil getInstance(Context context) {
        if (instance == null) {
            instance = new AccessibilityUtil(context);
        }
        return instance;
    }

    public static void setAccessibilityDelegate(View view, final String str) {
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.10
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(str);
            }
        });
    }

    public static void setAccessibilityDelegate(View view, final String str, final String str2) {
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.11
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(str2);
                view2.setContentDescription(str);
            }
        });
    }

    public static void setCompositeViewContentDescription(View view, String... strArr) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        for (String str : strArr) {
            contentDescriptionBuilder.appendWithSeparator(str);
        }
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    public static void setTabsSuffix(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getText() != null) {
                ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(tabLayout.getContext());
                contentDescriptionBuilder.appendWithSeparator(tabAt.getText().toString()).appendWithSeparator(R.string.accessibility_tab_suffix).appendWithSeparator(String.valueOf(i + 1)).append(R.string.accessibility_of_suffix).append(String.valueOf(tabCount));
                tabAt.setContentDescription(contentDescriptionBuilder.toString());
            }
        }
    }

    public static void setTextViewContentDescription(TextView textView, String str) {
        textView.setContentDescription(str);
        textView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.3
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                CharSequence contentDescription = view.getContentDescription();
                if (TextUtils.isEmpty(contentDescription)) {
                    return;
                }
                accessibilityEvent.getText().add(contentDescription);
            }
        });
    }

    public static void setTitleAndAnnounceScreen(Activity activity, String str) {
        activity.setTitle(str);
    }

    public String addTouchExplorationListener(final AccessibilityStateChangeListener accessibilityStateChangeListener) {
        String string = UUID.randomUUID().toString();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.1
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public void onTouchExplorationStateChanged(boolean z) {
                accessibilityStateChangeListener.onTouchExplorationStateChanged(z);
            }
        };
        this.accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        this.listeners.put(string, touchExplorationStateChangeListener);
        return string;
    }

    public void announceAccessibilityWithDelegates(final View view, final LazyContentDescriptionProvider lazyContentDescriptionProvider) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.5
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(view2, i, bundle);
                int eventTypeBySDK = AccessibilityUtil.getEventTypeBySDK();
                Context context = view.getContext();
                AccessibilityManager accessibilityManager = AccessibilityUtil.this.accessibilityManager;
                if (AccessibilityUtil.this.isVoiceOverEnabled() && 64 == i) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(eventTypeBySDK);
                    accessibilityEventObtain.setClassName(getClass().getName());
                    accessibilityEventObtain.setPackageName(context.getPackageName());
                    accessibilityEventObtain.getText().add(lazyContentDescriptionProvider.getDescription(view.getContext()));
                    AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(view);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
                return zPerformAccessibilityAction;
            }
        });
    }

    public void announceAccessibilityWithDelegates(final View view, final String str) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.4
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(view2, i, bundle);
                int eventTypeBySDK = AccessibilityUtil.getEventTypeBySDK();
                Context context = view.getContext();
                AccessibilityManager accessibilityManager = AccessibilityUtil.this.accessibilityManager;
                if (AccessibilityUtil.this.isVoiceOverEnabled() && 64 == i) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(eventTypeBySDK);
                    accessibilityEventObtain.setClassName(getClass().getName());
                    accessibilityEventObtain.setPackageName(context.getPackageName());
                    accessibilityEventObtain.getText().add(str);
                    AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(view);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
                return zPerformAccessibilityAction;
            }
        });
    }

    public boolean isAccessibilityService() {
        return !this.accessibilityManager.getEnabledAccessibilityServiceList(1).isEmpty() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean isEnabled() {
        return this.accessibilityManager.isEnabled();
    }

    public boolean isScreenReaderEnabled() {
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean isTouchExplorationEnabled() {
        return this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean isVoiceOverEnabled() {
        return isEnabled() && isTouchExplorationEnabled();
    }

    public void preAnnounceAccessibilityWithDelegates(View view, final LazyContentDescriptionProvider lazyContentDescriptionProvider) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.6
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                int eventTypeBySDK = AccessibilityUtil.getEventTypeBySDK();
                Context context = view2.getContext();
                AccessibilityManager accessibilityManager = AccessibilityUtil.this.accessibilityManager;
                if (AccessibilityUtil.this.isVoiceOverEnabled() && 64 == i) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(eventTypeBySDK);
                    accessibilityEventObtain.setClassName(getClass().getName());
                    accessibilityEventObtain.setPackageName(context.getPackageName());
                    accessibilityEventObtain.getText().add(0, lazyContentDescriptionProvider.getDescription(view2.getContext()));
                    AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(view2);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
                return super.performAccessibilityAction(view2, i, bundle);
            }
        });
    }

    public void preAnnounceAccessibilityWithDelegates(View view, final String str) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.7
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                int eventTypeBySDK = AccessibilityUtil.getEventTypeBySDK();
                Context context = view2.getContext();
                AccessibilityManager accessibilityManager = AccessibilityUtil.this.accessibilityManager;
                if (AccessibilityUtil.this.isVoiceOverEnabled() && 64 == i) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(eventTypeBySDK);
                    accessibilityEventObtain.setClassName(getClass().getName());
                    accessibilityEventObtain.setPackageName(context.getPackageName());
                    accessibilityEventObtain.getText().add(0, str);
                    AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(view2);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
                return super.performAccessibilityAction(view2, i, bundle);
            }
        });
    }

    public void removeTouchExplorationListener(String str) {
        this.accessibilityManager.removeTouchExplorationStateChangeListener(this.listeners.get(str));
    }

    public void sendPostDelayForFocus(final View view, int i) {
        if (isScreenReaderEnabled()) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.8
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    view.sendAccessibilityEvent(8);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, i);
        }
    }

    public void sendPostForFocus(View view) {
        sendPostDelayForFocus(view, 0);
    }

    public void setPopupShowUpStatus(boolean z) {
        this.popupShowUp = z;
    }

    public void showAccessibilityDialog(final Context context, final DialogButtonCallback dialogButtonCallback) {
        if (this.popupShowUp) {
            dialogButtonCallback.onNegativeButtonClick();
        } else {
            new MulanStyleDialog.Builder(context).setMulanTitle(context.getString(R.string.accessibility_pop_up_title)).setMulanMessage(context.getString(R.string.accessibility_pop_up_content)).setMulanCancelable(true).setPositiveButton(context.getString(R.string.accessibility_pop_up_button_call_phone_text)).setNegativeButton(context.getString(R.string.accessibility_pop_up_button_continue_text)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.support.util.AccessibilityUtil.9
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                    dialogButtonCallback.onNegativeButtonClick();
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.setData(Uri.parse(BridgeWebViewClient.TEL_TYPE.concat(context.getString(R.string.service_phone_number))));
                    context.startActivity(intent);
                }
            }).show();
            this.popupShowUp = true;
        }
    }
}
