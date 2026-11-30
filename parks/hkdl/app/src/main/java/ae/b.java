package ae;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ie.e;
import ie.l;
import java.io.IOException;
import java.util.Map;
import ud.a0;
import ud.d;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class b {
    private static final Object d = new Object();
    private final Context a;
    private final String b;
    private final Map<String, a0> c;

    public b(Drawable.Callback callback, String str, d dVar, Map<String, a0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str + '/';
        }
        this.c = map;
        d(dVar);
        if (callback instanceof View) {
            this.a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (d) {
            this.c.get(str).g(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        a0 a0Var = this.c.get(str);
        if (a0Var == null) {
            return null;
        }
        Bitmap bitmapB = a0Var.b();
        if (bitmapB != null) {
            return bitmapB;
        }
        Context context = this.a;
        if (context == null) {
            return null;
        }
        String strC = a0Var.c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return c(str, l.m(bitmapDecodeByteArray, a0Var.f(), a0Var.d()));
                    }
                    e.c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e) {
                    e.d("Unable to decode image `" + str + "`.", e);
                    return null;
                }
            } catch (IllegalArgumentException e2) {
                e.d("data URL did not have correct base64 format.", e2);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(context.getAssets().open(this.b + strC), (Rect) null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, l.m(bitmapDecodeStream, a0Var.f(), a0Var.d()));
                }
                e.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e3) {
                e.d("Unable to decode image `" + str + "`.", e3);
                return null;
            }
        } catch (IOException e4) {
            e.d("Unable to open asset.", e4);
            return null;
        }
    }

    public boolean b(Context context) {
        if (context == null) {
            return this.a == null;
        }
        if (this.a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.a;
    }

    public void d(d dVar) {
    }
}
