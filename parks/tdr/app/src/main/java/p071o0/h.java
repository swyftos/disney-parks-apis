package p071o0;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f19080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19081b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19082c = -1;

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f19083A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final a f19084B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final a f19085C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f19086D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final a f19087E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final a f19088F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final a f19089G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final a f19090H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final a f19091I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final a f19092J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final a f19093K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a f19094L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a f19095M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final a f19096N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final a f19097O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final a f19098P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a f19099Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final a f19100R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public static final a f19101S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a f19102T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final a f19103U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final a f19104V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f19105e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f19106f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f19107g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f19108h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f19109i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f19110j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f19111k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f19112l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f19113m = new a(256, (CharSequence) null, (Class<? extends k.a>) k.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f19114n = new a(512, (CharSequence) null, (Class<? extends k.a>) k.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f19115o = new a(1024, (CharSequence) null, (Class<? extends k.a>) k.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f19116p = new a(2048, (CharSequence) null, (Class<? extends k.a>) k.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f19117q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f19118r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f19119s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f19120t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f19121u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f19122v = new a(131072, (CharSequence) null, (Class<? extends k.a>) k.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f19123w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f19124x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f19125y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f19126z = new a(2097152, (CharSequence) null, (Class<? extends k.a>) k.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f19127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends k.a> f19129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final k f19130d;

        static {
            int i5 = Build.VERSION.SDK_INT;
            f19083A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f19084B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, k.e.class);
            f19085C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f19086D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f19087E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f19088F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f19089G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            f19090H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            f19091I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            f19092J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            f19093K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f19094L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, k.f.class);
            f19095M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, k.d.class);
            f19096N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            f19097O = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            f19098P = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, R.id.accessibilityActionPressAndHold, null, null, null);
            f19099Q = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, R.id.accessibilityActionImeEnter, null, null, null);
            f19100R = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f19101S = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f19102T = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f19103U = new a(i5 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f19104V = new a(i5 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i5, CharSequence charSequence) {
            this(null, i5, charSequence, null, null);
        }

        public a a(CharSequence charSequence, k kVar) {
            return new a(null, this.f19128b, charSequence, kVar, this.f19129c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f19127a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f19127a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f19130d == null) {
                return false;
            }
            Class<? extends k.a> cls = this.f19129c;
            k.a aVar = null;
            if (cls != null) {
                try {
                    k.a aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e5) {
                        e = e5;
                        aVar = aVarNewInstance;
                        Class<? extends k.a> cls2 = this.f19129c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            }
            return this.f19130d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f19127a;
            if (obj2 == null) {
                return aVar.f19127a == null;
            }
            return obj2.equals(aVar.f19127a);
        }

        public int hashCode() {
            Object obj = this.f19127a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strG = h.g(this.f19128b);
            if (strG.equals("ACTION_UNKNOWN") && c() != null) {
                strG = c().toString();
            }
            sb.append(strG);
            return sb.toString();
        }

        public a(int i5, CharSequence charSequence, k kVar) {
            this(null, i5, charSequence, kVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i5, CharSequence charSequence, Class<? extends k.a> cls) {
            this(null, i5, charSequence, null, cls);
        }

        a(Object obj, int i5, CharSequence charSequence, k kVar, Class<? extends k.a> cls) {
            this.f19128b = i5;
            this.f19130d = kVar;
            if (obj == null) {
                this.f19127a = new AccessibilityNodeInfo.AccessibilityAction(i5, charSequence);
            } else {
                this.f19127a = obj;
            }
            this.f19129c = cls;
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
        final Object f19131a;

        e(Object obj) {
            this.f19131a = obj;
        }

        public static e a(int i5, int i6, boolean z4, int i7) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i5, i6, z4, i7));
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f19132a;

        f(Object obj) {
            this.f19132a = obj;
        }

        public static f a(int i5, int i6, int i7, int i8, boolean z4, boolean z5) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i5, i6, i7, i8, z4, z5));
        }
    }

    private h(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f19080a = accessibilityNodeInfo;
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
        return F0(AccessibilityNodeInfo.obtain(hVar.f19080a));
    }

    private List<Integer> e(String str) {
        ArrayList<Integer> integerArrayList = this.f19080a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f19080a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String g(int i5) {
        if (i5 == 1) {
            return "ACTION_FOCUS";
        }
        if (i5 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i5) {
            case 4:
                return "ACTION_SELECT";
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                switch (i5) {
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
                        switch (i5) {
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
                                switch (i5) {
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

    private boolean i(int i5) {
        Bundle bundleS = s();
        return bundleS != null && (bundleS.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i5) == i5;
    }

    public static ClickableSpan[] o(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public void A0(CharSequence charSequence) {
        b.b(this.f19080a, charSequence);
    }

    public boolean B() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f19080a) : i(64);
    }

    public void B0(CharSequence charSequence) {
        this.f19080a.setText(charSequence);
    }

    public boolean C() {
        return this.f19080a.isCheckable();
    }

    public void C0(View view) {
        this.f19080a.setTraversalAfter(view);
    }

    public boolean D() {
        return this.f19080a.isChecked();
    }

    public void D0(boolean z4) {
        this.f19080a.setVisibleToUser(z4);
    }

    public boolean E() {
        return this.f19080a.isClickable();
    }

    public AccessibilityNodeInfo E0() {
        return this.f19080a;
    }

    public boolean F() {
        return this.f19080a.isContextClickable();
    }

    public boolean G() {
        return this.f19080a.isEnabled();
    }

    public boolean H() {
        return this.f19080a.isFocusable();
    }

    public boolean I() {
        return this.f19080a.isFocused();
    }

    public boolean J() {
        return i(67108864);
    }

    public boolean K() {
        return this.f19080a.isImportantForAccessibility();
    }

    public boolean L() {
        return this.f19080a.isLongClickable();
    }

    public boolean M() {
        return this.f19080a.isPassword();
    }

    public boolean N() {
        return this.f19080a.isScrollable();
    }

    public boolean O() {
        return this.f19080a.isSelected();
    }

    public boolean P() {
        return this.f19080a.isShowingHintText();
    }

    public boolean Q() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f19080a) : i(8388608);
    }

    public boolean R() {
        return this.f19080a.isVisibleToUser();
    }

    public boolean V(int i5, Bundle bundle) {
        return this.f19080a.performAction(i5, bundle);
    }

    public boolean X(a aVar) {
        return this.f19080a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f19127a);
    }

    public void Y(boolean z4) {
        this.f19080a.setAccessibilityFocused(z4);
    }

    @Deprecated
    public void Z(Rect rect) {
        this.f19080a.setBoundsInParent(rect);
    }

    public void a(int i5) {
        this.f19080a.addAction(i5);
    }

    public void a0(Rect rect) {
        this.f19080a.setBoundsInScreen(rect);
    }

    public void b(a aVar) {
        this.f19080a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f19127a);
    }

    public void b0(boolean z4) {
        this.f19080a.setCheckable(z4);
    }

    public void c(View view, int i5) {
        this.f19080a.addChild(view, i5);
    }

    public void c0(boolean z4) {
        this.f19080a.setChecked(z4);
    }

    public void d0(CharSequence charSequence) {
        this.f19080a.setClassName(charSequence);
    }

    public void e0(boolean z4) {
        this.f19080a.setClickable(z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f19080a;
        if (accessibilityNodeInfo == null) {
            if (hVar.f19080a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(hVar.f19080a)) {
            return false;
        }
        return this.f19082c == hVar.f19082c && this.f19081b == hVar.f19081b;
    }

    public List<a> f() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f19080a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new a(actionList.get(i5)));
        }
        return arrayList;
    }

    public void f0(Object obj) {
        this.f19080a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f19131a);
    }

    public void g0(Object obj) {
        this.f19080a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f19132a);
    }

    @Deprecated
    public int h() {
        return this.f19080a.getActions();
    }

    public void h0(CharSequence charSequence) {
        this.f19080a.setContentDescription(charSequence);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f19080a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(boolean z4) {
        this.f19080a.setDismissable(z4);
    }

    @Deprecated
    public void j(Rect rect) {
        this.f19080a.getBoundsInParent(rect);
    }

    public void j0(boolean z4) {
        this.f19080a.setEnabled(z4);
    }

    public void k(Rect rect) {
        this.f19080a.getBoundsInScreen(rect);
    }

    public void k0(CharSequence charSequence) {
        this.f19080a.setError(charSequence);
    }

    public void l(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f19080a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f19080a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void l0(boolean z4) {
        this.f19080a.setFocusable(z4);
    }

    public int m() {
        return this.f19080a.getChildCount();
    }

    public void m0(boolean z4) {
        this.f19080a.setFocused(z4);
    }

    public CharSequence n() {
        return this.f19080a.getClassName();
    }

    public void n0(boolean z4) {
        this.f19080a.setHeading(z4);
    }

    public void o0(CharSequence charSequence) {
        this.f19080a.setHintText(charSequence);
    }

    public CharSequence p() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f19080a) : this.f19080a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void p0(View view) {
        this.f19080a.setLabelFor(view);
    }

    public CharSequence q() {
        return this.f19080a.getContentDescription();
    }

    public void q0(int i5) {
        this.f19080a.setMaxTextLength(i5);
    }

    public CharSequence r() {
        return this.f19080a.getError();
    }

    public void r0(CharSequence charSequence) {
        this.f19080a.setPackageName(charSequence);
    }

    public Bundle s() {
        return this.f19080a.getExtras();
    }

    public void s0(CharSequence charSequence) {
        this.f19080a.setPaneTitle(charSequence);
    }

    public int t() {
        return this.f19080a.getMaxTextLength();
    }

    public void t0(View view) {
        this.f19081b = -1;
        this.f19080a.setParent(view);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        j(rect);
        sb.append("; boundsInParent: " + rect);
        k(rect);
        sb.append("; boundsInScreen: " + rect);
        l(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(u());
        sb.append("; className: ");
        sb.append(n());
        sb.append("; text: ");
        sb.append(w());
        sb.append("; error: ");
        sb.append(r());
        sb.append("; maxTextLength: ");
        sb.append(t());
        sb.append("; stateDescription: ");
        sb.append(v());
        sb.append("; contentDescription: ");
        sb.append(q());
        sb.append("; tooltipText: ");
        sb.append(x());
        sb.append("; viewIdResName: ");
        sb.append(z());
        sb.append("; uniqueId: ");
        sb.append(y());
        sb.append("; checkable: ");
        sb.append(C());
        sb.append("; checked: ");
        sb.append(D());
        sb.append("; focusable: ");
        sb.append(H());
        sb.append("; focused: ");
        sb.append(I());
        sb.append("; selected: ");
        sb.append(O());
        sb.append("; clickable: ");
        sb.append(E());
        sb.append("; longClickable: ");
        sb.append(L());
        sb.append("; contextClickable: ");
        sb.append(F());
        sb.append("; enabled: ");
        sb.append(G());
        sb.append("; password: ");
        sb.append(M());
        sb.append("; scrollable: " + N());
        sb.append("; containerTitle: ");
        sb.append(p());
        sb.append("; granularScrollingSupported: ");
        sb.append(J());
        sb.append("; importantForAccessibility: ");
        sb.append(K());
        sb.append("; visible: ");
        sb.append(R());
        sb.append("; isTextSelectable: ");
        sb.append(Q());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(B());
        sb.append("; [");
        List<a> listF = f();
        for (int i5 = 0; i5 < listF.size(); i5++) {
            a aVar = listF.get(i5);
            String strG = g(aVar.b());
            if (strG.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strG = aVar.c().toString();
            }
            sb.append(strG);
            if (i5 != listF.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.f19080a.getPackageName();
    }

    public void u0(View view, int i5) {
        this.f19081b = i5;
        this.f19080a.setParent(view, i5);
    }

    public CharSequence v() {
        return b.a(this.f19080a);
    }

    public void v0(CharSequence charSequence) {
        this.f19080a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public CharSequence w() {
        if (!A()) {
            return this.f19080a.getText();
        }
        List<Integer> listE = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listE2 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listE3 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listE4 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f19080a.getText(), 0, this.f19080a.getText().length()));
        for (int i5 = 0; i5 < listE.size(); i5++) {
            spannableString.setSpan(new p071o0.a(listE4.get(i5).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listE.get(i5).intValue(), listE2.get(i5).intValue(), listE3.get(i5).intValue());
        }
        return spannableString;
    }

    public void w0(boolean z4) {
        this.f19080a.setScreenReaderFocusable(z4);
    }

    public CharSequence x() {
        return this.f19080a.getTooltipText();
    }

    public void x0(boolean z4) {
        this.f19080a.setScrollable(z4);
    }

    public String y() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f19080a) : this.f19080a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void y0(boolean z4) {
        this.f19080a.setShowingHintText(z4);
    }

    public String z() {
        return this.f19080a.getViewIdResourceName();
    }

    public void z0(View view, int i5) {
        this.f19082c = i5;
        this.f19080a.setSource(view, i5);
    }

    @Deprecated
    public void W() {
    }

    public void d(CharSequence charSequence, View view) {
    }
}
