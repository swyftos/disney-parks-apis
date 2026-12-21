package p225r2;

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
import p173n2.f;
import p329z2.d;
import p329z2.h;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f50994d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f50995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, f> f50997c;

    public b(Drawable.Callback callback, String str, p173n2.b bVar, Map<String, f> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f50996b = str;
        } else {
            this.f50996b = str + '/';
        }
        if (callback instanceof View) {
            this.f50995a = ((View) callback).getContext();
            this.f50997c = map;
            d(bVar);
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f50997c = new HashMap();
            this.f50995a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f50994d) {
            this.f50997c.get(str).f(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        f fVar = this.f50997c.get(str);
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
            } catch (IllegalArgumentException e10) {
                d.d("data URL did not have correct base64 format.", e10);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f50996b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return c(str, h.l(BitmapFactory.decodeStream(this.f50995a.getAssets().open(this.f50996b + strB), null, options), fVar.e(), fVar.c()));
            } catch (IllegalArgumentException e11) {
                d.d("Unable to decode image.", e11);
                return null;
            }
        } catch (IOException e12) {
            d.d("Unable to open asset.", e12);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.f50995a == null) || this.f50995a.equals(context);
    }

    public void d(p173n2.b bVar) {
    }
}
