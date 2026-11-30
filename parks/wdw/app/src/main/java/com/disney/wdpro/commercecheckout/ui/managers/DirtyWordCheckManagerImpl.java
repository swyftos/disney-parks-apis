package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.google.common.base.y;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class DirtyWordCheckManagerImpl implements DirtyWordCheckManager {
    private o crashHelper;
    private boolean isLastName = false;
    private ListServiceApiClient listServiceApiClient;

    @Inject
    public DirtyWordCheckManagerImpl(ListServiceApiClient listServiceApiClient, o oVar) {
        this.listServiceApiClient = listServiceApiClient;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager
    public DirtyWordCheckManager.DirtyWordCheckResponseEvent checkForDirtyWord(String str, boolean z) {
        this.isLastName = z;
        DirtyWordCheckManager.DirtyWordCheckResponseEvent dirtyWordCheckResponseEvent = new DirtyWordCheckManager.DirtyWordCheckResponseEvent();
        if (y.b(str)) {
            dirtyWordCheckResponseEvent.setResult(false);
            return dirtyWordCheckResponseEvent;
        }
        try {
            dirtyWordCheckResponseEvent.setResult(this.listServiceApiClient.checkDirtyWord(str, false));
        } catch (IOException e) {
            dirtyWordCheckResponseEvent.setException(e);
        }
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "DirtyWordCheck");
        return dirtyWordCheckResponseEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager
    public boolean isDirtyWordFoundInText(ListServiceApiClient.DirtyWordCheckResponse dirtyWordCheckResponse) {
        return dirtyWordCheckResponse != null && dirtyWordCheckResponse.dirtyWordFound;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager
    public boolean isLastName() {
        return this.isLastName;
    }
}
