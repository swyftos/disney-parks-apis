package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

import Ka.l;
import U7.D0;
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
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.c;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;
import jp.tokyodisneyresort.portalapp.utils.V;
import jp.tokyodisneyresort.portalapp.utils.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: MarkerAppearAnimationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "f", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;", "markerIcon", "Landroid/animation/Animator;", "c", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;)Landroid/animation/Animator;", "icon", "", "animatedValue", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;F)V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "render", "", "Lcom/google/android/gms/maps/model/f;", "restRooms", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/c;Ljava/util/List;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lkotlin/Function0;", "a", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "", "b", "Ljava/util/List;", "markerIcons", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "restRooomImage", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MarkerAppearAnimationView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<a> markerIcons;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Bitmap restRooomImage;

    /* JADX INFO: compiled from: MarkerAppearAnimationView.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010 \u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010#\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Point;", "point", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Point;)V", "Landroid/graphics/Canvas;", "canvas", "Lza/G;", "a", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Bitmap;", "", "b", "F", "getScale", "()F", "(F)V", "scale", "", "c", "I", "getLeft", "()I", "left", "d", "getTop", "top", "e", "getRight", "right", "f", "getBottom", "bottom", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "getSrc", "()Landroid/graphics/Rect;", "src", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Bitmap bitmap;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private float scale;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int left;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int top;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int right;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int bottom;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Rect src;

        public a(Bitmap bitmap, Point point) {
            C1346t.f(bitmap, "bitmap");
            C1346t.f(point, "point");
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
            C1346t.f(canvas, "canvas");
            float f = 1;
            float f2 = 2;
            canvas.drawBitmap(this.bitmap, this.src, new RectF(this.left + (((f - this.scale) * this.bitmap.getWidth()) / f2), this.top + ((f - this.scale) * this.bitmap.getHeight()), this.right - (((f - this.scale) * this.bitmap.getWidth()) / f2), this.bottom), (Paint) null);
        }

        public final void b(float f) {
            this.scale = f;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/MarkerAppearAnimationView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ l a;
        final /* synthetic */ l b;
        final /* synthetic */ MarkerAppearAnimationView c;

        public b(l lVar, l lVar2, MarkerAppearAnimationView markerAppearAnimationView) {
            this.a = lVar;
            this.b = lVar2;
            this.c = markerAppearAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C1346t.f(animation, "animation");
            this.a.invoke(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            this.c.getOnCompletionListener().invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            C1346t.f(animation, "animation");
            this.b.invoke(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarkerAppearAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    private final Animator c(final a markerIcon) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new p033l9.a());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t9.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MarkerAppearAnimationView.d(this.a, markerIcon, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setStartDelay((long) (new Random().nextFloat() * 400));
        C1346t.e(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(MarkerAppearAnimationView markerAppearAnimationView, a aVar, ValueAnimator animator) {
        C1346t.f(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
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
        animatorSet.addListener(new b(V.a, W.a, this));
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g() {
        return G.a;
    }

    public final Ka.a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    public final void h(c render, List<f> restRooms) {
        C1346t.f(render, "render");
        C1346t.f(restRooms, "restRooms");
        com.google.android.gms.maps.c map = render.getMap();
        this.markerIcons.clear();
        for (Map.Entry<TdrClusterItem, Bitmap> entry : render.f0().entrySet()) {
            Point pointC = map.f().c(entry.getKey().getLatLng());
            C1346t.e(pointC, "toScreenLocation(...)");
            this.markerIcons.add(new a(entry.getValue(), pointC));
        }
        for (Map.Entry<w6.a<TdrClusterItem>, Bitmap> entry2 : render.e0().entrySet()) {
            Point pointC2 = map.f().c(entry2.getKey().getPosition());
            C1346t.e(pointC2, "toScreenLocation(...)");
            this.markerIcons.add(new a(entry2.getValue(), pointC2));
        }
        for (f fVar : restRooms) {
            LatLng latLngA = fVar.a();
            C1346t.e(latLngA, "getPosition(...)");
            if (D0.p(map, latLngA)) {
                Point pointC3 = map.f().c(fVar.a());
                C1346t.e(pointC3, "toScreenLocation(...)");
                this.markerIcons.add(new a(this.restRooomImage, pointC3));
            }
        }
        f();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        C1346t.f(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<T> it = this.markerIcons.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(canvas);
        }
    }

    public final void setOnCompletionListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public /* synthetic */ MarkerAppearAnimationView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkerAppearAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onCompletionListener = new Ka.a() { // from class: t9.d
            @Override // Ka.a
            public final Object invoke() {
                return MarkerAppearAnimationView.g();
            }
        };
        this.markerIcons = new ArrayList();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.mappin_toilet);
        C1346t.e(bitmapDecodeResource, "decodeResource(...)");
        this.restRooomImage = bitmapDecodeResource;
    }
}
