package com.disney.wdpro.mmdp.data.repositories.content.manage;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentManagePassesScreen;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentCachedRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentRepository;", "dynamicData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getManagePassesScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePassesContentCachedRepository implements MmdpManagePassesContentRepository {

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicData;

    @NotNull
    private final ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent> mapper;

    @Inject
    public MmdpManagePassesContentCachedRepository(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, @NotNull ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicData = mmdpDynamicData;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentRepository
    @NotNull
    public Result<MmdpManagePassesScreenContent> getManagePassesScreenContent() throws NoWhenBranchMatchedException {
        MmdpDocumentCommon common;
        MmdpDocumentManagePassesScreen managePasses;
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (common = document.getCommon()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "common", null, 4, null));
        }
        MmdpCMSDocument document2 = this.dynamicData.getDocument();
        if (document2 == null || (managePasses = document2.getManagePasses()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "managePasses", null, 4, null));
        }
        MmdpDocumentValidation.ValidationResult validationResultPlus = common.isValid().plus(managePasses.isValid());
        if (Intrinsics.areEqual(validationResultPlus, MmdpDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            return new Result.Success(this.mapper.map(new MmdpManagePassesDynamicContent(common, managePasses)));
        }
        if (validationResultPlus instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultPlus).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
