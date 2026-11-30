package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "LinkTicket", "Normal", "NotInPark", "NextSelection", "NoData", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NoData;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NotInPark;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRCreatePartyItem {
    private final String id;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "id", "", "onClickLinkTicket", "Lkotlin/Function0;", "", "linkTicketText", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOnClickLinkTicket", "()Lkotlin/jvm/functions/Function0;", "getLinkTicketText", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LinkTicket extends SHDRCreatePartyItem {
        private final String id;
        private final String linkTicketText;
        private final Function0 onClickLinkTicket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkTicket(String id, Function0 onClickLinkTicket, String linkTicketText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            this.id = id;
            this.onClickLinkTicket = onClickLinkTicket;
            this.linkTicketText = linkTicketText;
        }

        public static /* synthetic */ LinkTicket copy$default(LinkTicket linkTicket, String str, Function0 function0, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkTicket.id;
            }
            if ((i & 2) != 0) {
                function0 = linkTicket.onClickLinkTicket;
            }
            if ((i & 4) != 0) {
                str2 = linkTicket.linkTicketText;
            }
            return linkTicket.copy(str, function0, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Function0 getOnClickLinkTicket() {
            return this.onClickLinkTicket;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLinkTicketText() {
            return this.linkTicketText;
        }

        public final LinkTicket copy(String id, Function0 onClickLinkTicket, String linkTicketText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            return new LinkTicket(id, onClickLinkTicket, linkTicketText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkTicket)) {
                return false;
            }
            LinkTicket linkTicket = (LinkTicket) other;
            return Intrinsics.areEqual(this.id, linkTicket.id) && Intrinsics.areEqual(this.onClickLinkTicket, linkTicket.onClickLinkTicket) && Intrinsics.areEqual(this.linkTicketText, linkTicket.linkTicketText);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem
        public String getId() {
            return this.id;
        }

        public final String getLinkTicketText() {
            return this.linkTicketText;
        }

        public final Function0 getOnClickLinkTicket() {
            return this.onClickLinkTicket;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.onClickLinkTicket.hashCode()) * 31) + this.linkTicketText.hashCode();
        }

        public String toString() {
            return "LinkTicket(id=" + this.id + ", onClickLinkTicket=" + this.onClickLinkTicket + ", linkTicketText=" + this.linkTicketText + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0099\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u00101\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001e¨\u00067"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "id", "", "imgUrl", "name", "ticketOrPassName", "isTicket", "", "enableViewPhoto", "nextSelectionTime", "onClickShowPhoto", "Lkotlin/Function0;", "", "nextSelectionText", "nextSelectionNoticeText", "isNextSelectionLimit", RtspHeaders.DATE, "onClickEditName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "getTicketOrPassName", "()Z", "getEnableViewPhoto", "getNextSelectionTime", "getOnClickShowPhoto", "()Lkotlin/jvm/functions/Function0;", "getNextSelectionText", "getNextSelectionNoticeText", "getDate", "getOnClickEditName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NextSelection extends SHDRCreatePartyItem {
        private final String date;
        private final boolean enableViewPhoto;
        private final String id;
        private final String imgUrl;
        private final boolean isNextSelectionLimit;
        private final boolean isTicket;
        private final String name;
        private final String nextSelectionNoticeText;
        private final String nextSelectionText;
        private final String nextSelectionTime;
        private final Function0 onClickEditName;
        private final Function0 onClickShowPhoto;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextSelection(String id, String str, String name, String ticketOrPassName, boolean z, boolean z2, String nextSelectionTime, Function0 onClickShowPhoto, String nextSelectionText, String nextSelectionNoticeText, boolean z3, String date, Function0 onClickEditName) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(nextSelectionTime, "nextSelectionTime");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(nextSelectionText, "nextSelectionText");
            Intrinsics.checkNotNullParameter(nextSelectionNoticeText, "nextSelectionNoticeText");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(onClickEditName, "onClickEditName");
            this.id = id;
            this.imgUrl = str;
            this.name = name;
            this.ticketOrPassName = ticketOrPassName;
            this.isTicket = z;
            this.enableViewPhoto = z2;
            this.nextSelectionTime = nextSelectionTime;
            this.onClickShowPhoto = onClickShowPhoto;
            this.nextSelectionText = nextSelectionText;
            this.nextSelectionNoticeText = nextSelectionNoticeText;
            this.isNextSelectionLimit = z3;
            this.date = date;
            this.onClickEditName = onClickEditName;
        }

        public static /* synthetic */ NextSelection copy$default(NextSelection nextSelection, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Function0 function0, String str6, String str7, boolean z3, String str8, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nextSelection.id;
            }
            return nextSelection.copy(str, (i & 2) != 0 ? nextSelection.imgUrl : str2, (i & 4) != 0 ? nextSelection.name : str3, (i & 8) != 0 ? nextSelection.ticketOrPassName : str4, (i & 16) != 0 ? nextSelection.isTicket : z, (i & 32) != 0 ? nextSelection.enableViewPhoto : z2, (i & 64) != 0 ? nextSelection.nextSelectionTime : str5, (i & 128) != 0 ? nextSelection.onClickShowPhoto : function0, (i & 256) != 0 ? nextSelection.nextSelectionText : str6, (i & 512) != 0 ? nextSelection.nextSelectionNoticeText : str7, (i & 1024) != 0 ? nextSelection.isNextSelectionLimit : z3, (i & 2048) != 0 ? nextSelection.date : str8, (i & 4096) != 0 ? nextSelection.onClickEditName : function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNextSelectionNoticeText() {
            return this.nextSelectionNoticeText;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getIsNextSelectionLimit() {
            return this.isNextSelectionLimit;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Function0 getOnClickEditName() {
            return this.onClickEditName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsTicket() {
            return this.isTicket;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getNextSelectionTime() {
            return this.nextSelectionTime;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getNextSelectionText() {
            return this.nextSelectionText;
        }

        public final NextSelection copy(String id, String imgUrl, String name, String ticketOrPassName, boolean isTicket, boolean enableViewPhoto, String nextSelectionTime, Function0 onClickShowPhoto, String nextSelectionText, String nextSelectionNoticeText, boolean isNextSelectionLimit, String date, Function0 onClickEditName) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(nextSelectionTime, "nextSelectionTime");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(nextSelectionText, "nextSelectionText");
            Intrinsics.checkNotNullParameter(nextSelectionNoticeText, "nextSelectionNoticeText");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(onClickEditName, "onClickEditName");
            return new NextSelection(id, imgUrl, name, ticketOrPassName, isTicket, enableViewPhoto, nextSelectionTime, onClickShowPhoto, nextSelectionText, nextSelectionNoticeText, isNextSelectionLimit, date, onClickEditName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextSelection)) {
                return false;
            }
            NextSelection nextSelection = (NextSelection) other;
            return Intrinsics.areEqual(this.id, nextSelection.id) && Intrinsics.areEqual(this.imgUrl, nextSelection.imgUrl) && Intrinsics.areEqual(this.name, nextSelection.name) && Intrinsics.areEqual(this.ticketOrPassName, nextSelection.ticketOrPassName) && this.isTicket == nextSelection.isTicket && this.enableViewPhoto == nextSelection.enableViewPhoto && Intrinsics.areEqual(this.nextSelectionTime, nextSelection.nextSelectionTime) && Intrinsics.areEqual(this.onClickShowPhoto, nextSelection.onClickShowPhoto) && Intrinsics.areEqual(this.nextSelectionText, nextSelection.nextSelectionText) && Intrinsics.areEqual(this.nextSelectionNoticeText, nextSelection.nextSelectionNoticeText) && this.isNextSelectionLimit == nextSelection.isNextSelectionLimit && Intrinsics.areEqual(this.date, nextSelection.date) && Intrinsics.areEqual(this.onClickEditName, nextSelection.onClickEditName);
        }

        public final String getDate() {
            return this.date;
        }

        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem
        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNextSelectionNoticeText() {
            return this.nextSelectionNoticeText;
        }

        public final String getNextSelectionText() {
            return this.nextSelectionText;
        }

        public final String getNextSelectionTime() {
            return this.nextSelectionTime;
        }

        public final Function0 getOnClickEditName() {
            return this.onClickEditName;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imgUrl;
            return ((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + this.ticketOrPassName.hashCode()) * 31) + Boolean.hashCode(this.isTicket)) * 31) + Boolean.hashCode(this.enableViewPhoto)) * 31) + this.nextSelectionTime.hashCode()) * 31) + this.onClickShowPhoto.hashCode()) * 31) + this.nextSelectionText.hashCode()) * 31) + this.nextSelectionNoticeText.hashCode()) * 31) + Boolean.hashCode(this.isNextSelectionLimit)) * 31) + this.date.hashCode()) * 31) + this.onClickEditName.hashCode();
        }

        public final boolean isNextSelectionLimit() {
            return this.isNextSelectionLimit;
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "NextSelection(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", ticketOrPassName=" + this.ticketOrPassName + ", isTicket=" + this.isTicket + ", enableViewPhoto=" + this.enableViewPhoto + ", nextSelectionTime=" + this.nextSelectionTime + ", onClickShowPhoto=" + this.onClickShowPhoto + ", nextSelectionText=" + this.nextSelectionText + ", nextSelectionNoticeText=" + this.nextSelectionNoticeText + ", isNextSelectionLimit=" + this.isNextSelectionLimit + ", date=" + this.date + ", onClickEditName=" + this.onClickEditName + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NoData;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "id", "", "onClickLinkTicket", "Lkotlin/Function0;", "", "linkTicketText", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOnClickLinkTicket", "()Lkotlin/jvm/functions/Function0;", "getLinkTicketText", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NoData extends SHDRCreatePartyItem {
        private final String id;
        private final String linkTicketText;
        private final Function0 onClickLinkTicket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoData(String id, Function0 onClickLinkTicket, String linkTicketText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            this.id = id;
            this.onClickLinkTicket = onClickLinkTicket;
            this.linkTicketText = linkTicketText;
        }

        public static /* synthetic */ NoData copy$default(NoData noData, String str, Function0 function0, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noData.id;
            }
            if ((i & 2) != 0) {
                function0 = noData.onClickLinkTicket;
            }
            if ((i & 4) != 0) {
                str2 = noData.linkTicketText;
            }
            return noData.copy(str, function0, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Function0 getOnClickLinkTicket() {
            return this.onClickLinkTicket;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLinkTicketText() {
            return this.linkTicketText;
        }

        public final NoData copy(String id, Function0 onClickLinkTicket, String linkTicketText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            return new NoData(id, onClickLinkTicket, linkTicketText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoData)) {
                return false;
            }
            NoData noData = (NoData) other;
            return Intrinsics.areEqual(this.id, noData.id) && Intrinsics.areEqual(this.onClickLinkTicket, noData.onClickLinkTicket) && Intrinsics.areEqual(this.linkTicketText, noData.linkTicketText);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem
        public String getId() {
            return this.id;
        }

        public final String getLinkTicketText() {
            return this.linkTicketText;
        }

        public final Function0 getOnClickLinkTicket() {
            return this.onClickLinkTicket;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.onClickLinkTicket.hashCode()) * 31) + this.linkTicketText.hashCode();
        }

        public String toString() {
            return "NoData(id=" + this.id + ", onClickLinkTicket=" + this.onClickLinkTicket + ", linkTicketText=" + this.linkTicketText + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u0095\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001d¨\u00064"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "id", "", "imgUrl", "name", "isTicket", "", "enable", "enableViewPhoto", "ticketOrPassName", "isSelected", "onClickItem", "Lkotlin/Function0;", "", "onClickShowPhoto", RtspHeaders.DATE, "onClickEditName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "()Z", "getEnable", "getEnableViewPhoto", "getTicketOrPassName", "getOnClickItem", "()Lkotlin/jvm/functions/Function0;", "getOnClickShowPhoto", "getDate", "getOnClickEditName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Normal extends SHDRCreatePartyItem {
        private final String date;
        private final boolean enable;
        private final boolean enableViewPhoto;
        private final String id;
        private final String imgUrl;
        private final boolean isSelected;
        private final boolean isTicket;
        private final String name;
        private final Function0 onClickEditName;
        private final Function0 onClickItem;
        private final Function0 onClickShowPhoto;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(String id, String str, String name, boolean z, boolean z2, boolean z3, String ticketOrPassName, boolean z4, Function0 onClickItem, Function0 onClickShowPhoto, String date, Function0 onClickEditName) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(onClickEditName, "onClickEditName");
            this.id = id;
            this.imgUrl = str;
            this.name = name;
            this.isTicket = z;
            this.enable = z2;
            this.enableViewPhoto = z3;
            this.ticketOrPassName = ticketOrPassName;
            this.isSelected = z4;
            this.onClickItem = onClickItem;
            this.onClickShowPhoto = onClickShowPhoto;
            this.date = date;
            this.onClickEditName = onClickEditName;
        }

        public static /* synthetic */ Normal copy$default(Normal normal, String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, boolean z4, Function0 function0, Function0 function1, String str5, Function0 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = normal.id;
            }
            if ((i & 2) != 0) {
                str2 = normal.imgUrl;
            }
            if ((i & 4) != 0) {
                str3 = normal.name;
            }
            if ((i & 8) != 0) {
                z = normal.isTicket;
            }
            if ((i & 16) != 0) {
                z2 = normal.enable;
            }
            if ((i & 32) != 0) {
                z3 = normal.enableViewPhoto;
            }
            if ((i & 64) != 0) {
                str4 = normal.ticketOrPassName;
            }
            if ((i & 128) != 0) {
                z4 = normal.isSelected;
            }
            if ((i & 256) != 0) {
                function0 = normal.onClickItem;
            }
            if ((i & 512) != 0) {
                function1 = normal.onClickShowPhoto;
            }
            if ((i & 1024) != 0) {
                str5 = normal.date;
            }
            if ((i & 2048) != 0) {
                function2 = normal.onClickEditName;
            }
            String str6 = str5;
            Function0 function3 = function2;
            Function0 function4 = function0;
            Function0 function5 = function1;
            String str7 = str4;
            boolean z5 = z4;
            boolean z6 = z2;
            boolean z7 = z3;
            return normal.copy(str, str2, str3, z, z6, z7, str7, z5, function4, function5, str6, function3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Function0 getOnClickEditName() {
            return this.onClickEditName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsTicket() {
            return this.isTicket;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getEnable() {
            return this.enable;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public final Normal copy(String id, String imgUrl, String name, boolean isTicket, boolean enable, boolean enableViewPhoto, String ticketOrPassName, boolean isSelected, Function0 onClickItem, Function0 onClickShowPhoto, String date, Function0 onClickEditName) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(onClickEditName, "onClickEditName");
            return new Normal(id, imgUrl, name, isTicket, enable, enableViewPhoto, ticketOrPassName, isSelected, onClickItem, onClickShowPhoto, date, onClickEditName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Normal)) {
                return false;
            }
            Normal normal = (Normal) other;
            return Intrinsics.areEqual(this.id, normal.id) && Intrinsics.areEqual(this.imgUrl, normal.imgUrl) && Intrinsics.areEqual(this.name, normal.name) && this.isTicket == normal.isTicket && this.enable == normal.enable && this.enableViewPhoto == normal.enableViewPhoto && Intrinsics.areEqual(this.ticketOrPassName, normal.ticketOrPassName) && this.isSelected == normal.isSelected && Intrinsics.areEqual(this.onClickItem, normal.onClickItem) && Intrinsics.areEqual(this.onClickShowPhoto, normal.onClickShowPhoto) && Intrinsics.areEqual(this.date, normal.date) && Intrinsics.areEqual(this.onClickEditName, normal.onClickEditName);
        }

        public final String getDate() {
            return this.date;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem
        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final Function0 getOnClickEditName() {
            return this.onClickEditName;
        }

        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imgUrl;
            return ((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isTicket)) * 31) + Boolean.hashCode(this.enable)) * 31) + Boolean.hashCode(this.enableViewPhoto)) * 31) + this.ticketOrPassName.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.onClickItem.hashCode()) * 31) + this.onClickShowPhoto.hashCode()) * 31) + this.date.hashCode()) * 31) + this.onClickEditName.hashCode();
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "Normal(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", isTicket=" + this.isTicket + ", enable=" + this.enable + ", enableViewPhoto=" + this.enableViewPhoto + ", ticketOrPassName=" + this.ticketOrPassName + ", isSelected=" + this.isSelected + ", onClickItem=" + this.onClickItem + ", onClickShowPhoto=" + this.onClickShowPhoto + ", date=" + this.date + ", onClickEditName=" + this.onClickEditName + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NotInPark;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "id", "", "imgUrl", "name", "isTicket", "", "enableViewPhoto", "ticketOrPassName", "onClickShowPhoto", "Lkotlin/Function0;", "", "notInParkText", RtspHeaders.DATE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "()Z", "getEnableViewPhoto", "getTicketOrPassName", "getOnClickShowPhoto", "()Lkotlin/jvm/functions/Function0;", "getNotInParkText", "getDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotInPark extends SHDRCreatePartyItem {
        private final String date;
        private final boolean enableViewPhoto;
        private final String id;
        private final String imgUrl;
        private final boolean isTicket;
        private final String name;
        private final String notInParkText;
        private final Function0 onClickShowPhoto;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotInPark(String id, String str, String name, boolean z, boolean z2, String ticketOrPassName, Function0 onClickShowPhoto, String notInParkText, String date) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(notInParkText, "notInParkText");
            Intrinsics.checkNotNullParameter(date, "date");
            this.id = id;
            this.imgUrl = str;
            this.name = name;
            this.isTicket = z;
            this.enableViewPhoto = z2;
            this.ticketOrPassName = ticketOrPassName;
            this.onClickShowPhoto = onClickShowPhoto;
            this.notInParkText = notInParkText;
            this.date = date;
        }

        public static /* synthetic */ NotInPark copy$default(NotInPark notInPark, String str, String str2, String str3, boolean z, boolean z2, String str4, Function0 function0, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notInPark.id;
            }
            if ((i & 2) != 0) {
                str2 = notInPark.imgUrl;
            }
            if ((i & 4) != 0) {
                str3 = notInPark.name;
            }
            if ((i & 8) != 0) {
                z = notInPark.isTicket;
            }
            if ((i & 16) != 0) {
                z2 = notInPark.enableViewPhoto;
            }
            if ((i & 32) != 0) {
                str4 = notInPark.ticketOrPassName;
            }
            if ((i & 64) != 0) {
                function0 = notInPark.onClickShowPhoto;
            }
            if ((i & 128) != 0) {
                str5 = notInPark.notInParkText;
            }
            if ((i & 256) != 0) {
                str6 = notInPark.date;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            Function0 function1 = function0;
            boolean z3 = z2;
            String str10 = str3;
            return notInPark.copy(str, str2, str10, z, z3, str9, function1, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsTicket() {
            return this.isTicket;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getNotInParkText() {
            return this.notInParkText;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        public final NotInPark copy(String id, String imgUrl, String name, boolean isTicket, boolean enableViewPhoto, String ticketOrPassName, Function0 onClickShowPhoto, String notInParkText, String date) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(notInParkText, "notInParkText");
            Intrinsics.checkNotNullParameter(date, "date");
            return new NotInPark(id, imgUrl, name, isTicket, enableViewPhoto, ticketOrPassName, onClickShowPhoto, notInParkText, date);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotInPark)) {
                return false;
            }
            NotInPark notInPark = (NotInPark) other;
            return Intrinsics.areEqual(this.id, notInPark.id) && Intrinsics.areEqual(this.imgUrl, notInPark.imgUrl) && Intrinsics.areEqual(this.name, notInPark.name) && this.isTicket == notInPark.isTicket && this.enableViewPhoto == notInPark.enableViewPhoto && Intrinsics.areEqual(this.ticketOrPassName, notInPark.ticketOrPassName) && Intrinsics.areEqual(this.onClickShowPhoto, notInPark.onClickShowPhoto) && Intrinsics.areEqual(this.notInParkText, notInPark.notInParkText) && Intrinsics.areEqual(this.date, notInPark.date);
        }

        public final String getDate() {
            return this.date;
        }

        public final boolean getEnableViewPhoto() {
            return this.enableViewPhoto;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem
        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNotInParkText() {
            return this.notInParkText;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imgUrl;
            return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isTicket)) * 31) + Boolean.hashCode(this.enableViewPhoto)) * 31) + this.ticketOrPassName.hashCode()) * 31) + this.onClickShowPhoto.hashCode()) * 31) + this.notInParkText.hashCode()) * 31) + this.date.hashCode();
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "NotInPark(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", isTicket=" + this.isTicket + ", enableViewPhoto=" + this.enableViewPhoto + ", ticketOrPassName=" + this.ticketOrPassName + ", onClickShowPhoto=" + this.onClickShowPhoto + ", notInParkText=" + this.notInParkText + ", date=" + this.date + ")";
        }
    }

    private SHDRCreatePartyItem(String str) {
        this.id = str;
    }

    public /* synthetic */ SHDRCreatePartyItem(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getId() {
        return this.id;
    }
}
