package com.go.disney.disneycruise.athome.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.athome.fragment.ConfirmationFragment;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ConfirmationActivity extends AtHomeStackBaseActivity {
    private TextView headerLeftIcon;
    private TextView headerTitle;

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static Intent createIntent(Context context, String confirmation, String type) {
        Intent intent = new Intent(context, (Class<?>) ConfirmationActivity.class);
        intent.putExtra(ConfirmationFragment.CONFIRMATION_MSG, confirmation);
        intent.putExtra(ConfirmationFragment.CONFIRMATION_TYPE, type);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        if (getIntent().getStringExtra(ConfirmationFragment.CONFIRMATION_TYPE).contains("ModifyCancelation")) {
            setResult(-4, getIntent());
        } else {
            setResult(-3, getIntent());
        }
        setContentView(com.go.disney.disneycruise.athome.R.layout.activity_container_with_header);
        applySnowballBlueSystemBars();
        initViews();
        this.headerTitle.setText(com.go.disney.disneycruise.athome.R.string.confirmation);
        addFragment(ConfirmationFragment.newInstance(getIntent().getStringExtra(ConfirmationFragment.CONFIRMATION_MSG), getIntent().getStringExtra(ConfirmationFragment.CONFIRMATION_TYPE)), com.go.disney.disneycruise.athome.R.id.add_reservation_fragment_container);
        this.headerLeftIcon.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.activity.ConfirmationActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ConfirmationActivity.this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.CONFIRMATION_CONTEXT).trackAction(AnalyticsConstants.CLOSE_ACTION);
                ConfirmationActivity.this.finish();
            }
        });
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onBackPressed() {
        finish();
    }

    private void initViews() {
        this.headerLeftIcon = (TextView) findViewById(com.go.disney.disneycruise.athome.R.id.header_left_icon);
        this.headerTitle = (TextView) findViewById(com.go.disney.disneycruise.athome.R.id.header_title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }
}
