package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u00070\u0003j\u0002`\b¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u00070\u0003j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;", "documentDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "configDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonScreenContent;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCommonContentRepositoryImpl implements OrionCommonContentRepository {

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> documentDao;

    @Inject
    public OrionCommonContentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        this.documentDao = magicAccessDynamicData;
        this.configDao = magicAccessDynamicData2;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository
    @Nullable
    public Object getContent(@NotNull Continuation<? super Result<OrionCommonScreenContent>> continuation) {
        CommonContent common;
        CommonContent.LoaderDocument loader;
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (loader = common.getLoader()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "loader", (String) null, 4, (DefaultConstructorMarker) null));
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new Result.Success(new OrionCommonScreenContent(new OrionGeneralLoaderContent(companion.toAccessibilityText(loader.getText(), loader.getTextAccessibility()), companion.toAccessibilityText(loader.getElapsedLoadingMessage(), loader.getElapsedLoadingMessageAccessibility()), orionRawCmsConfiguration != null ? orionRawCmsConfiguration.getLoaderMessageThresholdInSeconds() : null)));
    }
}
