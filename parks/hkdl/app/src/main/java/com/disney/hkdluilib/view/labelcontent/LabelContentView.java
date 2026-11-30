package com.disney.hkdluilib.view.labelcontent;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewLabelContentBinding;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayoutDisplayModel;
import com.disney.hkdluilib.view.styletextview.StyleTextViewDisplayModel;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import j70.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewLabelContentBinding;", "bind", "", "displayModel", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LabelContentView extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewLabelContentBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LabelContentView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(LabelContentDisplayModel labelContentDisplayModel, View view) {
        Function0<Unit> onClickContainer = labelContentDisplayModel.getOnClickContainer();
        if (onClickContainer != null) {
            onClickContainer.invoke();
        }
    }

    public final void bind(final LabelContentDisplayModel displayModel) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        this.binding.container.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.labelcontent.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LabelContentView.bind$lambda$0$0(displayModel, view);
            }
        });
        ImageStyleTextLayout imageStyleTextLayout = this.binding.label;
        c cVar = new c();
        cVar.p(this.binding.container);
        cVar.w(R.id.label, displayModel.getLabelWidthFixRatio());
        ConstraintLayout constraintLayout = this.binding.container;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "container");
        cVar.i(constraintLayout);
        Drawable labelImage = displayModel.getLabelImage();
        CharSequence label = displayModel.getLabel();
        int labelFontColorRes = displayModel.getLabelFontColorRes();
        int labelFontStyleRes = displayModel.getLabelFontStyleRes();
        int labelFontSizeRes = displayModel.getLabelFontSizeRes();
        imageStyleTextLayout.bind(new ImageStyleTextLayoutDisplayModel(null, displayModel.getLabelContentDescriptionValue(), labelImage, label, displayModel.getLabelImageWidthRes(), displayModel.getLabelImageHeightRes(), 8388611, labelFontSizeRes, labelFontColorRes, labelFontStyleRes, displayModel.getLabelMaxLines(), displayModel.getLabelEllipsize(), 1, null));
        this.binding.content.bind(new StyleTextViewDisplayModel(null, displayModel.getContentContentDescriptionValue(), displayModel.getContent(), displayModel.getContentFontColorRes(), displayModel.getContentFontStyleRes(), displayModel.getContentFontSizeRes(), 0, 8388613, null, null, 833, null));
        View view = this.binding.divider;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(view.getResources().getDimensionPixelSize(displayModel.getDividerSizeRes())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(view.getResources().getDimensionPixelSize(d.margin_normal));
        }
        layoutParams.width = ((Number) objValueOf).intValue();
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LabelContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public LabelContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewLabelContentBinding viewLabelContentBindingInflate = ViewLabelContentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewLabelContentBindingInflate, "inflate(...)");
        this.binding = viewLabelContentBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.LabelAndContentView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.LabelAndContentView_labelText);
            String str = string == null ? "" : string;
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.LabelAndContentView_contentText);
            bind(new LabelContentDisplayModel(null, null, null, null, str, typedArrayObtainStyledAttributes.getDrawable(R.styleable.LabelAndContentView_labelImage), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_labelFontSize, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_labelFontStyle, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_labelFontColor, -1), 0.0f, typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_labelImageWidth, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_labelImageHeight, -1), null, null, string2 == null ? "" : string2, typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_contentFontSize, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_contentFontStyle, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_contentFontColor, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LabelAndContentView_dividerSize, -1), 12815, null));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ LabelContentView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
