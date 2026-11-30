package com.go.disney.disneycruise.athome.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.manager.CloseHeaderListener;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class ImportantDetailsFragment extends AtHomeBaseFragment {
    private CloseHeaderListener closeHeaderListener;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof CloseHeaderListener) {
            this.closeHeaderListener = (CloseHeaderListener) context;
        }
    }

    public static ImportantDetailsFragment newInstance() {
        return new ImportantDetailsFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_important_details, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CloseHeaderListener closeHeaderListener = this.closeHeaderListener;
        if (closeHeaderListener != null) {
            closeHeaderListener.setTitleContentDescription(getResources().getString(R.string.accessibility_reservation_important_details_header));
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createBasicAnalytics().trackState(AnalyticsConstants.IMPORTANT_DETAILS_STATE);
    }
}
