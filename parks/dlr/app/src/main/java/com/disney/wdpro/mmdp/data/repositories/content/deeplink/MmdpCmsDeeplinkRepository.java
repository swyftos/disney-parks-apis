package com.disney.wdpro.mmdp.data.repositories.content.deeplink;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpCmsDeeplinkRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpDeeplinkRepository;", "dynamicData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "getDeeplink", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "deeplinkId", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpCmsDeeplinkRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpCmsDeeplinkRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpCmsDeeplinkRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class MmdpCmsDeeplinkRepository implements MmdpDeeplinkRepository {

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicData;

    @Inject
    public MmdpCmsDeeplinkRepository(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicData");
        this.dynamicData = mmdpDynamicData;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository
    @NotNull
    public Result<String> getDeeplink(@NotNull String deeplinkId) {
        Intrinsics.checkNotNullParameter(deeplinkId, "deeplinkId");
        MmdpCMSDocument document = this.dynamicData.getDocument();
        Map<String, String> externalDeeplink = document != null ? document.getExternalDeeplink() : null;
        if (externalDeeplink == null || externalDeeplink.isEmpty()) {
            return new Result.Failure(new MmdpDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "externalDeeplink", null, 4, null));
        }
        String str = externalDeeplink.get(deeplinkId);
        if (str != null) {
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                return new Result.Success(str2);
            }
        }
        return new Result.Failure(new MmdpDeeplinkNotFoundException(deeplinkId));
    }
}
