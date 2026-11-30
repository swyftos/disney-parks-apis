package com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDocument;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bBa\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0014j\b\u0012\u0004\u0012\u00020\u0002`\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u001e\u0010\f\u001a\f\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "dynamicDataMultiPassDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "dynamicDataPremierDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "dynamicDataSinglePassDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl$JamGuestScreenContent;", "screenContentMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "JamGuestScreenContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJamPurchaseModalScreenContentRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJamPurchaseModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,85:1\n27#2,2:86\n29#2,3:92\n138#3,4:88\n*S KotlinDebug\n*F\n+ 1 OrionJamPurchaseModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl\n*L\n41#1:86,2\n41#1:92,3\n79#1:88,4\n*E\n"})
public final class OrionJamPurchaseModalScreenContentRepositoryImpl implements MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> {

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
    private final ModelMapper<JamGuestScreenContent, OrionJamPurchaseModalScreenContent> screenContentMapper;

    @Inject
    public OrionJamPurchaseModalScreenContentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSModifyMultiPassDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSModifyPremierDocument> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSModifySinglePassDocument> magicAccessDynamicData3, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData4, @NotNull ModelMapper<JamGuestScreenContent, OrionJamPurchaseModalScreenContent> modelMapper, @NotNull o oVar) {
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
        String text;
        String loadingScreenErrorTitle;
        String loadingScreenErrorMessage;
        CommonContent.CommonErrorBanners errorBanners;
        CommonContent.CommonErrorBanners errorBanners2;
        CommonContent.LoaderDocument loader;
        String textAccessibility;
        CommonContent.LoaderDocument loader2;
        o oVar = this.crashHelper;
        try {
            OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument = (OrionCMSModifyMultiPassDocument) this.dynamicDataMultiPassDatasource.getDocument();
            OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument = (OrionCMSModifySinglePassDocument) this.dynamicDataSinglePassDatasource.getDocument();
            OrionCMSModifyPremierDocument orionCMSModifyPremierDocument = (OrionCMSModifyPremierDocument) this.dynamicDataPremierDatasource.getDocument();
            if (orionCMSModifyPremierDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataPremierDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDynamicData.getDocument();
            CommonContent common = orionCMSDocument != null ? orionCMSDocument.getCommon() : null;
            CommonContent.PluralTemplatesRawContent pluralTemplates = common != null ? common.getPluralTemplates() : null;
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
            OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates2 = new OrionJamPurchaseModalScreenContent.PluralTemplates(guestTemplateSingular, guestTemplatePlural, pluralSuffixSingular, pluralSuffixPlural);
            String str = "Loading...";
            if (common == null || (loader2 = common.getLoader()) == null || (text = loader2.getText()) == null) {
                text = "Loading...";
            }
            if (common != null && (loader = common.getLoader()) != null && (textAccessibility = loader.getTextAccessibility()) != null) {
                str = textAccessibility;
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text, str);
            if (common == null || (errorBanners2 = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners2.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = "Error";
            }
            String str2 = loadingScreenErrorTitle;
            if (common == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorMessage = errorBanners.getLoadingScreenErrorMessage()) == null) {
                loadingScreenErrorMessage = "Something went wrong";
            }
            try {
                return new Result.Success((OrionJamPurchaseModalScreenContent) this.screenContentMapper.map(new JamGuestScreenContent(orionCMSModifyMultiPassDocument, orionCMSModifyPremierDocument, orionCMSModifySinglePassDocument, pluralTemplates2, textWithAccessibility, str2, loadingScreenErrorMessage)));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003JS\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl$JamGuestScreenContent;", "", "modifyMultiPassContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "modifyPremierContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "modifySinglePassRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "pluralTemplates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorBannerTitle", "", "errorBannerMessage", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getModifyMultiPassContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "getModifyPremierContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "getModifySinglePassRawData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "getPluralTemplates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getErrorBannerTitle", "()Ljava/lang/String;", "getErrorBannerMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamGuestScreenContent {

        @NotNull
        private final String errorBannerMessage;

        @NotNull
        private final String errorBannerTitle;

        @NotNull
        private final TextWithAccessibility loaderText;

        @Nullable
        private final OrionCMSModifyMultiPassDocument modifyMultiPassContent;

        @NotNull
        private final OrionCMSModifyPremierDocument modifyPremierContent;

        @Nullable
        private final OrionCMSModifySinglePassDocument modifySinglePassRawData;

        @NotNull
        private final OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates;

        public JamGuestScreenContent(@Nullable OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument, @NotNull OrionCMSModifyPremierDocument orionCMSModifyPremierDocument, @Nullable OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument, @NotNull OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(orionCMSModifyPremierDocument, "modifyPremierContent");
            Intrinsics.checkNotNullParameter(pluralTemplates, "pluralTemplates");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
            Intrinsics.checkNotNullParameter(str, "errorBannerTitle");
            Intrinsics.checkNotNullParameter(str2, "errorBannerMessage");
            this.modifyMultiPassContent = orionCMSModifyMultiPassDocument;
            this.modifyPremierContent = orionCMSModifyPremierDocument;
            this.modifySinglePassRawData = orionCMSModifySinglePassDocument;
            this.pluralTemplates = pluralTemplates;
            this.loaderText = textWithAccessibility;
            this.errorBannerTitle = str;
            this.errorBannerMessage = str2;
        }

        public static /* synthetic */ JamGuestScreenContent copy$default(JamGuestScreenContent jamGuestScreenContent, OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument, OrionCMSModifyPremierDocument orionCMSModifyPremierDocument, OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument, OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates, TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionCMSModifyMultiPassDocument = jamGuestScreenContent.modifyMultiPassContent;
            }
            if ((i & 2) != 0) {
                orionCMSModifyPremierDocument = jamGuestScreenContent.modifyPremierContent;
            }
            if ((i & 4) != 0) {
                orionCMSModifySinglePassDocument = jamGuestScreenContent.modifySinglePassRawData;
            }
            if ((i & 8) != 0) {
                pluralTemplates = jamGuestScreenContent.pluralTemplates;
            }
            if ((i & 16) != 0) {
                textWithAccessibility = jamGuestScreenContent.loaderText;
            }
            if ((i & 32) != 0) {
                str = jamGuestScreenContent.errorBannerTitle;
            }
            if ((i & 64) != 0) {
                str2 = jamGuestScreenContent.errorBannerMessage;
            }
            String str3 = str;
            String str4 = str2;
            TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
            OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument2 = orionCMSModifySinglePassDocument;
            return jamGuestScreenContent.copy(orionCMSModifyMultiPassDocument, orionCMSModifyPremierDocument, orionCMSModifySinglePassDocument2, pluralTemplates, textWithAccessibility2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionCMSModifyMultiPassDocument getModifyMultiPassContent() {
            return this.modifyMultiPassContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionCMSModifyPremierDocument getModifyPremierContent() {
            return this.modifyPremierContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionCMSModifySinglePassDocument getModifySinglePassRawData() {
            return this.modifySinglePassRawData;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionJamPurchaseModalScreenContent.PluralTemplates getPluralTemplates() {
            return this.pluralTemplates;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getLoaderText() {
            return this.loaderText;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getErrorBannerTitle() {
            return this.errorBannerTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getErrorBannerMessage() {
            return this.errorBannerMessage;
        }

        @NotNull
        public final JamGuestScreenContent copy(@Nullable OrionCMSModifyMultiPassDocument modifyMultiPassContent, @NotNull OrionCMSModifyPremierDocument modifyPremierContent, @Nullable OrionCMSModifySinglePassDocument modifySinglePassRawData, @NotNull OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates, @NotNull TextWithAccessibility loaderText, @NotNull String errorBannerTitle, @NotNull String errorBannerMessage) {
            Intrinsics.checkNotNullParameter(modifyPremierContent, "modifyPremierContent");
            Intrinsics.checkNotNullParameter(pluralTemplates, "pluralTemplates");
            Intrinsics.checkNotNullParameter(loaderText, "loaderText");
            Intrinsics.checkNotNullParameter(errorBannerTitle, "errorBannerTitle");
            Intrinsics.checkNotNullParameter(errorBannerMessage, "errorBannerMessage");
            return new JamGuestScreenContent(modifyMultiPassContent, modifyPremierContent, modifySinglePassRawData, pluralTemplates, loaderText, errorBannerTitle, errorBannerMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamGuestScreenContent)) {
                return false;
            }
            JamGuestScreenContent jamGuestScreenContent = (JamGuestScreenContent) other;
            return Intrinsics.areEqual(this.modifyMultiPassContent, jamGuestScreenContent.modifyMultiPassContent) && Intrinsics.areEqual(this.modifyPremierContent, jamGuestScreenContent.modifyPremierContent) && Intrinsics.areEqual(this.modifySinglePassRawData, jamGuestScreenContent.modifySinglePassRawData) && Intrinsics.areEqual(this.pluralTemplates, jamGuestScreenContent.pluralTemplates) && Intrinsics.areEqual(this.loaderText, jamGuestScreenContent.loaderText) && Intrinsics.areEqual(this.errorBannerTitle, jamGuestScreenContent.errorBannerTitle) && Intrinsics.areEqual(this.errorBannerMessage, jamGuestScreenContent.errorBannerMessage);
        }

        @NotNull
        public final String getErrorBannerMessage() {
            return this.errorBannerMessage;
        }

        @NotNull
        public final String getErrorBannerTitle() {
            return this.errorBannerTitle;
        }

        @NotNull
        public final TextWithAccessibility getLoaderText() {
            return this.loaderText;
        }

        @Nullable
        public final OrionCMSModifyMultiPassDocument getModifyMultiPassContent() {
            return this.modifyMultiPassContent;
        }

        @NotNull
        public final OrionCMSModifyPremierDocument getModifyPremierContent() {
            return this.modifyPremierContent;
        }

        @Nullable
        public final OrionCMSModifySinglePassDocument getModifySinglePassRawData() {
            return this.modifySinglePassRawData;
        }

        @NotNull
        public final OrionJamPurchaseModalScreenContent.PluralTemplates getPluralTemplates() {
            return this.pluralTemplates;
        }

        public int hashCode() {
            OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument = this.modifyMultiPassContent;
            int iHashCode = (((orionCMSModifyMultiPassDocument == null ? 0 : orionCMSModifyMultiPassDocument.hashCode()) * 31) + this.modifyPremierContent.hashCode()) * 31;
            OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument = this.modifySinglePassRawData;
            return ((((((((iHashCode + (orionCMSModifySinglePassDocument != null ? orionCMSModifySinglePassDocument.hashCode() : 0)) * 31) + this.pluralTemplates.hashCode()) * 31) + this.loaderText.hashCode()) * 31) + this.errorBannerTitle.hashCode()) * 31) + this.errorBannerMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamGuestScreenContent(modifyMultiPassContent=" + this.modifyMultiPassContent + ", modifyPremierContent=" + this.modifyPremierContent + ", modifySinglePassRawData=" + this.modifySinglePassRawData + ", pluralTemplates=" + this.pluralTemplates + ", loaderText=" + this.loaderText + ", errorBannerTitle=" + this.errorBannerTitle + ", errorBannerMessage=" + this.errorBannerMessage + ")";
        }

        public /* synthetic */ JamGuestScreenContent(OrionCMSModifyMultiPassDocument orionCMSModifyMultiPassDocument, OrionCMSModifyPremierDocument orionCMSModifyPremierDocument, OrionCMSModifySinglePassDocument orionCMSModifySinglePassDocument, OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates, TextWithAccessibility textWithAccessibility, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionCMSModifyMultiPassDocument, orionCMSModifyPremierDocument, orionCMSModifySinglePassDocument, (i & 8) != 0 ? new OrionJamPurchaseModalScreenContent.PluralTemplates(null, null, null, null, 15, null) : pluralTemplates, (i & 16) != 0 ? new TextWithAccessibility("Loading...", "Loading...") : textWithAccessibility, (i & 32) != 0 ? "Error" : str, (i & 64) != 0 ? "Something went wrong" : str2);
        }
    }
}
