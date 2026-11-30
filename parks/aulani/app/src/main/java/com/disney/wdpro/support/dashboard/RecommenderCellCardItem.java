package com.disney.wdpro.support.dashboard;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÁ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010'J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00104J\u000b\u0010U\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u001fHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010a\u001a\u00020$HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010&HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003JÐ\u0002\u0010j\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&HÆ\u0001¢\u0006\u0002\u0010kJ\u0013\u0010l\u001a\u00020$2\b\u0010m\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010n\u001a\u00020oHÖ\u0001J\t\u0010p\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bE\u0010?R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bF\u0010?R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010)R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010)¨\u0006q"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "", "header", "", "headerIcon", "title", "subtitle", "description", "", "Lcom/disney/wdpro/support/dashboard/DescriptionDef;", "footerList", "Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "backgroundGradientStart", "backgroundGradientEnd", "barGradientColors", "backgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "thumbnail", "bigMedia", "bigMediaRatio", "", "bigMediaPosition", "Lcom/disney/wdpro/support/dashboard/BigMediaPosition;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "minAppVersion", "moduleCTA", "sectionTitle", "analyticsListValue", "cardType", "Lcom/disney/wdpro/support/dashboard/RecommenderCardType;", "sectionTitleAccessibility", "planAccessibility", "dynamicModuleId", "playAnimation", "", "sectionFooter", "Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Float;Lcom/disney/wdpro/support/dashboard/BigMediaPosition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/RecommenderCardType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundGradientEnd", "getBackgroundGradientStart", "getBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBarGradientColors", "()Ljava/util/List;", "getBigMedia", "getBigMediaPosition", "()Lcom/disney/wdpro/support/dashboard/BigMediaPosition;", "getBigMediaRatio", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCardType", "()Lcom/disney/wdpro/support/dashboard/RecommenderCardType;", "getDescription", "getDynamicModuleId", "getFooterList", "getHeader", "getHeaderIcon", "getMinAppVersion", "getModuleCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getPlanAccessibility", "getPlayAnimation", "()Z", "setPlayAnimation", "(Z)V", "getPrimaryCta", "getSecondaryCta", "getSectionFooter", "()Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;", "setSectionFooter", "(Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)V", "getSectionTitle", "getSectionTitleAccessibility", "getSubtitle", "getThumbnail", "getTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Float;Lcom/disney/wdpro/support/dashboard/BigMediaPosition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/RecommenderCardType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dashboard/RecommendarCardIconText;)Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RecommenderCellCardItem {
    private final String analyticsListValue;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private final ImageDefinition backgroundImage;
    private final List<String> barGradientColors;
    private final ImageDefinition bigMedia;
    private final BigMediaPosition bigMediaPosition;
    private final Float bigMediaRatio;
    private final RecommenderCardType cardType;
    private final List<DescriptionDef> description;
    private final String dynamicModuleId;
    private final List<RecommendarCardFooter> footerList;
    private final String header;
    private final String headerIcon;
    private final String minAppVersion;
    private final CTA moduleCTA;
    private final String planAccessibility;
    private boolean playAnimation;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private RecommendarCardIconText sectionFooter;
    private final String sectionTitle;
    private final String sectionTitleAccessibility;
    private final String subtitle;
    private final ImageDefinition thumbnail;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderCellCardItem copy$default(RecommenderCellCardItem recommenderCellCardItem, String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, List list3, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Float f, BigMediaPosition bigMediaPosition, CTA cta, CTA cta2, String str7, CTA cta3, String str8, String str9, RecommenderCardType recommenderCardType, String str10, String str11, String str12, boolean z, RecommendarCardIconText recommendarCardIconText, int i, Object obj) {
        RecommendarCardIconText recommendarCardIconText2;
        boolean z2;
        String str13 = (i & 1) != 0 ? recommenderCellCardItem.header : str;
        String str14 = (i & 2) != 0 ? recommenderCellCardItem.headerIcon : str2;
        String str15 = (i & 4) != 0 ? recommenderCellCardItem.title : str3;
        String str16 = (i & 8) != 0 ? recommenderCellCardItem.subtitle : str4;
        List list4 = (i & 16) != 0 ? recommenderCellCardItem.description : list;
        List list5 = (i & 32) != 0 ? recommenderCellCardItem.footerList : list2;
        String str17 = (i & 64) != 0 ? recommenderCellCardItem.backgroundGradientStart : str5;
        String str18 = (i & 128) != 0 ? recommenderCellCardItem.backgroundGradientEnd : str6;
        List list6 = (i & 256) != 0 ? recommenderCellCardItem.barGradientColors : list3;
        ImageDefinition imageDefinition4 = (i & 512) != 0 ? recommenderCellCardItem.backgroundImage : imageDefinition;
        ImageDefinition imageDefinition5 = (i & 1024) != 0 ? recommenderCellCardItem.thumbnail : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 2048) != 0 ? recommenderCellCardItem.bigMedia : imageDefinition3;
        Float f2 = (i & 4096) != 0 ? recommenderCellCardItem.bigMediaRatio : f;
        BigMediaPosition bigMediaPosition2 = (i & 8192) != 0 ? recommenderCellCardItem.bigMediaPosition : bigMediaPosition;
        String str19 = str13;
        CTA cta4 = (i & 16384) != 0 ? recommenderCellCardItem.primaryCta : cta;
        CTA cta5 = (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? recommenderCellCardItem.secondaryCta : cta2;
        String str20 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? recommenderCellCardItem.minAppVersion : str7;
        CTA cta6 = (i & 131072) != 0 ? recommenderCellCardItem.moduleCTA : cta3;
        String str21 = (i & 262144) != 0 ? recommenderCellCardItem.sectionTitle : str8;
        String str22 = (i & 524288) != 0 ? recommenderCellCardItem.analyticsListValue : str9;
        RecommenderCardType recommenderCardType2 = (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? recommenderCellCardItem.cardType : recommenderCardType;
        String str23 = (i & 2097152) != 0 ? recommenderCellCardItem.sectionTitleAccessibility : str10;
        String str24 = (i & 4194304) != 0 ? recommenderCellCardItem.planAccessibility : str11;
        String str25 = (i & 8388608) != 0 ? recommenderCellCardItem.dynamicModuleId : str12;
        boolean z3 = (i & 16777216) != 0 ? recommenderCellCardItem.playAnimation : z;
        if ((i & 33554432) != 0) {
            z2 = z3;
            recommendarCardIconText2 = recommenderCellCardItem.sectionFooter;
        } else {
            recommendarCardIconText2 = recommendarCardIconText;
            z2 = z3;
        }
        return recommenderCellCardItem.copy(str19, str14, str15, str16, list4, list5, str17, str18, list6, imageDefinition4, imageDefinition5, imageDefinition6, f2, bigMediaPosition2, cta4, cta5, str20, cta6, str21, str22, recommenderCardType2, str23, str24, str25, z2, recommendarCardIconText2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ImageDefinition getBigMedia() {
        return this.bigMedia;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Float getBigMediaRatio() {
        return this.bigMediaRatio;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final BigMediaPosition getBigMediaPosition() {
        return this.bigMediaPosition;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final RecommenderCardType getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSectionTitleAccessibility() {
        return this.sectionTitleAccessibility;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPlanAccessibility() {
        return this.planAccessibility;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getPlayAnimation() {
        return this.playAnimation;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final RecommendarCardIconText getSectionFooter() {
        return this.sectionFooter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<DescriptionDef> component5() {
        return this.description;
    }

    public final List<RecommendarCardFooter> component6() {
        return this.footerList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final List<String> component9() {
        return this.barGradientColors;
    }

    public final RecommenderCellCardItem copy(String header, String headerIcon, String title, String subtitle, List<DescriptionDef> description, List<RecommendarCardFooter> footerList, String backgroundGradientStart, String backgroundGradientEnd, List<String> barGradientColors, ImageDefinition backgroundImage, ImageDefinition thumbnail, ImageDefinition bigMedia, Float bigMediaRatio, BigMediaPosition bigMediaPosition, CTA primaryCta, CTA secondaryCta, String minAppVersion, CTA moduleCTA, String sectionTitle, String analyticsListValue, RecommenderCardType cardType, String sectionTitleAccessibility, String planAccessibility, String dynamicModuleId, boolean playAnimation, RecommendarCardIconText sectionFooter) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(minAppVersion, "minAppVersion");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new RecommenderCellCardItem(header, headerIcon, title, subtitle, description, footerList, backgroundGradientStart, backgroundGradientEnd, barGradientColors, backgroundImage, thumbnail, bigMedia, bigMediaRatio, bigMediaPosition, primaryCta, secondaryCta, minAppVersion, moduleCTA, sectionTitle, analyticsListValue, cardType, sectionTitleAccessibility, planAccessibility, dynamicModuleId, playAnimation, sectionFooter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v50, types: [int] */
    /* JADX WARN: Type inference failed for: r2v67, types: [int] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v89 */
    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerIcon;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<DescriptionDef> list = this.description;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<RecommendarCardFooter> list2 = this.footerList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.backgroundGradientStart;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundGradientEnd;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list3 = this.barGradientColors;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImage;
        int iHashCode9 = (iHashCode8 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.thumbnail;
        int iHashCode10 = (iHashCode9 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.bigMedia;
        int iHashCode11 = (iHashCode10 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        Float f = this.bigMediaRatio;
        int iHashCode12 = (iHashCode11 + (f == null ? 0 : f.hashCode())) * 31;
        BigMediaPosition bigMediaPosition = this.bigMediaPosition;
        int iHashCode13 = (iHashCode12 + (bigMediaPosition == null ? 0 : bigMediaPosition.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode14 = (iHashCode13 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode15 = (((iHashCode14 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.minAppVersion.hashCode()) * 31;
        CTA cta3 = this.moduleCTA;
        int iHashCode16 = (iHashCode15 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str6 = this.sectionTitle;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.analyticsListValue;
        int iHashCode18 = (((iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.cardType.hashCode()) * 31;
        String str8 = this.sectionTitleAccessibility;
        int iHashCode19 = (iHashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.planAccessibility;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dynamicModuleId;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        boolean z = this.playAnimation;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode21 + r2) * 31;
        RecommendarCardIconText recommendarCardIconText = this.sectionFooter;
        return i + (recommendarCardIconText != null ? recommendarCardIconText.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecommenderCellCardItem(header=");
        sb.append(this.header).append(", headerIcon=").append(this.headerIcon).append(", title=").append(this.title).append(", subtitle=").append(this.subtitle).append(", description=").append(this.description).append(", footerList=").append(this.footerList).append(", backgroundGradientStart=").append(this.backgroundGradientStart).append(", backgroundGradientEnd=").append(this.backgroundGradientEnd).append(", barGradientColors=").append(this.barGradientColors).append(", backgroundImage=").append(this.backgroundImage).append(", thumbnail=").append(this.thumbnail).append(", bigMedia=");
        sb.append(this.bigMedia).append(", bigMediaRatio=").append(this.bigMediaRatio).append(", bigMediaPosition=").append(this.bigMediaPosition).append(", primaryCta=").append(this.primaryCta).append(", secondaryCta=").append(this.secondaryCta).append(", minAppVersion=").append(this.minAppVersion).append(", moduleCTA=").append(this.moduleCTA).append(", sectionTitle=").append(this.sectionTitle).append(", analyticsListValue=").append(this.analyticsListValue).append(", cardType=").append(this.cardType).append(", sectionTitleAccessibility=").append(this.sectionTitleAccessibility).append(", planAccessibility=").append(this.planAccessibility);
        sb.append(", dynamicModuleId=").append(this.dynamicModuleId).append(", playAnimation=").append(this.playAnimation).append(", sectionFooter=").append(this.sectionFooter).append(')');
        return sb.toString();
    }

    public RecommenderCellCardItem(String str, String str2, String str3, String str4, List<DescriptionDef> list, List<RecommendarCardFooter> list2, String str5, String str6, List<String> list3, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Float f, BigMediaPosition bigMediaPosition, CTA cta, CTA cta2, String str7, CTA cta3, String str8, String str9, RecommenderCardType recommenderCardType, String str10, String str11, String str12, boolean z, RecommendarCardIconText recommendarCardIconText) {
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(str7, "minAppVersion");
        Intrinsics.checkNotNullParameter(recommenderCardType, "cardType");
        this.header = str;
        this.headerIcon = str2;
        this.title = str3;
        this.subtitle = str4;
        this.description = list;
        this.footerList = list2;
        this.backgroundGradientStart = str5;
        this.backgroundGradientEnd = str6;
        this.barGradientColors = list3;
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

    public /* synthetic */ RecommenderCellCardItem(String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, List list3, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Float f, BigMediaPosition bigMediaPosition, CTA cta, CTA cta2, String str7, CTA cta3, String str8, String str9, RecommenderCardType recommenderCardType, String str10, String str11, String str12, boolean z, RecommendarCardIconText recommendarCardIconText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : list3, (i & 512) != 0 ? null : imageDefinition, (i & 1024) != 0 ? null : imageDefinition2, (i & 2048) != 0 ? null : imageDefinition3, (i & 4096) != 0 ? null : f, (i & 8192) != 0 ? null : bigMediaPosition, (i & 16384) != 0 ? null : cta, (32768 & i) != 0 ? null : cta2, str7, (131072 & i) != 0 ? null : cta3, (262144 & i) != 0 ? null : str8, (524288 & i) != 0 ? null : str9, recommenderCardType, (2097152 & i) != 0 ? null : str10, (4194304 & i) != 0 ? null : str11, (8388608 & i) != 0 ? null : str12, (16777216 & i) != 0 ? true : z, (i & 33554432) != 0 ? null : recommendarCardIconText);
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<DescriptionDef> getDescription() {
        return this.description;
    }

    public final List<RecommendarCardFooter> getFooterList() {
        return this.footerList;
    }

    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final List<String> getBarGradientColors() {
        return this.barGradientColors;
    }

    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    public final ImageDefinition getThumbnail() {
        return this.thumbnail;
    }

    public final ImageDefinition getBigMedia() {
        return this.bigMedia;
    }

    public final Float getBigMediaRatio() {
        return this.bigMediaRatio;
    }

    public final BigMediaPosition getBigMediaPosition() {
        return this.bigMediaPosition;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final RecommenderCardType getCardType() {
        return this.cardType;
    }

    public final String getSectionTitleAccessibility() {
        return this.sectionTitleAccessibility;
    }

    public final String getPlanAccessibility() {
        return this.planAccessibility;
    }

    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    public final boolean getPlayAnimation() {
        return this.playAnimation;
    }

    public final void setPlayAnimation(boolean z) {
        this.playAnimation = z;
    }

    public final RecommendarCardIconText getSectionFooter() {
        return this.sectionFooter;
    }

    public final void setSectionFooter(RecommendarCardIconText recommendarCardIconText) {
        this.sectionFooter = recommendarCardIconText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, getClass())) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.RecommenderCellCardItem");
        RecommenderCellCardItem recommenderCellCardItem = (RecommenderCellCardItem) other;
        return Intrinsics.areEqual(this.header, recommenderCellCardItem.header) && Intrinsics.areEqual(this.headerIcon, recommenderCellCardItem.headerIcon) && Intrinsics.areEqual(this.title, recommenderCellCardItem.title) && Intrinsics.areEqual(this.subtitle, recommenderCellCardItem.subtitle) && Intrinsics.areEqual(this.description, recommenderCellCardItem.description) && Intrinsics.areEqual(this.footerList, recommenderCellCardItem.footerList) && Intrinsics.areEqual(this.backgroundGradientStart, recommenderCellCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, recommenderCellCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.barGradientColors, recommenderCellCardItem.barGradientColors) && Intrinsics.areEqual(this.backgroundImage, recommenderCellCardItem.backgroundImage) && Intrinsics.areEqual(this.thumbnail, recommenderCellCardItem.thumbnail) && Intrinsics.areEqual(this.bigMedia, recommenderCellCardItem.bigMedia) && Intrinsics.areEqual(this.bigMediaRatio, recommenderCellCardItem.bigMediaRatio) && this.bigMediaPosition == recommenderCellCardItem.bigMediaPosition && Intrinsics.areEqual(this.primaryCta, recommenderCellCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, recommenderCellCardItem.secondaryCta) && Intrinsics.areEqual(this.minAppVersion, recommenderCellCardItem.minAppVersion) && Intrinsics.areEqual(this.moduleCTA, recommenderCellCardItem.moduleCTA) && Intrinsics.areEqual(this.sectionTitle, recommenderCellCardItem.sectionTitle) && Intrinsics.areEqual(this.analyticsListValue, recommenderCellCardItem.analyticsListValue) && this.cardType == recommenderCellCardItem.cardType && Intrinsics.areEqual(this.sectionTitleAccessibility, recommenderCellCardItem.sectionTitleAccessibility) && Intrinsics.areEqual(this.planAccessibility, recommenderCellCardItem.planAccessibility) && Intrinsics.areEqual(this.dynamicModuleId, recommenderCellCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sectionFooter, recommenderCellCardItem.sectionFooter);
    }
}
