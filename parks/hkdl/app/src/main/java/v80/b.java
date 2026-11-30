package v80;

import android.app.Activity;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.q0;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class b {
    private static b instance;
    private final AccessibilityManager accessibilityManager;
    private final Map<String, AccessibilityManager.TouchExplorationStateChangeListener> listeners = new HashMap();

    class a extends androidx.core.view.a {
        final /* synthetic */ Boolean val$isHeading;

        a(Boolean bool) {
            this.val$isHeading = bool;
        }

        public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.C0(this.val$isHeading.booleanValue());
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

    /* JADX INFO: renamed from: v80.b$b, reason: collision with other inner class name */
    class C0062b extends androidx.core.view.a {
        C0062b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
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

    public static class c extends androidx.core.view.a {
        private Context context;
        private String hint = null;
        private int hintId;

        public c(Context context, int i) {
            this.context = context;
            this.hintId = i;
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32768) {
                k70.d dVar = new k70.d(this.context);
                String strI = b.i(this.context, view);
                int i = j70.l.accessibility_hint_separator;
                if (this.hint != null) {
                    dVar.c(strI, i).c(this.hint, i);
                } else {
                    dVar.c(strI, i).c(bp.m.a(this.context.getString(this.hintId)), i);
                }
                accessibilityEvent.setContentDescription(dVar.toString());
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    private b(Context context) {
        this.accessibilityManager = h(context);
    }

    public static /* synthetic */ void a(View view) {
        if (view != null) {
            view.sendAccessibilityEvent(8);
        }
    }

    public static View b(View view) {
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
        return view;
    }

    public static void c(View view, int i) {
        d(view, i, false);
    }

    public static void d(View view, int i, boolean z) {
        f(view, null, i, z);
    }

    public static void e(View view, String str) {
        g(view, str, false);
    }

    private static void f(View view, String str, int i, boolean z) {
        k70.d dVar = new k70.d(view.getContext());
        if (str != null) {
            dVar.e(str);
        } else {
            dVar.a(i);
        }
        dVar.a(j70.l.accessibility_button_suffix);
        if (z) {
            dVar.h(j70.l.accessibility_selected);
        }
        view.setContentDescription(dVar.toString());
    }

    public static void g(View view, String str, boolean z) {
        f(view, str, -1, z);
    }

    private AccessibilityManager h(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static String i(Context context, View view) {
        k70.d dVar = new k70.d(context);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setImportantForAccessibility(2);
                String strJ = j(childAt);
                if (!TextUtils.isEmpty(strJ)) {
                    dVar.l(strJ);
                }
            }
        } else {
            dVar.l(j(view));
        }
        return dVar.toString();
    }

    public static String j(View view) {
        CharSequence contentDescription = view.getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            return contentDescription.toString();
        }
        if (view instanceof TextView) {
            return ((TextView) view).getText().toString();
        }
        return null;
    }

    public static b k(Context context) {
        if (instance == null) {
            instance = new b(context);
        }
        return instance;
    }

    public static void r(View view, String... strArr) {
        k70.d dVar = new k70.d(view.getContext());
        for (String str : strArr) {
            dVar.l(str);
        }
        view.setContentDescription(dVar.toString());
    }

    public static void s(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f fVarB = tabLayout.B(i);
            if (fVarB != null && fVarB.j() != null) {
                k70.d dVar = new k70.d(tabLayout.getContext());
                dVar.l(fVarB.j().toString()).h(j70.l.cb_accessibility_tab_suffix).i(i + 1, tabCount);
                fVarB.n(dVar.toString());
            }
        }
    }

    public static void t(TextView textView, Spannable spannable, Boolean bool) {
        textView.setContentDescription(spannable);
        if (textView.getText() == null || TextUtils.isEmpty(textView.getText().toString())) {
            textView.setAccessibilityHeading(false);
            textView.setImportantForAccessibility(2);
        } else {
            textView.setAccessibilityHeading(bool.booleanValue());
            textView.setImportantForAccessibility(1);
        }
        q0.l0(textView, new C0062b());
    }

    public static void u(TextView textView, String str) {
        v(textView, str, Boolean.FALSE);
    }

    public static void v(TextView textView, String str, Boolean bool) {
        textView.setContentDescription(str);
        q0.l0(textView, new a(bool));
    }

    public static void w(Activity activity, String str) {
        activity.setTitle(str);
    }

    public boolean l() {
        return this.accessibilityManager.isEnabled();
    }

    public boolean m() {
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean n() {
        return this.accessibilityManager.isTouchExplorationEnabled();
    }

    public boolean o() {
        return l() && n();
    }

    public void p(final View view, int i) {
        if (m()) {
            view.postDelayed(new Runnable() { // from class: v80.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(view);
                }
            }, i);
        }
    }

    public void q(View view) {
        p(view, 0);
    }
}
