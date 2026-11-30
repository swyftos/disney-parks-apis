package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import java.io.IOException;

/* JADX INFO: loaded from: classes27.dex */
public interface DscribeApiClient {
    DscribeResponse getDscribeResponse(DscribeRequestData dscribeRequestData) throws IOException;
}
