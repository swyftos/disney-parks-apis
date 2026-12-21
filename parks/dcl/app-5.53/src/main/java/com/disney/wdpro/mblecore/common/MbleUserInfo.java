package com.disney.wdpro.mblecore.common;

import com.disney.wdpro.httpclient.Interceptor;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleUserInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "", "getUserSwid", "", "getMbleAuthInterceptor", "Lcom/disney/wdpro/httpclient/Interceptor;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleUserInfo {
    Interceptor getMbleAuthInterceptor();

    String getUserSwid();
}
