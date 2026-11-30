package com.launchdarkly.sdk;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class EvaluationDetailTypeAdapterFactory implements TypeAdapterFactory {

    @Instrumented
    static final class EvaluationDetailTypeAdapter<T> extends TypeAdapter<EvaluationDetail<T>> {
        private final Gson a;
        private final Type b;

        EvaluationDetailTypeAdapter(Gson gson, Type type) {
            this.a = gson;
            this.b = type;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonSyntaxException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EvaluationDetail<T> read(JsonReader jsonReader) throws JsonParseException, JsonSyntaxException, JsonIOException, IOException {
            jsonReader.beginObject();
            Object objV = null;
            EvaluationReason evaluationReasonA = null;
            int iNextInt = -1;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName) {
                    case "reason":
                        evaluationReasonA = EvaluationReasonTypeAdapter.a(jsonReader);
                        break;
                    case "variationIndex":
                        iNextInt = jsonReader.nextInt();
                        break;
                    case "value":
                        Gson gson = this.a;
                        Type type = this.b;
                        if (gson != null) {
                            objV = GsonInstrumentation.fromJson(gson, jsonReader, type);
                            break;
                        } else {
                            objV = gson.fromJson(jsonReader, type);
                            break;
                        }
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            if (objV == null && this.b == LDValue.class) {
                objV = LDValue.v();
            }
            return EvaluationDetail.b(objV, iNextInt, evaluationReasonA);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, EvaluationDetail<T> evaluationDetail) throws JsonIOException, IOException {
            jsonWriter.beginObject();
            jsonWriter.name("value");
            if (evaluationDetail.d() == null) {
                jsonWriter.nullValue();
            } else {
                Gson gson = this.a;
                T tD = evaluationDetail.d();
                if (gson == null) {
                    gson.toJson(tD, Object.class, jsonWriter);
                } else {
                    GsonInstrumentation.toJson(gson, tD, Object.class, jsonWriter);
                }
            }
            if (!evaluationDetail.f()) {
                jsonWriter.name("variationIndex");
                jsonWriter.value(evaluationDetail.e());
            }
            jsonWriter.name(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE);
            Gson gson2 = this.a;
            EvaluationReason evaluationReasonC = evaluationDetail.c();
            if (gson2 == null) {
                gson2.toJson(evaluationReasonC, EvaluationReason.class, jsonWriter);
            } else {
                GsonInstrumentation.toJson(gson2, evaluationReasonC, EvaluationReason.class, jsonWriter);
            }
            jsonWriter.endObject();
        }
    }

    EvaluationDetailTypeAdapterFactory() {
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (typeToken.getType() instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) typeToken.getType()).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                return new EvaluationDetailTypeAdapter(gson, actualTypeArguments[0]);
            }
        }
        return new EvaluationDetailTypeAdapter(gson, LDValue.class);
    }
}
