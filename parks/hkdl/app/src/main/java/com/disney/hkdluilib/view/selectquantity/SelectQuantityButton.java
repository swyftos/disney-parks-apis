package com.disney.hkdluilib.view.selectquantity;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewSelectQuantityBinding;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityButton;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import j70.c;
import j70.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0015J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewSelectQuantityBinding;", "value", "currentQuantity", "setCurrentQuantity", "(I)V", "bind", "", "displayModel", "Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;", "onClickMinus", "Lkotlin/Function1;", "onClickPlus", "checkEnable", "maxQuantity", "minQuantity", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectQuantityButton extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewSelectQuantityBinding binding;
    private int currentQuantity;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectQuantityButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$5$1(SelectQuantityButton selectQuantityButton, SelectQuantityDisplayModel selectQuantityDisplayModel, Function1 function1, View view) {
        if (selectQuantityButton.currentQuantity > selectQuantityDisplayModel.getMinQuantity()) {
            selectQuantityButton.setCurrentQuantity(selectQuantityButton.currentQuantity - 1);
            function1.invoke(Integer.valueOf(selectQuantityButton.currentQuantity));
            selectQuantityButton.checkEnable(selectQuantityButton.currentQuantity, selectQuantityDisplayModel.getMaxQuantity(), selectQuantityDisplayModel.getMinQuantity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$6$1(SelectQuantityButton selectQuantityButton, SelectQuantityDisplayModel selectQuantityDisplayModel, Function1 function1, View view) {
        if (selectQuantityButton.currentQuantity < selectQuantityDisplayModel.getMaxQuantity()) {
            selectQuantityButton.setCurrentQuantity(selectQuantityButton.currentQuantity + 1);
            function1.invoke(Integer.valueOf(selectQuantityButton.currentQuantity));
            selectQuantityButton.checkEnable(selectQuantityButton.currentQuantity, selectQuantityDisplayModel.getMaxQuantity(), selectQuantityDisplayModel.getMinQuantity());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkEnable(int currentQuantity, int maxQuantity, int minQuantity) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(a.getColor(getContext(), c.hyperion_blue_300));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        ImageView imageView = this.binding.minus;
        imageView.setImageTintList(currentQuantity > minQuantity ? null : colorStateListValueOf);
        imageView.setEnabled(currentQuantity > minQuantity);
        ImageView imageView2 = this.binding.plus;
        if (currentQuantity < maxQuantity) {
            colorStateListValueOf = null;
        }
        imageView2.setImageTintList(colorStateListValueOf);
        imageView2.setEnabled(currentQuantity < maxQuantity);
    }

    private final void setCurrentQuantity(int i) {
        this.currentQuantity = i;
        this.binding.quantity.setText(String.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(final SelectQuantityDisplayModel displayModel, final Function1<? super Integer, Unit> onClickMinus, final Function1<? super Integer, Unit> onClickPlus) {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        Intrinsics.checkNotNullParameter(onClickMinus, "onClickMinus");
        Intrinsics.checkNotNullParameter(onClickPlus, "onClickPlus");
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(displayModel.getContainerWidthRes())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.select_quantity_container_small));
        }
        int iIntValue = ((Number) objValueOf).intValue();
        ConstraintLayout constraintLayout = this.binding.container;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).width = iIntValue;
        ((ViewGroup.MarginLayoutParams) bVar).height = -2;
        constraintLayout.setLayoutParams(bVar);
        try {
            objValueOf2 = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(displayModel.getButtonSizeRes())));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(objValueOf2) != null) {
            objValueOf2 = Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.select_quantity_button_small));
        }
        int iIntValue2 = ((Number) objValueOf2).intValue();
        ImageView imageView = this.binding.minus;
        imageView.setContentDescription(displayModel.getMinusButtonContentDescriptionValue());
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        ((ViewGroup.MarginLayoutParams) bVar2).width = iIntValue2;
        ((ViewGroup.MarginLayoutParams) bVar2).height = iIntValue2;
        imageView.setLayoutParams(bVar2);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: fm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectQuantityButton.bind$lambda$5$1(this.a, displayModel, onClickMinus, view);
            }
        });
        ImageView imageView2 = this.binding.plus;
        imageView2.setContentDescription(displayModel.getPlusButtonContentDescriptionValue());
        ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
        ((ViewGroup.MarginLayoutParams) bVar3).width = iIntValue2;
        ((ViewGroup.MarginLayoutParams) bVar3).height = iIntValue2;
        imageView2.setLayoutParams(bVar3);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: fm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectQuantityButton.bind$lambda$6$1(this.a, displayModel, onClickPlus, view);
            }
        });
        TextView textView = this.binding.quantity;
        textView.setContentDescription(displayModel.getQuantityContentDescriptionValue());
        try {
            objValueOf3 = Result.constructor-impl(Float.valueOf(textView.getResources().getDimension(displayModel.getFontSizeRes())));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            objValueOf3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.exceptionOrNull-impl(objValueOf3) != null) {
            objValueOf3 = Float.valueOf(textView.getResources().getDimension(d.font_size_16));
        }
        textView.setTextSize(0, ((Number) objValueOf3).floatValue());
        setCurrentQuantity(displayModel.getDefaultQuantity());
        textView.setText(String.valueOf(displayModel.getDefaultQuantity()));
        checkEnable(this.currentQuantity, displayModel.getMaxQuantity(), displayModel.getMinQuantity());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectQuantityButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SelectQuantityButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewSelectQuantityBinding viewSelectQuantityBindingInflate = ViewSelectQuantityBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewSelectQuantityBindingInflate, "inflate(...)");
        this.binding = viewSelectQuantityBindingInflate;
    }

    public /* synthetic */ SelectQuantityButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
