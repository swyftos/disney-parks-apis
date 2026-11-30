package com.assaabloy.mobilekeys.api.internal.r;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g implements com.assaabloy.mobilekeys.api.internal.d.b {
    private final com.assaabloy.mobilekeys.api.internal.l.e.a a;
    private final MobileKeysCallback d;

    public g(MobileKeysCallback mobileKeysCallback, com.assaabloy.mobilekeys.api.internal.l.e.a aVar) {
        this.d = mobileKeysCallback;
        this.a = aVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() {
        this.a.a();
        return new com.assaabloy.mobilekeys.api.internal.d.o(this.d, new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, null));
    }
}
