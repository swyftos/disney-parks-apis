package com.disney.hkdluilib.view.textbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewTextIconButtonBinding;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayoutDisplayModel;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import j70.c;
import j70.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdluilib/view/textbutton/TextIconButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewTextIconButtonBinding;", "bind", "", "displayModel", "Lcom/disney/hkdluilib/view/textbutton/TextIconButtonDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextIconButton extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewTextIconButtonBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextIconButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    public final void bind(TextIconButtonDisplayModel displayModel) {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        ConstraintLayout constraintLayout = this.binding.container;
        constraintLayout.setContentDescription(displayModel.getContentDescriptionValue());
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(a.getColor(constraintLayout.getContext(), displayModel.getBackgroundColorRes())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(a.getColor(constraintLayout.getContext(), c.white));
        }
        constraintLayout.setBackgroundColor(((Number) objValueOf).intValue());
        this.binding.label.bind(new ImageStyleTextLayoutDisplayModel(null, null, displayModel.getLabelImage(), displayModel.getLabel(), displayModel.getLabelImageWidthRes(), displayModel.getLabelImageHeightRes(), 8388627, displayModel.getLabelFontSizeRes(), displayModel.getLabelFontColorRes(), displayModel.getLabelFontStyleRes(), null, null, 3075, null));
        View view = this.binding.divider;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        try {
            objValueOf2 = Result.constructor-impl(Integer.valueOf(view.getResources().getDimensionPixelSize(displayModel.getDividerSizeRes())));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(objValueOf2) != null) {
            objValueOf2 = Integer.valueOf(view.getResources().getDimensionPixelSize(d.margin_normal));
        }
        layoutParams.width = ((Number) objValueOf2).intValue();
        view.setLayoutParams(layoutParams);
        ImageView imageView = this.binding.buttonImage;
        try {
            objValueOf3 = Result.constructor-impl(Integer.valueOf(imageView.getResources().getDimensionPixelSize(displayModel.getButtonImageWidthRes())));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            objValueOf3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.exceptionOrNull-impl(objValueOf3) != null) {
            objValueOf3 = Integer.valueOf(imageView.getResources().getDimensionPixelSize(d.margin_normal));
        }
        int iIntValue = ((Number) objValueOf3).intValue();
        try {
            objValueOf4 = Result.constructor-impl(Integer.valueOf(imageView.getResources().getDimensionPixelSize(displayModel.getButtonImageHeightRes())));
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.Companion;
            objValueOf4 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        if (Result.exceptionOrNull-impl(objValueOf4) != null) {
            objValueOf4 = Integer.valueOf(imageView.getResources().getDimensionPixelSize(d.margin_normal));
        }
        int iIntValue2 = ((Number) objValueOf4).intValue();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams2;
        ((ViewGroup.MarginLayoutParams) bVar).width = iIntValue;
        ((ViewGroup.MarginLayoutParams) bVar).height = iIntValue2;
        imageView.setLayoutParams(bVar);
        imageView.setImageDrawable(displayModel.getButtonImage());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextIconButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TextIconButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewTextIconButtonBinding viewTextIconButtonBindingInflate = ViewTextIconButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewTextIconButtonBindingInflate, "inflate(...)");
        this.binding = viewTextIconButtonBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.LabelAndContentView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.TextIconButton_textIconButtonLabelText);
            String str = string == null ? "" : string;
            bind(new TextIconButtonDisplayModel(null, null, typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonBackgroundColor, -1), str, typedArrayObtainStyledAttributes.getDrawable(R.styleable.TextIconButton_textIconButtonLabelImage), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonLabelImageWidth, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonLabelImageHeight, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonLabelFontSize, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonLabelFontStyle, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonLabelFontColor, -1), typedArrayObtainStyledAttributes.getDrawable(R.styleable.TextIconButton_textIconButtonButtonImage), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonButtonImageWidth, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonButtonImageHeight, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextIconButton_textIconButtonDividerSize, -1), 3, null));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ TextIconButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
