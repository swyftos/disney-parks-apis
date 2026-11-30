package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0002\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010$J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010$J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010$J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010$J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010$J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0012\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010$J\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u0010$J\u0012\u00103\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b5\u00104J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010$J\u0010\u00107\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b=\u0010$J\u008e\u0002\u0010>\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\n\u001a\u00020\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0019\u001a\u00020\u00182\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0003\u0010\u001d\u001a\u00020\u001c2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b@\u0010$J\u0010\u0010B\u001a\u00020AHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u001a\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010K\u001a\u0004\bL\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bM\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bN\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010K\u001a\u0004\bO\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010K\u001a\u0004\bP\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010K\u001a\u0004\bQ\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010K\u001a\u0004\bR\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010K\u001a\u0004\bS\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010K\u001a\u0004\bT\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\bU\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010K\u001a\u0004\bV\u0010$R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010W\u001a\u0004\bX\u00100R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010K\u001a\u0004\bY\u0010$R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010K\u001a\u0004\bZ\u0010$R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010[\u001a\u0004\b\\\u00104R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010[\u001a\u0004\b]\u00104R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010K\u001a\u0004\b^\u0010$R\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010_\u001a\u0004\b`\u00108R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010a\u001a\u0004\bb\u0010:R\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010c\u001a\u0004\bd\u0010<R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010K\u001a\u0004\be\u0010$R\u001a\u0010g\u001a\u00020f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", ModelsKt.CANCEL_MODULE_ID, "", "dynamicModuleId", "sourceGroupId", "imageBannerUrl", "headerIconId", "header", CBSpecialEventsConstants.TITLE, "subtitle", "firstLineDescription", "firstLineBoldDescription", "secondLineDescription", "secondLineBoldDescription", "Lcom/disney/wdpro/support/views/h0;", "secondaryButtonStyle", "titleImageUrl", SpecialEventCommerceConstants.DISCLAIMER, "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTA", "secondaryCTA", "progressBarLottieURL", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/h0;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)V", "component1", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Lcom/disney/wdpro/support/views/h0;", "component14", "component15", "component16", "()Lcom/disney/wdpro/support/dashboard/CTA;", "component17", "component18", "component19", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "component20", "()Lcom/disney/wdpro/support/dashboard/Text;", "component21", "()J", "component22", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/h0;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "getImageBannerUrl", "getHeaderIconId", "getHeader", "getTitle", "getSubtitle", "getFirstLineDescription", "getFirstLineBoldDescription", "getSecondLineDescription", "getSecondLineBoldDescription", "Lcom/disney/wdpro/support/views/h0;", "getSecondaryButtonStyle", "getTitleImageUrl", "getDisclaimer", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTA", "getSecondaryCTA", "getProgressBarLottieURL", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "J", "getUpdatedAt", "getAnalyticsListValue", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderOngoingVirtualQueueCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String disclaimer;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final String firstLineBoldDescription;

    @Nullable
    private final String firstLineDescription;

    @Nullable
    private final String header;

    @Nullable
    private final String headerIconId;

    @Nullable
    private final String imageBannerUrl;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCTA;

    @Nullable
    private final String progressBarLottieURL;

    @Nullable
    private final String secondLineBoldDescription;

    @Nullable
    private final String secondLineDescription;

    @Nullable
    private final h0 secondaryButtonStyle;

    @Nullable
    private final CTA secondaryCTA;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final String subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @NotNull
    private final String title;

    @Nullable
    private final String titleImageUrl;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public RecommenderOngoingVirtualQueueCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("imageBannerUrl") @Nullable String str3, @JsonProperty("headerIconId") @Nullable String str4, @JsonProperty("header") @Nullable String str5, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String str6, @JsonProperty("subtitle") @Nullable String str7, @JsonProperty("firstLineDescription") @Nullable String str8, @JsonProperty("firstLineBoldDescription") @Nullable String str9, @JsonProperty("secondLineDescription") @Nullable String str10, @JsonProperty("secondLineBoldDescription") @Nullable String str11, @JsonProperty("secondaryButtonStyle") @Nullable h0 h0Var, @JsonProperty("titleImageUrl") @Nullable String str12, @JsonProperty(SpecialEventCommerceConstants.DISCLAIMER) @Nullable String str13, @JsonProperty("primaryCTA") @Nullable CTA cta, @JsonProperty("secondaryCTA") @Nullable CTA cta2, @JsonProperty("progressBarLottieURL") @Nullable String str14, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str15) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(str6, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.imageBannerUrl = str3;
        this.headerIconId = str4;
        this.header = str5;
        this.title = str6;
        this.subtitle = str7;
        this.firstLineDescription = str8;
        this.firstLineBoldDescription = str9;
        this.secondLineDescription = str10;
        this.secondLineBoldDescription = str11;
        this.secondaryButtonStyle = h0Var;
        this.titleImageUrl = str12;
        this.disclaimer = str13;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.progressBarLottieURL = str14;
        this.feature = feature;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str15;
        this.templateType = CardItem.Template.ONGOING_VIRTUAL_QUEUE;
    }

    public static /* synthetic */ RecommenderOngoingVirtualQueueCardItem copy$default(RecommenderOngoingVirtualQueueCardItem recommenderOngoingVirtualQueueCardItem, CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, h0 h0Var, String str12, String str13, CTA cta, CTA cta2, String str14, CardItem.Feature feature, Text text, long j, String str15, int i, Object obj) {
        String str16;
        long j2;
        CardItem.Module module2 = (i & 1) != 0 ? recommenderOngoingVirtualQueueCardItem.moduleId : module;
        String str17 = (i & 2) != 0 ? recommenderOngoingVirtualQueueCardItem.dynamicModuleId : str;
        String str18 = (i & 4) != 0 ? recommenderOngoingVirtualQueueCardItem.sourceGroupId : str2;
        String str19 = (i & 8) != 0 ? recommenderOngoingVirtualQueueCardItem.imageBannerUrl : str3;
        String str20 = (i & 16) != 0 ? recommenderOngoingVirtualQueueCardItem.headerIconId : str4;
        String str21 = (i & 32) != 0 ? recommenderOngoingVirtualQueueCardItem.header : str5;
        String str22 = (i & 64) != 0 ? recommenderOngoingVirtualQueueCardItem.title : str6;
        String str23 = (i & 128) != 0 ? recommenderOngoingVirtualQueueCardItem.subtitle : str7;
        String str24 = (i & 256) != 0 ? recommenderOngoingVirtualQueueCardItem.firstLineDescription : str8;
        String str25 = (i & 512) != 0 ? recommenderOngoingVirtualQueueCardItem.firstLineBoldDescription : str9;
        String str26 = (i & 1024) != 0 ? recommenderOngoingVirtualQueueCardItem.secondLineDescription : str10;
        String str27 = (i & 2048) != 0 ? recommenderOngoingVirtualQueueCardItem.secondLineBoldDescription : str11;
        h0 h0Var2 = (i & 4096) != 0 ? recommenderOngoingVirtualQueueCardItem.secondaryButtonStyle : h0Var;
        String str28 = (i & 8192) != 0 ? recommenderOngoingVirtualQueueCardItem.titleImageUrl : str12;
        CardItem.Module module3 = module2;
        String str29 = (i & 16384) != 0 ? recommenderOngoingVirtualQueueCardItem.disclaimer : str13;
        CTA cta3 = (i & 32768) != 0 ? recommenderOngoingVirtualQueueCardItem.primaryCTA : cta;
        CTA cta4 = (i & 65536) != 0 ? recommenderOngoingVirtualQueueCardItem.secondaryCTA : cta2;
        String str30 = (i & 131072) != 0 ? recommenderOngoingVirtualQueueCardItem.progressBarLottieURL : str14;
        CardItem.Feature feature2 = (i & 262144) != 0 ? recommenderOngoingVirtualQueueCardItem.feature : feature;
        Text text2 = (i & 524288) != 0 ? recommenderOngoingVirtualQueueCardItem.moduleName : text;
        String str31 = str29;
        long j3 = (i & 1048576) != 0 ? recommenderOngoingVirtualQueueCardItem.updatedAt : j;
        if ((i & 2097152) != 0) {
            j2 = j3;
            str16 = recommenderOngoingVirtualQueueCardItem.analyticsListValue;
        } else {
            str16 = str15;
            j2 = j3;
        }
        return recommenderOngoingVirtualQueueCardItem.copy(module3, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, h0Var2, str28, str31, cta3, cta4, str30, feature2, text2, j2, str16);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSecondLineBoldDescription() {
        return this.secondLineBoldDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final h0 getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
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

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getProgressBarLottieURL() {
        return this.progressBarLottieURL;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageBannerUrl() {
        return this.imageBannerUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    @NotNull
    public final RecommenderOngoingVirtualQueueCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("imageBannerUrl") @Nullable String imageBannerUrl, @JsonProperty("headerIconId") @Nullable String headerIconId, @JsonProperty("header") @Nullable String header, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String title, @JsonProperty("subtitle") @Nullable String subtitle, @JsonProperty("firstLineDescription") @Nullable String firstLineDescription, @JsonProperty("firstLineBoldDescription") @Nullable String firstLineBoldDescription, @JsonProperty("secondLineDescription") @Nullable String secondLineDescription, @JsonProperty("secondLineBoldDescription") @Nullable String secondLineBoldDescription, @JsonProperty("secondaryButtonStyle") @Nullable h0 secondaryButtonStyle, @JsonProperty("titleImageUrl") @Nullable String titleImageUrl, @JsonProperty(SpecialEventCommerceConstants.DISCLAIMER) @Nullable String disclaimer, @JsonProperty("primaryCTA") @Nullable CTA primaryCTA, @JsonProperty("secondaryCTA") @Nullable CTA secondaryCTA, @JsonProperty("progressBarLottieURL") @Nullable String progressBarLottieURL, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new RecommenderOngoingVirtualQueueCardItem(moduleId, dynamicModuleId, sourceGroupId, imageBannerUrl, headerIconId, header, title, subtitle, firstLineDescription, firstLineBoldDescription, secondLineDescription, secondLineBoldDescription, secondaryButtonStyle, titleImageUrl, disclaimer, primaryCTA, secondaryCTA, progressBarLottieURL, feature, moduleName, updatedAt, analyticsListValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderOngoingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderOngoingVirtualQueueCardItem recommenderOngoingVirtualQueueCardItem = (RecommenderOngoingVirtualQueueCardItem) other;
        return this.moduleId == recommenderOngoingVirtualQueueCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, recommenderOngoingVirtualQueueCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, recommenderOngoingVirtualQueueCardItem.sourceGroupId) && Intrinsics.areEqual(this.imageBannerUrl, recommenderOngoingVirtualQueueCardItem.imageBannerUrl) && Intrinsics.areEqual(this.headerIconId, recommenderOngoingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.header, recommenderOngoingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderOngoingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.subtitle, recommenderOngoingVirtualQueueCardItem.subtitle) && Intrinsics.areEqual(this.firstLineDescription, recommenderOngoingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderOngoingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderOngoingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineBoldDescription, recommenderOngoingVirtualQueueCardItem.secondLineBoldDescription) && this.secondaryButtonStyle == recommenderOngoingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.titleImageUrl, recommenderOngoingVirtualQueueCardItem.titleImageUrl) && Intrinsics.areEqual(this.disclaimer, recommenderOngoingVirtualQueueCardItem.disclaimer) && Intrinsics.areEqual(this.primaryCTA, recommenderOngoingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderOngoingVirtualQueueCardItem.secondaryCTA) && Intrinsics.areEqual(this.progressBarLottieURL, recommenderOngoingVirtualQueueCardItem.progressBarLottieURL) && this.feature == recommenderOngoingVirtualQueueCardItem.feature && Intrinsics.areEqual(this.moduleName, recommenderOngoingVirtualQueueCardItem.moduleName) && this.updatedAt == recommenderOngoingVirtualQueueCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, recommenderOngoingVirtualQueueCardItem.analyticsListValue);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getDisclaimer() {
        return this.disclaimer;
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

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    @Nullable
    public final String getImageBannerUrl() {
        return this.imageBannerUrl;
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
    public final String getProgressBarLottieURL() {
        return this.progressBarLottieURL;
    }

    @Nullable
    public final String getSecondLineBoldDescription() {
        return this.secondLineBoldDescription;
    }

    @Nullable
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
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

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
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

    @Nullable
    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageBannerUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerIconId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.header;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str5 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.firstLineDescription;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firstLineBoldDescription;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.secondLineDescription;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secondLineBoldDescription;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        h0 h0Var = this.secondaryButtonStyle;
        int iHashCode11 = (iHashCode10 + (h0Var == null ? 0 : h0Var.hashCode())) * 31;
        String str10 = this.titleImageUrl;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.disclaimer;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode14 = (iHashCode13 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode15 = (iHashCode14 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str12 = this.progressBarLottieURL;
        int iHashCode16 = (((iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.feature.hashCode()) * 31;
        Text text = this.moduleName;
        int iHashCode17 = (((iHashCode16 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str13 = this.analyticsListValue;
        return iHashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderOngoingVirtualQueueCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", imageBannerUrl=" + this.imageBannerUrl + ", headerIconId=" + this.headerIconId + ", header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", firstLineDescription=" + this.firstLineDescription + ", firstLineBoldDescription=" + this.firstLineBoldDescription + ", secondLineDescription=" + this.secondLineDescription + ", secondLineBoldDescription=" + this.secondLineBoldDescription + ", secondaryButtonStyle=" + this.secondaryButtonStyle + ", titleImageUrl=" + this.titleImageUrl + ", disclaimer=" + this.disclaimer + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", progressBarLottieURL=" + this.progressBarLottieURL + ", feature=" + this.feature + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ")";
    }

    public /* synthetic */ RecommenderOngoingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, h0 h0Var, String str12, String str13, CTA cta, CTA cta2, String str14, CardItem.Feature feature, Text text, long j, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? h0.regular : h0Var, (i & 8192) != 0 ? null : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, (131072 & i) != 0 ? null : str14, (262144 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, text, j, (i & 2097152) != 0 ? null : str15);
    }
}
