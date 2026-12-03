package androidx.swiperefreshlayout.widget;

import Ta.Q;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.swiperefreshlayout.R$styleable;

/* JADX INFO: compiled from: CircleImageView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation.AnimationListener f12754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12756c;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircleImageView.java */
    private static class C0131a extends OvalShape {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f12757a = new Paint();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f12759c;

        C0131a(a aVar, int i5) {
            this.f12759c = aVar;
            this.f12758b = i5;
            b((int) rect().width());
        }

        private void b(int i5) {
            float f5 = i5 / 2;
            this.f12757a.setShader(new RadialGradient(f5, f5, this.f12758b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.f12759c.getWidth() / 2;
            float f5 = width;
            float height = this.f12759c.getHeight() / 2;
            canvas.drawCircle(f5, height, f5, this.f12757a);
            canvas.drawCircle(f5, height, width - this.f12758b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f5, float f6) {
            super.onResize(f5, f6);
            b((int) f5);
        }
    }

    a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f5 = getContext().getResources().getDisplayMetrics().density;
        int i5 = (int) (1.75f * f5);
        int i6 = (int) (0.0f * f5);
        this.f12755b = (int) (3.5f * f5);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(R$styleable.SwipeRefreshLayout);
        this.f12756c = typedArrayObtainStyledAttributes.getColor(R$styleable.SwipeRefreshLayout_swipeRefreshLayoutProgressSpinnerBackgroundColor, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            Q.s0(this, f5 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0131a(this, this.f12755b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f12755b, i6, i5, 503316480);
            int i7 = this.f12755b;
            setPadding(i7, i7, i7, i7);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f12756c);
        Q.o0(this, shapeDrawable);
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f12754a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f12754a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f12754a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f12755b * 2), getMeasuredHeight() + (this.f12755b * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i5);
            this.f12756c = i5;
        }
    }
}
