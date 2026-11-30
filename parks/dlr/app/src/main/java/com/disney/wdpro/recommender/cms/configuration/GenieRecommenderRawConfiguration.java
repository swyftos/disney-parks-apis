package com.disney.wdpro.recommender.cms.configuration;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderRawConfiguration;", "", "enabledActivityTypes", "", "", "enabledGeniePlusReminderTypes", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getEnabledActivityTypes", "()Ljava/util/List;", "getEnabledGeniePlusReminderTypes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GenieRecommenderRawConfiguration {

    @Nullable
    private final List<String> enabledActivityTypes;

    @Nullable
    private final List<String> enabledGeniePlusReminderTypes;

    public GenieRecommenderRawConfiguration(@Nullable List<String> list, @Nullable List<String> list2) {
        this.enabledActivityTypes = list;
        this.enabledGeniePlusReminderTypes = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenieRecommenderRawConfiguration copy$default(GenieRecommenderRawConfiguration genieRecommenderRawConfiguration, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = genieRecommenderRawConfiguration.enabledActivityTypes;
        }
        if ((i & 2) != 0) {
            list2 = genieRecommenderRawConfiguration.enabledGeniePlusReminderTypes;
        }
        return genieRecommenderRawConfiguration.copy(list, list2);
    }

    @Nullable
    public final List<String> component1() {
        return this.enabledActivityTypes;
    }

    @Nullable
    public final List<String> component2() {
        return this.enabledGeniePlusReminderTypes;
    }

    @NotNull
    public final GenieRecommenderRawConfiguration copy(@Nullable List<String> enabledActivityTypes, @Nullable List<String> enabledGeniePlusReminderTypes) {
        return new GenieRecommenderRawConfiguration(enabledActivityTypes, enabledGeniePlusReminderTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenieRecommenderRawConfiguration)) {
            return false;
        }
        GenieRecommenderRawConfiguration genieRecommenderRawConfiguration = (GenieRecommenderRawConfiguration) other;
        return Intrinsics.areEqual(this.enabledActivityTypes, genieRecommenderRawConfiguration.enabledActivityTypes) && Intrinsics.areEqual(this.enabledGeniePlusReminderTypes, genieRecommenderRawConfiguration.enabledGeniePlusReminderTypes);
    }

    @Nullable
    public final List<String> getEnabledActivityTypes() {
        return this.enabledActivityTypes;
    }

    @Nullable
    public final List<String> getEnabledGeniePlusReminderTypes() {
        return this.enabledGeniePlusReminderTypes;
    }

    public int hashCode() {
        List<String> list = this.enabledActivityTypes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.enabledGeniePlusReminderTypes;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GenieRecommenderRawConfiguration(enabledActivityTypes=" + this.enabledActivityTypes + ", enabledGeniePlusReminderTypes=" + this.enabledGeniePlusReminderTypes + ")";
    }
}
