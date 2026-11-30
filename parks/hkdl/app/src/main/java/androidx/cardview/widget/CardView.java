package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    private static final c IMPL;
    private final b mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f2322a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(int i6, int i7, int i8, int i9) {
            CardView.this.mShadowBounds.set(i6, i7, i8, i9);
            CardView cardView = CardView.this;
            Rect rect = cardView.mContentPadding;
            CardView.super.setPadding(i6 + rect.left, i7 + rect.top, i8 + rect.right, i9 + rect.bottom);
        }

        @Override // androidx.cardview.widget.b
        public boolean b() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public void c(Drawable drawable) {
            this.f2322a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public Drawable d() {
            return this.f2322a;
        }

        @Override // androidx.cardview.widget.b
        public boolean e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public View f() {
            return CardView.this;
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        IMPL = aVar;
        aVar.n();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w.a.f22342a);
    }

    public void d(int i6, int i7, int i8, int i9) {
        this.mContentPadding.set(i6, i7, i8, i9);
        IMPL.e(this.mCardViewDelegate);
    }

    public ColorStateList getCardBackgroundColor() {
        return IMPL.j(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.d(this.mCardViewDelegate);
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.b(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return IMPL.a(this.mCardViewDelegate);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        c cVar = IMPL;
        if (cVar instanceof androidx.cardview.widget.a) {
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.f(this.mCardViewDelegate)), View.MeasureSpec.getSize(i6)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.c(this.mCardViewDelegate)), View.MeasureSpec.getSize(i7)), mode2);
        }
        super.onMeasure(i6, i7);
    }

    public void setCardBackgroundColor(int i6) {
        IMPL.o(this.mCardViewDelegate, ColorStateList.valueOf(i6));
    }

    public void setCardElevation(float f6) {
        IMPL.i(this.mCardViewDelegate, f6);
    }

    public void setMaxCardElevation(float f6) {
        IMPL.g(this.mCardViewDelegate, f6);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i6) {
        this.mUserSetMinHeight = i6;
        super.setMinimumHeight(i6);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i6) {
        this.mUserSetMinWidth = i6;
        super.setMinimumWidth(i6);
    }

    @Override // android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i6, int i7, int i8, int i9) {
    }

    public void setPreventCornerOverlap(boolean z6) {
        if (z6 != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z6;
            IMPL.k(this.mCardViewDelegate);
        }
    }

    public void setRadius(float f6) {
        IMPL.h(this.mCardViewDelegate, f6);
    }

    public void setUseCompatPadding(boolean z6) {
        if (this.mCompatPadding != z6) {
            this.mCompatPadding = z6;
            IMPL.m(this.mCardViewDelegate);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i6) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i6);
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        a aVar = new a();
        this.mCardViewDelegate = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w.d.f22346a, i6, w.c.f22345a);
        if (typedArrayObtainStyledAttributes.hasValue(w.d.f22349d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(w.d.f22349d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(w.b.f22344b) : getResources().getColor(w.b.f22343a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(w.d.f22350e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(w.d.f22351f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(w.d.f22352g, 0.0f);
        this.mCompatPadding = typedArrayObtainStyledAttributes.getBoolean(w.d.f22354i, false);
        this.mPreventCornerOverlap = typedArrayObtainStyledAttributes.getBoolean(w.d.f22353h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22355j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22357l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22359n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22358m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22356k, dimensionPixelSize);
        float f6 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22347b, 0);
        this.mUserSetMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.d.f22348c, 0);
        typedArrayObtainStyledAttributes.recycle();
        IMPL.l(aVar, context, colorStateList, dimension, dimension2, f6);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        IMPL.o(this.mCardViewDelegate, colorStateList);
    }
}
