package com.disney.wdpro.support.acp.model.navigation;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0013\u0010k\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tHÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0080\u0002\u0010z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010{J\u0013\u0010|\u001a\u00020\u00032\b\u0010}\u001a\u0004\u0018\u00010~HÖ\u0003J\n\u0010\u007f\u001a\u00030\u0080\u0001HÖ\u0001J\n\u0010\u0081\u0001\u001a\u00020\u0007HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010'\"\u0004\b3\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010'\"\u0004\b9\u0010)R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010'\"\u0004\b=\u0010)R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010'\"\u0004\b?\u0010)R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010'\"\u0004\bC\u0010)R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010'\"\u0004\bE\u0010)R \u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010'\"\u0004\bG\u0010)R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010+\"\u0004\bI\u0010-R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0011\u0010N\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010Q\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0011\u0010S\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bT\u0010PR\u0011\u0010U\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bV\u0010'R\u0011\u0010W\u001a\u00020X8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0011\u0010[\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\\\u0010'R\u0011\u0010]\u001a\u00020^8F¢\u0006\u0006\u001a\u0004\b_\u0010`R\u001a\u0010a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010P\"\u0004\bb\u0010cR\u001c\u0010d\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010'\"\u0004\bf\u0010)¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "Ljava/io/Serializable;", "_routeToggleOff", "", "_blockToggleOff", "_needShowOnDetailMap", "title", "", "coordinatePoints", "", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationCoordinate;", "blockPromptTitleString", "blockPromptString", "facilityId", "time", "Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;", "_routeType", "inTimeRouteImage", "routeImage", "routeStartPointImage", "routeEndPointImage", "inTimeRouteStartPointImage", "inTimeRouteEndPointImage", "_operatingTimeType", "impactedFacilities", "operatingTime", "Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;)V", "get_routeToggleOff", "()Ljava/lang/Boolean;", "set_routeToggleOff", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "get_blockToggleOff", "set_blockToggleOff", "get_needShowOnDetailMap", "set_needShowOnDetailMap", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCoordinatePoints", "()Ljava/util/List;", "setCoordinatePoints", "(Ljava/util/List;)V", "getBlockPromptTitleString", "setBlockPromptTitleString", "getBlockPromptString", "setBlockPromptString", "getFacilityId", "setFacilityId", "getTime", "()Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;", "setTime", "(Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;)V", "get_routeType", "set_routeType", "getInTimeRouteImage", "setInTimeRouteImage", "getRouteImage", "setRouteImage", "getRouteStartPointImage", "setRouteStartPointImage", "getRouteEndPointImage", "setRouteEndPointImage", "getInTimeRouteStartPointImage", "setInTimeRouteStartPointImage", "getInTimeRouteEndPointImage", "setInTimeRouteEndPointImage", "get_operatingTimeType", "set_operatingTimeType", "getImpactedFacilities", "setImpactedFacilities", "getOperatingTime", "()Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;", "setOperatingTime", "(Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;)V", "routeToggleOff", "getRouteToggleOff", "()Z", "blockToggleOff", "getBlockToggleOff", "needShowOnDetailMap", "getNeedShowOnDetailMap", "routeType", "getRouteType", "routeTypeEnum", "Lcom/disney/wdpro/support/acp/model/navigation/RouteTypeEnum;", "getRouteTypeEnum", "()Lcom/disney/wdpro/support/acp/model/navigation/RouteTypeEnum;", "operatingTimeType", "getOperatingTimeType", "operatingTimeEnum", "Lcom/disney/wdpro/support/acp/model/navigation/OperatingTimeEnum;", "getOperatingTimeEnum", "()Lcom/disney/wdpro/support/acp/model/navigation/OperatingTimeEnum;", "isParadeGoing", "setParadeGoing", "(Z)V", "displayImage", "getDisplayImage", "setDisplayImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;)Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NavigationRouteItem implements Serializable {

    @SerializedName("blockToggleOff")
    private Boolean _blockToggleOff;

    @SerializedName("needShowOnDetailMap")
    private Boolean _needShowOnDetailMap;

    @SerializedName("operatingTimeType")
    private String _operatingTimeType;

    @SerializedName("routeToggleOff")
    private Boolean _routeToggleOff;

    @SerializedName("routeType")
    private String _routeType;
    private String blockPromptString;
    private String blockPromptTitleString;
    private List<NavigationCoordinate> coordinatePoints;
    private String displayImage;
    private String facilityId;
    private List<String> impactedFacilities;
    private String inTimeRouteEndPointImage;
    private String inTimeRouteImage;
    private String inTimeRouteStartPointImage;
    private boolean isParadeGoing;
    private OperatingTime operatingTime;
    private String routeEndPointImage;
    private String routeImage;
    private String routeStartPointImage;
    private RouteTime time;
    private String title;

    public NavigationRouteItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public NavigationRouteItem(Boolean bool, Boolean bool2, Boolean bool3, String str, List<NavigationCoordinate> list, String str2, String str3, String str4, RouteTime routeTime, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List<String> list2, OperatingTime operatingTime) {
        this._routeToggleOff = bool;
        this._blockToggleOff = bool2;
        this._needShowOnDetailMap = bool3;
        this.title = str;
        this.coordinatePoints = list;
        this.blockPromptTitleString = str2;
        this.blockPromptString = str3;
        this.facilityId = str4;
        this.time = routeTime;
        this._routeType = str5;
        this.inTimeRouteImage = str6;
        this.routeImage = str7;
        this.routeStartPointImage = str8;
        this.routeEndPointImage = str9;
        this.inTimeRouteStartPointImage = str10;
        this.inTimeRouteEndPointImage = str11;
        this._operatingTimeType = str12;
        this.impactedFacilities = list2;
        this.operatingTime = operatingTime;
    }

    public /* synthetic */ NavigationRouteItem(Boolean bool, Boolean bool2, Boolean bool3, String str, List list, String str2, String str3, String str4, RouteTime routeTime, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list2, OperatingTime operatingTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : routeTime, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : str10, (i & 32768) != 0 ? null : str11, (i & 65536) != 0 ? null : str12, (i & 131072) != 0 ? null : list2, (i & 262144) != 0 ? null : operatingTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationRouteItem copy$default(NavigationRouteItem navigationRouteItem, Boolean bool, Boolean bool2, Boolean bool3, String str, List list, String str2, String str3, String str4, RouteTime routeTime, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list2, OperatingTime operatingTime, int i, Object obj) {
        OperatingTime operatingTime2;
        List list3;
        Boolean bool4 = (i & 1) != 0 ? navigationRouteItem._routeToggleOff : bool;
        Boolean bool5 = (i & 2) != 0 ? navigationRouteItem._blockToggleOff : bool2;
        Boolean bool6 = (i & 4) != 0 ? navigationRouteItem._needShowOnDetailMap : bool3;
        String str13 = (i & 8) != 0 ? navigationRouteItem.title : str;
        List list4 = (i & 16) != 0 ? navigationRouteItem.coordinatePoints : list;
        String str14 = (i & 32) != 0 ? navigationRouteItem.blockPromptTitleString : str2;
        String str15 = (i & 64) != 0 ? navigationRouteItem.blockPromptString : str3;
        String str16 = (i & 128) != 0 ? navigationRouteItem.facilityId : str4;
        RouteTime routeTime2 = (i & 256) != 0 ? navigationRouteItem.time : routeTime;
        String str17 = (i & 512) != 0 ? navigationRouteItem._routeType : str5;
        String str18 = (i & 1024) != 0 ? navigationRouteItem.inTimeRouteImage : str6;
        String str19 = (i & 2048) != 0 ? navigationRouteItem.routeImage : str7;
        String str20 = (i & 4096) != 0 ? navigationRouteItem.routeStartPointImage : str8;
        String str21 = (i & 8192) != 0 ? navigationRouteItem.routeEndPointImage : str9;
        Boolean bool7 = bool4;
        String str22 = (i & 16384) != 0 ? navigationRouteItem.inTimeRouteStartPointImage : str10;
        String str23 = (i & 32768) != 0 ? navigationRouteItem.inTimeRouteEndPointImage : str11;
        String str24 = (i & 65536) != 0 ? navigationRouteItem._operatingTimeType : str12;
        List list5 = (i & 131072) != 0 ? navigationRouteItem.impactedFacilities : list2;
        if ((i & 262144) != 0) {
            list3 = list5;
            operatingTime2 = navigationRouteItem.operatingTime;
        } else {
            operatingTime2 = operatingTime;
            list3 = list5;
        }
        return navigationRouteItem.copy(bool7, bool5, bool6, str13, list4, str14, str15, str16, routeTime2, str17, str18, str19, str20, str21, str22, str23, str24, list3, operatingTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean get_routeToggleOff() {
        return this._routeToggleOff;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String get_routeType() {
        return this._routeType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInTimeRouteImage() {
        return this.inTimeRouteImage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRouteImage() {
        return this.routeImage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRouteStartPointImage() {
        return this.routeStartPointImage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRouteEndPointImage() {
        return this.routeEndPointImage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getInTimeRouteStartPointImage() {
        return this.inTimeRouteStartPointImage;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getInTimeRouteEndPointImage() {
        return this.inTimeRouteEndPointImage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String get_operatingTimeType() {
        return this._operatingTimeType;
    }

    public final List<String> component18() {
        return this.impactedFacilities;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final OperatingTime getOperatingTime() {
        return this.operatingTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean get_blockToggleOff() {
        return this._blockToggleOff;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean get_needShowOnDetailMap() {
        return this._needShowOnDetailMap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<NavigationCoordinate> component5() {
        return this.coordinatePoints;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBlockPromptTitleString() {
        return this.blockPromptTitleString;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBlockPromptString() {
        return this.blockPromptString;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RouteTime getTime() {
        return this.time;
    }

    public final NavigationRouteItem copy(Boolean _routeToggleOff, Boolean _blockToggleOff, Boolean _needShowOnDetailMap, String title, List<NavigationCoordinate> coordinatePoints, String blockPromptTitleString, String blockPromptString, String facilityId, RouteTime time, String _routeType, String inTimeRouteImage, String routeImage, String routeStartPointImage, String routeEndPointImage, String inTimeRouteStartPointImage, String inTimeRouteEndPointImage, String _operatingTimeType, List<String> impactedFacilities, OperatingTime operatingTime) {
        return new NavigationRouteItem(_routeToggleOff, _blockToggleOff, _needShowOnDetailMap, title, coordinatePoints, blockPromptTitleString, blockPromptString, facilityId, time, _routeType, inTimeRouteImage, routeImage, routeStartPointImage, routeEndPointImage, inTimeRouteStartPointImage, inTimeRouteEndPointImage, _operatingTimeType, impactedFacilities, operatingTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationRouteItem)) {
            return false;
        }
        NavigationRouteItem navigationRouteItem = (NavigationRouteItem) other;
        return Intrinsics.areEqual(this._routeToggleOff, navigationRouteItem._routeToggleOff) && Intrinsics.areEqual(this._blockToggleOff, navigationRouteItem._blockToggleOff) && Intrinsics.areEqual(this._needShowOnDetailMap, navigationRouteItem._needShowOnDetailMap) && Intrinsics.areEqual(this.title, navigationRouteItem.title) && Intrinsics.areEqual(this.coordinatePoints, navigationRouteItem.coordinatePoints) && Intrinsics.areEqual(this.blockPromptTitleString, navigationRouteItem.blockPromptTitleString) && Intrinsics.areEqual(this.blockPromptString, navigationRouteItem.blockPromptString) && Intrinsics.areEqual(this.facilityId, navigationRouteItem.facilityId) && Intrinsics.areEqual(this.time, navigationRouteItem.time) && Intrinsics.areEqual(this._routeType, navigationRouteItem._routeType) && Intrinsics.areEqual(this.inTimeRouteImage, navigationRouteItem.inTimeRouteImage) && Intrinsics.areEqual(this.routeImage, navigationRouteItem.routeImage) && Intrinsics.areEqual(this.routeStartPointImage, navigationRouteItem.routeStartPointImage) && Intrinsics.areEqual(this.routeEndPointImage, navigationRouteItem.routeEndPointImage) && Intrinsics.areEqual(this.inTimeRouteStartPointImage, navigationRouteItem.inTimeRouteStartPointImage) && Intrinsics.areEqual(this.inTimeRouteEndPointImage, navigationRouteItem.inTimeRouteEndPointImage) && Intrinsics.areEqual(this._operatingTimeType, navigationRouteItem._operatingTimeType) && Intrinsics.areEqual(this.impactedFacilities, navigationRouteItem.impactedFacilities) && Intrinsics.areEqual(this.operatingTime, navigationRouteItem.operatingTime);
    }

    public final String getBlockPromptString() {
        return this.blockPromptString;
    }

    public final String getBlockPromptTitleString() {
        return this.blockPromptTitleString;
    }

    public final boolean getBlockToggleOff() {
        Boolean bool = this._blockToggleOff;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final List<NavigationCoordinate> getCoordinatePoints() {
        return this.coordinatePoints;
    }

    public final String getDisplayImage() {
        return this.displayImage;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final List<String> getImpactedFacilities() {
        return this.impactedFacilities;
    }

    public final String getInTimeRouteEndPointImage() {
        return this.inTimeRouteEndPointImage;
    }

    public final String getInTimeRouteImage() {
        return this.inTimeRouteImage;
    }

    public final String getInTimeRouteStartPointImage() {
        return this.inTimeRouteStartPointImage;
    }

    public final boolean getNeedShowOnDetailMap() {
        Boolean bool = this._needShowOnDetailMap;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final OperatingTime getOperatingTime() {
        return this.operatingTime;
    }

    public final OperatingTimeEnum getOperatingTimeEnum() {
        return OperatingTimeEnum.INSTANCE.from(getOperatingTimeType());
    }

    public final String getOperatingTimeType() {
        String str = this._operatingTimeType;
        return str == null ? "" : str;
    }

    public final String getRouteEndPointImage() {
        return this.routeEndPointImage;
    }

    public final String getRouteImage() {
        return this.routeImage;
    }

    public final String getRouteStartPointImage() {
        return this.routeStartPointImage;
    }

    public final boolean getRouteToggleOff() {
        Boolean bool = this._routeToggleOff;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String getRouteType() {
        String str = this._routeType;
        return str == null ? "" : str;
    }

    public final RouteTypeEnum getRouteTypeEnum() {
        return RouteTypeEnum.INSTANCE.from(getRouteType());
    }

    public final RouteTime getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean get_blockToggleOff() {
        return this._blockToggleOff;
    }

    public final Boolean get_needShowOnDetailMap() {
        return this._needShowOnDetailMap;
    }

    public final String get_operatingTimeType() {
        return this._operatingTimeType;
    }

    public final Boolean get_routeToggleOff() {
        return this._routeToggleOff;
    }

    public final String get_routeType() {
        return this._routeType;
    }

    public int hashCode() {
        Boolean bool = this._routeToggleOff;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this._blockToggleOff;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this._needShowOnDetailMap;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<NavigationCoordinate> list = this.coordinatePoints;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.blockPromptTitleString;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.blockPromptString;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        RouteTime routeTime = this.time;
        int iHashCode9 = (iHashCode8 + (routeTime == null ? 0 : routeTime.hashCode())) * 31;
        String str5 = this._routeType;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.inTimeRouteImage;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.routeImage;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.routeStartPointImage;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.routeEndPointImage;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.inTimeRouteStartPointImage;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.inTimeRouteEndPointImage;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this._operatingTimeType;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<String> list2 = this.impactedFacilities;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        OperatingTime operatingTime = this.operatingTime;
        return iHashCode18 + (operatingTime != null ? operatingTime.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isParadeGoing, reason: from getter */
    public final boolean getIsParadeGoing() {
        return this.isParadeGoing;
    }

    public final void setBlockPromptString(String str) {
        this.blockPromptString = str;
    }

    public final void setBlockPromptTitleString(String str) {
        this.blockPromptTitleString = str;
    }

    public final void setCoordinatePoints(List<NavigationCoordinate> list) {
        this.coordinatePoints = list;
    }

    public final void setDisplayImage(String str) {
        this.displayImage = str;
    }

    public final void setFacilityId(String str) {
        this.facilityId = str;
    }

    public final void setImpactedFacilities(List<String> list) {
        this.impactedFacilities = list;
    }

    public final void setInTimeRouteEndPointImage(String str) {
        this.inTimeRouteEndPointImage = str;
    }

    public final void setInTimeRouteImage(String str) {
        this.inTimeRouteImage = str;
    }

    public final void setInTimeRouteStartPointImage(String str) {
        this.inTimeRouteStartPointImage = str;
    }

    public final void setOperatingTime(OperatingTime operatingTime) {
        this.operatingTime = operatingTime;
    }

    public final void setParadeGoing(boolean z) {
        this.isParadeGoing = z;
    }

    public final void setRouteEndPointImage(String str) {
        this.routeEndPointImage = str;
    }

    public final void setRouteImage(String str) {
        this.routeImage = str;
    }

    public final void setRouteStartPointImage(String str) {
        this.routeStartPointImage = str;
    }

    public final void setTime(RouteTime routeTime) {
        this.time = routeTime;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void set_blockToggleOff(Boolean bool) {
        this._blockToggleOff = bool;
    }

    public final void set_needShowOnDetailMap(Boolean bool) {
        this._needShowOnDetailMap = bool;
    }

    public final void set_operatingTimeType(String str) {
        this._operatingTimeType = str;
    }

    public final void set_routeToggleOff(Boolean bool) {
        this._routeToggleOff = bool;
    }

    public final void set_routeType(String str) {
        this._routeType = str;
    }

    public String toString() {
        return "NavigationRouteItem(_routeToggleOff=" + this._routeToggleOff + ", _blockToggleOff=" + this._blockToggleOff + ", _needShowOnDetailMap=" + this._needShowOnDetailMap + ", title=" + this.title + ", coordinatePoints=" + this.coordinatePoints + ", blockPromptTitleString=" + this.blockPromptTitleString + ", blockPromptString=" + this.blockPromptString + ", facilityId=" + this.facilityId + ", time=" + this.time + ", _routeType=" + this._routeType + ", inTimeRouteImage=" + this.inTimeRouteImage + ", routeImage=" + this.routeImage + ", routeStartPointImage=" + this.routeStartPointImage + ", routeEndPointImage=" + this.routeEndPointImage + ", inTimeRouteStartPointImage=" + this.inTimeRouteStartPointImage + ", inTimeRouteEndPointImage=" + this.inTimeRouteEndPointImage + ", _operatingTimeType=" + this._operatingTimeType + ", impactedFacilities=" + this.impactedFacilities + ", operatingTime=" + this.operatingTime + ")";
    }
}
