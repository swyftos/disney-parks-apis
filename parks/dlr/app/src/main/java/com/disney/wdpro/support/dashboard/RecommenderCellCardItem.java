package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\bK\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÝ\u0002\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u001f\u001a\u00020 \u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010$\u001a\u00020%\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u0013\u0010S\u001a\u00020%2\b\u0010T\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010Y\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010;J\u000b\u0010c\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010j\u001a\u00020 HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010n\u001a\u00020%HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010'HÆ\u0003Jâ\u0002\u0010p\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0003\u0010\u001b\u001a\u00020\u00032\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u001f\u001a\u00020 2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010$\u001a\u00020%2\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'HÆ\u0001¢\u0006\u0002\u0010qJ\t\u0010r\u001a\u00020sHÖ\u0001J\t\u0010t\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010+R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b9\u00107R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bA\u0010@R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010+R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bC\u0010@R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010+R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010+R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010+R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010+R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010+R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006u"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "", "header", "", "headerIcon", CBSpecialEventsConstants.TITLE, "subtitle", "description", "", "Lcom/disney/wdpro/support/dashboard/DescriptionDef;", "bullets", "footerList", "Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "backgroundGradientStart", "backgroundGradientEnd", "barGradientColors", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "thumbnail", "bigMedia", "bigMediaRatio", "", "bigMediaPosition", "Lcom/disney/wdpro/support/dashboard/BigMediaPosition;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "minAppVersion", "moduleCTA", "sectionTitle", "analyticsListValue", "cardType", "Lcom/disney/wdpro/support/dashboard/RecommenderCardType;", "sectionTitleAccessibility", "planAccessibility", "dynamicModuleId", "playAnimation", "", "sectionFooter", "Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Float;Lcom/disney/wdpro/support/dashboard/BigMediaPosition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/RecommenderCardType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)V", "getHeader", "()Ljava/lang/String;", "getHeaderIcon", "getTitle", "getSubtitle", "getDescription", "()Ljava/util/List;", "getBullets", "getFooterList", "getBackgroundGradientStart", "getBackgroundGradientEnd", "getBarGradientColors", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getThumbnail", "getBigMedia", "getBigMediaRatio", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBigMediaPosition", "()Lcom/disney/wdpro/support/dashboard/BigMediaPosition;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getMinAppVersion", "getModuleCTA", "getSectionTitle", "getAnalyticsListValue", "getCardType", "()Lcom/disney/wdpro/support/dashboard/RecommenderCardType;", "getSectionTitleAccessibility", "getPlanAccessibility", "getDynamicModuleId", "getPlayAnimation", "()Z", "setPlayAnimation", "(Z)V", "getSectionFooter", "()Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;", "setSectionFooter", "(Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)V", "equals", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Float;Lcom/disney/wdpro/support/dashboard/BigMediaPosition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/RecommenderCardType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderCellCardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundGradientEnd;

    @Nullable
    private final String backgroundGradientStart;

    @Nullable
    private final ImageDefinition backgroundImage;

    @Nullable
    private final List<String> barGradientColors;

    @Nullable
    private final ImageDefinition bigMedia;

    @Nullable
    private final BigMediaPosition bigMediaPosition;

    @Nullable
    private final Float bigMediaRatio;

    @Nullable
    private final List<String> bullets;

    @NotNull
    private final RecommenderCardType cardType;

    @Nullable
    private final List<DescriptionDef> description;

    @Nullable
    private final String dynamicModuleId;

    @Nullable
    private final List<RecommendarCardFooter> footerList;

    @Nullable
    private final String header;

    @Nullable
    private final String headerIcon;

    @NotNull
    private final String minAppVersion;

    @Nullable
    private final CTA moduleCTA;

    @Nullable
    private final String planAccessibility;
    private boolean playAnimation;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private RecommendarCardIconText sectionFooter;

    @Nullable
    private final String sectionTitle;

    @Nullable
    private final String sectionTitleAccessibility;

    @Nullable
    private final String subtitle;

    @Nullable
    private final ImageDefinition thumbnail;

    @NotNull
    private final String title;

    @JsonCreator
    public RecommenderCellCardItem(@JsonProperty("header") @Nullable String str, @JsonProperty("headerIcon") @Nullable String str2, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String str3, @JsonProperty("subtitle") @Nullable String str4, @JsonProperty("description") @Nullable List<DescriptionDef> list, @JsonProperty("bullets") @Nullable List<String> list2, @JsonProperty("footerList") @Nullable List<RecommendarCardFooter> list3, @JsonProperty("backgroundGradientStart") @Nullable String str5, @JsonProperty("backgroundGradientEnd") @Nullable String str6, @JsonProperty("barGradientColors") @Nullable List<String> list4, @JsonProperty("backgroundImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("thumbnail") @Nullable ImageDefinition imageDefinition2, @JsonProperty("bigMedia") @Nullable ImageDefinition imageDefinition3, @JsonProperty("bigMediaRatio") @Nullable Float f, @JsonProperty("bigMediaPosition") @Nullable BigMediaPosition bigMediaPosition, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("minAppVersion") @NotNull String str7, @JsonProperty("moduleCTA") @Nullable CTA cta3, @JsonProperty("sectionTitle") @Nullable String str8, @JsonProperty("analyticsListValue") @Nullable String str9, @JsonProperty("cardType") @NotNull RecommenderCardType recommenderCardType, @JsonProperty("sectionTitleAccessibility") @Nullable String str10, @JsonProperty("planAccessibility") @Nullable String str11, @JsonProperty("dynamicModuleId") @Nullable String str12, @JsonProperty("playAnimation") boolean z, @JsonProperty("sectionFooter") @Nullable RecommendarCardIconText recommendarCardIconText) {
        Intrinsics.checkNotNullParameter(str3, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(str7, "minAppVersion");
        Intrinsics.checkNotNullParameter(recommenderCardType, "cardType");
        this.header = str;
        this.headerIcon = str2;
        this.title = str3;
        this.subtitle = str4;
        this.description = list;
        this.bullets = list2;
        this.footerList = list3;
        this.backgroundGradientStart = str5;
        this.backgroundGradientEnd = str6;
        this.barGradientColors = list4;
        this.backgroundImage = imageDefinition;
        this.thumbnail = imageDefinition2;
        this.bigMedia = imageDefinition3;
        this.bigMediaRatio = f;
        this.bigMediaPosition = bigMediaPosition;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.minAppVersion = str7;
        this.moduleCTA = cta3;
        this.sectionTitle = str8;
        this.analyticsListValue = str9;
        this.cardType = recommenderCardType;
        this.sectionTitleAccessibility = str10;
        this.planAccessibility = str11;
        this.dynamicModuleId = str12;
        this.playAnimation = z;
        this.sectionFooter = recommendarCardIconText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderCellCardItem copy$default(RecommenderCellCardItem recommenderCellCardItem, String str, String str2, String str3, String str4, List list, List list2, List list3, String str5, String str6, List list4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Float f, BigMediaPosition bigMediaPosition, CTA cta, CTA cta2, String str7, CTA cta3, String str8, String str9, RecommenderCardType recommenderCardType, String str10, String str11, String str12, boolean z, RecommendarCardIconText recommendarCardIconText, int i, Object obj) {
        RecommendarCardIconText recommendarCardIconText2;
        boolean z2;
        String str13 = (i & 1) != 0 ? recommenderCellCardItem.header : str;
        String str14 = (i & 2) != 0 ? recommenderCellCardItem.headerIcon : str2;
        String str15 = (i & 4) != 0 ? recommenderCellCardItem.title : str3;
        String str16 = (i & 8) != 0 ? recommenderCellCardItem.subtitle : str4;
        List list5 = (i & 16) != 0 ? recommenderCellCardItem.description : list;
        List list6 = (i & 32) != 0 ? recommenderCellCardItem.bullets : list2;
        List list7 = (i & 64) != 0 ? recommenderCellCardItem.footerList : list3;
        String str17 = (i & 128) != 0 ? recommenderCellCardItem.backgroundGradientStart : str5;
        String str18 = (i & 256) != 0 ? recommenderCellCardItem.backgroundGradientEnd : str6;
        List list8 = (i & 512) != 0 ? recommenderCellCardItem.barGradientColors : list4;
        ImageDefinition imageDefinition4 = (i & 1024) != 0 ? recommenderCellCardItem.backgroundImage : imageDefinition;
        ImageDefinition imageDefinition5 = (i & 2048) != 0 ? recommenderCellCardItem.thumbnail : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 4096) != 0 ? recommenderCellCardItem.bigMedia : imageDefinition3;
        Float f2 = (i & 8192) != 0 ? recommenderCellCardItem.bigMediaRatio : f;
        String str19 = str13;
        BigMediaPosition bigMediaPosition2 = (i & 16384) != 0 ? recommenderCellCardItem.bigMediaPosition : bigMediaPosition;
        CTA cta4 = (i & 32768) != 0 ? recommenderCellCardItem.primaryCta : cta;
        CTA cta5 = (i & 65536) != 0 ? recommenderCellCardItem.secondaryCta : cta2;
        String str20 = (i & 131072) != 0 ? recommenderCellCardItem.minAppVersion : str7;
        CTA cta6 = (i & 262144) != 0 ? recommenderCellCardItem.moduleCTA : cta3;
        String str21 = (i & 524288) != 0 ? recommenderCellCardItem.sectionTitle : str8;
        String str22 = (i & 1048576) != 0 ? recommenderCellCardItem.analyticsListValue : str9;
        RecommenderCardType recommenderCardType2 = (i & 2097152) != 0 ? recommenderCellCardItem.cardType : recommenderCardType;
        String str23 = (i & 4194304) != 0 ? recommenderCellCardItem.sectionTitleAccessibility : str10;
        String str24 = (i & 8388608) != 0 ? recommenderCellCardItem.planAccessibility : str11;
        String str25 = (i & 16777216) != 0 ? recommenderCellCardItem.dynamicModuleId : str12;
        boolean z3 = (i & 33554432) != 0 ? recommenderCellCardItem.playAnimation : z;
        if ((i & 67108864) != 0) {
            z2 = z3;
            recommendarCardIconText2 = recommenderCellCardItem.sectionFooter;
        } else {
            recommendarCardIconText2 = recommendarCardIconText;
            z2 = z3;
        }
        return recommenderCellCardItem.copy(str19, str14, str15, str16, list5, list6, list7, str17, str18, list8, imageDefinition4, imageDefinition5, imageDefinition6, f2, bigMediaPosition2, cta4, cta5, str20, cta6, str21, str22, recommenderCardType2, str23, str24, str25, z2, recommendarCardIconText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final List<String> component10() {
        return this.barGradientColors;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ImageDefinition getBigMedia() {
        return this.bigMedia;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getBigMediaRatio() {
        return this.bigMediaRatio;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final BigMediaPosition getBigMediaPosition() {
        return this.bigMediaPosition;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final RecommenderCardType getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSectionTitleAccessibility() {
        return this.sectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPlanAccessibility() {
        return this.planAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getPlayAnimation() {
        return this.playAnimation;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final RecommendarCardIconText getSectionFooter() {
        return this.sectionFooter;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final List<DescriptionDef> component5() {
        return this.description;
    }

    @Nullable
    public final List<String> component6() {
        return this.bullets;
    }

    @Nullable
    public final List<RecommendarCardFooter> component7() {
        return this.footerList;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @NotNull
    public final RecommenderCellCardItem copy(@JsonProperty("header") @Nullable String header, @JsonProperty("headerIcon") @Nullable String headerIcon, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull String title, @JsonProperty("subtitle") @Nullable String subtitle, @JsonProperty("description") @Nullable List<DescriptionDef> description, @JsonProperty("bullets") @Nullable List<String> bullets, @JsonProperty("footerList") @Nullable List<RecommendarCardFooter> footerList, @JsonProperty("backgroundGradientStart") @Nullable String backgroundGradientStart, @JsonProperty("backgroundGradientEnd") @Nullable String backgroundGradientEnd, @JsonProperty("barGradientColors") @Nullable List<String> barGradientColors, @JsonProperty("backgroundImage") @Nullable ImageDefinition backgroundImage, @JsonProperty("thumbnail") @Nullable ImageDefinition thumbnail, @JsonProperty("bigMedia") @Nullable ImageDefinition bigMedia, @JsonProperty("bigMediaRatio") @Nullable Float bigMediaRatio, @JsonProperty("bigMediaPosition") @Nullable BigMediaPosition bigMediaPosition, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("minAppVersion") @NotNull String minAppVersion, @JsonProperty("moduleCTA") @Nullable CTA moduleCTA, @JsonProperty("sectionTitle") @Nullable String sectionTitle, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("cardType") @NotNull RecommenderCardType cardType, @JsonProperty("sectionTitleAccessibility") @Nullable String sectionTitleAccessibility, @JsonProperty("planAccessibility") @Nullable String planAccessibility, @JsonProperty("dynamicModuleId") @Nullable String dynamicModuleId, @JsonProperty("playAnimation") boolean playAnimation, @JsonProperty("sectionFooter") @Nullable RecommendarCardIconText sectionFooter) {
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new RecommenderCellCardItem(header, headerIcon, title, subtitle, description, bullets, footerList, backgroundGradientStart, backgroundGradientEnd, barGradientColors, backgroundImage, thumbnail, bigMedia, bigMediaRatio, bigMediaPosition, primaryCta, secondaryCta, minAppVersion, moduleCTA, sectionTitle, analyticsListValue, cardType, sectionTitleAccessibility, planAccessibility, dynamicModuleId, playAnimation, sectionFooter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RecommenderCellCardItem.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.RecommenderCellCardItem");
        RecommenderCellCardItem recommenderCellCardItem = (RecommenderCellCardItem) other;
        return Intrinsics.areEqual(this.header, recommenderCellCardItem.header) && Intrinsics.areEqual(this.headerIcon, recommenderCellCardItem.headerIcon) && Intrinsics.areEqual(this.title, recommenderCellCardItem.title) && Intrinsics.areEqual(this.subtitle, recommenderCellCardItem.subtitle) && Intrinsics.areEqual(this.description, recommenderCellCardItem.description) && Intrinsics.areEqual(this.bullets, recommenderCellCardItem.bullets) && Intrinsics.areEqual(this.footerList, recommenderCellCardItem.footerList) && Intrinsics.areEqual(this.backgroundGradientStart, recommenderCellCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, recommenderCellCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.barGradientColors, recommenderCellCardItem.barGradientColors) && Intrinsics.areEqual(this.backgroundImage, recommenderCellCardItem.backgroundImage) && Intrinsics.areEqual(this.thumbnail, recommenderCellCardItem.thumbnail) && Intrinsics.areEqual(this.bigMedia, recommenderCellCardItem.bigMedia) && Intrinsics.areEqual(this.bigMediaRatio, recommenderCellCardItem.bigMediaRatio) && this.bigMediaPosition == recommenderCellCardItem.bigMediaPosition && Intrinsics.areEqual(this.primaryCta, recommenderCellCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, recommenderCellCardItem.secondaryCta) && Intrinsics.areEqual(this.minAppVersion, recommenderCellCardItem.minAppVersion) && Intrinsics.areEqual(this.moduleCTA, recommenderCellCardItem.moduleCTA) && Intrinsics.areEqual(this.sectionTitle, recommenderCellCardItem.sectionTitle) && Intrinsics.areEqual(this.analyticsListValue, recommenderCellCardItem.analyticsListValue) && this.cardType == recommenderCellCardItem.cardType && Intrinsics.areEqual(this.sectionTitleAccessibility, recommenderCellCardItem.sectionTitleAccessibility) && Intrinsics.areEqual(this.planAccessibility, recommenderCellCardItem.planAccessibility) && Intrinsics.areEqual(this.dynamicModuleId, recommenderCellCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sectionFooter, recommenderCellCardItem.sectionFooter);
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    @Nullable
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    @Nullable
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final List<String> getBarGradientColors() {
        return this.barGradientColors;
    }

    @Nullable
    public final ImageDefinition getBigMedia() {
        return this.bigMedia;
    }

    @Nullable
    public final BigMediaPosition getBigMediaPosition() {
        return this.bigMediaPosition;
    }

    @Nullable
    public final Float getBigMediaRatio() {
        return this.bigMediaRatio;
    }

    @Nullable
    public final List<String> getBullets() {
        return this.bullets;
    }

    @NotNull
    public final RecommenderCardType getCardType() {
        return this.cardType;
    }

    @Nullable
    public final List<DescriptionDef> getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    public final List<RecommendarCardFooter> getFooterList() {
        return this.footerList;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    public final String getPlanAccessibility() {
        return this.planAccessibility;
    }

    public final boolean getPlayAnimation() {
        return this.playAnimation;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final RecommendarCardIconText getSectionFooter() {
        return this.sectionFooter;
    }

    @Nullable
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    @Nullable
    public final String getSectionTitleAccessibility() {
        return this.sectionTitleAccessibility;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerIcon;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<DescriptionDef> list = this.description;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.bullets;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RecommendarCardFooter> list3 = this.footerList;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.backgroundGradientStart;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundGradientEnd;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list4 = this.barGradientColors;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImage;
        int iHashCode10 = (iHashCode9 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.thumbnail;
        int iHashCode11 = (iHashCode10 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.bigMedia;
        int iHashCode12 = (iHashCode11 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        Float f = this.bigMediaRatio;
        int iHashCode13 = (iHashCode12 + (f == null ? 0 : f.hashCode())) * 31;
        BigMediaPosition bigMediaPosition = this.bigMediaPosition;
        int iHashCode14 = (iHashCode13 + (bigMediaPosition == null ? 0 : bigMediaPosition.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode15 = (iHashCode14 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode16 = (((iHashCode15 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.minAppVersion.hashCode()) * 31;
        CTA cta3 = this.moduleCTA;
        int iHashCode17 = (iHashCode16 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str6 = this.sectionTitle;
        int iHashCode18 = (iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.analyticsListValue;
        int iHashCode19 = (((iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.cardType.hashCode()) * 31;
        String str8 = this.sectionTitleAccessibility;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.planAccessibility;
        int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dynamicModuleId;
        int iHashCode22 = (((iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.playAnimation)) * 31;
        RecommendarCardIconText recommendarCardIconText = this.sectionFooter;
        return iHashCode22 + (recommendarCardIconText != null ? recommendarCardIconText.hashCode() : 0);
    }

    public final void setPlayAnimation(boolean z) {
        this.playAnimation = z;
    }

    public final void setSectionFooter(@Nullable RecommendarCardIconText recommendarCardIconText) {
        this.sectionFooter = recommendarCardIconText;
    }

    @NotNull
    public String toString() {
        return "RecommenderCellCardItem(header=" + this.header + ", headerIcon=" + this.headerIcon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", bullets=" + this.bullets + ", footerList=" + this.footerList + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", barGradientColors=" + this.barGradientColors + ", backgroundImage=" + this.backgroundImage + ", thumbnail=" + this.thumbnail + ", bigMedia=" + this.bigMedia + ", bigMediaRatio=" + this.bigMediaRatio + ", bigMediaPosition=" + this.bigMediaPosition + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", minAppVersion=" + this.minAppVersion + ", moduleCTA=" + this.moduleCTA + ", sectionTitle=" + this.sectionTitle + ", analyticsListValue=" + this.analyticsListValue + ", cardType=" + this.cardType + ", sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", planAccessibility=" + this.planAccessibility + ", dynamicModuleId=" + this.dynamicModuleId + ", playAnimation=" + this.playAnimation + ", sectionFooter=" + this.sectionFooter + ")";
    }

    public /* synthetic */ RecommenderCellCardItem(String str, String str2, String str3, String str4, List list, List list2, List list3, String str5, String str6, List list4, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Float f, BigMediaPosition bigMediaPosition, CTA cta, CTA cta2, String str7, CTA cta3, String str8, String str9, RecommenderCardType recommenderCardType, String str10, String str11, String str12, boolean z, RecommendarCardIconText recommendarCardIconText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : list3, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : list4, (i & 1024) != 0 ? null : imageDefinition, (i & 2048) != 0 ? null : imageDefinition2, (i & 4096) != 0 ? null : imageDefinition3, (i & 8192) != 0 ? null : f, (i & 16384) != 0 ? null : bigMediaPosition, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, str7, (262144 & i) != 0 ? null : cta3, (524288 & i) != 0 ? null : str8, (1048576 & i) != 0 ? null : str9, recommenderCardType, (4194304 & i) != 0 ? null : str10, (8388608 & i) != 0 ? null : str11, (16777216 & i) != 0 ? null : str12, (33554432 & i) != 0 ? true : z, (i & 67108864) != 0 ? null : recommendarCardIconText);
    }
}
