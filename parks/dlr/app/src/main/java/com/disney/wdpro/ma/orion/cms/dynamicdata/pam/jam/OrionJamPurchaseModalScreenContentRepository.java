package com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Ba\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0014j\b\u0012\u0004\u0012\u00020\u0002`\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u001e\u0010\f\u001a\f\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "dynamicDataMultiPassDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "dynamicDataPremierDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "dynamicDataSinglePassDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl$JamGuestScreenContent;", "screenContentMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJamPurchaseModalScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJamPurchaseModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepository\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,72:1\n27#2,2:73\n29#2,3:79\n138#3,4:75\n*S KotlinDebug\n*F\n+ 1 OrionJamPurchaseModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepository\n*L\n30#1:73,2\n30#1:79,3\n66#1:75,4\n*E\n"})
public final class OrionJamPurchaseModalScreenContentRepository implements MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSModifyMultiPassDocument> dynamicDataMultiPassDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSModifyPremierDocument> dynamicDataPremierDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSModifySinglePassDocument> dynamicDataSinglePassDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> orionCmsDynamicData;

    @NotNull
    private final ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent> screenContentMapper;

    @Inject
    public OrionJamPurchaseModalScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSModifyMultiPassDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSModifyPremierDocument> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSModifySinglePassDocument> magicAccessDynamicData3, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData4, @NotNull ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataMultiPassDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "dynamicDataPremierDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "dynamicDataSinglePassDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData4, "orionCmsDynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dynamicDataMultiPassDatasource = magicAccessDynamicData;
        this.dynamicDataPremierDatasource = magicAccessDynamicData2;
        this.dynamicDataSinglePassDatasource = magicAccessDynamicData3;
        this.orionCmsDynamicData = magicAccessDynamicData4;
        this.screenContentMapper = modelMapper;
        this.crashHelper = oVar;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionJamPurchaseModalScreenContent>> continuation) {
        String guestTemplateSingular;
        String guestTemplatePlural;
        String pluralSuffixSingular;
        String pluralSuffixPlural;
        CommonContent common;
        o oVar = this.crashHelper;
        try {
            OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument = (OrionCMSModifyMultiPassDocument) this.dynamicDataMultiPassDatasource.getDocument();
            CommonContent.PluralTemplatesRawContent pluralTemplates = null;
            if (orionCMSModifyMultiPassDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataMultiPassDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            OrionCMSModifyPremierDocument orionCMSModifyPremierDocument = (OrionCMSModifyPremierDocument) this.dynamicDataPremierDatasource.getDocument();
            if (orionCMSModifyPremierDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataPremierDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument = (OrionCMSModifySinglePassDocument) this.dynamicDataSinglePassDatasource.getDocument();
            if (orionCMSModifySinglePassDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataSinglePassDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDynamicData.getDocument();
            if (orionCMSDocument != null && (common = orionCMSDocument.getCommon()) != null) {
                pluralTemplates = common.getPluralTemplates();
            }
            if (pluralTemplates == null || (guestTemplateSingular = pluralTemplates.getGuestTemplateSingular()) == null) {
                guestTemplateSingular = OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_GUEST_TEMPLATE_SINGULAR;
            }
            if (pluralTemplates == null || (guestTemplatePlural = pluralTemplates.getGuestTemplatePlural()) == null) {
                guestTemplatePlural = OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_GUEST_TEMPLATE_PLURAL;
            }
            if (pluralTemplates == null || (pluralSuffixSingular = pluralTemplates.getPluralSuffixSingular()) == null) {
                pluralSuffixSingular = "";
            }
            if (pluralTemplates == null || (pluralSuffixPlural = pluralTemplates.getPluralSuffixPlural()) == null) {
                pluralSuffixPlural = OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL;
            }
            try {
                return new Result.Success((OrionJamPurchaseModalScreenContent) this.screenContentMapper.map(new OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent(orionCMSModifyMultiPassDocument, orionCMSModifyPremierDocument, orionCMSModifySinglePassDocument, new OrionJamPurchaseModalScreenContent.PluralTemplates(guestTemplateSingular, guestTemplatePlural, pluralSuffixSingular, pluralSuffixPlural), null, null, null, 112, null)));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }
}
