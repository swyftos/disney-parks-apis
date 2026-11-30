package com.newrelic.agent.android.instrumentation.okhttp2;

import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import okio.BufferedSource;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class PrebufferedResponseBody extends ResponseBody {
    ResponseBody impl;
    private BufferedSource source;

    public PrebufferedResponseBody(ResponseBody responseBody, BufferedSource bufferedSource) {
        this.impl = responseBody;
        this.source = bufferedSource;
    }

    public void close() throws IOException {
        this.impl.close();
    }

    public long contentLength() {
        try {
            long jContentLength = this.impl.contentLength();
            return ((int) jContentLength) != 0 ? jContentLength : this.source.F0().size();
        } catch (IOException unused) {
            return this.source.F0().size();
        }
    }

    public MediaType contentType() {
        return this.impl.contentType();
    }

    public BufferedSource source() {
        return this.source;
    }
}
