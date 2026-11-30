package com.disney.wdpro.photopasslib.lal.common.presentation.ui;

import com.disney.wdpro.analytics.k;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class EducationalModal_MembersInjector implements im0.b<EducationalModal> {
    private final j<k> analyticsHelperProvider;

    private EducationalModal_MembersInjector(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static im0.b<EducationalModal> create(j<k> jVar) {
        return new EducationalModal_MembersInjector(jVar);
    }

    public static void injectAnalyticsHelper(EducationalModal educationalModal, k kVar) {
        educationalModal.analyticsHelper = kVar;
    }

    public void injectMembers(EducationalModal educationalModal) {
        injectAnalyticsHelper(educationalModal, (k) this.analyticsHelperProvider.get());
    }
}
