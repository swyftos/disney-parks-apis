package hl;

import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: hl.a, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lhl/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "position", ResidentOffersDataFactory.EMPTY_STRING, "type", "dataSeparator", "keyValueSeparator", "valueKey", "eventGroupingRange", "eventGroupingName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "I", "e", "Ljava/lang/String;", "f", "a", "d", "g", "c", "b", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicDataConfiguration {

    @NotNull
    private final String dataSeparator;

    @Nullable
    private final String eventGroupingName;

    @Nullable
    private final String eventGroupingRange;

    @NotNull
    private final String keyValueSeparator;
    private final int position;

    @NotNull
    private final String type;

    @Nullable
    private final String valueKey;

    public DynamicDataConfiguration() {
        this(0, null, null, null, null, null, null, SignalFilter.MAX_RSSI, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDataSeparator() {
        return this.dataSeparator;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEventGroupingName() {
        return this.eventGroupingName;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEventGroupingRange() {
        return this.eventGroupingRange;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getKeyValueSeparator() {
        return this.keyValueSeparator;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicDataConfiguration)) {
            return false;
        }
        DynamicDataConfiguration dynamicDataConfiguration = (DynamicDataConfiguration) other;
        return this.position == dynamicDataConfiguration.position && Intrinsics.areEqual(this.type, dynamicDataConfiguration.type) && Intrinsics.areEqual(this.dataSeparator, dynamicDataConfiguration.dataSeparator) && Intrinsics.areEqual(this.keyValueSeparator, dynamicDataConfiguration.keyValueSeparator) && Intrinsics.areEqual(this.valueKey, dynamicDataConfiguration.valueKey) && Intrinsics.areEqual(this.eventGroupingRange, dynamicDataConfiguration.eventGroupingRange) && Intrinsics.areEqual(this.eventGroupingName, dynamicDataConfiguration.eventGroupingName);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getValueKey() {
        return this.valueKey;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.position) * 31) + this.type.hashCode()) * 31) + this.dataSeparator.hashCode()) * 31) + this.keyValueSeparator.hashCode()) * 31;
        String str = this.valueKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eventGroupingRange;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventGroupingName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicDataConfiguration(position=" + this.position + ", type=" + this.type + ", dataSeparator=" + this.dataSeparator + ", keyValueSeparator=" + this.keyValueSeparator + ", valueKey=" + this.valueKey + ", eventGroupingRange=" + this.eventGroupingRange + ", eventGroupingName=" + this.eventGroupingName + ")";
    }

    public DynamicDataConfiguration(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "dataSeparator");
        Intrinsics.checkNotNullParameter(str3, "keyValueSeparator");
        this.position = i;
        this.type = str;
        this.dataSeparator = str2;
        this.keyValueSeparator = str3;
        this.valueKey = str4;
        this.eventGroupingRange = str5;
        this.eventGroupingName = str6;
    }

    public /* synthetic */ DynamicDataConfiguration(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i2 & 4) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str2, (i2 & 8) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str3, (i2 & 16) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str4, (i2 & 32) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str5, (i2 & 64) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str6);
    }
}
