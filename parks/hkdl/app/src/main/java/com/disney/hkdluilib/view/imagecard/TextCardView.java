package com.disney.hkdluilib.view.imagecard;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewTextCardBinding;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import h4.h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdluilib/view/imagecard/TextCardView;", "Landroid/widget/LinearLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewTextCardBinding;", "bind", "", "displayModel", "Lcom/disney/hkdluilib/view/imagecard/TextCardDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextCardView extends LinearLayout {
    public static final int $stable = 8;
    private ViewTextCardBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    public final void bind(TextCardDisplayModel displayModel) {
        Object objValueOf;
        Object objValueOf2;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        setContentDescription(displayModel.getContentDescriptionValue());
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(displayModel.getTextWidth())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.text_card_default_size));
        }
        int iIntValue = ((Number) objValueOf).intValue();
        try {
            objValueOf2 = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(displayModel.getTextHeight())));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(objValueOf2) != null) {
            objValueOf2 = Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.text_card_default_size));
        }
        this.binding.text.setLayoutParams(new LinearLayout.LayoutParams(iIntValue, ((Number) objValueOf2).intValue()));
        this.binding.text.setText(displayModel.getText());
        try {
            this.binding.text.getBackground().setTint(h.d(getResources(), displayModel.getBackgroundColorRes(), (Resources.Theme) null));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewTextCardBinding viewTextCardBindingInflate = ViewTextCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewTextCardBindingInflate, "inflate(...)");
        this.binding = viewTextCardBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.TextCardView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.TextCardView_text);
            if (string == null) {
                return;
            }
            bind(new TextCardDisplayModel(null, null, string, typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextCardView_textCardBackgroundColor, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextCardView_textWidth, -1), typedArrayObtainStyledAttributes.getResourceId(R.styleable.TextCardView_textHeight, -1), 3, null));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ TextCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
