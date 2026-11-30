package com.disney.wdpro.mmdp.common.analytics;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/MmdpModificationSupportedOperation;", "", "analyticsName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsName", "()Ljava/lang/String;", "ADD_PASSES", "CHANGE_THEME", "plus", "other", "toString", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public enum MmdpModificationSupportedOperation {
    ADD_PASSES("AddPasses"),
    CHANGE_THEME("ChangeDesign");


    @NotNull
    public static final String ADDITION_SEPARATOR = ",";

    @NotNull
    private final String analyticsName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    MmdpModificationSupportedOperation(String str) {
        this.analyticsName = str;
    }

    @NotNull
    public static EnumEntries<MmdpModificationSupportedOperation> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    @NotNull
    public final String plus(@NotNull MmdpModificationSupportedOperation other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.analyticsName + "," + other.analyticsName;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return "," + this.analyticsName;
    }
}
