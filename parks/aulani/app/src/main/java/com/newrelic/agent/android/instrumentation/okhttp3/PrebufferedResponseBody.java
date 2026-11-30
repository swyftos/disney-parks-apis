package com.newrelic.agent.android.instrumentation.okhttp3;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class PrebufferedResponseBody extends ResponseBody {
    private final long contentLength;
    private final ResponseBody impl;
    private final BufferedSource source;

    public PrebufferedResponseBody(ResponseBody responseBody) {
        BufferedSource bufferedSourceSource = responseBody.source();
        if (responseBody.contentLength() == -1) {
            BufferedSource buffer = new Buffer();
            try {
                bufferedSourceSource.readAll(buffer);
                bufferedSourceSource = buffer;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.impl = responseBody;
        this.source = bufferedSourceSource;
        this.contentLength = responseBody.contentLength() >= 0 ? responseBody.contentLength() : bufferedSourceSource.buffer().size();
    }

    public MediaType contentType() {
        return this.impl.contentType();
    }

    public long contentLength() {
        long jContentLength = this.impl.contentLength();
        return ((int) jContentLength) != 0 ? jContentLength : this.source.buffer().size();
    }

    public BufferedSource source() {
        return this.source;
    }

    public void close() {
        this.impl.close();
    }
}
