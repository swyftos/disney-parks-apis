package com.amplitude.core.utilities;

import com.amplitude.android.migration.DatabaseConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005J\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amplitude/core/utilities/Diagnostics;", "", "()V", "errorLogs", "", "", "malformedEvents", "", "addErrorLog", "", "log", "addMalformedEvent", DatabaseConstants.EVENT_FIELD, "extractDiagnostics", "hasDiagnostics", "", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Diagnostics {
    private Set errorLogs;
    private List malformedEvents;

    public Diagnostics() {
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(mutableSetOf())");
        this.errorLogs = setSynchronizedSet;
    }

    public final void addMalformedEvent(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        if (this.malformedEvents == null) {
            this.malformedEvents = Collections.synchronizedList(new ArrayList());
        }
        List list = this.malformedEvents;
        if (list != null) {
            list.add(event);
        }
    }

    public final void addErrorLog(@NotNull String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.errorLogs.add(log);
        while (this.errorLogs.size() > 10) {
            Set set = this.errorLogs;
            set.remove(CollectionsKt.first(set));
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[ORIG_RETURN, RETURN] */
    public final boolean hasDiagnostics() {
        List list = this.malformedEvents;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.isEmpty()) {
                if (!this.errorLogs.isEmpty()) {
                    return false;
                }
            }
        } else if (!this.errorLogs.isEmpty()) {
            return false;
        }
        return true;
    }

    @Nullable
    public final String extractDiagnostics() {
        if (!hasDiagnostics()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = this.malformedEvents;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List list2 = this.malformedEvents;
                Intrinsics.checkNotNull(list2);
                linkedHashMap.put("malformed_events", list2);
            }
        }
        if (!this.errorLogs.isEmpty()) {
            linkedHashMap.put("error_logs", CollectionsKt.toList(this.errorLogs));
        }
        String strValueOf = String.valueOf(JSONKt.toJSONObject(linkedHashMap));
        List list3 = this.malformedEvents;
        if (list3 != null) {
            list3.clear();
        }
        this.errorLogs.clear();
        return strValueOf;
    }
}
