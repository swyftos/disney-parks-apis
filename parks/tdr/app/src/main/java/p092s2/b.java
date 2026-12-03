package p092s2;

import A2.d;
import A2.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p072o2.f;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f19805d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, f> f19808c;

    public b(Drawable.Callback callback, String str, p072o2.b bVar, Map<String, f> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f19807b = str;
        } else {
            this.f19807b = str + '/';
        }
        if (callback instanceof View) {
            this.f19806a = ((View) callback).getContext();
            this.f19808c = map;
            d(bVar);
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f19808c = new HashMap();
            this.f19806a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f19805d) {
            this.f19808c.get(str).f(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        f fVar = this.f19808c.get(str);
        if (fVar == null) {
            return null;
        }
        Bitmap bitmapA = fVar.a();
        if (bitmapA != null) {
            return bitmapA;
        }
        String strB = fVar.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e5) {
                d.d("data URL did not have correct base64 format.", e5);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f19807b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return c(str, h.l(BitmapFactory.decodeStream(this.f19806a.getAssets().open(this.f19807b + strB), null, options), fVar.e(), fVar.c()));
            } catch (IllegalArgumentException e6) {
                d.d("Unable to decode image.", e6);
                return null;
            }
        } catch (IOException e7) {
            d.d("Unable to open asset.", e7);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.f19806a == null) || this.f19806a.equals(context);
    }

    public void d(p072o2.b bVar) {
    }
}
