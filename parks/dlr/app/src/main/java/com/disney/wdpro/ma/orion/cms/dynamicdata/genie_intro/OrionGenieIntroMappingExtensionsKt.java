package com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.GenieIntroDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/analytics/o;", "", "field", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "recordMissingFieldAndReturnEmptyParagraph", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "recordMissingFieldAndReturnDefaultHero", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "orion-cms_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionGenieIntroMappingExtensionsKt {
    @NotNull
    public static final MAAssetType recordMissingFieldAndReturnDefaultHero(@NotNull o oVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "field");
        oVar.recordHandledException(new OrionMissingMappingException(str));
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://secure.cdn1.wdpromedia.com/dam/disney-world/app/merlin/test/landinghero/xxhdpi.png", (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink recordMissingFieldAndReturnEmptyParagraph(@NotNull o oVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "field");
        oVar.recordHandledException(new OrionMissingMappingException(str));
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink(companion.toAccessibilityText("", ""), companion.toAccessibilityText("", ""), companion.toAccessibilityText("", ""), GenieIntroDocument.GenieIntroLinkTypeDocument.NONE, "");
    }
}
