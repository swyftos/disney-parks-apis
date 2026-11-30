package com.disney.wdpro.eservices_ui.resort.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty$Builder;)V", "roomNumber", "", "getRoomNumber", "()Ljava/lang/String;", "partyMembers", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "getPartyMembers", "()Ljava/util/List;", "setPartyMembers", "(Ljava/util/List;)V", "numberOfRooms", "", "getNumberOfRooms", "()I", "Builder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TravelParty implements Serializable {
    private final int numberOfRooms;

    @NotNull
    private List<TravelPartyMember> partyMembers;

    @Nullable
    private final String roomNumber;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0015\u001a\u00020\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty$Builder;", "", "<init>", "()V", "value", "", "roomNumber", "getRoomNumber", "()Ljava/lang/String;", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "partyMembers", "getPartyMembers", "()Ljava/util/List;", "", "numberOfRooms", "getNumberOfRooms", "()I", "withRoomNumber", "withTravelParty", "withNumberOfRooms", "build", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private int numberOfRooms;

        @NotNull
        private List<TravelPartyMember> partyMembers = new ArrayList();

        @Nullable
        private String roomNumber;

        @NotNull
        public final TravelParty build() {
            return new TravelParty(this, null);
        }

        public final int getNumberOfRooms() {
            return this.numberOfRooms;
        }

        @NotNull
        public final List<TravelPartyMember> getPartyMembers() {
            return this.partyMembers;
        }

        @Nullable
        public final String getRoomNumber() {
            return this.roomNumber;
        }

        @NotNull
        public final Builder withNumberOfRooms(int numberOfRooms) {
            this.numberOfRooms = numberOfRooms;
            return this;
        }

        @NotNull
        public final Builder withRoomNumber(@Nullable String roomNumber) {
            this.roomNumber = roomNumber;
            return this;
        }

        @NotNull
        public final Builder withTravelParty(@NotNull List<TravelPartyMember> partyMembers) {
            Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
            this.partyMembers = partyMembers;
            return this;
        }
    }

    public /* synthetic */ TravelParty(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final int getNumberOfRooms() {
        return this.numberOfRooms;
    }

    @NotNull
    public final List<TravelPartyMember> getPartyMembers() {
        return this.partyMembers;
    }

    @Nullable
    public final String getRoomNumber() {
        return this.roomNumber;
    }

    public final void setPartyMembers(@NotNull List<TravelPartyMember> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partyMembers = list;
    }

    private TravelParty(Builder builder) {
        this.partyMembers = new ArrayList();
        this.roomNumber = builder.getRoomNumber();
        this.partyMembers = builder.getPartyMembers();
        this.numberOfRooms = builder.getNumberOfRooms();
    }
}
