package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bã\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020'¢\u0006\u0002\u0010(J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010d\u001a\u00020%HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010f\u001a\u00020'HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010h\u001a\u00020\nHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jç\u0002\u0010m\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'HÆ\u0001J\u0013\u0010n\u001a\u00020o2\b\u0010p\u001a\u0004\u0018\u00010qHÖ\u0003J\t\u0010r\u001a\u00020sHÖ\u0001J\t\u0010t\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0013\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b@\u0010<R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\bA\u0010<R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010*R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010/R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bI\u0010-R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bL\u0010/R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010*R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010/¨\u0006u"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "entityType", "entityTypeIcon", "entityTypeIconColorHex", "title", "subtitle", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "designElement", "designElementColorHex", "statusBarText", "statusBarColorHex", "topImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "bottomImage", "fullImage", "defaultMinWait", "waitTime", "waitTimeDescription", "waitTimeBackgroundColorHex", "facetId", "facilityId", "backgroundColorHex", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColorHex", "getBottomImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getDefaultMinWait", "()Lcom/disney/wdpro/support/dashboard/Text;", "getDesignElement", "getDesignElementColorHex", "getDynamicModuleId", "getEntityType", "getEntityTypeIcon", "getEntityTypeIconColorHex", "getFacetId", "getFacilityId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFullImage", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getPrimaryCta", "getSecondaryCta", "getSourceGroupId", "getStatusBarColorHex", "getStatusBarText", "getSubtitle", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getTopImage", "getUpdatedAt", "()J", "getWaitTime", "getWaitTimeBackgroundColorHex", "getWaitTimeDescription", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubFacilityCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final ImageDefinition bottomImage;
    private final Text defaultMinWait;
    private final String designElement;
    private final String designElementColorHex;
    private final String dynamicModuleId;
    private final Text entityType;
    private final String entityTypeIcon;
    private final String entityTypeIconColorHex;
    private final String facetId;
    private final String facilityId;
    private final CardItem.Feature feature;
    private final ImageDefinition fullImage;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final String statusBarColorHex;
    private final Text statusBarText;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final ImageDefinition topImage;
    private final long updatedAt;
    private final Text waitTime;
    private final String waitTimeBackgroundColorHex;
    private final Text waitTimeDescription;

    public HubFacilityCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741823, null);
    }

    public static /* synthetic */ HubFacilityCardItem copy$default(HubFacilityCardItem hubFacilityCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, Text text5, String str8, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str9, String str10, String str11, String str12, CardItem.Feature feature, CardItem.Template template, int i, Object obj) {
        CardItem.Module moduleId = (i & 1) != 0 ? hubFacilityCardItem.getModuleId() : module;
        return hubFacilityCardItem.copy(moduleId, (i & 2) != 0 ? hubFacilityCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? hubFacilityCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? hubFacilityCardItem.getModuleName() : text, (i & 16) != 0 ? hubFacilityCardItem.getUpdatedAt() : j, (i & 32) != 0 ? hubFacilityCardItem.getAnalyticsListValue() : str3, (i & 64) != 0 ? hubFacilityCardItem.entityType : text2, (i & 128) != 0 ? hubFacilityCardItem.entityTypeIcon : str4, (i & 256) != 0 ? hubFacilityCardItem.entityTypeIconColorHex : str5, (i & 512) != 0 ? hubFacilityCardItem.title : text3, (i & 1024) != 0 ? hubFacilityCardItem.subtitle : text4, (i & 2048) != 0 ? hubFacilityCardItem.primaryCta : cta, (i & 4096) != 0 ? hubFacilityCardItem.secondaryCta : cta2, (i & 8192) != 0 ? hubFacilityCardItem.moduleCta : cta3, (i & 16384) != 0 ? hubFacilityCardItem.designElement : str6, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? hubFacilityCardItem.designElementColorHex : str7, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? hubFacilityCardItem.statusBarText : text5, (i & 131072) != 0 ? hubFacilityCardItem.statusBarColorHex : str8, (i & 262144) != 0 ? hubFacilityCardItem.topImage : imageDefinition, (i & 524288) != 0 ? hubFacilityCardItem.bottomImage : imageDefinition2, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? hubFacilityCardItem.fullImage : imageDefinition3, (i & 2097152) != 0 ? hubFacilityCardItem.defaultMinWait : text6, (i & 4194304) != 0 ? hubFacilityCardItem.waitTime : text7, (i & 8388608) != 0 ? hubFacilityCardItem.waitTimeDescription : text8, (i & 16777216) != 0 ? hubFacilityCardItem.waitTimeBackgroundColorHex : str9, (i & 33554432) != 0 ? hubFacilityCardItem.facetId : str10, (i & 67108864) != 0 ? hubFacilityCardItem.facilityId : str11, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? hubFacilityCardItem.backgroundColorHex : str12, (i & 268435456) != 0 ? hubFacilityCardItem.getFeature() : feature, (i & 536870912) != 0 ? hubFacilityCardItem.getTemplateType() : template);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDesignElement() {
        return this.designElement;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDesignElementColorHex() {
        return this.designElementColorHex;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Text getStatusBarText() {
        return this.statusBarText;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getStatusBarColorHex() {
        return this.statusBarColorHex;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final ImageDefinition getTopImage() {
        return this.topImage;
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final ImageDefinition getBottomImage() {
        return this.bottomImage;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ImageDefinition getFullImage() {
        return this.fullImage;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Text getDefaultMinWait() {
        return this.defaultMinWait;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Text getWaitTime() {
        return this.waitTime;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Text getWaitTimeDescription() {
        return this.waitTimeDescription;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getWaitTimeBackgroundColorHex() {
        return this.waitTimeBackgroundColorHex;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getFacetId() {
        return this.facetId;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final CardItem.Feature component29() {
        return getFeature();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    public final CardItem.Template component30() {
        return getTemplateType();
    }

    public final Text component4() {
        return getModuleName();
    }

    public final long component5() {
        return getUpdatedAt();
    }

    public final String component6() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEntityTypeIconColorHex() {
        return this.entityTypeIconColorHex;
    }

    public final HubFacilityCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, String analyticsListValue, Text entityType, String entityTypeIcon, String entityTypeIconColorHex, Text title, Text subtitle, CTA primaryCta, CTA secondaryCta, CTA moduleCta, String designElement, String designElementColorHex, Text statusBarText, String statusBarColorHex, ImageDefinition topImage, ImageDefinition bottomImage, ImageDefinition fullImage, Text defaultMinWait, Text waitTime, Text waitTimeDescription, String waitTimeBackgroundColorHex, String facetId, String facilityId, String backgroundColorHex, CardItem.Feature feature, CardItem.Template templateType) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        return new HubFacilityCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, entityType, entityTypeIcon, entityTypeIconColorHex, title, subtitle, primaryCta, secondaryCta, moduleCta, designElement, designElementColorHex, statusBarText, statusBarColorHex, topImage, bottomImage, fullImage, defaultMinWait, waitTime, waitTimeDescription, waitTimeBackgroundColorHex, facetId, facilityId, backgroundColorHex, feature, templateType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubFacilityCardItem)) {
            return false;
        }
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) other;
        return getModuleId() == hubFacilityCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), hubFacilityCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), hubFacilityCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), hubFacilityCardItem.getModuleName()) && getUpdatedAt() == hubFacilityCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), hubFacilityCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.entityType, hubFacilityCardItem.entityType) && Intrinsics.areEqual(this.entityTypeIcon, hubFacilityCardItem.entityTypeIcon) && Intrinsics.areEqual(this.entityTypeIconColorHex, hubFacilityCardItem.entityTypeIconColorHex) && Intrinsics.areEqual(this.title, hubFacilityCardItem.title) && Intrinsics.areEqual(this.subtitle, hubFacilityCardItem.subtitle) && Intrinsics.areEqual(this.primaryCta, hubFacilityCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hubFacilityCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, hubFacilityCardItem.moduleCta) && Intrinsics.areEqual(this.designElement, hubFacilityCardItem.designElement) && Intrinsics.areEqual(this.designElementColorHex, hubFacilityCardItem.designElementColorHex) && Intrinsics.areEqual(this.statusBarText, hubFacilityCardItem.statusBarText) && Intrinsics.areEqual(this.statusBarColorHex, hubFacilityCardItem.statusBarColorHex) && Intrinsics.areEqual(this.topImage, hubFacilityCardItem.topImage) && Intrinsics.areEqual(this.bottomImage, hubFacilityCardItem.bottomImage) && Intrinsics.areEqual(this.fullImage, hubFacilityCardItem.fullImage) && Intrinsics.areEqual(this.defaultMinWait, hubFacilityCardItem.defaultMinWait) && Intrinsics.areEqual(this.waitTime, hubFacilityCardItem.waitTime) && Intrinsics.areEqual(this.waitTimeDescription, hubFacilityCardItem.waitTimeDescription) && Intrinsics.areEqual(this.waitTimeBackgroundColorHex, hubFacilityCardItem.waitTimeBackgroundColorHex) && Intrinsics.areEqual(this.facetId, hubFacilityCardItem.facetId) && Intrinsics.areEqual(this.facilityId, hubFacilityCardItem.facilityId) && Intrinsics.areEqual(this.backgroundColorHex, hubFacilityCardItem.backgroundColorHex) && getFeature() == hubFacilityCardItem.getFeature() && getTemplateType() == hubFacilityCardItem.getTemplateType();
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Text text = this.entityType;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        String str = this.entityTypeIcon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entityTypeIconColorHex;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode8 = (iHashCode7 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode9 = (iHashCode8 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str3 = this.designElement;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.designElementColorHex;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Text text4 = this.statusBarText;
        int iHashCode12 = (iHashCode11 + (text4 == null ? 0 : text4.hashCode())) * 31;
        String str5 = this.statusBarColorHex;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ImageDefinition imageDefinition = this.topImage;
        int iHashCode14 = (iHashCode13 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.bottomImage;
        int iHashCode15 = (iHashCode14 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.fullImage;
        int iHashCode16 = (iHashCode15 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        Text text5 = this.defaultMinWait;
        int iHashCode17 = (iHashCode16 + (text5 == null ? 0 : text5.hashCode())) * 31;
        Text text6 = this.waitTime;
        int iHashCode18 = (iHashCode17 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.waitTimeDescription;
        int iHashCode19 = (iHashCode18 + (text7 == null ? 0 : text7.hashCode())) * 31;
        String str6 = this.waitTimeBackgroundColorHex;
        int iHashCode20 = (iHashCode19 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.facetId;
        int iHashCode21 = (iHashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.facilityId;
        int iHashCode22 = (iHashCode21 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.backgroundColorHex;
        return ((((iHashCode22 + (str9 != null ? str9.hashCode() : 0)) * 31) + getFeature().hashCode()) * 31) + getTemplateType().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HubFacilityCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", entityType=").append(this.entityType).append(", entityTypeIcon=").append(this.entityTypeIcon).append(", entityTypeIconColorHex=").append(this.entityTypeIconColorHex).append(", title=").append(this.title).append(", subtitle=").append(this.subtitle).append(", primaryCta=");
        sb.append(this.primaryCta).append(", secondaryCta=").append(this.secondaryCta).append(", moduleCta=").append(this.moduleCta).append(", designElement=").append(this.designElement).append(", designElementColorHex=").append(this.designElementColorHex).append(", statusBarText=").append(this.statusBarText).append(", statusBarColorHex=").append(this.statusBarColorHex).append(", topImage=").append(this.topImage).append(", bottomImage=").append(this.bottomImage).append(", fullImage=").append(this.fullImage).append(", defaultMinWait=").append(this.defaultMinWait).append(", waitTime=").append(this.waitTime);
        sb.append(", waitTimeDescription=").append(this.waitTimeDescription).append(", waitTimeBackgroundColorHex=").append(this.waitTimeBackgroundColorHex).append(", facetId=").append(this.facetId).append(", facilityId=").append(this.facilityId).append(", backgroundColorHex=").append(this.backgroundColorHex).append(", feature=").append(getFeature()).append(", templateType=").append(getTemplateType()).append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFacilityCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, Text text5, String str8, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str9, String str10, String str11, String str12, CardItem.Feature feature, CardItem.Template template, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FACILITY : module;
        String id = (i & 2) != 0 ? module2.getId() : str;
        String str13 = (i & 4) != 0 ? null : str2;
        Text text9 = (i & 8) != 0 ? null : text;
        long jCurrentTimeMillis = (i & 16) != 0 ? System.currentTimeMillis() : j;
        String str14 = (i & 32) != 0 ? null : str3;
        Text text10 = (i & 64) != 0 ? null : text2;
        String str15 = (i & 128) != 0 ? null : str4;
        String str16 = (i & 256) != 0 ? null : str5;
        Text text11 = (i & 512) != 0 ? null : text3;
        Text text12 = (i & 1024) != 0 ? null : text4;
        CTA cta4 = (i & 2048) != 0 ? null : cta;
        CTA cta5 = (i & 4096) != 0 ? null : cta2;
        CTA cta6 = (i & 8192) != 0 ? null : cta3;
        this(module2, id, str13, text9, jCurrentTimeMillis, str14, text10, str15, str16, text11, text12, cta4, cta5, cta6, (i & 16384) != 0 ? null : str6, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? null : str7, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : text5, (i & 131072) != 0 ? null : str8, (i & 262144) != 0 ? null : imageDefinition, (i & 524288) != 0 ? null : imageDefinition2, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : imageDefinition3, (i & 2097152) != 0 ? null : text6, (i & 4194304) != 0 ? null : text7, (i & 8388608) != 0 ? null : text8, (i & 16777216) != 0 ? null : str9, (i & 33554432) != 0 ? null : str10, (i & 67108864) != 0 ? null : str11, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : str12, (i & 268435456) != 0 ? CardItem.Feature.HUB : feature, (i & 536870912) != 0 ? CardItem.Template.HUB_FACILITY : template);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Text getEntityType() {
        return this.entityType;
    }

    public final String getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    public final String getEntityTypeIconColorHex() {
        return this.entityTypeIconColorHex;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public final String getDesignElement() {
        return this.designElement;
    }

    public final String getDesignElementColorHex() {
        return this.designElementColorHex;
    }

    public final Text getStatusBarText() {
        return this.statusBarText;
    }

    public final String getStatusBarColorHex() {
        return this.statusBarColorHex;
    }

    public final ImageDefinition getTopImage() {
        return this.topImage;
    }

    public final ImageDefinition getBottomImage() {
        return this.bottomImage;
    }

    public final ImageDefinition getFullImage() {
        return this.fullImage;
    }

    public final Text getDefaultMinWait() {
        return this.defaultMinWait;
    }

    public final Text getWaitTime() {
        return this.waitTime;
    }

    public final Text getWaitTimeDescription() {
        return this.waitTimeDescription;
    }

    public final String getWaitTimeBackgroundColorHex() {
        return this.waitTimeBackgroundColorHex;
    }

    public final String getFacetId() {
        return this.facetId;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubFacilityCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, Text text5, String str8, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str9, String str10, String str11, String str12, CardItem.Feature feature, CardItem.Template template) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(template, "templateType");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.entityType = text2;
        this.entityTypeIcon = str4;
        this.entityTypeIconColorHex = str5;
        this.title = text3;
        this.subtitle = text4;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.designElement = str6;
        this.designElementColorHex = str7;
        this.statusBarText = text5;
        this.statusBarColorHex = str8;
        this.topImage = imageDefinition;
        this.bottomImage = imageDefinition2;
        this.fullImage = imageDefinition3;
        this.defaultMinWait = text6;
        this.waitTime = text7;
        this.waitTimeDescription = text8;
        this.waitTimeBackgroundColorHex = str9;
        this.facetId = str10;
        this.facilityId = str11;
        this.backgroundColorHex = str12;
        this.feature = feature;
        this.templateType = template;
    }
}
