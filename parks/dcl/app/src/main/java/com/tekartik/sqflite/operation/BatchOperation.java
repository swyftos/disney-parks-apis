package com.tekartik.sqflite.operation;

import com.newrelic.agent.android.hybrid.data.HexAttribute;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: loaded from: classes6.dex */
public class BatchOperation extends BaseOperation {
    final Map<String, Object> map;
    final boolean noResult;
    final BatchOperationResult operationResult = new BatchOperationResult();

    public BatchOperation(Map<String, Object> map, boolean z) {
        this.map = map;
        this.noResult = z;
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public String getMethod() {
        return (String) this.map.get(HexAttribute.HEX_ATTR_JSERROR_METHOD);
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public <T> T getArgument(String str) {
        return (T) this.map.get(str);
    }

    @Override // com.tekartik.sqflite.operation.Operation
    public boolean hasArgument(String str) {
        return this.map.containsKey(str);
    }

    @Override // com.tekartik.sqflite.operation.BaseOperation
    public OperationResult getOperationResult() {
        return this.operationResult;
    }

    public Map<String, Object> getOperationSuccessResult() {
        HashMap map = new HashMap();
        map.put(MamElements.MamResultExtension.ELEMENT, this.operationResult.result);
        return map;
    }

    public Map<String, Object> getOperationError() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("code", this.operationResult.errorCode);
        map2.put("message", this.operationResult.errorMessage);
        map2.put("data", this.operationResult.errorData);
        map.put("error", map2);
        return map;
    }

    public void handleError(MethodChannel.Result result) {
        BatchOperationResult batchOperationResult = this.operationResult;
        result.error(batchOperationResult.errorCode, batchOperationResult.errorMessage, batchOperationResult.errorData);
    }

    @Override // com.tekartik.sqflite.operation.BaseReadOperation, com.tekartik.sqflite.operation.Operation
    public boolean getNoResult() {
        return this.noResult;
    }

    public void handleSuccess(List<Map<String, Object>> list) {
        if (getNoResult()) {
            return;
        }
        list.add(getOperationSuccessResult());
    }

    public void handleErrorContinue(List<Map<String, Object>> list) {
        if (getNoResult()) {
            return;
        }
        list.add(getOperationError());
    }

    public class BatchOperationResult implements OperationResult {
        String errorCode;
        Object errorData;
        String errorMessage;
        Object result;

        public BatchOperationResult() {
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public void success(Object obj) {
            this.result = obj;
        }

        @Override // com.tekartik.sqflite.operation.OperationResult
        public void error(String str, String str2, Object obj) {
            this.errorCode = str;
            this.errorMessage = str2;
            this.errorData = obj;
        }
    }
}
