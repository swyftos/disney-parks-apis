package com.disney.wdpro.smed_ui.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/smed_ui/model/PartyToSmedModel;", "Ljava/io/Serializable;", "partyId", "", "member", "", "Lcom/disney/wdpro/smed_ui/model/PartyMemberModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPartyId", "()Ljava/lang/String;", "getMember", "()Ljava/util/List;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PartyToSmedModel implements Serializable {
    private final List<PartyMemberModel> member;
    private final String partyId;

    public PartyToSmedModel(String partyId, List<PartyMemberModel> member) {
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(member, "member");
        this.partyId = partyId;
        this.member = member;
    }

    public /* synthetic */ PartyToSmedModel(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartyToSmedModel copy$default(PartyToSmedModel partyToSmedModel, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partyToSmedModel.partyId;
        }
        if ((i & 2) != 0) {
            list = partyToSmedModel.member;
        }
        return partyToSmedModel.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartyId() {
        return this.partyId;
    }

    public final List<PartyMemberModel> component2() {
        return this.member;
    }

    public final PartyToSmedModel copy(String partyId, List<PartyMemberModel> member) {
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(member, "member");
        return new PartyToSmedModel(partyId, member);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyToSmedModel)) {
            return false;
        }
        PartyToSmedModel partyToSmedModel = (PartyToSmedModel) other;
        return Intrinsics.areEqual(this.partyId, partyToSmedModel.partyId) && Intrinsics.areEqual(this.member, partyToSmedModel.member);
    }

    public final List<PartyMemberModel> getMember() {
        return this.member;
    }

    public final String getPartyId() {
        return this.partyId;
    }

    public int hashCode() {
        return (this.partyId.hashCode() * 31) + this.member.hashCode();
    }

    public String toString() {
        return "PartyToSmedModel(partyId=" + this.partyId + ", member=" + this.member + ")";
    }
}
