package A3;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f108k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Bitmap.Config> f110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f118j;

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j5, k kVar, Set<Bitmap.Config> set) {
        this.f111c = j5;
        this.f113e = j5;
        this.f109a = kVar;
        this.f110b = set;
        this.f112d = new b();
    }

    @TargetApi(26)
    private static void f(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    private static Bitmap g(int i5, int i6, Bitmap.Config config) {
        if (config == null) {
            config = f108k;
        }
        return Bitmap.createBitmap(i5, i6, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f115g + ", misses=" + this.f116h + ", puts=" + this.f117i + ", evictions=" + this.f118j + ", currentSize=" + this.f114f + ", maxSize=" + this.f113e + "\nStrategy=" + this.f109a);
    }

    private void j() {
        q(this.f113e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    private synchronized Bitmap m(int i5, int i6, Bitmap.Config config) {
        Bitmap bitmapD;
        try {
            f(config);
            bitmapD = this.f109a.d(i5, i6, config != null ? config : f108k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f109a.b(i5, i6, config));
                }
                this.f116h++;
            } else {
                this.f115g++;
                this.f114f -= (long) this.f109a.e(bitmapD);
                this.f112d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f109a.b(i5, i6, config));
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapD;
    }

    @TargetApi(19)
    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j5) {
        while (this.f114f > j5) {
            try {
                Bitmap bitmapRemoveLast = this.f109a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        i();
                    }
                    this.f114f = 0L;
                    return;
                }
                this.f112d.a(bitmapRemoveLast);
                this.f114f -= (long) this.f109a.e(bitmapRemoveLast);
                this.f118j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f109a.a(bitmapRemoveLast));
                }
                h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A3.d
    @SuppressLint({"InlinedApi"})
    public void a(int i5) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i5);
        }
        if (i5 >= 40 || i5 >= 20) {
            b();
        } else if (i5 >= 20 || i5 == 15) {
            q(n() / 2);
        }
    }

    @Override // A3.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // A3.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f109a.e(bitmap) <= this.f113e && this.f110b.contains(bitmap.getConfig())) {
                int iE = this.f109a.e(bitmap);
                this.f109a.c(bitmap);
                this.f112d.b(bitmap);
                this.f117i++;
                this.f114f += (long) iE;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f109a.a(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f109a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f110b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // A3.d
    public Bitmap d(int i5, int i6, Bitmap.Config config) {
        Bitmap bitmapM = m(i5, i6, config);
        if (bitmapM == null) {
            return g(i5, i6, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // A3.d
    public Bitmap e(int i5, int i6, Bitmap.Config config) {
        Bitmap bitmapM = m(i5, i6, config);
        return bitmapM == null ? g(i5, i6, config) : bitmapM;
    }

    public long n() {
        return this.f113e;
    }

    public j(long j5) {
        this(j5, l(), k());
    }

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private static final class b implements a {
        b() {
        }

        @Override // A3.j.a
        public void a(Bitmap bitmap) {
        }

        @Override // A3.j.a
        public void b(Bitmap bitmap) {
        }
    }
}
