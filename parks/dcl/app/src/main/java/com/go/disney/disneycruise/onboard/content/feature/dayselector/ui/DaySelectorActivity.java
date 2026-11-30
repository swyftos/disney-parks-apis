package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui;

import android.content.Intent;
import android.os.Bundle;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;

/* JADX INFO: loaded from: classes5.dex */
public class DaySelectorActivity extends DclOnBoardActivity implements OnDaySelectedListener {
    public static final String EXTRA_SELECTED_DAY_DATE = "selectedDayDate";
    public static final String EXTRA_SELECTED_DAY_DAY = "selectedDayDay";

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        updateTitle(getString(R.string.daySelector_selectDay_label));
        addFragment(DaySelectorFragment.newInstance());
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.OnDaySelectedListener
    public void onDaySelected(DaySelectorItem daySelectorItem) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_SELECTED_DAY_DATE, daySelectorItem.getVoyageDayDate());
        intent.putExtra(EXTRA_SELECTED_DAY_DAY, daySelectorItem.getVoyageDayDay());
        setResult(-1, intent);
        finish();
    }
}
