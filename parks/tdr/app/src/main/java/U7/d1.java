package U7;

import android.widget.TextView;
import androidx.core.content.a;
import androidx.core.widget.i;
import java.util.Arrays;
import l0.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TextViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a%\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010\u001a?\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\r2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u001b\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroid/widget/TextView;", "", "message", "Lza/G;", "j", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "l", "", "nullVisibility", "f", "(Landroid/widget/TextView;Ljava/lang/CharSequence;I)V", "resId", "", "", "formatArgs", "i", "(Landroid/widget/TextView;I[Ljava/lang/Object;)V", "k", "e", "(Landroid/widget/TextView;I[Ljava/lang/Object;I)V", "", "html", "b", "(Landroid/widget/TextView;Ljava/lang/String;)V", "a", "colorRes", "d", "(Landroid/widget/TextView;I)V", "styleRes", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d1 {
    public static final void a(TextView textView, String html) {
        C1346t.f(textView, "<this>");
        C1346t.f(html, "html");
        textView.setText(b.a(c1.i(html), 63));
    }

    public static final void b(TextView textView, String str) {
        C1346t.f(textView, "<this>");
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                textView.setVisibility(0);
                a(textView, str);
                return;
            }
        }
        textView.setVisibility(8);
    }

    public static final void c(TextView textView, int i) {
        C1346t.f(textView, "<this>");
        i.n(textView, i);
    }

    public static final void d(TextView textView, int i) {
        C1346t.f(textView, "<this>");
        textView.setTextColor(a.c(textView.getContext(), i));
    }

    private static final void e(TextView textView, int i, Object[] objArr, int i2) {
        if (C1314j.y(objArr, null) || C1314j.y(objArr, "")) {
            textView.setVisibility(i2);
        } else {
            textView.setVisibility(0);
            textView.setText(textView.getContext().getString(i, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void f(TextView textView, CharSequence charSequence, int i) {
        C1346t.f(textView, "<this>");
        if (charSequence != null) {
            if (charSequence.length() <= 0) {
                charSequence = null;
            }
            if (charSequence != null) {
                textView.setVisibility(0);
                textView.setText(charSequence);
                return;
            }
        }
        textView.setVisibility(i);
    }

    static /* synthetic */ void g(TextView textView, int i, Object[] objArr, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 8;
        }
        e(textView, i, objArr, i2);
    }

    public static /* synthetic */ void h(TextView textView, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        f(textView, charSequence, i);
    }

    public static final void i(TextView textView, int i, Object... formatArgs) {
        C1346t.f(textView, "<this>");
        C1346t.f(formatArgs, "formatArgs");
        g(textView, i, Arrays.copyOf(formatArgs, formatArgs.length), 0, 4, null);
    }

    public static final void j(TextView textView, CharSequence charSequence) {
        C1346t.f(textView, "<this>");
        h(textView, charSequence, 0, 2, null);
    }

    public static final void k(TextView textView, int i, Object... formatArgs) {
        C1346t.f(textView, "<this>");
        C1346t.f(formatArgs, "formatArgs");
        e(textView, i, Arrays.copyOf(formatArgs, formatArgs.length), 4);
    }

    public static final void l(TextView textView, CharSequence charSequence) {
        C1346t.f(textView, "<this>");
        f(textView, charSequence, 4);
    }
}
