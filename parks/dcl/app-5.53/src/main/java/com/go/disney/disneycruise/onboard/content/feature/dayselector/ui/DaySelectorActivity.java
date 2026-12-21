package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui;

import android.content.Intent;
import android.os.Bundle;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DaySelectorActivity extends DclOnBoardActivity implements OnDaySelectedListener {
    public static final String EXTRA_SELECTED_DAY_DATE = "selectedDayDate";
    public static final String EXTRA_SELECTED_DAY_DAY = "selectedDayDay";

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyGrayStackSystemBars();
        updateTitle(getString(R.string.daySelector_selectDay_label));
        addFragment(DaySelectorFragment.newInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.OnDaySelectedListener
    public void onDaySelected(DaySelectorItem daySelectorItem) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_SELECTED_DAY_DATE, daySelectorItem.getVoyageDayDate());
        intent.putExtra(EXTRA_SELECTED_DAY_DAY, daySelectorItem.getVoyageDayDay());
        setResult(-1, intent);
        finish();
    }
}
