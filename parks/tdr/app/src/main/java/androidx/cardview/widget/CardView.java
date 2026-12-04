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
import androidx.cardview.R$attr;
import androidx.cardview.R$color;
import androidx.cardview.R$style;
import androidx.cardview.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f7812h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f7813i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f7818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Rect f7819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f7820g;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f7821a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(int i5, int i6, int i7, int i8) {
            CardView.this.f7819f.set(i5, i6, i7, i8);
            CardView cardView = CardView.this;
            Rect rect = cardView.f7818e;
            CardView.super.setPadding(i5 + rect.left, i6 + rect.top, i7 + rect.right, i8 + rect.bottom);
        }

        @Override // androidx.cardview.widget.b
        public void b(Drawable drawable) {
            this.f7821a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public Drawable d() {
            return this.f7821a;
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
        f7813i = aVar;
        aVar.l();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.cardViewStyle);
    }

    public void d(int i5, int i6, int i7, int i8) {
        this.f7818e.set(i5, i6, i7, i8);
        f7813i.k(this.f7820g);
    }

    public ColorStateList getCardBackgroundColor() {
        return f7813i.e(this.f7820g);
    }

    public float getCardElevation() {
        return f7813i.i(this.f7820g);
    }

    public int getContentPaddingBottom() {
        return this.f7818e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f7818e.left;
    }

    public int getContentPaddingRight() {
        return this.f7818e.right;
    }

    public int getContentPaddingTop() {
        return this.f7818e.top;
    }

    public float getMaxCardElevation() {
        return f7813i.d(this.f7820g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f7815b;
    }

    public float getRadius() {
        return f7813i.b(this.f7820g);
    }

    public boolean getUseCompatPadding() {
        return this.f7814a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        c cVar = f7813i;
        if (cVar instanceof androidx.cardview.widget.a) {
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.m(this.f7820g)), View.MeasureSpec.getSize(i5)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i6);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cVar.f(this.f7820g)), View.MeasureSpec.getSize(i6)), mode2);
        }
        super.onMeasure(i5, i6);
    }

    public void setCardBackgroundColor(int i5) {
        f7813i.n(this.f7820g, ColorStateList.valueOf(i5));
    }

    public void setCardElevation(float f5) {
        f7813i.c(this.f7820g, f5);
    }

    public void setMaxCardElevation(float f5) {
        f7813i.o(this.f7820g, f5);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i5) {
        this.f7817d = i5;
        super.setMinimumHeight(i5);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i5) {
        this.f7816c = i5;
        super.setMinimumWidth(i5);
    }

    public void setPreventCornerOverlap(boolean z4) {
        if (z4 != this.f7815b) {
            this.f7815b = z4;
            f7813i.g(this.f7820g);
        }
    }

    public void setRadius(float f5) {
        f7813i.a(this.f7820g, f5);
    }

    public void setUseCompatPadding(boolean z4) {
        if (this.f7814a != z4) {
            this.f7814a = z4;
            f7813i.j(this.f7820g);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i5) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i5);
        Rect rect = new Rect();
        this.f7818e = rect;
        this.f7819f = new Rect();
        a aVar = new a();
        this.f7820g = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CardView, i5, R$style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f7812h);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(R$color.cardview_light_background) : getResources().getColor(R$color.cardview_dark_background));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardMaxElevation, 0.0f);
        this.f7814a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardUseCompatPadding, false);
        this.f7815b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f5 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f7816c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minWidth, 0);
        this.f7817d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        f7813i.h(aVar, context, colorStateList, dimension, dimension2, f5);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f7813i.n(this.f7820g, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i5, int i6, int i7, int i8) {
    }
}
