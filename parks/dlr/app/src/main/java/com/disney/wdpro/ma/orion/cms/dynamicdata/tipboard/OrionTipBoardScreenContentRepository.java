package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard;

import com.disney.wdpro.ma.assets.adapter.background.MABackgroundToDrawableSpecMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ParksThemeConfig;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.LightningLaneNavigationRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.TipBoardBannerBackgroundRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aBw\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00120\u0004j\u0002`\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00120\u0004j\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "documentBannerV2Dao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "documentBundleBannerDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "brcCommonDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository$TipBoardContentV2;", "backgroundMapper", "Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundToDrawableSpecMapper;", "configDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundToDrawableSpecMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "TipBoardContentV2", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n463#2:130\n413#2:131\n463#2:136\n413#2:137\n1252#3,2:132\n1255#3:135\n1252#3,4:138\n1#4:134\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository\n*L\n88#1:130\n88#1:131\n105#1:136\n105#1:137\n88#1:132,2\n88#1:135\n105#1:138,4\n*E\n"})
public final class OrionTipBoardScreenContentRepository implements OrionScreenContentRepository<OrionTipBoardScreenContent> {

    @NotNull
    private final MABackgroundToDrawableSpecMapper backgroundMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSBrcCommonDocument> brcCommonDao;

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document> documentBannerV2Dao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSBundleBannerDocument> documentBundleBannerDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDatasource;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final ModelMapper<TipBoardContentV2, OrionTipBoardScreenContent> screenContentMapper;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository$TipBoardContentV2;", "", "tipBoardContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "tipBoardBannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "tipBoardBundleBannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "brcContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;)V", "getTipBoardContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "getTipBoardBannerContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "getTipBoardBundleBannerContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "getBrcContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardContentV2 {

        @Nullable
        private final OrionCMSBrcCommonDocument brcContent;

        @NotNull
        private final OrionCMSBannerGeniePlusV2Document tipBoardBannerContent;

        @NotNull
        private final OrionCMSBundleBannerDocument tipBoardBundleBannerContent;

        @NotNull
        private final TipBoardContent tipBoardContent;

        public TipBoardContentV2(@NotNull TipBoardContent tipBoardContent, @NotNull OrionCMSBannerGeniePlusV2Document orionCMSBannerGeniePlusV2Document, @NotNull OrionCMSBundleBannerDocument orionCMSBundleBannerDocument, @Nullable OrionCMSBrcCommonDocument orionCMSBrcCommonDocument) {
            Intrinsics.checkNotNullParameter(tipBoardContent, "tipBoardContent");
            Intrinsics.checkNotNullParameter(orionCMSBannerGeniePlusV2Document, "tipBoardBannerContent");
            Intrinsics.checkNotNullParameter(orionCMSBundleBannerDocument, "tipBoardBundleBannerContent");
            this.tipBoardContent = tipBoardContent;
            this.tipBoardBannerContent = orionCMSBannerGeniePlusV2Document;
            this.tipBoardBundleBannerContent = orionCMSBundleBannerDocument;
            this.brcContent = orionCMSBrcCommonDocument;
        }

        public static /* synthetic */ TipBoardContentV2 copy$default(TipBoardContentV2 tipBoardContentV2, TipBoardContent tipBoardContent, OrionCMSBannerGeniePlusV2Document orionCMSBannerGeniePlusV2Document, OrionCMSBundleBannerDocument orionCMSBundleBannerDocument, OrionCMSBrcCommonDocument orionCMSBrcCommonDocument, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardContent = tipBoardContentV2.tipBoardContent;
            }
            if ((i & 2) != 0) {
                orionCMSBannerGeniePlusV2Document = tipBoardContentV2.tipBoardBannerContent;
            }
            if ((i & 4) != 0) {
                orionCMSBundleBannerDocument = tipBoardContentV2.tipBoardBundleBannerContent;
            }
            if ((i & 8) != 0) {
                orionCMSBrcCommonDocument = tipBoardContentV2.brcContent;
            }
            return tipBoardContentV2.copy(tipBoardContent, orionCMSBannerGeniePlusV2Document, orionCMSBundleBannerDocument, orionCMSBrcCommonDocument);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardContent getTipBoardContent() {
            return this.tipBoardContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionCMSBannerGeniePlusV2Document getTipBoardBannerContent() {
            return this.tipBoardBannerContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionCMSBundleBannerDocument getTipBoardBundleBannerContent() {
            return this.tipBoardBundleBannerContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionCMSBrcCommonDocument getBrcContent() {
            return this.brcContent;
        }

        @NotNull
        public final TipBoardContentV2 copy(@NotNull TipBoardContent tipBoardContent, @NotNull OrionCMSBannerGeniePlusV2Document tipBoardBannerContent, @NotNull OrionCMSBundleBannerDocument tipBoardBundleBannerContent, @Nullable OrionCMSBrcCommonDocument brcContent) {
            Intrinsics.checkNotNullParameter(tipBoardContent, "tipBoardContent");
            Intrinsics.checkNotNullParameter(tipBoardBannerContent, "tipBoardBannerContent");
            Intrinsics.checkNotNullParameter(tipBoardBundleBannerContent, "tipBoardBundleBannerContent");
            return new TipBoardContentV2(tipBoardContent, tipBoardBannerContent, tipBoardBundleBannerContent, brcContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardContentV2)) {
                return false;
            }
            TipBoardContentV2 tipBoardContentV2 = (TipBoardContentV2) other;
            return Intrinsics.areEqual(this.tipBoardContent, tipBoardContentV2.tipBoardContent) && Intrinsics.areEqual(this.tipBoardBannerContent, tipBoardContentV2.tipBoardBannerContent) && Intrinsics.areEqual(this.tipBoardBundleBannerContent, tipBoardContentV2.tipBoardBundleBannerContent) && Intrinsics.areEqual(this.brcContent, tipBoardContentV2.brcContent);
        }

        @Nullable
        public final OrionCMSBrcCommonDocument getBrcContent() {
            return this.brcContent;
        }

        @NotNull
        public final OrionCMSBannerGeniePlusV2Document getTipBoardBannerContent() {
            return this.tipBoardBannerContent;
        }

        @NotNull
        public final OrionCMSBundleBannerDocument getTipBoardBundleBannerContent() {
            return this.tipBoardBundleBannerContent;
        }

        @NotNull
        public final TipBoardContent getTipBoardContent() {
            return this.tipBoardContent;
        }

        public int hashCode() {
            int iHashCode = ((((this.tipBoardContent.hashCode() * 31) + this.tipBoardBannerContent.hashCode()) * 31) + this.tipBoardBundleBannerContent.hashCode()) * 31;
            OrionCMSBrcCommonDocument orionCMSBrcCommonDocument = this.brcContent;
            return iHashCode + (orionCMSBrcCommonDocument == null ? 0 : orionCMSBrcCommonDocument.hashCode());
        }

        @NotNull
        public String toString() {
            return "TipBoardContentV2(tipBoardContent=" + this.tipBoardContent + ", tipBoardBannerContent=" + this.tipBoardBannerContent + ", tipBoardBundleBannerContent=" + this.tipBoardBundleBannerContent + ", brcContent=" + this.brcContent + ")";
        }
    }

    @Inject
    public OrionTipBoardScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData3, @NotNull MagicAccessDynamicData<OrionCMSBrcCommonDocument> magicAccessDynamicData4, @NotNull ModelMapper<TipBoardContentV2, OrionTipBoardScreenContent> modelMapper, @NotNull MABackgroundToDrawableSpecMapper mABackgroundToDrawableSpecMapper, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData5, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "documentBannerV2Dao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "documentBundleBannerDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData4, "brcCommonDao");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(mABackgroundToDrawableSpecMapper, "backgroundMapper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData5, "configDao");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.documentBannerV2Dao = magicAccessDynamicData2;
        this.documentBundleBannerDao = magicAccessDynamicData3;
        this.brcCommonDao = magicAccessDynamicData4;
        this.screenContentMapper = modelMapper;
        this.backgroundMapper = mABackgroundToDrawableSpecMapper;
        this.configDao = magicAccessDynamicData5;
        this.maParkAppConfiguration = mAParkAppConfiguration;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionTipBoardScreenContent> getScreenContent() throws NoWhenBranchMatchedException {
        TipBoardContent tipBoard;
        OrionCMSBrcCommonDocument orionCMSBrcCommonDocument;
        Map mapEmptyMap;
        OrionTipBoardScreenContent.TipBoardBannerBackgroundData tipBoardBannerBackgroundData;
        Map mapEmptyMap2;
        String deepLink;
        TipBoardBannerBackgroundRawData tipBoardBannerBackground;
        Boolean enablePremier;
        Boolean enablePreArrivalPlanning;
        Boolean enableGeniePlusStaticBanner;
        Boolean boolIsBRCBrandingDisplayed;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
        if (orionCMSDocument == null || (tipBoard = orionCMSDocument.getTipBoard()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "tipBoard", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSBannerGeniePlusV2Document orionCMSBannerGeniePlusV2Document = (OrionCMSBannerGeniePlusV2Document) this.documentBannerV2Dao.getDocument();
        if (orionCMSBannerGeniePlusV2Document == null) {
            return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
        }
        OrionCMSBundleBannerDocument orionCMSBundleBannerDocument = (OrionCMSBundleBannerDocument) this.documentBundleBannerDao.getDocument();
        if (orionCMSBundleBannerDocument == null) {
            return new Result.Failure(new MagicAccessDocumentNotFoundException(this.documentBundleBannerDao.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (orionRawCmsConfiguration == null || (boolIsBRCBrandingDisplayed = orionRawCmsConfiguration.isBRCBrandingDisplayed()) == null) ? false : boolIsBRCBrandingDisplayed.booleanValue();
        if (this.maParkAppConfiguration.isWDW() && zBooleanValue2) {
            orionCMSBrcCommonDocument = (OrionCMSBrcCommonDocument) this.brcCommonDao.getDocument();
            if (orionCMSBrcCommonDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.brcCommonDao.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
        } else {
            orionCMSBrcCommonDocument = null;
        }
        TipBoardContentV2 tipBoardContentV2 = new TipBoardContentV2(tipBoard, orionCMSBannerGeniePlusV2Document, orionCMSBundleBannerDocument, orionCMSBrcCommonDocument);
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = tipBoard.isValid();
        if (!(failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Successful)) {
            if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
                return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
        Map<String, ParksThemeConfig> parksThemeConfig = orionCMSDocument2 != null ? orionCMSDocument2.getParksThemeConfig() : null;
        if (parksThemeConfig != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(parksThemeConfig.size()));
            Iterator<T> it = parksThemeConfig.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                MADrawableSpec mADrawableSpecMap$default = MABackgroundToDrawableSpecMapper.map$default(this.backgroundMapper, ((ParksThemeConfig) entry.getValue()).getParkSectionHeaderBackground(), (MAColorType) null, 2, (Object) null);
                String sectionHeaderBackgroundColor = ((ParksThemeConfig) entry.getValue()).getSectionHeaderBackgroundColor();
                MAColorType.MAHexColor mAHexColor = sectionHeaderBackgroundColor != null ? new MAColorType.MAHexColor(sectionHeaderBackgroundColor) : new MAColorType.MAIntColor(-1);
                String tabTextColor = ((ParksThemeConfig) entry.getValue()).getTabTextColor();
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.ParksThemeConfigContent(mADrawableSpecMap$default, mAHexColor, tabTextColor != null ? new MAColorType.MAHexColor(tabTextColor) : new MAColorType.MAIntColor(-1)));
            }
        } else {
            mapEmptyMap = null;
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration2 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        boolean zBooleanValue3 = (orionRawCmsConfiguration2 == null || (enableGeniePlusStaticBanner = orionRawCmsConfiguration2.getEnableGeniePlusStaticBanner()) == null) ? false : enableGeniePlusStaticBanner.booleanValue();
        OrionRawCmsConfiguration orionRawCmsConfiguration3 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        boolean zBooleanValue4 = (orionRawCmsConfiguration3 == null || (enablePreArrivalPlanning = orionRawCmsConfiguration3.getEnablePreArrivalPlanning()) == null) ? false : enablePreArrivalPlanning.booleanValue();
        OrionRawCmsConfiguration orionRawCmsConfiguration4 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        if (orionRawCmsConfiguration4 != null && (enablePremier = orionRawCmsConfiguration4.getEnablePremier()) != null) {
            zBooleanValue = enablePremier.booleanValue();
        }
        boolean z = zBooleanValue;
        OrionRawCmsConfiguration orionRawCmsConfiguration5 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        if (orionRawCmsConfiguration5 == null || (tipBoardBannerBackground = orionRawCmsConfiguration5.getTipBoardBannerBackground()) == null) {
            tipBoardBannerBackgroundData = null;
        } else {
            String gradientColorEnd = tipBoardBannerBackground.getGradientColorEnd();
            if (gradientColorEnd == null) {
                gradientColorEnd = "";
            }
            String gradientColorStart = tipBoardBannerBackground.getGradientColorStart();
            if (gradientColorStart == null) {
                gradientColorStart = "";
            }
            tipBoardBannerBackgroundData = new OrionTipBoardScreenContent.TipBoardBannerBackgroundData(gradientColorEnd, gradientColorStart);
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration6 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        Map<String, LightningLaneNavigationRawData> lightningLaneNavigation = orionRawCmsConfiguration6 != null ? orionRawCmsConfiguration6.getLightningLaneNavigation() : null;
        if (lightningLaneNavigation != null) {
            mapEmptyMap2 = new LinkedHashMap(MapsKt.mapCapacity(lightningLaneNavigation.size()));
            Iterator<T> it2 = lightningLaneNavigation.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                Object key2 = entry2.getKey();
                LightningLaneNavigationRawData lightningLaneNavigationRawData = (LightningLaneNavigationRawData) entry2.getValue();
                if (lightningLaneNavigationRawData == null || (deepLink = lightningLaneNavigationRawData.getDeepLink()) == null) {
                    deepLink = "";
                }
                mapEmptyMap2.put(key2, deepLink);
            }
        } else {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap2;
        OrionTipBoardScreenContent orionTipBoardScreenContent = (OrionTipBoardScreenContent) this.screenContentMapper.map(tipBoardContentV2);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new Result.Success(orionTipBoardScreenContent.copy(((-67108865) & 1) != 0 ? orionTipBoardScreenContent.ptrStates : null, ((-67108865) & 2) != 0 ? orionTipBoardScreenContent.locationStates : null, ((-67108865) & 4) != 0 ? orionTipBoardScreenContent.entitlementOfferGroupsContent : null, ((-67108865) & 8) != 0 ? orionTipBoardScreenContent.changeLocationCta : null, ((-67108865) & 16) != 0 ? orionTipBoardScreenContent.editSelections : null, ((-67108865) & 32) != 0 ? orionTipBoardScreenContent.noPreferredExperiences : null, ((-67108865) & 64) != 0 ? orionTipBoardScreenContent.itemAccessibility : null, ((-67108865) & Gestures.TYPE_LONG_PRESS) != 0 ? orionTipBoardScreenContent.experienceLoader : null, ((-67108865) & 256) != 0 ? orionTipBoardScreenContent.onboardingSuggestionBox : null, ((-67108865) & 512) != 0 ? orionTipBoardScreenContent.standByOffer : null, ((-67108865) & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionTipBoardScreenContent.nextShowOffer : null, ((-67108865) & 2048) != 0 ? orionTipBoardScreenContent.virtualQueueOffer : null, ((-67108865) & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionTipBoardScreenContent.eaOffer : null, ((-67108865) & 8192) != 0 ? orionTipBoardScreenContent.flexOffer : null, ((-67108865) & 16384) != 0 ? orionTipBoardScreenContent.mobileOrderOffer : null, ((-67108865) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionTipBoardScreenContent.walkUpOffer : null, ((-67108865) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionTipBoardScreenContent.dineReservationOffer : null, ((-67108865) & 131072) != 0 ? orionTipBoardScreenContent.closedExperienceStates : null, ((-67108865) & 262144) != 0 ? orionTipBoardScreenContent.entitlements : null, ((-67108865) & 524288) != 0 ? orionTipBoardScreenContent.moreExperiencesSection : null, ((-67108865) & 1048576) != 0 ? orionTipBoardScreenContent.unavailableExperiencesSection : null, ((-67108865) & 2097152) != 0 ? orionTipBoardScreenContent.noExperiencesAvailableInfo : null, ((-67108865) & 4194304) != 0 ? orionTipBoardScreenContent.legalDisclaimer : null, ((-67108865) & 8388608) != 0 ? orionTipBoardScreenContent.experienceLoadError : null, ((-67108865) & 16777216) != 0 ? orionTipBoardScreenContent.backToTopCta : null, ((-67108865) & 33554432) != 0 ? orionTipBoardScreenContent.changeLocationModalTitle : null, ((-67108865) & 67108864) != 0 ? orionTipBoardScreenContent.parksThemeConfig : mapEmptyMap, ((-67108865) & 134217728) != 0 ? orionTipBoardScreenContent.bannerContent : null, ((-67108865) & 268435456) != 0 ? orionTipBoardScreenContent.bannerContentUnavailable : null, ((-67108865) & 536870912) != 0 ? orionTipBoardScreenContent.bannerContentNotPurchased : null, ((-67108865) & 1073741824) != 0 ? orionTipBoardScreenContent.bannerContentNotPurchasedWithPrice : null, ((-67108865) & Integer.MIN_VALUE) != 0 ? orionTipBoardScreenContent.bannerContentUnavailableNotPurchased : null, (6625 & 1) != 0 ? orionTipBoardScreenContent.tipBoardGeniePlusBannerStates : null, (6625 & 2) != 0 ? orionTipBoardScreenContent.isGeniePlusStaticBannerEnabled : zBooleanValue3, (6625 & 4) != 0 ? orionTipBoardScreenContent.isEnablePreArrivalPlanning : zBooleanValue4, (6625 & 8) != 0 ? orionTipBoardScreenContent.isEnablePremier : z, (6625 & 16) != 0 ? orionTipBoardScreenContent.lightningLaneNavigation : map, (6625 & 32) != 0 ? orionTipBoardScreenContent.tipBoardHalfStackContent : null, (6625 & 64) != 0 ? orionTipBoardScreenContent.tipBoardBannerV2Content : null, (6625 & Gestures.TYPE_LONG_PRESS) != 0 ? orionTipBoardScreenContent.lightningLaneToggle : null, (6625 & 256) != 0 ? orionTipBoardScreenContent.tipBoardBundleBannerContent : null, (6625 & 512) != 0 ? orionTipBoardScreenContent.tipBoardBannerBackgroundColor : tipBoardBannerBackgroundData, (6625 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionTipBoardScreenContent.isBRCBrandingDisplayed : zBooleanValue2, (6625 & 2048) != 0 ? orionTipBoardScreenContent.tipBoardBrcContent : null, (6625 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionTipBoardScreenContent.screenTitle : null));
    }
}
