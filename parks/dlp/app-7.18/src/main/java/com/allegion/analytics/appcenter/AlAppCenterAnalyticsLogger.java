package com.allegion.analytics.appcenter;

import com.allegion.altranslation.AlJsonKt;
import com.allegion.logging.AlLog;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.event.AlEventType;
import com.allegion.logging.event.IAlActionEvent;
import com.allegion.logging.event.IAlCustomEvent;
import com.allegion.logging.property.AlPropertyKt;
import com.amplitude.android.migration.DatabaseConstants;
import com.microsoft.appcenter.analytics.Analytics;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0002J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH\u0001¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/allegion/analytics/appcenter/AlAppCenterAnalyticsLogger;", "", "()V", "write", "", DatabaseConstants.EVENT_FIELD, "Lcom/allegion/logging/event/IAlActionEvent;", "Lcom/allegion/logging/event/IAlCustomEvent;", "writeEntry", "Lcom/allegion/logging/entry/IAlEntry;", "writeEntry$Analytics_release", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlAppCenterAnalyticsLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlAppCenterAnalyticsLogger.kt\ncom/allegion/analytics/appcenter/AlAppCenterAnalyticsLogger\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,97:1\n215#2,2:98\n215#2,2:100\n13309#3,2:102\n*S KotlinDebug\n*F\n+ 1 AlAppCenterAnalyticsLogger.kt\ncom/allegion/analytics/appcenter/AlAppCenterAnalyticsLogger\n*L\n54#1:98,2\n78#1:100,2\n85#1:102,2\n*E\n"})
public final class AlAppCenterAnalyticsLogger {

    @NotNull
    public static final AlAppCenterAnalyticsLogger INSTANCE = new AlAppCenterAnalyticsLogger();

    private AlAppCenterAnalyticsLogger() {
    }

    @JvmStatic
    public static final void writeEntry$Analytics_release(@NotNull IAlEntry event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        if (event instanceof IAlActionEvent) {
            INSTANCE.write((IAlActionEvent) event);
        } else if (event instanceof IAlCustomEvent) {
            INSTANCE.write((IAlCustomEvent) event);
        }
    }

    private final void write(IAlActionEvent event) {
        String str;
        String json;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String action = event.getAction();
            Object[] args = event.getArgs();
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            str = String.format(action, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } catch (MissingFormatArgumentException e) {
            String action2 = event.getAction();
            AlLog.e("Event: `%s` contains missing arguments!! %s", action2, e.getMessage());
            str = action2;
        }
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), event);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Action Type", event.getType().toString())});
        for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            if (value instanceof String) {
                json = (String) value;
            } else {
                json = AlJsonKt.toJson(value);
            }
            mapMutableMapOf.put(key, json);
        }
        Analytics.trackEvent(event.getCategory() + " " + str, mapMutableMapOf);
    }

    private final void write(IAlCustomEvent event) {
        String json;
        String json2;
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), event);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Event Type", event.getType().toString())});
        if (event.getType() == AlEventType.SUCCESS) {
            mapMutableMapOf.put("Successful", "True");
        } else if (event.getType() == AlEventType.FAILURE) {
            mapMutableMapOf.put("Successful", "False");
        }
        for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            if (value instanceof String) {
                json2 = (String) value;
            } else {
                json2 = AlJsonKt.toJson(value);
            }
            mapMutableMapOf.put(key, json2);
        }
        for (androidx.core.util.Pair<String, Object> pair : event.getProperties()) {
            Object obj = pair.first;
            if (obj == null) {
                return;
            }
            Intrinsics.checkNotNull(obj);
            Object obj2 = pair.second;
            if (obj2 instanceof String) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                json = (String) obj2;
            } else {
                json = AlJsonKt.toJson(obj2);
            }
            mapMutableMapOf.put(obj, json);
        }
        Analytics.trackEvent(event.getCategory() + " " + event.getAction(), mapMutableMapOf);
    }
}
