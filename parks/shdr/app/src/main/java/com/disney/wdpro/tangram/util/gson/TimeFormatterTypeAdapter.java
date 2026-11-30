package com.disney.wdpro.tangram.util.gson;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram/util/gson/TimeFormatterTypeAdapter;", "Lcom/google/gson/JsonSerializer;", "Ljava/time/LocalDateTime;", "Lcom/google/gson/JsonDeserializer;", "<init>", "()V", "shortComplexTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "longComplexTimeFormatter", "serialize", "Lcom/google/gson/JsonElement;", "localtime", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "deserialize", BodyData.TYPE_JSON, "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimeFormatterTypeAdapter implements JsonSerializer, JsonDeserializer {
    private final DateTimeFormatter longComplexTimeFormatter;
    private final DateTimeFormatter shortComplexTimeFormatter;

    public TimeFormatterTypeAdapter() {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd' 'HH:mm:ss");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        this.shortComplexTimeFormatter = dateTimeFormatterOfPattern;
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern2, "ofPattern(...)");
        this.longComplexTimeFormatter = dateTimeFormatterOfPattern2;
    }

    @Override // com.google.gson.JsonDeserializer
    public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.isJsonPrimitive()) {
            try {
                String asString = json.getAsString();
                if (asString != null && !StringsKt.isBlank(asString)) {
                    return asString.length() <= 20 ? LocalDateTime.parse(json.getAsString(), this.shortComplexTimeFormatter) : LocalDateTime.parse(json.getAsString(), this.longComplexTimeFormatter);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(LocalDateTime localtime, Type typeOfSrc, JsonSerializationContext context) {
        if (localtime == null) {
            return null;
        }
        return new JsonPrimitive(ZonedDateTime.of(localtime, ZoneId.systemDefault()).format(this.longComplexTimeFormatter));
    }
}
