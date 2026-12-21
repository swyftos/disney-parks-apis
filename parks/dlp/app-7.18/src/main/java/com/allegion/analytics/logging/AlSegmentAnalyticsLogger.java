package com.allegion.analytics.logging;

import androidx.core.util.Pair;
import com.allegion.altranslation.AlJsonKt;
import com.allegion.logging.AlLog;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.event.AlActionType;
import com.allegion.logging.event.AlEventType;
import com.allegion.logging.event.IAlActionEvent;
import com.allegion.logging.event.IAlCustomEvent;
import com.allegion.logging.event.IAlEvent;
import com.allegion.logging.property.AlPropertyKt;
import com.amplitude.android.migration.DatabaseConstants;
import com.segment.analytics.kotlin.core.Analytics;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000bH\u0002J\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/allegion/analytics/logging/AlSegmentAnalyticsLogger;", "", "()V", "instance", "Lcom/segment/analytics/kotlin/core/Analytics;", "captureScreenEvent", "", DatabaseConstants.EVENT_FIELD, "Lcom/allegion/logging/event/IAlEvent;", "write", "Lcom/allegion/logging/event/IAlActionEvent;", "Lcom/allegion/logging/event/IAlCustomEvent;", "writeEntry", "segmentInstance", "Lcom/allegion/logging/entry/IAlEntry;", "writeEntry$Analytics_release", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlSegmentAnalyticsLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlSegmentAnalyticsLogger.kt\ncom/allegion/analytics/logging/AlSegmentAnalyticsLogger\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,123:1\n28#2,3:124\n31#2:129\n28#2,3:130\n31#2:137\n215#3,2:127\n215#3,2:133\n13309#4,2:135\n*S KotlinDebug\n*F\n+ 1 AlSegmentAnalyticsLogger.kt\ncom/allegion/analytics/logging/AlSegmentAnalyticsLogger\n*L\n61#1:124,3\n61#1:129\n80#1:130,3\n80#1:137\n64#1:127,2\n96#1:133,2\n100#1:135,2\n*E\n"})
public final class AlSegmentAnalyticsLogger {

    @NotNull
    public static final AlSegmentAnalyticsLogger INSTANCE = new AlSegmentAnalyticsLogger();
    private static Analytics instance;

    private AlSegmentAnalyticsLogger() {
    }

    @JvmStatic
    public static final void writeEntry$Analytics_release(@NotNull Analytics segmentInstance, @NotNull IAlEntry event) {
        Intrinsics.checkNotNullParameter(segmentInstance, "segmentInstance");
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        instance = segmentInstance;
        if (event instanceof IAlActionEvent) {
            INSTANCE.write((IAlActionEvent) event);
        } else if (event instanceof IAlCustomEvent) {
            INSTANCE.write((IAlCustomEvent) event);
        }
    }

    private final void write(IAlActionEvent event) {
        String str;
        if (event.getType() == AlActionType.SCREEN) {
            captureScreenEvent(event);
            return;
        }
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
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "Action Type", event.getType().toString());
        for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            JsonElementBuildersKt.put(jsonObjectBuilder, key, value instanceof String ? (String) value : AlJsonKt.toJson(value));
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Analytics analytics = instance;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            analytics = null;
        }
        Analytics.track$default(analytics, event.getCategory() + " " + str, jsonObjectBuild, (Function1) null, 4, (Object) null);
    }

    private final void write(IAlCustomEvent event) {
        String json;
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), event);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "Event Type", event.getType().toString());
        if (event.getType() == AlEventType.SUCCESS) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "Successful", "True");
        } else if (event.getType() == AlEventType.FAILURE) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "Successful", "False");
        } else {
            for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
                String key = entry.getKey();
                Serializable value = entry.getValue();
                JsonElementBuildersKt.put(jsonObjectBuilder, key, value instanceof String ? (String) value : AlJsonKt.toJson(value));
            }
        }
        for (Pair<String, Object> pair : event.getProperties()) {
            Object obj = pair.first;
            if (obj == null) {
                return;
            }
            Intrinsics.checkNotNull(obj);
            String str = (String) obj;
            Object obj2 = pair.second;
            if (obj2 instanceof String) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                json = (String) obj2;
            } else {
                json = AlJsonKt.toJson(obj2);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, str, json);
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Analytics analytics = instance;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            analytics = null;
        }
        Analytics.track$default(analytics, event.getCategory() + " " + event.getAction(), jsonObjectBuild, (Function1) null, 4, (Object) null);
    }

    private final void captureScreenEvent(IAlEvent event) {
        String action = event.getAction();
        if (action.length() == 0) {
            AlLog.e("Screen name is missing, event failed.", new Object[0]);
            return;
        }
        Analytics analytics = instance;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            analytics = null;
        }
        Analytics.screen$default(analytics, "Screen " + action, (JsonObject) null, (String) null, (Function1) null, 14, (Object) null);
    }
}
