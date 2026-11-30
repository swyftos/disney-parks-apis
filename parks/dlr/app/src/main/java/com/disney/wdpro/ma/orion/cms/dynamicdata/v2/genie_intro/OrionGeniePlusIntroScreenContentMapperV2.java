package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.R;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionHeroImageRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.TextWithAccessibilityRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2AssetAndParagraphScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro.OrionGenieIntroMappingExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro.OrionGenieIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieIntroV2RawContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002 \u001fBE\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2$OrionGeniePlusIntroScreenContentMapperV2Input;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;", "paragraphMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2AssetAndParagraphScreenContentMapper;", "assetAndParagraphMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "assetCache", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "loaderMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2AssetAndParagraphScreenContentMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "introCtaColor", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;", "mapToOrionMultiPassIntroCtaColor", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2$OrionGeniePlusIntroScreenContentMapperV2Input;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2AssetAndParagraphScreenContentMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "OrionGeniePlusIntroScreenContentMapperV2Input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusIntroScreenContentMapperV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusIntroScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,237:1\n1#2:238\n1#2:249\n1617#3,9:239\n1869#3:248\n1870#3:250\n1626#3:251\n1252#3,4:256\n1252#3,4:264\n16#4,2:252\n11#4,2:260\n11#4,2:268\n463#5:254\n413#5:255\n463#5:262\n413#5:263\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusIntroScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2\n*L\n71#1:249\n71#1:239,9\n71#1:248\n71#1:250\n71#1:251\n90#1:256,4\n159#1:264,4\n72#1:252,2\n102#1:260,2\n165#1:268,2\n90#1:254\n90#1:255\n159#1:262\n159#1:263\n*E\n"})
public final class OrionGeniePlusIntroScreenContentMapperV2 implements ModelMapper<OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> {

    @NotNull
    private static final String DEFAULT_NORMAL_BACKGROUND_GRADIENT_END_COLOR = "#005D3F";

    @NotNull
    private static final String DEFAULT_NORMAL_BACKGROUND_GRADIENT_START_COLOR = "#005D3F";

    @NotNull
    private static final String DEFAULT_NORMAL_FOREGROUND_COLOR = "#FFFFFF";

    @NotNull
    private static final String DEFAULT_PRESSED_BACKGROUND_GRADIENT_END_COLOR = "#005D3F";

    @NotNull
    private static final String DEFAULT_PRESSED_BACKGROUND_GRADIENT_START_COLOR = "#005D3F";

    @NotNull
    private static final String DEFAULT_PRESSED_FOREGROUND_COLOR = "#FFFFFF";

    @NotNull
    private final OrionV2AssetAndParagraphScreenContentMapper assetAndParagraphMapper;

    @NotNull
    private final MAAssetCache<OrionCMSGeniePlusV2Document> assetCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> loaderMapper;

