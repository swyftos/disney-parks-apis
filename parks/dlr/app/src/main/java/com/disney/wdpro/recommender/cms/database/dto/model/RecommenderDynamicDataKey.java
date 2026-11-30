package com.disney.wdpro.recommender.cms.database.dto.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderDynamicDataKey;", "", "<init>", "(Ljava/lang/String;I)V", "GENIE_PLUS_SALE_WINDOW_DATE_TIME", "RA_CARD_PARK_ID", "UNKNOWN", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum RecommenderDynamicDataKey {
    GENIE_PLUS_SALE_WINDOW_DATE_TIME,
    RA_CARD_PARK_ID,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<RecommenderDynamicDataKey> getEntries() {
        return $ENTRIES;
    }
}
