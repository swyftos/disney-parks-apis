package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase;

import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\bF\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BË\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\u0004\b$\u0010%J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dHÆ\u0003JÍ\u0002\u0010b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dHÆ\u0001J\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010f\u001a\u00020gHÖ\u0001J\t\u0010h\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b?\u00101R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bB\u0010;R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0013\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bE\u00101R\u0013\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0019\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bG\u0010A¨\u0006i"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "", "header", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "subtitle", "image", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundGradientDirection", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "backgroundImageUrl", "", "backgroundImageType", "Lcom/disney/wdpro/support/dashboard/ImageType;", "accessibility", "moduleDeeplink", "moduleDeeplinkAnalyticsAction", "linkCategory", "pageDetailName", "contentId", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTATitle", "primaryCTADeeplink", "primaryCTAAccessibility", "primaryCTAAnalyticsAction", "primaryCTAAnalyticsData", "", "secondaryCTA", "secondaryCTATitle", "secondaryCTADeeplink", "secondaryCTAAccessibility", "secondaryCTAAnalyticsAction", "secondaryCTAAnalyticsData", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/flex/ColorUI;Landroid/graphics/drawable/GradientDrawable$Orientation;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "getSubtitle", "getImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundGradientDirection", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "getBackgroundImageUrl", "()Ljava/lang/String;", "getBackgroundImageType", "()Lcom/disney/wdpro/support/dashboard/ImageType;", "getAccessibility", "getModuleDeeplink", "getModuleDeeplinkAnalyticsAction", "getLinkCategory", "getPageDetailName", "getContentId", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTATitle", "getPrimaryCTADeeplink", "getPrimaryCTAAccessibility", "getPrimaryCTAAnalyticsAction", "getPrimaryCTAAnalyticsData", "()Ljava/util/List;", "getSecondaryCTA", "getSecondaryCTATitle", "getSecondaryCTADeeplink", "getSecondaryCTAAccessibility", "getSecondaryCTAAnalyticsAction", "getSecondaryCTAAnalyticsData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPostPurchasePassModule {
    public static final int $stable = 8;

    @Nullable
    private final String accessibility;

    @Nullable
    private final ColorUI backgroundGradient;

    @Nullable
    private final GradientDrawable.Orientation backgroundGradientDirection;

    @Nullable
    private final ImageType backgroundImageType;

    @Nullable
    private final String backgroundImageUrl;

    @Nullable
    private final String contentId;

    @Nullable
    private final Text header;

    @Nullable
    private final ImageDefinition image;

    @Nullable
    private final String linkCategory;

    @Nullable
    private final String moduleDeeplink;

    @Nullable
    private final String moduleDeeplinkAnalyticsAction;

    @Nullable
    private final String pageDetailName;

    @Nullable
    private final CTA primaryCTA;

    @Nullable
    private final String primaryCTAAccessibility;

    @Nullable
    private final String primaryCTAAnalyticsAction;

    @Nullable
    private final List<String> primaryCTAAnalyticsData;

    @Nullable
    private final String primaryCTADeeplink;

    @Nullable
    private final String primaryCTATitle;

    @Nullable
    private final CTA secondaryCTA;

    @Nullable
    private final String secondaryCTAAccessibility;

    @Nullable
    private final String secondaryCTAAnalyticsAction;

    @Nullable
    private final List<String> secondaryCTAAnalyticsData;

    @Nullable
    private final String secondaryCTADeeplink;

    @Nullable
    private final String secondaryCTATitle;

    @Nullable
    private final Text subtitle;

    @Nullable
    private final Text title;

    public RecommenderPostPurchasePassModule() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPostPurchasePassModule copy$default(RecommenderPostPurchasePassModule recommenderPostPurchasePassModule, Text text, Text text2, Text text3, ImageDefinition imageDefinition, ColorUI colorUI, GradientDrawable.Orientation orientation, String str, ImageType imageType, String str2, String str3, String str4, String str5, String str6, String str7, CTA cta, String str8, String str9, String str10, String str11, List list, CTA cta2, String str12, String str13, String str14, String str15, List list2, int i, Object obj) {
        List list3;
        String str16;
        Text text4 = (i & 1) != 0 ? recommenderPostPurchasePassModule.header : text;
        Text text5 = (i & 2) != 0 ? recommenderPostPurchasePassModule.title : text2;
        Text text6 = (i & 4) != 0 ? recommenderPostPurchasePassModule.subtitle : text3;
        ImageDefinition imageDefinition2 = (i & 8) != 0 ? recommenderPostPurchasePassModule.image : imageDefinition;
        ColorUI colorUI2 = (i & 16) != 0 ? recommenderPostPurchasePassModule.backgroundGradient : colorUI;
        GradientDrawable.Orientation orientation2 = (i & 32) != 0 ? recommenderPostPurchasePassModule.backgroundGradientDirection : orientation;
        String str17 = (i & 64) != 0 ? recommenderPostPurchasePassModule.backgroundImageUrl : str;
        ImageType imageType2 = (i & 128) != 0 ? recommenderPostPurchasePassModule.backgroundImageType : imageType;
        String str18 = (i & 256) != 0 ? recommenderPostPurchasePassModule.accessibility : str2;
        String str19 = (i & 512) != 0 ? recommenderPostPurchasePassModule.moduleDeeplink : str3;
        String str20 = (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderPostPurchasePassModule.moduleDeeplinkAnalyticsAction : str4;
        String str21 = (i & 2048) != 0 ? recommenderPostPurchasePassModule.linkCategory : str5;
        String str22 = (i & 4096) != 0 ? recommenderPostPurchasePassModule.pageDetailName : str6;
        String str23 = (i & 8192) != 0 ? recommenderPostPurchasePassModule.contentId : str7;
        Text text7 = text4;
        CTA cta3 = (i & 16384) != 0 ? recommenderPostPurchasePassModule.primaryCTA : cta;
        String str24 = (i & 32768) != 0 ? recommenderPostPurchasePassModule.primaryCTATitle : str8;
        String str25 = (i & 65536) != 0 ? recommenderPostPurchasePassModule.primaryCTADeeplink : str9;
        String str26 = (i & 131072) != 0 ? recommenderPostPurchasePassModule.primaryCTAAccessibility : str10;
        String str27 = (i & 262144) != 0 ? recommenderPostPurchasePassModule.primaryCTAAnalyticsAction : str11;
        List list4 = (i & 524288) != 0 ? recommenderPostPurchasePassModule.primaryCTAAnalyticsData : list;
        CTA cta4 = (i & 1048576) != 0 ? recommenderPostPurchasePassModule.secondaryCTA : cta2;
        String str28 = (i & 2097152) != 0 ? recommenderPostPurchasePassModule.secondaryCTATitle : str12;
        String str29 = (i & 4194304) != 0 ? recommenderPostPurchasePassModule.secondaryCTADeeplink : str13;
        String str30 = (i & 8388608) != 0 ? recommenderPostPurchasePassModule.secondaryCTAAccessibility : str14;
        String str31 = (i & 16777216) != 0 ? recommenderPostPurchasePassModule.secondaryCTAAnalyticsAction : str15;
        if ((i & 33554432) != 0) {
            str16 = str31;
            list3 = recommenderPostPurchasePassModule.secondaryCTAAnalyticsData;
        } else {
            list3 = list2;
            str16 = str31;
        }
        return recommenderPostPurchasePassModule.copy(text7, text5, text6, imageDefinition2, colorUI2, orientation2, str17, imageType2, str18, str19, str20, str21, str22, str23, cta3, str24, str25, str26, str27, list4, cta4, str28, str29, str30, str16, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModuleDeeplink() {
        return this.moduleDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getModuleDeeplinkAnalyticsAction() {
        return this.moduleDeeplinkAnalyticsAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPrimaryCTADeeplink() {
        return this.primaryCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPrimaryCTAAnalyticsAction() {
        return this.primaryCTAAnalyticsAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    public final List<String> component20() {
        return this.primaryCTAAnalyticsData;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSecondaryCTADeeplink() {
        return this.secondaryCTADeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSecondaryCTAAnalyticsAction() {
        return this.secondaryCTAAnalyticsAction;
    }

    @Nullable
    public final List<String> component26() {
        return this.secondaryCTAAnalyticsData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageDefinition getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GradientDrawable.Orientation getBackgroundGradientDirection() {
        return this.backgroundGradientDirection;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageType getBackgroundImageType() {
        return this.backgroundImageType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final RecommenderPostPurchasePassModule copy(@Nullable Text header, @Nullable Text title, @Nullable Text subtitle, @Nullable ImageDefinition image, @Nullable ColorUI backgroundGradient, @Nullable GradientDrawable.Orientation backgroundGradientDirection, @Nullable String backgroundImageUrl, @Nullable ImageType backgroundImageType, @Nullable String accessibility, @Nullable String moduleDeeplink, @Nullable String moduleDeeplinkAnalyticsAction, @Nullable String linkCategory, @Nullable String pageDetailName, @Nullable String contentId, @Nullable CTA primaryCTA, @Nullable String primaryCTATitle, @Nullable String primaryCTADeeplink, @Nullable String primaryCTAAccessibility, @Nullable String primaryCTAAnalyticsAction, @Nullable List<String> primaryCTAAnalyticsData, @Nullable CTA secondaryCTA, @Nullable String secondaryCTATitle, @Nullable String secondaryCTADeeplink, @Nullable String secondaryCTAAccessibility, @Nullable String secondaryCTAAnalyticsAction, @Nullable List<String> secondaryCTAAnalyticsData) {
        return new RecommenderPostPurchasePassModule(header, title, subtitle, image, backgroundGradient, backgroundGradientDirection, backgroundImageUrl, backgroundImageType, accessibility, moduleDeeplink, moduleDeeplinkAnalyticsAction, linkCategory, pageDetailName, contentId, primaryCTA, primaryCTATitle, primaryCTADeeplink, primaryCTAAccessibility, primaryCTAAnalyticsAction, primaryCTAAnalyticsData, secondaryCTA, secondaryCTATitle, secondaryCTADeeplink, secondaryCTAAccessibility, secondaryCTAAnalyticsAction, secondaryCTAAnalyticsData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPostPurchasePassModule)) {
            return false;
        }
        RecommenderPostPurchasePassModule recommenderPostPurchasePassModule = (RecommenderPostPurchasePassModule) other;
        return Intrinsics.areEqual(this.header, recommenderPostPurchasePassModule.header) && Intrinsics.areEqual(this.title, recommenderPostPurchasePassModule.title) && Intrinsics.areEqual(this.subtitle, recommenderPostPurchasePassModule.subtitle) && Intrinsics.areEqual(this.image, recommenderPostPurchasePassModule.image) && Intrinsics.areEqual(this.backgroundGradient, recommenderPostPurchasePassModule.backgroundGradient) && this.backgroundGradientDirection == recommenderPostPurchasePassModule.backgroundGradientDirection && Intrinsics.areEqual(this.backgroundImageUrl, recommenderPostPurchasePassModule.backgroundImageUrl) && this.backgroundImageType == recommenderPostPurchasePassModule.backgroundImageType && Intrinsics.areEqual(this.accessibility, recommenderPostPurchasePassModule.accessibility) && Intrinsics.areEqual(this.moduleDeeplink, recommenderPostPurchasePassModule.moduleDeeplink) && Intrinsics.areEqual(this.moduleDeeplinkAnalyticsAction, recommenderPostPurchasePassModule.moduleDeeplinkAnalyticsAction) && Intrinsics.areEqual(this.linkCategory, recommenderPostPurchasePassModule.linkCategory) && Intrinsics.areEqual(this.pageDetailName, recommenderPostPurchasePassModule.pageDetailName) && Intrinsics.areEqual(this.contentId, recommenderPostPurchasePassModule.contentId) && Intrinsics.areEqual(this.primaryCTA, recommenderPostPurchasePassModule.primaryCTA) && Intrinsics.areEqual(this.primaryCTATitle, recommenderPostPurchasePassModule.primaryCTATitle) && Intrinsics.areEqual(this.primaryCTADeeplink, recommenderPostPurchasePassModule.primaryCTADeeplink) && Intrinsics.areEqual(this.primaryCTAAccessibility, recommenderPostPurchasePassModule.primaryCTAAccessibility) && Intrinsics.areEqual(this.primaryCTAAnalyticsAction, recommenderPostPurchasePassModule.primaryCTAAnalyticsAction) && Intrinsics.areEqual(this.primaryCTAAnalyticsData, recommenderPostPurchasePassModule.primaryCTAAnalyticsData) && Intrinsics.areEqual(this.secondaryCTA, recommenderPostPurchasePassModule.secondaryCTA) && Intrinsics.areEqual(this.secondaryCTATitle, recommenderPostPurchasePassModule.secondaryCTATitle) && Intrinsics.areEqual(this.secondaryCTADeeplink, recommenderPostPurchasePassModule.secondaryCTADeeplink) && Intrinsics.areEqual(this.secondaryCTAAccessibility, recommenderPostPurchasePassModule.secondaryCTAAccessibility) && Intrinsics.areEqual(this.secondaryCTAAnalyticsAction, recommenderPostPurchasePassModule.secondaryCTAAnalyticsAction) && Intrinsics.areEqual(this.secondaryCTAAnalyticsData, recommenderPostPurchasePassModule.secondaryCTAAnalyticsData);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final GradientDrawable.Orientation getBackgroundGradientDirection() {
        return this.backgroundGradientDirection;
    }

    @Nullable
    public final ImageType getBackgroundImageType() {
        return this.backgroundImageType;
    }

    @Nullable
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @Nullable
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    public final ImageDefinition getImage() {
        return this.image;
    }

    @Nullable
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @Nullable
    public final String getModuleDeeplink() {
        return this.moduleDeeplink;
    }

    @Nullable
    public final String getModuleDeeplinkAnalyticsAction() {
        return this.moduleDeeplinkAnalyticsAction;
    }

    @Nullable
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @Nullable
    public final String getPrimaryCTAAnalyticsAction() {
        return this.primaryCTAAnalyticsAction;
    }

    @Nullable
    public final List<String> getPrimaryCTAAnalyticsData() {
        return this.primaryCTAAnalyticsData;
    }

    @Nullable
    public final String getPrimaryCTADeeplink() {
        return this.primaryCTADeeplink;
    }

    @Nullable
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    public final String getSecondaryCTAAnalyticsAction() {
        return this.secondaryCTAAnalyticsAction;
    }

    @Nullable
    public final List<String> getSecondaryCTAAnalyticsData() {
        return this.secondaryCTAAnalyticsData;
    }

    @Nullable
    public final String getSecondaryCTADeeplink() {
        return this.secondaryCTADeeplink;
    }

    @Nullable
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        Text text = this.header;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        Text text2 = this.title;
        int iHashCode2 = (iHashCode + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (text3 == null ? 0 : text3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.image;
        int iHashCode4 = (iHashCode3 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ColorUI colorUI = this.backgroundGradient;
        int iHashCode5 = (iHashCode4 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        GradientDrawable.Orientation orientation = this.backgroundGradientDirection;
        int iHashCode6 = (iHashCode5 + (orientation == null ? 0 : orientation.hashCode())) * 31;
        String str = this.backgroundImageUrl;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        ImageType imageType = this.backgroundImageType;
        int iHashCode8 = (iHashCode7 + (imageType == null ? 0 : imageType.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.moduleDeeplink;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.moduleDeeplinkAnalyticsAction;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkCategory;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pageDetailName;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contentId;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode15 = (iHashCode14 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str8 = this.primaryCTATitle;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.primaryCTADeeplink;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.primaryCTAAccessibility;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.primaryCTAAnalyticsAction;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<String> list = this.primaryCTAAnalyticsData;
        int iHashCode20 = (iHashCode19 + (list == null ? 0 : list.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode21 = (iHashCode20 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str12 = this.secondaryCTATitle;
        int iHashCode22 = (iHashCode21 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.secondaryCTADeeplink;
        int iHashCode23 = (iHashCode22 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.secondaryCTAAccessibility;
        int iHashCode24 = (iHashCode23 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.secondaryCTAAnalyticsAction;
        int iHashCode25 = (iHashCode24 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<String> list2 = this.secondaryCTAAnalyticsData;
        return iHashCode25 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPostPurchasePassModule(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", image=" + this.image + ", backgroundGradient=" + this.backgroundGradient + ", backgroundGradientDirection=" + this.backgroundGradientDirection + ", backgroundImageUrl=" + this.backgroundImageUrl + ", backgroundImageType=" + this.backgroundImageType + ", accessibility=" + this.accessibility + ", moduleDeeplink=" + this.moduleDeeplink + ", moduleDeeplinkAnalyticsAction=" + this.moduleDeeplinkAnalyticsAction + ", linkCategory=" + this.linkCategory + ", pageDetailName=" + this.pageDetailName + ", contentId=" + this.contentId + ", primaryCTA=" + this.primaryCTA + ", primaryCTATitle=" + this.primaryCTATitle + ", primaryCTADeeplink=" + this.primaryCTADeeplink + ", primaryCTAAccessibility=" + this.primaryCTAAccessibility + ", primaryCTAAnalyticsAction=" + this.primaryCTAAnalyticsAction + ", primaryCTAAnalyticsData=" + this.primaryCTAAnalyticsData + ", secondaryCTA=" + this.secondaryCTA + ", secondaryCTATitle=" + this.secondaryCTATitle + ", secondaryCTADeeplink=" + this.secondaryCTADeeplink + ", secondaryCTAAccessibility=" + this.secondaryCTAAccessibility + ", secondaryCTAAnalyticsAction=" + this.secondaryCTAAnalyticsAction + ", secondaryCTAAnalyticsData=" + this.secondaryCTAAnalyticsData + ")";
    }

    public RecommenderPostPurchasePassModule(@Nullable Text text, @Nullable Text text2, @Nullable Text text3, @Nullable ImageDefinition imageDefinition, @Nullable ColorUI colorUI, @Nullable GradientDrawable.Orientation orientation, @Nullable String str, @Nullable ImageType imageType, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable CTA cta, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable List<String> list, @Nullable CTA cta2, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable List<String> list2) {
        this.header = text;
        this.title = text2;
        this.subtitle = text3;
        this.image = imageDefinition;
        this.backgroundGradient = colorUI;
        this.backgroundGradientDirection = orientation;
        this.backgroundImageUrl = str;
        this.backgroundImageType = imageType;
        this.accessibility = str2;
        this.moduleDeeplink = str3;
        this.moduleDeeplinkAnalyticsAction = str4;
        this.linkCategory = str5;
        this.pageDetailName = str6;
        this.contentId = str7;
        this.primaryCTA = cta;
        this.primaryCTATitle = str8;
        this.primaryCTADeeplink = str9;
        this.primaryCTAAccessibility = str10;
        this.primaryCTAAnalyticsAction = str11;
        this.primaryCTAAnalyticsData = list;
        this.secondaryCTA = cta2;
        this.secondaryCTATitle = str12;
        this.secondaryCTADeeplink = str13;
        this.secondaryCTAAccessibility = str14;
        this.secondaryCTAAnalyticsAction = str15;
        this.secondaryCTAAnalyticsData = list2;
    }

    public /* synthetic */ RecommenderPostPurchasePassModule(Text text, Text text2, Text text3, ImageDefinition imageDefinition, ColorUI colorUI, GradientDrawable.Orientation orientation, String str, ImageType imageType, String str2, String str3, String str4, String str5, String str6, String str7, CTA cta, String str8, String str9, String str10, String str11, List list, CTA cta2, String str12, String str13, String str14, String str15, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : text, (i & 2) != 0 ? null : text2, (i & 4) != 0 ? null : text3, (i & 8) != 0 ? null : imageDefinition, (i & 16) != 0 ? null : colorUI, (i & 32) != 0 ? null : orientation, (i & 64) != 0 ? null : str, (i & 128) != 0 ? null : imageType, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : str3, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : str4, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : cta, (i & 32768) != 0 ? null : str8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? null : str10, (i & 262144) != 0 ? null : str11, (i & 524288) != 0 ? null : list, (i & 1048576) != 0 ? null : cta2, (i & 2097152) != 0 ? null : str12, (i & 4194304) != 0 ? null : str13, (i & 8388608) != 0 ? null : str14, (i & 16777216) != 0 ? null : str15, (i & 33554432) != 0 ? null : list2);
    }
}