    @NotNull
    private final OrionV2ParagraphWithHeaderAndLinkScreenContentMapper paragraphMapper;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2$OrionGeniePlusIntroScreenContentMapperV2Input;", "", "common", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "intro", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;", "primaryCTAStateColorsRaw", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;)V", "getCommon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "getIntro", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;", "getPrimaryCTAStateColorsRaw", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusIntroScreenContentMapperV2Input {

        @NotNull
        private final OrionGenieCommonV2RawContent common;

        @NotNull
        private final OrionGenieIntroV2RawContent intro;

        @Nullable
        private final OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw primaryCTAStateColorsRaw;

        public OrionGeniePlusIntroScreenContentMapperV2Input(@NotNull OrionGenieCommonV2RawContent orionGenieCommonV2RawContent, @NotNull OrionGenieIntroV2RawContent orionGenieIntroV2RawContent, @Nullable OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw) {
            Intrinsics.checkNotNullParameter(orionGenieCommonV2RawContent, "common");
            Intrinsics.checkNotNullParameter(orionGenieIntroV2RawContent, "intro");
            this.common = orionGenieCommonV2RawContent;
            this.intro = orionGenieIntroV2RawContent;
            this.primaryCTAStateColorsRaw = orionMultiPassIntroCtaColorRaw;
        }

        public static /* synthetic */ OrionGeniePlusIntroScreenContentMapperV2Input copy$default(OrionGeniePlusIntroScreenContentMapperV2Input orionGeniePlusIntroScreenContentMapperV2Input, OrionGenieCommonV2RawContent orionGenieCommonV2RawContent, OrionGenieIntroV2RawContent orionGenieIntroV2RawContent, OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGenieCommonV2RawContent = orionGeniePlusIntroScreenContentMapperV2Input.common;
            }
            if ((i & 2) != 0) {
                orionGenieIntroV2RawContent = orionGeniePlusIntroScreenContentMapperV2Input.intro;
            }
            if ((i & 4) != 0) {
                orionMultiPassIntroCtaColorRaw = orionGeniePlusIntroScreenContentMapperV2Input.primaryCTAStateColorsRaw;
            }
            return orionGeniePlusIntroScreenContentMapperV2Input.copy(orionGenieCommonV2RawContent, orionGenieIntroV2RawContent, orionMultiPassIntroCtaColorRaw);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGenieCommonV2RawContent getCommon() {
            return this.common;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGenieIntroV2RawContent getIntro() {
            return this.intro;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw getPrimaryCTAStateColorsRaw() {
            return this.primaryCTAStateColorsRaw;
        }

        @NotNull
        public final OrionGeniePlusIntroScreenContentMapperV2Input copy(@NotNull OrionGenieCommonV2RawContent common, @NotNull OrionGenieIntroV2RawContent intro, @Nullable OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw primaryCTAStateColorsRaw) {
            Intrinsics.checkNotNullParameter(common, "common");
            Intrinsics.checkNotNullParameter(intro, "intro");
            return new OrionGeniePlusIntroScreenContentMapperV2Input(common, intro, primaryCTAStateColorsRaw);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusIntroScreenContentMapperV2Input)) {
                return false;
            }
            OrionGeniePlusIntroScreenContentMapperV2Input orionGeniePlusIntroScreenContentMapperV2Input = (OrionGeniePlusIntroScreenContentMapperV2Input) other;
            return Intrinsics.areEqual(this.common, orionGeniePlusIntroScreenContentMapperV2Input.common) && Intrinsics.areEqual(this.intro, orionGeniePlusIntroScreenContentMapperV2Input.intro) && Intrinsics.areEqual(this.primaryCTAStateColorsRaw, orionGeniePlusIntroScreenContentMapperV2Input.primaryCTAStateColorsRaw);
        }

        @NotNull
        public final OrionGenieCommonV2RawContent getCommon() {
            return this.common;
        }

        @NotNull
        public final OrionGenieIntroV2RawContent getIntro() {
            return this.intro;
        }

        @Nullable
        public final OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw getPrimaryCTAStateColorsRaw() {
            return this.primaryCTAStateColorsRaw;
        }

        public int hashCode() {
            int iHashCode = ((this.common.hashCode() * 31) + this.intro.hashCode()) * 31;
            OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw = this.primaryCTAStateColorsRaw;
            return iHashCode + (orionMultiPassIntroCtaColorRaw == null ? 0 : orionMultiPassIntroCtaColorRaw.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusIntroScreenContentMapperV2Input(common=" + this.common + ", intro=" + this.intro + ", primaryCTAStateColorsRaw=" + this.primaryCTAStateColorsRaw + ")";
        }
    }

    @Inject
    public OrionGeniePlusIntroScreenContentMapperV2(@NotNull o oVar, @NotNull OrionV2ParagraphWithHeaderAndLinkScreenContentMapper orionV2ParagraphWithHeaderAndLinkScreenContentMapper, @NotNull OrionV2AssetAndParagraphScreenContentMapper orionV2AssetAndParagraphScreenContentMapper, @NotNull MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache, @NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionV2ParagraphWithHeaderAndLinkScreenContentMapper, "paragraphMapper");
        Intrinsics.checkNotNullParameter(orionV2AssetAndParagraphScreenContentMapper, "assetAndParagraphMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(modelMapper, "loaderMapper");
        this.crashHelper = oVar;
        this.paragraphMapper = orionV2ParagraphWithHeaderAndLinkScreenContentMapper;
        this.assetAndParagraphMapper = orionV2AssetAndParagraphScreenContentMapper;
        this.assetCache = mAAssetCache;
        this.loaderMapper = modelMapper;
    }

    private final OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor mapToOrionMultiPassIntroCtaColor(OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw introCtaColor) {
        String foreground;
        String gradientColorStart;
        String gradientColorEnd;
        String gradientColorStart2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color pressed;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color.GradientColor background;
        String gradientColorEnd2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color pressed2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color.GradientColor background2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color pressed3;
        String foreground2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color normal;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color.GradientColor background3;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color normal2;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color.GradientColor background4;
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw.Color normal3;
        String str = "#FFFFFF";
        if (introCtaColor == null || (normal3 = introCtaColor.getNormal()) == null || (foreground = normal3.getForeground()) == null) {
            foreground = "#FFFFFF";
        }
        String str2 = "#005D3F";
        if (introCtaColor == null || (normal2 = introCtaColor.getNormal()) == null || (background4 = normal2.getBackground()) == null || (gradientColorStart = background4.getGradientColorStart()) == null) {
            gradientColorStart = "#005D3F";
        }
        if (introCtaColor == null || (normal = introCtaColor.getNormal()) == null || (background3 = normal.getBackground()) == null || (gradientColorEnd = background3.getGradientColorEnd()) == null) {
            gradientColorEnd = "#005D3F";
        }
        OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor.Color color = new OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor.Color(foreground, new OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor.Color.GradientColor(gradientColorStart, gradientColorEnd));
        if (introCtaColor != null && (pressed3 = introCtaColor.getPressed()) != null && (foreground2 = pressed3.getForeground()) != null) {
            str = foreground2;
        }
        if (introCtaColor == null || (pressed2 = introCtaColor.getPressed()) == null || (background2 = pressed2.getBackground()) == null || (gradientColorStart2 = background2.getGradientColorStart()) == null) {
            gradientColorStart2 = "#005D3F";
        }
        if (introCtaColor != null && (pressed = introCtaColor.getPressed()) != null && (background = pressed.getBackground()) != null && (gradientColorEnd2 = background.getGradientColorEnd()) != null) {
            str2 = gradientColorEnd2;
        }
        return new OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor(color, new OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor.Color(str, new OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor.Color.GradientColor(gradientColorStart2, str2)));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0148  */
    /* JADX WARN: Code duplicated, block: B:73:0x016c  */
    @NotNull
    public OrionGeniePlusIntroScreenContentV2 map(@NotNull OrionGeniePlusIntroScreenContentMapperV2Input input) {
        OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph;
        OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph2;
        List listEmptyList;
        MAAssetType mAAssetTypeRecordMissingFieldAndReturnDefaultHero;
        String accessibility;
        OrionGenieIntroV2RawContent orionGenieIntroV2RawContent;
        OrionGenieCommonV2RawContent orionGenieCommonV2RawContent;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent;
        Map mapEmptyMap;
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        String strRecordMissingFieldAndReturnString4;
        MAAssetType menuBoxTrailingIcon;
        String strRecordMissingFieldAndReturnString5;
        String strRecordMissingFieldAndReturnString6;
        String strRecordMissingFieldAndReturnString7;
        String strRecordMissingFieldAndReturnString8;
        MAAssetType learnMoreCollapsedStateIcon;
        MAAssetType learnMoreExpandedStateIcon;
        Map mapEmptyMap2;
        OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError;
        MAAssetType placeHolder;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroPullToRefreshRawContent pullToRefresh;
        String textAccessibility;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroPullToRefreshRawContent pullToRefresh2;
        Map<String, TextWithAccessibilityRawContent> states;
        String strRecordMissingFieldAndReturnString9;
        String strRecordMissingFieldAndReturnString10;
        String expandedStateAssetId;
        String collapsedStateAssetId;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroDateSelectorRawContent selector;
        String menuItemAccessibility;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroDateSelectorRawContent selector2;
        String trailingIconAssetId;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroDateSelectorRawContent selector3;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroDateSelectorRawContent selector4;
        Map<String, OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent> unavailableReasons;
        OrionGenieCommonV2RawContent orionGenieCommonV2RawContent2;
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent;
        String strRecordMissingFieldAndReturnString11;
        TextWithAccessibilityRawContent title;
        TextWithAccessibilityRawContent title2;
        String text;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionGenieIntroV2RawContent intro = input.getIntro();
        OrionGenieCommonV2RawContent common = input.getCommon();
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw primaryCTAStateColorsRaw = input.getPrimaryCTAStateColorsRaw();
        if (intro.getTopParagraph() == null || (orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph = this.paragraphMapper.map(intro.getTopParagraph())) == null) {
            orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph = OrionGenieIntroMappingExtensionsKt.recordMissingFieldAndReturnEmptyParagraph(this.crashHelper, "topParagraph");
        }
        OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink = orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph;
        if (intro.getBottomParagraph() == null || (orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph2 = this.paragraphMapper.map(intro.getBottomParagraph())) == null) {
            orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph2 = OrionGenieIntroMappingExtensionsKt.recordMissingFieldAndReturnEmptyParagraph(this.crashHelper, "bottomParagraph");
        }
        OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink2 = orionParagraphWithHeaderAndLinkRecordMissingFieldAndReturnEmptyParagraph2;
        List<OrionGenieIntroV2RawContent.OrionAssetAndParagraphV2RawContent> bulletItems = intro.getBulletItems();
        if (bulletItems != null) {
            OrionV2AssetAndParagraphScreenContentMapper orionV2AssetAndParagraphScreenContentMapper = this.assetAndParagraphMapper;
            listEmptyList = new ArrayList();
            Iterator<T> it = bulletItems.iterator();
            while (it.hasNext()) {
                OrionGenieIntroScreenContent.OrionAssetAndParagraph map = orionV2AssetAndParagraphScreenContentMapper.map((OrionGenieIntroV2RawContent.OrionAssetAndParagraphV2RawContent) it.next());
                if (map != null) {
                    listEmptyList.add(map);
                }
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("bulletItems"));
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        OrionHeroImageRawContent heroImg = intro.getHeroImg();
        if (heroImg == null || (assetId = heroImg.getAssetId()) == null || (mAAssetTypeRecordMissingFieldAndReturnDefaultHero = this.assetCache.get(assetId)) == null) {
            mAAssetTypeRecordMissingFieldAndReturnDefaultHero = OrionGenieIntroMappingExtensionsKt.recordMissingFieldAndReturnDefaultHero(this.crashHelper, "heroImg");
        }
        OrionHeroImageRawContent heroImg2 = intro.getHeroImg();
        String str = "";
        if (heroImg2 == null || (accessibility = heroImg2.getAccessibility()) == null) {
            accessibility = "";
        }
        OrionGenieIntroScreenContent.OrionHeroAsset orionHeroAsset = new OrionGenieIntroScreenContent.OrionHeroAsset(mAAssetTypeRecordMissingFieldAndReturnDefaultHero, accessibility);
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent dayPrior = intro.getDayPrior();
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroDateSectionRawContent dateSection = dayPrior != null ? dayPrior.getDateSection() : null;
        MAAssetType mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue33a", 16.8f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        if (dateSection == null || (unavailableReasons = dateSection.getUnavailableReasons()) == null) {
            orionGenieIntroV2RawContent = intro;
            orionGenieCommonV2RawContent = common;
            orionGenieIntroV2DayPriorRawContent = dayPrior;
            this.crashHelper.recordHandledException(new OrionMissingMappingException("unavailableReasons"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(unavailableReasons.size()));
            Iterator it2 = unavailableReasons.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object key = entry.getKey();
                OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent2 = (OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent) entry.getValue();
                OrionGenieIntroV2RawContent orionGenieIntroV2RawContent2 = intro;
                if (orionGenieIntroUnavailableReasonRawContent2 != null) {
                    String assetId2 = orionGenieIntroUnavailableReasonRawContent2.getAssetId();
                    orionGenieCommonV2RawContent2 = common;
                    if (assetId2 == null || (mAAssetType = this.assetCache.get(assetId2)) == null) {
                    }
                    TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                    OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent3 = (OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent) entry.getValue();
                    OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent2 = dayPrior;
                    String strRecordMissingFieldAndReturnString12 = (orionGenieIntroUnavailableReasonRawContent3 != null || (title2 = orionGenieIntroUnavailableReasonRawContent3.getTitle()) == null || (text = title2.getText()) == null) ? CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title") : text;
                    orionGenieIntroUnavailableReasonRawContent = (OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent) entry.getValue();
                    if (orionGenieIntroUnavailableReasonRawContent != null || (title = orionGenieIntroUnavailableReasonRawContent.getTitle()) == null || (strRecordMissingFieldAndReturnString11 = title.getTextAccessibility()) == null) {
                        strRecordMissingFieldAndReturnString11 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
                    }
                    mapEmptyMap.put(key, new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusUnavailableReasonContent(mAAssetType, companion.toAccessibilityText(strRecordMissingFieldAndReturnString12, strRecordMissingFieldAndReturnString11)));
                    common = orionGenieCommonV2RawContent2;
                    intro = orionGenieIntroV2RawContent2;
                    it2 = it2;
                    dayPrior = orionGenieIntroV2DayPriorRawContent2;
                } else {
                    orionGenieCommonV2RawContent2 = common;
                }
                MAAssetType mAAssetType = mAImageAsset;
                TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent4 = (OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent) entry.getValue();
                OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent3 = dayPrior;
                if (orionGenieIntroUnavailableReasonRawContent4 != null) {
                }
                orionGenieIntroUnavailableReasonRawContent = (OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroUnavailableReasonRawContent) entry.getValue();
                if (orionGenieIntroUnavailableReasonRawContent != null) {
                    strRecordMissingFieldAndReturnString11 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
                } else {
                    strRecordMissingFieldAndReturnString11 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
                }
                mapEmptyMap.put(key, new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusUnavailableReasonContent(mAAssetType, companion2.toAccessibilityText(strRecordMissingFieldAndReturnString12, strRecordMissingFieldAndReturnString11)));
                common = orionGenieCommonV2RawContent2;
                intro = orionGenieIntroV2RawContent2;
                it2 = it2;
                dayPrior = orionGenieIntroV2DayPriorRawContent3;
            }
            orionGenieIntroV2RawContent = intro;
            orionGenieCommonV2RawContent = common;
            orionGenieIntroV2DayPriorRawContent = dayPrior;
        }
        Map map2 = mapEmptyMap;
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        if (dateSection == null || (strRecordMissingFieldAndReturnString = dateSection.getHeaderText()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "headerText");
        }
        if (dateSection == null || (strRecordMissingFieldAndReturnString2 = dateSection.getHeaderTextAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "headerTextAccessibility");
        }
        TextWithAccessibility accessibilityText = companion3.toAccessibilityText(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2);
        if (dateSection == null || (selector4 = dateSection.getSelector()) == null || (strRecordMissingFieldAndReturnString3 = selector4.getLabelText()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "labelText");
        }
        if (dateSection == null || (selector3 = dateSection.getSelector()) == null || (strRecordMissingFieldAndReturnString4 = selector3.getLabelTextAccessibility()) == null) {
            strRecordMissingFieldAndReturnString4 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "labelTextAccessibility");
        }
        TextWithAccessibility accessibilityText2 = companion3.toAccessibilityText(strRecordMissingFieldAndReturnString3, strRecordMissingFieldAndReturnString4);
        if (dateSection == null || (selector2 = dateSection.getSelector()) == null || (trailingIconAssetId = selector2.getTrailingIconAssetId()) == null || (menuBoxTrailingIcon = this.assetCache.get(trailingIconAssetId)) == null) {
            menuBoxTrailingIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getMenuBoxTrailingIcon();
        }
        MAAssetType mAAssetType2 = menuBoxTrailingIcon;
        if (dateSection == null || (strRecordMissingFieldAndReturnString5 = dateSection.getCta()) == null) {
            strRecordMissingFieldAndReturnString5 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "cta");
        }
        if (dateSection == null || (strRecordMissingFieldAndReturnString6 = dateSection.getCtaAccessibility()) == null) {
            strRecordMissingFieldAndReturnString6 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaAccessibility");
        }
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroDateSectionContent orionGeniePlusIntroDateSectionContent = new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroDateSectionContent(accessibilityText, accessibilityText2, mAAssetType2, companion3.toAccessibilityText(strRecordMissingFieldAndReturnString5, strRecordMissingFieldAndReturnString6), (dateSection == null || (selector = dateSection.getSelector()) == null || (menuItemAccessibility = selector.getMenuItemAccessibility()) == null) ? "" : menuItemAccessibility, map2, companion3.toAccessibilityText(dateSection != null ? dateSection.getPriceDisclaimerText() : null, dateSection != null ? dateSection.getPriceDisclaimerAccessibility() : null));
        OrionGenieIntroV2RawContent.OrionGenieIntroV2DayPriorRawContent.OrionGenieIntroLearnMoreRawContent learnMoreGeniePlus = orionGenieIntroV2DayPriorRawContent != null ? orionGenieIntroV2DayPriorRawContent.getLearnMoreGeniePlus() : null;
        if (learnMoreGeniePlus == null || (strRecordMissingFieldAndReturnString7 = learnMoreGeniePlus.getText()) == null) {
            strRecordMissingFieldAndReturnString7 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        }
        if (learnMoreGeniePlus == null || (strRecordMissingFieldAndReturnString8 = learnMoreGeniePlus.getTextAccessibility()) == null) {
            strRecordMissingFieldAndReturnString8 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "textAccessibility");
        }
        TextWithAccessibility accessibilityText3 = companion3.toAccessibilityText(strRecordMissingFieldAndReturnString7, strRecordMissingFieldAndReturnString8);
        if (learnMoreGeniePlus == null || (collapsedStateAssetId = learnMoreGeniePlus.getCollapsedStateAssetId()) == null || (learnMoreCollapsedStateIcon = this.assetCache.get(collapsedStateAssetId)) == null) {
            learnMoreCollapsedStateIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getLearnMoreCollapsedStateIcon();
        }
        OrionGenieCommonV2RawContent.OrionGenieCommonAccessibilityRawContent accessibility2 = orionGenieCommonV2RawContent.getAccessibility();
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription = new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusAssetWithDescription(learnMoreCollapsedStateIcon, accessibility2 != null ? accessibility2.getCollapsedStateAccessibility() : null);
        if (learnMoreGeniePlus == null || (expandedStateAssetId = learnMoreGeniePlus.getExpandedStateAssetId()) == null || (learnMoreExpandedStateIcon = this.assetCache.get(expandedStateAssetId)) == null) {
            learnMoreExpandedStateIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getLearnMoreExpandedStateIcon();
        }
        OrionGenieCommonV2RawContent.OrionGenieCommonAccessibilityRawContent accessibility3 = orionGenieCommonV2RawContent.getAccessibility();
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroLearnMoreContent orionGeniePlusIntroLearnMoreContent = new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroLearnMoreContent(accessibilityText3, orionGeniePlusAssetWithDescription, new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusAssetWithDescription(learnMoreExpandedStateIcon, accessibility3 != null ? accessibility3.getExpandedStateAccessibility() : null));
        if (orionGenieIntroV2DayPriorRawContent == null || (pullToRefresh2 = orionGenieIntroV2DayPriorRawContent.getPullToRefresh()) == null || (states = pullToRefresh2.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap2 = MapsKt.emptyMap();
        } else {
            mapEmptyMap2 = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it3 = states.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                Object key2 = entry2.getKey();
                TextWithAccessibility.Companion companion4 = TextWithAccessibility.Companion;
                TextWithAccessibilityRawContent textWithAccessibilityRawContent = (TextWithAccessibilityRawContent) entry2.getValue();
                if (textWithAccessibilityRawContent == null || (strRecordMissingFieldAndReturnString9 = textWithAccessibilityRawContent.getText()) == null) {
                    strRecordMissingFieldAndReturnString9 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                }
                TextWithAccessibilityRawContent textWithAccessibilityRawContent2 = (TextWithAccessibilityRawContent) entry2.getValue();
                if (textWithAccessibilityRawContent2 == null || (strRecordMissingFieldAndReturnString10 = textWithAccessibilityRawContent2.getTextAccessibility()) == null) {
                    strRecordMissingFieldAndReturnString10 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "textAccessibility");
                }
                mapEmptyMap2.put(key2, companion4.toAccessibilityText(strRecordMissingFieldAndReturnString9, strRecordMissingFieldAndReturnString10));
            }
        }
        if (orionGenieIntroV2DayPriorRawContent != null && (pullToRefresh = orionGenieIntroV2DayPriorRawContent.getPullToRefresh()) != null && (textAccessibility = pullToRefresh.getTextAccessibility()) != null) {
            str = textAccessibility;
        }
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent = new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroPTRContent(mapEmptyMap2, str);
        String today = orionGenieCommonV2RawContent.getToday();
        if (today == null) {
            today = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "today");
        }
        String str2 = today;
        String tomorrow = orionGenieCommonV2RawContent.getTomorrow();
        if (tomorrow == null) {
            tomorrow = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "tomorrow");
        }
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent = new OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroDayPriorContent(orionGeniePlusIntroDateSectionContent, orionGeniePlusIntroLearnMoreContent, orionGeniePlusIntroPTRContent, str2, tomorrow);
        OrionGenieCommonV2RawContent.OrionGenieCommonLoadingFailedErrorRawContent loadingFailedError = orionGenieCommonV2RawContent.getLoadingFailedError();
        if (loadingFailedError != null) {
            String assetId3 = loadingFailedError.getAssetId();
            if (assetId3 == null || (placeHolder = this.assetCache.get(assetId3)) == null) {
                placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            TextWithAccessibility.Companion companion5 = TextWithAccessibility.Companion;
            orionLoadingFailedError = new OrionCommonScreenContentV2.OrionLoadingFailedError(placeHolder, companion5.toAccessibilityText(loadingFailedError.getDescription(), loadingFailedError.getDescriptionAccessibility()), companion5.toAccessibilityText(loadingFailedError.getRetryLinkText(), loadingFailedError.getRetryLinkAccessibility()), companion5.toAccessibilityText(loadingFailedError.getTitle(), loadingFailedError.getTitleAccessibility()));
        } else {
            orionLoadingFailedError = null;
        }
        OrionGeniePlusIntroScreenContentV2.OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColorMapToOrionMultiPassIntroCtaColor = mapToOrionMultiPassIntroCtaColor(primaryCTAStateColorsRaw);
        TextWithAccessibility.Companion companion6 = TextWithAccessibility.Companion;
        return new OrionGeniePlusIntroScreenContentV2(companion6.toAccessibilityText(orionGenieIntroV2RawContent.getPageTitle(), orionGenieIntroV2RawContent.getPageTitleAccessibility()), (OrionCommonScreenContentV2.OrionLoaderContentV2) this.loaderMapper.map(orionGenieCommonV2RawContent.getLoader()), orionHeroAsset, orionParagraphWithHeaderAndLink, orionParagraphWithHeaderAndLink2, list, companion6.toAccessibilityText(orionGenieIntroV2RawContent.getPrimaryCTA(), orionGenieIntroV2RawContent.getPrimaryCTAAccessibility()), orionLoadingFailedError, orionGeniePlusIntroDayPriorContent, orionMultiPassIntroCtaColorMapToOrionMultiPassIntroCtaColor);
    }
}
