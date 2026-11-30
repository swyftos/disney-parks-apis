package com.disney.wdpro.recommender.core.manager.dashboard;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "showcaseLarge", "multilineInformation", "multilineInformationVariant1", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DashboardRecommenderVirtualQueueTemplateId {
    showcaseLarge("com.disney.dashboard.template.showcase_large"),
    multilineInformation("com.disney.dashboard.template.multi_line_information"),
    multilineInformationVariant1("com.disney.dashboard.template.multi_line_information_variant1");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String value;

    DashboardRecommenderVirtualQueueTemplateId(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<DashboardRecommenderVirtualQueueTemplateId> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
