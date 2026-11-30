package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH&R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u0082\u0001\u0004\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "getItemViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/MailListViewTypeWrapper;", "getItemViewType", "", "isRead", "", "BroadcastModel", "CouponModel", "HintModel", "LoadMoreModel", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$BroadcastModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$CouponModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$HintModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$LoadMoreModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ZootopiaMailBoxListItemModel {
    private String id;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$BroadcastModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "id", "", "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getItemData", "()Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "setItemData", "(Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;)V", "getItemViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/MailListViewTypeWrapper;", "isRead", "", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BroadcastModel extends ZootopiaMailBoxListItemModel {
        private String id;
        private ZootopiaMailboxMessageModel itemData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BroadcastModel(String id, ZootopiaMailboxMessageModel itemData) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            this.id = id;
            this.itemData = itemData;
        }

        public static /* synthetic */ BroadcastModel copy$default(BroadcastModel broadcastModel, String str, ZootopiaMailboxMessageModel zootopiaMailboxMessageModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = broadcastModel.id;
            }
            if ((i & 2) != 0) {
                zootopiaMailboxMessageModel = broadcastModel.itemData;
            }
            return broadcastModel.copy(str, zootopiaMailboxMessageModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ZootopiaMailboxMessageModel getItemData() {
            return this.itemData;
        }

        public final BroadcastModel copy(String id, ZootopiaMailboxMessageModel itemData) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            return new BroadcastModel(id, itemData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BroadcastModel)) {
                return false;
            }
            BroadcastModel broadcastModel = (BroadcastModel) other;
            return Intrinsics.areEqual(this.id, broadcastModel.id) && Intrinsics.areEqual(this.itemData, broadcastModel.itemData);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public String getId() {
            return this.id;
        }

        public final ZootopiaMailboxMessageModel getItemData() {
            return this.itemData;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public MailListViewTypeWrapper getItemViewTypeWrapper() {
            return MailListViewTypeWrapper.Broadcast;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.itemData.hashCode();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public boolean isRead() {
            return this.itemData.isRead();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public void setId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public final void setItemData(ZootopiaMailboxMessageModel zootopiaMailboxMessageModel) {
            Intrinsics.checkNotNullParameter(zootopiaMailboxMessageModel, "<set-?>");
            this.itemData = zootopiaMailboxMessageModel;
        }

        public String toString() {
            return "BroadcastModel(id=" + this.id + ", itemData=" + this.itemData + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$CouponModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "id", "", "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getItemData", "()Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "setItemData", "(Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;)V", "getItemViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/MailListViewTypeWrapper;", "isRead", "", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CouponModel extends ZootopiaMailBoxListItemModel {
        private String id;
        private ZootopiaMailboxMessageModel itemData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CouponModel(String id, ZootopiaMailboxMessageModel itemData) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            this.id = id;
            this.itemData = itemData;
        }

        public static /* synthetic */ CouponModel copy$default(CouponModel couponModel, String str, ZootopiaMailboxMessageModel zootopiaMailboxMessageModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponModel.id;
            }
            if ((i & 2) != 0) {
                zootopiaMailboxMessageModel = couponModel.itemData;
            }
            return couponModel.copy(str, zootopiaMailboxMessageModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ZootopiaMailboxMessageModel getItemData() {
            return this.itemData;
        }

        public final CouponModel copy(String id, ZootopiaMailboxMessageModel itemData) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            return new CouponModel(id, itemData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponModel)) {
                return false;
            }
            CouponModel couponModel = (CouponModel) other;
            return Intrinsics.areEqual(this.id, couponModel.id) && Intrinsics.areEqual(this.itemData, couponModel.itemData);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public String getId() {
            return this.id;
        }

        public final ZootopiaMailboxMessageModel getItemData() {
            return this.itemData;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public MailListViewTypeWrapper getItemViewTypeWrapper() {
            return MailListViewTypeWrapper.Coupon;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.itemData.hashCode();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public boolean isRead() {
            return this.itemData.isRead();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public void setId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public final void setItemData(ZootopiaMailboxMessageModel zootopiaMailboxMessageModel) {
            Intrinsics.checkNotNullParameter(zootopiaMailboxMessageModel, "<set-?>");
            this.itemData = zootopiaMailboxMessageModel;
        }

        public String toString() {
            return "CouponModel(id=" + this.id + ", itemData=" + this.itemData + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$HintModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "id", "", "messageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMessageType", "getItemViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/MailListViewTypeWrapper;", "isRead", "", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class HintModel extends ZootopiaMailBoxListItemModel {
        private String id;
        private final String messageType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HintModel(String id, String messageType) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            this.id = id;
            this.messageType = messageType;
        }

        public static /* synthetic */ HintModel copy$default(HintModel hintModel, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hintModel.id;
            }
            if ((i & 2) != 0) {
                str2 = hintModel.messageType;
            }
            return hintModel.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageType() {
            return this.messageType;
        }

        public final HintModel copy(String id, String messageType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            return new HintModel(id, messageType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HintModel)) {
                return false;
            }
            HintModel hintModel = (HintModel) other;
            return Intrinsics.areEqual(this.id, hintModel.id) && Intrinsics.areEqual(this.messageType, hintModel.messageType);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public String getId() {
            return this.id;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public MailListViewTypeWrapper getItemViewTypeWrapper() {
            return MailListViewTypeWrapper.Hint;
        }

        public final String getMessageType() {
            return this.messageType;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.messageType.hashCode();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public boolean isRead() {
            return false;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public void setId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public String toString() {
            return "HintModel(id=" + this.id + ", messageType=" + this.messageType + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel$LoadMoreModel;", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "getItemViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/MailListViewTypeWrapper;", "isRead", "", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LoadMoreModel extends ZootopiaMailBoxListItemModel {
        private String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadMoreModel(String id) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ LoadMoreModel copy$default(LoadMoreModel loadMoreModel, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loadMoreModel.id;
            }
            return loadMoreModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final LoadMoreModel copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new LoadMoreModel(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadMoreModel) && Intrinsics.areEqual(this.id, ((LoadMoreModel) other).id);
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public String getId() {
            return this.id;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public MailListViewTypeWrapper getItemViewTypeWrapper() {
            return MailListViewTypeWrapper.LoadMore;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public boolean isRead() {
            return false;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel
        public void setId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public String toString() {
            return "LoadMoreModel(id=" + this.id + ")";
        }
    }

    private ZootopiaMailBoxListItemModel(String str) {
        this.id = str;
    }

    public /* synthetic */ ZootopiaMailBoxListItemModel(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getId() {
        return this.id;
    }

    public int getItemViewType() {
        return getItemViewTypeWrapper().getValue();
    }

    public abstract MailListViewTypeWrapper getItemViewTypeWrapper();

    public abstract boolean isRead();

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }
}
