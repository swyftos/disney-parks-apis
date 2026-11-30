package com.disney.wdpro.mmdp.data.repositories.content.common;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.model.content.MmdpErrorMessage;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpErrorMessagesContentRepository;", "", "getNoOneSelectedError", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpErrorMessage;", "getGeneralErrorContent", "getWeakOrNoConnectivityError", "getCantChangeThemeError", "getFailToAddToWalletError", "getNotAllGuestWereAbleToBeLoadedError", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpErrorMessagesContentRepository {
    MmdpErrorMessage getCantChangeThemeError() throws MmdpDocumentFieldsNotFoundException;

    MmdpErrorMessage getFailToAddToWalletError() throws MmdpDocumentFieldsNotFoundException;

    MmdpErrorMessage getGeneralErrorContent() throws MmdpDocumentFieldsNotFoundException;

    MmdpErrorMessage getNoOneSelectedError() throws MmdpDocumentFieldsNotFoundException;

    MmdpErrorMessage getNotAllGuestWereAbleToBeLoadedError() throws MmdpDocumentFieldsNotFoundException;

    MmdpErrorMessage getWeakOrNoConnectivityError() throws MmdpDocumentFieldsNotFoundException;
}
