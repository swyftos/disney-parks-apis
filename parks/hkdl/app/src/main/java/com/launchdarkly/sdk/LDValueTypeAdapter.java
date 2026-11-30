package com.launchdarkly.sdk;

import com.coroutines.InMobileRootLogCallback;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class LDValueTypeAdapter extends TypeAdapter<LDValue> {
    static final LDValueTypeAdapter a = new LDValueTypeAdapter();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    LDValueTypeAdapter() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LDValue read(JsonReader jsonReader) throws IOException {
        switch (a.a[jsonReader.peek().ordinal()]) {
            case 1:
                com.launchdarkly.sdk.a aVarB = LDValue.b();
                jsonReader.beginArray();
                while (jsonReader.peek() != JsonToken.END_ARRAY) {
                    aVarB.a(read(jsonReader));
                }
                jsonReader.endArray();
                return aVarB.b();
            case InMobileRootLogCallback.f210442 /* 2 */:
                j jVarC = LDValue.c();
                jsonReader.beginObject();
                while (jsonReader.peek() != JsonToken.END_OBJECT) {
                    jVarC.d(jsonReader.nextName(), read(jsonReader));
                }
                jsonReader.endObject();
                return jVarC.a();
            case 3:
                return LDValue.u(jsonReader.nextBoolean());
            case 4:
                jsonReader.nextNull();
                return LDValue.v();
            case 5:
                return LDValue.q(jsonReader.nextDouble());
            case 6:
                return LDValue.t(jsonReader.nextString());
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, LDValue lDValue) throws IOException {
        lDValue.A(jsonWriter);
    }
}
