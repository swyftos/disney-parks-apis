package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B§\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\u0006\u0010!\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010_\u001a\u00020\"HÆ\u0003Jµ\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010!\u001a\u00020\"HÆ\u0001J\u0013\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010dHÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b9\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b<\u00100R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00100R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00100R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b@\u00100R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bD\u0010E¨\u0006h"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanListPage;", "Ljava/io/Serializable;", "joyBlock", "Lcom/disney/wdpro/support/acp/model/JoyBlock;", "qrCodeArea", "Lcom/disney/wdpro/support/acp/model/QRCodeArea;", "menuMore", "Lcom/disney/wdpro/support/acp/model/MenuMore;", "noFacilityView", "Lcom/disney/wdpro/support/acp/model/NoFacilityView;", "virtualMultipleAAP", "Lcom/disney/wdpro/support/acp/model/VirtualMultipleAAP;", "preArrivalCheckInToast", "", MyPlanTrackingConstants.ADD_CAT_NAME, "edit", "done", "cancel", "historyPlanToast", "closePark", "openPark", "moreIcon", "shareIcon", UIProperty.backgroundImage, "addIcon", "mapIcon", "checkedInIcon", "myCouponDeepLink", "coupon", "checkInAnimation", "checkInFailedToast", "checkInButtonText", "checkInButtonIcon", "earlyEntryTip", "Lcom/disney/wdpro/support/acp/model/EarlyEntryTip;", "<init>", "(Lcom/disney/wdpro/support/acp/model/JoyBlock;Lcom/disney/wdpro/support/acp/model/QRCodeArea;Lcom/disney/wdpro/support/acp/model/MenuMore;Lcom/disney/wdpro/support/acp/model/NoFacilityView;Lcom/disney/wdpro/support/acp/model/VirtualMultipleAAP;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/EarlyEntryTip;)V", "getJoyBlock", "()Lcom/disney/wdpro/support/acp/model/JoyBlock;", "getQrCodeArea", "()Lcom/disney/wdpro/support/acp/model/QRCodeArea;", "getMenuMore", "()Lcom/disney/wdpro/support/acp/model/MenuMore;", "getNoFacilityView", "()Lcom/disney/wdpro/support/acp/model/NoFacilityView;", "getVirtualMultipleAAP", "()Lcom/disney/wdpro/support/acp/model/VirtualMultipleAAP;", "getPreArrivalCheckInToast", "()Ljava/lang/String;", "getAdd", "getEdit", "getDone", "getCancel", "getHistoryPlanToast", "getClosePark", "getOpenPark", "getMoreIcon", "getShareIcon", "getBackgroundImage", "getAddIcon", "getMapIcon", "getCheckedInIcon", "getMyCouponDeepLink", "getCoupon", "getCheckInAnimation", "getCheckInFailedToast", "getCheckInButtonText", "getCheckInButtonIcon", "getEarlyEntryTip", "()Lcom/disney/wdpro/support/acp/model/EarlyEntryTip;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanListPage implements Serializable {
    private final String add;
    private final String addIcon;
    private final String backgroundImage;
    private final String cancel;
    private final String checkInAnimation;
    private final String checkInButtonIcon;
    private final String checkInButtonText;
    private final String checkInFailedToast;
    private final String checkedInIcon;
    private final String closePark;
    private final String coupon;
    private final String done;
    private final EarlyEntryTip earlyEntryTip;
    private final String edit;
    private final String historyPlanToast;
    private final JoyBlock joyBlock;
    private final String mapIcon;
    private final MenuMore menuMore;
    private final String moreIcon;
    private final String myCouponDeepLink;
    private final NoFacilityView noFacilityView;
    private final String openPark;
    private final String preArrivalCheckInToast;
    private final QRCodeArea qrCodeArea;
    private final String shareIcon;
    private final VirtualMultipleAAP virtualMultipleAAP;

    public MyPlanListPage(JoyBlock joyBlock, QRCodeArea qrCodeArea, MenuMore menuMore, NoFacilityView noFacilityView, VirtualMultipleAAP virtualMultipleAAP, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, EarlyEntryTip earlyEntryTip) {
        Intrinsics.checkNotNullParameter(joyBlock, "joyBlock");
        Intrinsics.checkNotNullParameter(qrCodeArea, "qrCodeArea");
        Intrinsics.checkNotNullParameter(menuMore, "menuMore");
        Intrinsics.checkNotNullParameter(noFacilityView, "noFacilityView");
        Intrinsics.checkNotNullParameter(virtualMultipleAAP, "virtualMultipleAAP");
        Intrinsics.checkNotNullParameter(earlyEntryTip, "earlyEntryTip");
        this.joyBlock = joyBlock;
        this.qrCodeArea = qrCodeArea;
        this.menuMore = menuMore;
        this.noFacilityView = noFacilityView;
        this.virtualMultipleAAP = virtualMultipleAAP;
        this.preArrivalCheckInToast = str;
        this.add = str2;
        this.edit = str3;
        this.done = str4;
        this.cancel = str5;
        this.historyPlanToast = str6;
        this.closePark = str7;
        this.openPark = str8;
        this.moreIcon = str9;
        this.shareIcon = str10;
        this.backgroundImage = str11;
        this.addIcon = str12;
        this.mapIcon = str13;
        this.checkedInIcon = str14;
        this.myCouponDeepLink = str15;
        this.coupon = str16;
        this.checkInAnimation = str17;
        this.checkInFailedToast = str18;
        this.checkInButtonText = str19;
        this.checkInButtonIcon = str20;
        this.earlyEntryTip = earlyEntryTip;
    }

    public /* synthetic */ MyPlanListPage(JoyBlock joyBlock, QRCodeArea qRCodeArea, MenuMore menuMore, NoFacilityView noFacilityView, VirtualMultipleAAP virtualMultipleAAP, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, EarlyEntryTip earlyEntryTip, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(joyBlock, qRCodeArea, menuMore, noFacilityView, virtualMultipleAAP, (i & 32) != 0 ? "" : str, (i & 64) != 0 ? "" : str2, (i & 128) != 0 ? "" : str3, (i & 256) != 0 ? "" : str4, (i & 512) != 0 ? "" : str5, (i & 1024) != 0 ? "" : str6, (i & 2048) != 0 ? "" : str7, (i & 4096) != 0 ? "" : str8, (i & 8192) != 0 ? "" : str9, (i & 16384) != 0 ? "" : str10, (32768 & i) != 0 ? "" : str11, (65536 & i) != 0 ? "" : str12, (131072 & i) != 0 ? "" : str13, (262144 & i) != 0 ? "" : str14, (524288 & i) != 0 ? "" : str15, (1048576 & i) != 0 ? "" : str16, (2097152 & i) != 0 ? "" : str17, (4194304 & i) != 0 ? "" : str18, (8388608 & i) != 0 ? "" : str19, (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? "" : str20, earlyEntryTip);
    }

    public static /* synthetic */ MyPlanListPage copy$default(MyPlanListPage myPlanListPage, JoyBlock joyBlock, QRCodeArea qRCodeArea, MenuMore menuMore, NoFacilityView noFacilityView, VirtualMultipleAAP virtualMultipleAAP, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, EarlyEntryTip earlyEntryTip, int i, Object obj) {
        EarlyEntryTip earlyEntryTip2;
        String str21;
        JoyBlock joyBlock2 = (i & 1) != 0 ? myPlanListPage.joyBlock : joyBlock;
        QRCodeArea qRCodeArea2 = (i & 2) != 0 ? myPlanListPage.qrCodeArea : qRCodeArea;
        MenuMore menuMore2 = (i & 4) != 0 ? myPlanListPage.menuMore : menuMore;
        NoFacilityView noFacilityView2 = (i & 8) != 0 ? myPlanListPage.noFacilityView : noFacilityView;
        VirtualMultipleAAP virtualMultipleAAP2 = (i & 16) != 0 ? myPlanListPage.virtualMultipleAAP : virtualMultipleAAP;
        String str22 = (i & 32) != 0 ? myPlanListPage.preArrivalCheckInToast : str;
        String str23 = (i & 64) != 0 ? myPlanListPage.add : str2;
        String str24 = (i & 128) != 0 ? myPlanListPage.edit : str3;
        String str25 = (i & 256) != 0 ? myPlanListPage.done : str4;
        String str26 = (i & 512) != 0 ? myPlanListPage.cancel : str5;
        String str27 = (i & 1024) != 0 ? myPlanListPage.historyPlanToast : str6;
        String str28 = (i & 2048) != 0 ? myPlanListPage.closePark : str7;
        String str29 = (i & 4096) != 0 ? myPlanListPage.openPark : str8;
        String str30 = (i & 8192) != 0 ? myPlanListPage.moreIcon : str9;
        JoyBlock joyBlock3 = joyBlock2;
        String str31 = (i & 16384) != 0 ? myPlanListPage.shareIcon : str10;
        String str32 = (i & 32768) != 0 ? myPlanListPage.backgroundImage : str11;
        String str33 = (i & 65536) != 0 ? myPlanListPage.addIcon : str12;
        String str34 = (i & 131072) != 0 ? myPlanListPage.mapIcon : str13;
        String str35 = (i & 262144) != 0 ? myPlanListPage.checkedInIcon : str14;
        String str36 = (i & PKIFailureInfo.signerNotTrusted) != 0 ? myPlanListPage.myCouponDeepLink : str15;
        String str37 = (i & 1048576) != 0 ? myPlanListPage.coupon : str16;
        String str38 = (i & 2097152) != 0 ? myPlanListPage.checkInAnimation : str17;
        String str39 = (i & 4194304) != 0 ? myPlanListPage.checkInFailedToast : str18;
        String str40 = (i & 8388608) != 0 ? myPlanListPage.checkInButtonText : str19;
        String str41 = (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? myPlanListPage.checkInButtonIcon : str20;
        if ((i & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0) {
            str21 = str41;
            earlyEntryTip2 = myPlanListPage.earlyEntryTip;
        } else {
            earlyEntryTip2 = earlyEntryTip;
            str21 = str41;
        }
        return myPlanListPage.copy(joyBlock3, qRCodeArea2, menuMore2, noFacilityView2, virtualMultipleAAP2, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str21, earlyEntryTip2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JoyBlock getJoyBlock() {
        return this.joyBlock;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCancel() {
        return this.cancel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHistoryPlanToast() {
        return this.historyPlanToast;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getClosePark() {
        return this.closePark;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOpenPark() {
        return this.openPark;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMoreIcon() {
        return this.moreIcon;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShareIcon() {
        return this.shareIcon;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAddIcon() {
        return this.addIcon;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getMapIcon() {
        return this.mapIcon;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getCheckedInIcon() {
        return this.checkedInIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QRCodeArea getQrCodeArea() {
        return this.qrCodeArea;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMyCouponDeepLink() {
        return this.myCouponDeepLink;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCoupon() {
        return this.coupon;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCheckInAnimation() {
        return this.checkInAnimation;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCheckInFailedToast() {
        return this.checkInFailedToast;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getCheckInButtonText() {
        return this.checkInButtonText;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getCheckInButtonIcon() {
        return this.checkInButtonIcon;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final EarlyEntryTip getEarlyEntryTip() {
        return this.earlyEntryTip;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MenuMore getMenuMore() {
        return this.menuMore;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NoFacilityView getNoFacilityView() {
        return this.noFacilityView;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VirtualMultipleAAP getVirtualMultipleAAP() {
        return this.virtualMultipleAAP;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreArrivalCheckInToast() {
        return this.preArrivalCheckInToast;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdd() {
        return this.add;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEdit() {
        return this.edit;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDone() {
        return this.done;
    }

    public final MyPlanListPage copy(JoyBlock joyBlock, QRCodeArea qrCodeArea, MenuMore menuMore, NoFacilityView noFacilityView, VirtualMultipleAAP virtualMultipleAAP, String preArrivalCheckInToast, String add, String edit, String done, String cancel, String historyPlanToast, String closePark, String openPark, String moreIcon, String shareIcon, String backgroundImage, String addIcon, String mapIcon, String checkedInIcon, String myCouponDeepLink, String coupon, String checkInAnimation, String checkInFailedToast, String checkInButtonText, String checkInButtonIcon, EarlyEntryTip earlyEntryTip) {
        Intrinsics.checkNotNullParameter(joyBlock, "joyBlock");
        Intrinsics.checkNotNullParameter(qrCodeArea, "qrCodeArea");
        Intrinsics.checkNotNullParameter(menuMore, "menuMore");
        Intrinsics.checkNotNullParameter(noFacilityView, "noFacilityView");
        Intrinsics.checkNotNullParameter(virtualMultipleAAP, "virtualMultipleAAP");
        Intrinsics.checkNotNullParameter(earlyEntryTip, "earlyEntryTip");
        return new MyPlanListPage(joyBlock, qrCodeArea, menuMore, noFacilityView, virtualMultipleAAP, preArrivalCheckInToast, add, edit, done, cancel, historyPlanToast, closePark, openPark, moreIcon, shareIcon, backgroundImage, addIcon, mapIcon, checkedInIcon, myCouponDeepLink, coupon, checkInAnimation, checkInFailedToast, checkInButtonText, checkInButtonIcon, earlyEntryTip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanListPage)) {
            return false;
        }
        MyPlanListPage myPlanListPage = (MyPlanListPage) other;
        return Intrinsics.areEqual(this.joyBlock, myPlanListPage.joyBlock) && Intrinsics.areEqual(this.qrCodeArea, myPlanListPage.qrCodeArea) && Intrinsics.areEqual(this.menuMore, myPlanListPage.menuMore) && Intrinsics.areEqual(this.noFacilityView, myPlanListPage.noFacilityView) && Intrinsics.areEqual(this.virtualMultipleAAP, myPlanListPage.virtualMultipleAAP) && Intrinsics.areEqual(this.preArrivalCheckInToast, myPlanListPage.preArrivalCheckInToast) && Intrinsics.areEqual(this.add, myPlanListPage.add) && Intrinsics.areEqual(this.edit, myPlanListPage.edit) && Intrinsics.areEqual(this.done, myPlanListPage.done) && Intrinsics.areEqual(this.cancel, myPlanListPage.cancel) && Intrinsics.areEqual(this.historyPlanToast, myPlanListPage.historyPlanToast) && Intrinsics.areEqual(this.closePark, myPlanListPage.closePark) && Intrinsics.areEqual(this.openPark, myPlanListPage.openPark) && Intrinsics.areEqual(this.moreIcon, myPlanListPage.moreIcon) && Intrinsics.areEqual(this.shareIcon, myPlanListPage.shareIcon) && Intrinsics.areEqual(this.backgroundImage, myPlanListPage.backgroundImage) && Intrinsics.areEqual(this.addIcon, myPlanListPage.addIcon) && Intrinsics.areEqual(this.mapIcon, myPlanListPage.mapIcon) && Intrinsics.areEqual(this.checkedInIcon, myPlanListPage.checkedInIcon) && Intrinsics.areEqual(this.myCouponDeepLink, myPlanListPage.myCouponDeepLink) && Intrinsics.areEqual(this.coupon, myPlanListPage.coupon) && Intrinsics.areEqual(this.checkInAnimation, myPlanListPage.checkInAnimation) && Intrinsics.areEqual(this.checkInFailedToast, myPlanListPage.checkInFailedToast) && Intrinsics.areEqual(this.checkInButtonText, myPlanListPage.checkInButtonText) && Intrinsics.areEqual(this.checkInButtonIcon, myPlanListPage.checkInButtonIcon) && Intrinsics.areEqual(this.earlyEntryTip, myPlanListPage.earlyEntryTip);
    }

    public final String getAdd() {
        return this.add;
    }

    public final String getAddIcon() {
        return this.addIcon;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getCancel() {
        return this.cancel;
    }

    public final String getCheckInAnimation() {
        return this.checkInAnimation;
    }

    public final String getCheckInButtonIcon() {
        return this.checkInButtonIcon;
    }

    public final String getCheckInButtonText() {
        return this.checkInButtonText;
    }

    public final String getCheckInFailedToast() {
        return this.checkInFailedToast;
    }

    public final String getCheckedInIcon() {
        return this.checkedInIcon;
    }

    public final String getClosePark() {
        return this.closePark;
    }

    public final String getCoupon() {
        return this.coupon;
    }

    public final String getDone() {
        return this.done;
    }

    public final EarlyEntryTip getEarlyEntryTip() {
        return this.earlyEntryTip;
    }

    public final String getEdit() {
        return this.edit;
    }

    public final String getHistoryPlanToast() {
        return this.historyPlanToast;
    }

    public final JoyBlock getJoyBlock() {
        return this.joyBlock;
    }

    public final String getMapIcon() {
        return this.mapIcon;
    }

    public final MenuMore getMenuMore() {
        return this.menuMore;
    }

    public final String getMoreIcon() {
        return this.moreIcon;
    }

    public final String getMyCouponDeepLink() {
        return this.myCouponDeepLink;
    }

    public final NoFacilityView getNoFacilityView() {
        return this.noFacilityView;
    }

    public final String getOpenPark() {
        return this.openPark;
    }

    public final String getPreArrivalCheckInToast() {
        return this.preArrivalCheckInToast;
    }

    public final QRCodeArea getQrCodeArea() {
        return this.qrCodeArea;
    }

    public final String getShareIcon() {
        return this.shareIcon;
    }

    public final VirtualMultipleAAP getVirtualMultipleAAP() {
        return this.virtualMultipleAAP;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.joyBlock.hashCode() * 31) + this.qrCodeArea.hashCode()) * 31) + this.menuMore.hashCode()) * 31) + this.noFacilityView.hashCode()) * 31) + this.virtualMultipleAAP.hashCode()) * 31;
        String str = this.preArrivalCheckInToast;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.add;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.edit;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.done;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cancel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.historyPlanToast;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.closePark;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.openPark;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.moreIcon;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.shareIcon;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.backgroundImage;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.addIcon;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.mapIcon;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.checkedInIcon;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.myCouponDeepLink;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.coupon;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.checkInAnimation;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.checkInFailedToast;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.checkInButtonText;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.checkInButtonIcon;
        return ((iHashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31) + this.earlyEntryTip.hashCode();
    }

    public String toString() {
        return "MyPlanListPage(joyBlock=" + this.joyBlock + ", qrCodeArea=" + this.qrCodeArea + ", menuMore=" + this.menuMore + ", noFacilityView=" + this.noFacilityView + ", virtualMultipleAAP=" + this.virtualMultipleAAP + ", preArrivalCheckInToast=" + this.preArrivalCheckInToast + ", add=" + this.add + ", edit=" + this.edit + ", done=" + this.done + ", cancel=" + this.cancel + ", historyPlanToast=" + this.historyPlanToast + ", closePark=" + this.closePark + ", openPark=" + this.openPark + ", moreIcon=" + this.moreIcon + ", shareIcon=" + this.shareIcon + ", backgroundImage=" + this.backgroundImage + ", addIcon=" + this.addIcon + ", mapIcon=" + this.mapIcon + ", checkedInIcon=" + this.checkedInIcon + ", myCouponDeepLink=" + this.myCouponDeepLink + ", coupon=" + this.coupon + ", checkInAnimation=" + this.checkInAnimation + ", checkInFailedToast=" + this.checkInFailedToast + ", checkInButtonText=" + this.checkInButtonText + ", checkInButtonIcon=" + this.checkInButtonIcon + ", earlyEntryTip=" + this.earlyEntryTip + ")";
    }
}
