package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioAlertMessageView extends LinearLayout {
    private TextView typeTextView;

    public FolioAlertMessageView(Context context) {
        this(context, null);
    }

    public FolioAlertMessageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioAlertMessageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_type_messaging_legacy, this);
        this.typeTextView = (TextView) findViewById(R.id.alert_message_type_textView);
        setImportantForAccessibility(2);
    }

    public void bind(Folio folio) {
        this.typeTextView.setText(getResources().getString(folio.hasCreditCardOnFile() ? R.string.folio_type_credit_card_messaging : R.string.folio_type_cash_messaging));
    }
}
