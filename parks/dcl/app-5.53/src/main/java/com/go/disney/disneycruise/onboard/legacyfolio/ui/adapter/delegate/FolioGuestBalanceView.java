package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Buyer;
import com.go.disney.disneycruise.util.CurrencyFormat;
import com.go.disney.disneycruise.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioGuestBalanceView extends RelativeLayout {
    private TextView amountTextView;
    private TextView titleTextView;

    public FolioGuestBalanceView(Context context) {
        this(context, null);
    }

    public FolioGuestBalanceView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioGuestBalanceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_guest_balance, this);
        this.titleTextView = (TextView) findViewById(R.id.guest_balance_title_textView);
        this.amountTextView = (TextView) findViewById(R.id.guest_balance_amount_textView);
    }

    public void bind(Buyer buyer) {
        String strCapitalize = StringUtils.capitalize(buyer.getFirstName());
        String str = CurrencyFormat.format(buyer.getBuyerTotal());
        this.titleTextView.setText(getResources().getString(R.string.folio_guest_balance_title_format, strCapitalize));
        this.amountTextView.setText(str);
    }
}
