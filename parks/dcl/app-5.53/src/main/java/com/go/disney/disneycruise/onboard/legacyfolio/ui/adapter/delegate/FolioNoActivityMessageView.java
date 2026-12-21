package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.go.disney.disneycruise.onboard.folio.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioNoActivityMessageView extends LinearLayout {
    public FolioNoActivityMessageView(Context context) {
        this(context, null);
    }

    public FolioNoActivityMessageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FolioNoActivityMessageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.folio_view_no_activity_message, this);
    }
}
