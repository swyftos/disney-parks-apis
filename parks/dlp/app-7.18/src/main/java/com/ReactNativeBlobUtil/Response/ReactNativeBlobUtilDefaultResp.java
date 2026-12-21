package com.ReactNativeBlobUtil.Response;

import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilProgressConfig;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilReq;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class ReactNativeBlobUtilDefaultResp extends ResponseBody {
    boolean isIncrement;
    String mTaskId;
    ResponseBody originalBody;
    ReactApplicationContext rctContext;

    public ReactNativeBlobUtilDefaultResp(ReactApplicationContext reactApplicationContext, String str, ResponseBody responseBody, boolean z) {
        this.rctContext = reactApplicationContext;
        this.mTaskId = str;
        this.originalBody = responseBody;
        this.isIncrement = z;
    }

    public MediaType contentType() {
        return this.originalBody.contentType();
    }

    public long contentLength() {
        return this.originalBody.contentLength();
    }

    public BufferedSource source() {
        return Okio.buffer(new ProgressReportingSource(this.originalBody.source()));
    }

    private class ProgressReportingSource implements Source {
        long bytesRead = 0;
        BufferedSource mOriginalSource;

        public void close() {
        }

        public Timeout timeout() {
            return null;
        }

        ProgressReportingSource(BufferedSource bufferedSource) {
            this.mOriginalSource = bufferedSource;
        }

        public long read(Buffer buffer, long j) {
            long j2 = this.mOriginalSource.read(buffer, j);
            this.bytesRead += j2 > 0 ? j2 : 0L;
            ReactNativeBlobUtilProgressConfig reportProgress = ReactNativeBlobUtilReq.getReportProgress(ReactNativeBlobUtilDefaultResp.this.mTaskId);
            long jContentLength = ReactNativeBlobUtilDefaultResp.this.contentLength();
            if (reportProgress != null && jContentLength != 0 && reportProgress.shouldReport(this.bytesRead / ReactNativeBlobUtilDefaultResp.this.contentLength())) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("taskId", ReactNativeBlobUtilDefaultResp.this.mTaskId);
                writableMapCreateMap.putString("written", String.valueOf(this.bytesRead));
                writableMapCreateMap.putString("total", String.valueOf(ReactNativeBlobUtilDefaultResp.this.contentLength()));
                if (ReactNativeBlobUtilDefaultResp.this.isIncrement) {
                    writableMapCreateMap.putString("chunk", buffer.readString(Charset.defaultCharset()));
                } else {
                    writableMapCreateMap.putString("chunk", "");
                }
                ReactNativeBlobUtilDefaultResp.this.rctContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class).emit(ReactNativeBlobUtilConst.EVENT_PROGRESS, writableMapCreateMap);
            }
            return j2;
        }
    }
}
