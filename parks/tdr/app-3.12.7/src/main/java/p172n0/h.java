package p172n0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f48674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48675b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48676c = -1;

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f48677A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final a f48678B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final a f48679C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f48680D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final a f48681E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final a f48682F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final a f48683G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final a f48684H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final a f48685I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final a f48686J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final a f48687K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a f48688L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a f48689M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final a f48690N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final a f48691O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final a f48692P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a f48693Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final a f48694R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public static final a f48695S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a f48696T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final a f48697U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final a f48698V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f48699e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f48700f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f48701g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f48702h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f48703i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f48704j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f48705k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f48706l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f48707m = new a(256, (CharSequence) null, (Class<? extends k.a>) k.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f48708n = new a(512, (CharSequence) null, (Class<? extends k.a>) k.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f48709o = new a(1024, (CharSequence) null, (Class<? extends k.a>) k.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f48710p = new a(2048, (CharSequence) null, (Class<? extends k.a>) k.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f48711q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f48712r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f48713s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f48714t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f48715u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f48716v = new a(131072, (CharSequence) null, (Class<? extends k.a>) k.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f48717w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f48718x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f48719y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f48720z = new a(2097152, (CharSequence) null, (Class<? extends k.a>) k.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f48722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends k.a> f48723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final k f48724d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f48677A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f48678B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, k.e.class);
            f48679C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f48680D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f48681E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f48682F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f48683G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            f48684H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            f48685I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            f48686J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            f48687K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f48688L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, k.f.class);
            f48689M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, k.d.class);
            f48690N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            f48691O = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            f48692P = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, R.id.accessibilityActionPressAndHold, null, null, null);
            f48693Q = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, R.id.accessibilityActionImeEnter, null, null, null);
            f48694R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f48695S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f48696T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f48697U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f48698V = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, k kVar) {
            return new a(null, this.f48722b, charSequence, kVar, this.f48723c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f48721a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f48721a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f48724d == null) {
                return false;
            }
            Class<? extends k.a> cls = this.f48723c;
            k.a aVar = null;
            if (cls != null) {
                try {
                    k.a aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e10) {
                        e = e10;
                        aVar = aVarNewInstance;
                        Class<? extends k.a> cls2 = this.f48723c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return this.f48724d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f48721a;
            if (obj2 == null) {
                return aVar.f48721a == null;
            }
            return obj2.equals(aVar.f48721a);
        }

        public int hashCode() {
            Object obj = this.f48721a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strG = h.g(this.f48722b);
            if (strG.equals("ACTION_UNKNOWN") && c() != null) {
                strG = c().toString();
            }
            sb2.append(strG);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, k kVar) {
            this(null, i10, charSequence, kVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends k.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, k kVar, Class<? extends k.a> cls) {
            this.f48722b = i10;
            this.f48724d = kVar;
            if (obj == null) {
                this.f48721a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f48721a = obj;
            }
            this.f48723c = cls;
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48725a;

        e(Object obj) {
            this.f48725a = obj;
        }

        public static e a(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48726a;

        f(Object obj) {
            this.f48726a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    private h(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f48674a = accessibilityNodeInfo;
    }

    private boolean A() {
        return !e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public static h F0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new h(accessibilityNodeInfo);
    }

    public static h S() {
        return F0(AccessibilityNodeInfo.obtain());
    }

    public static h T(View view) {
        return F0(AccessibilityNodeInfo.obtain(view));
    }

    public static h U(h hVar) {
        return F0(AccessibilityNodeInfo.obtain(hVar.f48674a));
    }

    private List<Integer> e(String str) {
        ArrayList<Integer> integerArrayList = this.f48674a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f48674a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String g(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean i(int i10) {
        Bundle bundleS = s();
        return bundleS != null && (bundleS.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] o(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public void A0(CharSequence charSequence) {
        b.b(this.f48674a, charSequence);
    }

    public boolean B() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f48674a) : i(64);
    }

    public void B0(CharSequence charSequence) {
        this.f48674a.setText(charSequence);
    }

    public boolean C() {
        return this.f48674a.isCheckable();
    }

    public void C0(View view) {
        this.f48674a.setTraversalAfter(view);
    }

    public boolean D() {
        return this.f48674a.isChecked();
    }

    public void D0(boolean z10) {
        this.f48674a.setVisibleToUser(z10);
    }

    public boolean E() {
        return this.f48674a.isClickable();
    }

    public AccessibilityNodeInfo E0() {
        return this.f48674a;
    }

    public boolean F() {
        return this.f48674a.isContextClickable();
    }

    public boolean G() {
        return this.f48674a.isEnabled();
    }

    public boolean H() {
        return this.f48674a.isFocusable();
    }

    public boolean I() {
        return this.f48674a.isFocused();
    }

    public boolean J() {
        return i(67108864);
    }

    public boolean K() {
        return this.f48674a.isImportantForAccessibility();
    }

    public boolean L() {
        return this.f48674a.isLongClickable();
    }

    public boolean M() {
        return this.f48674a.isPassword();
    }

    public boolean N() {
        return this.f48674a.isScrollable();
    }

    public boolean O() {
        return this.f48674a.isSelected();
    }

    public boolean P() {
        return this.f48674a.isShowingHintText();
    }

    public boolean Q() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f48674a) : i(8388608);
    }

    public boolean R() {
        return this.f48674a.isVisibleToUser();
    }

    public boolean V(int i10, Bundle bundle) {
        return this.f48674a.performAction(i10, bundle);
    }

    public boolean X(a aVar) {
        return this.f48674a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f48721a);
    }

    public void Y(boolean z10) {
        this.f48674a.setAccessibilityFocused(z10);
    }

    @Deprecated
    public void Z(Rect rect) {
        this.f48674a.setBoundsInParent(rect);
    }

    public void a(int i10) {
        this.f48674a.addAction(i10);
    }

    public void a0(Rect rect) {
        this.f48674a.setBoundsInScreen(rect);
    }

    public void b(a aVar) {
        this.f48674a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f48721a);
    }

    public void b0(boolean z10) {
        this.f48674a.setCheckable(z10);
    }

    public void c(View view, int i10) {
        this.f48674a.addChild(view, i10);
    }

    public void c0(boolean z10) {
        this.f48674a.setChecked(z10);
    }

    public void d0(CharSequence charSequence) {
        this.f48674a.setClassName(charSequence);
    }

    public void e0(boolean z10) {
        this.f48674a.setClickable(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f48674a;
        if (accessibilityNodeInfo == null) {
            if (hVar.f48674a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(hVar.f48674a)) {
            return false;
        }
        return this.f48676c == hVar.f48676c && this.f48675b == hVar.f48675b;
    }

    public List<a> f() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f48674a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public void f0(Object obj) {
        this.f48674a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f48725a);
    }

    public void g0(Object obj) {
        this.f48674a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f48726a);
    }

    @Deprecated
    public int h() {
        return this.f48674a.getActions();
    }

    public void h0(CharSequence charSequence) {
        this.f48674a.setContentDescription(charSequence);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f48674a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(boolean z10) {
        this.f48674a.setDismissable(z10);
    }

    @Deprecated
    public void j(Rect rect) {
        this.f48674a.getBoundsInParent(rect);
    }

    public void j0(boolean z10) {
        this.f48674a.setEnabled(z10);
    }

    public void k(Rect rect) {
        this.f48674a.getBoundsInScreen(rect);
    }

    public void k0(CharSequence charSequence) {
        this.f48674a.setError(charSequence);
    }

    public void l(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f48674a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f48674a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void l0(boolean z10) {
        this.f48674a.setFocusable(z10);
    }

    public int m() {
        return this.f48674a.getChildCount();
    }

    public void m0(boolean z10) {
        this.f48674a.setFocused(z10);
    }

    public CharSequence n() {
        return this.f48674a.getClassName();
    }

    public void n0(boolean z10) {
        this.f48674a.setHeading(z10);
    }

    public void o0(CharSequence charSequence) {
        this.f48674a.setHintText(charSequence);
    }

    public CharSequence p() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f48674a) : this.f48674a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void p0(View view) {
        this.f48674a.setLabelFor(view);
    }

    public CharSequence q() {
        return this.f48674a.getContentDescription();
    }

    public void q0(int i10) {
        this.f48674a.setMaxTextLength(i10);
    }

    public CharSequence r() {
        return this.f48674a.getError();
    }

    public void r0(CharSequence charSequence) {
        this.f48674a.setPackageName(charSequence);
    }

    public Bundle s() {
        return this.f48674a.getExtras();
    }

    public void s0(CharSequence charSequence) {
        this.f48674a.setPaneTitle(charSequence);
    }

    public int t() {
        return this.f48674a.getMaxTextLength();
    }

    public void t0(View view) {
        this.f48675b = -1;
        this.f48674a.setParent(view);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        j(rect);
        sb2.append("; boundsInParent: " + rect);
        k(rect);
        sb2.append("; boundsInScreen: " + rect);
        l(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(u());
        sb2.append("; className: ");
        sb2.append(n());
        sb2.append("; text: ");
        sb2.append(w());
        sb2.append("; error: ");
        sb2.append(r());
        sb2.append("; maxTextLength: ");
        sb2.append(t());
        sb2.append("; stateDescription: ");
        sb2.append(v());
        sb2.append("; contentDescription: ");
        sb2.append(q());
        sb2.append("; tooltipText: ");
        sb2.append(x());
        sb2.append("; viewIdResName: ");
        sb2.append(z());
        sb2.append("; uniqueId: ");
        sb2.append(y());
        sb2.append("; checkable: ");
        sb2.append(C());
        sb2.append("; checked: ");
        sb2.append(D());
        sb2.append("; focusable: ");
        sb2.append(H());
        sb2.append("; focused: ");
        sb2.append(I());
        sb2.append("; selected: ");
        sb2.append(O());
        sb2.append("; clickable: ");
        sb2.append(E());
        sb2.append("; longClickable: ");
        sb2.append(L());
        sb2.append("; contextClickable: ");
        sb2.append(F());
        sb2.append("; enabled: ");
        sb2.append(G());
        sb2.append("; password: ");
        sb2.append(M());
        sb2.append("; scrollable: " + N());
        sb2.append("; containerTitle: ");
        sb2.append(p());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(J());
        sb2.append("; importantForAccessibility: ");
        sb2.append(K());
        sb2.append("; visible: ");
        sb2.append(R());
        sb2.append("; isTextSelectable: ");
        sb2.append(Q());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(B());
        sb2.append("; [");
        List<a> listF = f();
        for (int i10 = 0; i10 < listF.size(); i10++) {
            a aVar = listF.get(i10);
            String strG = g(aVar.b());
            if (strG.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strG = aVar.c().toString();
            }
            sb2.append(strG);
            if (i10 != listF.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f48674a.getPackageName();
    }

    public void u0(View view, int i10) {
        this.f48675b = i10;
        this.f48674a.setParent(view, i10);
    }

    public CharSequence v() {
        return b.a(this.f48674a);
    }

    public void v0(CharSequence charSequence) {
        this.f48674a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public CharSequence w() {
        if (!A()) {
            return this.f48674a.getText();
        }
        List<Integer> listE = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listE2 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listE3 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listE4 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f48674a.getText(), 0, this.f48674a.getText().length()));
        for (int i10 = 0; i10 < listE.size(); i10++) {
            spannableString.setSpan(new p172n0.a(listE4.get(i10).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listE.get(i10).intValue(), listE2.get(i10).intValue(), listE3.get(i10).intValue());
        }
        return spannableString;
    }

    public void w0(boolean z10) {
        this.f48674a.setScreenReaderFocusable(z10);
    }

    public CharSequence x() {
        return this.f48674a.getTooltipText();
    }

    public void x0(boolean z10) {
        this.f48674a.setScrollable(z10);
    }

    public String y() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f48674a) : this.f48674a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void y0(boolean z10) {
        this.f48674a.setShowingHintText(z10);
    }

    public String z() {
        return this.f48674a.getViewIdResourceName();
    }

    public void z0(View view, int i10) {
        this.f48676c = i10;
        this.f48674a.setSource(view, i10);
    }

    @Deprecated
    public void W() {
    }

    public void d(CharSequence charSequence, View view) {
    }
}
