package p311xa;

import C3.k;
import G3.d;
import M3.h;
import M3.i;
import Ua.s;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.j;
import com.bumptech.glide.load.resource.bitmap.f;
import com.bumptech.glide.load.resource.bitmap.y;
import java.util.ArrayList;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.utils.T;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p291w3.l;

/* JADX INFO: compiled from: ImageViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001aM\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001aA\u0010\u0015\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001c\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010!\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"\u001a'\u0010$\u001a\u00020\u0003*\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010 \u001a\u00020\u000fH\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroid/widget/ImageView;", "Landroid/graphics/drawable/Drawable;", "drawable", "Lza/G;", "f", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "", "visibility", "g", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;I)V", "", "url", "noImageRes", "LM3/h;", "listener", "LM3/i;", "options", "", "withCrossFade", "h", "(Landroid/widget/ImageView;Ljava/lang/String;ILM3/h;LM3/i;Z)V", "a", "(Landroid/widget/ImageView;Ljava/lang/String;ILM3/h;Z)V", "radius", "Lcom/bumptech/glide/load/resource/bitmap/f;", "scaleType", "m", "(Landroid/widget/ImageView;Ljava/lang/String;ILcom/bumptech/glide/load/resource/bitmap/f;ILM3/h;)V", "k", "(Landroid/widget/ImageView;Ljava/lang/String;ILM3/h;)V", "c", "(Landroid/widget/ImageView;Ljava/lang/String;LM3/h;)V", "requestOptions", "j", "(Landroid/widget/ImageView;Ljava/lang/String;ILM3/i;)V", "base64", "d", "(Landroid/widget/ImageView;Ljava/lang/String;LM3/i;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class K {
    public static final void a(ImageView imageView, String str, int i10, h<Drawable> hVar, boolean z10) {
        C4448t.f(imageView, "<this>");
        j<Drawable> jVarQ0 = c.u(imageView.getContext()).u(str).b(new i().e().m(i10)).Q0(hVar);
        if (z10) {
            jVarQ0.b1(d.o(300));
        }
        jVarQ0.O0(imageView);
    }

    public static /* synthetic */ void b(ImageView imageView, String str, int i10, h hVar, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            hVar = null;
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        a(imageView, str, i10, hVar, z10);
    }

    public static final void c(ImageView imageView, String url, h<Drawable> hVar) {
        C4448t.f(imageView, "<this>");
        C4448t.f(url, "url");
        Context context = imageView.getContext();
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            return;
        }
        c.u(imageView.getContext()).t(new C3.h(url, new k.a().b("Cookie", g.f51057a.V()).c())).Q0(hVar).X0();
    }

    public static final void d(ImageView imageView, String str, i requestOptions) {
        C4448t.f(imageView, "<this>");
        C4448t.f(requestOptions, "requestOptions");
        if (str == null) {
            imageView.setImageResource(requestOptions.p());
        } else {
            c.u(imageView.getContext()).v(Base64.decode(str, 0)).b(requestOptions).b1(d.n()).O0(imageView);
        }
    }

    public static /* synthetic */ void e(ImageView imageView, String str, i iVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = new i();
        }
        d(imageView, str, iVar);
    }

    public static final void f(ImageView imageView, Drawable drawable) {
        C4448t.f(imageView, "<this>");
        g(imageView, drawable, 8);
    }

    public static final void g(ImageView imageView, Drawable drawable, int i10) {
        C4448t.f(imageView, "<this>");
        if (drawable == null) {
            imageView.setVisibility(i10);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    public static final void h(ImageView imageView, String str, int i10, h<Drawable> hVar, i iVar, boolean z10) {
        C4448t.f(imageView, "<this>");
        if (iVar != null) {
            iVar.m(i10);
        } else {
            i iVarM = new i().m(i10);
            C4448t.e(iVarM, "error(...)");
            iVar = iVarM;
        }
        j jVarQ0 = c.u(imageView.getContext()).u(str).b(iVar).i0(Integer.MIN_VALUE).Q0(hVar);
        if (z10) {
            jVarQ0.b1(d.o(300));
        }
        jVarQ0.O0(imageView);
    }

    public static /* synthetic */ void i(ImageView imageView, String str, int i10, h hVar, i iVar, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        int i12 = i10;
        h hVar2 = (i11 & 4) != 0 ? null : hVar;
        i iVar2 = (i11 & 8) != 0 ? null : iVar;
        if ((i11 & 16) != 0) {
            z10 = true;
        }
        h(imageView, str, i12, hVar2, iVar2, z10);
    }

    public static final void j(ImageView imageView, String str, int i10, i requestOptions) {
        C4448t.f(imageView, "<this>");
        C4448t.f(requestOptions, "requestOptions");
        if (str == null || s.i0(str)) {
            imageView.setImageResource(i10);
            return;
        }
        com.bumptech.glide.k kVarU = c.u(imageView.getContext());
        C4448t.e(kVarU, "with(...)");
        C4448t.c(T.a(kVarU, str).v0(15000).b(requestOptions).O0(imageView));
    }

    public static final void k(ImageView imageView, String str, int i10, h<Drawable> hVar) {
        C4448t.f(imageView, "<this>");
        if (str == null || s.i0(str)) {
            imageView.setImageResource(i10);
            return;
        }
        C3.h hVar2 = new C3.h(str, new k.a().b("Cookie", g.f51057a.V()).c());
        Context context = imageView.getContext();
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            return;
        }
        C4448t.c(c.u(imageView.getContext()).t(hVar2).b1(d.o(300)).b(new i().m(i10)).Q0(hVar).O0(imageView));
    }

    public static /* synthetic */ void l(ImageView imageView, String str, int i10, h hVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            hVar = null;
        }
        k(imageView, str, i10, hVar);
    }

    public static final void m(ImageView imageView, String str, int i10, f fVar, int i11, h<Drawable> hVar) {
        C4448t.f(imageView, "<this>");
        ArrayList arrayList = new ArrayList();
        if (fVar != null) {
            arrayList.add(fVar);
        }
        arrayList.add(new y(o(i10, imageView)));
        j<Drawable> jVarU = c.u(imageView.getContext()).u(str);
        i iVar = new i();
        l[] lVarArr = (l[]) arrayList.toArray(new l[0]);
        jVarU.b(iVar.A0((l[]) Arrays.copyOf(lVarArr, lVarArr.length)).m(i11)).Q0(hVar).b1(d.o(300)).O0(imageView);
    }

    public static /* synthetic */ void n(ImageView imageView, String str, int i10, f fVar, int i11, h hVar, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            fVar = null;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        if ((i12 & 16) != 0) {
            hVar = null;
        }
        m(imageView, str, i10, fVar, i11, hVar);
    }

    private static final int o(int i10, ImageView imageView) {
        return (int) (i10 * imageView.getContext().getResources().getDisplayMetrics().density);
    }
}
