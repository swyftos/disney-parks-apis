package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.LayoutParallaxStarsBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0012J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/ParallaxView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/disney/wdpro/dine/ui/databinding/LayoutParallaxStarsBinding;", "starsLeft", "Landroid/widget/ImageView;", "starsRight", "scaleMultiplier", "", "scrollSpeedLimiter", "rotationSpeedLimiter", "rotationDirection", "", "currentY", "originalXScale", "originalYScale", "animate", "", "yChange", "onSaveInstanceState", "Landroid/os/Parcelable;", "onRestoreInstanceState", "state", "scale", "scroll", "rotate", "SavedState", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParallaxView extends FrameLayout {

    @NotNull
    private LayoutParallaxStarsBinding binding;
    private float currentY;
    private float originalXScale;
    private float originalYScale;
    private int rotationDirection;
    private float rotationSpeedLimiter;
    private float scaleMultiplier;
    private float scrollSpeedLimiter;

    @NotNull
    private final ImageView starsLeft;

    @NotNull
    private final ImageView starsRight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParallaxView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.scaleMultiplier = 1.0f;
        this.scrollSpeedLimiter = 1.0f;
        this.rotationSpeedLimiter = 1.0f;
        this.rotationDirection = 1;
        LayoutParallaxStarsBinding layoutParallaxStarsBindingInflate = LayoutParallaxStarsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutParallaxStarsBindingInflate, "inflate(...)");
        this.binding = layoutParallaxStarsBindingInflate;
        ImageView imageView = layoutParallaxStarsBindingInflate.starsLeft;
        Intrinsics.checkNotNullExpressionValue(imageView, "starsLeft");
        this.starsLeft = imageView;
        ImageView imageView2 = this.binding.starsRight;
        Intrinsics.checkNotNullExpressionValue(imageView2, "starsRight");
        this.starsRight = imageView2;
        this.originalXScale = imageView.getScaleX();
        this.originalYScale = imageView.getScaleY();
        setSaveEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ParallaxView, 0, 0);
        try {
            this.scaleMultiplier = typedArrayObtainStyledAttributes.getFloat(R.styleable.ParallaxView_scaleMultiplier, 1.0f);
            this.scrollSpeedLimiter = typedArrayObtainStyledAttributes.getFloat(R.styleable.ParallaxView_scrollSpeedLimiter, 1.0f);
            this.rotationSpeedLimiter = typedArrayObtainStyledAttributes.getFloat(R.styleable.ParallaxView_rotationSpeedLimiter, 1.0f);
            if (!typedArrayObtainStyledAttributes.getBoolean(R.styleable.ParallaxView_clockwise, true)) {
                this.rotationDirection = -1;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void rotate() {
        this.starsLeft.setRotation(this.rotationDirection * (this.currentY / this.rotationSpeedLimiter));
        this.starsRight.setRotation(this.rotationDirection * (this.currentY / this.rotationSpeedLimiter));
    }

    private final void scale() {
        float f = this.currentY * this.scaleMultiplier;
        ImageView imageView = this.starsLeft;
        imageView.setScaleX(this.originalXScale + f);
        imageView.setScaleY(this.originalYScale + f);
        ImageView imageView2 = this.starsRight;
        imageView2.setScaleX(this.originalXScale + f);
        imageView2.setScaleY(this.originalYScale + f);
    }

    private final void scroll() {
        int i = (int) (this.currentY * this.scrollSpeedLimiter);
        this.starsRight.setScrollY(i);
        this.starsLeft.setScrollY(i);
    }

    public final void animate(int yChange) {
        this.currentY += yChange;
        scale();
        rotate();
        scroll();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@Nullable Parcelable state) {
        if (!(state instanceof SavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.currentY = savedState.getPersistedYValue();
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.setPersistedYValue(this.currentY);
        return savedState;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/ParallaxView$SavedState;", "Landroid/view/View$BaseSavedState;", "source", "Landroid/os/Parcel;", "<init>", "(Landroid/os/Parcel;)V", "superState", "Landroid/os/Parcelable;", "(Landroid/os/Parcelable;)V", "persistedYValue", "", "getPersistedYValue", "()F", "setPersistedYValue", "(F)V", "writeToParcel", "", "out", "flags", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SavedState extends View.BaseSavedState {
        private float persistedYValue;

        @JvmField
        @NotNull
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.ParallaxView$SavedState$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ParallaxView.SavedState createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new ParallaxView.SavedState(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ParallaxView.SavedState[] newArray(int size) {
                return new ParallaxView.SavedState[size];
            }
        };

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(@NotNull Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "source");
            this.persistedYValue = parcel.readFloat();
        }

        public final float getPersistedYValue() {
            return this.persistedYValue;
        }

        public final void setPersistedYValue(float f) {
            this.persistedYValue = f;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, flags);
            out.writeFloat(this.persistedYValue);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(@NotNull Parcelable parcelable) {
            super(parcelable);
            Intrinsics.checkNotNullParameter(parcelable, "superState");
        }
    }
}
