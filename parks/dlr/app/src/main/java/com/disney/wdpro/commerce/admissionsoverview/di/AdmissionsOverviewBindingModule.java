package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.ui.activities.AdmissionsOverviewActivity;
import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionOverviewBaseFragment;
import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class AdmissionsOverviewBindingModule {
    abstract AdmissionOverviewBaseFragment contributeAdmissionOverviewBaseFragment();

    abstract AdmissionsOverviewActivity contributeAdmissionsOverviewActivity();

    abstract AdmissionsOverviewFragment contributeAdmissionsOverviewFragment();
}
