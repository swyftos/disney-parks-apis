package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.onboard.folio.R;

/* JADX INFO: loaded from: classes5.dex */
public class FolioPaymentHeaderView extends LinearLayout {
    private TextView headerTextView;

    public void bind(int length) {
    }

    public FolioPaymentHeaderView(Context context) {
        this(context, null);
    }

    public FolioPaymentHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioPaymentHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_payment_header, this);
        this.headerTextView = (TextView) findViewById(R.id.header_paymentView);
    }
}
