package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface DirtyWordCheckManager {

    public static class DirtyWordCheckResponseEvent extends t<ListServiceApiClient.DirtyWordCheckResponse> {
    }

    @UIEvent
    DirtyWordCheckResponseEvent checkForDirtyWord(String str, boolean z);

    boolean isDirtyWordFoundInText(ListServiceApiClient.DirtyWordCheckResponse dirtyWordCheckResponse);

    boolean isLastName();
}
