package com.disney.wdpro.support.acp.model.easyLogin;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/acp/model/easyLogin/TandCDialogInfo;", "Ljava/io/Serializable;", "privacyPreText", "", "privacyOne", "Lcom/disney/wdpro/support/acp/model/easyLogin/ActionLink;", "privacyTwo", "privacyThree", "privacySufText", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/easyLogin/ActionLink;Lcom/disney/wdpro/support/acp/model/easyLogin/ActionLink;Lcom/disney/wdpro/support/acp/model/easyLogin/ActionLink;Ljava/lang/String;)V", "getPrivacyPreText", "()Ljava/lang/String;", "getPrivacyOne", "()Lcom/disney/wdpro/support/acp/model/easyLogin/ActionLink;", "getPrivacyTwo", "getPrivacyThree", "getPrivacySufText", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TandCDialogInfo implements Serializable {
    private final ActionLink privacyOne;
    private final String privacyPreText;
    private final String privacySufText;
    private final ActionLink privacyThree;
    private final ActionLink privacyTwo;

    public TandCDialogInfo(String str, ActionLink actionLink, ActionLink actionLink2, ActionLink actionLink3, String str2) {
        this.privacyPreText = str;
        this.privacyOne = actionLink;
        this.privacyTwo = actionLink2;
        this.privacyThree = actionLink3;
        this.privacySufText = str2;
    }

    public static /* synthetic */ TandCDialogInfo copy$default(TandCDialogInfo tandCDialogInfo, String str, ActionLink actionLink, ActionLink actionLink2, ActionLink actionLink3, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tandCDialogInfo.privacyPreText;
        }
        if ((i & 2) != 0) {
            actionLink = tandCDialogInfo.privacyOne;
        }
        if ((i & 4) != 0) {
            actionLink2 = tandCDialogInfo.privacyTwo;
        }
        if ((i & 8) != 0) {
            actionLink3 = tandCDialogInfo.privacyThree;
        }
        if ((i & 16) != 0) {
            str2 = tandCDialogInfo.privacySufText;
        }
        String str3 = str2;
        ActionLink actionLink4 = actionLink2;
        return tandCDialogInfo.copy(str, actionLink, actionLink4, actionLink3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrivacyPreText() {
        return this.privacyPreText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ActionLink getPrivacyOne() {
        return this.privacyOne;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ActionLink getPrivacyTwo() {
        return this.privacyTwo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ActionLink getPrivacyThree() {
        return this.privacyThree;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrivacySufText() {
        return this.privacySufText;
    }

    public final TandCDialogInfo copy(String privacyPreText, ActionLink privacyOne, ActionLink privacyTwo, ActionLink privacyThree, String privacySufText) {
        return new TandCDialogInfo(privacyPreText, privacyOne, privacyTwo, privacyThree, privacySufText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TandCDialogInfo)) {
            return false;
        }
        TandCDialogInfo tandCDialogInfo = (TandCDialogInfo) other;
        return Intrinsics.areEqual(this.privacyPreText, tandCDialogInfo.privacyPreText) && Intrinsics.areEqual(this.privacyOne, tandCDialogInfo.privacyOne) && Intrinsics.areEqual(this.privacyTwo, tandCDialogInfo.privacyTwo) && Intrinsics.areEqual(this.privacyThree, tandCDialogInfo.privacyThree) && Intrinsics.areEqual(this.privacySufText, tandCDialogInfo.privacySufText);
    }

    public final ActionLink getPrivacyOne() {
        return this.privacyOne;
    }

    public final String getPrivacyPreText() {
        return this.privacyPreText;
    }

    public final String getPrivacySufText() {
        return this.privacySufText;
    }

    public final ActionLink getPrivacyThree() {
        return this.privacyThree;
    }

    public final ActionLink getPrivacyTwo() {
        return this.privacyTwo;
    }

    public int hashCode() {
        String str = this.privacyPreText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActionLink actionLink = this.privacyOne;
        int iHashCode2 = (iHashCode + (actionLink == null ? 0 : actionLink.hashCode())) * 31;
        ActionLink actionLink2 = this.privacyTwo;
        int iHashCode3 = (iHashCode2 + (actionLink2 == null ? 0 : actionLink2.hashCode())) * 31;
        ActionLink actionLink3 = this.privacyThree;
        int iHashCode4 = (iHashCode3 + (actionLink3 == null ? 0 : actionLink3.hashCode())) * 31;
        String str2 = this.privacySufText;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TandCDialogInfo(privacyPreText=" + this.privacyPreText + ", privacyOne=" + this.privacyOne + ", privacyTwo=" + this.privacyTwo + ", privacyThree=" + this.privacyThree + ", privacySufText=" + this.privacySufText + ")";
    }
}
