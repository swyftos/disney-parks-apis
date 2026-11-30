package com.launchdarkly.sdk;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class LDContextTypeAdapter extends TypeAdapter<LDContext> {
    LDContextTypeAdapter() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private static LDContext b(LDValue lDValue) throws JsonParseException {
        d(lDValue, i.OBJECT, false, null);
        c cVarB = LDContext.b(null);
        cVarB.k(true);
        for (String str : lDValue.n()) {
            LDValue lDValueG = lDValue.g(str);
            str.getClass();
            switch (str) {
                case "anonymous":
                    cVarB.a(d(lDValueG, i.BOOLEAN, true, str).a());
                    break;
                case "lastName":
                case "avatar":
                case "ip":
                case "email":
                case "firstName":
                case "country":
                    cVarB.j(str, d(lDValueG, i.STRING, true, str));
                    break;
                case "custom":
                    for (String str2 : d(lDValueG, i.OBJECT, true, ComposeSessionReplayConstants.Modes.CUSTOM).n()) {
                        cVarB.j(str2, lDValueG.g(str2));
                    }
                    break;
                case "key":
                    cVarB.d(d(lDValueG, i.STRING, false, str).x());
                    break;
                case "name":
                    cVarB.g(d(lDValueG, i.STRING, true, str).x());
                    break;
                case "privateAttributeNames":
                    Iterator<LDValue> it = d(lDValueG, i.ARRAY, true, "privateAttributeNames").z().iterator();
                    while (it.hasNext()) {
                        cVarB.i(AttributeRef.c(d(it.next(), i.STRING, false, "privateAttributes").x()));
                    }
                    break;
            }
        }
        return cVarB.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private static LDContext c(LDValue lDValue, d dVar) throws JsonParseException {
        d(lDValue, i.OBJECT, false, dVar == null ? null : dVar.toString());
        c cVarE = LDContext.b("").e(dVar);
        boolean z = dVar != null;
        for (String str : lDValue.n()) {
            LDValue lDValueG = lDValue.g(str);
            str.getClass();
            switch (str) {
                case "anonymous":
                    cVarE.a(d(lDValueG, i.BOOLEAN, true, str).a());
                    break;
                case "key":
                    cVarE.d(d(lDValueG, i.STRING, false, str).x());
                    break;
                case "kind":
                    String strX = d(lDValueG, i.STRING, false, str).x();
                    if (strX.isEmpty()) {
                        break;
                    } else {
                        cVarE.f(strX);
                        z = true;
                        break;
                    }
                    break;
                case "name":
                    cVarE.g(d(lDValueG, i.STRING, true, str).x());
                    break;
                case "_meta":
                    Iterator<LDValue> it = d(d(lDValueG, i.OBJECT, true, str).g("privateAttributes"), i.ARRAY, true, "privateAttributes").z().iterator();
                    while (it.hasNext()) {
                        cVarE.i(AttributeRef.d(d(it.next(), i.STRING, false, "privateAttributes").x()));
                    }
                    break;
                default:
                    cVarE.j(str, lDValueG);
                    break;
            }
        }
        return !z ? LDContext.g("context kind must not be empty in JSON") : cVarE.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private static LDValue d(LDValue lDValue, i iVar, boolean z, String str) throws JsonParseException {
        String str2;
        if (lDValue.h() == iVar || (z && lDValue.k())) {
            return lDValue;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected ");
        sb.append(iVar);
        sb.append(", found ");
        sb.append(lDValue.h());
        if (str == null) {
            str2 = "";
        } else {
            str2 = " for " + str;
        }
        sb.append(str2);
        throw new JsonParseException(sb.toString());
    }

    private void f(JsonWriter jsonWriter, LDContext lDContext, boolean z) throws IOException {
        jsonWriter.beginObject();
        if (z) {
            jsonWriter.name("kind").value(lDContext.o().toString());
        }
        jsonWriter.name("key").value(lDContext.n());
        if (lDContext.p() != null) {
            jsonWriter.name("name").value(lDContext.p());
        }
        if (lDContext.u()) {
            jsonWriter.name("anonymous").value(lDContext.u());
        }
        b bVar = lDContext.attributes;
        if (bVar != null) {
            for (Map.Entry<String, LDValue> entry : bVar.a().entrySet()) {
                jsonWriter.name(entry.getKey());
                LDValueTypeAdapter.a.write(jsonWriter, entry.getValue());
            }
        }
        if (lDContext.r() != 0) {
            jsonWriter.name("_meta").beginObject();
            jsonWriter.name("privateAttributes").beginArray();
            Iterator<AttributeRef> it = lDContext.privateAttributes.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next().toString());
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
        }
        jsonWriter.endObject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LDContext read(JsonReader jsonReader) throws JsonParseException, IOException {
        d dVarD;
        LDContext lDContextC;
        LDValue lDValueD = d(LDValueTypeAdapter.a.read(jsonReader), i.OBJECT, false, null);
        Iterator<String> it = lDValueD.n().iterator();
        while (true) {
            if (!it.hasNext()) {
                dVarD = null;
                break;
            }
            String next = it.next();
            if (next.equals("kind")) {
                dVarD = d.d(d(lDValueD.g(next), i.STRING, false, "kind").x());
                break;
            }
        }
        if (dVarD == null) {
            lDContextC = b(lDValueD);
        } else if (dVarD.equals(d.c)) {
            e eVarX = LDContext.x();
            for (String str : lDValueD.n()) {
                if (!str.equals("kind")) {
                    eVarX.a(c(lDValueD.g(str), d.d(str)));
                }
            }
            lDContextC = eVarX.b();
        } else {
            lDContextC = c(lDValueD, null);
        }
        if (lDContextC.w()) {
            return lDContextC;
        }
        throw new JsonParseException("invalid LDContext: " + lDContextC.i());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, LDContext lDContext) throws JsonIOException, IOException {
        if (!lDContext.w()) {
            throw new JsonIOException("tried to serialize invalid LDContext: " + lDContext.i());
        }
        if (!lDContext.v()) {
            f(jsonWriter, lDContext, true);
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("kind").value(d.c.toString());
        for (LDContext lDContext2 : lDContext.multiContexts) {
            jsonWriter.name(lDContext2.o().toString());
            f(jsonWriter, lDContext2, false);
        }
        jsonWriter.endObject();
    }
}
