package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierHalfStackRawData;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditionsRepository;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper.PamHalfStackRawDataDocumentProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R$\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditionsRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProvider;", "pamDocumentProvider", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl$PamOneClickHalfStackRawData;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProvider;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "PamOneClickHalfStackRawData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickTermsAndConditionsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickTermsAndConditionsRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,45:1\n27#2,2:46\n29#2,3:52\n138#3,4:48\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickTermsAndConditionsRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl\n*L\n28#1:46,2\n28#1:52,3\n39#1:48,4\n*E\n"})
public final class OrionPamOneClickTermsAndConditionsRepositoryImpl implements OrionPamOneClickTermsAndConditionsRepository {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions> mapper;

    @NotNull
    private final PamHalfStackRawDataDocumentProvider pamDocumentProvider;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl$PamOneClickHalfStackRawData;", "", "preArrivalHalfStackRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "premierHalfStackRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierHalfStackRawData;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierHalfStackRawData;)V", "getPreArrivalHalfStackRawData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "getPremierHalfStackRawData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierHalfStackRawData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamOneClickHalfStackRawData {
        public static final int $stable = 8;

        @Nullable
        private final HalfStackRawData preArrivalHalfStackRawData;

        @Nullable
        private final PremierHalfStackRawData premierHalfStackRawData;

        public PamOneClickHalfStackRawData(@Nullable HalfStackRawData halfStackRawData, @Nullable PremierHalfStackRawData premierHalfStackRawData) {
            this.preArrivalHalfStackRawData = halfStackRawData;
            this.premierHalfStackRawData = premierHalfStackRawData;
        }

        public static /* synthetic */ PamOneClickHalfStackRawData copy$default(PamOneClickHalfStackRawData pamOneClickHalfStackRawData, HalfStackRawData halfStackRawData, PremierHalfStackRawData premierHalfStackRawData, int i, Object obj) {
            if ((i & 1) != 0) {
                halfStackRawData = pamOneClickHalfStackRawData.preArrivalHalfStackRawData;
            }
            if ((i & 2) != 0) {
                premierHalfStackRawData = pamOneClickHalfStackRawData.premierHalfStackRawData;
            }
            return pamOneClickHalfStackRawData.copy(halfStackRawData, premierHalfStackRawData);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final HalfStackRawData getPreArrivalHalfStackRawData() {
            return this.preArrivalHalfStackRawData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PremierHalfStackRawData getPremierHalfStackRawData() {
            return this.premierHalfStackRawData;
        }

        @NotNull
        public final PamOneClickHalfStackRawData copy(@Nullable HalfStackRawData preArrivalHalfStackRawData, @Nullable PremierHalfStackRawData premierHalfStackRawData) {
            return new PamOneClickHalfStackRawData(preArrivalHalfStackRawData, premierHalfStackRawData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamOneClickHalfStackRawData)) {
                return false;
            }
            PamOneClickHalfStackRawData pamOneClickHalfStackRawData = (PamOneClickHalfStackRawData) other;
            return Intrinsics.areEqual(this.preArrivalHalfStackRawData, pamOneClickHalfStackRawData.preArrivalHalfStackRawData) && Intrinsics.areEqual(this.premierHalfStackRawData, pamOneClickHalfStackRawData.premierHalfStackRawData);
        }

        @Nullable
        public final HalfStackRawData getPreArrivalHalfStackRawData() {
            return this.preArrivalHalfStackRawData;
        }

        @Nullable
        public final PremierHalfStackRawData getPremierHalfStackRawData() {
            return this.premierHalfStackRawData;
        }

        public int hashCode() {
            HalfStackRawData halfStackRawData = this.preArrivalHalfStackRawData;
            int iHashCode = (halfStackRawData == null ? 0 : halfStackRawData.hashCode()) * 31;
            PremierHalfStackRawData premierHalfStackRawData = this.premierHalfStackRawData;
            return iHashCode + (premierHalfStackRawData != null ? premierHalfStackRawData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PamOneClickHalfStackRawData(preArrivalHalfStackRawData=" + this.preArrivalHalfStackRawData + ", premierHalfStackRawData=" + this.premierHalfStackRawData + ")";
        }
    }

    @Inject
    public OrionPamOneClickTermsAndConditionsRepositoryImpl(@NotNull PamHalfStackRawDataDocumentProvider pamHalfStackRawDataDocumentProvider, @NotNull ModelMapper<PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(pamHalfStackRawDataDocumentProvider, "pamDocumentProvider");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.pamDocumentProvider = pamHalfStackRawDataDocumentProvider;
        this.mapper = modelMapper;
        this.crashHelper = oVar;
    }

    @NotNull
    public Result<OrionPamOneClickTermsAndConditions> getContent() {
        o oVar = this.crashHelper;
        try {
            try {
                return new Result.Success((OrionPamOneClickTermsAndConditions) this.mapper.map(new PamOneClickHalfStackRawData(this.pamDocumentProvider.getPreArrivalHalfStackRawData(), this.pamDocumentProvider.getPremierImportantDetailsDocumentRawData())));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }
}
