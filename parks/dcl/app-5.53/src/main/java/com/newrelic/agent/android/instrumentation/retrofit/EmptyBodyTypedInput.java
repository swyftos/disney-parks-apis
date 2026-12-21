package com.newrelic.agent.android.instrumentation.retrofit;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import retrofit.mime.TypedInput;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class EmptyBodyTypedInput implements TypedInput {
    public long length() {
        return 0L;
    }

    public String mimeType() {
        return "text/html;charset=utf-8";
    }

    public InputStream in() throws IOException {
        return new ByteArrayInputStream(new byte[0]);
    }
}
