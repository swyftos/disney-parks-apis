package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnMore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "", AnalyticsConstants.EVENT_ID, "", "dockedFooter", "Lcom/go/disney/disneycruise/onboard/model/DockedFooter;", "pageContent", "Lcom/go/disney/disneycruise/onboard/model/PageContent;", "<init>", "(ILcom/go/disney/disneycruise/onboard/model/DockedFooter;Lcom/go/disney/disneycruise/onboard/model/PageContent;)V", "getId", "()I", "getDockedFooter", "()Lcom/go/disney/disneycruise/onboard/model/DockedFooter;", "getPageContent", "()Lcom/go/disney/disneycruise/onboard/model/PageContent;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LearnMore {
    private final DockedFooter dockedFooter;
    private final int id;
    private final PageContent pageContent;

    public static /* synthetic */ LearnMore copy$default(LearnMore learnMore, int i, DockedFooter dockedFooter, PageContent pageContent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = learnMore.id;
        }
        if ((i2 & 2) != 0) {
            dockedFooter = learnMore.dockedFooter;
        }
        if ((i2 & 4) != 0) {
            pageContent = learnMore.pageContent;
        }
        return learnMore.copy(i, dockedFooter, pageContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DockedFooter getDockedFooter() {
        return this.dockedFooter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PageContent getPageContent() {
        return this.pageContent;
    }

    public final LearnMore copy(int id, DockedFooter dockedFooter, PageContent pageContent) {
        return new LearnMore(id, dockedFooter, pageContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnMore)) {
            return false;
        }
        LearnMore learnMore = (LearnMore) other;
        return this.id == learnMore.id && Intrinsics.areEqual(this.dockedFooter, learnMore.dockedFooter) && Intrinsics.areEqual(this.pageContent, learnMore.pageContent);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        DockedFooter dockedFooter = this.dockedFooter;
        int iHashCode2 = (iHashCode + (dockedFooter == null ? 0 : dockedFooter.hashCode())) * 31;
        PageContent pageContent = this.pageContent;
        return iHashCode2 + (pageContent != null ? pageContent.hashCode() : 0);
    }

    public String toString() {
        return "LearnMore(id=" + this.id + ", dockedFooter=" + this.dockedFooter + ", pageContent=" + this.pageContent + ")";
    }

    public LearnMore(int i, DockedFooter dockedFooter, PageContent pageContent) {
        this.id = i;
        this.dockedFooter = dockedFooter;
        this.pageContent = pageContent;
    }

    public final int getId() {
        return this.id;
    }

    public final DockedFooter getDockedFooter() {
        return this.dockedFooter;
    }

    public final PageContent getPageContent() {
        return this.pageContent;
    }
}
