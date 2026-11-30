package com.disney.wdpro.commerce.admissionsoverview.api.cms;

import com.disney.wdpro.commerce.admissionsoverview.mvp.models.AdmissionsOverviewMedia;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.AdmissionsOverviewSection;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.CardCallToAction;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.ScreenResolutionUtil;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0012\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u0006J\u0012\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010$\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010%\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010&\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010'\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010(\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010)\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006R(\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\r¨\u0006+"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "Ljava/io/Serializable;", "<init>", "()V", "descriptions", "", "", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/CardCallToAction;", "getDescriptions", "()Ljava/util/Map;", "sourceOrder", "", "getSourceOrder", "()Ljava/util/List;", "headerTitle", "getHeaderTitle", "()Ljava/lang/String;", "headerMedia", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewMedia;", "getHeaderMedia", "()Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewMedia;", "selectionKeys", "getSelectionKeys", "getBannerAdMedia", "key", "getCTALink", "getCTATitle", "getCTAAnalyticsName", "getCTASection", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewSection;", "createCTAItem", "", "getHeroImage", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "resolution", "getBannerAdImage", "isSectionPresent", "isMediaPresent", "isLinkPresent", "isTitlePresent", "isAnalyticsNamePresent", "isSectionTitlePresent", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionsOverviewResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionsOverviewResponse.kt\ncom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n774#2:136\n865#2,2:137\n*S KotlinDebug\n*F\n+ 1 AdmissionsOverviewResponse.kt\ncom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse\n*L\n28#1:136\n28#1:137,2\n*E\n"})
public final class AdmissionsOverviewResponse implements Serializable {

    @NotNull
    public static final String CTA_CARD_MULTI_KEY = "ctaCardMulti";

    @NotNull
    public static final String DESCRIPTION_BANNER_AD = "bannerAdDescription";

    @NotNull
    public static final String DESCRIPTION_HERO_BANNER = "heroDescription";

    @SerializedName("descriptions")
    @Nullable
    private final Map<String, CardCallToAction> descriptions;

    @SerializedName("sourceOrder")
    @Nullable
    private final List<String> sourceOrder;

    private final AdmissionsOverviewMedia getHeaderMedia() {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewMedia> admissionsOverviewMedia;
        if (!isMediaPresent(DESCRIPTION_HERO_BANNER) || (map = this.descriptions) == null || (cardCallToAction = map.get(DESCRIPTION_HERO_BANNER)) == null || (admissionsOverviewMedia = cardCallToAction.getAdmissionsOverviewMedia()) == null) {
            return null;
        }
        return (AdmissionsOverviewMedia) admissionsOverviewMedia.h();
    }

    public final boolean createCTAItem(@Nullable String key) {
        if (key == null || !StringsKt.startsWith$default(key, DESCRIPTION_BANNER_AD, false, 2, (Object) null)) {
            return isSectionPresent(key);
        }
        return isMediaPresent(key) && isLinkPresent(key);
    }

    @Nullable
    public final MediaItem getBannerAdImage(@Nullable String key) {
        AdmissionsOverviewMedia bannerAdMedia = getBannerAdMedia(key);
        if (bannerAdMedia == null) {
            return null;
        }
        p<MediaItem> bannerAdMdpi = bannerAdMedia.getBannerAdMdpi();
        if (bannerAdMdpi != null && bannerAdMdpi.d()) {
            return (MediaItem) bannerAdMedia.getBannerAdMdpi().h();
        }
        p<MediaItem> bannerAdHdpi = bannerAdMedia.getBannerAdHdpi();
        if (bannerAdHdpi != null && bannerAdHdpi.d()) {
            return (MediaItem) bannerAdMedia.getBannerAdHdpi().h();
        }
        p<MediaItem> bannerAdXhdpi = bannerAdMedia.getBannerAdXhdpi();
        if (bannerAdXhdpi != null && bannerAdXhdpi.d()) {
            return (MediaItem) bannerAdMedia.getBannerAdXhdpi().h();
        }
        p<MediaItem> bannerAdXxhdpi = bannerAdMedia.getBannerAdXxhdpi();
        if (bannerAdXxhdpi != null && bannerAdXxhdpi.d()) {
            return (MediaItem) bannerAdMedia.getBannerAdXxhdpi().h();
        }
        p<MediaItem> bannerAdXxxhdpi = bannerAdMedia.getBannerAdXxxhdpi();
        if (bannerAdXxxhdpi == null || !bannerAdXxxhdpi.d()) {
            return null;
        }
        return (MediaItem) bannerAdMedia.getBannerAdXxxhdpi().h();
    }

