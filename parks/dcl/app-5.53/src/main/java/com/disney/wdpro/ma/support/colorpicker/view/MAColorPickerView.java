package com.disney.wdpro.ma.support.colorpicker.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.disney.wdpro.ma.support.colorpicker.R$styleable;
import com.disney.wdpro.ma.support.colorpicker.databinding.MaColorPickerBinding;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAColorCellView;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColor;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorCollection;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: MAColorPickerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0002?@B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020&2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010(R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00103R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00102R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00102R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00102R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u00104R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R/\u0010>\u001a\u0004\u0018\u00010\u00152\b\u00107\u001a\u0004\u0018\u00010\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", "", "updateThumbCellPosition", "(I)V", "", "x", "y", "updateCurrentColorInfo", "(FF)V", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "paletteColorCollection", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "initialPaletteColor", "colorCellSizeInPixel", "itemDecoratorMarginInPixel", "sliderOffsetInPixel", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "listener", "setUpView", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;)V", "setColorChangedListener", "(Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "event", "onTouchEvent", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorPickerBinding;", "binding", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorPickerBinding;", "centreX", "Ljava/lang/Float;", "centerY", "heightDelta", "I", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "numberOfCells", "thumbCellPosition", "<set-?>", "currentPaletteColor$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCurrentPaletteColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "setCurrentPaletteColor", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;)V", "currentPaletteColor", "Companion", "OnColorPickerColorChangedListener", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAColorPickerView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n33#2,3:260\n1#3:263\n*S KotlinDebug\n*F\n+ 1 MAColorPickerView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView\n*L\n49#1:260,3\n*E\n"})
public final class MAColorPickerView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MAColorPickerView.class, "currentPaletteColor", "getCurrentPaletteColor()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", 0))};
    private MaColorPickerBinding binding;
    private Float centerY;
    private Float centreX;
    private int colorCellSizeInPixel;

    /* JADX INFO: renamed from: currentPaletteColor$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty currentPaletteColor;
    private int heightDelta;
    private MAPaletteColor initialPaletteColor;
    private int itemDecoratorMarginInPixel;
    private OnColorPickerColorChangedListener listener;
    private int numberOfCells;
    private int sliderOffsetInPixel;
    private int thumbCellPosition;

    /* JADX INFO: compiled from: MAColorPickerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "", "onColorChanged", "", "paletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnColorPickerColorChangedListener {
        void onColorChanged(MAPaletteColor paletteColor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAColorPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAColorPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaColorPickerBinding maColorPickerBindingInflate = MaColorPickerBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maColorPickerBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maColorPickerBindingInflate;
        this.sliderOffsetInPixel = ViewUtil.convertDpToPixel(0.0f, context);
        this.itemDecoratorMarginInPixel = ViewUtil.convertDpToPixel(1.0f, context);
        this.colorCellSizeInPixel = ViewUtil.convertDpToPixel(24.0f, context);
        Delegates delegates = Delegates.INSTANCE;
        final Object obj = null;
        this.currentPaletteColor = new ObservableProperty<MAPaletteColor>(obj) { // from class: com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, MAPaletteColor oldValue, MAPaletteColor newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                MAPaletteColor mAPaletteColor = newValue;
                MAPaletteColor mAPaletteColor2 = oldValue;
                if (mAPaletteColor == null || Intrinsics.areEqual(mAPaletteColor2, mAPaletteColor)) {
                    return;
                }
                this.binding.colorPickerSlider.updateThumbWithPosition(mAPaletteColor.getHexColorCode(), this.thumbCellPosition);
                MAColorPickerView.OnColorPickerColorChangedListener onColorPickerColorChangedListener = this.listener;
                if (onColorPickerColorChangedListener != null) {
                    onColorPickerColorChangedListener.onColorChanged(mAPaletteColor);
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MAColorPickerView, i, i);
        try {
            this.sliderOffsetInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorPickerView_sliderOffsetInDp, this.sliderOffsetInPixel);
            this.itemDecoratorMarginInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorPickerView_itemDecoratorMarginInDp, this.itemDecoratorMarginInPixel);
            this.colorCellSizeInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorPickerView_colorCellSizeInDp, this.colorCellSizeInPixel);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final MAPaletteColor getCurrentPaletteColor() {
        return (MAPaletteColor) this.currentPaletteColor.getValue(this, $$delegatedProperties[0]);
    }

    private final void setCurrentPaletteColor(MAPaletteColor mAPaletteColor) {
        this.currentPaletteColor.setValue(this, $$delegatedProperties[0], mAPaletteColor);
    }

    public final void setUpView(MAPaletteColorCollection paletteColorCollection, MAPaletteColor initialPaletteColor, Integer colorCellSizeInPixel, Integer itemDecoratorMarginInPixel, Integer sliderOffsetInPixel, OnColorPickerColorChangedListener listener) {
        Intrinsics.checkNotNullParameter(paletteColorCollection, "paletteColorCollection");
        Intrinsics.checkNotNullParameter(initialPaletteColor, "initialPaletteColor");
        if (colorCellSizeInPixel != null) {
            this.colorCellSizeInPixel = colorCellSizeInPixel.intValue();
        }
        if (itemDecoratorMarginInPixel != null) {
            this.itemDecoratorMarginInPixel = itemDecoratorMarginInPixel.intValue();
        }
        if (sliderOffsetInPixel != null) {
            this.sliderOffsetInPixel = sliderOffsetInPixel.intValue();
        }
        setColorChangedListener(listener);
        this.initialPaletteColor = initialPaletteColor;
        throw null;
    }

    public final void setColorChangedListener(OnColorPickerColorChangedListener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.centreX = Float.valueOf(this.binding.colorPickerRecyclerView.getX() + (this.binding.colorPickerRecyclerView.getWidth() / 2));
        this.centerY = Float.valueOf(this.binding.colorPickerRecyclerView.getY() + (this.binding.colorPickerRecyclerView.getHeight() / 2));
        this.heightDelta = (getMeasuredHeight() - this.binding.colorPickerRecyclerView.getMeasuredHeight()) / 2;
    }

    private final void updateThumbCellPosition(int index) {
        this.thumbCellPosition = this.numberOfCells - (index + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPointerCount() <= 1) {
            Float f = this.centreX;
            if (f != null) {
                updateCurrentColorInfo(f.floatValue(), event.getY() - this.heightDelta);
            }
            this.binding.colorPickerRecyclerView.dispatchTouchEvent(MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), event.getX(), event.getY() - this.heightDelta, event.getMetaState()));
            this.binding.colorPickerSlider.dispatchTouchEvent(event);
        }
        return true;
    }

    private final void updateCurrentColorInfo(float x, float y) {
        Object next;
        LinearLayout linearLayout = (LinearLayout) this.binding.colorPickerRecyclerView.findChildViewUnder(x, y);
        if (linearLayout != null) {
            Iterator it = ViewGroupKt.getChildren(linearLayout).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                View view = (View) next;
                if (y >= view.getTop() && y < view.getBottom()) {
                    break;
                }
            }
            View view2 = (View) next;
            if (view2 == null || !(view2 instanceof MAColorCellView)) {
                return;
            }
            MAColorCellView mAColorCellView = (MAColorCellView) view2;
            updateThumbCellPosition(mAColorCellView.getCellIndex());
            setCurrentPaletteColor(mAColorCellView.getPaletteColor());
        }
    }
}
