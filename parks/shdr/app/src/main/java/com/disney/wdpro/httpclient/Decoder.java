package com.disney.wdpro.httpclient;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.common.io.CharStreams;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface Decoder {

    public static abstract class FileDecoder implements Decoder {
        private String prefix = "decoderfile";
        private String suffix = ".tmp";

        @Override // com.disney.wdpro.httpclient.Decoder
        public final Object decode(InputStream inputStream, Type type) throws IOException {
            System.currentTimeMillis();
            File fileCreateTempFile = File.createTempFile(this.prefix, this.suffix);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                ByteStreams.copy(inputStream, fileOutputStream);
                fileOutputStream.flush();
                System.currentTimeMillis();
            } catch (IOException unused) {
            } finally {
                Closeables.close(inputStream, true);
                Closeables.close(fileOutputStream, true);
            }
            try {
                return decodeFile(fileCreateTempFile, type);
            } finally {
                fileCreateTempFile.delete();
            }
        }

        public abstract Object decodeFile(File file, Type type);
    }

    public static class GsonDecoder implements Decoder {
        private GsonBuilder builder;

        public GsonDecoder() {
            this(new GsonBuilder(), null);
        }

        public GsonDecoder(ModelValidator modelValidator) {
            this(new GsonBuilder(), modelValidator);
        }

        public GsonDecoder(GsonBuilder gsonBuilder) {
            this(gsonBuilder, null);
        }

        public GsonDecoder(GsonBuilder gsonBuilder, ModelValidator modelValidator) {
            Preconditions.checkNotNull(gsonBuilder, "The GsonBuilder cannot be null.");
            gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
            if (modelValidator != null) {
                gsonBuilder.registerTypeAdapterFactory(new ModelValidatorTypeAdapterFactory(modelValidator));
            }
            this.builder = gsonBuilder;
        }

        @Override // com.disney.wdpro.httpclient.Decoder
        public Object decode(InputStream inputStream, Type type) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            Gson gsonCreate = this.builder.create();
            Object objFromJson = HttpApiClient.getLogLevel().ordinal() >= HttpApiClient.LogLevel.FULL.ordinal() ? gsonCreate.fromJson(CharStreams.toString(inputStreamReader), type) : gsonCreate.fromJson(inputStreamReader, type);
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
            HttpApiClient.getLogLevel().ordinal();
            HttpApiClient.LogLevel.FULL.ordinal();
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

    Object decode(InputStream inputStream, Type type);
}