    @Nullable
    public final AdmissionsOverviewMedia getBannerAdMedia(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewMedia> admissionsOverviewMedia;
        if (!isMediaPresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewMedia = cardCallToAction.getAdmissionsOverviewMedia()) == null) {
            return null;
        }
        return (AdmissionsOverviewMedia) admissionsOverviewMedia.h();
    }

    @Nullable
    public final String getCTAAnalyticsName(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        AdmissionsOverviewSection admissionsOverviewSection2;
        p<String> analyticsName;
        if (!isAnalyticsNamePresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null || (admissionsOverviewSection2 = (AdmissionsOverviewSection) admissionsOverviewSection.h()) == null || (analyticsName = admissionsOverviewSection2.getAnalyticsName()) == null) {
            return null;
        }
        return (String) analyticsName.h();
    }

    @Nullable
    public final String getCTALink(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<String> link;
        if (!isLinkPresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (link = cardCallToAction.getLink()) == null) {
            return null;
        }
        return (String) link.h();
    }

    @Nullable
    public final AdmissionsOverviewSection getCTASection(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        if (!isSectionPresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null) {
            return null;
        }
        return (AdmissionsOverviewSection) admissionsOverviewSection.h();
    }

    @Nullable
    public final String getCTATitle(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<String> title;
        if (!isTitlePresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (title = cardCallToAction.getTitle()) == null) {
            return null;
        }
        return (String) title.h();
    }

    @Nullable
    public final Map<String, CardCallToAction> getDescriptions() {
        return this.descriptions;
    }

    @Nullable
    public final String getHeaderTitle() {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        AdmissionsOverviewSection admissionsOverviewSection2;
        p<String> title;
        if (!isSectionTitlePresent(DESCRIPTION_HERO_BANNER) || (map = this.descriptions) == null || (cardCallToAction = map.get(DESCRIPTION_HERO_BANNER)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null || (admissionsOverviewSection2 = (AdmissionsOverviewSection) admissionsOverviewSection.h()) == null || (title = admissionsOverviewSection2.getTitle()) == null) {
            return null;
        }
        return (String) title.h();
    }

    @Nullable
    public final MediaItem getHeroImage(@Nullable String resolution) {
        p<MediaItem> heroImageXxxhdpi;
        p<MediaItem> heroImageXxhdpi;
        p<MediaItem> heroImageXhdpi;
        p<MediaItem> heroImageHdpi;
        p<MediaItem> heroImageMdpi;
        AdmissionsOverviewMedia headerMedia = getHeaderMedia();
        if (headerMedia == null) {
            return null;
        }
        if (Intrinsics.areEqual(ScreenResolutionUtil.MDPI, resolution) && (heroImageMdpi = headerMedia.getHeroImageMdpi()) != null && heroImageMdpi.d()) {
            return (MediaItem) headerMedia.getHeroImageMdpi().h();
        }
        if (Intrinsics.areEqual(ScreenResolutionUtil.HDPI, resolution) && (heroImageHdpi = headerMedia.getHeroImageHdpi()) != null && heroImageHdpi.d()) {
            return (MediaItem) headerMedia.getHeroImageHdpi().h();
        }
        if (Intrinsics.areEqual(ScreenResolutionUtil.XHDPI, resolution) && (heroImageXhdpi = headerMedia.getHeroImageXhdpi()) != null && heroImageXhdpi.d()) {
            return (MediaItem) headerMedia.getHeroImageXhdpi().h();
        }
        if (Intrinsics.areEqual(ScreenResolutionUtil.XXHDPI, resolution) && (heroImageXxhdpi = headerMedia.getHeroImageXxhdpi()) != null && heroImageXxhdpi.d()) {
            return (MediaItem) headerMedia.getHeroImageXxhdpi().h();
        }
        if (Intrinsics.areEqual(ScreenResolutionUtil.XXXHDPI, resolution) && (heroImageXxxhdpi = headerMedia.getHeroImageXxxhdpi()) != null && heroImageXxxhdpi.d()) {
            return (MediaItem) headerMedia.getHeroImageXxxhdpi().h();
        }
        return null;
    }

    @NotNull
    public final List<String> getSelectionKeys() {
        List<String> list = this.sourceOrder;
        List<String> mutableList = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                if (str != null && (StringsKt.startsWith$default(str, CTA_CARD_MULTI_KEY, false, 2, (Object) null) || StringsKt.startsWith$default(str, DESCRIPTION_BANNER_AD, false, 2, (Object) null))) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt.toMutableList(arrayList);
        }
        Intrinsics.checkNotNull(mutableList);
        return mutableList;
    }

    @Nullable
    public final List<String> getSourceOrder() {
        return this.sourceOrder;
    }

    public final boolean isAnalyticsNamePresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        AdmissionsOverviewSection admissionsOverviewSection2;
        p<String> analyticsName;
        List<String> list = this.sourceOrder;
        return (list == null || !list.contains(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null || (admissionsOverviewSection2 = (AdmissionsOverviewSection) admissionsOverviewSection.h()) == null || (analyticsName = admissionsOverviewSection2.getAnalyticsName()) == null || !analyticsName.d()) ? false : true;
    }

    public final boolean isLinkPresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<String> link;
        List<String> list = this.sourceOrder;
        return (list == null || !list.contains(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (link = cardCallToAction.getLink()) == null || !link.d()) ? false : true;
    }

    public final boolean isMediaPresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewMedia> admissionsOverviewMedia;
        List<String> list = this.sourceOrder;
        return (list == null || !list.contains(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewMedia = cardCallToAction.getAdmissionsOverviewMedia()) == null || !admissionsOverviewMedia.d()) ? false : true;
    }

    public final boolean isSectionPresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        List<String> list = this.sourceOrder;
        return (list == null || !list.contains(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null || !admissionsOverviewSection.d()) ? false : true;
    }

    public final boolean isSectionTitlePresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<AdmissionsOverviewSection> admissionsOverviewSection;
        AdmissionsOverviewSection admissionsOverviewSection2;
        p<String> title;
        return (!isSectionPresent(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (admissionsOverviewSection = cardCallToAction.getAdmissionsOverviewSection()) == null || (admissionsOverviewSection2 = (AdmissionsOverviewSection) admissionsOverviewSection.h()) == null || (title = admissionsOverviewSection2.getTitle()) == null || !title.d()) ? false : true;
    }

    public final boolean isTitlePresent(@Nullable String key) {
        Map<String, CardCallToAction> map;
        CardCallToAction cardCallToAction;
        p<String> title;
        List<String> list = this.sourceOrder;
        return (list == null || !list.contains(key) || (map = this.descriptions) == null || (cardCallToAction = map.get(key)) == null || (title = cardCallToAction.getTitle()) == null || !title.d()) ? false : true;
    }
}
