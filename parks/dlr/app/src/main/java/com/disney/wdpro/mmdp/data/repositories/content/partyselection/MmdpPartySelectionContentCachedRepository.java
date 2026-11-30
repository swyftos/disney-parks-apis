package com.disney.wdpro.mmdp.data.repositories.content.partyselection;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAddPassesScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentEnrollPartySelection;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.AddPassesDynamicContent;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.PartySelectionDynamicContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentCachedRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "dynamicData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "partySelectionMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/PartySelectionDynamicContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "addPassesMapper", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/AddPassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getPartySelectionContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "screenVariation", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "createPartySelectionContentForWhosGettingAPass", "commonDocument", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "createPartySelectionContentForAddPasses", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionContentCachedRepository implements MmdpPartySelectionContentRepository {

    @NotNull
    private final ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> addPassesMapper;

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicData;

    @NotNull
    private final ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent> partySelectionMapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MmdpPartySelectionContentRepository.ScreenVariation.values().length];
            try {
                iArr[MmdpPartySelectionContentRepository.ScreenVariation.FIRST_TIME_ENROLLMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MmdpPartySelectionContentRepository.ScreenVariation.ADD_MORE_PASSES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MmdpPartySelectionContentCachedRepository(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, @NotNull ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent> modelMapper, @NotNull ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> modelMapper2) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "partySelectionMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "addPassesMapper");
        this.dynamicData = mmdpDynamicData;
        this.partySelectionMapper = modelMapper;
        this.addPassesMapper = modelMapper2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> createPartySelectionContentForAddPasses(MmdpDocumentCommon commonDocument) throws NoWhenBranchMatchedException {
        MmdpDocumentAddPassesScreen addPasses;
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (addPasses = document.getAddPasses()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "addPasses", null, 4, null));
        }
        MmdpDocumentValidation.ValidationResult validationResultPlus = addPasses.isValid().plus(commonDocument.isValid());
        if (Intrinsics.areEqual(validationResultPlus, MmdpDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            return new Result.Success(this.addPassesMapper.map(new AddPassesDynamicContent(addPasses, commonDocument)));
        }
        if (validationResultPlus instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultPlus).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent> createPartySelectionContentForWhosGettingAPass(MmdpDocumentCommon commonDocument) throws NoWhenBranchMatchedException {
        MmdpDocumentEnrollPartySelection enrollPartySelection;
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (enrollPartySelection = document.getEnrollPartySelection()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "enrollPartySelection", null, 4, null));
        }
        MmdpDocumentValidation.ValidationResult validationResultPlus = enrollPartySelection.isValid().plus(commonDocument.isValid());
        if (Intrinsics.areEqual(validationResultPlus, MmdpDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            return new Result.Success(this.partySelectionMapper.map(new PartySelectionDynamicContent(enrollPartySelection, commonDocument)));
        }
        if (validationResultPlus instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultPlus).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository
    @NotNull
    public Result<MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent> getPartySelectionContent(@NotNull MmdpPartySelectionContentRepository.ScreenVariation screenVariation) throws NoWhenBranchMatchedException {
        MmdpDocumentCommon common;
        Intrinsics.checkNotNullParameter(screenVariation, "screenVariation");
        MmdpCMSDocument document = this.dynamicData.getDocument();
        if (document == null || (common = document.getCommon()) == null) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "common", null, 4, null));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[screenVariation.ordinal()];
        if (i == 1) {
            return createPartySelectionContentForWhosGettingAPass(common);
        }
        if (i == 2) {
            return createPartySelectionContentForAddPasses(common);
        }
        throw new NoWhenBranchMatchedException();
    }
}
