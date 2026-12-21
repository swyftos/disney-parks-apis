package com.go.disney.disneycruise.common.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillCardViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\"\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b#\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b$\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b%\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b&\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/common/model/MusterDrillCardModel;", "Lcom/go/disney/disneycruise/common/model/MusterDrillCardViewState;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.MEDIA, "", "title", "accessibilityTitle", "statusText", "assemblyStationCode", "accessibilityStatusText", "statusIcon", "statusIconColor", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "roundedButton", "<init>", "(Lcom/disney/wdpro/commons/adapter/RecyclerViewType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "getMedia", "()Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/lang/String;", "getTitle", "getAccessibilityTitle", "getStatusText", "getAssemblyStationCode", "getAccessibilityStatusText", "getStatusIcon", "getStatusIconColor", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "getRoundedButton", "()Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MusterDrillCardModel extends MusterDrillCardViewState {
    private final String accessibilityStatusText;
    private final String accessibilityTitle;
    private final ActionEvent action;
    private final String assemblyStationCode;
    private final RecyclerViewType media;
    private final RoundedButtonRM roundedButton;
    private final String statusIcon;
    private final String statusIconColor;
    private final String statusText;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusterDrillCardModel)) {
            return false;
        }
        MusterDrillCardModel musterDrillCardModel = (MusterDrillCardModel) other;
        return Intrinsics.areEqual(this.media, musterDrillCardModel.media) && Intrinsics.areEqual(this.title, musterDrillCardModel.title) && Intrinsics.areEqual(this.accessibilityTitle, musterDrillCardModel.accessibilityTitle) && Intrinsics.areEqual(this.statusText, musterDrillCardModel.statusText) && Intrinsics.areEqual(this.assemblyStationCode, musterDrillCardModel.assemblyStationCode) && Intrinsics.areEqual(this.accessibilityStatusText, musterDrillCardModel.accessibilityStatusText) && Intrinsics.areEqual(this.statusIcon, musterDrillCardModel.statusIcon) && Intrinsics.areEqual(this.statusIconColor, musterDrillCardModel.statusIconColor) && Intrinsics.areEqual(this.action, musterDrillCardModel.action) && Intrinsics.areEqual(this.roundedButton, musterDrillCardModel.roundedButton);
    }

    public int hashCode() {
        RecyclerViewType recyclerViewType = this.media;
        int iHashCode = (((((recyclerViewType == null ? 0 : recyclerViewType.hashCode()) * 31) + this.title.hashCode()) * 31) + this.accessibilityTitle.hashCode()) * 31;
        String str = this.statusText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.assemblyStationCode;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.accessibilityStatusText.hashCode()) * 31;
        String str3 = this.statusIcon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusIconColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ActionEvent actionEvent = this.action;
        int iHashCode6 = (iHashCode5 + (actionEvent == null ? 0 : actionEvent.hashCode())) * 31;
        RoundedButtonRM roundedButtonRM = this.roundedButton;
        return iHashCode6 + (roundedButtonRM != null ? roundedButtonRM.hashCode() : 0);
    }

    public String toString() {
        return "MusterDrillCardModel(media=" + this.media + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", statusText=" + this.statusText + ", assemblyStationCode=" + this.assemblyStationCode + ", accessibilityStatusText=" + this.accessibilityStatusText + ", statusIcon=" + this.statusIcon + ", statusIconColor=" + this.statusIconColor + ", action=" + this.action + ", roundedButton=" + this.roundedButton + ')';
    }

    public final RecyclerViewType getMedia() {
        return this.media;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getAssemblyStationCode() {
        return this.assemblyStationCode;
    }

    public final String getAccessibilityStatusText() {
        return this.accessibilityStatusText;
    }

    public final String getStatusIcon() {
        return this.statusIcon;
    }

    public final String getStatusIconColor() {
        return this.statusIconColor;
    }

    public final ActionEvent getAction() {
        return this.action;
    }

    public final RoundedButtonRM getRoundedButton() {
        return this.roundedButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusterDrillCardModel(RecyclerViewType recyclerViewType, String str, String str2, String str3, String str4, String str5, String str6, String str7, ActionEvent actionEvent, RoundedButtonRM roundedButtonRM) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "accessibilityTitle");
        Intrinsics.checkNotNullParameter(str5, "accessibilityStatusText");
        this.media = recyclerViewType;
        this.title = str;
        this.accessibilityTitle = str2;
        this.statusText = str3;
        this.assemblyStationCode = str4;
        this.accessibilityStatusText = str5;
        this.statusIcon = str6;
        this.statusIconColor = str7;
        this.action = actionEvent;
        this.roundedButton = roundedButtonRM;
    }
}
