package com.disney.wdpro.ma.orion.cms.dynamicdata.intro;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionLandingIntroToOrionIntroScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "textWithIconMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLandingIntroToOrionIntroScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLandingIntroToOrionIntroScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionLandingIntroToOrionIntroScreenContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n*L\n1#1,50:1\n1617#2,9:51\n1869#2:60\n1870#2:62\n1626#2:63\n1#3:61\n1#3:66\n16#4,2:64\n*S KotlinDebug\n*F\n+ 1 OrionLandingIntroToOrionIntroScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionLandingIntroToOrionIntroScreenContentMapper\n*L\n26#1:51,9\n26#1:60\n26#1:62\n26#1:63\n26#1:61\n27#1:64,2\n*E\n"})
public final class OrionLandingIntroToOrionIntroScreenContentMapper implements ModelMapper<OrionLandingIntro, OrionIntroScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> textWithIconMapper;

    @Inject
    public OrionLandingIntroToOrionIntroScreenContentMapper(@NotNull o oVar, @NotNull ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "textWithIconMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.textWithIconMapper = modelMapper;
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionIntroScreenContent map(@NotNull OrionLandingIntro input) {
        List listEmptyList;
        MAAssetType mAImageAsset;
        String accessibility;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        List<OrionCmsTextWithIcon> bulletItems = input.getBulletItems();
        if (bulletItems != null) {
            ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper = this.textWithIconMapper;
            listEmptyList = new ArrayList();
            Iterator<T> it = bulletItems.iterator();
            while (it.hasNext()) {
                OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) modelMapper.map((OrionCmsTextWithIcon) it.next());
                if (orionTextWithIcon != null) {
                    listEmptyList.add(orionTextWithIcon);
                }
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("bulletItems"));
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getHelpLink(), input.getHelpLinkAccessibility());
        String helpLinkUri = input.getHelpLinkUri();
        if (helpLinkUri == null) {
            helpLinkUri = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "helpLinkUri");
        }
        OrionIntroScreenContent.OrionHelpLink orionHelpLink = new OrionIntroScreenContent.OrionHelpLink(accessibilityText, helpLinkUri);
        OrionLandingIntro.HeroImage heroImg = input.getHeroImg();
        if (heroImg == null || (assetId = heroImg.getAssetId()) == null || (mAImageAsset = this.assetCache.get(assetId)) == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        OrionLandingIntro.HeroImage heroImg2 = input.getHeroImg();
        if (heroImg2 == null || (accessibility = heroImg2.getAccessibility()) == null) {
            accessibility = "";
        }
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, accessibility);
        String contentVersion = input.getContentVersion();
        return new OrionIntroScreenContent(contentVersion == null ? "" : contentVersion, companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility()), orionHeroAsset, list, companion.toAccessibilityText(input.getDisclaimer(), input.getDisclaimerAccessibility()), orionHelpLink, companion.toAccessibilityText(input.getContinueCTA(), input.getContinueCTAAccessibility()));
    }
}
