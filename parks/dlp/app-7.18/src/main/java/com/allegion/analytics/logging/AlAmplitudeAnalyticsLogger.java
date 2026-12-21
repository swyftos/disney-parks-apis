package com.allegion.analytics.logging;

import androidx.core.util.Pair;
import com.allegion.altranslation.AlJsonKt;
import com.allegion.logging.AlLog;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.event.AlEventType;
import com.allegion.logging.event.IAlActionEvent;
import com.allegion.logging.event.IAlCustomEvent;
import com.allegion.logging.property.AlPropertyKt;
import com.amplitude.android.Amplitude;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.events.EventOptions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0002J\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0001¢\u0006\u0002\b\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/allegion/analytics/logging/AlAmplitudeAnalyticsLogger;", "", "()V", "instance", "Lcom/amplitude/android/Amplitude;", "write", "", DatabaseConstants.EVENT_FIELD, "Lcom/allegion/logging/event/IAlActionEvent;", "Lcom/allegion/logging/event/IAlCustomEvent;", "writeEntry", "amplitudeInstance", "Lcom/allegion/logging/entry/IAlEntry;", "writeEntry$Analytics_release", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlAmplitudeAnalyticsLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlAmplitudeAnalyticsLogger.kt\ncom/allegion/analytics/logging/AlAmplitudeAnalyticsLogger\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,106:1\n215#2,2:107\n215#2,2:109\n13309#3,2:111\n*S KotlinDebug\n*F\n+ 1 AlAmplitudeAnalyticsLogger.kt\ncom/allegion/analytics/logging/AlAmplitudeAnalyticsLogger\n*L\n59#1:107,2\n91#1:109,2\n96#1:111,2\n*E\n"})
public final class AlAmplitudeAnalyticsLogger {

    @NotNull
    public static final AlAmplitudeAnalyticsLogger INSTANCE = new AlAmplitudeAnalyticsLogger();
    private static Amplitude instance;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AlEventType.values().length];
            try {
                iArr[AlEventType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlEventType.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlEventType.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AlAmplitudeAnalyticsLogger() {
    }

    @JvmStatic
    public static final void writeEntry$Analytics_release(@NotNull Amplitude amplitudeInstance, @NotNull IAlEntry event) {
        Intrinsics.checkNotNullParameter(amplitudeInstance, "amplitudeInstance");
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        instance = amplitudeInstance;
        if (event instanceof IAlActionEvent) {
            INSTANCE.write((IAlActionEvent) event);
        } else if (event instanceof IAlCustomEvent) {
            INSTANCE.write((IAlCustomEvent) event);
        }
    }

    private final void write(IAlActionEvent event) {
        String str;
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
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Action Type", event.getType().toString());
        for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            linkedHashMap.put(key, value instanceof String ? (String) value : AlJsonKt.toJson(value));
        }
        Amplitude amplitude = instance;
        if (amplitude == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            amplitude = null;
        }
        com.amplitude.core.Amplitude.track$default(amplitude, event.getCategory() + " " + str, linkedHashMap, (EventOptions) null, 4, (Object) null);
    }

    private final void write(IAlCustomEvent event) {
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), event);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Event Type", event.getType().toString());
        int i = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
        if (i == 1) {
            linkedHashMap.put("Successful", "True");
        } else if (i == 2) {
            linkedHashMap.put("Successful", "False");
        }
        for (Map.Entry<String, Serializable> entry : mapConsolidate.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            linkedHashMap.put(key, value instanceof String ? (String) value : AlJsonKt.toJson(value));
        }
        for (Pair<String, Object> pair : event.getProperties()) {
            String str = (String) pair.first;
            Object obj = pair.second;
            if (str != null) {
                linkedHashMap.put(str, obj instanceof String ? (String) obj : AlJsonKt.toJson(obj));
            }
        }
        Amplitude amplitude = instance;
        if (amplitude == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            amplitude = null;
        }
        com.amplitude.core.Amplitude.track$default(amplitude, event.getCategory() + " " + event.getAction(), linkedHashMap, (EventOptions) null, 4, (Object) null);
    }
}
