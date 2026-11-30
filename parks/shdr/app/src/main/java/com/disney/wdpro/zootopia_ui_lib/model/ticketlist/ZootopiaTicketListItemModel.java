package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "BindTicket", "Normal", "NotInPark", "NoData", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$BindTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$NoData;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$Normal;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$NotInPark;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ZootopiaTicketListItemModel {
    private final String id;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$BindTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "id", "", "onClickLinkTicket", "Lkotlin/Function0;", "", "linkTicketText", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOnClickLinkTicket", "()Lkotlin/jvm/functions/Function0;", "getLinkTicketText", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BindTicket extends ZootopiaTicketListItemModel {
        private final String id;
        private final String linkTicketText;
        private final Function0 onClickLinkTicket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BindTicket(String id, Function0 onClickLinkTicket, String linkTicketText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            this.id = id;
            this.onClickLinkTicket = onClickLinkTicket;
            this.linkTicketText = linkTicketText;
        }

        public static /* synthetic */ BindTicket copy$default(BindTicket bindTicket, String str, Function0 function0, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bindTicket.id;
            }
            if ((i & 2) != 0) {
                function0 = bindTicket.onClickLinkTicket;
            }
            if ((i & 4) != 0) {
                str2 = bindTicket.linkTicketText;
            }
            return bindTicket.copy(str, function0, str2);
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

        public final BindTicket copy(String id, Function0 onClickLinkTicket, String linkTicketText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickLinkTicket, "onClickLinkTicket");
            Intrinsics.checkNotNullParameter(linkTicketText, "linkTicketText");
            return new BindTicket(id, onClickLinkTicket, linkTicketText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BindTicket)) {
                return false;
            }
            BindTicket bindTicket = (BindTicket) other;
            return Intrinsics.areEqual(this.id, bindTicket.id) && Intrinsics.areEqual(this.onClickLinkTicket, bindTicket.onClickLinkTicket) && Intrinsics.areEqual(this.linkTicketText, bindTicket.linkTicketText);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel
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
            return "BindTicket(id=" + this.id + ", onClickLinkTicket=" + this.onClickLinkTicket + ", linkTicketText=" + this.linkTicketText + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$NoData;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NoData extends ZootopiaTicketListItemModel {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoData(String id) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ NoData copy$default(NoData noData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noData.id;
            }
            return noData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final NoData copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new NoData(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoData) && Intrinsics.areEqual(this.id, ((NoData) other).id);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "NoData(id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003J}\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$Normal;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "id", "", "imgUrl", "name", "isTicket", "", "enable", "ticketOrPassName", "isSelected", "onClickItem", "Lkotlin/Function0;", "", "onClickShowPhoto", "sourceData", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaPartyMember;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaPartyMember;)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "()Z", "getEnable", "getTicketOrPassName", "getOnClickItem", "()Lkotlin/jvm/functions/Function0;", "getOnClickShowPhoto", "getSourceData", "()Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaPartyMember;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Normal extends ZootopiaTicketListItemModel {
        private final boolean enable;
        private final String id;
        private final String imgUrl;
        private final boolean isSelected;
        private final boolean isTicket;
        private final String name;
        private final Function0 onClickItem;
        private final Function0 onClickShowPhoto;
        private final ZootopiaPartyMember sourceData;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(String id, String str, String name, boolean z, boolean z2, String ticketOrPassName, boolean z3, Function0 onClickItem, Function0 onClickShowPhoto, ZootopiaPartyMember zootopiaPartyMember) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            this.id = id;
            this.imgUrl = str;
            this.name = name;
            this.isTicket = z;
            this.enable = z2;
            this.ticketOrPassName = ticketOrPassName;
            this.isSelected = z3;
            this.onClickItem = onClickItem;
            this.onClickShowPhoto = onClickShowPhoto;
            this.sourceData = zootopiaPartyMember;
        }

        public /* synthetic */ Normal(String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, Function0 function0, Function0 function1, ZootopiaPartyMember zootopiaPartyMember, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, z, z2, str4, z3, function0, function1, (i & 512) != 0 ? null : zootopiaPartyMember);
        }

        public static /* synthetic */ Normal copy$default(Normal normal, String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, Function0 function0, Function0 function1, ZootopiaPartyMember zootopiaPartyMember, int i, Object obj) {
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
                str4 = normal.ticketOrPassName;
            }
            if ((i & 64) != 0) {
                z3 = normal.isSelected;
            }
            if ((i & 128) != 0) {
                function0 = normal.onClickItem;
            }
            if ((i & 256) != 0) {
                function1 = normal.onClickShowPhoto;
            }
            if ((i & 512) != 0) {
                zootopiaPartyMember = normal.sourceData;
            }
            Function0 function2 = function1;
            ZootopiaPartyMember zootopiaPartyMember2 = zootopiaPartyMember;
            boolean z4 = z3;
            Function0 function3 = function0;
            boolean z5 = z2;
            String str5 = str4;
            return normal.copy(str, str2, str3, z, z5, str5, z4, function3, function2, zootopiaPartyMember2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ZootopiaPartyMember getSourceData() {
            return this.sourceData;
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
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final Normal copy(String id, String imgUrl, String name, boolean isTicket, boolean enable, String ticketOrPassName, boolean isSelected, Function0 onClickItem, Function0 onClickShowPhoto, ZootopiaPartyMember sourceData) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            return new Normal(id, imgUrl, name, isTicket, enable, ticketOrPassName, isSelected, onClickItem, onClickShowPhoto, sourceData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Normal)) {
                return false;
            }
            Normal normal = (Normal) other;
            return Intrinsics.areEqual(this.id, normal.id) && Intrinsics.areEqual(this.imgUrl, normal.imgUrl) && Intrinsics.areEqual(this.name, normal.name) && this.isTicket == normal.isTicket && this.enable == normal.enable && Intrinsics.areEqual(this.ticketOrPassName, normal.ticketOrPassName) && this.isSelected == normal.isSelected && Intrinsics.areEqual(this.onClickItem, normal.onClickItem) && Intrinsics.areEqual(this.onClickShowPhoto, normal.onClickShowPhoto) && Intrinsics.areEqual(this.sourceData, normal.sourceData);
        }

        public final boolean getEnable() {
            return this.enable;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel
        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final ZootopiaPartyMember getSourceData() {
            return this.sourceData;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imgUrl;
            int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isTicket)) * 31) + Boolean.hashCode(this.enable)) * 31) + this.ticketOrPassName.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.onClickItem.hashCode()) * 31) + this.onClickShowPhoto.hashCode()) * 31;
            ZootopiaPartyMember zootopiaPartyMember = this.sourceData;
            return iHashCode2 + (zootopiaPartyMember != null ? zootopiaPartyMember.hashCode() : 0);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "Normal(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", isTicket=" + this.isTicket + ", enable=" + this.enable + ", ticketOrPassName=" + this.ticketOrPassName + ", isSelected=" + this.isSelected + ", onClickItem=" + this.onClickItem + ", onClickShowPhoto=" + this.onClickShowPhoto + ", sourceData=" + this.sourceData + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel$NotInPark;", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "id", "", "imgUrl", "name", "isTicket", "", "ticketOrPassName", "onClickShowPhoto", "Lkotlin/Function0;", "", "tag", "hint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "()Z", "getTicketOrPassName", "getOnClickShowPhoto", "()Lkotlin/jvm/functions/Function0;", "getTag", "getHint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotInPark extends ZootopiaTicketListItemModel {
        private final String hint;
        private final String id;
        private final String imgUrl;
        private final boolean isTicket;
        private final String name;
        private final Function0 onClickShowPhoto;
        private final String tag;
        private final String ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotInPark(String id, String str, String name, boolean z, String ticketOrPassName, Function0 onClickShowPhoto, String tag, String hint) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.id = id;
            this.imgUrl = str;
            this.name = name;
            this.isTicket = z;
            this.ticketOrPassName = ticketOrPassName;
            this.onClickShowPhoto = onClickShowPhoto;
            this.tag = tag;
            this.hint = hint;
        }

        public static /* synthetic */ NotInPark copy$default(NotInPark notInPark, String str, String str2, String str3, boolean z, String str4, Function0 function0, String str5, String str6, int i, Object obj) {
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
                str4 = notInPark.ticketOrPassName;
            }
            if ((i & 32) != 0) {
                function0 = notInPark.onClickShowPhoto;
            }
            if ((i & 64) != 0) {
                str5 = notInPark.tag;
            }
            if ((i & 128) != 0) {
                str6 = notInPark.hint;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            Function0 function1 = function0;
            return notInPark.copy(str, str2, str3, z, str9, function1, str7, str8);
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
        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final NotInPark copy(String id, String imgUrl, String name, boolean isTicket, String ticketOrPassName, Function0 onClickShowPhoto, String tag, String hint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
            Intrinsics.checkNotNullParameter(onClickShowPhoto, "onClickShowPhoto");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(hint, "hint");
            return new NotInPark(id, imgUrl, name, isTicket, ticketOrPassName, onClickShowPhoto, tag, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotInPark)) {
                return false;
            }
            NotInPark notInPark = (NotInPark) other;
            return Intrinsics.areEqual(this.id, notInPark.id) && Intrinsics.areEqual(this.imgUrl, notInPark.imgUrl) && Intrinsics.areEqual(this.name, notInPark.name) && this.isTicket == notInPark.isTicket && Intrinsics.areEqual(this.ticketOrPassName, notInPark.ticketOrPassName) && Intrinsics.areEqual(this.onClickShowPhoto, notInPark.onClickShowPhoto) && Intrinsics.areEqual(this.tag, notInPark.tag) && Intrinsics.areEqual(this.hint, notInPark.hint);
        }

        public final String getHint() {
            return this.hint;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel
        public String getId() {
            return this.id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final Function0 getOnClickShowPhoto() {
            return this.onClickShowPhoto;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTicketOrPassName() {
            return this.ticketOrPassName;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imgUrl;
            return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isTicket)) * 31) + this.ticketOrPassName.hashCode()) * 31) + this.onClickShowPhoto.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.hint.hashCode();
        }

        public final boolean isTicket() {
            return this.isTicket;
        }

        public String toString() {
            return "NotInPark(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", isTicket=" + this.isTicket + ", ticketOrPassName=" + this.ticketOrPassName + ", onClickShowPhoto=" + this.onClickShowPhoto + ", tag=" + this.tag + ", hint=" + this.hint + ")";
        }
    }

    private ZootopiaTicketListItemModel(String str) {
        this.id = str;
    }

    public /* synthetic */ ZootopiaTicketListItemModel(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getId() {
        return this.id;
    }
}
