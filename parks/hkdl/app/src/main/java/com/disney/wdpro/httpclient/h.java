package com.disney.wdpro.httpclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface h {

    @Instrumented
    public static class a implements h {
        private GsonBuilder builder;

        public a() {
            this(new GsonBuilder(), null);
        }

        public GsonBuilder a() {
            return this.builder;
        }

        @Override // com.disney.wdpro.httpclient.h
        public Object decode(InputStream inputStream, Type type) throws IOException {
            Object objFromJson;
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, com.google.common.base.e.c);
            Gson gsonCreate = this.builder.create();
            if (l.h().ordinal() >= l.c.FULL.ordinal()) {
                String strF = kb0.d.f(inputStreamReader);
                objFromJson = gsonCreate == null ? gsonCreate.fromJson(strF, type) : GsonInstrumentation.fromJson(gsonCreate, strF, type);
            } else {
                objFromJson = gsonCreate == null ? gsonCreate.fromJson(inputStreamReader, type) : GsonInstrumentation.fromJson(gsonCreate, inputStreamReader, type);
            }
            kb0.e.a(inputStreamReader, true);
            return objFromJson;
        }

        public a(GsonBuilder gsonBuilder) {
            this(gsonBuilder, null);
        }

        public a(x<?> xVar) {
            this(new GsonBuilder(), xVar);
        }

        public a(GsonBuilder gsonBuilder, x<?> xVar) {
            com.google.common.base.p.t(gsonBuilder, "The GsonBuilder cannot be null.");
            gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
            if (xVar != null) {
                gsonBuilder.registerTypeAdapterFactory(new ModelValidatorTypeAdapterFactory(xVar));
            }
            this.builder = gsonBuilder;
        }
    }

    public static class b implements h {
        @Override // com.disney.wdpro.httpclient.h
        public Object decode(InputStream inputStream, Type type) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, com.google.common.base.e.c);
            String strF = kb0.d.f(inputStreamReader);
            l.h().ordinal();
            l.c.FULL.ordinal();
            try {
                try {
                    JSONObject jSONObject = new JSONObject(strF);
                    kb0.e.a(inputStreamReader, true);
                    return jSONObject;
                } catch (JSONException e) {
                    throw new IOException(e);
                }
            } catch (Throwable th) {
                kb0.e.a(inputStreamReader, true);
                throw th;
            }
        }
    }

    Object decode(InputStream inputStream, Type type) throws IOException;
}
