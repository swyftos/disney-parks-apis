package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bÿ\u0002\b\u0007\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010&\u001a\u00020'\u0012\b\b\u0003\u0010(\u001a\u00020)¢\u0006\u0004\b*\u0010+J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010X\u001a\u00020\nHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010r\u001a\u00020'HÆ\u0003J\t\u0010s\u001a\u00020)HÆ\u0003Jÿ\u0002\u0010t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010&\u001a\u00020'2\b\b\u0003\u0010(\u001a\u00020)HÆ\u0001J\u0013\u0010u\u001a\u00020v2\b\u0010w\u001a\u0004\u0018\u00010xHÖ\u0003J\t\u0010y\u001a\u00020zHÖ\u0001J\t\u0010{\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b:\u00102R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010/R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010/R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bC\u00102R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010/R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bH\u0010FR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bI\u00102R\u0013\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bJ\u00102R\u0013\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bK\u00102R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bL\u0010/R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010/R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010/R\u0013\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010/R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010S¨\u0006|"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", NewRelicUtils.ATTRIBUTE_ENTITY_TYPE, "entityTypeIcon", "entityTypeIconColorHex", CBSpecialEventsConstants.TITLE, "subtitle", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "designElement", "storeWaitTime", "storeServeMethod", "designElementColorHex", "statusBarText", "statusBarColorHex", "topImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "bottomImage", "fullImage", "defaultMinWait", "waitTime", "waitTimeDescription", "waitTimeBackgroundColorHex", "facetId", "facilityId", "backgroundColorHex", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getAnalyticsListValue", "getEntityType", "getEntityTypeIcon", "getEntityTypeIconColorHex", "getTitle", "getSubtitle", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getDesignElement", "getStoreWaitTime", "getStoreServeMethod", "getDesignElementColorHex", "getStatusBarText", "getStatusBarColorHex", "getTopImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBottomImage", "getFullImage", "getDefaultMinWait", "getWaitTime", "getWaitTimeDescription", "getWaitTimeBackgroundColorHex", "getFacetId", "getFacilityId", "getBackgroundColorHex", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HubFacilityCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundColorHex;

    @Nullable
    private final ImageDefinition bottomImage;

    @Nullable
    private final Text defaultMinWait;

    @Nullable
    private final String designElement;

    @Nullable
    private final String designElementColorHex;

    @NotNull
    private final String dynamicModuleId;

    @Nullable
    private final Text entityType;

    @Nullable
    private final String entityTypeIcon;

    @Nullable
    private final String entityTypeIconColorHex;

    @Nullable
    private final String facetId;

    @Nullable
    private final String facilityId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final ImageDefinition fullImage;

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
    private final String sourceGroupId;

    @Nullable
    private final String statusBarColorHex;

    @Nullable
    private final Text statusBarText;

    @Nullable
    private final String storeServeMethod;

    @Nullable
    private final String storeWaitTime;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text title;

    @Nullable
    private final ImageDefinition topImage;
    private final long updatedAt;

    @Nullable
    private final Text waitTime;

    @Nullable
    private final String waitTimeBackgroundColorHex;

    @Nullable
    private final Text waitTimeDescription;

    @JsonCreator
    public HubFacilityCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
    }

    public static /* synthetic */ HubFacilityCardItem copy$default(HubFacilityCardItem hubFacilityCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, String str8, String str9, Text text5, String str10, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str11, String str12, String str13, String str14, CardItem.Feature feature, CardItem.Template template, int i, Object obj) {
        CardItem.Template template2;
        CardItem.Feature feature2;
        CardItem.Module module2 = (i & 1) != 0 ? hubFacilityCardItem.moduleId : module;
        String str15 = (i & 2) != 0 ? hubFacilityCardItem.dynamicModuleId : str;
        String str16 = (i & 4) != 0 ? hubFacilityCardItem.sourceGroupId : str2;
        Text text9 = (i & 8) != 0 ? hubFacilityCardItem.moduleName : text;
        long j2 = (i & 16) != 0 ? hubFacilityCardItem.updatedAt : j;
        String str17 = (i & 32) != 0 ? hubFacilityCardItem.analyticsListValue : str3;
        Text text10 = (i & 64) != 0 ? hubFacilityCardItem.entityType : text2;
        String str18 = (i & 128) != 0 ? hubFacilityCardItem.entityTypeIcon : str4;
        String str19 = (i & 256) != 0 ? hubFacilityCardItem.entityTypeIconColorHex : str5;
        Text text11 = (i & 512) != 0 ? hubFacilityCardItem.title : text3;
        Text text12 = (i & 1024) != 0 ? hubFacilityCardItem.subtitle : text4;
        CTA cta4 = (i & 2048) != 0 ? hubFacilityCardItem.primaryCta : cta;
        CTA cta5 = (i & 4096) != 0 ? hubFacilityCardItem.secondaryCta : cta2;
        CardItem.Module module3 = module2;
        CTA cta6 = (i & 8192) != 0 ? hubFacilityCardItem.moduleCta : cta3;
        String str20 = (i & 16384) != 0 ? hubFacilityCardItem.designElement : str6;
        String str21 = (i & 32768) != 0 ? hubFacilityCardItem.storeWaitTime : str7;
        String str22 = (i & 65536) != 0 ? hubFacilityCardItem.storeServeMethod : str8;
        String str23 = (i & 131072) != 0 ? hubFacilityCardItem.designElementColorHex : str9;
        Text text13 = (i & 262144) != 0 ? hubFacilityCardItem.statusBarText : text5;
        String str24 = (i & 524288) != 0 ? hubFacilityCardItem.statusBarColorHex : str10;
        ImageDefinition imageDefinition4 = (i & 1048576) != 0 ? hubFacilityCardItem.topImage : imageDefinition;
        ImageDefinition imageDefinition5 = (i & 2097152) != 0 ? hubFacilityCardItem.bottomImage : imageDefinition2;
        ImageDefinition imageDefinition6 = (i & 4194304) != 0 ? hubFacilityCardItem.fullImage : imageDefinition3;
        Text text14 = (i & 8388608) != 0 ? hubFacilityCardItem.defaultMinWait : text6;
        Text text15 = (i & 16777216) != 0 ? hubFacilityCardItem.waitTime : text7;
        Text text16 = (i & 33554432) != 0 ? hubFacilityCardItem.waitTimeDescription : text8;
        String str25 = (i & 67108864) != 0 ? hubFacilityCardItem.waitTimeBackgroundColorHex : str11;
        String str26 = (i & 134217728) != 0 ? hubFacilityCardItem.facetId : str12;
        String str27 = (i & 268435456) != 0 ? hubFacilityCardItem.facilityId : str13;
        String str28 = (i & 536870912) != 0 ? hubFacilityCardItem.backgroundColorHex : str14;
        CardItem.Feature feature3 = (i & 1073741824) != 0 ? hubFacilityCardItem.feature : feature;
        if ((i & Integer.MIN_VALUE) != 0) {
            feature2 = feature3;
            template2 = hubFacilityCardItem.templateType;
        } else {
            template2 = template;
            feature2 = feature3;
        }
        return hubFacilityCardItem.copy(module3, str15, str16, text9, j2, str17, text10, str18, str19, text11, text12, cta4, cta5, cta6, str20, str21, str22, str23, text13, str24, imageDefinition4, imageDefinition5, imageDefinition6, text14, text15, text16, str25, str26, str27, str28, feature2, template2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDesignElement() {
        return this.designElement;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStoreWaitTime() {
        return this.storeWaitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getStoreServeMethod() {
        return this.storeServeMethod;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getDesignElementColorHex() {
        return this.designElementColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Text getStatusBarText() {
        return this.statusBarText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getStatusBarColorHex() {
        return this.statusBarColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ImageDefinition getTopImage() {
        return this.topImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final ImageDefinition getBottomImage() {
        return this.bottomImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ImageDefinition getFullImage() {
        return this.fullImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Text getDefaultMinWait() {
        return this.defaultMinWait;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Text getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Text getWaitTimeDescription() {
        return this.waitTimeDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getWaitTimeBackgroundColorHex() {
        return this.waitTimeBackgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getFacetId() {
        return this.facetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getEntityType() {
        return this.entityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEntityTypeIconColorHex() {
        return this.entityTypeIconColorHex;
    }

    @NotNull
    public final HubFacilityCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty(NewRelicUtils.ATTRIBUTE_ENTITY_TYPE) @Nullable Text entityType, @JsonProperty("entityTypeIcon") @Nullable String entityTypeIcon, @JsonProperty("entityTypeIconColorHex") @Nullable String entityTypeIconColorHex, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("designElement") @Nullable String designElement, @Nullable String storeWaitTime, @Nullable String storeServeMethod, @JsonProperty("designElementColorHex") @Nullable String designElementColorHex, @JsonProperty("statusBarText") @Nullable Text statusBarText, @JsonProperty("statusBarColorHex") @Nullable String statusBarColorHex, @JsonProperty("topImage") @Nullable ImageDefinition topImage, @JsonProperty("bottomImage") @Nullable ImageDefinition bottomImage, @JsonProperty("fullImage") @Nullable ImageDefinition fullImage, @JsonProperty("defaultMinWait") @Nullable Text defaultMinWait, @JsonProperty("waitTime") @Nullable Text waitTime, @JsonProperty("waitTimeDescription") @Nullable Text waitTimeDescription, @JsonProperty("waitTimeBackgroundColorHex") @Nullable String waitTimeBackgroundColorHex, @JsonProperty("facetId") @Nullable String facetId, @JsonProperty("facilityId") @Nullable String facilityId, @JsonProperty("backgroundColorHex") @Nullable String backgroundColorHex, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("templateType") @NotNull CardItem.Template templateType) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        return new HubFacilityCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, entityType, entityTypeIcon, entityTypeIconColorHex, title, subtitle, primaryCta, secondaryCta, moduleCta, designElement, storeWaitTime, storeServeMethod, designElementColorHex, statusBarText, statusBarColorHex, topImage, bottomImage, fullImage, defaultMinWait, waitTime, waitTimeDescription, waitTimeBackgroundColorHex, facetId, facilityId, backgroundColorHex, feature, templateType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubFacilityCardItem)) {
            return false;
        }
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) other;
        return this.moduleId == hubFacilityCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubFacilityCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubFacilityCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubFacilityCardItem.moduleName) && this.updatedAt == hubFacilityCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, hubFacilityCardItem.analyticsListValue) && Intrinsics.areEqual(this.entityType, hubFacilityCardItem.entityType) && Intrinsics.areEqual(this.entityTypeIcon, hubFacilityCardItem.entityTypeIcon) && Intrinsics.areEqual(this.entityTypeIconColorHex, hubFacilityCardItem.entityTypeIconColorHex) && Intrinsics.areEqual(this.title, hubFacilityCardItem.title) && Intrinsics.areEqual(this.subtitle, hubFacilityCardItem.subtitle) && Intrinsics.areEqual(this.primaryCta, hubFacilityCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hubFacilityCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, hubFacilityCardItem.moduleCta) && Intrinsics.areEqual(this.designElement, hubFacilityCardItem.designElement) && Intrinsics.areEqual(this.storeWaitTime, hubFacilityCardItem.storeWaitTime) && Intrinsics.areEqual(this.storeServeMethod, hubFacilityCardItem.storeServeMethod) && Intrinsics.areEqual(this.designElementColorHex, hubFacilityCardItem.designElementColorHex) && Intrinsics.areEqual(this.statusBarText, hubFacilityCardItem.statusBarText) && Intrinsics.areEqual(this.statusBarColorHex, hubFacilityCardItem.statusBarColorHex) && Intrinsics.areEqual(this.topImage, hubFacilityCardItem.topImage) && Intrinsics.areEqual(this.bottomImage, hubFacilityCardItem.bottomImage) && Intrinsics.areEqual(this.fullImage, hubFacilityCardItem.fullImage) && Intrinsics.areEqual(this.defaultMinWait, hubFacilityCardItem.defaultMinWait) && Intrinsics.areEqual(this.waitTime, hubFacilityCardItem.waitTime) && Intrinsics.areEqual(this.waitTimeDescription, hubFacilityCardItem.waitTimeDescription) && Intrinsics.areEqual(this.waitTimeBackgroundColorHex, hubFacilityCardItem.waitTimeBackgroundColorHex) && Intrinsics.areEqual(this.facetId, hubFacilityCardItem.facetId) && Intrinsics.areEqual(this.facilityId, hubFacilityCardItem.facilityId) && Intrinsics.areEqual(this.backgroundColorHex, hubFacilityCardItem.backgroundColorHex) && this.feature == hubFacilityCardItem.feature && this.templateType == hubFacilityCardItem.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Nullable
    public final ImageDefinition getBottomImage() {
        return this.bottomImage;
    }

    @Nullable
    public final Text getDefaultMinWait() {
        return this.defaultMinWait;
    }

    @Nullable
    public final String getDesignElement() {
        return this.designElement;
    }

    @Nullable
    public final String getDesignElementColorHex() {
        return this.designElementColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    public final Text getEntityType() {
        return this.entityType;
    }

    @Nullable
    public final String getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    @Nullable
    public final String getEntityTypeIconColorHex() {
        return this.entityTypeIconColorHex;
    }

    @Nullable
    public final String getFacetId() {
        return this.facetId;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final ImageDefinition getFullImage() {
        return this.fullImage;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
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
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    public final String getStatusBarColorHex() {
        return this.statusBarColorHex;
    }

    @Nullable
    public final Text getStatusBarText() {
        return this.statusBarText;
    }

    @Nullable
    public final String getStoreServeMethod() {
        return this.storeServeMethod;
    }

    @Nullable
    public final String getStoreWaitTime() {
        return this.storeWaitTime;
    }

    @Nullable
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Nullable
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    public final ImageDefinition getTopImage() {
        return this.topImage;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    public final Text getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    public final String getWaitTimeBackgroundColorHex() {
        return this.waitTimeBackgroundColorHex;
    }

    @Nullable
    public final Text getWaitTimeDescription() {
        return this.waitTimeDescription;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.entityType;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str3 = this.entityTypeIcon;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entityTypeIconColorHex;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Text text3 = this.title;
        int iHashCode8 = (iHashCode7 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.subtitle;
        int iHashCode9 = (iHashCode8 + (text4 == null ? 0 : text4.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode10 = (iHashCode9 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode11 = (iHashCode10 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode12 = (iHashCode11 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str5 = this.designElement;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.storeWaitTime;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.storeServeMethod;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.designElementColorHex;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Text text5 = this.statusBarText;
        int iHashCode17 = (iHashCode16 + (text5 == null ? 0 : text5.hashCode())) * 31;
        String str9 = this.statusBarColorHex;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ImageDefinition imageDefinition = this.topImage;
        int iHashCode19 = (iHashCode18 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.bottomImage;
        int iHashCode20 = (iHashCode19 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.fullImage;
        int iHashCode21 = (iHashCode20 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        Text text6 = this.defaultMinWait;
        int iHashCode22 = (iHashCode21 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.waitTime;
        int iHashCode23 = (iHashCode22 + (text7 == null ? 0 : text7.hashCode())) * 31;
        Text text8 = this.waitTimeDescription;
        int iHashCode24 = (iHashCode23 + (text8 == null ? 0 : text8.hashCode())) * 31;
        String str10 = this.waitTimeBackgroundColorHex;
        int iHashCode25 = (iHashCode24 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.facetId;
        int iHashCode26 = (iHashCode25 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.facilityId;
        int iHashCode27 = (iHashCode26 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.backgroundColorHex;
        return ((((iHashCode27 + (str13 != null ? str13.hashCode() : 0)) * 31) + this.feature.hashCode()) * 31) + this.templateType.hashCode();
    }

    @NotNull
    public String toString() {
        return "HubFacilityCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", entityType=" + this.entityType + ", entityTypeIcon=" + this.entityTypeIcon + ", entityTypeIconColorHex=" + this.entityTypeIconColorHex + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", designElement=" + this.designElement + ", storeWaitTime=" + this.storeWaitTime + ", storeServeMethod=" + this.storeServeMethod + ", designElementColorHex=" + this.designElementColorHex + ", statusBarText=" + this.statusBarText + ", statusBarColorHex=" + this.statusBarColorHex + ", topImage=" + this.topImage + ", bottomImage=" + this.bottomImage + ", fullImage=" + this.fullImage + ", defaultMinWait=" + this.defaultMinWait + ", waitTime=" + this.waitTime + ", waitTimeDescription=" + this.waitTimeDescription + ", waitTimeBackgroundColorHex=" + this.waitTimeBackgroundColorHex + ", facetId=" + this.facetId + ", facilityId=" + this.facilityId + ", backgroundColorHex=" + this.backgroundColorHex + ", feature=" + this.feature + ", templateType=" + this.templateType + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubFacilityCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty(NewRelicUtils.ATTRIBUTE_ENTITY_TYPE) @Nullable Text text2, @JsonProperty("entityTypeIcon") @Nullable String str4, @JsonProperty("entityTypeIconColorHex") @Nullable String str5, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text3, @JsonProperty("subtitle") @Nullable Text text4, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("designElement") @Nullable String str6, @Nullable String str7, @Nullable String str8, @JsonProperty("designElementColorHex") @Nullable String str9, @JsonProperty("statusBarText") @Nullable Text text5, @JsonProperty("statusBarColorHex") @Nullable String str10, @JsonProperty("topImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("bottomImage") @Nullable ImageDefinition imageDefinition2, @JsonProperty("fullImage") @Nullable ImageDefinition imageDefinition3, @JsonProperty("defaultMinWait") @Nullable Text text6, @JsonProperty("waitTime") @Nullable Text text7, @JsonProperty("waitTimeDescription") @Nullable Text text8, @JsonProperty("waitTimeBackgroundColorHex") @Nullable String str11, @JsonProperty("facetId") @Nullable String str12, @JsonProperty("facilityId") @Nullable String str13, @JsonProperty("backgroundColorHex") @Nullable String str14, @JsonProperty("feature") @NotNull CardItem.Feature feature, @JsonProperty("templateType") @NotNull CardItem.Template template) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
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
        this.storeWaitTime = str7;
        this.storeServeMethod = str8;
        this.designElementColorHex = str9;
        this.statusBarText = text5;
        this.statusBarColorHex = str10;
        this.topImage = imageDefinition;
        this.bottomImage = imageDefinition2;
        this.fullImage = imageDefinition3;
        this.defaultMinWait = text6;
        this.waitTime = text7;
        this.waitTimeDescription = text8;
        this.waitTimeBackgroundColorHex = str11;
        this.facetId = str12;
        this.facilityId = str13;
        this.backgroundColorHex = str14;
        this.feature = feature;
        this.templateType = template;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFacilityCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, String str8, String str9, Text text5, String str10, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str11, String str12, String str13, String str14, CardItem.Feature feature, CardItem.Template template, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FACILITY : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : text3, (i & 1024) != 0 ? null : text4, (i & 2048) != 0 ? null : cta, (i & 4096) != 0 ? null : cta2, (i & 8192) != 0 ? null : cta3, (i & 16384) != 0 ? null : str6, (i & 32768) != 0 ? null : str7, (i & 65536) != 0 ? null : str8, (i & 131072) != 0 ? null : str9, (i & 262144) != 0 ? null : text5, (i & 524288) != 0 ? null : str10, (i & 1048576) != 0 ? null : imageDefinition, (i & 2097152) != 0 ? null : imageDefinition2, (i & 4194304) != 0 ? null : imageDefinition3, (i & 8388608) != 0 ? null : text6, (i & 16777216) != 0 ? null : text7, (i & 33554432) != 0 ? null : text8, (i & 67108864) != 0 ? null : str11, (i & 134217728) != 0 ? null : str12, (i & 268435456) != 0 ? null : str13, (i & 536870912) != 0 ? null : str14, (i & 1073741824) != 0 ? CardItem.Feature.HUB : feature, (i & Integer.MIN_VALUE) != 0 ? CardItem.Template.HUB_FACILITY : template);
    }
}
