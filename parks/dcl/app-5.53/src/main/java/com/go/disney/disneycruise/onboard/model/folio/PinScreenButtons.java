package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentCTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinScreenButtons.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenButtons;", "", "ctaHelpButton", "Lcom/go/disney/disneycruise/common/model/ContentCTA;", "ctaCancelButton", "ctaConfirmButton", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;Lcom/go/disney/disneycruise/common/model/ContentCTA;Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getCtaHelpButton", "()Lcom/go/disney/disneycruise/common/model/ContentCTA;", "setCtaHelpButton", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getCtaCancelButton", "setCtaCancelButton", "getCtaConfirmButton", "setCtaConfirmButton", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PinScreenButtons {
    private ContentCTA ctaCancelButton;
    private ContentCTA ctaConfirmButton;
    private ContentCTA ctaHelpButton;

    public PinScreenButtons() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PinScreenButtons copy$default(PinScreenButtons pinScreenButtons, ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3, int i, Object obj) {
        if ((i & 1) != 0) {
            contentCTA = pinScreenButtons.ctaHelpButton;
        }
        if ((i & 2) != 0) {
            contentCTA2 = pinScreenButtons.ctaCancelButton;
        }
        if ((i & 4) != 0) {
            contentCTA3 = pinScreenButtons.ctaConfirmButton;
        }
        return pinScreenButtons.copy(contentCTA, contentCTA2, contentCTA3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentCTA getCtaHelpButton() {
        return this.ctaHelpButton;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentCTA getCtaCancelButton() {
        return this.ctaCancelButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentCTA getCtaConfirmButton() {
        return this.ctaConfirmButton;
    }

    public final PinScreenButtons copy(ContentCTA ctaHelpButton, ContentCTA ctaCancelButton, ContentCTA ctaConfirmButton) {
        return new PinScreenButtons(ctaHelpButton, ctaCancelButton, ctaConfirmButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinScreenButtons)) {
            return false;
        }
        PinScreenButtons pinScreenButtons = (PinScreenButtons) other;
        return Intrinsics.areEqual(this.ctaHelpButton, pinScreenButtons.ctaHelpButton) && Intrinsics.areEqual(this.ctaCancelButton, pinScreenButtons.ctaCancelButton) && Intrinsics.areEqual(this.ctaConfirmButton, pinScreenButtons.ctaConfirmButton);
    }

    public int hashCode() {
        ContentCTA contentCTA = this.ctaHelpButton;
        int iHashCode = (contentCTA == null ? 0 : contentCTA.hashCode()) * 31;
        ContentCTA contentCTA2 = this.ctaCancelButton;
        int iHashCode2 = (iHashCode + (contentCTA2 == null ? 0 : contentCTA2.hashCode())) * 31;
        ContentCTA contentCTA3 = this.ctaConfirmButton;
        return iHashCode2 + (contentCTA3 != null ? contentCTA3.hashCode() : 0);
    }

    public String toString() {
        return "PinScreenButtons(ctaHelpButton=" + this.ctaHelpButton + ", ctaCancelButton=" + this.ctaCancelButton + ", ctaConfirmButton=" + this.ctaConfirmButton + ")";
    }

    public PinScreenButtons(ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3) {
        this.ctaHelpButton = contentCTA;
        this.ctaCancelButton = contentCTA2;
        this.ctaConfirmButton = contentCTA3;
    }

    public /* synthetic */ PinScreenButtons(ContentCTA contentCTA, ContentCTA contentCTA2, ContentCTA contentCTA3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCTA, (i & 2) != 0 ? null : contentCTA2, (i & 4) != 0 ? null : contentCTA3);
    }

    public final ContentCTA getCtaHelpButton() {
        return this.ctaHelpButton;
    }

    public final void setCtaHelpButton(ContentCTA contentCTA) {
        this.ctaHelpButton = contentCTA;
    }

    public final ContentCTA getCtaCancelButton() {
        return this.ctaCancelButton;
    }

    public final void setCtaCancelButton(ContentCTA contentCTA) {
        this.ctaCancelButton = contentCTA;
    }

    public final ContentCTA getCtaConfirmButton() {
        return this.ctaConfirmButton;
    }

    public final void setCtaConfirmButton(ContentCTA contentCTA) {
        this.ctaConfirmButton = contentCTA;
    }
}
