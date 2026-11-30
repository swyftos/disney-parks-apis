package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0006\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberRecyclerModel;", "partyMemberList", "", "isUpdatePartyEnabled", "", "accessibilityReservationPartyText", "partyTotalLabel", "updatePartyLabel", "<init>", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/util/List;", "getPartyMemberList", "()Ljava/util/List;", "Z", "()Z", "Ljava/lang/String;", "getAccessibilityReservationPartyText", "()Ljava/lang/String;", "getPartyTotalLabel", "getUpdatePartyLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationPartyRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private final String accessibilityReservationPartyText;
    private final boolean isUpdatePartyEnabled;

    @NotNull
    private final List<PartyMemberRecyclerModel> partyMemberList;

    @Nullable
    private final String partyTotalLabel;

    @Nullable
    private final String updatePartyLabel;

    public ReservationPartyRecyclerModel(@NotNull List<PartyMemberRecyclerModel> list, boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(list, "partyMemberList");
        this.partyMemberList = list;
        this.isUpdatePartyEnabled = z;
        this.accessibilityReservationPartyText = str;
        this.partyTotalLabel = str2;
        this.updatePartyLabel = str3;
    }

    @Nullable
    public final String getAccessibilityReservationPartyText() {
        return this.accessibilityReservationPartyText;
    }

    @NotNull
    public final List<PartyMemberRecyclerModel> getPartyMemberList() {
        return this.partyMemberList;
    }

    @Nullable
    public final String getPartyTotalLabel() {
        return this.partyTotalLabel;
    }

    @Nullable
    public final String getUpdatePartyLabel() {
        return this.updatePartyLabel;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 501;
    }

    /* JADX INFO: renamed from: isUpdatePartyEnabled, reason: from getter */
    public final boolean getIsUpdatePartyEnabled() {
        return this.isUpdatePartyEnabled;
    }

    public /* synthetic */ ReservationPartyRecyclerModel(List list, boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }
}
