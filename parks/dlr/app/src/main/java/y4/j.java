package y4;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f22919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22920b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22921c = -1;

    public static class a {
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;
        public static final a W;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends m.a> f22946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final m f22947d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f22922e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f22923f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f22924g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f22925h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f22926i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f22927j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f22928k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f22929l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f22930m = new a(256, (CharSequence) null, (Class<? extends m.a>) m.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f22931n = new a(512, (CharSequence) null, (Class<? extends m.a>) m.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f22932o = new a(1024, (CharSequence) null, (Class<? extends m.a>) m.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f22933p = new a(2048, (CharSequence) null, (Class<? extends m.a>) m.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f22934q = new a(NotificationCompat.FLAG_BUBBLE, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22935r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f22936s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f22937t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f22938u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f22939v = new a(131072, (CharSequence) null, (Class<? extends m.a>) m.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f22940w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f22941x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f22942y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f22943z = new a(2097152, (CharSequence) null, (Class<? extends m.a>) m.h.class);
        public static final a A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        public static final a B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, m.e.class);
        public static final a C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        public static final a D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        public static final a E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        public static final a F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);

        static {
            int i6 = Build.VERSION.SDK_INT;
            G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, m.f.class);
            M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, m.d.class);
            N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            R = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            S = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            T = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            U = new a(i6 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            V = new a(i6 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
            W = new a(t4.c.a() ? f.a() : null, R.id.ALT, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public a a(CharSequence charSequence, m mVar) {
            return new a(null, this.f22945b, charSequence, mVar, this.f22946c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f22944a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f22944a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f22947d == null) {
                return false;
            }
            Class<? extends m.a> cls = this.f22946c;
            m.a aVar = null;
            if (cls != null) {
                try {
                    m.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception unused) {
                        aVar = aVarNewInstance;
                        Class<? extends m.a> cls2 = this.f22946c;
                        if (cls2 != null) {
                            cls2.getName();
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            return this.f22947d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f22944a;
            if (obj2 == null) {
                return aVar.f22944a == null;
            }
            return obj2.equals(aVar.f22944a);
        }

        public int hashCode() {
            Object obj = this.f22944a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strH = j.h(this.f22945b);
            if (strH.equals("ACTION_UNKNOWN") && c() != null) {
                strH = c().toString();
            }
            sb.append(strH);
            return sb.toString();
        }

        public a(int i6, CharSequence charSequence, m mVar) {
            this(null, i6, charSequence, mVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i6, CharSequence charSequence, Class<? extends m.a> cls) {
            this(null, i6, charSequence, null, cls);
        }

        a(Object obj, int i6, CharSequence charSequence, m mVar, Class<? extends m.a> cls) {
            this.f22945b = i6;
            this.f22947d = mVar;
            if (obj == null) {
                this.f22944a = new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence);
            } else {
                this.f22944a = obj;
            }
            this.f22946c = cls;
        }
    }

    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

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

        public static void e(AccessibilityNodeInfo accessibilityNodeInfo, boolean z5) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z5);
        }
    }

    private static class e {
        /* JADX INFO: Access modifiers changed from: private */
        public static int b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        public static int c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        public static CharSequence d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }
    }

    private static class f {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_EXTENDED_SELECTION;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22948a;

        g(Object obj) {
            this.f22948a = obj;
        }

        public static g d(int i6, int i7, boolean z5) {
            return new g(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z5));
        }

        public static g e(int i6, int i7, boolean z5, int i8) {
            return new g(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z5, i8));
        }

        public int a() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f22948a).getColumnCount();
        }

        public int b() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f22948a).getSelectionMode();
        }

        public boolean c() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f22948a).isHierarchical();
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22949a;

        h(Object obj) {
            this.f22949a = obj;
        }

        public static h a(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
            return new h(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z5, z6));
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22950a;

        i(Object obj) {
            this.f22950a = obj;
        }

        public static i a(int i6, float f6, float f7, float f8) {
            return new i(AccessibilityNodeInfo.RangeInfo.obtain(i6, f6, f7, f8));
        }
    }

    private j(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f22919a = accessibilityNodeInfo;
    }

    private boolean I() {
        return !f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public static j c0() {
        return j1(AccessibilityNodeInfo.obtain());
    }

    public static j d0(View view) {
        return j1(AccessibilityNodeInfo.obtain(view));
    }

    public static j e0(j jVar) {
        return j1(AccessibilityNodeInfo.obtain(jVar.f22919a));
    }

    private List<Integer> f(String str) {
        ArrayList<Integer> integerArrayList = this.f22919a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f22919a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String h(int i6) {
        if (i6 == 1) {
            return "ACTION_FOCUS";
        }
        if (i6 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i6) {
            case 4:
                return "ACTION_SELECT";
            case 8:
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
            case NotificationCompat.FLAG_BUBBLE /* 4096 */:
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
            default:
                switch (i6) {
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
                        switch (i6) {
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
                                switch (i6) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        switch (i6) {
                                            case R.id.accessibilityActionScrollInDirection:
                                                return "ACTION_SCROLL_IN_DIRECTION";
                                            case R.id.ALT:
                                                return "ACTION_SET_EXTENDED_SELECTION";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
        }
    }

    private boolean j(int i6) {
        Bundle bundleY = y();
        return bundleY != null && (bundleY.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6;
    }

    public static j j1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new j(accessibilityNodeInfo);
    }

    private void l0(int i6, boolean z5) {
        Bundle bundleY = y();
        if (bundleY != null) {
            int i7 = bundleY.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z5) {
                i6 = 0;
            }
            bundleY.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
        }
    }

    private String o() {
        int iN = n();
        if (iN == 1) {
            return "TRUE";
        }
        return iN == 2 ? "PARTIAL" : "FALSE";
    }

    public static ClickableSpan[] r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    static String x(int i6) {
        if (i6 == 0) {
            return "UNDEFINED";
        }
        if (i6 == 1) {
            return "COLLAPSED";
        }
        if (i6 != 2) {
            return i6 != 3 ? "UNKNOWN" : "FULL";
        }
        return "PARTIAL";
    }

    public int A() {
        return this.f22919a.getMovementGranularities();
    }

    public void A0(CharSequence charSequence) {
        this.f22919a.setError(charSequence);
    }

    public CharSequence B() {
        return this.f22919a.getPackageName();
    }

    public void B0(boolean z5) {
        this.f22919a.setFocusable(z5);
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f22919a) : this.f22919a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void C0(boolean z5) {
        this.f22919a.setFocused(z5);
    }

    public CharSequence D() {
        return Build.VERSION.SDK_INT >= 36 ? e.d(this.f22919a) : this.f22919a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    public void D0(boolean z5) {
        l0(67108864, z5);
    }

    public CharSequence E() {
        if (!I()) {
            return this.f22919a.getText();
        }
        List<Integer> listF = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listF2 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listF3 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listF4 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f22919a.getText(), 0, this.f22919a.getText().length()));
        for (int i6 = 0; i6 < listF.size(); i6++) {
            spannableString.setSpan(new y4.a(listF4.get(i6).intValue(), this, y().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listF.get(i6).intValue(), listF2.get(i6).intValue(), listF3.get(i6).intValue());
        }
        return spannableString;
    }

    public void E0(boolean z5) {
        this.f22919a.setHeading(z5);
    }

    public CharSequence F() {
        return this.f22919a.getTooltipText();
    }

    public void F0(CharSequence charSequence) {
        this.f22919a.setHintText(charSequence);
    }

    public String G() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f22919a) : this.f22919a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void G0(boolean z5) {
        this.f22919a.setImportantForAccessibility(z5);
    }

    public String H() {
        return this.f22919a.getViewIdResourceName();
    }

    public void H0(View view) {
        this.f22919a.setLabelFor(view);
    }

    public void I0(int i6) {
        this.f22919a.setLiveRegion(i6);
    }

    public boolean J() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f22919a) : j(64);
    }

    public void J0(boolean z5) {
        this.f22919a.setLongClickable(z5);
    }

    public boolean K() {
        return this.f22919a.isAccessibilityFocused();
    }

    public void K0(int i6) {
        this.f22919a.setMaxTextLength(i6);
    }

    public boolean L() {
        return this.f22919a.isCheckable();
    }

    public void L0(int i6) {
        this.f22919a.setMovementGranularities(i6);
    }

    @Deprecated
    public boolean M() {
        return this.f22919a.isChecked();
    }

    public void M0(CharSequence charSequence) {
        this.f22919a.setPackageName(charSequence);
    }

    public boolean N() {
        return this.f22919a.isClickable();
    }

    public void N0(CharSequence charSequence) {
        this.f22919a.setPaneTitle(charSequence);
    }

    public boolean O() {
        return this.f22919a.isContextClickable();
    }

    public void O0(View view) {
        this.f22920b = -1;
        this.f22919a.setParent(view);
    }

    public boolean P() {
        return this.f22919a.isEnabled();
    }

    public void P0(View view, int i6) {
        this.f22920b = i6;
        this.f22919a.setParent(view, i6);
    }

    public boolean Q() {
        return Build.VERSION.SDK_INT >= 36 ? e.e(this.f22919a) : this.f22919a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void Q0(boolean z5) {
        this.f22919a.setPassword(z5);
    }

    public boolean R() {
        return this.f22919a.isFocusable();
    }

    public void R0(i iVar) {
        this.f22919a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) iVar.f22950a);
    }

    public boolean S() {
        return this.f22919a.isFocused();
    }

    public void S0(CharSequence charSequence) {
        this.f22919a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean T() {
        return j(67108864);
    }

    public void T0(boolean z5) {
        this.f22919a.setScreenReaderFocusable(z5);
    }

    public boolean U() {
        return this.f22919a.isImportantForAccessibility();
    }

    public void U0(boolean z5) {
        this.f22919a.setScrollable(z5);
    }

    public boolean V() {
        return this.f22919a.isLongClickable();
    }

    public void V0(boolean z5) {
        this.f22919a.setSelected(z5);
    }

    public boolean W() {
        return this.f22919a.isPassword();
    }

    public void W0(boolean z5) {
        this.f22919a.setShowingHintText(z5);
    }

    public boolean X() {
        return this.f22919a.isScrollable();
    }

    public void X0(View view) {
        this.f22921c = -1;
        this.f22919a.setSource(view);
    }

    public boolean Y() {
        return this.f22919a.isSelected();
    }

    public void Y0(View view, int i6) {
        this.f22921c = i6;
        this.f22919a.setSource(view, i6);
    }

    public boolean Z() {
        return this.f22919a.isShowingHintText();
    }

    public void Z0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f22919a, charSequence);
        } else {
            this.f22919a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void a(int i6) {
        this.f22919a.addAction(i6);
    }

    public boolean a0() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f22919a) : j(8388608);
    }

    public void a1(CharSequence charSequence) {
        this.f22919a.setText(charSequence);
    }

    public void b(a aVar) {
        this.f22919a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f22944a);
    }

    public boolean b0() {
        return this.f22919a.isVisibleToUser();
    }

    public void b1(int i6, int i7) {
        this.f22919a.setTextSelection(i6, i7);
    }

    public void c(View view) {
        this.f22919a.addChild(view);
    }

    public void c1(View view) {
        this.f22919a.setTraversalAfter(view);
    }

    public void d(View view, int i6) {
        this.f22919a.addChild(view, i6);
    }

    public void d1(View view, int i6) {
        this.f22919a.setTraversalAfter(view, i6);
    }

    public void e(CharSequence charSequence, View view) {
    }

    public void e1(View view) {
        this.f22919a.setTraversalBefore(view);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f22919a;
        if (accessibilityNodeInfo == null) {
            if (jVar.f22919a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(jVar.f22919a)) {
            return false;
        }
        return this.f22921c == jVar.f22921c && this.f22920b == jVar.f22920b;
    }

    public boolean f0(int i6, Bundle bundle) {
        return this.f22919a.performAction(i6, bundle);
    }

    public void f1(View view, int i6) {
        this.f22919a.setTraversalBefore(view, i6);
    }

    public List<a> g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f22919a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new a(actionList.get(i6)));
        }
        return arrayList;
    }

    @Deprecated
    public void g0() {
    }

    public void g1(String str) {
        this.f22919a.setViewIdResourceName(str);
    }

    public boolean h0(a aVar) {
        return this.f22919a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f22944a);
    }

    public void h1(boolean z5) {
        this.f22919a.setVisibleToUser(z5);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f22919a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f22919a.getActions();
    }

    public void i0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.e(this.f22919a, z5);
        } else {
            l0(64, z5);
        }
    }

    public AccessibilityNodeInfo i1() {
        return this.f22919a;
    }

    public void j0(boolean z5) {
        this.f22919a.setAccessibilityFocused(z5);
    }

    @Deprecated
    public void k(Rect rect) {
        this.f22919a.getBoundsInParent(rect);
    }

    public void k0(List<String> list) {
        this.f22919a.setAvailableExtraData(list);
    }

    public void l(Rect rect) {
        this.f22919a.getBoundsInScreen(rect);
    }

    public void m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f22919a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f22919a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Deprecated
    public void m0(Rect rect) {
        this.f22919a.setBoundsInParent(rect);
    }

    public int n() {
        return Build.VERSION.SDK_INT >= 36 ? e.b(this.f22919a) : this.f22919a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f22919a.isChecked() ? 1 : 0);
    }

    public void n0(Rect rect) {
        this.f22919a.setBoundsInScreen(rect);
    }

    public void o0(boolean z5) {
        this.f22919a.setCheckable(z5);
    }

    public int p() {
        return this.f22919a.getChildCount();
    }

    @Deprecated
    public void p0(boolean z5) {
        this.f22919a.setChecked(z5);
    }

    public CharSequence q() {
        return this.f22919a.getClassName();
    }

    public void q0(CharSequence charSequence) {
        this.f22919a.setClassName(charSequence);
    }

    public void r0(boolean z5) {
        this.f22919a.setClickable(z5);
    }

    public g s() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f22919a.getCollectionInfo();
        if (collectionInfo != null) {
            return new g(collectionInfo);
        }
        return null;
    }

    public void s0(Object obj) {
        this.f22919a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((g) obj).f22948a);
    }

    public CharSequence t() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f22919a) : this.f22919a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void t0(Object obj) {
        this.f22919a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((h) obj).f22949a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        k(rect);
        sb.append("; boundsInParent: " + rect);
        l(rect);
        sb.append("; boundsInScreen: " + rect);
        m(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(B());
        sb.append("; className: ");
        sb.append(q());
        sb.append("; text: ");
        sb.append(E());
        sb.append("; error: ");
        sb.append(v());
        sb.append("; maxTextLength: ");
        sb.append(z());
        sb.append("; stateDescription: ");
        sb.append(C());
        sb.append("; contentDescription: ");
        sb.append(u());
        sb.append("; supplementalDescription: ");
        sb.append(D());
        sb.append("; tooltipText: ");
        sb.append(F());
        sb.append("; viewIdResName: ");
        sb.append(H());
        sb.append("; uniqueId: ");
        sb.append(G());
        sb.append("; checkable: ");
        sb.append(L());
        sb.append("; checked: ");
        sb.append(o());
        sb.append("; fieldRequired: ");
        sb.append(Q());
        sb.append("; focusable: ");
        sb.append(R());
        sb.append("; focused: ");
        sb.append(S());
        sb.append("; selected: ");
        sb.append(Y());
        sb.append("; clickable: ");
        sb.append(N());
        sb.append("; longClickable: ");
        sb.append(V());
        sb.append("; contextClickable: ");
        sb.append(O());
        sb.append("; expandedState: ");
        sb.append(x(w()));
        sb.append("; enabled: ");
        sb.append(P());
        sb.append("; password: ");
        sb.append(W());
        sb.append("; scrollable: " + X());
        sb.append("; containerTitle: ");
        sb.append(t());
        sb.append("; granularScrollingSupported: ");
        sb.append(T());
        sb.append("; importantForAccessibility: ");
        sb.append(U());
        sb.append("; visible: ");
        sb.append(b0());
        sb.append("; isTextSelectable: ");
        sb.append(a0());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(J());
        sb.append("; [");
        List<a> listG = g();
        for (int i6 = 0; i6 < listG.size(); i6++) {
            a aVar = listG.get(i6);
            String strH = h(aVar.b());
            if (strH.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strH = aVar.c().toString();
            }
            sb.append(strH);
            if (i6 != listG.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.f22919a.getContentDescription();
    }

    public void u0(CharSequence charSequence) {
        this.f22919a.setContentDescription(charSequence);
    }

    public CharSequence v() {
        return this.f22919a.getError();
    }

    public void v0(boolean z5) {
        this.f22919a.setContentInvalid(z5);
    }

    public int w() {
        return Build.VERSION.SDK_INT >= 36 ? e.c(this.f22919a) : this.f22919a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    public void w0(boolean z5) {
        this.f22919a.setDismissable(z5);
    }

    public void x0(int i6) {
        this.f22919a.setDrawingOrder(i6);
    }

    public Bundle y() {
        return this.f22919a.getExtras();
    }

    public void y0(boolean z5) {
        this.f22919a.setEditable(z5);
    }

    public int z() {
        return this.f22919a.getMaxTextLength();
    }

    public void z0(boolean z5) {
        this.f22919a.setEnabled(z5);
    }
}
