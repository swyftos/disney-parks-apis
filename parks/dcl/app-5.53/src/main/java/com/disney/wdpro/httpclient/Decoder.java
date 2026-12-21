package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.common.io.CharStreams;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface Decoder {
    Object decode(InputStream inputStream, Type type) throws IOException;

    @Instrumented
    public static class GsonDecoder implements Decoder {
        private GsonBuilder builder;

        public GsonDecoder() {
            this(new GsonBuilder(), null);
        }

        public GsonDecoder(GsonBuilder gsonBuilder) {
            this(gsonBuilder, null);
        }

        public GsonDecoder(ModelValidator<?> modelValidator) {
            this(new GsonBuilder(), modelValidator);
        }

        public GsonDecoder(GsonBuilder gsonBuilder, ModelValidator<?> modelValidator) {
            Preconditions.checkNotNull(gsonBuilder, "The GsonBuilder cannot be null.");
            gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
            if (modelValidator != null) {
                gsonBuilder.registerTypeAdapterFactory(new ModelValidatorTypeAdapterFactory(modelValidator));
            }
            this.builder = gsonBuilder;
        }

        @Override // com.disney.wdpro.httpclient.Decoder
        public Object decode(InputStream inputStream, Type type) throws IOException {
            Object objFromJson;
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            Gson gsonCreate = this.builder.create();
            if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal()) {
                String string = CharStreams.toString(inputStreamReader);
                DLog.d("GsonDecoder: %s", new Object[]{string});
                objFromJson = gsonCreate == null ? gsonCreate.fromJson(string, type) : GsonInstrumentation.fromJson(gsonCreate, string, type);
            } else {
                objFromJson = gsonCreate == null ? gsonCreate.fromJson(inputStreamReader, type) : GsonInstrumentation.fromJson(gsonCreate, inputStreamReader, type);
            }
            Closeables.close(inputStreamReader, true);
            return objFromJson;
        }

        public GsonBuilder getBuilder() {
            return this.builder;
        }
    }

    public static class JSONObjectDecoder implements Decoder {
        @Override // com.disney.wdpro.httpclient.Decoder
        public Object decode(InputStream inputStream, Type type) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            String string = CharStreams.toString(inputStreamReader);
            if (HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal()) {
                DLog.d("JSONObjectDecoder: %s", new Object[]{string});
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    Closeables.close(inputStreamReader, true);
                    return jSONObject;
                } catch (JSONException e) {
                    throw new IOException(e);
                }
            } catch (Throwable th) {
                Closeables.close(inputStreamReader, true);
                throw th;
            }
        }
    }

    public static abstract class FileDecoder implements Decoder {
        private String prefix;
        private String suffix;

        public abstract Object decodeFile(File file, Type type) throws IOException;

        public FileDecoder() {
            this.prefix = "decoderfile";
            this.suffix = ".tmp";
        }

        public FileDecoder(String str, String str2) {
            this.prefix = str;
            this.suffix = str2;
        }

        @Override // com.disney.wdpro.httpclient.Decoder
        public final Object decode(InputStream inputStream, Type type) throws IOException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File fileCreateTempFile = File.createTempFile(this.prefix, this.suffix);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                try {
                    ByteStreams.copy(inputStream, fileOutputStream);
                    fileOutputStream.flush();
                    DLog.i("Time to write temp file schedules: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                } catch (IOException e) {
                    DLog.e(e, "Unable to create temp file schedules", new Object[0]);
                }
                Closeables.close(inputStream, true);
                Closeables.close(fileOutputStream, true);
                try {
                    Object objDecodeFile = decodeFile(fileCreateTempFile, type);
                    if (!fileCreateTempFile.delete()) {
                        DLog.e("Unable to delete temp file schedules", new Object[0]);
                    }
                    return objDecodeFile;
                } catch (Throwable th) {
                    if (!fileCreateTempFile.delete()) {
                        DLog.e("Unable to delete temp file schedules", new Object[0]);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                Closeables.close(inputStream, true);
                Closeables.close(fileOutputStream, true);
                throw th2;
            }
        }
    }
}
