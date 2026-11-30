package com.disney.wdpro.friendsservices.deserializer;

import com.disney.wdpro.commons.x;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/friendsservices/deserializer/DateDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Ljava/util/Date;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "", "dateString", "parseDate", "(Ljava/lang/String;)Ljava/util/Date;", "Lcom/google/gson/JsonElement;", "jsonElement", "Ljava/lang/reflect/Type;", AnalyticsAttribute.TYPE_ATTRIBUTE, "Lcom/google/gson/JsonDeserializationContext;", "context", "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/util/Date;", "", "Ljava/text/SimpleDateFormat;", "dateFormatters", "Ljava/util/Map;", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateDeserializer.kt\ncom/disney/wdpro/friendsservices/deserializer/DateDeserializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,78:1\n216#2,2:79\n*S KotlinDebug\n*F\n+ 1 DateDeserializer.kt\ncom/disney/wdpro/friendsservices/deserializer/DateDeserializer\n*L\n52#1:79,2\n*E\n"})
public final class DateDeserializer implements JsonDeserializer<Date> {

    @NotNull
    private static final String DATE_ISO8601_MILLISECONDS_REGULAR_EXPRESSION = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2}).\\d{1,3}";

    @NotNull
    private static final String DATE_ISO8601_REGULAR_EXPRESSION = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2})Z";

    @NotNull
    private static final String DATE_ISO8601_REGULAR_EXPRESSION_X = "(\\d{4})-(\\d{2})-(\\d{2})T(\\d{2})\\:(\\d{2})\\:(\\d{2})(?:[+-](?:2[0-3]|[01][0-9]):[0-5][0-9])";

    @NotNull
    private static final String DATE_WITHOUT_TIME_REGULAR_EXPRESSION = "\\d{4}-\\d{2}-\\d{2}";

    @NotNull
    private static final String SERVICE_ISO8601_TIME_FORMAT_X = "yyyy-MM-dd'T'HH:mm:ssZZZZZ";

    @NotNull
    private static final String TIME_24_REGULAR_EXPRESSION = "([01]?[0-9]|2[0-3]):[0-5][0-9]:[0][0]";

    @NotNull
    private final Map<String, SimpleDateFormat> dateFormatters;

    public DateDeserializer(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.dateFormatters = linkedHashMap;
        SimpleDateFormat simpleDateFormatY = xVar.y();
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatY, "getServiceDateFormatter(...)");
        linkedHashMap.put(DATE_WITHOUT_TIME_REGULAR_EXPRESSION, simpleDateFormatY);
        SimpleDateFormat simpleDateFormatG = xVar.G();
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatG, "getZuluFormatter(...)");
        linkedHashMap.put(DATE_ISO8601_REGULAR_EXPRESSION, simpleDateFormatG);
        SimpleDateFormat simpleDateFormatM = xVar.m();
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatM, "getDiningReservationTimeFormatter(...)");
        linkedHashMap.put(DATE_ISO8601_MILLISECONDS_REGULAR_EXPRESSION, simpleDateFormatM);
        SimpleDateFormat simpleDateFormatZ = xVar.z();
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatZ, "getServiceTimeFormatter(...)");
        linkedHashMap.put(TIME_24_REGULAR_EXPRESSION, simpleDateFormatZ);
        linkedHashMap.put(DATE_ISO8601_REGULAR_EXPRESSION_X, new SimpleDateFormat(SERVICE_ISO8601_TIME_FORMAT_X, Locale.US));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private final Date parseDate(String dateString) throws JsonParseException {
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

    @Nullable
    public Date deserialize(@NotNull JsonElement jsonElement, @Nullable Type type, @Nullable JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        String asString = jsonElement.getAsString();
        if (asString == null || asString.length() == 0) {
            return null;
        }
        return parseDate(asString);
    }
}
