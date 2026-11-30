package com.launchdarkly.sdk.internal.fdv2.payloads;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.launchdarkly.sdk.json.g;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum IntentCode {
    NONE("none"),
    TRANSFER_FULL("xfer-full"),
    TRANSFER_CHANGES("xfer-changes");

    private final String stringValue;

    public static final class IntentCodeTypeAdapter extends TypeAdapter<IntentCode> {
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentCode read(JsonReader jsonReader) throws IOException {
            try {
                return IntentCode.parse(jsonReader.nextString());
            } catch (g e) {
                throw new IOException(e);
            }
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, IntentCode intentCode) throws IOException {
            if (intentCode == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(intentCode.getStringValue());
            }
        }
    }

    IntentCode(String str) {
        this.stringValue = str;
    }

    public static IntentCode parse(String str) throws g {
        if (str == null) {
            throw new g("intentCode missing required value");
        }
        switch (str) {
            case "xfer-full":
                return TRANSFER_FULL;
            case "xfer-changes":
                return TRANSFER_CHANGES;
            case "none":
                return NONE;
            default:
                throw new g("unknown intent code: " + str);
        }
    }

    public String getStringValue() {
        return this.stringValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stringValue;
    }
}
