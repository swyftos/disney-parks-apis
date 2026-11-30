package com.disney.wdpro.ma.support.colorpicker.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.databinding.MaColorPickerBinding;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MACircularHorizontalLinearLayoutManager;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAColorCellView;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAColorPickerRecyclerAdapter;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAMarginItemDecoration;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColor;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorCollection;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorGroup;
import com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar.MAVerticalSeekbar;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.support.util.e0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 F2\u00020\u0001:\u0002EFB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJK\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020&2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007H\u0014J&\u0010.\u001a\u00020&2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0002J\u001e\u00104\u001a\u00020&2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\u0007H\u0002J\b\u00107\u001a\u00020&H\u0002J \u00108\u001a\u00020&2\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020?H\u0016J\u0018\u0010B\u001a\u00020&2\u0006\u0010C\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u000fH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006G"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorPickerBinding;", "adapter", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter;", "centreX", OppStringUtils.EMPTY_STRING, "Ljava/lang/Float;", "centerY", "heightDelta", "listener", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "sliderOffsetInPixel", "itemDecoratorMarginInPixel", "colorCellSizeInPixel", "initialPaletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "numberOfCells", "thumbCellPosition", "initialRecyclerViewColorPosition", "<set-?>", "currentPaletteColor", "getCurrentPaletteColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "setCurrentPaletteColor", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;)V", "currentPaletteColor$delegate", "Lkotlin/properties/ReadWriteProperty;", "setUpView", OppStringUtils.EMPTY_STRING, "paletteColorCollection", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;)V", "setColorChangedListener", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "initPaletteRecyclerView", "paletteColorGroups", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorGroup;", "colorCellItemWidth", "marginSize", "handleInitialColorSelection", "updateThumbCellPosition", "index", "adjustSliderHeightAndOffset", "onItemClicked", "position", "paletteColor", "itemIndex", "onInterceptTouchEvent", OppStringUtils.EMPTY_STRING, "ev", "Landroid/view/MotionEvent;", "onTouchEvent", "event", "updateCurrentColorInfo", "x", "y", "OnColorPickerColorChangedListener", "Companion", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAColorPickerView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n33#2,3:260\n1#3:263\n*S KotlinDebug\n*F\n+ 1 MAColorPickerView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView\n*L\n49#1:260,3\n*E\n"})
public final class MAColorPickerView extends ConstraintLayout {
    private static final float COLOR_CELL_SIZE_IN_DP = 24.0f;
    private static final float ITEM_DECORATOR_MARGIN_IN_DP = 1.0f;
    private static final float SLIDER_OFFSET_IN_DP = 0.0f;

    @Nullable
    private MAColorPickerRecyclerAdapter adapter;

    @NotNull
    private MaColorPickerBinding binding;

    @Nullable
    private Float centerY;

    @Nullable
    private Float centreX;
    private int colorCellSizeInPixel;

