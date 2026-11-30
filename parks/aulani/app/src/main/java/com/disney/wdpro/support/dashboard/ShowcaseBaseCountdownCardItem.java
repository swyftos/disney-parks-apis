package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.dashboard.countdown.CountdownDigits;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010*J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010[\u001a\u00020\u0013HÆ\u0003J\u0017\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015HÆ\u0003J\t\u0010]\u001a\u00020\u0017HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010=J\u000b\u0010`\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\bHÆ\u0003Jú\u0002\u0010v\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010wJ\u0013\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010{HÖ\u0003J\t\u0010|\u001a\u00020}HÖ\u0001J\t\u0010~\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010.R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0013\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0013\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\"\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010,R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u00105R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010.R\u0013\u0010#\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0016\u0010\f\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00100R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010.R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u00100R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u00100R\u0013\u0010$\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bP\u0010.R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u00105R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010.R\u0014\u0010S\u001a\u00020TX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010.¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "subtitle", "minitext", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "impressionTrackingAnalytics", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "eventStartDate", "", "beforeImage", "afterImage", "afterPrimaryCta", "afterSecondaryCta", "afterModuleCta", "afterTitle", "days", "hours", "minutes", "seconds", "beforeImageAccessibility", "afterImageAccessibility", "digits", "Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "labelTextColorHex", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/Long;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;Ljava/lang/String;)V", "getAfterImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getAfterImageAccessibility", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAfterModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getAfterPrimaryCta", "getAfterSecondaryCta", "getAfterTitle", "getAnalyticsListValue", "()Ljava/lang/String;", "getBeforeImage", "getBeforeImageAccessibility", "getDays", "getDigits", "()Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "getDynamicModuleId", "getEventStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getHours", "getImageDefinition", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getLabelTextColorHex", "getMinitext", "getMinutes", "getModuleCta", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getPrimaryCta", "getSecondaryCta", "getSeconds", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/Long;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShowcaseBaseCountdownCardItem extends ShowcaseCardItem {
    private final ImageDefinition afterImage;
    private final Text afterImageAccessibility;
    private final CTA afterModuleCta;
    private final CTA afterPrimaryCta;
    private final CTA afterSecondaryCta;
    private final Text afterTitle;
    private final String analyticsListValue;
    private final ImageDefinition beforeImage;
    private final Text beforeImageAccessibility;
    private final Text days;
    private final CountdownDigits digits;
    private final String dynamicModuleId;
    private final Long eventStartDate;
    private final CardItem.Feature feature;
    private final Text hours;
    private final ImageDefinition imageDefinition;
    private final ImageOrientation imageOrientation;
    private final Map<String, String> impressionTrackingAnalytics;
    private final String labelTextColorHex;
    private final Text minitext;
    private final Text minutes;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final Text seconds;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseBaseCountdownCardItem copy$default(ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItem, CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map map, CardItem.Feature feature, String str3, Long l, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta4, CTA cta5, CTA cta6, Text text5, Text text6, Text text7, Text text8, Text text9, Text text10, Text text11, CountdownDigits countdownDigits, String str4, int i, Object obj) {
        String str5;
        CountdownDigits countdownDigits2;
        CardItem.Module moduleId = (i & 1) != 0 ? showcaseBaseCountdownCardItem.getModuleId() : module;
        String dynamicModuleId = (i & 2) != 0 ? showcaseBaseCountdownCardItem.getDynamicModuleId() : str;
        String sourceGroupId = (i & 4) != 0 ? showcaseBaseCountdownCardItem.getSourceGroupId() : str2;
        Text moduleName = (i & 8) != 0 ? showcaseBaseCountdownCardItem.getModuleName() : text;
        CTA primaryCta = (i & 16) != 0 ? showcaseBaseCountdownCardItem.getPrimaryCta() : cta;
        CTA secondaryCta = (i & 32) != 0 ? showcaseBaseCountdownCardItem.getSecondaryCta() : cta2;
        CTA moduleCta = (i & 64) != 0 ? showcaseBaseCountdownCardItem.getModuleCta() : cta3;
        ImageDefinition imageDefinition4 = (i & 128) != 0 ? showcaseBaseCountdownCardItem.getImageDefinition() : imageDefinition;
        Text title = (i & 256) != 0 ? showcaseBaseCountdownCardItem.getTitle() : text2;
        Text subtitle = (i & 512) != 0 ? showcaseBaseCountdownCardItem.getSubtitle() : text3;
        Text minitext = (i & 1024) != 0 ? showcaseBaseCountdownCardItem.getMinitext() : text4;
        ImageOrientation imageOrientation2 = (i & 2048) != 0 ? showcaseBaseCountdownCardItem.getImageOrientation() : imageOrientation;
        Map impressionTrackingAnalytics = (i & 4096) != 0 ? showcaseBaseCountdownCardItem.getImpressionTrackingAnalytics() : map;
        CardItem.Feature feature2 = (i & 8192) != 0 ? showcaseBaseCountdownCardItem.getFeature() : feature;
        CardItem.Module module2 = moduleId;
        String analyticsListValue = (i & 16384) != 0 ? showcaseBaseCountdownCardItem.getAnalyticsListValue() : str3;
        Long l2 = (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? showcaseBaseCountdownCardItem.eventStartDate : l;
        ImageDefinition imageDefinition5 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? showcaseBaseCountdownCardItem.beforeImage : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 131072) != 0 ? showcaseBaseCountdownCardItem.afterImage : imageDefinition3;
        CTA cta7 = (i & 262144) != 0 ? showcaseBaseCountdownCardItem.afterPrimaryCta : cta4;
        CTA cta8 = (i & 524288) != 0 ? showcaseBaseCountdownCardItem.afterSecondaryCta : cta5;
        CTA cta9 = (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? showcaseBaseCountdownCardItem.afterModuleCta : cta6;
        Text text12 = (i & 2097152) != 0 ? showcaseBaseCountdownCardItem.afterTitle : text5;
        Text text13 = (i & 4194304) != 0 ? showcaseBaseCountdownCardItem.days : text6;
        Text text14 = (i & 8388608) != 0 ? showcaseBaseCountdownCardItem.hours : text7;
        Text text15 = (i & 16777216) != 0 ? showcaseBaseCountdownCardItem.minutes : text8;
        Text text16 = (i & 33554432) != 0 ? showcaseBaseCountdownCardItem.seconds : text9;
        Text text17 = (i & 67108864) != 0 ? showcaseBaseCountdownCardItem.beforeImageAccessibility : text10;
        Text text18 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? showcaseBaseCountdownCardItem.afterImageAccessibility : text11;
        CountdownDigits countdownDigits3 = (i & 268435456) != 0 ? showcaseBaseCountdownCardItem.digits : countdownDigits;
        if ((i & 536870912) != 0) {
            countdownDigits2 = countdownDigits3;
            str5 = showcaseBaseCountdownCardItem.labelTextColorHex;
        } else {
            str5 = str4;
            countdownDigits2 = countdownDigits3;
        }
        return showcaseBaseCountdownCardItem.copy(module2, dynamicModuleId, sourceGroupId, moduleName, primaryCta, secondaryCta, moduleCta, imageDefinition4, title, subtitle, minitext, imageOrientation2, impressionTrackingAnalytics, feature2, analyticsListValue, l2, imageDefinition5, imageDefinition6, cta7, cta8, cta9, text12, text13, text14, text15, text16, text17, text18, countdownDigits2, str5);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    public final Text component10() {
        return getSubtitle();
    }

    public final Text component11() {
        return getMinitext();
    }

    public final ImageOrientation component12() {
        return getImageOrientation();
    }

    public final Map<String, String> component13() {
        return getImpressionTrackingAnalytics();
    }

    public final CardItem.Feature component14() {
        return getFeature();
    }

    public final String component15() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getEventStartDate() {
        return this.eventStartDate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ImageDefinition getBeforeImage() {
        return this.beforeImage;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final ImageDefinition getAfterImage() {
        return this.afterImage;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CTA getAfterPrimaryCta() {
        return this.afterPrimaryCta;
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final CTA getAfterSecondaryCta() {
        return this.afterSecondaryCta;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final CTA getAfterModuleCta() {
        return this.afterModuleCta;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Text getAfterTitle() {
        return this.afterTitle;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Text getDays() {
        return this.days;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Text getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Text getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Text getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Text getBeforeImageAccessibility() {
        return this.beforeImageAccessibility;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Text getAfterImageAccessibility() {
        return this.afterImageAccessibility;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final CountdownDigits getDigits() {
        return this.digits;
    }

    public final String component3() {
        return getSourceGroupId();
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLabelTextColorHex() {
        return this.labelTextColorHex;
    }

    public final Text component4() {
        return getModuleName();
    }

    public final CTA component5() {
        return getPrimaryCta();
    }

    public final CTA component6() {
        return getSecondaryCta();
    }

    public final CTA component7() {
        return getModuleCta();
    }

    public final ImageDefinition component8() {
        return getImageDefinition();
    }

    public final Text component9() {
        return getTitle();
    }

    public final ShowcaseBaseCountdownCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, CTA primaryCta, CTA secondaryCta, CTA moduleCta, ImageDefinition imageDefinition, Text title, Text subtitle, Text minitext, ImageOrientation imageOrientation, Map<String, String> impressionTrackingAnalytics, CardItem.Feature feature, String analyticsListValue, Long eventStartDate, ImageDefinition beforeImage, ImageDefinition afterImage, CTA afterPrimaryCta, CTA afterSecondaryCta, CTA afterModuleCta, Text afterTitle, Text days, Text hours, Text minutes, Text seconds, Text beforeImageAccessibility, Text afterImageAccessibility, CountdownDigits digits, String labelTextColorHex) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new ShowcaseBaseCountdownCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, minitext, imageOrientation, impressionTrackingAnalytics, feature, analyticsListValue, eventStartDate, beforeImage, afterImage, afterPrimaryCta, afterSecondaryCta, afterModuleCta, afterTitle, days, hours, minutes, seconds, beforeImageAccessibility, afterImageAccessibility, digits, labelTextColorHex);
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBaseCountdownCardItem)) {
            return false;
        }
        ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItem = (ShowcaseBaseCountdownCardItem) other;
        return getModuleId() == showcaseBaseCountdownCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), showcaseBaseCountdownCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), showcaseBaseCountdownCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), showcaseBaseCountdownCardItem.getModuleName()) && Intrinsics.areEqual(getPrimaryCta(), showcaseBaseCountdownCardItem.getPrimaryCta()) && Intrinsics.areEqual(getSecondaryCta(), showcaseBaseCountdownCardItem.getSecondaryCta()) && Intrinsics.areEqual(getModuleCta(), showcaseBaseCountdownCardItem.getModuleCta()) && Intrinsics.areEqual(getImageDefinition(), showcaseBaseCountdownCardItem.getImageDefinition()) && Intrinsics.areEqual(getTitle(), showcaseBaseCountdownCardItem.getTitle()) && Intrinsics.areEqual(getSubtitle(), showcaseBaseCountdownCardItem.getSubtitle()) && Intrinsics.areEqual(getMinitext(), showcaseBaseCountdownCardItem.getMinitext()) && getImageOrientation() == showcaseBaseCountdownCardItem.getImageOrientation() && Intrinsics.areEqual(getImpressionTrackingAnalytics(), showcaseBaseCountdownCardItem.getImpressionTrackingAnalytics()) && getFeature() == showcaseBaseCountdownCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), showcaseBaseCountdownCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.eventStartDate, showcaseBaseCountdownCardItem.eventStartDate) && Intrinsics.areEqual(this.beforeImage, showcaseBaseCountdownCardItem.beforeImage) && Intrinsics.areEqual(this.afterImage, showcaseBaseCountdownCardItem.afterImage) && Intrinsics.areEqual(this.afterPrimaryCta, showcaseBaseCountdownCardItem.afterPrimaryCta) && Intrinsics.areEqual(this.afterSecondaryCta, showcaseBaseCountdownCardItem.afterSecondaryCta) && Intrinsics.areEqual(this.afterModuleCta, showcaseBaseCountdownCardItem.afterModuleCta) && Intrinsics.areEqual(this.afterTitle, showcaseBaseCountdownCardItem.afterTitle) && Intrinsics.areEqual(this.days, showcaseBaseCountdownCardItem.days) && Intrinsics.areEqual(this.hours, showcaseBaseCountdownCardItem.hours) && Intrinsics.areEqual(this.minutes, showcaseBaseCountdownCardItem.minutes) && Intrinsics.areEqual(this.seconds, showcaseBaseCountdownCardItem.seconds) && Intrinsics.areEqual(this.beforeImageAccessibility, showcaseBaseCountdownCardItem.beforeImageAccessibility) && Intrinsics.areEqual(this.afterImageAccessibility, showcaseBaseCountdownCardItem.afterImageAccessibility) && Intrinsics.areEqual(this.digits, showcaseBaseCountdownCardItem.digits) && Intrinsics.areEqual(this.labelTextColorHex, showcaseBaseCountdownCardItem.labelTextColorHex);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + (getPrimaryCta() == null ? 0 : getPrimaryCta().hashCode())) * 31) + (getSecondaryCta() == null ? 0 : getSecondaryCta().hashCode())) * 31) + (getModuleCta() == null ? 0 : getModuleCta().hashCode())) * 31) + (getImageDefinition() == null ? 0 : getImageDefinition().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getSubtitle() == null ? 0 : getSubtitle().hashCode())) * 31) + (getMinitext() == null ? 0 : getMinitext().hashCode())) * 31) + getImageOrientation().hashCode()) * 31) + (getImpressionTrackingAnalytics() == null ? 0 : getImpressionTrackingAnalytics().hashCode())) * 31) + getFeature().hashCode()) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Long l = this.eventStartDate;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        ImageDefinition imageDefinition = this.beforeImage;
        int iHashCode3 = (iHashCode2 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.afterImage;
        int iHashCode4 = (iHashCode3 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta = this.afterPrimaryCta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.afterSecondaryCta;
        int iHashCode6 = (iHashCode5 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.afterModuleCta;
        int iHashCode7 = (iHashCode6 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        Text text = this.afterTitle;
        int iHashCode8 = (iHashCode7 + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.days;
        int iHashCode9 = (iHashCode8 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.hours;
        int iHashCode10 = (iHashCode9 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.minutes;
        int iHashCode11 = (iHashCode10 + (text4 == null ? 0 : text4.hashCode())) * 31;
        Text text5 = this.seconds;
        int iHashCode12 = (iHashCode11 + (text5 == null ? 0 : text5.hashCode())) * 31;
        Text text6 = this.beforeImageAccessibility;
        int iHashCode13 = (iHashCode12 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.afterImageAccessibility;
        int iHashCode14 = (iHashCode13 + (text7 == null ? 0 : text7.hashCode())) * 31;
        CountdownDigits countdownDigits = this.digits;
        int iHashCode15 = (iHashCode14 + (countdownDigits == null ? 0 : countdownDigits.hashCode())) * 31;
        String str = this.labelTextColorHex;
        return iHashCode15 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShowcaseBaseCountdownCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", primaryCta=").append(getPrimaryCta()).append(", secondaryCta=").append(getSecondaryCta()).append(", moduleCta=").append(getModuleCta()).append(", imageDefinition=").append(getImageDefinition()).append(", title=").append(getTitle()).append(", subtitle=").append(getSubtitle()).append(", minitext=").append(getMinitext()).append(", imageOrientation=");
        sb.append(getImageOrientation()).append(", impressionTrackingAnalytics=").append(getImpressionTrackingAnalytics()).append(", feature=").append(getFeature()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", eventStartDate=").append(this.eventStartDate).append(", beforeImage=").append(this.beforeImage).append(", afterImage=").append(this.afterImage).append(", afterPrimaryCta=").append(this.afterPrimaryCta).append(", afterSecondaryCta=").append(this.afterSecondaryCta).append(", afterModuleCta=").append(this.afterModuleCta).append(", afterTitle=").append(this.afterTitle).append(", days=").append(this.days);
        sb.append(", hours=").append(this.hours).append(", minutes=").append(this.minutes).append(", seconds=").append(this.seconds).append(", beforeImageAccessibility=").append(this.beforeImageAccessibility).append(", afterImageAccessibility=").append(this.afterImageAccessibility).append(", digits=").append(this.digits).append(", labelTextColorHex=").append(this.labelTextColorHex).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ ShowcaseBaseCountdownCardItem(CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map map, CardItem.Feature feature, String str3, Long l, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta4, CTA cta5, CTA cta6, Text text5, Text text6, Text text7, Text text8, Text text9, Text text10, Text text11, CountdownDigits countdownDigits, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : cta, (i & 32) != 0 ? null : cta2, (i & 64) != 0 ? null : cta3, imageDefinition, (i & 256) != 0 ? null : text2, (i & 512) != 0 ? null : text3, (i & 1024) != 0 ? null : text4, (i & 2048) != 0 ? ImageOrientation.TOP : imageOrientation, (i & 4096) != 0 ? null : map, (i & 8192) != 0 ? CardItem.Feature.DASHBOARD : feature, (i & 16384) != 0 ? null : str3, (32768 & i) != 0 ? Long.valueOf(System.currentTimeMillis()) : l, (65536 & i) != 0 ? null : imageDefinition2, (131072 & i) != 0 ? null : imageDefinition3, (262144 & i) != 0 ? null : cta4, (524288 & i) != 0 ? null : cta5, (1048576 & i) != 0 ? null : cta6, (2097152 & i) != 0 ? null : text5, (4194304 & i) != 0 ? null : text6, (8388608 & i) != 0 ? null : text7, (16777216 & i) != 0 ? null : text8, (33554432 & i) != 0 ? null : text9, (67108864 & i) != 0 ? null : text10, (134217728 & i) != 0 ? null : text11, (268435456 & i) != 0 ? null : countdownDigits, (i & 536870912) != 0 ? "" : str4);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getMinitext() {
        return this.minitext;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Long getEventStartDate() {
        return this.eventStartDate;
    }

    public final ImageDefinition getBeforeImage() {
        return this.beforeImage;
    }

    public final ImageDefinition getAfterImage() {
        return this.afterImage;
    }

    public final CTA getAfterPrimaryCta() {
        return this.afterPrimaryCta;
    }

    public final CTA getAfterSecondaryCta() {
        return this.afterSecondaryCta;
    }

    public final CTA getAfterModuleCta() {
        return this.afterModuleCta;
    }

    public final Text getAfterTitle() {
        return this.afterTitle;
    }

    public final Text getDays() {
        return this.days;
    }

    public final Text getHours() {
        return this.hours;
    }

    public final Text getMinutes() {
        return this.minutes;
    }

    public final Text getSeconds() {
        return this.seconds;
    }

    public final Text getBeforeImageAccessibility() {
        return this.beforeImageAccessibility;
    }

    public final Text getAfterImageAccessibility() {
        return this.afterImageAccessibility;
    }

    public final CountdownDigits getDigits() {
        return this.digits;
    }

    public final String getLabelTextColorHex() {
        return this.labelTextColorHex;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowcaseBaseCountdownCardItem(CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map<String, String> map, CardItem.Feature feature, String str3, Long l, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta4, CTA cta5, CTA cta6, Text text5, Text text6, Text text7, Text text8, Text text9, Text text10, Text text11, CountdownDigits countdownDigits, String str4) {
        super(module, text, 0L, null, null, null, null, imageDefinition, text2, null, null, imageOrientation, null, null, 13948, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.imageDefinition = imageDefinition;
        this.title = text2;
        this.subtitle = text3;
        this.minitext = text4;
        this.imageOrientation = imageOrientation;
        this.impressionTrackingAnalytics = map;
        this.feature = feature;
        this.analyticsListValue = str3;
        this.eventStartDate = l;
        this.beforeImage = imageDefinition2;
        this.afterImage = imageDefinition3;
        this.afterPrimaryCta = cta4;
        this.afterSecondaryCta = cta5;
        this.afterModuleCta = cta6;
        this.afterTitle = text5;
        this.days = text6;
        this.hours = text7;
        this.minutes = text8;
        this.seconds = text9;
        this.beforeImageAccessibility = text10;
        this.afterImageAccessibility = text11;
        this.digits = countdownDigits;
        this.labelTextColorHex = str4;
        this.templateType = CardItem.Template.COUNTDOWN;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
