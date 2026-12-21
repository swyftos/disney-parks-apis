package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPayment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/data/model/DepositPayment;", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/go/disney/disneycruise/onboard/content/data/model/FutureCruiseSection;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "setSections", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPayment {
    private List<FutureCruiseSection> sections;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DepositPayment copy$default(DepositPayment depositPayment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = depositPayment.sections;
        }
        return depositPayment.copy(list);
    }

    public final List<FutureCruiseSection> component1() {
        return this.sections;
    }

    public final DepositPayment copy(List<FutureCruiseSection> sections) {
        Intrinsics.checkNotNullParameter(sections, OnBoardMetricsAnalyticsConstants.SECTIONS);
        return new DepositPayment(sections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DepositPayment) && Intrinsics.areEqual(this.sections, ((DepositPayment) other).sections);
    }

    public int hashCode() {
        return this.sections.hashCode();
    }

    public String toString() {
        return "DepositPayment(sections=" + this.sections + ")";
    }

    public DepositPayment(List<FutureCruiseSection> list) {
        Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
        this.sections = list;
    }

    public final List<FutureCruiseSection> getSections() {
        return this.sections;
    }

    public final void setSections(List<FutureCruiseSection> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sections = list;
    }
}
