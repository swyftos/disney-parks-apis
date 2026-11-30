package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieLegalDetailsV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierLegalDetailsRawData;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B;\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentV2;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "dynamicDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProvider;", "pamDocumentLegalDetailsProvider", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2$LegalDetail;", "screenContentMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProvider;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "getScreenContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "LegalDetail", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGenieLegalDetailsScreenContentRepositoryV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieLegalDetailsScreenContentRepositoryV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,66:1\n27#2,5:67\n*S KotlinDebug\n*F\n+ 1 OrionGenieLegalDetailsScreenContentRepositoryV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2\n*L\n35#1:67,5\n*E\n"})
public final class OrionGenieLegalDetailsScreenContentRepositoryV2 implements OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final PamDocumentLegalDetailsProvider pamDocumentLegalDetailsProvider;

    @NotNull
    private final ModelMapper<LegalDetail, OrionGenieLegalDetailsScreenContentV2> screenContentMapper;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2$LegalDetail;", "", "legalDetails", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent;", "pamLegalDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "pamHalfStackData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "pamPremierLegalDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierLegalDetailsRawData;", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierLegalDetailsRawData;)V", "getLegalDetails", "()Ljava/util/Map;", "getPamLegalDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "getPamHalfStackData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "getPamPremierLegalDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierLegalDetailsRawData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDetail {

        @NotNull
        private final Map<String, OrionGenieLegalDetailsV2RawContent> legalDetails;

        @Nullable
        private final HalfStackRawData pamHalfStackData;

        @Nullable
        private final LegalDetailsRawData pamLegalDetails;

        @Nullable
        private final PremierLegalDetailsRawData pamPremierLegalDetails;

        public LegalDetail(@NotNull Map<String, OrionGenieLegalDetailsV2RawContent> map, @Nullable LegalDetailsRawData legalDetailsRawData, @Nullable HalfStackRawData halfStackRawData, @Nullable PremierLegalDetailsRawData premierLegalDetailsRawData) {
            Intrinsics.checkNotNullParameter(map, "legalDetails");
            this.legalDetails = map;
            this.pamLegalDetails = legalDetailsRawData;
            this.pamHalfStackData = halfStackRawData;
            this.pamPremierLegalDetails = premierLegalDetailsRawData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LegalDetail copy$default(LegalDetail legalDetail, Map map, LegalDetailsRawData legalDetailsRawData, HalfStackRawData halfStackRawData, PremierLegalDetailsRawData premierLegalDetailsRawData, int i, Object obj) {
            if ((i & 1) != 0) {
                map = legalDetail.legalDetails;
            }
            if ((i & 2) != 0) {
                legalDetailsRawData = legalDetail.pamLegalDetails;
            }
            if ((i & 4) != 0) {
                halfStackRawData = legalDetail.pamHalfStackData;
            }
            if ((i & 8) != 0) {
                premierLegalDetailsRawData = legalDetail.pamPremierLegalDetails;
            }
            return legalDetail.copy(map, legalDetailsRawData, halfStackRawData, premierLegalDetailsRawData);
        }

        @NotNull
        public final Map<String, OrionGenieLegalDetailsV2RawContent> component1() {
            return this.legalDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LegalDetailsRawData getPamLegalDetails() {
            return this.pamLegalDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HalfStackRawData getPamHalfStackData() {
            return this.pamHalfStackData;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PremierLegalDetailsRawData getPamPremierLegalDetails() {
            return this.pamPremierLegalDetails;
        }

        @NotNull
        public final LegalDetail copy(@NotNull Map<String, OrionGenieLegalDetailsV2RawContent> legalDetails, @Nullable LegalDetailsRawData pamLegalDetails, @Nullable HalfStackRawData pamHalfStackData, @Nullable PremierLegalDetailsRawData pamPremierLegalDetails) {
            Intrinsics.checkNotNullParameter(legalDetails, "legalDetails");
            return new LegalDetail(legalDetails, pamLegalDetails, pamHalfStackData, pamPremierLegalDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalDetail)) {
                return false;
            }
            LegalDetail legalDetail = (LegalDetail) other;
            return Intrinsics.areEqual(this.legalDetails, legalDetail.legalDetails) && Intrinsics.areEqual(this.pamLegalDetails, legalDetail.pamLegalDetails) && Intrinsics.areEqual(this.pamHalfStackData, legalDetail.pamHalfStackData) && Intrinsics.areEqual(this.pamPremierLegalDetails, legalDetail.pamPremierLegalDetails);
        }

        @NotNull
        public final Map<String, OrionGenieLegalDetailsV2RawContent> getLegalDetails() {
            return this.legalDetails;
        }

        @Nullable
        public final HalfStackRawData getPamHalfStackData() {
            return this.pamHalfStackData;
        }

        @Nullable
        public final LegalDetailsRawData getPamLegalDetails() {
            return this.pamLegalDetails;
        }

        @Nullable
        public final PremierLegalDetailsRawData getPamPremierLegalDetails() {
            return this.pamPremierLegalDetails;
        }

        public int hashCode() {
            int iHashCode = this.legalDetails.hashCode() * 31;
            LegalDetailsRawData legalDetailsRawData = this.pamLegalDetails;
            int iHashCode2 = (iHashCode + (legalDetailsRawData == null ? 0 : legalDetailsRawData.hashCode())) * 31;
            HalfStackRawData halfStackRawData = this.pamHalfStackData;
            int iHashCode3 = (iHashCode2 + (halfStackRawData == null ? 0 : halfStackRawData.hashCode())) * 31;
            PremierLegalDetailsRawData premierLegalDetailsRawData = this.pamPremierLegalDetails;
            return iHashCode3 + (premierLegalDetailsRawData != null ? premierLegalDetailsRawData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalDetail(legalDetails=" + this.legalDetails + ", pamLegalDetails=" + this.pamLegalDetails + ", pamHalfStackData=" + this.pamHalfStackData + ", pamPremierLegalDetails=" + this.pamPremierLegalDetails + ")";
        }
    }

    @Inject
    public OrionGenieLegalDetailsScreenContentRepositoryV2(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull PamDocumentLegalDetailsProvider pamDocumentLegalDetailsProvider, @NotNull ModelMapper<LegalDetail, OrionGenieLegalDetailsScreenContentV2> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(pamDocumentLegalDetailsProvider, "pamDocumentLegalDetailsProvider");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.pamDocumentLegalDetailsProvider = pamDocumentLegalDetailsProvider;
        this.screenContentMapper = modelMapper;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionGenieLegalDetailsScreenContentV2> getScreenContent() {
        Map<String, OrionGenieLegalDetailsV2RawContent> legalDetails;
        o oVar = this.crashHelper;
        try {
            this.dynamicDataDao.refreshDocument();
            OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
            if (orionCMSGeniePlusV2Document != null && (legalDetails = orionCMSGeniePlusV2Document.getLegalDetails()) != null) {
                return legalDetails.isEmpty() ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(this.screenContentMapper.map(new LegalDetail(legalDetails, this.pamDocumentLegalDetailsProvider.getLegalDetailsData(), this.pamDocumentLegalDetailsProvider.getHalfStackData(), this.pamDocumentLegalDetailsProvider.getPremierImportantDetailsDocumentRawData())));
            }
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
