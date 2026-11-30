package com.newrelic.agent.android.instrumentation.okhttp3;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.e;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class PrebufferedResponseBody extends ResponseBody {
    private final long contentLength;
    private final ResponseBody impl;
    private final BufferedSource source;

    public PrebufferedResponseBody(ResponseBody responseBody) {
        BufferedSource bufferedSourceSource = responseBody.source();
        if (responseBody.contentLength() == -1) {
            BufferedSource eVar = new e();
            try {
                bufferedSourceSource.v0(eVar);
                bufferedSourceSource = eVar;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.impl = responseBody;
        this.source = bufferedSourceSource;
        this.contentLength = responseBody.contentLength() >= 0 ? responseBody.contentLength() : bufferedSourceSource.F0().size();
    }

    public void close() {
        this.impl.close();
    }

    public long contentLength() {
        long jContentLength = this.impl.contentLength();
        return ((int) jContentLength) != 0 ? jContentLength : this.source.F0().size();
    }

    public MediaType contentType() {
        return this.impl.contentType();
    }

    public BufferedSource source() {
        return this.source;
    }
}
