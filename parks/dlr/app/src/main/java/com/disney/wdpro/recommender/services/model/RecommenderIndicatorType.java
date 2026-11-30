package com.disney.wdpro.recommender.services.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ACCESSIBILITY", "DFM", "FNF", "FNF_DISABLED", "FNF_PARK", "NOT_ALL_EXPERIENCES", "NOT_AVAILABLE", "PRICE", "TIPS", "WHY_THIS", "RESORT_CHECK_IN", "GENIE_PLUS", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum RecommenderIndicatorType {
    ACCESSIBILITY("ACCESSIBILITY"),
    DFM("DFM"),
    FNF("FNF"),
    FNF_DISABLED("FNF_DISABLED"),
    FNF_PARK("FNF_PARK"),
    NOT_ALL_EXPERIENCES("NOT_ALL_EXPERIENCES"),
    NOT_AVAILABLE("NOT_AVAILABLE"),
    PRICE("PRICE"),
    TIPS("TIPS"),
    WHY_THIS("WHY_THIS"),
    RESORT_CHECK_IN("RESORT_CHECK_IN"),
    GENIE_PLUS("GENIE_PLUS");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String value;

    RecommenderIndicatorType(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<RecommenderIndicatorType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
