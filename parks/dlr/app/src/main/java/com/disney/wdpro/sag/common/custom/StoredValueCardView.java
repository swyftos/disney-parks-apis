package com.disney.wdpro.sag.common.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.databinding.StoredValueCardSummaryViewBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J&\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR$\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/sag/common/custom/StoredValueCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/StoredValueCardSummaryViewBinding;", "initView", "", "setData", "title", "", "amount", "cardType", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "remainingBalance", "", ServicesConstants.VALUE, "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "getTitle", "setTitle", "subtitle", "getSubtitle", "setSubtitle", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoredValueCardView extends ConstraintLayout {
    public static final int $stable = 8;
    private StoredValueCardSummaryViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueCardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBindingInflate = StoredValueCardSummaryViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(storedValueCardSummaryViewBindingInflate, "inflate(...)");
        this.binding = storedValueCardSummaryViewBindingInflate;
    }

    @NotNull
    public final String getAmount() {
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        return storedValueCardSummaryViewBinding.svcAmountCharged.getText().toString();
    }

    @NotNull
    public final String getSubtitle() {
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        return storedValueCardSummaryViewBinding.svcSubtitle.getText().toString();
    }

    @NotNull
    public final String getTitle() {
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        return storedValueCardSummaryViewBinding.svcTitle.getText().toString();
    }

    public final void setAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.VALUE);
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        storedValueCardSummaryViewBinding.svcAmountCharged.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setData(@NotNull String title, @NotNull String amount, @NotNull CardTypeEnum cardType, float remainingBalance) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding2 = null;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        storedValueCardSummaryViewBinding.svcTitle.setText(title);
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding3 = this.binding;
        if (storedValueCardSummaryViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            storedValueCardSummaryViewBinding2 = storedValueCardSummaryViewBinding3;
        }
        storedValueCardSummaryViewBinding2.svcAmountCharged.setText(amount);
        String string = getResources().getString(cardType == CardTypeEnum.REWARDS_CARD ? R.string.scanngo_rewards_card_remaining_balance_format : R.string.scanngo_gift_card_remaining_balance_format, Float.valueOf(remainingBalance));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setSubtitle(string);
    }

    public final void setSubtitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.VALUE);
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        storedValueCardSummaryViewBinding.svcSubtitle.setText(str);
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.VALUE);
        StoredValueCardSummaryViewBinding storedValueCardSummaryViewBinding = this.binding;
        if (storedValueCardSummaryViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            storedValueCardSummaryViewBinding = null;
        }
        storedValueCardSummaryViewBinding.svcTitle.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueCardView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueCardView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }
}
