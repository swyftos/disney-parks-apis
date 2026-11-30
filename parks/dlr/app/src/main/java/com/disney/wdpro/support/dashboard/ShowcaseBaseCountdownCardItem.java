package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.countdown.CountdownDigits;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0002\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0013\u0012\u0016\b\u0003\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b*\u0010+J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010d\u001a\u00020\u0013HÆ\u0003J\u0017\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015HÆ\u0003J\t\u0010f\u001a\u00020\u0017HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010h\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010i\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jú\u0002\u0010w\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u0012\u001a\u00020\u00132\u0016\b\u0003\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\b\u0003\u0010\u0016\u001a\u00020\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010xJ\u0013\u0010y\u001a\u00020z2\b\u0010{\u001a\u0004\u0018\u00010|HÖ\u0003J\t\u0010}\u001a\u00020~HÖ\u0001J\t\u0010\u007f\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0016\u0010\f\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00102R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00102R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010/R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u00108R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u00108R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bI\u00104R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bJ\u00104R\u0013\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bK\u00102R\u0013\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bL\u00102R\u0013\u0010\"\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bM\u00102R\u0013\u0010#\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bN\u00102R\u0013\u0010$\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bO\u00102R\u0013\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bP\u00102R\u0013\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bQ\u00102R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bT\u0010/R\u0014\u0010U\u001a\u00020VX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010X¨\u0006\u0080\u0001"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", CBSpecialEventsConstants.TITLE, "subtitle", "minitext", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "impressionTrackingAnalytics", "", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "eventStartDate", "", "beforeImage", "afterImage", "afterPrimaryCta", "afterSecondaryCta", "afterModuleCta", "afterTitle", "days", "hours", "minutes", "seconds", "beforeImageAccessibility", "afterImageAccessibility", "digits", "Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "labelTextColorHex", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/Long;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;Ljava/lang/String;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "getSubtitle", "getMinitext", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getAnalyticsListValue", "getEventStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBeforeImage", "getAfterImage", "getAfterPrimaryCta", "getAfterSecondaryCta", "getAfterModuleCta", "getAfterTitle", "getDays", "getHours", "getMinutes", "getSeconds", "getBeforeImageAccessibility", "getAfterImageAccessibility", "getDigits", "()Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "getLabelTextColorHex", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/lang/Long;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowcaseBaseCountdownCardItem extends ShowcaseCardItem {
    public static final int $stable = 8;

    @Nullable
    private final ImageDefinition afterImage;

    @Nullable
    private final Text afterImageAccessibility;

    @Nullable
    private final CTA afterModuleCta;

    @Nullable
    private final CTA afterPrimaryCta;

    @Nullable
    private final CTA afterSecondaryCta;

    @Nullable
    private final Text afterTitle;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ImageDefinition beforeImage;

    @Nullable
    private final Text beforeImageAccessibility;

    @Nullable
    private final Text days;

    @Nullable
    private final CountdownDigits digits;

    @NotNull
    private final String dynamicModuleId;

    @Nullable
    private final Long eventStartDate;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final Text hours;

    @Nullable
    private final ImageDefinition imageDefinition;

    @NotNull
    private final ImageOrientation imageOrientation;

    @Nullable
    private final Map<String, String> impressionTrackingAnalytics;

    @Nullable
    private final String labelTextColorHex;

    @Nullable
    private final Text minitext;

    @Nullable
    private final Text minutes;

    @Nullable
    private final CTA moduleCta;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final Text seconds;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public ShowcaseBaseCountdownCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("minitext") @Nullable Text text4, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> map, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("eventStartDate") @Nullable Long l, @JsonProperty("beforeImage") @Nullable ImageDefinition imageDefinition2, @JsonProperty("afterImage") @Nullable ImageDefinition imageDefinition3, @JsonProperty("afterPrimaryCta") @Nullable CTA cta4, @JsonProperty("afterSecondaryCta") @Nullable CTA cta5, @JsonProperty("afterModuleCta") @Nullable CTA cta6, @JsonProperty("afterTitle") @Nullable Text text5, @JsonProperty("days") @Nullable Text text6, @JsonProperty("hours") @Nullable Text text7, @JsonProperty("minutes") @Nullable Text text8, @JsonProperty("seconds") @Nullable Text text9, @JsonProperty("beforeImageAccessibility") @Nullable Text text10, @JsonProperty("afterImageAccessibility") @Nullable Text text11, @JsonProperty("digits") @Nullable CountdownDigits countdownDigits, @JsonProperty("labelTextColorHex") @Nullable String str4) {
        super(module, text, 0L, null, null, null, null, imageDefinition, text2, null, null, imageOrientation, null, null, 13948, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseBaseCountdownCardItem copy$default(ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItem, CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map map, CardItem.Feature feature, String str3, Long l, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta4, CTA cta5, CTA cta6, Text text5, Text text6, Text text7, Text text8, Text text9, Text text10, Text text11, CountdownDigits countdownDigits, String str4, int i, Object obj) {
        String str5;
        CountdownDigits countdownDigits2;
        CardItem.Module module2 = (i & 1) != 0 ? showcaseBaseCountdownCardItem.moduleId : module;
        String str6 = (i & 2) != 0 ? showcaseBaseCountdownCardItem.dynamicModuleId : str;
        String str7 = (i & 4) != 0 ? showcaseBaseCountdownCardItem.sourceGroupId : str2;
        Text text12 = (i & 8) != 0 ? showcaseBaseCountdownCardItem.moduleName : text;
        CTA cta7 = (i & 16) != 0 ? showcaseBaseCountdownCardItem.primaryCta : cta;
        CTA cta8 = (i & 32) != 0 ? showcaseBaseCountdownCardItem.secondaryCta : cta2;
        CTA cta9 = (i & 64) != 0 ? showcaseBaseCountdownCardItem.moduleCta : cta3;
        ImageDefinition imageDefinition4 = (i & 128) != 0 ? showcaseBaseCountdownCardItem.imageDefinition : imageDefinition;
        Text text13 = (i & 256) != 0 ? showcaseBaseCountdownCardItem.title : text2;
        Text text14 = (i & 512) != 0 ? showcaseBaseCountdownCardItem.subtitle : text3;
        Text text15 = (i & 1024) != 0 ? showcaseBaseCountdownCardItem.minitext : text4;
        ImageOrientation imageOrientation2 = (i & 2048) != 0 ? showcaseBaseCountdownCardItem.imageOrientation : imageOrientation;
        Map map2 = (i & 4096) != 0 ? showcaseBaseCountdownCardItem.impressionTrackingAnalytics : map;
        CardItem.Feature feature2 = (i & 8192) != 0 ? showcaseBaseCountdownCardItem.feature : feature;
        CardItem.Module module3 = module2;
        String str8 = (i & 16384) != 0 ? showcaseBaseCountdownCardItem.analyticsListValue : str3;
        Long l2 = (i & 32768) != 0 ? showcaseBaseCountdownCardItem.eventStartDate : l;
        ImageDefinition imageDefinition5 = (i & 65536) != 0 ? showcaseBaseCountdownCardItem.beforeImage : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 131072) != 0 ? showcaseBaseCountdownCardItem.afterImage : imageDefinition3;
        CTA cta10 = (i & 262144) != 0 ? showcaseBaseCountdownCardItem.afterPrimaryCta : cta4;
        CTA cta11 = (i & 524288) != 0 ? showcaseBaseCountdownCardItem.afterSecondaryCta : cta5;
        CTA cta12 = (i & 1048576) != 0 ? showcaseBaseCountdownCardItem.afterModuleCta : cta6;
        Text text16 = (i & 2097152) != 0 ? showcaseBaseCountdownCardItem.afterTitle : text5;
        Text text17 = (i & 4194304) != 0 ? showcaseBaseCountdownCardItem.days : text6;
        Text text18 = (i & 8388608) != 0 ? showcaseBaseCountdownCardItem.hours : text7;
        Text text19 = (i & 16777216) != 0 ? showcaseBaseCountdownCardItem.minutes : text8;
        Text text20 = (i & 33554432) != 0 ? showcaseBaseCountdownCardItem.seconds : text9;
        Text text21 = (i & 67108864) != 0 ? showcaseBaseCountdownCardItem.beforeImageAccessibility : text10;
        Text text22 = (i & 134217728) != 0 ? showcaseBaseCountdownCardItem.afterImageAccessibility : text11;
        CountdownDigits countdownDigits3 = (i & 268435456) != 0 ? showcaseBaseCountdownCardItem.digits : countdownDigits;
        if ((i & 536870912) != 0) {
            countdownDigits2 = countdownDigits3;
            str5 = showcaseBaseCountdownCardItem.labelTextColorHex;
        } else {
            str5 = str4;
            countdownDigits2 = countdownDigits3;
        }
        return showcaseBaseCountdownCardItem.copy(module3, str6, str7, text12, cta7, cta8, cta9, imageDefinition4, text13, text14, text15, imageOrientation2, map2, feature2, str8, l2, imageDefinition5, imageDefinition6, cta10, cta11, cta12, text16, text17, text18, text19, text20, text21, text22, countdownDigits2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getMinitext() {
        return this.minitext;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Nullable
    public final Map<String, String> component13() {
        return this.impressionTrackingAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getEventStartDate() {
        return this.eventStartDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ImageDefinition getBeforeImage() {
        return this.beforeImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final ImageDefinition getAfterImage() {
        return this.afterImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CTA getAfterPrimaryCta() {
        return this.afterPrimaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final CTA getAfterSecondaryCta() {
        return this.afterSecondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final CTA getAfterModuleCta() {
        return this.afterModuleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Text getAfterTitle() {
        return this.afterTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Text getDays() {
        return this.days;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Text getHours() {
        return this.hours;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Text getMinutes() {
        return this.minutes;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Text getSeconds() {
        return this.seconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Text getBeforeImageAccessibility() {
        return this.beforeImageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Text getAfterImageAccessibility() {
        return this.afterImageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final CountdownDigits getDigits() {
        return this.digits;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLabelTextColorHex() {
        return this.labelTextColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    public final ShowcaseBaseCountdownCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("minitext") @Nullable Text minitext, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> impressionTrackingAnalytics, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("eventStartDate") @Nullable Long eventStartDate, @JsonProperty("beforeImage") @Nullable ImageDefinition beforeImage, @JsonProperty("afterImage") @Nullable ImageDefinition afterImage, @JsonProperty("afterPrimaryCta") @Nullable CTA afterPrimaryCta, @JsonProperty("afterSecondaryCta") @Nullable CTA afterSecondaryCta, @JsonProperty("afterModuleCta") @Nullable CTA afterModuleCta, @JsonProperty("afterTitle") @Nullable Text afterTitle, @JsonProperty("days") @Nullable Text days, @JsonProperty("hours") @Nullable Text hours, @JsonProperty("minutes") @Nullable Text minutes, @JsonProperty("seconds") @Nullable Text seconds, @JsonProperty("beforeImageAccessibility") @Nullable Text beforeImageAccessibility, @JsonProperty("afterImageAccessibility") @Nullable Text afterImageAccessibility, @JsonProperty("digits") @Nullable CountdownDigits digits, @JsonProperty("labelTextColorHex") @Nullable String labelTextColorHex) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new ShowcaseBaseCountdownCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, minitext, imageOrientation, impressionTrackingAnalytics, feature, analyticsListValue, eventStartDate, beforeImage, afterImage, afterPrimaryCta, afterSecondaryCta, afterModuleCta, afterTitle, days, hours, minutes, seconds, beforeImageAccessibility, afterImageAccessibility, digits, labelTextColorHex);
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBaseCountdownCardItem)) {
            return false;
        }
        ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItem = (ShowcaseBaseCountdownCardItem) other;
        return this.moduleId == showcaseBaseCountdownCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseBaseCountdownCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseBaseCountdownCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseBaseCountdownCardItem.moduleName) && Intrinsics.areEqual(this.primaryCta, showcaseBaseCountdownCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBaseCountdownCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBaseCountdownCardItem.moduleCta) && Intrinsics.areEqual(this.imageDefinition, showcaseBaseCountdownCardItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseBaseCountdownCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBaseCountdownCardItem.subtitle) && Intrinsics.areEqual(this.minitext, showcaseBaseCountdownCardItem.minitext) && this.imageOrientation == showcaseBaseCountdownCardItem.imageOrientation && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBaseCountdownCardItem.impressionTrackingAnalytics) && this.feature == showcaseBaseCountdownCardItem.feature && Intrinsics.areEqual(this.analyticsListValue, showcaseBaseCountdownCardItem.analyticsListValue) && Intrinsics.areEqual(this.eventStartDate, showcaseBaseCountdownCardItem.eventStartDate) && Intrinsics.areEqual(this.beforeImage, showcaseBaseCountdownCardItem.beforeImage) && Intrinsics.areEqual(this.afterImage, showcaseBaseCountdownCardItem.afterImage) && Intrinsics.areEqual(this.afterPrimaryCta, showcaseBaseCountdownCardItem.afterPrimaryCta) && Intrinsics.areEqual(this.afterSecondaryCta, showcaseBaseCountdownCardItem.afterSecondaryCta) && Intrinsics.areEqual(this.afterModuleCta, showcaseBaseCountdownCardItem.afterModuleCta) && Intrinsics.areEqual(this.afterTitle, showcaseBaseCountdownCardItem.afterTitle) && Intrinsics.areEqual(this.days, showcaseBaseCountdownCardItem.days) && Intrinsics.areEqual(this.hours, showcaseBaseCountdownCardItem.hours) && Intrinsics.areEqual(this.minutes, showcaseBaseCountdownCardItem.minutes) && Intrinsics.areEqual(this.seconds, showcaseBaseCountdownCardItem.seconds) && Intrinsics.areEqual(this.beforeImageAccessibility, showcaseBaseCountdownCardItem.beforeImageAccessibility) && Intrinsics.areEqual(this.afterImageAccessibility, showcaseBaseCountdownCardItem.afterImageAccessibility) && Intrinsics.areEqual(this.digits, showcaseBaseCountdownCardItem.digits) && Intrinsics.areEqual(this.labelTextColorHex, showcaseBaseCountdownCardItem.labelTextColorHex);
    }

    @Nullable
    public final ImageDefinition getAfterImage() {
        return this.afterImage;
    }

    @Nullable
    public final Text getAfterImageAccessibility() {
        return this.afterImageAccessibility;
    }

    @Nullable
    public final CTA getAfterModuleCta() {
        return this.afterModuleCta;
    }

    @Nullable
    public final CTA getAfterPrimaryCta() {
        return this.afterPrimaryCta;
    }

    @Nullable
    public final CTA getAfterSecondaryCta() {
        return this.afterSecondaryCta;
    }

    @Nullable
    public final Text getAfterTitle() {
        return this.afterTitle;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final ImageDefinition getBeforeImage() {
        return this.beforeImage;
    }

    @Nullable
    public final Text getBeforeImageAccessibility() {
        return this.beforeImageAccessibility;
    }

    @Nullable
    public final Text getDays() {
        return this.days;
    }

    @Nullable
    public final CountdownDigits getDigits() {
        return this.digits;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    public final Long getEventStartDate() {
        return this.eventStartDate;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final Text getHours() {
        return this.hours;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @NotNull
    public ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Nullable
    public final String getLabelTextColorHex() {
        return this.labelTextColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getMinitext() {
        return this.minitext;
    }

    @Nullable
    public final Text getMinutes() {
        return this.minutes;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final Text getSeconds() {
        return this.seconds;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode5 = (iHashCode4 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode6 = (iHashCode5 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode8 = (iHashCode7 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode9 = (iHashCode8 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.minitext;
        int iHashCode10 = (((iHashCode9 + (text4 == null ? 0 : text4.hashCode())) * 31) + this.imageOrientation.hashCode()) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        int iHashCode11 = (((iHashCode10 + (map == null ? 0 : map.hashCode())) * 31) + this.feature.hashCode()) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.eventStartDate;
        int iHashCode13 = (iHashCode12 + (l == null ? 0 : l.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.beforeImage;
        int iHashCode14 = (iHashCode13 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.afterImage;
        int iHashCode15 = (iHashCode14 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        CTA cta4 = this.afterPrimaryCta;
        int iHashCode16 = (iHashCode15 + (cta4 == null ? 0 : cta4.hashCode())) * 31;
        CTA cta5 = this.afterSecondaryCta;
        int iHashCode17 = (iHashCode16 + (cta5 == null ? 0 : cta5.hashCode())) * 31;
        CTA cta6 = this.afterModuleCta;
        int iHashCode18 = (iHashCode17 + (cta6 == null ? 0 : cta6.hashCode())) * 31;
        Text text5 = this.afterTitle;
        int iHashCode19 = (iHashCode18 + (text5 == null ? 0 : text5.hashCode())) * 31;
        Text text6 = this.days;
        int iHashCode20 = (iHashCode19 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.hours;
        int iHashCode21 = (iHashCode20 + (text7 == null ? 0 : text7.hashCode())) * 31;
        Text text8 = this.minutes;
        int iHashCode22 = (iHashCode21 + (text8 == null ? 0 : text8.hashCode())) * 31;
        Text text9 = this.seconds;
        int iHashCode23 = (iHashCode22 + (text9 == null ? 0 : text9.hashCode())) * 31;
        Text text10 = this.beforeImageAccessibility;
        int iHashCode24 = (iHashCode23 + (text10 == null ? 0 : text10.hashCode())) * 31;
        Text text11 = this.afterImageAccessibility;
        int iHashCode25 = (iHashCode24 + (text11 == null ? 0 : text11.hashCode())) * 31;
        CountdownDigits countdownDigits = this.digits;
        int iHashCode26 = (iHashCode25 + (countdownDigits == null ? 0 : countdownDigits.hashCode())) * 31;
        String str3 = this.labelTextColorHex;
        return iHashCode26 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShowcaseBaseCountdownCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", minitext=" + this.minitext + ", imageOrientation=" + this.imageOrientation + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", eventStartDate=" + this.eventStartDate + ", beforeImage=" + this.beforeImage + ", afterImage=" + this.afterImage + ", afterPrimaryCta=" + this.afterPrimaryCta + ", afterSecondaryCta=" + this.afterSecondaryCta + ", afterModuleCta=" + this.afterModuleCta + ", afterTitle=" + this.afterTitle + ", days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ", beforeImageAccessibility=" + this.beforeImageAccessibility + ", afterImageAccessibility=" + this.afterImageAccessibility + ", digits=" + this.digits + ", labelTextColorHex=" + this.labelTextColorHex + ")";
    }

    public /* synthetic */ ShowcaseBaseCountdownCardItem(CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map map, CardItem.Feature feature, String str3, Long l, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, CTA cta4, CTA cta5, CTA cta6, Text text5, Text text6, Text text7, Text text8, Text text9, Text text10, Text text11, CountdownDigits countdownDigits, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : cta, (i & 32) != 0 ? null : cta2, (i & 64) != 0 ? null : cta3, imageDefinition, (i & 256) != 0 ? null : text2, (i & 512) != 0 ? null : text3, (i & 1024) != 0 ? null : text4, (i & 2048) != 0 ? ImageOrientation.TOP : imageOrientation, (i & 4096) != 0 ? null : map, (i & 8192) != 0 ? CardItem.Feature.DASHBOARD : feature, (i & 16384) != 0 ? null : str3, (32768 & i) != 0 ? Long.valueOf(System.currentTimeMillis()) : l, (65536 & i) != 0 ? null : imageDefinition2, (131072 & i) != 0 ? null : imageDefinition3, (262144 & i) != 0 ? null : cta4, (524288 & i) != 0 ? null : cta5, (1048576 & i) != 0 ? null : cta6, (2097152 & i) != 0 ? null : text5, (4194304 & i) != 0 ? null : text6, (8388608 & i) != 0 ? null : text7, (16777216 & i) != 0 ? null : text8, (33554432 & i) != 0 ? null : text9, (67108864 & i) != 0 ? null : text10, (134217728 & i) != 0 ? null : text11, (268435456 & i) != 0 ? null : countdownDigits, (i & 536870912) != 0 ? "" : str4);
    }
}
