package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.MonetaryTransaction;
import com.go.disney.disneycruise.util.CurrencyFormat;
import com.go.disney.disneycruise.util.DateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioTransactionView extends LinearLayout {
    private static final String FORMAT_DATE_N_TYPE = "%s | %s";
    private static final String PATTERN_DISPLAY_DATE = "MMMM d, yyyy";
    private TextView amountTextView;
    private TextView dateTypeTextView;
    private TextView descriptionTextView;
    private boolean typeShown;

    public FolioTransactionView(Context context) {
        this(context, null);
    }

    public FolioTransactionView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioTransactionView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.legacy_folio_view_transaction, this);
        this.descriptionTextView = (TextView) findViewById(R.id.transaction_description_textView);
        this.amountTextView = (TextView) findViewById(R.id.transaction_amount_textView);
        this.dateTypeTextView = (TextView) findViewById(R.id.transaction_date_type_textView);
    }

    public void bind(MonetaryTransaction transaction, boolean isCreditCard, int index, int length) {
        String str = CurrencyFormat.format(transaction.getAmount());
        this.descriptionTextView.setText(transaction.getDescription());
        this.amountTextView.setText(str);
        this.dateTypeTextView.setText(buildDateTypeText(transaction));
    }

    public void setTypeShown(boolean typeShown) {
        this.typeShown = typeShown;
    }

    private String buildDateTypeText(MonetaryTransaction transaction) {
        String date = DateUtils.formatDate(transaction.getDate(), "MMMM d, yyyy");
        MonetaryTransaction.Type type = transaction.getType();
        boolean z = type == MonetaryTransaction.Type.PURCHASE;
        return (!this.typeShown || z) ? date : String.format(FORMAT_DATE_N_TYPE, date, z ? "" : type.toString());
    }
}
