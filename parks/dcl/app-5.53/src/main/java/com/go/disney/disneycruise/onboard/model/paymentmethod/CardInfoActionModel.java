package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardInfoActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CardInfoActionModel;", "", "ctaButton", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/MediaModel;", "alertMessage", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;Lcom/go/disney/disneycruise/common/model/MediaModel;Lcom/go/disney/disneycruise/common/model/AlertMessageModel;)V", "getCtaButton", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getMedia", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getAlertMessage", "()Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CardInfoActionModel {
    private final AlertMessageModel alertMessage;
    private final AssemblyButtonModel ctaButton;
    private final MediaModel media;

    public CardInfoActionModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CardInfoActionModel copy$default(CardInfoActionModel cardInfoActionModel, AssemblyButtonModel assemblyButtonModel, MediaModel mediaModel, AlertMessageModel alertMessageModel, int i, Object obj) {
        if ((i & 1) != 0) {
            assemblyButtonModel = cardInfoActionModel.ctaButton;
        }
        if ((i & 2) != 0) {
            mediaModel = cardInfoActionModel.media;
        }
        if ((i & 4) != 0) {
            alertMessageModel = cardInfoActionModel.alertMessage;
        }
        return cardInfoActionModel.copy(assemblyButtonModel, mediaModel, alertMessageModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssemblyButtonModel getCtaButton() {
        return this.ctaButton;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaModel getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AlertMessageModel getAlertMessage() {
        return this.alertMessage;
    }

    public final CardInfoActionModel copy(AssemblyButtonModel ctaButton, MediaModel media, AlertMessageModel alertMessage) {
        return new CardInfoActionModel(ctaButton, media, alertMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInfoActionModel)) {
            return false;
        }
        CardInfoActionModel cardInfoActionModel = (CardInfoActionModel) other;
        return Intrinsics.areEqual(this.ctaButton, cardInfoActionModel.ctaButton) && Intrinsics.areEqual(this.media, cardInfoActionModel.media) && Intrinsics.areEqual(this.alertMessage, cardInfoActionModel.alertMessage);
    }

    public int hashCode() {
        AssemblyButtonModel assemblyButtonModel = this.ctaButton;
        int iHashCode = (assemblyButtonModel == null ? 0 : assemblyButtonModel.hashCode()) * 31;
        MediaModel mediaModel = this.media;
        int iHashCode2 = (iHashCode + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31;
        AlertMessageModel alertMessageModel = this.alertMessage;
        return iHashCode2 + (alertMessageModel != null ? alertMessageModel.hashCode() : 0);
    }

    public String toString() {
        return "CardInfoActionModel(ctaButton=" + this.ctaButton + ", media=" + this.media + ", alertMessage=" + this.alertMessage + ")";
    }

    public CardInfoActionModel(AssemblyButtonModel assemblyButtonModel, MediaModel mediaModel, AlertMessageModel alertMessageModel) {
        this.ctaButton = assemblyButtonModel;
        this.media = mediaModel;
        this.alertMessage = alertMessageModel;
    }

    public /* synthetic */ CardInfoActionModel(AssemblyButtonModel assemblyButtonModel, MediaModel mediaModel, AlertMessageModel alertMessageModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : assemblyButtonModel, (i & 2) != 0 ? null : mediaModel, (i & 4) != 0 ? null : alertMessageModel);
    }

    public final AssemblyButtonModel getCtaButton() {
        return this.ctaButton;
    }

    public final MediaModel getMedia() {
        return this.media;
    }

    public final AlertMessageModel getAlertMessage() {
        return this.alertMessage;
    }
}
