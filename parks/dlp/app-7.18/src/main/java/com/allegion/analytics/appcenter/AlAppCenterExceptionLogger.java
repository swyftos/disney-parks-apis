package com.allegion.analytics.appcenter;

import com.allegion.altranslation.AlJsonKt;
import com.allegion.logging.AlLog;
import com.allegion.logging.AlLogging;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.entry.IAlExceptionEntry;
import com.allegion.logging.entry.IAlExceptionLogEntry;
import com.allegion.logging.property.AlPropertyKt;
import com.amplitude.android.migration.DatabaseConstants;
import com.microsoft.appcenter.crashes.Crashes;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0002J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/allegion/analytics/appcenter/AlAppCenterExceptionLogger;", "", "()V", "write", "", "entry", "Lcom/allegion/logging/entry/IAlExceptionEntry;", "Lcom/allegion/logging/entry/IAlExceptionLogEntry;", "writeEntry", DatabaseConstants.EVENT_FIELD, "Lcom/allegion/logging/entry/IAlEntry;", "writeEntry$Analytics_release", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlAppCenterExceptionLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlAppCenterExceptionLogger.kt\ncom/allegion/analytics/appcenter/AlAppCenterExceptionLogger\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,90:1\n215#2,2:91\n215#2,2:93\n*S KotlinDebug\n*F\n+ 1 AlAppCenterExceptionLogger.kt\ncom/allegion/analytics/appcenter/AlAppCenterExceptionLogger\n*L\n46#1:91,2\n81#1:93,2\n*E\n"})
public final class AlAppCenterExceptionLogger {

    @NotNull
    public static final AlAppCenterExceptionLogger INSTANCE = new AlAppCenterExceptionLogger();

    private AlAppCenterExceptionLogger() {
    }

    @JvmStatic
    public static final void writeEntry$Analytics_release(@NotNull IAlEntry event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        if (event instanceof IAlExceptionLogEntry) {
            INSTANCE.write((IAlExceptionLogEntry) event);
        } else if (event instanceof IAlExceptionEntry) {
            INSTANCE.write((IAlExceptionEntry) event);
        }
    }

    private final void write(IAlExceptionEntry entry) {
        String json;
        if (entry.getException() == null) {
            return;
        }
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), entry);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Log Level", entry.getLevel().toString())});
        for (Map.Entry<String, Serializable> entry2 : mapConsolidate.entrySet()) {
            String key = entry2.getKey();
            Serializable value = entry2.getValue();
            if (value instanceof String) {
                json = (String) value;
            } else {
                json = AlJsonKt.toJson(value);
            }
            mapMutableMapOf.put(key, json);
        }
        Throwable exception = entry.getException();
        Intrinsics.checkNotNull(exception);
        Crashes.trackError(exception, mapMutableMapOf, (Iterable) null);
    }

    private final void write(IAlExceptionLogEntry entry) {
        String json;
        if (entry.getException() == null) {
            return;
        }
        String str = entry.getCategory() + " - " + entry.getAction() + ": " + entry.getMessage();
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] args = entry.getArgs();
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str2;
        } catch (MissingFormatArgumentException e) {
            AlLog.e("Entry: `%s` contains missing arguments!! %s", str, e.getMessage());
        }
        Map<String, Serializable> mapConsolidate = AlPropertyKt.consolidate(AlLogging.getProperties(), entry);
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Log Level", entry.getLevel().toString()), TuplesKt.to("Description", str)});
        for (Map.Entry<String, Serializable> entry2 : mapConsolidate.entrySet()) {
            String key = entry2.getKey();
            Serializable value = entry2.getValue();
            if (value instanceof String) {
                json = (String) value;
            } else {
                json = AlJsonKt.toJson(value);
            }
            mapMutableMapOf.put(key, json);
        }
        Throwable exception = entry.getException();
        Intrinsics.checkNotNull(exception);
        Crashes.trackError(exception, mapMutableMapOf, (Iterable) null);
    }
}
