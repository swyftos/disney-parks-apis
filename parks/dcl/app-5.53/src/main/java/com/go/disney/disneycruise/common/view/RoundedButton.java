package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/view/RoundedButton;", "Landroidx/appcompat/widget/AppCompatButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "render", "", "roundedButtonViewState", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRoundedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedButton.kt\ncom/go/disney/disneycruise/common/view/RoundedButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public final class RoundedButton extends AppCompatButton {

    /* JADX INFO: compiled from: RoundedButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RoundedButtonTheme.values().length];
            try {
                iArr[RoundedButtonTheme.ROUNDED_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoundedButtonTheme.PRIMARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoundedButtonTheme.SECONDARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoundedButtonTheme.SQUARE_PRIMARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoundedButtonTheme.SQUARED_PRIMARY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoundedButtonTheme.SQUARE_SECONDARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoundedButtonTheme.ROUNDED_CONTINUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundedButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void render(final RoundedButtonViewState roundedButtonViewState) throws NoWhenBranchMatchedException {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "roundedButtonViewState");
        if (!(roundedButtonViewState instanceof RoundedButtonModel)) {
            throw new NoWhenBranchMatchedException();
        }
        RoundedButtonModel roundedButtonModel = (RoundedButtonModel) roundedButtonViewState;
        RoundedButtonTheme theme = roundedButtonModel.getTheme();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        if (iArr[theme.ordinal()] == 1) {
            Drawable drawable2 = getContext().getDrawable(R.drawable.ic_checkmark_inverted);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            }
            ImageSpan imageSpan = drawable2 != null ? new ImageSpan(drawable2, 1) : null;
            SpannableString spannableString = new SpannableString("   " + roundedButtonModel.getTitle());
            spannableString.setSpan(imageSpan, 0, 1, 33);
            setText(spannableString);
        } else {
            setText(roundedButtonModel.getTitle());
        }
        setContentDescription(roundedButtonModel.getContentDescription());
        Integer roundedButtonId = roundedButtonModel.getRoundedButtonId();
        if (roundedButtonId != null) {
            setId(roundedButtonId.intValue());
        }
        setEnabled(roundedButtonModel.getIsEnabled());
        switch (iArr[roundedButtonModel.getTheme().ordinal()]) {
            case 1:
                setTextAppearance(R$style.Polaris_TextAvenir_B_3_W);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_mble_button_completed);
                break;
            case 2:
                setTextAppearance(R$style.Polaris_TextAvenir_B_3_P_Button);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_polaris_button_primary_rounded);
                break;
            case 3:
                setTextAppearance(R$style.Polaris_TextAvenir_B_3_W);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_polaris_button_secondary_rounded);
                break;
            case 4:
            case 5:
                setTextAppearance(R$style.TextAppearance_LuxLite_E_4_W);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_luxlite_button_primary);
                break;
            case 6:
                setTextAppearance(R$style.TextAppearance_LuxLite_E_4_Button);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_luxlite_button_secondary);
                break;
            case 7:
                setTextAppearance(R$style.Polaris_TextAvenir_B_3_W);
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.bg_mble_button_continue);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setBackground(drawable);
        Integer textAppearance = roundedButtonModel.getTextAppearance();
        if (textAppearance != null) {
            setTextAppearance(textAppearance.intValue());
        }
        final Function1<RoundedButtonViewState, Unit> onClickListener = roundedButtonModel.getOnClickListener();
        if (onClickListener != null) {
            setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.RoundedButton$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onClickListener.invoke(roundedButtonViewState);
                }
            });
        }
        Integer marginStart = roundedButtonModel.getMarginStart();
        if (marginStart != null) {
            int iIntValue = marginStart.intValue();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(getContext().getResources().getDimensionPixelSize(iIntValue));
        }
        Integer marginEnd = roundedButtonModel.getMarginEnd();
        if (marginEnd != null) {
            int iIntValue2 = marginEnd.intValue();
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(getContext().getResources().getDimensionPixelSize(iIntValue2));
        }
    }
}
