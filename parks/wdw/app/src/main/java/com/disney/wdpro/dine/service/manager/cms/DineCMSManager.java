package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.dine.service.ResponseEvent;

/* JADX INFO: loaded from: classes33.dex */
public interface DineCMSManager {

    public static class CMSDataEvent extends ResponseEvent<CMSResponse> {
    }

    CMSDataEvent fetchCMSContentSynchronously();

    CardContentResponse fetchCardContent(String str, String str2) throws Exception;
}
