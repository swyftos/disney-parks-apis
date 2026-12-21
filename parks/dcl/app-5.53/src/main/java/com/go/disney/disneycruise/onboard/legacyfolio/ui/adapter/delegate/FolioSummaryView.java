package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.util.CurrencyFormat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioSummaryView extends LinearLayout {
    private TextView downloadFolioTextView;
    private DownloadFolioButtonClickListener mListener;
    private TextView totalChargesAmountTextView;
    private TextView totalPaymentsAmountTextView;

    public interface DownloadFolioButtonClickListener {
        void onDownLoadFolioButtonClick();
    }

    public FolioSummaryView(Context context) {
        this(context, null);
    }

    public FolioSummaryView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioSummaryView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_summary_legacy, this);
        this.totalChargesAmountTextView = (TextView) findViewById(R.id.summary_total_charges_amount_textView);
        this.totalPaymentsAmountTextView = (TextView) findViewById(R.id.summary_total_payments_amount_textView);
        TextView textView = (TextView) findViewById(R.id.summary_save_pdf_textView);
        this.downloadFolioTextView = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioSummaryView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FolioSummaryView.this.mListener.onDownLoadFolioButtonClick();
            }
        });
    }

    public void bind(Folio folio, DownloadFolioButtonClickListener listener) {
        String str = CurrencyFormat.format(folio.getTotalCharges());
        String str2 = CurrencyFormat.format(folio.getTotalPayment());
        this.totalChargesAmountTextView.setText(str);
        this.totalPaymentsAmountTextView.setText(str2);
        this.totalChargesAmountTextView.setContentDescription(getValueDescription(str));
        this.totalPaymentsAmountTextView.setContentDescription(getValueDescription(str2));
        this.mListener = listener;
    }

    private String getValueDescription(String value) {
        return value.replace("-", "");
    }
}
