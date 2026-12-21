package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.support.hyperion.R$color;
import com.disney.wdpro.ma.support.hyperion.R$dimen;
import com.disney.wdpro.ma.support.hyperion.R$drawable;
import com.disney.wdpro.ma.support.hyperion.R$style;
import com.disney.wdpro.ma.support.hyperion.R$styleable;
import com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAHyperionRadioButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioButton;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getPaddingTop", "typedArray", "Landroid/content/res/TypedArray;", "setIsClickable", "", "setPadding", "setTextColor", "setTypeFace", "Companion", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAHyperionRadioButton extends AppCompatRadioButton implements MAViewExtensions {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAHyperionRadioButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions
    public Typeface getTypeface(TypedArray typedArray, Context context, int i, int i2) {
        return MAViewExtensions.DefaultImpls.getTypeface(this, typedArray, context, i, i2);
    }

    public void runWithSafeRecycle(TypedArray typedArray, Function1<? super TypedArray, Unit> function1) {
        MAViewExtensions.DefaultImpls.runWithSafeRecycle(this, typedArray, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setButtonDrawable(R$drawable.ma_radio_button_selector);
        final TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MAHyperionRadioButton, i, R$style.DefaultMAHyperionRadioButtonStyle);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…adioButtonStyle\n        )");
        runWithSafeRecycle(typedArrayObtainStyledAttributes, new Function1<TypedArray, Unit>() { // from class: com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioButton.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                invoke2(typedArray);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TypedArray runWithSafeRecycle) {
                Intrinsics.checkNotNullParameter(runWithSafeRecycle, "$this$runWithSafeRecycle");
                MAHyperionRadioButton.this.setPadding(typedArrayObtainStyledAttributes);
                MAHyperionRadioButton.this.setTextColor(typedArrayObtainStyledAttributes);
                MAHyperionRadioButton.this.setTypeFace(typedArrayObtainStyledAttributes);
                MAHyperionRadioButton.this.setIsClickable(typedArrayObtainStyledAttributes);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setIsClickable(TypedArray typedArray) {
        setClickable(typedArray.getBoolean(R$styleable.MAHyperionRadioButton_android_clickable, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setPadding(TypedArray typedArray) {
        setPaddingRelative(typedArray.getDimensionPixelSize(R$styleable.MAHyperionRadioButton_android_paddingStart, getContext().getResources().getDimensionPixelSize(R$dimen.ma_default_radio_btn_to_text_padding)), getPaddingTop(typedArray), getPaddingRight(), getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setTextColor(TypedArray typedArray) {
        setTextColor(typedArray.getColor(R$styleable.MAHyperionRadioButton_android_textColor, ContextCompat.getColor(getContext(), R$color.hyperion_slate_900)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setTypeFace(TypedArray typedArray) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Typeface typeface$default = MATypedArrayExtensions.DefaultImpls.getTypeface$default(this, typedArray, context, R$styleable.MAHyperionRadioButton_android_fontFamily, 0, 4, null);
        if (typeface$default != null) {
            setTypeface(typeface$default);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getPaddingTop(TypedArray typedArray) {
        if (typedArray.getInt(R$styleable.MAHyperionRadioButton_android_maxLines, 1) > 1) {
            return typedArray.getDimensionPixelSize(R$styleable.MAHyperionRadioButton_android_paddingTop, getContext().getResources().getDimensionPixelSize(R$dimen.ma_radio_btn_padding_top_multi_line));
        }
        return getPaddingTop();
    }
}
