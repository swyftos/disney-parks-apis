package U7;

import D3.k;
import H3.d;
import N3.a;
import N3.h;
import N3.i;
import Ua.s;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.j;
import com.bumptech.glide.load.resource.bitmap.y;
import java.util.ArrayList;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.utils.Q;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import v7.f;
import x3.l;

/* JADX INFO: compiled from: ImageViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001aM\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001aA\u0010\u0015\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001c\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010!\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"\u001a'\u0010$\u001a\u00020\u0003*\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010 \u001a\u00020\u000fH\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroid/widget/ImageView;", "Landroid/graphics/drawable/Drawable;", "drawable", "Lza/G;", "f", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "", "visibility", "g", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;I)V", "", "url", "noImageRes", "LN3/h;", "listener", "LN3/i;", "options", "", "withCrossFade", "h", "(Landroid/widget/ImageView;Ljava/lang/String;ILN3/h;LN3/i;Z)V", "a", "(Landroid/widget/ImageView;Ljava/lang/String;ILN3/h;Z)V", "radius", "Lcom/bumptech/glide/load/resource/bitmap/f;", "scaleType", "m", "(Landroid/widget/ImageView;Ljava/lang/String;ILcom/bumptech/glide/load/resource/bitmap/f;ILN3/h;)V", "k", "(Landroid/widget/ImageView;Ljava/lang/String;ILN3/h;)V", "c", "(Landroid/widget/ImageView;Ljava/lang/String;LN3/h;)V", "requestOptions", "j", "(Landroid/widget/ImageView;Ljava/lang/String;ILN3/i;)V", "base64", "d", "(Landroid/widget/ImageView;Ljava/lang/String;LN3/i;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class J {
    public static final void a(ImageView imageView, String str, int i, h<Drawable> hVar, boolean z) {
        C1346t.f(imageView, "<this>");
        j jVarQ0 = c.u(imageView.getContext()).u(str).D0(new i().e().m(i)).Q0(hVar);
        if (z) {
            jVarQ0.b1(d.o(300));
        }
        jVarQ0.O0(imageView);
    }

    public static /* synthetic */ void b(ImageView imageView, String str, int i, h hVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            hVar = null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        a(imageView, str, i, hVar, z);
    }

    public static final void c(ImageView imageView, String url, h<Drawable> hVar) {
        C1346t.f(imageView, "<this>");
        C1346t.f(url, "url");
        Context context = imageView.getContext();
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            return;
        }
        c.u(imageView.getContext()).t(new D3.h(url, new k.a().b("Cookie", f.a.V()).c())).Q0(hVar).X0();
    }

    public static final void d(ImageView imageView, String str, i requestOptions) {
        C1346t.f(imageView, "<this>");
        C1346t.f(requestOptions, "requestOptions");
        if (str == null) {
            imageView.setImageResource(requestOptions.p());
        } else {
            c.u(imageView.getContext()).v(Base64.decode(str, 0)).D0(requestOptions).b1(d.n()).O0(imageView);
        }
    }

    public static /* synthetic */ void e(ImageView imageView, String str, i iVar, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = new i();
        }
        d(imageView, str, iVar);
    }

    public static final void f(ImageView imageView, Drawable drawable) {
        C1346t.f(imageView, "<this>");
        g(imageView, drawable, 8);
    }

    public static final void g(ImageView imageView, Drawable drawable, int i) {
        C1346t.f(imageView, "<this>");
        if (drawable == null) {
            imageView.setVisibility(i);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    public static final void h(ImageView imageView, String str, int i, h<Drawable> hVar, i iVar, boolean z) {
        C1346t.f(imageView, "<this>");
        if (iVar != null) {
            iVar.m(i);
        } else {
            a aVarM = new i().m(i);
            C1346t.e(aVarM, "error(...)");
            iVar = (i) aVarM;
        }
        j jVarQ0 = c.u(imageView.getContext()).u(str).D0(iVar).i0(Integer.MIN_VALUE).Q0(hVar);
        if (z) {
            jVarQ0.b1(d.o(300));
        }
        jVarQ0.O0(imageView);
    }

    public static /* synthetic */ void i(ImageView imageView, String str, int i, h hVar, i iVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        h hVar2 = (i2 & 4) != 0 ? null : hVar;
        i iVar2 = (i2 & 8) != 0 ? null : iVar;
        if ((i2 & 16) != 0) {
            z = true;
        }
        h(imageView, str, i3, hVar2, iVar2, z);
    }

    public static final void j(ImageView imageView, String str, int i, i requestOptions) {
        C1346t.f(imageView, "<this>");
        C1346t.f(requestOptions, "requestOptions");
        if (str == null || s.i0(str)) {
            imageView.setImageResource(i);
            return;
        }
        com.bumptech.glide.k kVarU = c.u(imageView.getContext());
        C1346t.e(kVarU, "with(...)");
        C1346t.c(Q.a(kVarU, str).v0(15000).D0(requestOptions).O0(imageView));
    }

    public static final void k(ImageView imageView, String str, int i, h<Drawable> hVar) {
        C1346t.f(imageView, "<this>");
        if (str == null || s.i0(str)) {
            imageView.setImageResource(i);
            return;
        }
        D3.h hVar2 = new D3.h(str, new k.a().b("Cookie", f.a.V()).c());
        Context context = imageView.getContext();
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            return;
        }
        C1346t.c(c.u(imageView.getContext()).t(hVar2).b1(d.o(300)).D0(new i().m(i)).Q0(hVar).O0(imageView));
    }

    public static /* synthetic */ void l(ImageView imageView, String str, int i, h hVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            hVar = null;
        }
        k(imageView, str, i, hVar);
    }

    public static final void m(ImageView imageView, String str, int i, com.bumptech.glide.load.resource.bitmap.f fVar, int i2, h<Drawable> hVar) {
        C1346t.f(imageView, "<this>");
        ArrayList arrayList = new ArrayList();
        if (fVar != null) {
            arrayList.add(fVar);
        }
        arrayList.add(new y(o(i, imageView)));
        j jVarU = c.u(imageView.getContext()).u(str);
        i iVar = new i();
        l[] lVarArr = (l[]) arrayList.toArray(new l[0]);
        jVarU.D0(iVar.A0((l[]) Arrays.copyOf(lVarArr, lVarArr.length)).m(i2)).Q0(hVar).b1(d.o(300)).O0(imageView);
    }

    public static /* synthetic */ void n(ImageView imageView, String str, int i, com.bumptech.glide.load.resource.bitmap.f fVar, int i2, h hVar, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            fVar = null;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        if ((i3 & 16) != 0) {
            hVar = null;
        }
        m(imageView, str, i, fVar, i2, hVar);
    }

    private static final int o(int i, ImageView imageView) {
        return (int) (i * imageView.getContext().getResources().getDisplayMetrics().density);
    }
}
