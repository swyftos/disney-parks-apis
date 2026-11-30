package com.disney.wdpro.analytics.products;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductsCustomFormattingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b \u0010\u0012R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b!\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b#\u0010\u0012R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lcom/disney/wdpro/analytics/products/EVarAndEventMapsConfiguration;", "", "", "eVarPosition", "", "eVarType", "eVarDataSeparator", "eVarKeyValueSeparator", "eventPosition", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "eventDataSeparator", "eventKeyValueSeparator", "eventValueKey", "eventGroupingRange", "eventGroupingName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getEVarPosition", "Ljava/lang/String;", "getEVarType", "getEVarDataSeparator", "getEVarKeyValueSeparator", "getEventPosition", "getEventType", "getEventDataSeparator", "getEventKeyValueSeparator", "getEventValueKey", "getEventGroupingRange", "getEventGroupingName", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EVarAndEventMapsConfiguration {
    private final String eVarDataSeparator;
    private final String eVarKeyValueSeparator;
    private final int eVarPosition;
    private final String eVarType;
    private final String eventDataSeparator;
    private final String eventGroupingName;
    private final String eventGroupingRange;
    private final String eventKeyValueSeparator;
    private final int eventPosition;
    private final String eventType;
    private final String eventValueKey;

    public EVarAndEventMapsConfiguration() {
        this(0, null, null, null, 0, null, null, null, null, null, null, 2047, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EVarAndEventMapsConfiguration)) {
            return false;
        }
        EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration = (EVarAndEventMapsConfiguration) other;
        return this.eVarPosition == eVarAndEventMapsConfiguration.eVarPosition && Intrinsics.areEqual(this.eVarType, eVarAndEventMapsConfiguration.eVarType) && Intrinsics.areEqual(this.eVarDataSeparator, eVarAndEventMapsConfiguration.eVarDataSeparator) && Intrinsics.areEqual(this.eVarKeyValueSeparator, eVarAndEventMapsConfiguration.eVarKeyValueSeparator) && this.eventPosition == eVarAndEventMapsConfiguration.eventPosition && Intrinsics.areEqual(this.eventType, eVarAndEventMapsConfiguration.eventType) && Intrinsics.areEqual(this.eventDataSeparator, eVarAndEventMapsConfiguration.eventDataSeparator) && Intrinsics.areEqual(this.eventKeyValueSeparator, eVarAndEventMapsConfiguration.eventKeyValueSeparator) && Intrinsics.areEqual(this.eventValueKey, eVarAndEventMapsConfiguration.eventValueKey) && Intrinsics.areEqual(this.eventGroupingRange, eVarAndEventMapsConfiguration.eventGroupingRange) && Intrinsics.areEqual(this.eventGroupingName, eVarAndEventMapsConfiguration.eventGroupingName);
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.eVarPosition) * 31) + this.eVarType.hashCode()) * 31) + this.eVarDataSeparator.hashCode()) * 31) + this.eVarKeyValueSeparator.hashCode()) * 31) + Integer.hashCode(this.eventPosition)) * 31) + this.eventType.hashCode()) * 31) + this.eventDataSeparator.hashCode()) * 31) + this.eventKeyValueSeparator.hashCode()) * 31) + this.eventValueKey.hashCode()) * 31) + this.eventGroupingRange.hashCode()) * 31) + this.eventGroupingName.hashCode();
    }

    public String toString() {
        return "EVarAndEventMapsConfiguration(eVarPosition=" + this.eVarPosition + ", eVarType=" + this.eVarType + ", eVarDataSeparator=" + this.eVarDataSeparator + ", eVarKeyValueSeparator=" + this.eVarKeyValueSeparator + ", eventPosition=" + this.eventPosition + ", eventType=" + this.eventType + ", eventDataSeparator=" + this.eventDataSeparator + ", eventKeyValueSeparator=" + this.eventKeyValueSeparator + ", eventValueKey=" + this.eventValueKey + ", eventGroupingRange=" + this.eventGroupingRange + ", eventGroupingName=" + this.eventGroupingName + ")";
    }

    public EVarAndEventMapsConfiguration(int i, String eVarType, String eVarDataSeparator, String eVarKeyValueSeparator, int i2, String eventType, String eventDataSeparator, String eventKeyValueSeparator, String eventValueKey, String eventGroupingRange, String eventGroupingName) {
        Intrinsics.checkNotNullParameter(eVarType, "eVarType");
        Intrinsics.checkNotNullParameter(eVarDataSeparator, "eVarDataSeparator");
        Intrinsics.checkNotNullParameter(eVarKeyValueSeparator, "eVarKeyValueSeparator");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventDataSeparator, "eventDataSeparator");
        Intrinsics.checkNotNullParameter(eventKeyValueSeparator, "eventKeyValueSeparator");
        Intrinsics.checkNotNullParameter(eventValueKey, "eventValueKey");
        Intrinsics.checkNotNullParameter(eventGroupingRange, "eventGroupingRange");
        Intrinsics.checkNotNullParameter(eventGroupingName, "eventGroupingName");
        this.eVarPosition = i;
        this.eVarType = eVarType;
        this.eVarDataSeparator = eVarDataSeparator;
        this.eVarKeyValueSeparator = eVarKeyValueSeparator;
        this.eventPosition = i2;
        this.eventType = eventType;
        this.eventDataSeparator = eventDataSeparator;
        this.eventKeyValueSeparator = eventKeyValueSeparator;
        this.eventValueKey = eventValueKey;
        this.eventGroupingRange = eventGroupingRange;
        this.eventGroupingName = eventGroupingName;
    }

    public /* synthetic */ EVarAndEventMapsConfiguration(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, (i3 & 128) != 0 ? "" : str6, (i3 & 256) != 0 ? "" : str7, (i3 & 512) != 0 ? "" : str8, (i3 & 1024) != 0 ? "" : str9);
    }

    public final int getEVarPosition() {
        return this.eVarPosition;
    }

    public final String getEVarDataSeparator() {
        return this.eVarDataSeparator;
    }

    public final String getEVarKeyValueSeparator() {
        return this.eVarKeyValueSeparator;
    }

    public final int getEventPosition() {
        return this.eventPosition;
    }

    public final String getEventDataSeparator() {
        return this.eventDataSeparator;
    }

    public final String getEventKeyValueSeparator() {
        return this.eventKeyValueSeparator;
    }

    public final String getEventGroupingName() {
        return this.eventGroupingName;
    }
}
