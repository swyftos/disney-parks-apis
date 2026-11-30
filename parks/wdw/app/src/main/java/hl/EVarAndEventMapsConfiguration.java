package hl;

import androidx.security.crypto.MasterKey;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: hl.b, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b \u0010\u0012R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b!\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b#\u0010\u0012R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lhl/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "eVarPosition", ResidentOffersDataFactory.EMPTY_STRING, "eVarType", "eVarDataSeparator", "eVarKeyValueSeparator", "eventPosition", f.KEY_TRACK_EVENT_TYPE, "eventDataSeparator", "eventKeyValueSeparator", "eventValueKey", "eventGroupingRange", "eventGroupingName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "I", "c", "Ljava/lang/String;", "getEVarType", "a", "b", "g", "getEventType", "d", "f", "getEventValueKey", "getEventGroupingRange", "e", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EVarAndEventMapsConfiguration {

    @NotNull
    private final String eVarDataSeparator;

    @NotNull
    private final String eVarKeyValueSeparator;
    private final int eVarPosition;

    @NotNull
    private final String eVarType;

    @NotNull
    private final String eventDataSeparator;

    @NotNull
    private final String eventGroupingName;

    @NotNull
    private final String eventGroupingRange;

    @NotNull
    private final String eventKeyValueSeparator;
    private final int eventPosition;

    @NotNull
    private final String eventType;

    @NotNull
    private final String eventValueKey;

    public EVarAndEventMapsConfiguration(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "eVarType");
        Intrinsics.checkNotNullParameter(str2, "eVarDataSeparator");
        Intrinsics.checkNotNullParameter(str3, "eVarKeyValueSeparator");
        Intrinsics.checkNotNullParameter(str4, f.KEY_TRACK_EVENT_TYPE);
        Intrinsics.checkNotNullParameter(str5, "eventDataSeparator");
        Intrinsics.checkNotNullParameter(str6, "eventKeyValueSeparator");
        Intrinsics.checkNotNullParameter(str7, "eventValueKey");
        Intrinsics.checkNotNullParameter(str8, "eventGroupingRange");
        Intrinsics.checkNotNullParameter(str9, "eventGroupingName");
        this.eVarPosition = i;
        this.eVarType = str;
        this.eVarDataSeparator = str2;
        this.eVarKeyValueSeparator = str3;
        this.eventPosition = i2;
        this.eventType = str4;
        this.eventDataSeparator = str5;
        this.eventKeyValueSeparator = str6;
        this.eventValueKey = str7;
        this.eventGroupingRange = str8;
        this.eventGroupingName = str9;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEVarDataSeparator() {
        return this.eVarDataSeparator;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEVarKeyValueSeparator() {
        return this.eVarKeyValueSeparator;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getEVarPosition() {
        return this.eVarPosition;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEventDataSeparator() {
        return this.eventDataSeparator;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEventGroupingName() {
        return this.eventGroupingName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EVarAndEventMapsConfiguration)) {
            return false;
        }
        EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration = (EVarAndEventMapsConfiguration) other;
        return this.eVarPosition == eVarAndEventMapsConfiguration.eVarPosition && Intrinsics.areEqual(this.eVarType, eVarAndEventMapsConfiguration.eVarType) && Intrinsics.areEqual(this.eVarDataSeparator, eVarAndEventMapsConfiguration.eVarDataSeparator) && Intrinsics.areEqual(this.eVarKeyValueSeparator, eVarAndEventMapsConfiguration.eVarKeyValueSeparator) && this.eventPosition == eVarAndEventMapsConfiguration.eventPosition && Intrinsics.areEqual(this.eventType, eVarAndEventMapsConfiguration.eventType) && Intrinsics.areEqual(this.eventDataSeparator, eVarAndEventMapsConfiguration.eventDataSeparator) && Intrinsics.areEqual(this.eventKeyValueSeparator, eVarAndEventMapsConfiguration.eventKeyValueSeparator) && Intrinsics.areEqual(this.eventValueKey, eVarAndEventMapsConfiguration.eventValueKey) && Intrinsics.areEqual(this.eventGroupingRange, eVarAndEventMapsConfiguration.eventGroupingRange) && Intrinsics.areEqual(this.eventGroupingName, eVarAndEventMapsConfiguration.eventGroupingName);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEventKeyValueSeparator() {
        return this.eventKeyValueSeparator;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getEventPosition() {
        return this.eventPosition;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.eVarPosition) * 31) + this.eVarType.hashCode()) * 31) + this.eVarDataSeparator.hashCode()) * 31) + this.eVarKeyValueSeparator.hashCode()) * 31) + Integer.hashCode(this.eventPosition)) * 31) + this.eventType.hashCode()) * 31) + this.eventDataSeparator.hashCode()) * 31) + this.eventKeyValueSeparator.hashCode()) * 31) + this.eventValueKey.hashCode()) * 31) + this.eventGroupingRange.hashCode()) * 31) + this.eventGroupingName.hashCode();
    }

    @NotNull
    public String toString() {
        return "EVarAndEventMapsConfiguration(eVarPosition=" + this.eVarPosition + ", eVarType=" + this.eVarType + ", eVarDataSeparator=" + this.eVarDataSeparator + ", eVarKeyValueSeparator=" + this.eVarKeyValueSeparator + ", eventPosition=" + this.eventPosition + ", eventType=" + this.eventType + ", eventDataSeparator=" + this.eventDataSeparator + ", eventKeyValueSeparator=" + this.eventKeyValueSeparator + ", eventValueKey=" + this.eventValueKey + ", eventGroupingRange=" + this.eventGroupingRange + ", eventGroupingName=" + this.eventGroupingName + ")";
    }

    public /* synthetic */ EVarAndEventMapsConfiguration(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i3 & 4) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str2, (i3 & 8) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str3, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str4, (i3 & 64) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str5, (i3 & 128) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str6, (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str7, (i3 & 512) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str8, (i3 & 1024) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str9);
    }
}
