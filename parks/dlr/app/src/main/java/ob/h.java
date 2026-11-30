package ob;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import apptentive.com.android.feedback.Apptentive;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0001\u0011B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010#J\u000f\u0010)\u001a\u00020\u0018H\u0016¢\u0006\u0004\b)\u0010#J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\rJ\u000f\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00102R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u00107\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020.0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u0014\u0010A\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0014\u0010B\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0016\u0010Q\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0016\u0010S\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010LR\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010UR\u0018\u0010\u0014\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010l¨\u0006n"}, d2 = {"Lob/h;", "Landroid/graphics/drawable/Drawable;", "", "Landroid/graphics/Movie;", "movie", "Landroid/graphics/Bitmap$Config;", "config", "Lzb/f;", "scale", "<init>", "(Landroid/graphics/Movie;Landroid/graphics/Bitmap$Config;Lzb/f;)V", "", "g", "()Z", "Landroid/graphics/Canvas;", "canvas", "", "a", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Rect;", "bounds", "f", "(Landroid/graphics/Rect;)V", "draw", "", "repeatCount", "e", "(I)V", "Lob/c;", "animatedTransformation", "d", "(Lob/c;)V", "alpha", "setAlpha", "getOpacity", "()I", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getIntrinsicWidth", "getIntrinsicHeight", "isRunning", "start", "()V", "stop", "Landroidx/vectordrawable/graphics/drawable/b;", "callback", "c", "(Landroidx/vectordrawable/graphics/drawable/b;)V", "Landroid/graphics/Movie;", "b", "Landroid/graphics/Bitmap$Config;", "getConfig", "()Landroid/graphics/Bitmap$Config;", "Lzb/f;", "getScale", "()Lzb/f;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "", "Ljava/util/List;", "callbacks", "Landroid/graphics/Rect;", "currentBounds", "tempCanvasBounds", "h", "Landroid/graphics/Canvas;", "softwareCanvas", "Landroid/graphics/Bitmap;", "i", "Landroid/graphics/Bitmap;", "softwareBitmap", "", "j", "F", "softwareScale", "k", "hardwareScale", "l", "hardwareDx", "m", "hardwareDy", "n", "Z", "", "o", "J", "startTimeMillis", "p", "frameTimeMillis", "q", "I", "r", "loopIteration", "s", "Lob/c;", "Landroid/graphics/Picture;", "t", "Landroid/graphics/Picture;", "animatedTransformationPicture", "Lob/i;", "u", "Lob/i;", "pixelOpacity", "v", "isSoftwareScalingEnabled", "(Landroid/graphics/Canvas;)Landroid/graphics/Rect;", "w", "coil-gif_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nMovieDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovieDrawable.kt\ncoil3/gif/MovieDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,290:1\n1#2:291\n27#3,7:292\n27#3,7:299\n27#3,7:306\n89#4:313\n*S KotlinDebug\n*F\n+ 1 MovieDrawable.kt\ncoil3/gif/MovieDrawable\n*L\n75#1:292,7\n127#1:299,7\n134#1:306,7\n227#1:313\n*E\n"})
public final class h extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Movie movie;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Bitmap.Config config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final zb.f scale;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private Canvas softwareCanvas;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private Bitmap softwareBitmap;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float hardwareDx;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float hardwareDy;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isRunning;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private long frameTimeMillis;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int loopIteration;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private c animatedTransformation;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private Picture animatedTransformationPicture;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean isSoftwareScalingEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Paint paint = new Paint(3);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final List<androidx.vectordrawable.graphics.drawable.b> callbacks = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Rect currentBounds = new Rect();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Rect tempCanvasBounds = new Rect();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float softwareScale = 1.0f;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float hardwareScale = 1.0f;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int repeatCount = -1;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private i pixelOpacity = i.UNCHANGED;

    @JvmOverloads
    public h(@NotNull Movie movie, @NotNull Bitmap.Config config, @NotNull zb.f fVar) {
        this.movie = movie;
        this.config = config;
        this.scale = fVar;
        if (okio.b.d(config)) {
            throw new IllegalArgumentException("Bitmap config must not be hardware.");
        }
    }

    private final void a(Canvas canvas) {
        Canvas canvas2 = this.softwareCanvas;
        Bitmap bitmap = this.softwareBitmap;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f = this.softwareScale;
            canvas2.scale(f, f);
            this.movie.draw(canvas2, 0.0f, 0.0f, this.paint);
            Picture picture = this.animatedTransformationPicture;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.hardwareDx, this.hardwareDy);
                float f2 = this.hardwareScale;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.paint);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    private final Rect b(Canvas canvas) {
        Rect rect = this.tempCanvasBounds;
        rect.set(0, 0, canvas.getWidth(), canvas.getHeight());
        return rect;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void f(Rect bounds) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(this.currentBounds, bounds)) {
            return;
        }
        this.currentBounds.set(bounds);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int iWidth2 = this.movie.width();
        int iHeight2 = this.movie.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        double d = p000lb.h.d(iWidth2, iHeight2, iWidth, iHeight, this.scale);
        if (!this.isSoftwareScalingEnabled) {
            d = RangesKt.coerceAtMost(d, 1.0d);
        }
        float f = (float) d;
        this.softwareScale = f;
        int i = (int) (iWidth2 * f);
        int i2 = (int) (f * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, this.config);
        Bitmap bitmap = this.softwareBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.softwareBitmap = bitmapCreateBitmap;
        this.softwareCanvas = new Canvas(bitmapCreateBitmap);
        if (this.isSoftwareScalingEnabled) {
            this.hardwareScale = 1.0f;
            this.hardwareDx = 0.0f;
            this.hardwareDy = 0.0f;
        } else {
            float fD = (float) p000lb.h.d(i, i2, iWidth, iHeight, this.scale);
            this.hardwareScale = fD;
            float f2 = iWidth - (i * fD);
            float f3 = 2;
            this.hardwareDx = bounds.left + (f2 / f3);
            this.hardwareDy = bounds.top + ((iHeight - (fD * i2)) / f3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean g() {
        boolean z;
        int iDuration = this.movie.duration();
        int i = 0;
        if (iDuration == 0) {
            z = 0;
        } else {
            if (this.isRunning) {
                this.frameTimeMillis = SystemClock.uptimeMillis();
            }
            int i2 = (int) (this.frameTimeMillis - this.startTimeMillis);
            int i3 = i2 / iDuration;
            this.loopIteration = i3;
            int i4 = this.repeatCount;
            i = (i4 == -1 || i3 <= i4) ? 1 : 0;
            if (i != 0) {
                iDuration = i2 - (i3 * iDuration);
            }
            int i5 = i;
            i = iDuration;
            z = i5;
        }
        this.movie.setTime(i);
        return z;
    }

    public void c(@NotNull androidx.vectordrawable.graphics.drawable.b callback) {
        this.callbacks.add(callback);
    }

    public final void d(@Nullable c animatedTransformation) {
        this.animatedTransformation = animatedTransformation;
        if (animatedTransformation == null || this.movie.width() <= 0 || this.movie.height() <= 0) {
            this.animatedTransformationPicture = null;
            this.pixelOpacity = i.UNCHANGED;
            this.isSoftwareScalingEnabled = false;
        } else {
            Picture picture = new Picture();
            this.pixelOpacity = animatedTransformation.a(picture.beginRecording(this.movie.width(), this.movie.height()));
            picture.endRecording();
            this.animatedTransformationPicture = picture;
            this.isSoftwareScalingEnabled = true;
        }
        invalidateSelf();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) throws NoWhenBranchMatchedException {
        boolean zG = g();
        if (this.isSoftwareScalingEnabled) {
            f(b(canvas));
            int iSave = canvas.save();
            try {
                float f = 1 / this.softwareScale;
                canvas.scale(f, f);
                a(canvas);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            f(getBounds());
            a(canvas);
        }
        if (this.isRunning && zG) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    public final void e(int repeatCount) {
        if (repeatCount >= -1) {
            this.repeatCount = repeatCount;
            return;
        }
        throw new IllegalArgumentException(("Invalid repeatCount: " + repeatCount).toString());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.movie.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.movie.width();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        if (this.paint.getAlpha() != 255) {
            return -3;
        }
        i iVar = this.pixelOpacity;
        if (iVar != i.OPAQUE) {
            return (iVar == i.UNCHANGED && this.movie.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (alpha >= 0 && alpha < 256) {
            this.paint.setAlpha(alpha);
            return;
        }
        throw new IllegalArgumentException(("Invalid alpha: " + alpha).toString());
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.loopIteration = 0;
        this.startTimeMillis = SystemClock.uptimeMillis();
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).onAnimationStart(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.isRunning) {
            this.isRunning = false;
            int size = this.callbacks.size();
            for (int i = 0; i < size; i++) {
                this.callbacks.get(i).onAnimationEnd(this);
            }
        }
    }
}
