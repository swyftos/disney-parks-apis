package com.disney.wdpro.myplanrevamp.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010]\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010^\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010c\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÎ\u0001\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010iJ\u0013\u0010j\u001a\u00020\t2\b\u0010k\u001a\u0004\u0018\u00010lHÖ\u0003J\t\u0010m\u001a\u00020\u0007HÖ\u0001J\t\u0010n\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001b\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b*\u0010#\"\u0004\b+\u0010,R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b-\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001bR\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010!\"\u0004\bI\u0010JR\u0011\u0010K\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010M\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bM\u0010LR\u0011\u0010N\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0011\u0010O\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bO\u0010LR\u0011\u0010P\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bP\u0010LR\u0011\u0010Q\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bQ\u0010LR\u0011\u0010R\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bR\u0010LR\u0011\u0010S\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bS\u0010LR\u0011\u0010T\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bT\u0010LR\u0011\u0010U\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bU\u0010LR\u0011\u0010V\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bW\u0010L¨\u0006o"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "Ljava/io/Serializable;", "cardId", "", "facilityId", "itemType", "itemOrder", "", "deletable", "", "rightAreaVisible", "qRCodeIconVisible", "showtime", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "checkIn", "canCheckIn", "displayInfo", "Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "visualIds", "", FacialPassConstants.KEY_CONFIRMATION_ID, "redirectType", "hybridRedirectLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardId", "()Ljava/lang/String;", "getFacilityId", "getItemType", "setItemType", "(Ljava/lang/String;)V", "getItemOrder", "()I", "getDeletable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRightAreaVisible", "getQRCodeIconVisible", "getShowtime", "getEntitlementType", "()Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "getCheckIn", "setCheckIn", "(Ljava/lang/Boolean;)V", "getCanCheckIn", "getDisplayInfo", "()Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "getVisualIds", "()Ljava/util/List;", "getConfirmationNumber", "getRedirectType", "getHybridRedirectLink", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "setFinderItem", "(Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "premierItem", "Lcom/disney/wdpro/myplanrevamp/model/PremierItem;", "getPremierItem", "()Lcom/disney/wdpro/myplanrevamp/model/PremierItem;", "setPremierItem", "(Lcom/disney/wdpro/myplanrevamp/model/PremierItem;)V", "earlyEntryItem", "Lcom/disney/wdpro/myplanrevamp/model/EarlyEntryItem;", "getEarlyEntryItem", "()Lcom/disney/wdpro/myplanrevamp/model/EarlyEntryItem;", "setEarlyEntryItem", "(Lcom/disney/wdpro/myplanrevamp/model/EarlyEntryItem;)V", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "getIndex", "setIndex", "(I)V", "isWishItem", "()Z", "isPurchaseItem", "isVipTourItem", "isDreamDayDPA", "isStayCationItem", "isDreamDayEPEP", "isMH1PAItem", "isMH2PAItem", "isMH3PAItem", "isEarlyEntry", "itemNoIndex", "getItemNoIndex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PlanItem implements Serializable {
    private final Boolean canCheckIn;
    private final String cardId;
    private Boolean checkIn;
    private final String confirmationNumber;
    private final Boolean deletable;
    private final DisplayInfo displayInfo;
    private EarlyEntryItem earlyEntryItem;
    private final EntitlementType entitlementType;
    private final String facilityId;
    private FinderItem finderItem;
    private final String hybridRedirectLink;
    private int index;
    private final int itemOrder;
    private String itemType;
    private PremierItem premierItem;
    private final Boolean qRCodeIconVisible;
    private final String redirectType;
    private final Boolean rightAreaVisible;
    private final String showtime;
    private final List<String> visualIds;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.VIP_TOUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_WITHOUT_EPEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.STAYCATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_EPEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementType.MH1_PA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntitlementType.MH2_PA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntitlementType.MH3_PA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EntitlementType.PAID_EPEP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EntitlementType.COMP_EPEP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EntitlementType.STAND_EPA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EntitlementType.MH1_EPA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EntitlementType.MH2_EPA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EntitlementType.MH3_EPA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PlanItem() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    public PlanItem(String str, String facilityId, String itemType, int i, Boolean bool, Boolean bool2, Boolean bool3, String str2, EntitlementType entitlementType, Boolean bool4, Boolean bool5, DisplayInfo displayInfo, List<String> list, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.cardId = str;
        this.facilityId = facilityId;
        this.itemType = itemType;
        this.itemOrder = i;
        this.deletable = bool;
        this.rightAreaVisible = bool2;
        this.qRCodeIconVisible = bool3;
        this.showtime = str2;
        this.entitlementType = entitlementType;
        this.checkIn = bool4;
        this.canCheckIn = bool5;
        this.displayInfo = displayInfo;
        this.visualIds = list;
        this.confirmationNumber = str3;
        this.redirectType = str4;
        this.hybridRedirectLink = str5;
    }

    public /* synthetic */ PlanItem(String str, String str2, String str3, int i, Boolean bool, Boolean bool2, Boolean bool3, String str4, EntitlementType entitlementType, Boolean bool4, Boolean bool5, DisplayInfo displayInfo, List list, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? Boolean.FALSE : bool, (i2 & 32) != 0 ? Boolean.FALSE : bool2, (i2 & 64) != 0 ? Boolean.FALSE : bool3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? EntitlementType.UNKNOWN : entitlementType, (i2 & 512) != 0 ? null : bool4, (i2 & 1024) != 0 ? Boolean.FALSE : bool5, (i2 & 2048) != 0 ? null : displayInfo, (i2 & 4096) == 0 ? list : null, (i2 & 8192) != 0 ? "" : str5, (i2 & 16384) != 0 ? "" : str6, (i2 & 32768) != 0 ? "" : str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getCanCheckIn() {
        return this.canCheckIn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public final List<String> component13() {
        return this.visualIds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRedirectType() {
        return this.redirectType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getHybridRedirectLink() {
        return this.hybridRedirectLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getItemOrder() {
        return this.itemOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDeletable() {
        return this.deletable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRightAreaVisible() {
        return this.rightAreaVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getQRCodeIconVisible() {
        return this.qRCodeIconVisible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShowtime() {
        return this.showtime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final PlanItem copy(String cardId, String facilityId, String itemType, int itemOrder, Boolean deletable, Boolean rightAreaVisible, Boolean qRCodeIconVisible, String showtime, EntitlementType entitlementType, Boolean checkIn, Boolean canCheckIn, DisplayInfo displayInfo, List<String> visualIds, String confirmationNumber, String redirectType, String hybridRedirectLink) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return new PlanItem(cardId, facilityId, itemType, itemOrder, deletable, rightAreaVisible, qRCodeIconVisible, showtime, entitlementType, checkIn, canCheckIn, displayInfo, visualIds, confirmationNumber, redirectType, hybridRedirectLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanItem)) {
            return false;
        }
        PlanItem planItem = (PlanItem) other;
        return Intrinsics.areEqual(this.cardId, planItem.cardId) && Intrinsics.areEqual(this.facilityId, planItem.facilityId) && Intrinsics.areEqual(this.itemType, planItem.itemType) && this.itemOrder == planItem.itemOrder && Intrinsics.areEqual(this.deletable, planItem.deletable) && Intrinsics.areEqual(this.rightAreaVisible, planItem.rightAreaVisible) && Intrinsics.areEqual(this.qRCodeIconVisible, planItem.qRCodeIconVisible) && Intrinsics.areEqual(this.showtime, planItem.showtime) && this.entitlementType == planItem.entitlementType && Intrinsics.areEqual(this.checkIn, planItem.checkIn) && Intrinsics.areEqual(this.canCheckIn, planItem.canCheckIn) && Intrinsics.areEqual(this.displayInfo, planItem.displayInfo) && Intrinsics.areEqual(this.visualIds, planItem.visualIds) && Intrinsics.areEqual(this.confirmationNumber, planItem.confirmationNumber) && Intrinsics.areEqual(this.redirectType, planItem.redirectType) && Intrinsics.areEqual(this.hybridRedirectLink, planItem.hybridRedirectLink);
    }

    public final Boolean getCanCheckIn() {
        return this.canCheckIn;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final Boolean getDeletable() {
        return this.deletable;
    }

    public final DisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public final EarlyEntryItem getEarlyEntryItem() {
        return this.earlyEntryItem;
    }

    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final String getHybridRedirectLink() {
        return this.hybridRedirectLink;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getItemNoIndex() {
        return isEarlyEntry() || isMH1PAItem() || isMH2PAItem() || isMH3PAItem() || isVipTourItem() || isStayCationItem() || isDreamDayDPA();
    }

    public final int getItemOrder() {
        return this.itemOrder;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final PremierItem getPremierItem() {
        return this.premierItem;
    }

    public final Boolean getQRCodeIconVisible() {
        return this.qRCodeIconVisible;
    }

    public final String getRedirectType() {
        return this.redirectType;
    }

    public final Boolean getRightAreaVisible() {
        return this.rightAreaVisible;
    }

    public final String getShowtime() {
        return this.showtime;
    }

    public final List<String> getVisualIds() {
        return this.visualIds;
    }

    public int hashCode() {
        String str = this.cardId;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.itemType.hashCode()) * 31) + Integer.hashCode(this.itemOrder)) * 31;
        Boolean bool = this.deletable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.rightAreaVisible;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.qRCodeIconVisible;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.showtime;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EntitlementType entitlementType = this.entitlementType;
        int iHashCode6 = (iHashCode5 + (entitlementType == null ? 0 : entitlementType.hashCode())) * 31;
        Boolean bool4 = this.checkIn;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.canCheckIn;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        DisplayInfo displayInfo = this.displayInfo;
        int iHashCode9 = (iHashCode8 + (displayInfo == null ? 0 : displayInfo.hashCode())) * 31;
        List<String> list = this.visualIds;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.confirmationNumber;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.redirectType;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hybridRedirectLink;
        return iHashCode12 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isDreamDayDPA() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 2;
    }

    public final boolean isDreamDayEPEP() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 4;
    }

    public final boolean isEarlyEntry() {
        EntitlementType entitlementType = this.entitlementType;
        int i = entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()];
        if (i != 4) {
            switch (i) {
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final boolean isMH1PAItem() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 5;
    }

    public final boolean isMH2PAItem() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 6;
    }

    public final boolean isMH3PAItem() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 7;
    }

    public final boolean isPurchaseItem() {
        return Intrinsics.areEqual(this.itemType, MyPlanConstants.PURCHASE_ITEM_KEY);
    }

    public final boolean isStayCationItem() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 3;
    }

    public final boolean isVipTourItem() {
        EntitlementType entitlementType = this.entitlementType;
        return (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) == 1;
    }

    public final boolean isWishItem() {
        return Intrinsics.areEqual(this.itemType, MyPlanConstants.WISH_ITEM_KEY);
    }

    public final void setCheckIn(Boolean bool) {
        this.checkIn = bool;
    }

    public final void setEarlyEntryItem(EarlyEntryItem earlyEntryItem) {
        this.earlyEntryItem = earlyEntryItem;
    }

    public final void setFinderItem(FinderItem finderItem) {
        this.finderItem = finderItem;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setItemType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemType = str;
    }

    public final void setPremierItem(PremierItem premierItem) {
        this.premierItem = premierItem;
    }

    public String toString() {
        return "PlanItem(cardId=" + this.cardId + ", facilityId=" + this.facilityId + ", itemType=" + this.itemType + ", itemOrder=" + this.itemOrder + ", deletable=" + this.deletable + ", rightAreaVisible=" + this.rightAreaVisible + ", qRCodeIconVisible=" + this.qRCodeIconVisible + ", showtime=" + this.showtime + ", entitlementType=" + this.entitlementType + ", checkIn=" + this.checkIn + ", canCheckIn=" + this.canCheckIn + ", displayInfo=" + this.displayInfo + ", visualIds=" + this.visualIds + ", confirmationNumber=" + this.confirmationNumber + ", redirectType=" + this.redirectType + ", hybridRedirectLink=" + this.hybridRedirectLink + ")";
    }
}
