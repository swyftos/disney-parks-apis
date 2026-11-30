package com.disney.wdpro.glimmer.ui.binding.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class GlimmerTicketListItem {
    private final String id;

    public static final class AvailableTicket extends GlimmerTicketListItem {
        private final String guestName;
        private final String id;
        private final String imgUrl;
        private boolean isSelected;
        private final String originalVid;
        private final GlimmerPartyMember sourceData;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailableTicket(String id, String originalVid, String str, String str2, String str3, boolean z, GlimmerPartyMember glimmerPartyMember) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(originalVid, "originalVid");
            this.id = id;
            this.originalVid = originalVid;
            this.imgUrl = str;
            this.guestName = str2;
            this.ticketOrPassName = str3;
            this.isSelected = z;
            this.sourceData = glimmerPartyMember;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AvailableTicket)) {
                return false;
            }
            AvailableTicket availableTicket = (AvailableTicket) obj;
            return Intrinsics.areEqual(this.id, availableTicket.id) && Intrinsics.areEqual(this.originalVid, availableTicket.originalVid) && Intrinsics.areEqual(this.imgUrl, availableTicket.imgUrl) && Intrinsics.areEqual(this.guestName, availableTicket.guestName) && Intrinsics.areEqual(this.ticketOrPassName, availableTicket.ticketOrPassName) && this.isSelected == availableTicket.isSelected && Intrinsics.areEqual(this.sourceData, availableTicket.sourceData);
        }

        public final String getGuestName() {
            return this.guestName;
        }

        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getOriginalVid() {
            return this.originalVid;
        }

        public final GlimmerPartyMember getSourceData() {
            return this.sourceData;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.originalVid.hashCode()) * 31;
            String str = this.imgUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.guestName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ticketOrPassName;
            int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31;
            GlimmerPartyMember glimmerPartyMember = this.sourceData;
            return iHashCode4 + (glimmerPartyMember != null ? glimmerPartyMember.hashCode() : 0);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final void setSelected(boolean z) {
            this.isSelected = z;
        }

        public String toString() {
            return "AvailableTicket(id=" + this.id + ", originalVid=" + this.originalVid + ", imgUrl=" + this.imgUrl + ", guestName=" + this.guestName + ", ticketOrPassName=" + this.ticketOrPassName + ", isSelected=" + this.isSelected + ", sourceData=" + this.sourceData + ")";
        }
    }

    public static final class AvailableTicketTitle extends GlimmerTicketListItem {
        private final String id;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailableTicketTitle(String id, String str) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.title = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AvailableTicketTitle)) {
                return false;
            }
            AvailableTicketTitle availableTicketTitle = (AvailableTicketTitle) obj;
            return Intrinsics.areEqual(this.id, availableTicketTitle.id) && Intrinsics.areEqual(this.title, availableTicketTitle.title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.title;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AvailableTicketTitle(id=" + this.id + ", title=" + this.title + ")";
        }
    }

    public static final class LinkedTicket extends GlimmerTicketListItem {
        private final String guestName;
        private final String id;
        private final String imgUrl;
        private final String originalVid;
        private final GlimmerPartyMember sourceData;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkedTicket(String id, String originalVid, String str, String str2, String str3, GlimmerPartyMember glimmerPartyMember) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(originalVid, "originalVid");
            this.id = id;
            this.originalVid = originalVid;
            this.imgUrl = str;
            this.guestName = str2;
            this.ticketOrPassName = str3;
            this.sourceData = glimmerPartyMember;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LinkedTicket)) {
                return false;
            }
            LinkedTicket linkedTicket = (LinkedTicket) obj;
            return Intrinsics.areEqual(this.id, linkedTicket.id) && Intrinsics.areEqual(this.originalVid, linkedTicket.originalVid) && Intrinsics.areEqual(this.imgUrl, linkedTicket.imgUrl) && Intrinsics.areEqual(this.guestName, linkedTicket.guestName) && Intrinsics.areEqual(this.ticketOrPassName, linkedTicket.ticketOrPassName) && Intrinsics.areEqual(this.sourceData, linkedTicket.sourceData);
        }

        public final String getGuestName() {
            return this.guestName;
        }

        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getOriginalVid() {
            return this.originalVid;
        }

        public final GlimmerPartyMember getSourceData() {
            return this.sourceData;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.originalVid.hashCode()) * 31;
            String str = this.imgUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.guestName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ticketOrPassName;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            GlimmerPartyMember glimmerPartyMember = this.sourceData;
            return iHashCode4 + (glimmerPartyMember != null ? glimmerPartyMember.hashCode() : 0);
        }

        public String toString() {
            return "LinkedTicket(id=" + this.id + ", originalVid=" + this.originalVid + ", imgUrl=" + this.imgUrl + ", guestName=" + this.guestName + ", ticketOrPassName=" + this.ticketOrPassName + ", sourceData=" + this.sourceData + ")";
        }
    }

    public static final class ListTitle extends GlimmerTicketListItem {
        private final String id;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListTitle(String id, String str) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.title = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListTitle)) {
                return false;
            }
            ListTitle listTitle = (ListTitle) obj;
            return Intrinsics.areEqual(this.id, listTitle.id) && Intrinsics.areEqual(this.title, listTitle.title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.title;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ListTitle(id=" + this.id + ", title=" + this.title + ")";
        }
    }

    public static final class UnAvailableTicket extends GlimmerTicketListItem {
        private final String guestName;
        private final String id;
        private final String imgUrl;
        private final String originalVid;
        private final GlimmerPartyMember sourceData;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnAvailableTicket(String id, String originalVid, String str, String str2, String str3, GlimmerPartyMember glimmerPartyMember) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(originalVid, "originalVid");
            this.id = id;
            this.originalVid = originalVid;
            this.imgUrl = str;
            this.guestName = str2;
            this.ticketOrPassName = str3;
            this.sourceData = glimmerPartyMember;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UnAvailableTicket)) {
                return false;
            }
            UnAvailableTicket unAvailableTicket = (UnAvailableTicket) obj;
            return Intrinsics.areEqual(this.id, unAvailableTicket.id) && Intrinsics.areEqual(this.originalVid, unAvailableTicket.originalVid) && Intrinsics.areEqual(this.imgUrl, unAvailableTicket.imgUrl) && Intrinsics.areEqual(this.guestName, unAvailableTicket.guestName) && Intrinsics.areEqual(this.ticketOrPassName, unAvailableTicket.ticketOrPassName) && Intrinsics.areEqual(this.sourceData, unAvailableTicket.sourceData);
        }

        public final String getGuestName() {
            return this.guestName;
        }

        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getOriginalVid() {
            return this.originalVid;
        }

        public final GlimmerPartyMember getSourceData() {
            return this.sourceData;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.originalVid.hashCode()) * 31;
            String str = this.imgUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.guestName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ticketOrPassName;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            GlimmerPartyMember glimmerPartyMember = this.sourceData;
            return iHashCode4 + (glimmerPartyMember != null ? glimmerPartyMember.hashCode() : 0);
        }

        public String toString() {
            return "UnAvailableTicket(id=" + this.id + ", originalVid=" + this.originalVid + ", imgUrl=" + this.imgUrl + ", guestName=" + this.guestName + ", ticketOrPassName=" + this.ticketOrPassName + ", sourceData=" + this.sourceData + ")";
        }
    }

    public static final class UnAvailableTicketTitle extends GlimmerTicketListItem {
        private final String id;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnAvailableTicketTitle(String id, String str) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.title = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UnAvailableTicketTitle)) {
                return false;
            }
            UnAvailableTicketTitle unAvailableTicketTitle = (UnAvailableTicketTitle) obj;
            return Intrinsics.areEqual(this.id, unAvailableTicketTitle.id) && Intrinsics.areEqual(this.title, unAvailableTicketTitle.title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.title;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UnAvailableTicketTitle(id=" + this.id + ", title=" + this.title + ")";
        }
    }

    private GlimmerTicketListItem(String str) {
        this.id = str;
    }

    public /* synthetic */ GlimmerTicketListItem(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
