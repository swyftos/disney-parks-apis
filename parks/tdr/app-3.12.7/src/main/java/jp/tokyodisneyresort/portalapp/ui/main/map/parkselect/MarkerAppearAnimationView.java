package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

import Ka.l;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.c;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;
import jp.tokyodisneyresort.portalapp.utils.X;
import jp.tokyodisneyresort.portalapp.utils.Y;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.E0;
import p337za.G;

/* JADX INFO: compiled from: MarkerAppearAnimationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "f", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;", "markerIcon", "Landroid/animation/Animator;", "c", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;)Landroid/animation/Animator;", "icon", "", "animatedValue", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;F)V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "render", "", "Lcom/google/android/gms/maps/model/f;", "restRooms", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/c;Ljava/util/List;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lkotlin/Function0;", "a", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "", "b", "Ljava/util/List;", "markerIcons", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "restRooomImage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkerAppearAnimationView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<a> markerIcons;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bitmap restRooomImage;

    /* JADX INFO: compiled from: MarkerAppearAnimationView.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010 \u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010#\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Point;", "point", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Point;)V", "Landroid/graphics/Canvas;", "canvas", "Lza/G;", "a", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Bitmap;", "", "b", "F", "getScale", "()F", "(F)V", "scale", "", "c", "I", "getLeft", "()I", "left", "d", "getTop", "top", "e", "getRight", "right", "f", "getBottom", "bottom", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "getSrc", "()Landroid/graphics/Rect;", "src", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Bitmap bitmap;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float scale;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int left;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int top;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int right;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final int bottom;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final Rect src;

        public a(Bitmap bitmap, Point point) {
            C4448t.f(bitmap, "bitmap");
            C4448t.f(point, "point");
            this.bitmap = bitmap;
            int width = point.x - (bitmap.getWidth() / 2);
            this.left = width;
            int height = point.y - bitmap.getHeight();
            this.top = height;
            this.right = width + bitmap.getWidth();
            this.bottom = height + bitmap.getHeight();
            this.src = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }

        public final void a(Canvas canvas) {
            C4448t.f(canvas, "canvas");
            float f10 = 1;
            float f11 = 2;
            canvas.drawBitmap(this.bitmap, this.src, new RectF(this.left + (((f10 - this.scale) * this.bitmap.getWidth()) / f11), this.top + ((f10 - this.scale) * this.bitmap.getHeight()), this.right - (((f10 - this.scale) * this.bitmap.getWidth()) / f11), this.bottom), (Paint) null);
        }

        public final void b(float f10) {
            this.scale = f10;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f44726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f44727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MarkerAppearAnimationView f44728c;

        public b(l lVar, l lVar2, MarkerAppearAnimationView markerAppearAnimationView) {
            this.f44726a = lVar;
            this.f44727b = lVar2;
            this.f44728c = markerAppearAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C4448t.f(animation, "animation");
            this.f44726a.invoke(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            this.f44728c.getOnCompletionListener().invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            C4448t.f(animation, "animation");
            this.f44727b.invoke(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarkerAppearAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final Animator c(final a markerIcon) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new p141k9.a());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s9.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MarkerAppearAnimationView.d(this.f51585a, markerIcon, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setStartDelay((long) (new Random().nextFloat() * 400));
        C4448t.e(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(MarkerAppearAnimationView markerAppearAnimationView, a aVar, ValueAnimator animator) {
        C4448t.f(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        markerAppearAnimationView.e(aVar, ((Float) animatedValue).floatValue());
    }

    private final void e(a icon, float animatedValue) {
        icon.b(animatedValue);
        invalidate();
    }

    private final void f() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.markerIcons.iterator();
        while (it.hasNext()) {
            arrayList.add(c((a) it.next()));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.addListener(new b(X.f46853a, Y.f46854a, this));
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g() {
        return G.f62060a;
    }

    public final Ka.a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    public final void h(c render, List<C3101f> restRooms) {
        C4448t.f(render, "render");
        C4448t.f(restRooms, "restRooms");
        com.google.android.gms.maps.c cVarA0 = render.getMap();
        this.markerIcons.clear();
        for (Map.Entry<TdrClusterItem, Bitmap> entry : render.f0().entrySet()) {
            Point pointC = cVarA0.f().c(entry.getKey().getLatLng());
            C4448t.e(pointC, "toScreenLocation(...)");
            this.markerIcons.add(new a(entry.getValue(), pointC));
        }
        for (Map.Entry<p242s6.a<TdrClusterItem>, Bitmap> entry2 : render.e0().entrySet()) {
            Point pointC2 = cVarA0.f().c(entry2.getKey().getPosition());
            C4448t.e(pointC2, "toScreenLocation(...)");
            this.markerIcons.add(new a(entry2.getValue(), pointC2));
        }
        for (C3101f c3101f : restRooms) {
            LatLng latLngA = c3101f.a();
            C4448t.e(latLngA, "getPosition(...)");
            if (E0.p(cVarA0, latLngA)) {
                Point pointC3 = cVarA0.f().c(c3101f.a());
                C4448t.e(pointC3, "toScreenLocation(...)");
                this.markerIcons.add(new a(this.restRooomImage, pointC3));
            }
        }
        f();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        C4448t.f(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<T> it = this.markerIcons.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(canvas);
        }
    }

    public final void setOnCompletionListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public /* synthetic */ MarkerAppearAnimationView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkerAppearAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onCompletionListener = new Ka.a() { // from class: s9.d
            @Override // Ka.a
            public final Object invoke() {
                return MarkerAppearAnimationView.g();
            }
        };
        this.markerIcons = new ArrayList();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R$drawable.mappin_toilet);
        C4448t.e(bitmapDecodeResource, "decodeResource(...)");
        this.restRooomImage = bitmapDecodeResource;
    }
}
