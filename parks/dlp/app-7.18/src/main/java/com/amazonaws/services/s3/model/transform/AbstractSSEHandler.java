package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractSSEHandler extends AbstractHandler implements ServerSideEncryptionResult {
    protected abstract ServerSideEncryptionResult sseResult();

    AbstractSSEHandler() {
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSEAlgorithm() {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult == null) {
            return null;
        }
        return serverSideEncryptionResultSseResult.getSSEAlgorithm();
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String str) {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult != null) {
            serverSideEncryptionResultSseResult.setSSEAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSECustomerAlgorithm() {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult == null) {
            return null;
        }
        return serverSideEncryptionResultSseResult.getSSECustomerAlgorithm();
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String str) {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult != null) {
            serverSideEncryptionResultSseResult.setSSECustomerAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSECustomerKeyMd5() {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult == null) {
            return null;
        }
        return serverSideEncryptionResultSseResult.getSSECustomerKeyMd5();
    }

    @Override // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String str) {
        ServerSideEncryptionResult serverSideEncryptionResultSseResult = sseResult();
        if (serverSideEncryptionResultSseResult != null) {
            serverSideEncryptionResultSseResult.setSSECustomerKeyMd5(str);
        }
    }
}
