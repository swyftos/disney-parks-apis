package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.view.NoticeBarDisplayModel2;
import com.disney.hkdlcore.data.model.TabAnalyticsKeys;
import com.disney.hkdlcore.views.bases.MultiItemEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b2\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "Lcom/disney/hkdlcore/views/bases/MultiItemEntity;", "itemType", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "getItemType", "()I", "Companion", "Product", "Section", "Divider", "Header", "NoticeBar", "ItemFilterTabSection", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Divider;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Header;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$ItemFilterTabSection;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$NoticeBar;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Section;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class OnePlatformSectionItem implements MultiItemEntity {
    public static final int $stable = 0;
    public static final int ITEM_TYPE_DIVIDER = 2;
    public static final int ITEM_TYPE_HEADER = 3;
    public static final int ITEM_TYPE_ITEM_FILTER_SECTION = 5;
    public static final int ITEM_TYPE_NOTICE_BAR = 4;
    public static final int ITEM_TYPE_PRODUCT = 0;
    public static final int ITEM_TYPE_SECTION = 1;
    private final int itemType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Divider;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Divider extends OnePlatformSectionItem {
        public static final int $stable = 0;

        public Divider() {
            super(2, null);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\r¨\u0006&"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Header;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "heading", C4Constants.LogDomain.DEFAULT, "desc", "descMaxLines", C4Constants.LogDomain.DEFAULT, "showMoreText", "waitTime", "pickUpMethod", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getDesc", "getDescMaxLines", "()I", "setDescMaxLines", "(I)V", "getShowMoreText", "setShowMoreText", "(Ljava/lang/String;)V", "getWaitTime", "setWaitTime", "getPickUpMethod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Header extends OnePlatformSectionItem {
        public static final int $stable = 8;
        private final String desc;
        private int descMaxLines;
        private final String heading;
        private final String pickUpMethod;
        private String showMoreText;
        private String waitTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(String str, String str2, int i, String str3, String str4, String str5) {
            super(3, null);
            Intrinsics.checkNotNullParameter(str, "heading");
            Intrinsics.checkNotNullParameter(str2, "desc");
            Intrinsics.checkNotNullParameter(str3, "showMoreText");
            this.heading = str;
            this.desc = str2;
            this.descMaxLines = i;
            this.showMoreText = str3;
            this.waitTime = str4;
            this.pickUpMethod = str5;
        }

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = header.heading;
            }
            if ((i2 & 2) != 0) {
                str2 = header.desc;
            }
            if ((i2 & 4) != 0) {
                i = header.descMaxLines;
            }
            if ((i2 & 8) != 0) {
                str3 = header.showMoreText;
            }
            if ((i2 & 16) != 0) {
                str4 = header.waitTime;
            }
            if ((i2 & 32) != 0) {
                str5 = header.pickUpMethod;
            }
            String str6 = str4;
            String str7 = str5;
            return header.copy(str, str2, i, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDescMaxLines() {
            return this.descMaxLines;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getShowMoreText() {
            return this.showMoreText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getWaitTime() {
            return this.waitTime;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPickUpMethod() {
            return this.pickUpMethod;
        }

        public final Header copy(String heading, String desc, int descMaxLines, String showMoreText, String waitTime, String pickUpMethod) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(showMoreText, "showMoreText");
            return new Header(heading, desc, descMaxLines, showMoreText, waitTime, pickUpMethod);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.heading, header.heading) && Intrinsics.areEqual(this.desc, header.desc) && this.descMaxLines == header.descMaxLines && Intrinsics.areEqual(this.showMoreText, header.showMoreText) && Intrinsics.areEqual(this.waitTime, header.waitTime) && Intrinsics.areEqual(this.pickUpMethod, header.pickUpMethod);
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getDescMaxLines() {
            return this.descMaxLines;
        }

        public final String getHeading() {
            return this.heading;
        }

        public final String getPickUpMethod() {
            return this.pickUpMethod;
        }

        public final String getShowMoreText() {
            return this.showMoreText;
        }

        public final String getWaitTime() {
            return this.waitTime;
        }

        public int hashCode() {
            int iHashCode = ((((((this.heading.hashCode() * 31) + this.desc.hashCode()) * 31) + Integer.hashCode(this.descMaxLines)) * 31) + this.showMoreText.hashCode()) * 31;
            String str = this.waitTime;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.pickUpMethod;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setDescMaxLines(int i) {
            this.descMaxLines = i;
        }

        public final void setShowMoreText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.showMoreText = str;
        }

        public final void setWaitTime(String str) {
            this.waitTime = str;
        }

        public String toString() {
            return "Header(heading=" + this.heading + ", desc=" + this.desc + ", descMaxLines=" + this.descMaxLines + ", showMoreText=" + this.showMoreText + ", waitTime=" + this.waitTime + ", pickUpMethod=" + this.pickUpMethod + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$ItemFilterTabSection;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "list", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSection;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ItemFilterTabSection extends OnePlatformSectionItem {
        public static final int $stable = 8;
        private List<OnePlatformSection> list;

        public ItemFilterTabSection(List<OnePlatformSection> list) {
            super(5, null);
            this.list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItemFilterTabSection copy$default(ItemFilterTabSection itemFilterTabSection, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = itemFilterTabSection.list;
            }
            return itemFilterTabSection.copy(list);
        }

        public final List<OnePlatformSection> component1() {
            return this.list;
        }

        public final ItemFilterTabSection copy(List<OnePlatformSection> list) {
            return new ItemFilterTabSection(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemFilterTabSection) && Intrinsics.areEqual(this.list, ((ItemFilterTabSection) other).list);
        }

        public final List<OnePlatformSection> getList() {
            return this.list;
        }

        public int hashCode() {
            List<OnePlatformSection> list = this.list;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final void setList(List<OnePlatformSection> list) {
            this.list = list;
        }

        public String toString() {
            return "ItemFilterTabSection(list=" + this.list + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$NoticeBar;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "noticeBarDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;)V", "getNoticeBarDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "setNoticeBarDisplayModel", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class NoticeBar extends OnePlatformSectionItem {
        public static final int $stable = 8;
        private NoticeBarDisplayModel2 noticeBarDisplayModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoticeBar(NoticeBarDisplayModel2 noticeBarDisplayModel2) {
            super(4, null);
            Intrinsics.checkNotNullParameter(noticeBarDisplayModel2, "noticeBarDisplayModel");
            this.noticeBarDisplayModel = noticeBarDisplayModel2;
        }

        public static /* synthetic */ NoticeBar copy$default(NoticeBar noticeBar, NoticeBarDisplayModel2 noticeBarDisplayModel2, int i, Object obj) {
            if ((i & 1) != 0) {
                noticeBarDisplayModel2 = noticeBar.noticeBarDisplayModel;
            }
            return noticeBar.copy(noticeBarDisplayModel2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NoticeBarDisplayModel2 getNoticeBarDisplayModel() {
            return this.noticeBarDisplayModel;
        }

        public final NoticeBar copy(NoticeBarDisplayModel2 noticeBarDisplayModel) {
            Intrinsics.checkNotNullParameter(noticeBarDisplayModel, "noticeBarDisplayModel");
            return new NoticeBar(noticeBarDisplayModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoticeBar) && Intrinsics.areEqual(this.noticeBarDisplayModel, ((NoticeBar) other).noticeBarDisplayModel);
        }

        public final NoticeBarDisplayModel2 getNoticeBarDisplayModel() {
            return this.noticeBarDisplayModel;
        }

        public int hashCode() {
            return this.noticeBarDisplayModel.hashCode();
        }

        public final void setNoticeBarDisplayModel(NoticeBarDisplayModel2 noticeBarDisplayModel2) {
            Intrinsics.checkNotNullParameter(noticeBarDisplayModel2, "<set-?>");
            this.noticeBarDisplayModel = noticeBarDisplayModel2;
        }

        public String toString() {
            return "NoticeBar(noticeBarDisplayModel=" + this.noticeBarDisplayModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u00103\u001a\u00020\u0000J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J©\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011HÆ\u0001J\u0013\u0010C\u001a\u00020\u00112\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010.\"\u0004\b1\u00100R\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010.\"\u0004\b2\u00100¨\u0006H"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "itemType", C4Constants.LogDomain.DEFAULT, "productTag", C4Constants.LogDomain.DEFAULT, "productId", "productCode", "maxQtyAllowedPerOrder", "title", "imageUrl", "desc", "price", "unit", "plusButtonContentDescriptionValue", "selectButtonContentDescriptionValue", "isSelectButton", C4Constants.LogDomain.DEFAULT, "isMaxQuantityReached", "isDimmed", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getItemType", "()I", "getProductTag", "()Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "getProductCode", "setProductCode", "getMaxQtyAllowedPerOrder", "getTitle", "setTitle", "getImageUrl", "setImageUrl", "getDesc", "setDesc", "getPrice", "setPrice", "getUnit", "setUnit", "getPlusButtonContentDescriptionValue", "setPlusButtonContentDescriptionValue", "getSelectButtonContentDescriptionValue", "setSelectButtonContentDescriptionValue", "()Z", "setSelectButton", "(Z)V", "setMaxQuantityReached", "setDimmed", "copy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Product extends OnePlatformSectionItem {
        public static final int $stable = 8;
        private String desc;
        private String imageUrl;
        private boolean isDimmed;
        private boolean isMaxQuantityReached;
        private boolean isSelectButton;
        private final int itemType;
        private final int maxQtyAllowedPerOrder;
        private String plusButtonContentDescriptionValue;
        private String price;
        private String productCode;
        private String productId;
        private final String productTag;
        private String selectButtonContentDescriptionValue;
        private String title;
        private String unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Product(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2, boolean z3) {
            super(0, null);
            Intrinsics.checkNotNullParameter(str, "productTag");
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(str3, "productCode");
            Intrinsics.checkNotNullParameter(str4, "title");
            Intrinsics.checkNotNullParameter(str7, "price");
            this.itemType = i;
            this.productTag = str;
            this.productId = str2;
            this.productCode = str3;
            this.maxQtyAllowedPerOrder = i2;
            this.title = str4;
            this.imageUrl = str5;
            this.desc = str6;
            this.price = str7;
            this.unit = str8;
            this.plusButtonContentDescriptionValue = str9;
            this.selectButtonContentDescriptionValue = str10;
            this.isSelectButton = z;
            this.isMaxQuantityReached = z2;
            this.isDimmed = z3;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getItemType() {
            return this.itemType;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getUnit() {
            return this.unit;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getPlusButtonContentDescriptionValue() {
            return this.plusButtonContentDescriptionValue;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getSelectButtonContentDescriptionValue() {
            return this.selectButtonContentDescriptionValue;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getIsSelectButton() {
            return this.isSelectButton;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final boolean getIsMaxQuantityReached() {
            return this.isMaxQuantityReached;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getIsDimmed() {
            return this.isDimmed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductTag() {
            return this.productTag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductCode() {
            return this.productCode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMaxQtyAllowedPerOrder() {
            return this.maxQtyAllowedPerOrder;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public final Product copy(int itemType, String productTag, String productId, String productCode, int maxQtyAllowedPerOrder, String title, String imageUrl, String desc, String price, String unit, String plusButtonContentDescriptionValue, String selectButtonContentDescriptionValue, boolean isSelectButton, boolean isMaxQuantityReached, boolean isDimmed) {
            Intrinsics.checkNotNullParameter(productTag, "productTag");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productCode, "productCode");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(price, "price");
            return new Product(itemType, productTag, productId, productCode, maxQtyAllowedPerOrder, title, imageUrl, desc, price, unit, plusButtonContentDescriptionValue, selectButtonContentDescriptionValue, isSelectButton, isMaxQuantityReached, isDimmed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return this.itemType == product.itemType && Intrinsics.areEqual(this.productTag, product.productTag) && Intrinsics.areEqual(this.productId, product.productId) && Intrinsics.areEqual(this.productCode, product.productCode) && this.maxQtyAllowedPerOrder == product.maxQtyAllowedPerOrder && Intrinsics.areEqual(this.title, product.title) && Intrinsics.areEqual(this.imageUrl, product.imageUrl) && Intrinsics.areEqual(this.desc, product.desc) && Intrinsics.areEqual(this.price, product.price) && Intrinsics.areEqual(this.unit, product.unit) && Intrinsics.areEqual(this.plusButtonContentDescriptionValue, product.plusButtonContentDescriptionValue) && Intrinsics.areEqual(this.selectButtonContentDescriptionValue, product.selectButtonContentDescriptionValue) && this.isSelectButton == product.isSelectButton && this.isMaxQuantityReached == product.isMaxQuantityReached && this.isDimmed == product.isDimmed;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSectionItem, com.disney.hkdlcore.views.bases.MultiItemEntity
        public int getItemType() {
            return this.itemType;
        }

        public final int getMaxQtyAllowedPerOrder() {
            return this.maxQtyAllowedPerOrder;
        }

        public final String getPlusButtonContentDescriptionValue() {
            return this.plusButtonContentDescriptionValue;
        }

        public final String getPrice() {
            return this.price;
        }

        public final String getProductCode() {
            return this.productCode;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getProductTag() {
            return this.productTag;
        }

        public final String getSelectButtonContentDescriptionValue() {
            return this.selectButtonContentDescriptionValue;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUnit() {
            return this.unit;
        }

        public int hashCode() {
            int iHashCode = ((((((((((Integer.hashCode(this.itemType) * 31) + this.productTag.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productCode.hashCode()) * 31) + Integer.hashCode(this.maxQtyAllowedPerOrder)) * 31) + this.title.hashCode()) * 31;
            String str = this.imageUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.desc;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.price.hashCode()) * 31;
            String str3 = this.unit;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.plusButtonContentDescriptionValue;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.selectButtonContentDescriptionValue;
            return ((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelectButton)) * 31) + Boolean.hashCode(this.isMaxQuantityReached)) * 31) + Boolean.hashCode(this.isDimmed);
        }

        public final boolean isDimmed() {
            return this.isDimmed;
        }

        public final boolean isMaxQuantityReached() {
            return this.isMaxQuantityReached;
        }

        public final boolean isSelectButton() {
            return this.isSelectButton;
        }

        public final void setDesc(String str) {
            this.desc = str;
        }

        public final void setDimmed(boolean z) {
            this.isDimmed = z;
        }

        public final void setImageUrl(String str) {
            this.imageUrl = str;
        }

        public final void setMaxQuantityReached(boolean z) {
            this.isMaxQuantityReached = z;
        }

        public final void setPlusButtonContentDescriptionValue(String str) {
            this.plusButtonContentDescriptionValue = str;
        }

        public final void setPrice(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.price = str;
        }

        public final void setProductCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.productCode = str;
        }

        public final void setProductId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.productId = str;
        }

        public final void setSelectButton(boolean z) {
            this.isSelectButton = z;
        }

        public final void setSelectButtonContentDescriptionValue(String str) {
            this.selectButtonContentDescriptionValue = str;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final void setUnit(String str) {
            this.unit = str;
        }

        public String toString() {
            return "Product(itemType=" + this.itemType + ", productTag=" + this.productTag + ", productId=" + this.productId + ", productCode=" + this.productCode + ", maxQtyAllowedPerOrder=" + this.maxQtyAllowedPerOrder + ", title=" + this.title + ", imageUrl=" + this.imageUrl + ", desc=" + this.desc + ", price=" + this.price + ", unit=" + this.unit + ", plusButtonContentDescriptionValue=" + this.plusButtonContentDescriptionValue + ", selectButtonContentDescriptionValue=" + this.selectButtonContentDescriptionValue + ", isSelectButton=" + this.isSelectButton + ", isMaxQuantityReached=" + this.isMaxQuantityReached + ", isDimmed=" + this.isDimmed + ")";
        }

        public final Product copy() {
            return new Product(getItemType(), this.productTag, this.productId, this.productCode, this.maxQtyAllowedPerOrder, this.title, this.imageUrl, this.desc, this.price, this.unit, this.plusButtonContentDescriptionValue, this.selectButtonContentDescriptionValue, this.isSelectButton, false, false, 24576, null);
        }

        public /* synthetic */ Product(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i3 & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i3 & 8) != 0 ? C4Constants.LogDomain.DEFAULT : str3, i2, (i3 & 32) != 0 ? C4Constants.LogDomain.DEFAULT : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? C4Constants.LogDomain.DEFAULT : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) != 0 ? null : str9, (i3 & 2048) != 0 ? null : str10, (i3 & C4Constants.DocumentFlags.EXISTS) != 0 ? true : z, (i3 & 8192) != 0 ? false : z2, (i3 & 16384) != 0 ? false : z3);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Section;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", "productTag", C4Constants.LogDomain.DEFAULT, "title", "sectionIndex", C4Constants.LogDomain.DEFAULT, "analyticsKeys", "Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/hkdlcore/data/model/TabAnalyticsKeys;)V", "getProductTag", "()Ljava/lang/String;", "getTitle", "getSectionIndex", "()I", "getAnalyticsKeys", "()Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Section extends OnePlatformSectionItem {
        public static final int $stable = TabAnalyticsKeys.$stable;
        private final TabAnalyticsKeys analyticsKeys;
        private final String productTag;
        private final int sectionIndex;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Section(String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys) {
            super(1, null);
            Intrinsics.checkNotNullParameter(str, "productTag");
            Intrinsics.checkNotNullParameter(str2, "title");
            this.productTag = str;
            this.title = str2;
            this.sectionIndex = i;
            this.analyticsKeys = tabAnalyticsKeys;
        }

        public static /* synthetic */ Section copy$default(Section section, String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = section.productTag;
            }
            if ((i2 & 2) != 0) {
                str2 = section.title;
            }
            if ((i2 & 4) != 0) {
                i = section.sectionIndex;
            }
            if ((i2 & 8) != 0) {
                tabAnalyticsKeys = section.analyticsKeys;
            }
            return section.copy(str, str2, i, tabAnalyticsKeys);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductTag() {
            return this.productTag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TabAnalyticsKeys getAnalyticsKeys() {
            return this.analyticsKeys;
        }

        public final Section copy(String productTag, String title, int sectionIndex, TabAnalyticsKeys analyticsKeys) {
            Intrinsics.checkNotNullParameter(productTag, "productTag");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Section(productTag, title, sectionIndex, analyticsKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.productTag, section.productTag) && Intrinsics.areEqual(this.title, section.title) && this.sectionIndex == section.sectionIndex && Intrinsics.areEqual(this.analyticsKeys, section.analyticsKeys);
        }

        public final TabAnalyticsKeys getAnalyticsKeys() {
            return this.analyticsKeys;
        }

        public final String getProductTag() {
            return this.productTag;
        }

        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((this.productTag.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.sectionIndex)) * 31;
            TabAnalyticsKeys tabAnalyticsKeys = this.analyticsKeys;
            return iHashCode + (tabAnalyticsKeys == null ? 0 : tabAnalyticsKeys.hashCode());
        }

        public String toString() {
            return "Section(productTag=" + this.productTag + ", title=" + this.title + ", sectionIndex=" + this.sectionIndex + ", analyticsKeys=" + this.analyticsKeys + ")";
        }
    }

    public /* synthetic */ OnePlatformSectionItem(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    @Override // com.disney.hkdlcore.views.bases.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    private OnePlatformSectionItem(int i) {
        this.itemType = i;
    }
}
