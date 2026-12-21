package com.tekartik.sqflite.operation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseOperation extends BaseReadOperation {
    protected abstract OperationResult getOperationResult();

    @Override // com.tekartik.sqflite.operation.OperationResult
    public void success(Object obj) {
        getOperationResult().success(obj);
    }

    @Override // com.tekartik.sqflite.operation.OperationResult
    public void error(String str, String str2, Object obj) {
        getOperationResult().error(str, str2, obj);
    }
}