    /* JADX INFO: renamed from: currentPaletteColor$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty currentPaletteColor;
    private int heightDelta;
    private MAPaletteColor initialPaletteColor;
    private int initialRecyclerViewColorPosition;
    private int itemDecoratorMarginInPixel;

    @Nullable
    private OnColorPickerColorChangedListener listener;
    private int numberOfCells;
    private int sliderOffsetInPixel;
    private int thumbCellPosition;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MAColorPickerView.class, "currentPaletteColor", "getCurrentPaletteColor()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", 0))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", OppStringUtils.EMPTY_STRING, "onColorChanged", OppStringUtils.EMPTY_STRING, "paletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnColorPickerColorChangedListener {
        void onColorChanged(@NotNull MAPaletteColor paletteColor);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView$initPaletteRecyclerView$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<Integer, MAPaletteColor, Integer, Unit> {
        AnonymousClass1(Object obj) {
            super(3, obj, MAColorPickerView.class, "onItemClicked", "onItemClicked(ILcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;I)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke(((Number) obj).intValue(), (MAPaletteColor) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, MAPaletteColor mAPaletteColor, int i2) {
            Intrinsics.checkNotNullParameter(mAPaletteColor, "p1");
            ((MAColorPickerView) ((CallableReference) this).receiver).onItemClicked(i, mAPaletteColor, i2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorPickerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustSliderHeightAndOffset() {
        int measuredHeight = this.binding.colorPickerRecyclerView.getMeasuredHeight() + (this.sliderOffsetInPixel * 2);
        ViewGroup.LayoutParams layoutParams = this.binding.colorPickerSlider.getLayoutParams();
        layoutParams.height = measuredHeight;
        this.binding.colorPickerSlider.setLayoutParams(layoutParams);
        float f = this.sliderOffsetInPixel / measuredHeight;
        float f2 = 100;
        float f3 = f * f2;
        MAVerticalSeekbar mAVerticalSeekbar = this.binding.colorPickerSlider;
        Intrinsics.checkNotNullExpressionValue(mAVerticalSeekbar, "colorPickerSlider");
        mAVerticalSeekbar.initialisePositions(f3, f2 - f3, this.numberOfCells, this.thumbCellPosition);
        this.binding.colorPickerSlider.refreshSnap();
    }

    private final MAPaletteColor getCurrentPaletteColor() {
        return (MAPaletteColor) this.currentPaletteColor.getValue(this, $$delegatedProperties[0]);
    }

    private final void handleInitialColorSelection(List<MAPaletteColorGroup> paletteColorGroups, MAPaletteColor initialPaletteColor) {
        Object next;
        int size = paletteColorGroups.size();
        for (int i = 0; i < size; i++) {
            MAPaletteColorGroup mAPaletteColorGroup = paletteColorGroups.get(i);
            this.numberOfCells = mAPaletteColorGroup.getColorsGroup().size();
            Iterator<T> it = mAPaletteColorGroup.getColorsGroup().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((MAPaletteColor) next).getHexColorCode(), initialPaletteColor.getHexColorCode()));
            MAPaletteColor mAPaletteColor = (MAPaletteColor) next;
            if (mAPaletteColor != null) {
                this.initialRecyclerViewColorPosition = i;
                int iIndexOf = mAPaletteColorGroup.getColorsGroup().indexOf(mAPaletteColor);
                if (iIndexOf != -1) {
                    updateThumbCellPosition(iIndexOf);
                }
                setCurrentPaletteColor(initialPaletteColor);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initPaletteRecyclerView(List<MAPaletteColorGroup> paletteColorGroups, int colorCellItemWidth, int marginSize) {
        this.adapter = new MAColorPickerRecyclerAdapter(paletteColorGroups, colorCellItemWidth, marginSize, new AnonymousClass1(this));
        this.binding.colorPickerRecyclerView.setHasFixedSize(true);
        this.binding.colorPickerRecyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.binding.colorPickerRecyclerView;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new MACircularHorizontalLinearLayoutManager(context, colorCellItemWidth));
        this.binding.colorPickerRecyclerView.setItemAnimator((RecyclerView.n) null);
        this.binding.colorPickerRecyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView.initPaletteRecyclerView.2
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                LinearLayout linearLayout;
                int i;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                if (newState == 0) {
                    Float f = MAColorPickerView.this.centreX;
                    Float f2 = MAColorPickerView.this.centerY;
                    if (f == null || f2 == null || (linearLayout = (LinearLayout) MAColorPickerView.this.binding.colorPickerRecyclerView.findChildViewUnder(f.floatValue(), f2.floatValue())) == null || linearLayout.getChildCount() - 1 < (i = MAColorPickerView.this.numberOfCells - (MAColorPickerView.this.thumbCellPosition + 1))) {
                        return;
                    }
                    View view = (View) SequencesKt.elementAt(x0.a(linearLayout), i);
                    if (view instanceof MAColorCellView) {
                        MAColorPickerView.this.setCurrentPaletteColor(((MAColorCellView) view).getPaletteColor());
                    }
                }
            }
        });
        if (marginSize != 0) {
            this.binding.colorPickerRecyclerView.addItemDecoration(new MAMarginItemDecoration(new Rect(0, 0, marginSize, 0)));
        }
        if (this.binding.colorPickerRecyclerView.getOnFlingListener() == null) {
            new q().attachToRecyclerView(this.binding.colorPickerRecyclerView);
        }
        MAColorPickerRecyclerAdapter mAColorPickerRecyclerAdapter = this.adapter;
        if (mAColorPickerRecyclerAdapter != null) {
            mAColorPickerRecyclerAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemClicked(int position, MAPaletteColor paletteColor, int itemIndex) {
        this.binding.colorPickerRecyclerView.smoothScrollToPosition(position);
        updateThumbCellPosition(itemIndex);
        setCurrentPaletteColor(paletteColor);
        this.binding.colorPickerSlider.refreshSnap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentPaletteColor(MAPaletteColor mAPaletteColor) {
        this.currentPaletteColor.setValue(this, $$delegatedProperties[0], mAPaletteColor);
    }

    public static /* synthetic */ void setUpView$default(MAColorPickerView mAColorPickerView, MAPaletteColorCollection mAPaletteColorCollection, MAPaletteColor mAPaletteColor, Integer num, Integer num2, Integer num3, OnColorPickerColorChangedListener onColorPickerColorChangedListener, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        if ((i & 32) != 0) {
            onColorPickerColorChangedListener = null;
        }
        mAColorPickerView.setUpView(mAPaletteColorCollection, mAPaletteColor, num, num2, num3, onColorPickerColorChangedListener);
    }

