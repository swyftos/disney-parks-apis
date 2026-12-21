package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.disney.cruise.disneycruise.R$plurals;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.FinderFilterFragment;
import com.disney.wdpro.profile_ui.R$font;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderFilterActivity extends DclOnBoardActivity implements FinderFilterFragment.FinderFilterFragmentListener {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyGrayStackSystemBars();
        updateRightActionButtonVisibility(0);
        getHeaderView().getRightActionButton().setTextSize(2, 16.0f);
        getHeaderView().getRightActionButton().setTypeface(ResourcesCompat.getFont(getApplicationContext(), R$font.twdc_font_light));
        updateTitle(getString(R$string.finder_filter_title));
        addFragment(FinderFilterFragment.newInstance(getIntent().getExtras()));
    }

    protected void onResume() {
        super.onResume();
        applyGrayStackSystemBars();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof FinderFilterFragment) {
            final FinderFilterFragment finderFilterFragment = (FinderFilterFragment) fragment;
            finderFilterFragment.setListener(this);
            setupRightActionButton(getString(R$string.filter_clear_button), new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.FinderFilterActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    finderFilterFragment.onClearButtonClicked();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.fragments.FinderFilterFragment.FinderFilterFragmentListener
    public void changeFilterLabel(Integer filterSelectedCount) {
        if (filterSelectedCount.intValue() <= 0) {
            updateTitle(getString(R$string.finder_filter_title));
        } else {
            updateTitle(getResources().getQuantityString(R$plurals.finder_filter_title_count, filterSelectedCount.intValue(), filterSelectedCount));
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.FinderFilterFragment.FinderFilterFragmentListener
    public void setStateClearButton(boolean state) {
        updateRightActionButtonEnable(state);
    }

    public void onDismissButtonPressed() {
        super/*com.go.disney.disneycruise.app.DclActivity*/.onDismissButtonPressed();
        getFinderFilterFragment().onDismissFilterSelection();
    }

    public void onBackPressed() {
        super/*com.go.disney.disneycruise.app.DclActivity*/.onBackPressed();
        getFinderFilterFragment().onDismissFilterSelection();
    }

    private FinderFilterFragment getFinderFilterFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }
}
