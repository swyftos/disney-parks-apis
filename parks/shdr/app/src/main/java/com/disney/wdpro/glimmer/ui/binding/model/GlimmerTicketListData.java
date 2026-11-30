package com.disney.wdpro.glimmer.ui.binding.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J=\u0010\u0011\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerTicketListData;", "", "partyMembers", "", "Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerPartyMember;", "conflicts", "boundTicket", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerPartyMember;)V", "getPartyMembers", "()Ljava/util/List;", "getConflicts", "getBoundTicket", "()Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerPartyMember;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerTicketListData {
    private final GlimmerPartyMember boundTicket;
    private final List<GlimmerPartyMember> conflicts;
    private final List<GlimmerPartyMember> partyMembers;

    public GlimmerTicketListData(List<GlimmerPartyMember> list, List<GlimmerPartyMember> list2, GlimmerPartyMember glimmerPartyMember) {
        this.partyMembers = list;
        this.conflicts = list2;
        this.boundTicket = glimmerPartyMember;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GlimmerTicketListData copy$default(GlimmerTicketListData glimmerTicketListData, List list, List list2, GlimmerPartyMember glimmerPartyMember, int i, Object obj) {
        if ((i & 1) != 0) {
            list = glimmerTicketListData.partyMembers;
        }
        if ((i & 2) != 0) {
            list2 = glimmerTicketListData.conflicts;
        }
        if ((i & 4) != 0) {
            glimmerPartyMember = glimmerTicketListData.boundTicket;
        }
        return glimmerTicketListData.copy(list, list2, glimmerPartyMember);
    }

    public final List<GlimmerPartyMember> component1() {
        return this.partyMembers;
    }

    public final List<GlimmerPartyMember> component2() {
        return this.conflicts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GlimmerPartyMember getBoundTicket() {
        return this.boundTicket;
    }

    public final GlimmerTicketListData copy(List<GlimmerPartyMember> partyMembers, List<GlimmerPartyMember> conflicts, GlimmerPartyMember boundTicket) {
        return new GlimmerTicketListData(partyMembers, conflicts, boundTicket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerTicketListData)) {
            return false;
        }
        GlimmerTicketListData glimmerTicketListData = (GlimmerTicketListData) other;
        return Intrinsics.areEqual(this.partyMembers, glimmerTicketListData.partyMembers) && Intrinsics.areEqual(this.conflicts, glimmerTicketListData.conflicts) && Intrinsics.areEqual(this.boundTicket, glimmerTicketListData.boundTicket);
    }

    public final GlimmerPartyMember getBoundTicket() {
        return this.boundTicket;
    }

    public final List<GlimmerPartyMember> getConflicts() {
        return this.conflicts;
    }

    public final List<GlimmerPartyMember> getPartyMembers() {
        return this.partyMembers;
    }

    public int hashCode() {
        List<GlimmerPartyMember> list = this.partyMembers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GlimmerPartyMember> list2 = this.conflicts;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        GlimmerPartyMember glimmerPartyMember = this.boundTicket;
        return iHashCode2 + (glimmerPartyMember != null ? glimmerPartyMember.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerTicketListData(partyMembers=" + this.partyMembers + ", conflicts=" + this.conflicts + ", boundTicket=" + this.boundTicket + ")";
    }
}
