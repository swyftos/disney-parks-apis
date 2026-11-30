package yi;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 !2\u00020\u0001:\u0001#B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JG\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001b\u0010\u0013J/\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010!\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\"J-\u0010#\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b+\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010-\u001a\u0004\b.\u0010/R$\u0010\u000f\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e8G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00104R\u0014\u00105\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00104R\u0014\u00106\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00108R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00108¨\u0006;"}, d2 = {"Lyi/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "width", "height", "Lgj/a;", "bitmapInstantiable", "Landroid/graphics/Canvas;", "canvas", "<init>", "(IILgj/a;Landroid/graphics/Canvas;)V", ResidentOffersDataFactory.EMPTY_STRING, "l", "(II)V", "Landroid/graphics/Bitmap;", "bitmap", "left", "top", "h", "(Landroid/graphics/Bitmap;II)V", "bitmapSource", "e", "(Landroid/graphics/Bitmap;IIII)V", "dstWidth", "dstHeight", "f", "(Landroid/graphics/Bitmap;IIIIII)V", "b", "Landroid/graphics/Paint;", "paint", "c", "(Landroid/graphics/Bitmap;IILandroid/graphics/Paint;)V", "color", "i", "(Landroid/graphics/Bitmap;III)V", "a", "(IIII)V", "Landroid/view/View;", "view", ResidentOffersDataFactory.EMPTY_STRING, "captureScale", "d", "(Landroid/view/View;F)V", "g", "Lgj/a;", "Landroid/graphics/Canvas;", "k", "()Landroid/graphics/Canvas;", "<set-?>", "Landroid/graphics/Bitmap;", "j", "()Landroid/graphics/Bitmap;", "Landroid/graphics/Paint;", "paintAntiAlias", "clearPaint", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "rectSource", "rectDest", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UseKtx"})
@SourceDebugExtension({"SMAP\nReusableBitmap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReusableBitmap.kt\ncom/contentsquare/android/core/communication/sessionreplay/ReusableBitmap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"})
public class a {

    @NotNull
    private static final Bitmap j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final gj.a bitmapInstantiable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Canvas canvas;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private Bitmap bitmap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Paint paint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Paint paintAntiAlias;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Paint clearPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Rect rectSource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Rect rectDest;

    static {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        j = bitmapCreateBitmap;
    }

    public a(int i, int i2, gj.a aVar, Canvas canvas) {
        Intrinsics.checkNotNullParameter(aVar, "bitmapInstantiable");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.bitmapInstantiable = aVar;
        this.canvas = canvas;
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        this.paint = paint;
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        this.paintAntiAlias = paint2;
        Paint paint3 = new Paint();
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clearPaint = paint3;
        this.rectSource = new Rect();
        this.rectDest = new Rect();
        Bitmap bitmapA = aVar.a(i, i2, Bitmap.Config.ARGB_8888);
        this.bitmap = bitmapA;
        canvas.setBitmap(bitmapA);
    }

    public final void a(int left, int top, int width, int height) {
        this.canvas.drawRect(left, top, left + width, top + height, this.clearPaint);
    }

    public final void b(Bitmap bitmapSource, int width, int height) {
        Intrinsics.checkNotNullParameter(bitmapSource, "bitmapSource");
        c(bitmapSource, width, height, this.paint);
    }

    public final void c(Bitmap bitmapSource, int width, int height, Paint paint) {
        Intrinsics.checkNotNullParameter(bitmapSource, "bitmapSource");
        Intrinsics.checkNotNullParameter(paint, "paint");
        l(width, height);
        this.rectDest.set(0, 0, width, height);
        this.canvas.drawBitmap(bitmapSource, (Rect) null, this.rectDest, paint);
    }

    public final void d(View view, float captureScale) {
        Intrinsics.checkNotNullParameter(view, "view");
        l((int) (view.getWidth() * captureScale), (int) (view.getHeight() * captureScale));
        this.canvas.save();
        this.canvas.scale(captureScale, captureScale);
        view.draw(this.canvas);
        this.canvas.restore();
    }

    public final void e(Bitmap bitmapSource, int left, int top, int width, int height) {
        Intrinsics.checkNotNullParameter(bitmapSource, "bitmapSource");
        l(width, height);
        this.rectSource.set(left, top, left + width, top + height);
        this.rectDest.set(0, 0, width, height);
        this.canvas.drawBitmap(bitmapSource, this.rectSource, this.rectDest, this.paint);
    }

    public final void f(Bitmap bitmapSource, int left, int top, int width, int height, int dstWidth, int dstHeight) {
        Intrinsics.checkNotNullParameter(bitmapSource, "bitmapSource");
        l(dstWidth, dstHeight);
        this.rectSource.set(left, top, width + left, height + top);
        this.rectDest.set(0, 0, dstWidth, dstHeight);
        this.canvas.drawBitmap(bitmapSource, this.rectSource, this.rectDest, this.paintAntiAlias);
    }

    public final void g(View view, float captureScale) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        l((int) (view.getWidth() * captureScale), (int) (view.getHeight() * captureScale));
        this.canvas.save();
        this.canvas.scale(captureScale, captureScale);
        background.draw(this.canvas);
        this.canvas.restore();
    }

    @SuppressLint({"UseKtx"})
    public final void h(Bitmap bitmap, int left, int top) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Canvas canvas = this.canvas;
        canvas.save();
        canvas.drawBitmap(bitmap, left, top, this.paintAntiAlias);
        canvas.restore();
    }

    public final void i(Bitmap bitmapSource, int width, int height, int color) {
        Intrinsics.checkNotNullParameter(bitmapSource, "bitmapSource");
        l(width, height);
        this.bitmap.eraseColor(color);
        this.rectDest.set(0, 0, width, height);
        this.canvas.drawBitmap(bitmapSource, (Rect) null, this.rectDest, this.paint);
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final void l(int width, int height) {
        if (width != this.bitmap.getWidth() || height != this.bitmap.getHeight()) {
            if (width < 1 || height < 1) {
                this.bitmap = j;
            } else {
                try {
                    this.bitmap.reconfigure(width, height, Bitmap.Config.ARGB_8888);
                } catch (IllegalArgumentException unused) {
                    this.bitmap = this.bitmapInstantiable.a(width, height, Bitmap.Config.ARGB_8888);
                }
            }
            this.canvas.setBitmap(this.bitmap);
        }
        this.bitmap.eraseColor(0);
    }

    public /* synthetic */ a(int i, int i2, gj.a aVar, Canvas canvas, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? new gj.a() : aVar, (i3 & 8) != 0 ? new Canvas() : canvas);
    }
}
