package com.assaabloy.mobilekeys.api.internal.d;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o implements e {
    private final MobileKeysCallback a;
    private final ApiException c;

    public o(MobileKeysCallback mobileKeysCallback, ApiException apiException) {
        this.a = mobileKeysCallback;
        this.c = apiException;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.e
    public final void a() {
        if (this.c != null) {
            this.a.handleMobileKeysTransactionFailed(new MobileKeysException(this.c.getMessage(), InternalErrorCode.toSdkErrorCode(this.c.getErrorCode()), this.c.getCause(), this.c.getErrorStatus(), this.c.getAdditionalErrorCode()));
        } else {
            this.a.handleMobileKeysTransactionCompleted();
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.e
    public final boolean e() {
        return this.c == null;
    }

    public o(MobileKeysCallback mobileKeysCallback) {
        this(mobileKeysCallback, null);
    }
}
