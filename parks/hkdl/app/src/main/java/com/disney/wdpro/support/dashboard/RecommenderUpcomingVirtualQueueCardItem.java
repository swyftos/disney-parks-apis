package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.views.g0;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.HubData;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001Bñ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\f\u001a\u00020\u0004\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0003\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00103J\u0010\u00105\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010#Jø\u0001\u0010<\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0003\u0010\f\u001a\u00020\u00042\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0003\u0010\u0018\u001a\u00020\u00172\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0003\u0010\u001c\u001a\u00020\u001b2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b>\u0010#J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010E\u001a\u00020D2\b\u0010C\u001a\u0004\u0018\u00010BHÖ\u0003¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010I\u001a\u0004\bJ\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010I\u001a\u0004\bK\u0010#R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010I\u001a\u0004\bL\u0010#R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010I\u001a\u0004\bM\u0010#R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bN\u0010#R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010I\u001a\u0004\bO\u0010#R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bP\u0010#R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010I\u001a\u0004\bQ\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010I\u001a\u0004\bR\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bS\u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010I\u001a\u0004\bT\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bU\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010I\u001a\u0004\bV\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010W\u001a\u0004\bX\u00101R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010Y\u001a\u0004\bZ\u00103R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010Y\u001a\u0004\b[\u00103R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\\\u001a\u0004\b]\u00106R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010^\u001a\u0004\b_\u00108R\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010`\u001a\u0004\ba\u0010:R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010I\u001a\u0004\bb\u0010#R\u001a\u0010d\u001a\u00020c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", ModelsKt.CANCEL_MODULE_ID, "", "dynamicModuleId", "sourceGroupId", "headerIconId", "backgroundGradientStart", "backgroundGradientEnd", HubData.BACKGROUND_IMAGE_KEY, "header", "title", "descriptionIconId", "firstLineDescription", "firstLineBoldDescription", "secondLineDescription", "secondLineDescriptionBold", "Lcom/disney/wdpro/support/views/g0;", "secondaryButtonStyle", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTA", "secondaryCTA", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", UserApiClientImpl.PARAM_EPC_FEATURE_KEY, "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/g0;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)V", "component1", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Lcom/disney/wdpro/support/views/g0;", "component16", "()Lcom/disney/wdpro/support/dashboard/CTA;", "component17", "component18", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "component19", "()Lcom/disney/wdpro/support/dashboard/Text;", "component20", "()J", "component21", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/g0;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "getHeaderIconId", "getBackgroundGradientStart", "getBackgroundGradientEnd", "getBackgroundImageUrl", "getHeader", "getTitle", "getDescriptionIconId", "getFirstLineDescription", "getFirstLineBoldDescription", "getSecondLineDescription", "getSecondLineDescriptionBold", "Lcom/disney/wdpro/support/views/g0;", "getSecondaryButtonStyle", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTA", "getSecondaryCTA", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "J", "getUpdatedAt", "getAnalyticsListValue", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderUpcomingVirtualQueueCardItem extends CardItem {
    public static final int $stable = 8;
    private final String analyticsListValue;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private final String backgroundImageUrl;
    private final String descriptionIconId;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String firstLineBoldDescription;
    private final String firstLineDescription;
    private final String header;
    private final String headerIconId;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCTA;
    private final String secondLineDescription;
    private final String secondLineDescriptionBold;
    private final g0 secondaryButtonStyle;
    private final CTA secondaryCTA;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final String title;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public RecommenderUpcomingVirtualQueueCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module module, @JsonProperty("dynamicModuleId") String str, @JsonProperty("sourceGroupId") String str2, @JsonProperty("headerIconId") String str3, @JsonProperty("backgroundGradientStart") String str4, @JsonProperty("backgroundGradientEnd") String str5, @JsonProperty(HubData.BACKGROUND_IMAGE_KEY) String str6, @JsonProperty("header") String str7, @JsonProperty("title") String str8, @JsonProperty("descriptionIconId") String str9, @JsonProperty("firstLineDescription") String str10, @JsonProperty("firstLineBoldDescription") String str11, @JsonProperty("secondLineDescription") String str12, @JsonProperty("secondLineDescriptionBold") String str13, @JsonProperty("secondaryButtonStyle") g0 g0Var, @JsonProperty("primaryCTA") CTA cta, @JsonProperty("secondaryCTA") CTA cta2, @JsonProperty(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) CardItem.Feature feature, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") String str14) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(str3, "headerIconId");
        Intrinsics.checkNotNullParameter(str4, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(str5, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(str6, HubData.BACKGROUND_IMAGE_KEY);
        Intrinsics.checkNotNullParameter(str7, "header");
        Intrinsics.checkNotNullParameter(str8, "title");
        Intrinsics.checkNotNullParameter(feature, UserApiClientImpl.PARAM_EPC_FEATURE_KEY);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.headerIconId = str3;
        this.backgroundGradientStart = str4;
        this.backgroundGradientEnd = str5;
        this.backgroundImageUrl = str6;
        this.header = str7;
        this.title = str8;
        this.descriptionIconId = str9;
        this.firstLineDescription = str10;
        this.firstLineBoldDescription = str11;
        this.secondLineDescription = str12;
        this.secondLineDescriptionBold = str13;
        this.secondaryButtonStyle = g0Var;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.feature = feature;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str14;
        this.templateType = CardItem.Template.UPCOMING_VIRTUAL_QUEUE;
    }

    public static /* synthetic */ RecommenderUpcomingVirtualQueueCardItem copy$default(RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem, CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, g0 g0Var, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, Object obj) {
        String str15;
        long j2;
        CardItem.Module module2 = (i & 1) != 0 ? recommenderUpcomingVirtualQueueCardItem.moduleId : module;
        String str16 = (i & 2) != 0 ? recommenderUpcomingVirtualQueueCardItem.dynamicModuleId : str;
        String str17 = (i & 4) != 0 ? recommenderUpcomingVirtualQueueCardItem.sourceGroupId : str2;
        String str18 = (i & 8) != 0 ? recommenderUpcomingVirtualQueueCardItem.headerIconId : str3;
        String str19 = (i & 16) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundGradientStart : str4;
        String str20 = (i & 32) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundGradientEnd : str5;
        String str21 = (i & 64) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundImageUrl : str6;
        String str22 = (i & 128) != 0 ? recommenderUpcomingVirtualQueueCardItem.header : str7;
        String str23 = (i & 256) != 0 ? recommenderUpcomingVirtualQueueCardItem.title : str8;
        String str24 = (i & 512) != 0 ? recommenderUpcomingVirtualQueueCardItem.descriptionIconId : str9;
        String str25 = (i & 1024) != 0 ? recommenderUpcomingVirtualQueueCardItem.firstLineDescription : str10;
        String str26 = (i & 2048) != 0 ? recommenderUpcomingVirtualQueueCardItem.firstLineBoldDescription : str11;
        String str27 = (i & 4096) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondLineDescription : str12;
        String str28 = (i & 8192) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondLineDescriptionBold : str13;
        CardItem.Module module3 = module2;
        g0 g0Var2 = (i & 16384) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle : g0Var;
        CTA cta3 = (i & 32768) != 0 ? recommenderUpcomingVirtualQueueCardItem.primaryCTA : cta;
        CTA cta4 = (i & 65536) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryCTA : cta2;
        CardItem.Feature feature2 = (i & 131072) != 0 ? recommenderUpcomingVirtualQueueCardItem.feature : feature;
        Text text2 = (i & 262144) != 0 ? recommenderUpcomingVirtualQueueCardItem.moduleName : text;
        g0 g0Var3 = g0Var2;
        long j3 = (i & 524288) != 0 ? recommenderUpcomingVirtualQueueCardItem.updatedAt : j;
        if ((i & 1048576) != 0) {
            j2 = j3;
            str15 = recommenderUpcomingVirtualQueueCardItem.analyticsListValue;
        } else {
            str15 = str14;
            j2 = j3;
        }
        return recommenderUpcomingVirtualQueueCardItem.copy(module3, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, g0Var3, cta3, cta4, feature2, text2, j2, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final g0 getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final RecommenderUpcomingVirtualQueueCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module moduleId, @JsonProperty("dynamicModuleId") String dynamicModuleId, @JsonProperty("sourceGroupId") String sourceGroupId, @JsonProperty("headerIconId") String headerIconId, @JsonProperty("backgroundGradientStart") String backgroundGradientStart, @JsonProperty("backgroundGradientEnd") String backgroundGradientEnd, @JsonProperty(HubData.BACKGROUND_IMAGE_KEY) String backgroundImageUrl, @JsonProperty("header") String header, @JsonProperty("title") String title, @JsonProperty("descriptionIconId") String descriptionIconId, @JsonProperty("firstLineDescription") String firstLineDescription, @JsonProperty("firstLineBoldDescription") String firstLineBoldDescription, @JsonProperty("secondLineDescription") String secondLineDescription, @JsonProperty("secondLineDescriptionBold") String secondLineDescriptionBold, @JsonProperty("secondaryButtonStyle") g0 secondaryButtonStyle, @JsonProperty("primaryCTA") CTA primaryCTA, @JsonProperty("secondaryCTA") CTA secondaryCTA, @JsonProperty(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) CardItem.Feature feature, @JsonProperty("moduleName") Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") String analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(headerIconId, "headerIconId");
        Intrinsics.checkNotNullParameter(backgroundGradientStart, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(backgroundGradientEnd, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(backgroundImageUrl, HubData.BACKGROUND_IMAGE_KEY);
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(feature, UserApiClientImpl.PARAM_EPC_FEATURE_KEY);
        return new RecommenderUpcomingVirtualQueueCardItem(moduleId, dynamicModuleId, sourceGroupId, headerIconId, backgroundGradientStart, backgroundGradientEnd, backgroundImageUrl, header, title, descriptionIconId, firstLineDescription, firstLineBoldDescription, secondLineDescription, secondLineDescriptionBold, secondaryButtonStyle, primaryCTA, secondaryCTA, feature, moduleName, updatedAt, analyticsListValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderUpcomingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem = (RecommenderUpcomingVirtualQueueCardItem) other;
        return this.moduleId == recommenderUpcomingVirtualQueueCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, recommenderUpcomingVirtualQueueCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, recommenderUpcomingVirtualQueueCardItem.sourceGroupId) && Intrinsics.areEqual(this.headerIconId, recommenderUpcomingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.backgroundGradientStart, recommenderUpcomingVirtualQueueCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, recommenderUpcomingVirtualQueueCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.backgroundImageUrl, recommenderUpcomingVirtualQueueCardItem.backgroundImageUrl) && Intrinsics.areEqual(this.header, recommenderUpcomingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderUpcomingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.descriptionIconId, recommenderUpcomingVirtualQueueCardItem.descriptionIconId) && Intrinsics.areEqual(this.firstLineDescription, recommenderUpcomingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderUpcomingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderUpcomingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineDescriptionBold, recommenderUpcomingVirtualQueueCardItem.secondLineDescriptionBold) && this.secondaryButtonStyle == recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.primaryCTA, recommenderUpcomingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderUpcomingVirtualQueueCardItem.secondaryCTA) && this.feature == recommenderUpcomingVirtualQueueCardItem.feature && Intrinsics.areEqual(this.moduleName, recommenderUpcomingVirtualQueueCardItem.moduleName) && this.updatedAt == recommenderUpcomingVirtualQueueCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, recommenderUpcomingVirtualQueueCardItem.analyticsListValue);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    public final g0 getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.headerIconId.hashCode()) * 31) + this.backgroundGradientStart.hashCode()) * 31) + this.backgroundGradientEnd.hashCode()) * 31) + this.backgroundImageUrl.hashCode()) * 31) + this.header.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str2 = this.descriptionIconId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstLineDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstLineBoldDescription;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondLineDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.secondLineDescriptionBold;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        g0 g0Var = this.secondaryButtonStyle;
        int iHashCode8 = (iHashCode7 + (g0Var == null ? 0 : g0Var.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode10 = (((iHashCode9 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.feature.hashCode()) * 31;
        Text text = this.moduleName;
        int iHashCode11 = (((iHashCode10 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str7 = this.analyticsListValue;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "RecommenderUpcomingVirtualQueueCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", headerIconId=" + this.headerIconId + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", backgroundImageUrl=" + this.backgroundImageUrl + ", header=" + this.header + ", title=" + this.title + ", descriptionIconId=" + this.descriptionIconId + ", firstLineDescription=" + this.firstLineDescription + ", firstLineBoldDescription=" + this.firstLineBoldDescription + ", secondLineDescription=" + this.secondLineDescription + ", secondLineDescriptionBold=" + this.secondLineDescriptionBold + ", secondaryButtonStyle=" + this.secondaryButtonStyle + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", feature=" + this.feature + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ")";
    }

    public /* synthetic */ RecommenderUpcomingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, g0 g0Var, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & 16384) != 0 ? g0.regular : g0Var, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, (131072 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, text, j, (i & 1048576) != 0 ? null : str14);
    }
}