    private final void updateCurrentColorInfo(float x, float y) {
        Object next;
        LinearLayout linearLayout = (LinearLayout) this.binding.colorPickerRecyclerView.findChildViewUnder(x, y);
        if (linearLayout != null) {
            Iterator it = x0.a(linearLayout).iterator();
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

    private final void updateThumbCellPosition(int index) {
        this.thumbCellPosition = this.numberOfCells - (index + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.centreX = Float.valueOf(this.binding.colorPickerRecyclerView.getX() + (this.binding.colorPickerRecyclerView.getWidth() / 2));
        this.centerY = Float.valueOf(this.binding.colorPickerRecyclerView.getY() + (this.binding.colorPickerRecyclerView.getHeight() / 2));
        this.heightDelta = (getMeasuredHeight() - this.binding.colorPickerRecyclerView.getMeasuredHeight()) / 2;
    }

    public boolean onTouchEvent(@NotNull MotionEvent event) {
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

    public final void setColorChangedListener(@Nullable OnColorPickerColorChangedListener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpView(@NotNull MAPaletteColorCollection paletteColorCollection, @NotNull MAPaletteColor initialPaletteColor, @Nullable Integer colorCellSizeInPixel, @Nullable Integer itemDecoratorMarginInPixel, @Nullable Integer sliderOffsetInPixel, @Nullable OnColorPickerColorChangedListener listener) {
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
        List<MAPaletteColorGroup> paletteColors = paletteColorCollection.getPaletteColors();
        handleInitialColorSelection(paletteColors, initialPaletteColor);
        if (this.adapter == null) {
            initPaletteRecyclerView(paletteColors, this.colorCellSizeInPixel, this.itemDecoratorMarginInPixel);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView.setUpView.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MAColorPickerView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                MAColorPickerView.this.adjustSliderHeightAndOffset();
                MAColorPickerView.this.binding.colorPickerRecyclerView.smoothScrollToPosition(MAColorPickerView.this.initialRecyclerViewColorPosition);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaColorPickerBinding maColorPickerBindingInflate = MaColorPickerBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maColorPickerBindingInflate, "inflate(...)");
        this.binding = maColorPickerBindingInflate;
        this.sliderOffsetInPixel = e0.d(AnimUtils.SCALE_DOWN, context);
        this.itemDecoratorMarginInPixel = e0.d(1.0f, context);
        this.colorCellSizeInPixel = e0.d(COLOR_CELL_SIZE_IN_DP, context);
        Delegates delegates = Delegates.INSTANCE;
        final Object obj = null;
        this.currentPaletteColor = new ObservableProperty<MAPaletteColor>(obj) { // from class: com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView$special$$inlined$observable$1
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
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAColorPickerView, i, i);
        try {
            this.sliderOffsetInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorPickerView_sliderOffsetInDp, this.sliderOffsetInPixel);
            this.itemDecoratorMarginInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorPickerView_itemDecoratorMarginInDp, this.itemDecoratorMarginInPixel);
            this.colorCellSizeInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorPickerView_colorCellSizeInDp, this.colorCellSizeInPixel);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ MAColorPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
