package com.disney.wdpro.httpclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface j {

    public static class a extends b {
        @Override // com.disney.wdpro.httpclient.j.b, com.disney.wdpro.httpclient.j
        public void a(Object obj, OutputStream outputStream) throws IOException {
            if (obj instanceof String) {
                l.h().ordinal();
                l.c.FULL.ordinal();
                outputStream.write(obj.toString().getBytes(com.google.common.base.e.c));
            } else if (obj instanceof byte[]) {
                outputStream.write((byte[]) obj);
            } else if (obj != null) {
                super.a(obj, outputStream);
            }
        }
    }

    @Instrumented
    public static class b implements j {
        private GsonBuilder builder;

        public b() {
            this(new GsonBuilder());
        }

        @Override // com.disney.wdpro.httpclient.j
        public void a(Object obj, OutputStream outputStream) throws IOException {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, com.google.common.base.e.c);
            Gson gsonCreate = this.builder.create();
            if (gsonCreate == null) {
                gsonCreate.toJson(obj, outputStreamWriter);
            } else {
                GsonInstrumentation.toJson(gsonCreate, obj, outputStreamWriter);
            }
            if (l.h().ordinal() >= l.c.FULL.ordinal()) {
                if (gsonCreate == null) {
                    gsonCreate.toJson(obj);
                } else {
                    GsonInstrumentation.toJson(gsonCreate, obj);
                }
            }
            kb0.e.a(outputStreamWriter, true);
        }

        public GsonBuilder b() {
            return this.builder;
        }

        public b(GsonBuilder gsonBuilder) {
            this.builder = gsonBuilder;
            gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        }
    }

    void a(Object obj, OutputStream outputStream) throws IOException;
}
