package com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.CurrencyFormat;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioTotalBalanceView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTotalBalanceView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "amountTextView", "Landroid/widget/TextView;", "setAccessibilityDelegate", "", "delegate", "Landroid/view/View$AccessibilityDelegate;", "bind", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioTotalBalanceView extends RelativeLayout {
    private final TextView amountTextView;

    @JvmOverloads
    public FolioTotalBalanceView(Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public FolioTotalBalanceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FolioTotalBalanceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @JvmOverloads
    public FolioTotalBalanceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R.layout.folio_view_total_balance, this);
        this.amountTextView = (TextView) findViewById(R.id.total_balance_amount_textView);
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate delegate) {
        findViewById(R.id.total_balance_container).setAccessibilityDelegate(delegate);
    }

    public final void bind(Folio folio) {
        Intrinsics.checkNotNullParameter(folio, AnalyticsConstants.FOLIO_PRESENCE);
        if (folio.getTotalBalance() != null) {
            Double totalBalance = folio.getTotalBalance();
            Intrinsics.checkNotNull(totalBalance);
            this.amountTextView.setText(CurrencyFormat.format(BigDecimal.valueOf(totalBalance.doubleValue())));
            TextView textView = this.amountTextView;
            AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
            Double totalBalance2 = folio.getTotalBalance();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(totalBalance2 != null ? totalBalance2.doubleValue() : FolioConstants.AMOUNT_ZERO);
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
            textView.setContentDescription(accessibilityUtils.getAccessibilityCompatibleCurrencyText(bigDecimalValueOf));
        }
    }
}
