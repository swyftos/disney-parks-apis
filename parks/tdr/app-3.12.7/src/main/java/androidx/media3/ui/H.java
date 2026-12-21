package androidx.media3.ui;

import M0.C1466a;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: WebViewSubtitleOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class H extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2379a f20930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f20931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<L0.a> f20932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private M1.a f20933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f20934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f20936g;

    /* JADX INFO: compiled from: WebViewSubtitleOutput.java */
    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: compiled from: WebViewSubtitleOutput.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20938a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f20938a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20938a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20938a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public H(Context context) {
        this(context, null);
    }

    private static int b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f20938a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String d(M1.a aVar) {
        int i10 = aVar.f7489d;
        if (i10 == 1) {
            return M0.G.F("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C2381c.b(aVar.f7490e));
        }
        if (i10 == 2) {
            return M0.G.F("0.1em 0.12em 0.15em %s", C2381c.b(aVar.f7490e));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : M0.G.F("-0.05em -0.05em 0.15em %s", C2381c.b(aVar.f7490e));
        }
        return M0.G.F("0.06em 0.08em 0.15em %s", C2381c.b(aVar.f7490e));
    }

    private String e(int i10, float f10) {
        float f11 = F.f(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f11 == -3.4028235E38f ? "unset" : M0.G.F("%.2fpx", Float.valueOf(f11 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(L0.a aVar) {
        float f10 = aVar.f5128q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aVar.f5127p;
        return M0.G.F("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    private void i() {
        float f10;
        String strF;
        int iB;
        boolean z10;
        String str;
        float f11;
        String strF2;
        int i10;
        int i11;
        String str2;
        String str3;
        Object obj;
        String str4;
        z.b bVarA;
        Layout.Alignment alignment;
        String str5;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f12 = 1.2f;
        sb2.append(M0.G.F("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", C2381c.b(this.f20933d.f7486a), e(this.f20935f, this.f20934e), Float.valueOf(1.2f), d(this.f20933d)));
        HashMap map = new HashMap();
        map.put(C2381c.a("default_bg"), M0.G.F("background-color:%s;", C2381c.b(this.f20933d.f7487b)));
        int i12 = 0;
        while (i12 < this.f20932c.size()) {
            L0.a aVar = this.f20932c.get(i12);
            float f13 = aVar.f5119h;
            float f14 = f13 != -3.4028235E38f ? f13 * 100.0f : 50.0f;
            int iB2 = b(aVar.f5120i);
            float f15 = aVar.f5116e;
            float f16 = f12;
            if (f15 != -3.4028235E38f) {
                if (aVar.f5117f != 1) {
                    String strF3 = M0.G.F("%.2f%%", Float.valueOf(f15 * 100.0f));
                    iB = aVar.f5127p == 1 ? -b(aVar.f5118g) : b(aVar.f5118g);
                    f10 = -3.4028235E38f;
                    str = strF3;
                    z10 = false;
                } else {
                    f10 = -3.4028235E38f;
                    if (f15 >= 0.0f) {
                        strF = M0.G.F("%.2fem", Float.valueOf(f15 * f16));
                        z10 = false;
                        iB = 0;
                    } else {
                        strF = M0.G.F("%.2fem", Float.valueOf(((-f15) - 1.0f) * f16));
                        iB = 0;
                        z10 = true;
                    }
                }
                f11 = aVar.f5121j;
                if (f11 != f10) {
                    strF2 = M0.G.F("%.2f%%", Float.valueOf(f11 * 100.0f));
                } else {
                    strF2 = "fit-content";
                }
                String str6 = strF2;
                String strC = c(aVar.f5113b);
                String strF4 = f(aVar.f5127p);
                String strE = e(aVar.f5125n, aVar.f5126o);
                if (aVar.f5123l) {
                    i10 = aVar.f5124m;
                } else {
                    i10 = this.f20933d.f7488c;
                }
                String strB = C2381c.b(i10);
                i11 = aVar.f5127p;
                str2 = "right";
                if (i11 != 1) {
                    if (z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i11 != 2) {
                    str3 = z10 ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i11 != 2 || i11 == 1) {
                    str4 = "height";
                    int i13 = iB;
                    iB = iB2;
                    iB2 = i13;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                bVarA = z.a(aVar.f5112a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    C1466a.g(z11);
                }
                sb2.append(M0.G.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str7, str6, strC, strF4, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb2.append(M0.G.F("<span class='%s'>", "default_bg"));
                alignment = aVar.f5114c;
                if (alignment != null) {
                    sb2.append(M0.G.F("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb2.append(bVarA.f21214a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarA.f21214a);
                }
                sb2.append("</span>");
                sb2.append("</div>");
                i12++;
                f12 = f16;
            } else {
                f10 = -3.4028235E38f;
                strF = M0.G.F("%.2f%%", Float.valueOf((1.0f - this.f20936g) * 100.0f));
                iB = -100;
                z10 = false;
            }
            str = strF;
            f11 = aVar.f5121j;
            if (f11 != f10) {
                strF2 = M0.G.F("%.2f%%", Float.valueOf(f11 * 100.0f));
            } else {
                strF2 = "fit-content";
            }
            String str9 = strF2;
            String strC2 = c(aVar.f5113b);
            String strF5 = f(aVar.f5127p);
            String strE2 = e(aVar.f5125n, aVar.f5126o);
            if (aVar.f5123l) {
                i10 = aVar.f5124m;
            } else {
                i10 = this.f20933d.f7488c;
            }
            String strB2 = C2381c.b(i10);
            i11 = aVar.f5127p;
            str2 = "right";
            if (i11 != 1) {
                if (z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i11 != 2) {
                str3 = z10 ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i11 != 2) {
                str4 = "height";
                int i14 = iB;
                iB = iB2;
                iB2 = i14;
            } else {
                str4 = "height";
                int i15 = iB;
                iB = iB2;
                iB2 = i15;
            }
            String str10 = str4;
            bVarA = z.a(aVar.f5112a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                C1466a.g(z11);
            }
            sb2.append(M0.G.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str10, str9, strC2, strF5, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb2.append(M0.G.F("<span class='%s'>", "default_bg"));
            alignment = aVar.f5114c;
            if (alignment != null) {
                sb2.append(M0.G.F("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb2.append(bVarA.f21214a);
                sb2.append("</span>");
            } else {
                sb2.append(bVarA.f21214a);
            }
            sb2.append("</span>");
            sb2.append("</div>");
            i12++;
            f12 = f16;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb3.append(str11);
            sb3.append("{");
            sb3.append((String) map.get(str11));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, sb3.toString());
        this.f20931b.loadData(Base64.encodeToString(sb2.toString().getBytes(p254t5.d.f51847c), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<L0.a> list, M1.a aVar, float f10, int i10, float f11) {
        this.f20933d = aVar;
        this.f20934e = f10;
        this.f20935f = i10;
        this.f20936g = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            L0.a aVar2 = list.get(i11);
            if (aVar2.f5115d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.f20932c.isEmpty() || !arrayList2.isEmpty()) {
            this.f20932c = arrayList2;
            i();
        }
        this.f20930a.a(arrayList, aVar, f10, i10, f11);
        invalidate();
    }

    public void g() {
        this.f20931b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f20932c.isEmpty()) {
            return;
        }
        i();
    }

    public H(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20932c = Collections.EMPTY_LIST;
        this.f20933d = M1.a.f7485g;
        this.f20934e = 0.0533f;
        this.f20935f = 0;
        this.f20936g = 0.08f;
        C2379a c2379a = new C2379a(context, attributeSet);
        this.f20930a = c2379a;
        a aVar = new a(context, attributeSet);
        this.f20931b = aVar;
        aVar.setBackgroundColor(0);
        addView(c2379a);
        addView(aVar);
    }
}
