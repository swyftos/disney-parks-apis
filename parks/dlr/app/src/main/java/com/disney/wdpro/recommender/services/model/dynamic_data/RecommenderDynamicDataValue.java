package com.disney.wdpro.recommender.services.model.dynamic_data;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue;", "", "type", "Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue$DynamicValueType;", ServicesConstants.VALUE, "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue$DynamicValueType;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue$DynamicValueType;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "DynamicValueType", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderDynamicDataValue {

    @NotNull
    private final DynamicValueType type;

    @Nullable
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue$DynamicValueType;", "", "<init>", "(Ljava/lang/String;I)V", "DATA", "DATE_TIME", "CLIENT", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum DynamicValueType {
        DATA,
        DATE_TIME,
        CLIENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DynamicValueType> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderDynamicDataValue(@NotNull DynamicValueType dynamicValueType, @Nullable String str) {
        Intrinsics.checkNotNullParameter(dynamicValueType, "type");
        this.type = dynamicValueType;
        this.value = str;
    }

    public static /* synthetic */ RecommenderDynamicDataValue copy$default(RecommenderDynamicDataValue recommenderDynamicDataValue, DynamicValueType dynamicValueType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            dynamicValueType = recommenderDynamicDataValue.type;
        }
        if ((i & 2) != 0) {
            str = recommenderDynamicDataValue.value;
        }
        return recommenderDynamicDataValue.copy(dynamicValueType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicValueType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final RecommenderDynamicDataValue copy(@NotNull DynamicValueType type, @Nullable String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new RecommenderDynamicDataValue(type, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderDynamicDataValue)) {
            return false;
        }
        RecommenderDynamicDataValue recommenderDynamicDataValue = (RecommenderDynamicDataValue) other;
        return this.type == recommenderDynamicDataValue.type && Intrinsics.areEqual(this.value, recommenderDynamicDataValue.value);
    }

    @NotNull
    public final DynamicValueType getType() {
        return this.type;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommenderDynamicDataValue(type=" + this.type + ", value=" + this.value + ")";
    }
}
