package com.launchdarkly.sdk;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Deprecated
final class LDUserTypeAdapter extends TypeAdapter<h> {
    static final LDUserTypeAdapter a = new LDUserTypeAdapter();

    LDUserTypeAdapter() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h read(JsonReader jsonReader) throws IOException {
        h.a aVar = new h.a(null);
        jsonReader.beginObject();
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "anonymous":
                    if (jsonReader.peek() != JsonToken.NULL) {
                        aVar.m(jsonReader.nextBoolean());
                        break;
                    } else {
                        jsonReader.nextNull();
                        break;
                    }
                    break;
                case "lastName":
                    aVar.w(g.c(jsonReader));
                    break;
                case "avatar":
                    aVar.n(g.c(jsonReader));
                    break;
                case "custom":
                    if (jsonReader.peek() != JsonToken.NULL) {
                        jsonReader.beginObject();
                        while (jsonReader.peek() != JsonToken.END_OBJECT) {
                            aVar.q(jsonReader.nextName(), LDValueTypeAdapter.a.read(jsonReader));
                        }
                        jsonReader.endObject();
                        break;
                    } else {
                        jsonReader.nextNull();
                        break;
                    }
                    break;
                case "ip":
                    aVar.u(g.c(jsonReader));
                    break;
                case "key":
                    aVar.v(g.c(jsonReader));
                    break;
                case "name":
                    aVar.x(g.c(jsonReader));
                    break;
                case "email":
                    aVar.s(g.c(jsonReader));
                    break;
                case "firstName":
                    aVar.t(g.c(jsonReader));
                    break;
                case "privateAttributeNames":
                    if (jsonReader.peek() != JsonToken.NULL) {
                        jsonReader.beginArray();
                        while (jsonReader.peek() != JsonToken.END_ARRAY) {
                            aVar.l(UserAttribute.a(jsonReader.nextString()));
                        }
                        jsonReader.endArray();
                        break;
                    } else {
                        jsonReader.nextNull();
                        break;
                    }
                    break;
                case "country":
                    aVar.p(g.c(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.o();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, h hVar) throws IOException {
        jsonWriter.beginObject();
        for (UserAttribute userAttribute : UserAttribute.l.values()) {
            if (userAttribute != UserAttribute.k || hVar.d()) {
                LDValue lDValueA = hVar.a(userAttribute);
                if (!lDValueA.k()) {
                    jsonWriter.name(userAttribute.b());
                    LDValueTypeAdapter.a.write(jsonWriter, lDValueA);
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        for (UserAttribute userAttribute2 : hVar.b()) {
            if (!z2) {
                jsonWriter.name(ComposeSessionReplayConstants.Modes.CUSTOM);
                jsonWriter.beginObject();
                z2 = true;
            }
            jsonWriter.name(userAttribute2.b());
            LDValueTypeAdapter.a.write(jsonWriter, hVar.a(userAttribute2));
        }
        if (z2) {
            jsonWriter.endObject();
        }
        for (UserAttribute userAttribute3 : hVar.c()) {
            if (!z) {
                jsonWriter.name("privateAttributeNames");
                jsonWriter.beginArray();
                z = true;
            }
            jsonWriter.value(userAttribute3.b());
        }
        if (z) {
            jsonWriter.endArray();
        }
        jsonWriter.endObject();
    }
}
