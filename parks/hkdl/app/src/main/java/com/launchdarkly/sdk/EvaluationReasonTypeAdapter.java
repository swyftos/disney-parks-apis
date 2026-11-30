package com.launchdarkly.sdk;

import com.coroutines.InMobileRootLogCallback;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class EvaluationReasonTypeAdapter extends TypeAdapter<EvaluationReason> {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EvaluationReason.Kind.values().length];
            a = iArr;
            try {
                iArr[EvaluationReason.Kind.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EvaluationReason.Kind.FALLTHROUGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EvaluationReason.Kind.TARGET_MATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EvaluationReason.Kind.RULE_MATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[EvaluationReason.Kind.PREREQUISITE_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[EvaluationReason.Kind.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    EvaluationReasonTypeAdapter() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    static EvaluationReason a(JsonReader jsonReader) throws JsonParseException, IOException {
        EvaluationReason evaluationReasonK;
        jsonReader.beginObject();
        EvaluationReason.Kind kind = null;
        String strC = null;
        String strNextString = null;
        EvaluationReason.ErrorKind errorKind = null;
        EvaluationReason.BigSegmentsStatus bigSegmentsStatus = null;
        int iNextInt = -1;
        boolean zNextBoolean = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ruleIndex":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "inExperiment":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ruleId":
                    strC = g.c(jsonReader);
                    break;
                case "prerequisiteKey":
                    strNextString = jsonReader.nextString();
                    break;
                case "bigSegmentsStatus":
                    bigSegmentsStatus = (EvaluationReason.BigSegmentsStatus) g.a(EvaluationReason.BigSegmentsStatus.class, jsonReader);
                    break;
                case "kind":
                    kind = (EvaluationReason.Kind) g.a(EvaluationReason.Kind.class, jsonReader);
                    break;
                case "errorKind":
                    errorKind = (EvaluationReason.ErrorKind) g.a(EvaluationReason.ErrorKind.class, jsonReader);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (kind == null) {
            throw new JsonParseException("EvaluationReason missing required property \"kind\"");
        }
        switch (a.a[kind.ordinal()]) {
            case 1:
                evaluationReasonK = EvaluationReason.k();
                break;
            case InMobileRootLogCallback.f210442 /* 2 */:
                evaluationReasonK = EvaluationReason.c(zNextBoolean);
                break;
            case 3:
                evaluationReasonK = EvaluationReason.n();
                break;
            case 4:
                evaluationReasonK = EvaluationReason.m(iNextInt, strC, zNextBoolean);
                break;
            case 5:
                evaluationReasonK = EvaluationReason.l(strNextString);
                break;
            case 6:
                evaluationReasonK = EvaluationReason.a(errorKind);
                break;
            default:
                return null;
        }
        return bigSegmentsStatus != null ? evaluationReasonK.o(bigSegmentsStatus) : evaluationReasonK;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EvaluationReason read(JsonReader jsonReader) throws IOException {
        return a(jsonReader);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, EvaluationReason evaluationReason) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name("kind");
        jsonWriter.value(evaluationReason.f().name());
        int i = a.a[evaluationReason.f().ordinal()];
        if (i != 2) {
            if (i == 4) {
                jsonWriter.name("ruleIndex");
                jsonWriter.value(evaluationReason.i());
                if (evaluationReason.h() != null) {
                    jsonWriter.name("ruleId");
                    jsonWriter.value(evaluationReason.h());
                }
                if (evaluationReason.j()) {
                    jsonWriter.name("inExperiment");
                    jsonWriter.value(evaluationReason.j());
                }
            } else if (i == 5) {
                jsonWriter.name("prerequisiteKey");
                jsonWriter.value(evaluationReason.g());
            } else if (i == 6) {
                jsonWriter.name("errorKind");
                jsonWriter.value(evaluationReason.e().name());
            }
        } else if (evaluationReason.j()) {
            jsonWriter.name("inExperiment");
            jsonWriter.value(evaluationReason.j());
        }
        if (evaluationReason.d() != null) {
            jsonWriter.name("bigSegmentsStatus");
            jsonWriter.value(evaluationReason.d().name());
        }
        jsonWriter.endObject();
    }
}
