package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Buyer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioGuestHeaderView extends LinearLayout {
    private TextView headerTextView;

    public FolioGuestHeaderView(Context context) {
        this(context, null);
    }

    public FolioGuestHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioGuestHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_guest_header, this);
        this.headerTextView = (TextView) findViewById(R.id.header_textView);
    }

    public void bind(Buyer buyer) {
        this.headerTextView.setText(buyer.getFullName());
    }
}
