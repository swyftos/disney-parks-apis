package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.views.h0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001Bñ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\f\u001a\u00020\u0004\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0003\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00103J\u0010\u00105\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010#Jø\u0001\u0010<\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0003\u0010\f\u001a\u00020\u00042\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0003\u0010\u0018\u001a\u00020\u00172\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0003\u0010\u001c\u001a\u00020\u001b2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b>\u0010#J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010E\u001a\u00020D2\b\u0010C\u001a\u0004\u0018\u00010BHÖ\u0003¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010I\u001a\u0004\bJ\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010I\u001a\u0004\bK\u0010#R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010I\u001a\u0004\bL\u0010#R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010I\u001a\u0004\bM\u0010#R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bN\u0010#R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010I\u001a\u0004\bO\u0010#R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bP\u0010#R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010I\u001a\u0004\bQ\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010I\u001a\u0004\bR\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bS\u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010I\u001a\u0004\bT\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bU\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010I\u001a\u0004\bV\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010W\u001a\u0004\bX\u00101R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010Y\u001a\u0004\bZ\u00103R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010Y\u001a\u0004\b[\u00103R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\\\u001a\u0004\b]\u00106R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010^\u001a\u0004\b_\u00108R\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010`\u001a\u0004\ba\u0010:R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010I\u001a\u0004\bb\u0010#R\u001a\u0010d\u001a\u00020c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", ModelsKt.CANCEL_MODULE_ID, "", "dynamicModuleId", "sourceGroupId", "headerIconId", "backgroundGradientStart", "backgroundGradientEnd", "backgroundImageUrl", "header", CBSpecialEventsConstants.TITLE, "descriptionIconId", "firstLineDescription", "firstLineBoldDescription", "secondLineDescription", "secondLineDescriptionBold", "Lcom/disney/wdpro/support/views/h0;", "secondaryButtonStyle", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTA", "secondaryCTA", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/h0;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)V", "component1", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Lcom/disney/wdpro/support/views/h0;", "component16", "()Lcom/disney/wdpro/support/dashboard/CTA;", "component17", "component18", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "component19", "()Lcom/disney/wdpro/support/dashboard/Text;", "component20", "()J", "component21", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/h0;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "getHeaderIconId", "getBackgroundGradientStart", "getBackgroundGradientEnd", "getBackgroundImageUrl", "getHeader", "getTitle", "getDescriptionIconId", "getFirstLineDescription", "getFirstLineBoldDescription", "getSecondLineDescription", "getSecondLineDescriptionBold", "Lcom/disney/wdpro/support/views/h0;", "getSecondaryButtonStyle", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTA", "getSecondaryCTA", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "J", "getUpdatedAt", "getAnalyticsListValue", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderUpcomingVirtualQueueCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String backgroundGradientEnd;

    @NotNull
    private final String backgroundGradientStart;

    @NotNull
    private final String backgroundImageUrl;

    @Nullable
    private final String descriptionIconId;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final String firstLineBoldDescription;

    @Nullable
    private final String firstLineDescription;

    @NotNull
    private final String header;

    @NotNull
    private final String headerIconId;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCTA;

    @Nullable
    private final String secondLineDescription;

    @Nullable
    private final String secondLineDescriptionBold;

    @Nullable
    private final h0 secondaryButtonStyle;

    @Nullable
    private final CTA secondaryCTA;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private final CardItem.Template templateType;

    @NotNull
    private final String title;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public RecommenderUpcomingVirtualQueueCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("headerIconId") @NotNull String str3, @JsonProperty("backgroundGradientStart") @NotNull String str4, @JsonProperty("backgroundGradientEnd") @NotNull String str5, @JsonProperty("backgroundImageUrl") @NotNull String str6, @JsonProperty("header") @NotNull String str7, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String str8, @JsonProperty("descriptionIconId") @Nullable String str9, @JsonProperty("firstLineDescription") @Nullable String str10, @JsonProperty("firstLineBoldDescription") @Nullable String str11, @JsonProperty("secondLineDescription") @Nullable String str12, @JsonProperty("secondLineDescriptionBold") @Nullable String str13, @JsonProperty("secondaryButtonStyle") @Nullable h0 h0Var, @JsonProperty("primaryCTA") @Nullable CTA cta, @JsonProperty("secondaryCTA") @Nullable CTA cta2, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str14) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(str3, "headerIconId");
        Intrinsics.checkNotNullParameter(str4, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(str5, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(str6, "backgroundImageUrl");
        Intrinsics.checkNotNullParameter(str7, "header");
        Intrinsics.checkNotNullParameter(str8, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(feature, "feature");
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
        this.secondaryButtonStyle = h0Var;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.feature = feature;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str14;
        this.templateType = CardItem.Template.UPCOMING_VIRTUAL_QUEUE;
    }

    public static /* synthetic */ RecommenderUpcomingVirtualQueueCardItem copy$default(RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem, CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, h0 h0Var, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, Object obj) {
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
        h0 h0Var2 = (i & 16384) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle : h0Var;
        CTA cta3 = (i & 32768) != 0 ? recommenderUpcomingVirtualQueueCardItem.primaryCTA : cta;
        CTA cta4 = (i & 65536) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryCTA : cta2;
        CardItem.Feature feature2 = (i & 131072) != 0 ? recommenderUpcomingVirtualQueueCardItem.feature : feature;
        Text text2 = (i & 262144) != 0 ? recommenderUpcomingVirtualQueueCardItem.moduleName : text;
        h0 h0Var3 = h0Var2;
        long j3 = (i & 524288) != 0 ? recommenderUpcomingVirtualQueueCardItem.updatedAt : j;
        if ((i & 1048576) != 0) {
            j2 = j3;
            str15 = recommenderUpcomingVirtualQueueCardItem.analyticsListValue;
        } else {
            str15 = str14;
            j2 = j3;
        }
        return recommenderUpcomingVirtualQueueCardItem.copy(module3, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, h0Var3, cta3, cta4, feature2, text2, j2, str15);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final h0 getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final RecommenderUpcomingVirtualQueueCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("headerIconId") @NotNull String headerIconId, @JsonProperty("backgroundGradientStart") @NotNull String backgroundGradientStart, @JsonProperty("backgroundGradientEnd") @NotNull String backgroundGradientEnd, @JsonProperty("backgroundImageUrl") @NotNull String backgroundImageUrl, @JsonProperty("header") @NotNull String header, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String title, @JsonProperty("descriptionIconId") @Nullable String descriptionIconId, @JsonProperty("firstLineDescription") @Nullable String firstLineDescription, @JsonProperty("firstLineBoldDescription") @Nullable String firstLineBoldDescription, @JsonProperty("secondLineDescription") @Nullable String secondLineDescription, @JsonProperty("secondLineDescriptionBold") @Nullable String secondLineDescriptionBold, @JsonProperty("secondaryButtonStyle") @Nullable h0 secondaryButtonStyle, @JsonProperty("primaryCTA") @Nullable CTA primaryCTA, @JsonProperty("secondaryCTA") @Nullable CTA secondaryCTA, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(headerIconId, "headerIconId");
        Intrinsics.checkNotNullParameter(backgroundGradientStart, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(backgroundGradientEnd, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(backgroundImageUrl, "backgroundImageUrl");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new RecommenderUpcomingVirtualQueueCardItem(moduleId, dynamicModuleId, sourceGroupId, headerIconId, backgroundGradientStart, backgroundGradientEnd, backgroundImageUrl, header, title, descriptionIconId, firstLineDescription, firstLineBoldDescription, secondLineDescription, secondLineDescriptionBold, secondaryButtonStyle, primaryCTA, secondaryCTA, feature, moduleName, updatedAt, analyticsListValue);
    }

    public boolean equals(@Nullable Object other) {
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
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @NotNull
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @NotNull
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @Nullable
    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    @Nullable
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    @Nullable
    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    @Nullable
    public final h0 getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    @Nullable
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @NotNull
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
        h0 h0Var = this.secondaryButtonStyle;
        int iHashCode8 = (iHashCode7 + (h0Var == null ? 0 : h0Var.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode10 = (((iHashCode9 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.feature.hashCode()) * 31;
        Text text = this.moduleName;
        int iHashCode11 = (((iHashCode10 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str7 = this.analyticsListValue;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderUpcomingVirtualQueueCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", headerIconId=" + this.headerIconId + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", backgroundImageUrl=" + this.backgroundImageUrl + ", header=" + this.header + ", title=" + this.title + ", descriptionIconId=" + this.descriptionIconId + ", firstLineDescription=" + this.firstLineDescription + ", firstLineBoldDescription=" + this.firstLineBoldDescription + ", secondLineDescription=" + this.secondLineDescription + ", secondLineDescriptionBold=" + this.secondLineDescriptionBold + ", secondaryButtonStyle=" + this.secondaryButtonStyle + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", feature=" + this.feature + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ")";
    }

    public /* synthetic */ RecommenderUpcomingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, h0 h0Var, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & 16384) != 0 ? h0.regular : h0Var, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, (131072 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, text, j, (i & 1048576) != 0 ? null : str14);
    }
}
