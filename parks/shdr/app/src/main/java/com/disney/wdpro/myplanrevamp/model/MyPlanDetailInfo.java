package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.page_param.DetailBgHeightType;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b#\u0010$J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000bHÆ\u0003J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000bHÆ\u0003J\u0011\u0010V\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÇ\u0002\u0010Y\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000b2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010]HÖ\u0003J\t\u0010^\u001a\u00020_HÖ\u0001J\t\u0010`\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010.R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&¨\u0006a"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanDetailInfo;", "Ljava/io/Serializable;", "cardId", "", "detailType", "detailBackgroundImage", "detailBackgroundImageType", "Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;", "detailTitle", "detailTitleColor", "redeemInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "cardBackgroundImage", "availableTimeCardHeaderText", "cardHeaderFontColor", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "productType", "facilities", "Lcom/disney/wdpro/myplanrevamp/model/Facilities;", "facilityInfoTitle", "tipsBackgroundColor", "tipsIcon", "tipsText", "tipsTextColor", "orderCardFloatingIcon", "generalInfos", "Lcom/disney/wdpro/myplanrevamp/model/GeneralInfo;", "orderInfo", "Lcom/disney/wdpro/myplanrevamp/model/OrderInfo;", "cancelTicketInfos", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "availableStartTime", "availableEndTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCardId", "()Ljava/lang/String;", "getDetailType", "getDetailBackgroundImage", "getDetailBackgroundImageType", "()Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;", "getDetailTitle", "getDetailTitleColor", "getRedeemInfos", "()Ljava/util/List;", "getCardBackgroundImage", "getAvailableTimeCardHeaderText", "getCardHeaderFontColor", "getEntitlementType", "()Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "getProductType", "getFacilities", "getFacilityInfoTitle", "getTipsBackgroundColor", "getTipsIcon", "getTipsText", "getTipsTextColor", "getOrderCardFloatingIcon", "getGeneralInfos", "getOrderInfo", "getCancelTicketInfos", "getAvailableStartTime", "getAvailableEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanDetailInfo implements Serializable {
    private final String availableEndTime;
    private final String availableStartTime;
    private final String availableTimeCardHeaderText;
    private final List<CancelTicketInfo> cancelTicketInfos;
    private final String cardBackgroundImage;
    private final String cardHeaderFontColor;
    private final String cardId;
    private final String detailBackgroundImage;
    private final DetailBgHeightType detailBackgroundImageType;
    private final String detailTitle;
    private final String detailTitleColor;
    private final String detailType;
    private final EntitlementType entitlementType;
    private final List<Facilities> facilities;
    private final String facilityInfoTitle;
    private final List<GeneralInfo> generalInfos;
    private final String orderCardFloatingIcon;
    private final List<OrderInfo> orderInfo;
    private final String productType;
    private final List<RedeemInfo> redeemInfos;
    private final String tipsBackgroundColor;
    private final String tipsIcon;
    private final String tipsText;
    private final String tipsTextColor;

    public MyPlanDetailInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777215, null);
    }

    public MyPlanDetailInfo(String str, String str2, String str3, DetailBgHeightType detailBgHeightType, String str4, String str5, List<RedeemInfo> list, String str6, String str7, String str8, EntitlementType entitlementType, String str9, List<Facilities> list2, String str10, String str11, String str12, String str13, String str14, String str15, List<GeneralInfo> list3, List<OrderInfo> list4, List<CancelTicketInfo> list5, String str16, String str17) {
        this.cardId = str;
        this.detailType = str2;
        this.detailBackgroundImage = str3;
        this.detailBackgroundImageType = detailBgHeightType;
        this.detailTitle = str4;
        this.detailTitleColor = str5;
        this.redeemInfos = list;
        this.cardBackgroundImage = str6;
        this.availableTimeCardHeaderText = str7;
        this.cardHeaderFontColor = str8;
        this.entitlementType = entitlementType;
        this.productType = str9;
        this.facilities = list2;
        this.facilityInfoTitle = str10;
        this.tipsBackgroundColor = str11;
        this.tipsIcon = str12;
        this.tipsText = str13;
        this.tipsTextColor = str14;
        this.orderCardFloatingIcon = str15;
        this.generalInfos = list3;
        this.orderInfo = list4;
        this.cancelTicketInfos = list5;
        this.availableStartTime = str16;
        this.availableEndTime = str17;
    }

    public /* synthetic */ MyPlanDetailInfo(String str, String str2, String str3, DetailBgHeightType detailBgHeightType, String str4, String str5, List list, String str6, String str7, String str8, EntitlementType entitlementType, String str9, List list2, String str10, String str11, String str12, String str13, String str14, String str15, List list3, List list4, List list5, String str16, String str17, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : detailBgHeightType, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? EntitlementType.UNKNOWN : entitlementType, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : list2, (i & 8192) != 0 ? null : str10, (i & 16384) != 0 ? null : str11, (i & 32768) != 0 ? null : str12, (i & 65536) != 0 ? null : str13, (i & 131072) != 0 ? null : str14, (i & 262144) != 0 ? null : str15, (i & PKIFailureInfo.signerNotTrusted) != 0 ? null : list3, (i & 1048576) != 0 ? null : list4, (i & 2097152) != 0 ? null : list5, (i & 4194304) != 0 ? "" : str16, (i & 8388608) != 0 ? "" : str17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanDetailInfo copy$default(MyPlanDetailInfo myPlanDetailInfo, String str, String str2, String str3, DetailBgHeightType detailBgHeightType, String str4, String str5, List list, String str6, String str7, String str8, EntitlementType entitlementType, String str9, List list2, String str10, String str11, String str12, String str13, String str14, String str15, List list3, List list4, List list5, String str16, String str17, int i, Object obj) {
        String str18;
        String str19;
        String str20 = (i & 1) != 0 ? myPlanDetailInfo.cardId : str;
        String str21 = (i & 2) != 0 ? myPlanDetailInfo.detailType : str2;
        String str22 = (i & 4) != 0 ? myPlanDetailInfo.detailBackgroundImage : str3;
        DetailBgHeightType detailBgHeightType2 = (i & 8) != 0 ? myPlanDetailInfo.detailBackgroundImageType : detailBgHeightType;
        String str23 = (i & 16) != 0 ? myPlanDetailInfo.detailTitle : str4;
        String str24 = (i & 32) != 0 ? myPlanDetailInfo.detailTitleColor : str5;
        List list6 = (i & 64) != 0 ? myPlanDetailInfo.redeemInfos : list;
        String str25 = (i & 128) != 0 ? myPlanDetailInfo.cardBackgroundImage : str6;
        String str26 = (i & 256) != 0 ? myPlanDetailInfo.availableTimeCardHeaderText : str7;
        String str27 = (i & 512) != 0 ? myPlanDetailInfo.cardHeaderFontColor : str8;
        EntitlementType entitlementType2 = (i & 1024) != 0 ? myPlanDetailInfo.entitlementType : entitlementType;
        String str28 = (i & 2048) != 0 ? myPlanDetailInfo.productType : str9;
        List list7 = (i & 4096) != 0 ? myPlanDetailInfo.facilities : list2;
        String str29 = (i & 8192) != 0 ? myPlanDetailInfo.facilityInfoTitle : str10;
        String str30 = str20;
        String str31 = (i & 16384) != 0 ? myPlanDetailInfo.tipsBackgroundColor : str11;
        String str32 = (i & 32768) != 0 ? myPlanDetailInfo.tipsIcon : str12;
        String str33 = (i & 65536) != 0 ? myPlanDetailInfo.tipsText : str13;
        String str34 = (i & 131072) != 0 ? myPlanDetailInfo.tipsTextColor : str14;
        String str35 = (i & 262144) != 0 ? myPlanDetailInfo.orderCardFloatingIcon : str15;
        List list8 = (i & PKIFailureInfo.signerNotTrusted) != 0 ? myPlanDetailInfo.generalInfos : list3;
        List list9 = (i & 1048576) != 0 ? myPlanDetailInfo.orderInfo : list4;
        List list10 = (i & 2097152) != 0 ? myPlanDetailInfo.cancelTicketInfos : list5;
        String str36 = (i & 4194304) != 0 ? myPlanDetailInfo.availableStartTime : str16;
        if ((i & 8388608) != 0) {
            str19 = str36;
            str18 = myPlanDetailInfo.availableEndTime;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return myPlanDetailInfo.copy(str30, str21, str22, detailBgHeightType2, str23, str24, list6, str25, str26, str27, entitlementType2, str28, list7, str29, str31, str32, str33, str34, str35, list8, list9, list10, str19, str18);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    public final List<Facilities> component13() {
        return this.facilities;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getFacilityInfoTitle() {
        return this.facilityInfoTitle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTipsBackgroundColor() {
        return this.tipsBackgroundColor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTipsIcon() {
        return this.tipsIcon;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTipsText() {
        return this.tipsText;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTipsTextColor() {
        return this.tipsTextColor;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getOrderCardFloatingIcon() {
        return this.orderCardFloatingIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetailType() {
        return this.detailType;
    }

    public final List<GeneralInfo> component20() {
        return this.generalInfos;
    }

    public final List<OrderInfo> component21() {
        return this.orderInfo;
    }

    public final List<CancelTicketInfo> component22() {
        return this.cancelTicketInfos;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getAvailableStartTime() {
        return this.availableStartTime;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getAvailableEndTime() {
        return this.availableEndTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetailBackgroundImage() {
        return this.detailBackgroundImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DetailBgHeightType getDetailBackgroundImageType() {
        return this.detailBackgroundImageType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetailTitle() {
        return this.detailTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDetailTitleColor() {
        return this.detailTitleColor;
    }

    public final List<RedeemInfo> component7() {
        return this.redeemInfos;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    public final MyPlanDetailInfo copy(String cardId, String detailType, String detailBackgroundImage, DetailBgHeightType detailBackgroundImageType, String detailTitle, String detailTitleColor, List<RedeemInfo> redeemInfos, String cardBackgroundImage, String availableTimeCardHeaderText, String cardHeaderFontColor, EntitlementType entitlementType, String productType, List<Facilities> facilities, String facilityInfoTitle, String tipsBackgroundColor, String tipsIcon, String tipsText, String tipsTextColor, String orderCardFloatingIcon, List<GeneralInfo> generalInfos, List<OrderInfo> orderInfo, List<CancelTicketInfo> cancelTicketInfos, String availableStartTime, String availableEndTime) {
        return new MyPlanDetailInfo(cardId, detailType, detailBackgroundImage, detailBackgroundImageType, detailTitle, detailTitleColor, redeemInfos, cardBackgroundImage, availableTimeCardHeaderText, cardHeaderFontColor, entitlementType, productType, facilities, facilityInfoTitle, tipsBackgroundColor, tipsIcon, tipsText, tipsTextColor, orderCardFloatingIcon, generalInfos, orderInfo, cancelTicketInfos, availableStartTime, availableEndTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanDetailInfo)) {
            return false;
        }
        MyPlanDetailInfo myPlanDetailInfo = (MyPlanDetailInfo) other;
        return Intrinsics.areEqual(this.cardId, myPlanDetailInfo.cardId) && Intrinsics.areEqual(this.detailType, myPlanDetailInfo.detailType) && Intrinsics.areEqual(this.detailBackgroundImage, myPlanDetailInfo.detailBackgroundImage) && this.detailBackgroundImageType == myPlanDetailInfo.detailBackgroundImageType && Intrinsics.areEqual(this.detailTitle, myPlanDetailInfo.detailTitle) && Intrinsics.areEqual(this.detailTitleColor, myPlanDetailInfo.detailTitleColor) && Intrinsics.areEqual(this.redeemInfos, myPlanDetailInfo.redeemInfos) && Intrinsics.areEqual(this.cardBackgroundImage, myPlanDetailInfo.cardBackgroundImage) && Intrinsics.areEqual(this.availableTimeCardHeaderText, myPlanDetailInfo.availableTimeCardHeaderText) && Intrinsics.areEqual(this.cardHeaderFontColor, myPlanDetailInfo.cardHeaderFontColor) && this.entitlementType == myPlanDetailInfo.entitlementType && Intrinsics.areEqual(this.productType, myPlanDetailInfo.productType) && Intrinsics.areEqual(this.facilities, myPlanDetailInfo.facilities) && Intrinsics.areEqual(this.facilityInfoTitle, myPlanDetailInfo.facilityInfoTitle) && Intrinsics.areEqual(this.tipsBackgroundColor, myPlanDetailInfo.tipsBackgroundColor) && Intrinsics.areEqual(this.tipsIcon, myPlanDetailInfo.tipsIcon) && Intrinsics.areEqual(this.tipsText, myPlanDetailInfo.tipsText) && Intrinsics.areEqual(this.tipsTextColor, myPlanDetailInfo.tipsTextColor) && Intrinsics.areEqual(this.orderCardFloatingIcon, myPlanDetailInfo.orderCardFloatingIcon) && Intrinsics.areEqual(this.generalInfos, myPlanDetailInfo.generalInfos) && Intrinsics.areEqual(this.orderInfo, myPlanDetailInfo.orderInfo) && Intrinsics.areEqual(this.cancelTicketInfos, myPlanDetailInfo.cancelTicketInfos) && Intrinsics.areEqual(this.availableStartTime, myPlanDetailInfo.availableStartTime) && Intrinsics.areEqual(this.availableEndTime, myPlanDetailInfo.availableEndTime);
    }

    public final String getAvailableEndTime() {
        return this.availableEndTime;
    }

    public final String getAvailableStartTime() {
        return this.availableStartTime;
    }

    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    public final List<CancelTicketInfo> getCancelTicketInfos() {
        return this.cancelTicketInfos;
    }

    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getDetailBackgroundImage() {
        return this.detailBackgroundImage;
    }

    public final DetailBgHeightType getDetailBackgroundImageType() {
        return this.detailBackgroundImageType;
    }

    public final String getDetailTitle() {
        return this.detailTitle;
    }

    public final String getDetailTitleColor() {
        return this.detailTitleColor;
    }

    public final String getDetailType() {
        return this.detailType;
    }

    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final List<Facilities> getFacilities() {
        return this.facilities;
    }

    public final String getFacilityInfoTitle() {
        return this.facilityInfoTitle;
    }

    public final List<GeneralInfo> getGeneralInfos() {
        return this.generalInfos;
    }

    public final String getOrderCardFloatingIcon() {
        return this.orderCardFloatingIcon;
    }

    public final List<OrderInfo> getOrderInfo() {
        return this.orderInfo;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final List<RedeemInfo> getRedeemInfos() {
        return this.redeemInfos;
    }

    public final String getTipsBackgroundColor() {
        return this.tipsBackgroundColor;
    }

    public final String getTipsIcon() {
        return this.tipsIcon;
    }

    public final String getTipsText() {
        return this.tipsText;
    }

    public final String getTipsTextColor() {
        return this.tipsTextColor;
    }

    public int hashCode() {
        String str = this.cardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.detailType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.detailBackgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DetailBgHeightType detailBgHeightType = this.detailBackgroundImageType;
        int iHashCode4 = (iHashCode3 + (detailBgHeightType == null ? 0 : detailBgHeightType.hashCode())) * 31;
        String str4 = this.detailTitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.detailTitleColor;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<RedeemInfo> list = this.redeemInfos;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.cardBackgroundImage;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.availableTimeCardHeaderText;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cardHeaderFontColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        EntitlementType entitlementType = this.entitlementType;
        int iHashCode11 = (iHashCode10 + (entitlementType == null ? 0 : entitlementType.hashCode())) * 31;
        String str9 = this.productType;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<Facilities> list2 = this.facilities;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str10 = this.facilityInfoTitle;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.tipsBackgroundColor;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.tipsIcon;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.tipsText;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.tipsTextColor;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.orderCardFloatingIcon;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<GeneralInfo> list3 = this.generalInfos;
        int iHashCode20 = (iHashCode19 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<OrderInfo> list4 = this.orderInfo;
        int iHashCode21 = (iHashCode20 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<CancelTicketInfo> list5 = this.cancelTicketInfos;
        int iHashCode22 = (iHashCode21 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str16 = this.availableStartTime;
        int iHashCode23 = (iHashCode22 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.availableEndTime;
        return iHashCode23 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return "MyPlanDetailInfo(cardId=" + this.cardId + ", detailType=" + this.detailType + ", detailBackgroundImage=" + this.detailBackgroundImage + ", detailBackgroundImageType=" + this.detailBackgroundImageType + ", detailTitle=" + this.detailTitle + ", detailTitleColor=" + this.detailTitleColor + ", redeemInfos=" + this.redeemInfos + ", cardBackgroundImage=" + this.cardBackgroundImage + ", availableTimeCardHeaderText=" + this.availableTimeCardHeaderText + ", cardHeaderFontColor=" + this.cardHeaderFontColor + ", entitlementType=" + this.entitlementType + ", productType=" + this.productType + ", facilities=" + this.facilities + ", facilityInfoTitle=" + this.facilityInfoTitle + ", tipsBackgroundColor=" + this.tipsBackgroundColor + ", tipsIcon=" + this.tipsIcon + ", tipsText=" + this.tipsText + ", tipsTextColor=" + this.tipsTextColor + ", orderCardFloatingIcon=" + this.orderCardFloatingIcon + ", generalInfos=" + this.generalInfos + ", orderInfo=" + this.orderInfo + ", cancelTicketInfos=" + this.cancelTicketInfos + ", availableStartTime=" + this.availableStartTime + ", availableEndTime=" + this.availableEndTime + ")";
    }
}
