package androidx.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h6.q0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.a {
    private final CanvasSubtitleOutput a;
    private final WebView b;
    private List<g6.a> c;
    private t8.a d;
    private float e;
    private int f;
    private float g;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    private static int b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = a.a[alignment.ordinal()];
        if (i != 1) {
            return i != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String d(t8.a aVar) {
        int i = aVar.d;
        if (i == 1) {
            return q0.G("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", b.b(aVar.e));
        }
        if (i == 2) {
            return q0.G("0.1em 0.12em 0.15em %s", b.b(aVar.e));
        }
        if (i != 3) {
            return i != 4 ? "unset" : q0.G("-0.05em -0.05em 0.15em %s", b.b(aVar.e));
        }
        return q0.G("0.06em 0.08em 0.15em %s", b.b(aVar.e));
    }

    private String e(int i, float f) {
        float f2 = d0.f(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f2 == -3.4028235E38f ? "unset" : q0.G("%.2fpx", Float.valueOf(f2 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i) {
        if (i != 1) {
            return i != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(g6.a aVar) {
        float f = aVar.q;
        if (f == 0.0f) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        int i = aVar.p;
        return q0.G("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0140  */
    /* JADX WARN: Code duplicated, block: B:39:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x014a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x015f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0189  */
    /* JADX WARN: Code duplicated, block: B:60:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fd  */
    private void i() {
        float f;
        String strG;
        int iB;
        boolean z;
        String str;
        float f2;
        String strG2;
        int i;
        int i2;
        String str2;
        String str3;
        Object obj;
        String str4;
        x.b bVarA;
        Layout.Alignment alignment;
        String str5;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        float f3 = 1.2f;
        sb.append(q0.G("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", b.b(this.d.a), e(this.f, this.e), Float.valueOf(1.2f), d(this.d)));
        HashMap map = new HashMap();
        map.put(b.a("default_bg"), q0.G("background-color:%s;", b.b(this.d.b)));
        int i3 = 0;
        while (i3 < this.c.size()) {
            g6.a aVar = this.c.get(i3);
            float f4 = aVar.h;
            float f5 = f4 != -3.4028235E38f ? f4 * 100.0f : 50.0f;
            int iB2 = b(aVar.i);
            float f10 = aVar.e;
            float f11 = f3;
            if (f10 != -3.4028235E38f) {
                if (aVar.f != 1) {
                    String strG3 = q0.G("%.2f%%", Float.valueOf(f10 * 100.0f));
                    iB = aVar.p == 1 ? -b(aVar.g) : b(aVar.g);
                    f = -3.4028235E38f;
                    str = strG3;
                    z = false;
                } else {
                    f = -3.4028235E38f;
                    if (f10 >= 0.0f) {
                        strG = q0.G("%.2fem", Float.valueOf(f10 * f11));
                        z = false;
                        iB = 0;
                    } else {
                        strG = q0.G("%.2fem", Float.valueOf(((-f10) - 1.0f) * f11));
                        iB = 0;
                        z = true;
                    }
                }
                f2 = aVar.j;
                if (f2 != f) {
                    strG2 = q0.G("%.2f%%", Float.valueOf(f2 * 100.0f));
                } else {
                    strG2 = "fit-content";
                }
                String str6 = strG2;
                String strC = c(aVar.b);
                String strF = f(aVar.p);
                String strE = e(aVar.n, aVar.o);
                if (aVar.l) {
                    i = aVar.m;
                } else {
                    i = this.d.c;
                }
                String strB = b.b(i);
                i2 = aVar.p;
                str2 = "right";
                if (i2 != 1) {
                    if (z) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i2 != 2) {
                    str3 = z ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i2 != 2 || i2 == 1) {
                    str4 = "height";
                    int i4 = iB;
                    iB = iB2;
                    iB2 = i4;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                bVarA = x.a(aVar.a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    com.google.common.base.s.y(z2);
                }
                sb.append(q0.G("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f5), str3, str, str7, str6, strC, strF, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb.append(q0.G("<span class='%s'>", "default_bg"));
                alignment = aVar.c;
                if (alignment != null) {
                    sb.append(q0.G("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb.append(bVarA.a);
                    sb.append("</span>");
                } else {
                    sb.append(bVarA.a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i3++;
                f3 = f11;
            } else {
                f = -3.4028235E38f;
                strG = q0.G("%.2f%%", Float.valueOf((1.0f - this.g) * 100.0f));
                iB = -100;
                z = false;
            }
            str = strG;
            f2 = aVar.j;
            if (f2 != f) {
                strG2 = q0.G("%.2f%%", Float.valueOf(f2 * 100.0f));
            } else {
                strG2 = "fit-content";
            }
            String str9 = strG2;
            String strC2 = c(aVar.b);
            String strF2 = f(aVar.p);
            String strE2 = e(aVar.n, aVar.o);
            if (aVar.l) {
                i = aVar.m;
            } else {
                i = this.d.c;
            }
            String strB2 = b.b(i);
            i2 = aVar.p;
            str2 = "right";
            if (i2 != 1) {
                if (z) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i2 != 2) {
                str3 = z ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i2 != 2) {
                str4 = "height";
                int i5 = iB;
                iB = iB2;
                iB2 = i5;
            } else {
                str4 = "height";
                int i10 = iB;
                iB = iB2;
                iB2 = i10;
            }
            String str10 = str4;
            bVarA = x.a(aVar.a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                com.google.common.base.s.y(z2);
            }
            sb.append(q0.G("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f5), str3, str, str10, str9, strC2, strF2, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb.append(q0.G("<span class='%s'>", "default_bg"));
            alignment = aVar.c;
            if (alignment != null) {
                sb.append(q0.G("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb.append(bVarA.a);
                sb.append("</span>");
            } else {
                sb.append(bVarA.a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i3++;
            f3 = f11;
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
        sb.insert(0, (CharSequence) sb2);
        this.b.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<g6.a> list, t8.a aVar, float f, int i, float f2) {
        this.d = aVar;
        this.e = f;
        this.f = i;
        this.g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            g6.a aVar2 = list.get(i2);
            if (aVar2.d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            i();
        }
        this.a.a(arrayList, aVar, f, i, f2);
        invalidate();
    }

    public void g() {
        this.b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.c.isEmpty()) {
            return;
        }
        i();
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Collections.EMPTY_LIST;
        this.d = t8.a.g;
        this.e = 0.0533f;
        this.f = 0;
        this.g = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.a = canvasSubtitleOutput;
        WebView webView = new WebView(context, attributeSet) { // from class: androidx.media3.ui.WebViewSubtitleOutput.1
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
        };
        this.b = webView;
        webView.setBackgroundColor(0);
        webView.getSettings().setAllowContentAccess(false);
        addView(canvasSubtitleOutput);
        addView(webView);
    }
}
