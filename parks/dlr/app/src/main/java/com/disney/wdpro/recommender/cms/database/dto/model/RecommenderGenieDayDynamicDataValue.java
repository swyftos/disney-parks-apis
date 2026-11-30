package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue;", "", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue$DynamicValueType;", "value", "", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue$DynamicValueType;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue$DynamicValueType;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "DynamicValueType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGenieDayDynamicDataValue {

    @NotNull
    private final DynamicValueType type;

    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue$DynamicValueType;", "", "<init>", "(Ljava/lang/String;I)V", "DATA", "DATE_TIME", "CLIENT", "UNKNOWN", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DynamicValueType {
        DATA,
        DATE_TIME,
        CLIENT,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DynamicValueType> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderGenieDayDynamicDataValue(@NotNull DynamicValueType dynamicValueType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dynamicValueType, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(str, "value");
        this.type = dynamicValueType;
        this.value = str;
    }

    public static /* synthetic */ RecommenderGenieDayDynamicDataValue copy$default(RecommenderGenieDayDynamicDataValue recommenderGenieDayDynamicDataValue, DynamicValueType dynamicValueType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            dynamicValueType = recommenderGenieDayDynamicDataValue.type;
        }
        if ((i & 2) != 0) {
            str = recommenderGenieDayDynamicDataValue.value;
        }
        return recommenderGenieDayDynamicDataValue.copy(dynamicValueType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicValueType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final RecommenderGenieDayDynamicDataValue copy(@NotNull DynamicValueType type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(value, "value");
        return new RecommenderGenieDayDynamicDataValue(type, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGenieDayDynamicDataValue)) {
            return false;
        }
        RecommenderGenieDayDynamicDataValue recommenderGenieDayDynamicDataValue = (RecommenderGenieDayDynamicDataValue) other;
        return this.type == recommenderGenieDayDynamicDataValue.type && Intrinsics.areEqual(this.value, recommenderGenieDayDynamicDataValue.value);
    }

    @NotNull
    public final DynamicValueType getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderGenieDayDynamicDataValue(type=" + this.type + ", value=" + this.value + ")";
    }
}
