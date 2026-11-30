package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/RecordDiagnosticLogData;", "", "logEventName", "", "logData", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getLogEventName", "()Ljava/lang/String;", "getLogData", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RecordDiagnosticLogData {
    private final Map<String, Object> logData;
    private final String logEventName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecordDiagnosticLogData copy$default(RecordDiagnosticLogData recordDiagnosticLogData, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recordDiagnosticLogData.logEventName;
        }
        if ((i & 2) != 0) {
            map = recordDiagnosticLogData.logData;
        }
        return recordDiagnosticLogData.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogEventName() {
        return this.logEventName;
    }

    public final Map<String, Object> component2() {
        return this.logData;
    }

    public final RecordDiagnosticLogData copy(String logEventName, Map<String, ? extends Object> logData) {
        Intrinsics.checkNotNullParameter(logEventName, "logEventName");
        Intrinsics.checkNotNullParameter(logData, "logData");
        return new RecordDiagnosticLogData(logEventName, logData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordDiagnosticLogData)) {
            return false;
        }
        RecordDiagnosticLogData recordDiagnosticLogData = (RecordDiagnosticLogData) other;
        return Intrinsics.areEqual(this.logEventName, recordDiagnosticLogData.logEventName) && Intrinsics.areEqual(this.logData, recordDiagnosticLogData.logData);
    }

    public int hashCode() {
        return (this.logEventName.hashCode() * 31) + this.logData.hashCode();
    }

    public String toString() {
        return "RecordDiagnosticLogData(logEventName=" + this.logEventName + ", logData=" + this.logData + ")";
    }

    public RecordDiagnosticLogData(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "logEventName");
        Intrinsics.checkNotNullParameter(map, "logData");
        this.logEventName = str;
        this.logData = map;
    }

    public final String getLogEventName() {
        return this.logEventName;
    }

    public final Map<String, Object> getLogData() {
        return this.logData;
    }
}
