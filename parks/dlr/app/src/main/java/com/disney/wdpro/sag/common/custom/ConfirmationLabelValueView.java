package com.disney.wdpro.sag.common.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.databinding.ConfirmationLabelValueViewBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/common/custom/ConfirmationLabelValueView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/ConfirmationLabelValueViewBinding;", "setValueAutoSize", "", "withDefaults", "", "min", "max", "granularity", ServicesConstants.VALUE, "", "labelText", "getLabelText", "()Ljava/lang/String;", "setLabelText", "(Ljava/lang/String;)V", "valueText", "getValueText", "setValueText", "Companion", "scan-and-go-lib_release"}, k = 1, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfirmationLabelValueView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmationLabelValueView.kt\ncom/disney/wdpro/sag/common/custom/ConfirmationLabelValueView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class ConfirmationLabelValueView extends ConstraintLayout {
    private static final int AUTO_SIZE_DEFAULT_GRANULARITY = 1;
    private static final int AUTO_SIZE_DEFAULT_MAX_TEXT_SIZE = 112;
    private static final int AUTO_SIZE_DEFAULT_MIN_TEXT_SIZE = 12;

    @NotNull
    private ConfirmationLabelValueViewBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmationLabelValueView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setValueAutoSize(boolean withDefaults, int min, int max, int granularity) {
        if (withDefaults) {
            this.binding.textValueConfirmation.setAutoSizeTextTypeWithDefaults(1);
        } else {
            this.binding.textValueConfirmation.setAutoSizeTextTypeUniformWithConfiguration(min, max, granularity, 2);
        }
    }

    @NotNull
    public final String getLabelText() {
        return this.binding.textLabelConfirmation.getText().toString();
    }

    @NotNull
    public final String getValueText() {
        return this.binding.textValueConfirmation.getText().toString();
    }

    public final void setLabelText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.VALUE);
        this.binding.textLabelConfirmation.setText(str);
    }

    public final void setValueText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.VALUE);
        this.binding.textValueConfirmation.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmationLabelValueView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ConfirmationLabelValueView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ConfirmationLabelValueViewBinding confirmationLabelValueViewBindingInflate = ConfirmationLabelValueViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(confirmationLabelValueViewBindingInflate, "inflate(...)");
        this.binding = confirmationLabelValueViewBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ConfirmationLabelValueView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.ConfirmationLabelValueView_label_confirmation);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ConfirmationLabelValueView_value_confirmation);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ConfirmationLabelValueView_autoSize, false);
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ConfirmationLabelValueView_autoSize_withDefaults, false);
            int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.ConfirmationLabelValueView_autoSize_minTextSize, AUTO_SIZE_DEFAULT_MIN_TEXT_SIZE);
            int integer2 = typedArrayObtainStyledAttributes.getInteger(R.styleable.ConfirmationLabelValueView_autoSize_maxTextSize, AUTO_SIZE_DEFAULT_MAX_TEXT_SIZE);
            int integer3 = typedArrayObtainStyledAttributes.getInteger(R.styleable.ConfirmationLabelValueView_autoSize_granularity, 1);
            int integer4 = typedArrayObtainStyledAttributes.getInteger(R.styleable.ConfirmationLabelValueView_value_confirmation_max_lines, 1);
            if (z) {
                setValueAutoSize(z2, integer, integer2, integer3);
            }
            if (string != null) {
                setLabelText(string);
            }
            if (string2 != null) {
                setValueText(string2);
            }
            this.binding.textValueConfirmation.setMaxLines(integer4);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ ConfirmationLabelValueView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
