package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "", "defaultValue", "", "values", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig$MaxRACardDisplayImpressionsValues;", "<init>", "(ILjava/util/List;)V", "getDefaultValue", "()I", "getValues", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "MaxRACardDisplayImpressionsValues", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderMaxRACardDisplayImpressionsConfig {
    private final int defaultValue;

    @NotNull
    private final List<MaxRACardDisplayImpressionsValues> values;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig$MaxRACardDisplayImpressionsValues;", "", RecommenderThemerConstants.TYPE, "", "onboardingActivityType", "maxImpressions", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getType", "()Ljava/lang/String;", "getOnboardingActivityType", "getMaxImpressions", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MaxRACardDisplayImpressionsValues {
        private final int maxImpressions;

        @Nullable
        private final String onboardingActivityType;

        @Nullable
        private final String type;

        public MaxRACardDisplayImpressionsValues() {
            this(null, null, 0, 7, null);
        }

        public static /* synthetic */ MaxRACardDisplayImpressionsValues copy$default(MaxRACardDisplayImpressionsValues maxRACardDisplayImpressionsValues, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = maxRACardDisplayImpressionsValues.type;
            }
            if ((i2 & 2) != 0) {
                str2 = maxRACardDisplayImpressionsValues.onboardingActivityType;
            }
            if ((i2 & 4) != 0) {
                i = maxRACardDisplayImpressionsValues.maxImpressions;
            }
            return maxRACardDisplayImpressionsValues.copy(str, str2, i);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOnboardingActivityType() {
            return this.onboardingActivityType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMaxImpressions() {
            return this.maxImpressions;
        }

        @NotNull
        public final MaxRACardDisplayImpressionsValues copy(@Nullable String type, @Nullable String onboardingActivityType, int maxImpressions) {
            return new MaxRACardDisplayImpressionsValues(type, onboardingActivityType, maxImpressions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaxRACardDisplayImpressionsValues)) {
                return false;
            }
            MaxRACardDisplayImpressionsValues maxRACardDisplayImpressionsValues = (MaxRACardDisplayImpressionsValues) other;
            return Intrinsics.areEqual(this.type, maxRACardDisplayImpressionsValues.type) && Intrinsics.areEqual(this.onboardingActivityType, maxRACardDisplayImpressionsValues.onboardingActivityType) && this.maxImpressions == maxRACardDisplayImpressionsValues.maxImpressions;
        }

        public final int getMaxImpressions() {
            return this.maxImpressions;
        }

        @Nullable
        public final String getOnboardingActivityType() {
            return this.onboardingActivityType;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.onboardingActivityType;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.maxImpressions);
        }

        @NotNull
        public String toString() {
            return "MaxRACardDisplayImpressionsValues(type=" + this.type + ", onboardingActivityType=" + this.onboardingActivityType + ", maxImpressions=" + this.maxImpressions + ")";
        }

        public MaxRACardDisplayImpressionsValues(@Nullable String str, @Nullable String str2, int i) {
            this.type = str;
            this.onboardingActivityType = str2;
            this.maxImpressions = i;
        }

        public /* synthetic */ MaxRACardDisplayImpressionsValues(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RecommenderMaxRACardDisplayImpressionsConfig() {
        List list = null;
        this(0, list, 3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderMaxRACardDisplayImpressionsConfig copy$default(RecommenderMaxRACardDisplayImpressionsConfig recommenderMaxRACardDisplayImpressionsConfig, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recommenderMaxRACardDisplayImpressionsConfig.defaultValue;
        }
        if ((i2 & 2) != 0) {
            list = recommenderMaxRACardDisplayImpressionsConfig.values;
        }
        return recommenderMaxRACardDisplayImpressionsConfig.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final List<MaxRACardDisplayImpressionsValues> component2() {
        return this.values;
    }

    @NotNull
    public final RecommenderMaxRACardDisplayImpressionsConfig copy(int defaultValue, @NotNull List<MaxRACardDisplayImpressionsValues> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return new RecommenderMaxRACardDisplayImpressionsConfig(defaultValue, values);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderMaxRACardDisplayImpressionsConfig)) {
            return false;
        }
        RecommenderMaxRACardDisplayImpressionsConfig recommenderMaxRACardDisplayImpressionsConfig = (RecommenderMaxRACardDisplayImpressionsConfig) other;
        return this.defaultValue == recommenderMaxRACardDisplayImpressionsConfig.defaultValue && Intrinsics.areEqual(this.values, recommenderMaxRACardDisplayImpressionsConfig.values);
    }

    public final int getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final List<MaxRACardDisplayImpressionsValues> getValues() {
        return this.values;
    }

    public int hashCode() {
        return (Integer.hashCode(this.defaultValue) * 31) + this.values.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderMaxRACardDisplayImpressionsConfig(defaultValue=" + this.defaultValue + ", values=" + this.values + ")";
    }

    public RecommenderMaxRACardDisplayImpressionsConfig(int i, @NotNull List<MaxRACardDisplayImpressionsValues> list) {
        Intrinsics.checkNotNullParameter(list, "values");
        this.defaultValue = i;
        this.values = list;
    }

    public /* synthetic */ RecommenderMaxRACardDisplayImpressionsConfig(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
