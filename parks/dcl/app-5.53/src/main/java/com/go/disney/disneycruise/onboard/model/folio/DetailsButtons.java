package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentCTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailsButtons.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/DetailsButtons;", "", "ctaAddTipButton", "Lcom/go/disney/disneycruise/common/model/ContentCTA;", "ctaAdjustTipButton", "ctaConfirmButton", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;Lcom/go/disney/disneycruise/common/model/ContentCTA;Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getCtaAddTipButton", "()Lcom/go/disney/disneycruise/common/model/ContentCTA;", "setCtaAddTipButton", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getCtaAdjustTipButton", "setCtaAdjustTipButton", "getCtaConfirmButton", "setCtaConfirmButton", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DetailsButtons {
    private ContentCTA ctaAddTipButton;
    private ContentCTA ctaAdjustTipButton;
    private ContentCTA ctaConfirmButton;

    public DetailsButtons() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DetailsButtons copy$default(DetailsButtons detailsButtons, ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3, int i, Object obj) {
        if ((i & 1) != 0) {
            contentCTA = detailsButtons.ctaAddTipButton;
        }
        if ((i & 2) != 0) {
            contentCTA2 = detailsButtons.ctaAdjustTipButton;
        }
        if ((i & 4) != 0) {
            contentCTA3 = detailsButtons.ctaConfirmButton;
        }
        return detailsButtons.copy(contentCTA, contentCTA2, contentCTA3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentCTA getCtaAddTipButton() {
        return this.ctaAddTipButton;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentCTA getCtaAdjustTipButton() {
        return this.ctaAdjustTipButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentCTA getCtaConfirmButton() {
        return this.ctaConfirmButton;
    }

    public final DetailsButtons copy(ContentCTA ctaAddTipButton, ContentCTA ctaAdjustTipButton, ContentCTA ctaConfirmButton) {
        return new DetailsButtons(ctaAddTipButton, ctaAdjustTipButton, ctaConfirmButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsButtons)) {
            return false;
        }
        DetailsButtons detailsButtons = (DetailsButtons) other;
        return Intrinsics.areEqual(this.ctaAddTipButton, detailsButtons.ctaAddTipButton) && Intrinsics.areEqual(this.ctaAdjustTipButton, detailsButtons.ctaAdjustTipButton) && Intrinsics.areEqual(this.ctaConfirmButton, detailsButtons.ctaConfirmButton);
    }

    public int hashCode() {
        ContentCTA contentCTA = this.ctaAddTipButton;
        int iHashCode = (contentCTA == null ? 0 : contentCTA.hashCode()) * 31;
        ContentCTA contentCTA2 = this.ctaAdjustTipButton;
        int iHashCode2 = (iHashCode + (contentCTA2 == null ? 0 : contentCTA2.hashCode())) * 31;
        ContentCTA contentCTA3 = this.ctaConfirmButton;
        return iHashCode2 + (contentCTA3 != null ? contentCTA3.hashCode() : 0);
    }

    public String toString() {
        return "DetailsButtons(ctaAddTipButton=" + this.ctaAddTipButton + ", ctaAdjustTipButton=" + this.ctaAdjustTipButton + ", ctaConfirmButton=" + this.ctaConfirmButton + ")";
    }

    public DetailsButtons(ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3) {
        this.ctaAddTipButton = contentCTA;
        this.ctaAdjustTipButton = contentCTA2;
        this.ctaConfirmButton = contentCTA3;
    }

    public /* synthetic */ DetailsButtons(ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCTA, (i & 2) != 0 ? null : contentCTA2, (i & 4) != 0 ? null : contentCTA3);
    }

    public final ContentCTA getCtaAddTipButton() {
        return this.ctaAddTipButton;
    }

    public final void setCtaAddTipButton(ContentCTA contentCTA) {
        this.ctaAddTipButton = contentCTA;
    }

    public final ContentCTA getCtaAdjustTipButton() {
        return this.ctaAdjustTipButton;
    }

    public final void setCtaAdjustTipButton(ContentCTA contentCTA) {
        this.ctaAdjustTipButton = contentCTA;
    }

    public final ContentCTA getCtaConfirmButton() {
        return this.ctaConfirmButton;
    }

    public final void setCtaConfirmButton(ContentCTA contentCTA) {
        this.ctaConfirmButton = contentCTA;
    }
}
