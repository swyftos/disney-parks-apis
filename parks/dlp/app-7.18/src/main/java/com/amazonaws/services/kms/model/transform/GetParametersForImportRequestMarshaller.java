package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GetParametersForImportRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class GetParametersForImportRequestMarshaller implements Marshaller<Request<GetParametersForImportRequest>, GetParametersForImportRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetParametersForImportRequest> marshall(GetParametersForImportRequest getParametersForImportRequest) {
        if (getParametersForImportRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetParametersForImportRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getParametersForImportRequest, "AWSKMS");
        defaultRequest.addHeader("X-Amz-Target", "TrentService.GetParametersForImport");
        defaultRequest.setHttpMethod(HttpMethodName.POST);
        defaultRequest.setResourcePath("/");
        try {
            StringWriter stringWriter = new StringWriter();
            AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
            jsonWriter.beginObject();
            if (getParametersForImportRequest.getKeyId() != null) {
                String keyId = getParametersForImportRequest.getKeyId();
                jsonWriter.name("KeyId");
                jsonWriter.value(keyId);
            }
            if (getParametersForImportRequest.getWrappingAlgorithm() != null) {
                String wrappingAlgorithm = getParametersForImportRequest.getWrappingAlgorithm();
                jsonWriter.name("WrappingAlgorithm");
                jsonWriter.value(wrappingAlgorithm);
            }
            if (getParametersForImportRequest.getWrappingKeySpec() != null) {
                String wrappingKeySpec = getParametersForImportRequest.getWrappingKeySpec();
                jsonWriter.name("WrappingKeySpec");
                jsonWriter.value(wrappingKeySpec);
            }
            jsonWriter.endObject();
            jsonWriter.close();
            String string = stringWriter.toString();
            byte[] bytes = string.getBytes(StringUtils.UTF8);
            defaultRequest.setContent(new StringInputStream(string));
            defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
            if (!defaultRequest.getHeaders().containsKey("Content-Type")) {
                defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return defaultRequest;
        } catch (Throwable th) {
            throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
        }
    }
}
