package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import java.io.IOException;
import okio.q0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class d0 {

    public static final class a {
        private final v.e a;
        private final Bitmap b;
        private final q0 c;
        private final int d;

        public a(Bitmap bitmap, v.e eVar) {
            this((Bitmap) k0.e(bitmap, "bitmap == null"), null, eVar, 0);
        }

        public Bitmap a() {
            return this.b;
        }

        int b() {
            return this.d;
        }

        public v.e c() {
            return this.a;
        }

        public q0 d() {
            return this.c;
        }

        public a(q0 q0Var, v.e eVar) {
            this(null, (q0) k0.e(q0Var, "source == null"), eVar, 0);
        }

        a(Bitmap bitmap, q0 q0Var, v.e eVar, int i) {
            if ((bitmap != null) != (q0Var != null)) {
                this.b = bitmap;
                this.c = q0Var;
                this.a = (v.e) k0.e(eVar, "loadedFrom == null");
                this.d = i;
                return;
            }
            throw new AssertionError();
        }
    }

    static void calculateInSampleSize(int i, int i2, BitmapFactory.Options options, b0 b0Var) {
        calculateInSampleSize(i, i2, options.outWidth, options.outHeight, options, b0Var);
    }

    static BitmapFactory.Options createBitmapOptions(b0 b0Var) {
        boolean zC = b0Var.c();
        boolean z = b0Var.s != null;
        if (!zC && !z && !b0Var.r) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = zC;
        boolean z2 = b0Var.r;
        options.inInputShareable = z2;
        options.inPurgeable = z2;
        if (z) {
            options.inPreferredConfig = b0Var.s;
        }
        return options;
    }

    static boolean requiresInSampleSize(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public abstract boolean canHandleRequest(b0 b0Var);

    int getRetryCount() {
        return 0;
    }

    public abstract a load(b0 b0Var, int i) throws IOException;

    boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        return false;
    }

    boolean supportsReplay() {
        return false;
    }

    static void calculateInSampleSize(int i, int i2, int i3, int i4, BitmapFactory.Options options, b0 b0Var) {
        int iMax;
        double dFloor;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                dFloor = Math.floor(i3 / i);
            } else if (i == 0) {
                dFloor = Math.floor(i4 / i2);
            } else {
                int iFloor = (int) Math.floor(i4 / i2);
                int iFloor2 = (int) Math.floor(i3 / i);
                iMax = b0Var.l ? Math.max(iFloor, iFloor2) : Math.min(iFloor, iFloor2);
            }
            iMax = (int) dFloor;
        } else {
            iMax = 1;
        }
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
    }
}
