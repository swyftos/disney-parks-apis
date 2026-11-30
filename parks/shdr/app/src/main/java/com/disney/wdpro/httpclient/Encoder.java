package com.disney.wdpro.httpclient;

import com.google.common.base.Charsets;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface Encoder {

    public static class DefaultEncoder extends GsonEncoder {
        @Override // com.disney.wdpro.httpclient.Encoder.GsonEncoder, com.disney.wdpro.httpclient.Encoder
        public void encode(Object obj, OutputStream outputStream) throws IOException {
            if (obj instanceof String) {
                HttpApiClient.getLogLevel().ordinal();
                HttpApiClient.LogLevel.FULL.ordinal();
                outputStream.write(obj.toString().getBytes(Charsets.UTF_8));
            } else if (obj instanceof byte[]) {
                outputStream.write((byte[]) obj);
            } else if (obj != null) {
                super.encode(obj, outputStream);
            }
        }
    }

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
            gsonCreate.toJson(obj, outputStreamWriter);
            if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal()) {
                gsonCreate.toJson(obj);
            }
            Closeables.close(outputStreamWriter, true);
        }
    }

    void encode(Object obj, OutputStream outputStream);
}
