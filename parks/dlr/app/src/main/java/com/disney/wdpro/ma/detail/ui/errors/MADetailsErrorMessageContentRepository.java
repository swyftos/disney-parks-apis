package com.disney.wdpro.ma.detail.ui.errors;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;", "", "getGeneralErrorContent", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessage;", "getCancelEntitlementsFailureErrorContent", "getEntitlementDetailsFailureErrorContent", "getEntitlementInformationOutOfDateErrorContent", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MADetailsErrorMessageContentRepository {
    @NotNull
    MADetailsErrorMessage getCancelEntitlementsFailureErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    @NotNull
    MADetailsErrorMessage getEntitlementDetailsFailureErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    @NotNull
    MADetailsErrorMessage getEntitlementInformationOutOfDateErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    @NotNull
    MADetailsErrorMessage getGeneralErrorContent() throws MADetailsDocumentFieldsNotFoundException;
}
