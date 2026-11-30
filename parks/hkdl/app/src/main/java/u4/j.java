package u4;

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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f22197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22198b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22199c = -1;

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
        final Object f22222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends m.a> f22224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final m f22225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f22200e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f22201f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f22202g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f22203h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f22204i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f22205j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f22206k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f22207l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f22208m = new a(256, (CharSequence) null, (Class<? extends m.a>) m.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f22209n = new a(512, (CharSequence) null, (Class<? extends m.a>) m.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f22210o = new a(1024, (CharSequence) null, (Class<? extends m.a>) m.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f22211p = new a(2048, (CharSequence) null, (Class<? extends m.a>) m.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f22212q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22213r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f22214s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f22215t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f22216u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f22217v = new a(131072, (CharSequence) null, (Class<? extends m.a>) m.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f22218w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f22219x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f22220y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f22221z = new a(2097152, (CharSequence) null, (Class<? extends m.a>) m.h.class);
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
            W = new a(p4.c.a() ? f.a() : null, R.id.ALT, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public a a(CharSequence charSequence, m mVar) {
            return new a(null, this.f22223b, charSequence, mVar, this.f22224c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f22222a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f22222a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f22225d == null) {
                return false;
            }
            Class<? extends m.a> cls = this.f22224c;
            m.a aVar = null;
            if (cls != null) {
                try {
                    m.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception unused) {
                        aVar = aVarNewInstance;
                        Class<? extends m.a> cls2 = this.f22224c;
                        if (cls2 != null) {
                            cls2.getName();
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            return this.f22225d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f22222a;
            if (obj2 == null) {
                return aVar.f22222a == null;
            }
            return obj2.equals(aVar.f22222a);
        }

        public int hashCode() {
            Object obj = this.f22222a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strH = j.h(this.f22223b);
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
            this.f22223b = i6;
            this.f22225d = mVar;
            if (obj == null) {
                this.f22222a = new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence);
            } else {
                this.f22222a = obj;
            }
            this.f22224c = cls;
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

        public static void e(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z6);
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
        final Object f22226a;

        g(Object obj) {
            this.f22226a = obj;
        }

        public static g a(int i6, int i7, boolean z6, int i8) {
            return new g(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z6, i8));
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22227a;

        h(Object obj) {
            this.f22227a = obj;
        }

        public static h a(int i6, int i7, int i8, int i9, boolean z6, boolean z7) {
            return new h(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z6, z7));
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f22228a;

        i(Object obj) {
            this.f22228a = obj;
        }

        public static i a(int i6, float f6, float f7, float f8) {
            return new i(AccessibilityNodeInfo.RangeInfo.obtain(i6, f6, f7, f8));
        }
    }

    private j(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f22197a = accessibilityNodeInfo;
    }

    private boolean H() {
        return !f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public static j a0() {
        return g1(AccessibilityNodeInfo.obtain());
    }

    public static j b0(View view) {
        return g1(AccessibilityNodeInfo.obtain(view));
    }

    public static j c0(j jVar) {
        return g1(AccessibilityNodeInfo.obtain(jVar.f22197a));
    }

    private List<Integer> f(String str) {
        ArrayList<Integer> integerArrayList = this.f22197a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f22197a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public static j g1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new j(accessibilityNodeInfo);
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
        Bundle bundleX = x();
        return bundleX != null && (bundleX.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6;
    }

    private void j0(int i6, boolean z6) {
        Bundle bundleX = x();
        if (bundleX != null) {
            int i7 = bundleX.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z6) {
                i6 = 0;
            }
            bundleX.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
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

    static String w(int i6) {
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

    public CharSequence A() {
        return this.f22197a.getPackageName();
    }

    public void A0(boolean z6) {
        this.f22197a.setFocused(z6);
    }

    public CharSequence B() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f22197a) : this.f22197a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void B0(boolean z6) {
        j0(67108864, z6);
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 36 ? e.d(this.f22197a) : this.f22197a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    public void C0(boolean z6) {
        this.f22197a.setHeading(z6);
    }

    public CharSequence D() {
        if (!H()) {
            return this.f22197a.getText();
        }
        List<Integer> listF = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listF2 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listF3 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listF4 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f22197a.getText(), 0, this.f22197a.getText().length()));
        for (int i6 = 0; i6 < listF.size(); i6++) {
            spannableString.setSpan(new u4.a(listF4.get(i6).intValue(), this, x().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listF.get(i6).intValue(), listF2.get(i6).intValue(), listF3.get(i6).intValue());
        }
        return spannableString;
    }

    public void D0(CharSequence charSequence) {
        this.f22197a.setHintText(charSequence);
    }

    public CharSequence E() {
        return this.f22197a.getTooltipText();
    }

    public void E0(boolean z6) {
        this.f22197a.setImportantForAccessibility(z6);
    }

    public String F() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f22197a) : this.f22197a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void F0(View view) {
        this.f22197a.setLabelFor(view);
    }

    public String G() {
        return this.f22197a.getViewIdResourceName();
    }

    public void G0(int i6) {
        this.f22197a.setLiveRegion(i6);
    }

    public void H0(boolean z6) {
        this.f22197a.setLongClickable(z6);
    }

    public boolean I() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f22197a) : j(64);
    }

    public void I0(int i6) {
        this.f22197a.setMaxTextLength(i6);
    }

    public boolean J() {
        return this.f22197a.isCheckable();
    }

    public void J0(int i6) {
        this.f22197a.setMovementGranularities(i6);
    }

    @Deprecated
    public boolean K() {
        return this.f22197a.isChecked();
    }

    public void K0(CharSequence charSequence) {
        this.f22197a.setPackageName(charSequence);
    }

    public boolean L() {
        return this.f22197a.isClickable();
    }

    public void L0(CharSequence charSequence) {
        this.f22197a.setPaneTitle(charSequence);
    }

    public boolean M() {
        return this.f22197a.isContextClickable();
    }

    public void M0(View view) {
        this.f22198b = -1;
        this.f22197a.setParent(view);
    }

    public boolean N() {
        return this.f22197a.isEnabled();
    }

    public void N0(View view, int i6) {
        this.f22198b = i6;
        this.f22197a.setParent(view, i6);
    }

    public boolean O() {
        return Build.VERSION.SDK_INT >= 36 ? e.e(this.f22197a) : this.f22197a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void O0(boolean z6) {
        this.f22197a.setPassword(z6);
    }

    public boolean P() {
        return this.f22197a.isFocusable();
    }

    public void P0(i iVar) {
        this.f22197a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) iVar.f22228a);
    }

    public boolean Q() {
        return this.f22197a.isFocused();
    }

    public void Q0(CharSequence charSequence) {
        this.f22197a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean R() {
        return j(67108864);
    }

    public void R0(boolean z6) {
        this.f22197a.setScreenReaderFocusable(z6);
    }

    public boolean S() {
        return this.f22197a.isImportantForAccessibility();
    }

    public void S0(boolean z6) {
        this.f22197a.setScrollable(z6);
    }

    public boolean T() {
        return this.f22197a.isLongClickable();
    }

    public void T0(boolean z6) {
        this.f22197a.setSelected(z6);
    }

    public boolean U() {
        return this.f22197a.isPassword();
    }

    public void U0(boolean z6) {
        this.f22197a.setShowingHintText(z6);
    }

    public boolean V() {
        return this.f22197a.isScrollable();
    }

    public void V0(View view, int i6) {
        this.f22199c = i6;
        this.f22197a.setSource(view, i6);
    }

    public boolean W() {
        return this.f22197a.isSelected();
    }

    public void W0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f22197a, charSequence);
        } else {
            this.f22197a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean X() {
        return this.f22197a.isShowingHintText();
    }

    public void X0(CharSequence charSequence) {
        this.f22197a.setText(charSequence);
    }

    public boolean Y() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f22197a) : j(8388608);
    }

    public void Y0(int i6, int i7) {
        this.f22197a.setTextSelection(i6, i7);
    }

    public boolean Z() {
        return this.f22197a.isVisibleToUser();
    }

    public void Z0(View view) {
        this.f22197a.setTraversalAfter(view);
    }

    public void a(int i6) {
        this.f22197a.addAction(i6);
    }

    public void a1(View view, int i6) {
        this.f22197a.setTraversalAfter(view, i6);
    }

    public void b(a aVar) {
        this.f22197a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f22222a);
    }

    public void b1(View view) {
        this.f22197a.setTraversalBefore(view);
    }

    public void c(View view) {
        this.f22197a.addChild(view);
    }

    public void c1(View view, int i6) {
        this.f22197a.setTraversalBefore(view, i6);
    }

    public void d(View view, int i6) {
        this.f22197a.addChild(view, i6);
    }

    public boolean d0(int i6, Bundle bundle) {
        return this.f22197a.performAction(i6, bundle);
    }

    public void d1(String str) {
        this.f22197a.setViewIdResourceName(str);
    }

    public void e(CharSequence charSequence, View view) {
    }

    @Deprecated
    public void e0() {
    }

    public void e1(boolean z6) {
        this.f22197a.setVisibleToUser(z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f22197a;
        if (accessibilityNodeInfo == null) {
            if (jVar.f22197a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(jVar.f22197a)) {
            return false;
        }
        return this.f22199c == jVar.f22199c && this.f22198b == jVar.f22198b;
    }

    public boolean f0(a aVar) {
        return this.f22197a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f22222a);
    }

    public AccessibilityNodeInfo f1() {
        return this.f22197a;
    }

    public List<a> g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f22197a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new a(actionList.get(i6)));
        }
        return arrayList;
    }

    public void g0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.e(this.f22197a, z6);
        } else {
            j0(64, z6);
        }
    }

    public void h0(boolean z6) {
        this.f22197a.setAccessibilityFocused(z6);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f22197a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f22197a.getActions();
    }

    public void i0(List<String> list) {
        this.f22197a.setAvailableExtraData(list);
    }

    @Deprecated
    public void k(Rect rect) {
        this.f22197a.getBoundsInParent(rect);
    }

    @Deprecated
    public void k0(Rect rect) {
        this.f22197a.setBoundsInParent(rect);
    }

    public void l(Rect rect) {
        this.f22197a.getBoundsInScreen(rect);
    }

    public void l0(Rect rect) {
        this.f22197a.setBoundsInScreen(rect);
    }

    public void m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f22197a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f22197a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void m0(boolean z6) {
        this.f22197a.setCheckable(z6);
    }

    public int n() {
        return Build.VERSION.SDK_INT >= 36 ? e.b(this.f22197a) : this.f22197a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f22197a.isChecked() ? 1 : 0);
    }

    @Deprecated
    public void n0(boolean z6) {
        this.f22197a.setChecked(z6);
    }

    public void o0(CharSequence charSequence) {
        this.f22197a.setClassName(charSequence);
    }

    public int p() {
        return this.f22197a.getChildCount();
    }

    public void p0(boolean z6) {
        this.f22197a.setClickable(z6);
    }

    public CharSequence q() {
        return this.f22197a.getClassName();
    }

    public void q0(Object obj) {
        this.f22197a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((g) obj).f22226a);
    }

    public void r0(Object obj) {
        this.f22197a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((h) obj).f22227a);
    }

    public CharSequence s() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f22197a) : this.f22197a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void s0(CharSequence charSequence) {
        this.f22197a.setContentDescription(charSequence);
    }

    public CharSequence t() {
        return this.f22197a.getContentDescription();
    }

    public void t0(boolean z6) {
        this.f22197a.setContentInvalid(z6);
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
        sb.append(A());
        sb.append("; className: ");
        sb.append(q());
        sb.append("; text: ");
        sb.append(D());
        sb.append("; error: ");
        sb.append(u());
        sb.append("; maxTextLength: ");
        sb.append(y());
        sb.append("; stateDescription: ");
        sb.append(B());
        sb.append("; contentDescription: ");
        sb.append(t());
        sb.append("; supplementalDescription: ");
        sb.append(C());
        sb.append("; tooltipText: ");
        sb.append(E());
        sb.append("; viewIdResName: ");
        sb.append(G());
        sb.append("; uniqueId: ");
        sb.append(F());
        sb.append("; checkable: ");
        sb.append(J());
        sb.append("; checked: ");
        sb.append(o());
        sb.append("; fieldRequired: ");
        sb.append(O());
        sb.append("; focusable: ");
        sb.append(P());
        sb.append("; focused: ");
        sb.append(Q());
        sb.append("; selected: ");
        sb.append(W());
        sb.append("; clickable: ");
        sb.append(L());
        sb.append("; longClickable: ");
        sb.append(T());
        sb.append("; contextClickable: ");
        sb.append(M());
        sb.append("; expandedState: ");
        sb.append(w(v()));
        sb.append("; enabled: ");
        sb.append(N());
        sb.append("; password: ");
        sb.append(U());
        sb.append("; scrollable: " + V());
        sb.append("; containerTitle: ");
        sb.append(s());
        sb.append("; granularScrollingSupported: ");
        sb.append(R());
        sb.append("; importantForAccessibility: ");
        sb.append(S());
        sb.append("; visible: ");
        sb.append(Z());
        sb.append("; isTextSelectable: ");
        sb.append(Y());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(I());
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
        return this.f22197a.getError();
    }

    public void u0(boolean z6) {
        this.f22197a.setDismissable(z6);
    }

    public int v() {
        return Build.VERSION.SDK_INT >= 36 ? e.c(this.f22197a) : this.f22197a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    public void v0(int i6) {
        this.f22197a.setDrawingOrder(i6);
    }

    public void w0(boolean z6) {
        this.f22197a.setEditable(z6);
    }

    public Bundle x() {
        return this.f22197a.getExtras();
    }

    public void x0(boolean z6) {
        this.f22197a.setEnabled(z6);
    }

    public int y() {
        return this.f22197a.getMaxTextLength();
    }

    public void y0(CharSequence charSequence) {
        this.f22197a.setError(charSequence);
    }

    public int z() {
        return this.f22197a.getMovementGranularities();
    }

    public void z0(boolean z6) {
        this.f22197a.setFocusable(z6);
    }
}
