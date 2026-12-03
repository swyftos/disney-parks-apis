package androidx.media3.ui;

import N0.C0574a;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class H extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0906a f11578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f11579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<M0.a> f11580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private N1.a f11581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f11582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f11584g;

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
        static final /* synthetic */ int[] f11586a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f11586a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11586a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11586a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public H(Context context) {
        this(context, null);
    }

    private static int b(int i5) {
        if (i5 != 1) {
            return i5 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i5 = b.f11586a[alignment.ordinal()];
        if (i5 != 1) {
            return i5 != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String d(N1.a aVar) {
        int i5 = aVar.f3142d;
        if (i5 == 1) {
            return N0.G.F("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C0908c.b(aVar.f3143e));
        }
        if (i5 == 2) {
            return N0.G.F("0.1em 0.12em 0.15em %s", C0908c.b(aVar.f3143e));
        }
        if (i5 != 3) {
            return i5 != 4 ? "unset" : N0.G.F("-0.05em -0.05em 0.15em %s", C0908c.b(aVar.f3143e));
        }
        return N0.G.F("0.06em 0.08em 0.15em %s", C0908c.b(aVar.f3143e));
    }

    private String e(int i5, float f5) {
        float f6 = F.f(i5, f5, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f6 == -3.4028235E38f ? "unset" : N0.G.F("%.2fpx", Float.valueOf(f6 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i5) {
        if (i5 != 1) {
            return i5 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(M0.a aVar) {
        float f5 = aVar.f2805q;
        if (f5 == 0.0f) {
            return "";
        }
        int i5 = aVar.f2804p;
        return N0.G.F("%s(%.2fdeg)", (i5 == 2 || i5 == 1) ? "skewY" : "skewX", Float.valueOf(f5));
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
        float f5;
        String strF;
        int iB;
        boolean z4;
        String str;
        float f6;
        String strF2;
        int i5;
        int i6;
        String str2;
        String str3;
        Object obj;
        String str4;
        z.b bVarA;
        Layout.Alignment alignment;
        String str5;
        boolean z5;
        StringBuilder sb = new StringBuilder();
        float f7 = 1.2f;
        sb.append(N0.G.F("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", C0908c.b(this.f11581d.f3139a), e(this.f11583f, this.f11582e), Float.valueOf(1.2f), d(this.f11581d)));
        HashMap map = new HashMap();
        map.put(C0908c.a("default_bg"), N0.G.F("background-color:%s;", C0908c.b(this.f11581d.f3140b)));
        int i7 = 0;
        while (i7 < this.f11580c.size()) {
            M0.a aVar = this.f11580c.get(i7);
            float f8 = aVar.f2796h;
            float f9 = f8 != -3.4028235E38f ? f8 * 100.0f : 50.0f;
            int iB2 = b(aVar.f2797i);
            float f10 = aVar.f2793e;
            float f11 = f7;
            if (f10 != -3.4028235E38f) {
                if (aVar.f2794f != 1) {
                    String strF3 = N0.G.F("%.2f%%", Float.valueOf(f10 * 100.0f));
                    iB = aVar.f2804p == 1 ? -b(aVar.f2795g) : b(aVar.f2795g);
                    f5 = -3.4028235E38f;
                    str = strF3;
                    z4 = false;
                } else {
                    f5 = -3.4028235E38f;
                    if (f10 >= 0.0f) {
                        strF = N0.G.F("%.2fem", Float.valueOf(f10 * f11));
                        z4 = false;
                        iB = 0;
                    } else {
                        strF = N0.G.F("%.2fem", Float.valueOf(((-f10) - 1.0f) * f11));
                        iB = 0;
                        z4 = true;
                    }
                }
                f6 = aVar.f2798j;
                if (f6 != f5) {
                    strF2 = N0.G.F("%.2f%%", Float.valueOf(f6 * 100.0f));
                } else {
                    strF2 = "fit-content";
                }
                String str6 = strF2;
                String strC = c(aVar.f2790b);
                String strF4 = f(aVar.f2804p);
                String strE = e(aVar.f2802n, aVar.f2803o);
                if (aVar.f2800l) {
                    i5 = aVar.f2801m;
                } else {
                    i5 = this.f11581d.f3141c;
                }
                String strB = C0908c.b(i5);
                i6 = aVar.f2804p;
                str2 = "right";
                if (i6 != 1) {
                    if (z4) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i6 != 2) {
                    str3 = z4 ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z4) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i6 != 2 || i6 == 1) {
                    str4 = "height";
                    int i8 = iB;
                    iB = iB2;
                    iB2 = i8;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                bVarA = z.a(aVar.f2789a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    C0574a.g(z5);
                }
                sb.append(N0.G.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i7), obj, Float.valueOf(f9), str3, str, str7, str6, strC, strF4, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb.append(N0.G.F("<span class='%s'>", "default_bg"));
                alignment = aVar.f2791c;
                if (alignment != null) {
                    sb.append(N0.G.F("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb.append(bVarA.f11862a);
                    sb.append("</span>");
                } else {
                    sb.append(bVarA.f11862a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i7++;
                f7 = f11;
            } else {
                f5 = -3.4028235E38f;
                strF = N0.G.F("%.2f%%", Float.valueOf((1.0f - this.f11584g) * 100.0f));
                iB = -100;
                z4 = false;
            }
            str = strF;
            f6 = aVar.f2798j;
            if (f6 != f5) {
                strF2 = N0.G.F("%.2f%%", Float.valueOf(f6 * 100.0f));
            } else {
                strF2 = "fit-content";
            }
            String str9 = strF2;
            String strC2 = c(aVar.f2790b);
            String strF5 = f(aVar.f2804p);
            String strE2 = e(aVar.f2802n, aVar.f2803o);
            if (aVar.f2800l) {
                i5 = aVar.f2801m;
            } else {
                i5 = this.f11581d.f3141c;
            }
            String strB2 = C0908c.b(i5);
            i6 = aVar.f2804p;
            str2 = "right";
            if (i6 != 1) {
                if (z4) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i6 != 2) {
                str3 = z4 ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z4) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i6 != 2) {
                str4 = "height";
                int i9 = iB;
                iB = iB2;
                iB2 = i9;
            } else {
                str4 = "height";
                int i10 = iB;
                iB = iB2;
                iB2 = i10;
            }
            String str10 = str4;
            bVarA = z.a(aVar.f2789a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                C0574a.g(z5);
            }
            sb.append(N0.G.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i7), obj, Float.valueOf(f9), str3, str, str10, str9, strC2, strF5, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb.append(N0.G.F("<span class='%s'>", "default_bg"));
            alignment = aVar.f2791c;
            if (alignment != null) {
                sb.append(N0.G.F("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb.append(bVarA.f11862a);
                sb.append("</span>");
            } else {
                sb.append(bVarA.f11862a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i7++;
            f7 = f11;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb2.append(str11);
            sb2.append("{");
            sb2.append((String) map.get(str11));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.f11579b.loadData(Base64.encodeToString(sb.toString().getBytes(u5.d.c), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<M0.a> list, N1.a aVar, float f5, int i5, float f6) {
        this.f11581d = aVar;
        this.f11582e = f5;
        this.f11583f = i5;
        this.f11584g = f6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            M0.a aVar2 = list.get(i6);
            if (aVar2.f2792d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.f11580c.isEmpty() || !arrayList2.isEmpty()) {
            this.f11580c = arrayList2;
            i();
        }
        this.f11578a.a(arrayList, aVar, f5, i5, f6);
        invalidate();
    }

    public void g() {
        this.f11579b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        if (!z4 || this.f11580c.isEmpty()) {
            return;
        }
        i();
    }

    public H(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11580c = Collections.EMPTY_LIST;
        this.f11581d = N1.a.f3138g;
        this.f11582e = 0.0533f;
        this.f11583f = 0;
        this.f11584g = 0.08f;
        C0906a c0906a = new C0906a(context, attributeSet);
        this.f11578a = c0906a;
        a aVar = new a(context, attributeSet);
        this.f11579b = aVar;
        aVar.setBackgroundColor(0);
        addView(c0906a);
        addView(aVar);
    }
}
