package com.disney.wdpro.friendsservices.deserializer;

import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\rJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/friendsservices/deserializer/DateDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Ljava/util/Date;", "", "dateString", "b", "(Ljava/lang/String;)Ljava/util/Date;", "Lcom/google/gson/JsonElement;", "jsonElement", "Ljava/lang/reflect/Type;", UXProxyConstants.FlowControl.TYPE_KEY, "Lcom/google/gson/JsonDeserializationContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/util/Date;", "", "Ljava/text/SimpleDateFormat;", "dateFormatters", "Ljava/util/Map;", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateDeserializer.kt\ncom/disney/wdpro/friendsservices/deserializer/DateDeserializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,78:1\n216#2,2:79\n*S KotlinDebug\n*F\n+ 1 DateDeserializer.kt\ncom/disney/wdpro/friendsservices/deserializer/DateDeserializer\n*L\n52#1:79,2\n*E\n"})
public final class DateDeserializer implements JsonDeserializer<Date> {
    private final Map<String, SimpleDateFormat> dateFormatters;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private final Date b(String dateString) throws JsonParseException {
        try {
            for (Map.Entry<String, SimpleDateFormat> entry : this.dateFormatters.entrySet()) {
                if (new Regex(entry.getKey()).matches(dateString)) {
                    return entry.getValue().parse(dateString);
                }
            }
            return null;
        } catch (ParseException unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Unparseable date: \"%s\".", Arrays.copyOf(new Object[]{dateString}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            throw new JsonParseException(str);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        String asString = jsonElement.getAsString();
        if (asString == null || asString.length() == 0) {
            return null;
        }
        return b(asString);
    }
}
