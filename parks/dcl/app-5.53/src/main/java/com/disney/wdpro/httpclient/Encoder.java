package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Charsets;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface Encoder {
    void encode(Object obj, OutputStream outputStream) throws IOException;

    public static class DefaultEncoder extends GsonEncoder {
        @Override // com.disney.wdpro.httpclient.Encoder.GsonEncoder, com.disney.wdpro.httpclient.Encoder
        public void encode(Object obj, OutputStream outputStream) throws IOException {
            if (obj instanceof String) {
                if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal()) {
                    DLog.d("GsonEncoder: %s", new Object[]{obj});
                }
                outputStream.write(obj.toString().getBytes(Charsets.UTF_8));
            } else if (obj instanceof byte[]) {
                outputStream.write((byte[]) obj);
            } else if (obj != null) {
                super.encode(obj, outputStream);
            }
        }
    }

    @Instrumented
    public static class GsonEncoder implements Encoder {
        private GsonBuilder builder;

        public GsonEncoder() {
            this(new GsonBuilder());
        }

        public GsonEncoder(GsonBuilder gsonBuilder) {
            this.builder = gsonBuilder;
            gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        }

        @Override // com.disney.wdpro.httpclient.Encoder
        public void encode(Object obj, OutputStream outputStream) throws IOException {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, Charsets.UTF_8);
            Gson gsonCreate = this.builder.create();
            if (gsonCreate == null) {
                gsonCreate.toJson(obj, outputStreamWriter);
            } else {
                GsonInstrumentation.toJson(gsonCreate, obj, outputStreamWriter);
            }
            if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal()) {
                DLog.d("GsonEncoder: %s", new Object[]{gsonCreate == null ? gsonCreate.toJson(obj) : GsonInstrumentation.toJson(gsonCreate, obj)});
            }
            Closeables.close(outputStreamWriter, true);
        }
    }
}
