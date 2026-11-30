package com.disney.wdpro.facility.flex;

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
import androidx.core.view.r0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.accessibility.g;
import com.google.android.material.tabs.TabLayout;
import h80.l;
import java.util.HashMap;
import java.util.Map;
import y4.j;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private static final int FIRST_POSITION = 0;
    private static b instance;
    private final AccessibilityManager accessibilityManager;
    private final Map<String, AccessibilityManager.TouchExplorationStateChangeListener> listeners = new HashMap();

    class a extends androidx.core.view.a {
        final /* synthetic */ Boolean val$isHeading;

        a(Boolean bool) {
            this.val$isHeading = bool;
        }

        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.E0(this.val$isHeading.booleanValue());
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            CharSequence contentDescription = view.getContentDescription();
            if (TextUtils.isEmpty(contentDescription)) {
                return;
            }
            accessibilityEvent.getText().add(contentDescription);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.b$b, reason: collision with other inner class name */
    class C0019b extends androidx.core.view.a {
        C0019b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            CharSequence contentDescription = view.getContentDescription();
            if (TextUtils.isEmpty(contentDescription)) {
                return;
            }
            accessibilityEvent.getText().add(contentDescription);
        }
    }

    class c extends View.AccessibilityDelegate {
        final /* synthetic */ String val$contentDescription;
        final /* synthetic */ View val$view;

        c(View view, String str) {
            this.val$view = view;
            this.val$contentDescription = str;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            boolean zPerformAccessibilityAction = super.performAccessibilityAction(view, i, bundle);
            if (b.this.v(i)) {
                b.this.accessibilityManager.sendAccessibilityEvent(b.this.o(this.val$view, this.val$contentDescription));
            }
            return zPerformAccessibilityAction;
        }
    }

    class d extends View.AccessibilityDelegate {
        final /* synthetic */ g val$provider;
        final /* synthetic */ View val$view;

        d(View view, g gVar) {
            this.val$view = view;
            this.val$provider = gVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            boolean zPerformAccessibilityAction = super.performAccessibilityAction(view, i, bundle);
            if (b.this.v(i)) {
                AccessibilityManager accessibilityManager = b.this.accessibilityManager;
                b bVar = b.this;
                View view2 = this.val$view;
                accessibilityManager.sendAccessibilityEvent(bVar.o(view2, this.val$provider.getDescription(view2.getContext())));
            }
            return zPerformAccessibilityAction;
        }
    }

    public static class e extends androidx.core.view.a {
        private Context context;
        private String hint = null;
        private int hintId;

        public e(Context context, int i) {
            this.context = context;
            this.hintId = i;
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32768) {
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
                String strR = b.r(this.context, view);
                int i = l.accessibility_hint_separator;
                if (this.hint != null) {
                    dVar.d(strR, i).d(this.hint, i);
                } else {
                    dVar.d(strR, i).d(m.a(this.context.getString(this.hintId)), i);
                }
                accessibilityEvent.setContentDescription(dVar.toString());
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    private b(Context context) {
        this.accessibilityManager = q(context);
    }

    public static void C(View view, String... strArr) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        for (String str : strArr) {
            dVar.m(str);
        }
        view.setContentDescription(dVar.toString());
    }

    public static void D(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f tabAt = tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.k() != null) {
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(tabLayout.getContext());
                dVar.m(tabAt.k().toString()).i(l.cb_accessibility_tab_suffix).j(i + 1, tabCount);
                tabAt.o(dVar.toString());
            }
        }
    }

    public static void E(TextView textView, Spannable spannable, Boolean bool) {
        textView.setContentDescription(spannable);
        if (textView.getText() == null || TextUtils.isEmpty(textView.getText().toString())) {
            textView.setAccessibilityHeading(false);
            textView.setImportantForAccessibility(2);
        } else {
            textView.setAccessibilityHeading(bool.booleanValue());
            textView.setImportantForAccessibility(1);
        }
        r0.n0(textView, new C0019b());
    }

    public static void F(TextView textView, String str) {
        G(textView, str, Boolean.FALSE);
    }

    public static void G(TextView textView, String str, Boolean bool) {
        textView.setContentDescription(str);
        r0.n0(textView, new a(bool));
    }

    public static void H(Activity activity, String str) {
        activity.setTitle(str);
    }

    public static /* synthetic */ void a(View view) {
        if (view != null) {
            view.sendAccessibilityEvent(8);
        }
    }

    public static View d(View view) {
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
        return view;
    }

    public static void e(View view, int i, int i2) {
        Context context = view.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        if (view.getContentDescription() != null) {
            dVar.m(view.getContentDescription().toString());
        }
        dVar.m(String.format(context.getResources().getQuantityString(i, i2), Integer.valueOf(i2)));
        view.setContentDescription(dVar.toString());
    }

    public static void f(View view, int i) {
        g(view, i, false);
    }

    public static void g(View view, int i, boolean z) {
        i(view, null, i, z);
    }

    public static void h(View view, String str) {
        j(view, str, false);
    }

    private static void i(View view, String str, int i, boolean z) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        if (str != null) {
            dVar.f(str);
        } else {
            dVar.a(i);
        }
        dVar.a(l.accessibility_button_suffix);
        if (z) {
            dVar.i(l.accessibility_selected);
        }
        view.setContentDescription(dVar.toString());
    }

    public static void j(View view, String str, boolean z) {
        i(view, str, -1, z);
    }

    public static void k(View view, int i, int i2, int i3) {
        l(view, i, i2, i3, -1);
    }

    public static void l(View view, int i, int i2, int i3, int i4) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        if (view.getContentDescription() != null) {
            dVar.m(view.getContentDescription().toString());
        }
        dVar.k(i).j(i2, i3);
        if (i4 > 0) {
            dVar.k(i4);
        }
        view.setContentDescription(dVar.toString());
    }

    private AccessibilityManager q(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static String r(Context context, View view) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setImportantForAccessibility(2);
                String strS = s(childAt);
                if (!TextUtils.isEmpty(strS)) {
                    dVar.m(strS);
                }
            }
        } else {
            dVar.m(s(view));
        }
        return dVar.toString();
    }

    public static String s(View view) {
        CharSequence contentDescription = view.getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            return contentDescription.toString();
        }
        if (view instanceof TextView) {
            return ((TextView) view).getText().toString();
        }
        return null;
    }

    private static int t() {
        return 16384;
    }

    public static b u(Context context) {
        if (instance == null) {
            instance = new b(context);
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v(int i) {
        return z() && 64 == i;
    }

    public void A(final View view, int i) {
        if (x()) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(view);
                }
            }, i);
        }
    }

    public void B(View view) {
        A(view, 0);
    }

    public void m(View view, g gVar) {
        view.setAccessibilityDelegate(new d(view, gVar));
    }

    public void n(View view, String str) {
        view.setAccessibilityDelegate(new c(view, str));
    }

    public AccessibilityEvent o(View view, String str) {
        return p(view, str, false);
    }

    public AccessibilityEvent p(View view, String str, boolean z) {
        Context context = view.getContext();
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(t());
        accessibilityEventObtain.setClassName(getClass().getName());
        accessibilityEventObtain.setPackageName(context.getPackageName());
        if (z) {
            accessibilityEventObtain.getText().add(0, str);
        } else {
            accessibilityEventObtain.getText().add(str);
        }
        accessibilityEventObtain.setSource(view);
        return accessibilityEventObtain;
    }

    public boolean w() {
        return this.accessibilityManager.isEnabled();
    }

    public boolean x() {
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean y() {
        return this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean z() {
        return w() && y();
    }
}
