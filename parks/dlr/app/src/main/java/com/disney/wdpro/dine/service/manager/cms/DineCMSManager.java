package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.dine.service.ResponseEvent;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface DineCMSManager {

    public static class CMSDataEvent extends ResponseEvent<CMSResponse> {
    }

    CMSDataEvent fetchCMSContentSynchronously();

    CardContentResponse fetchCardContent(String str, String str2) throws Exception;
}
