package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.util.CurrencyFormat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioTotalBalanceView extends RelativeLayout {
    private TextView amountTextView;

    public FolioTotalBalanceView(Context context) {
        this(context, null);
    }

    public FolioTotalBalanceView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioTotalBalanceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_total_balance, this);
        this.amountTextView = (TextView) findViewById(R.id.total_balance_amount_textView);
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate delegate) {
        findViewById(R.id.total_balance_container).setAccessibilityDelegate(delegate);
    }

    public void bind(Folio folio) {
        this.amountTextView.setText(CurrencyFormat.format(folio.getTotalBalance()));
    }
}
