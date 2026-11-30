package com.disney.wdpro.ma.detail.ui.errors;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;", "", "getGeneralErrorContent", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessage;", "getCancelEntitlementsFailureErrorContent", "getEntitlementDetailsFailureErrorContent", "getEntitlementInformationOutOfDateErrorContent", "ma-detail-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MADetailsErrorMessageContentRepository {
    MADetailsErrorMessage getCancelEntitlementsFailureErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    MADetailsErrorMessage getEntitlementDetailsFailureErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    MADetailsErrorMessage getEntitlementInformationOutOfDateErrorContent() throws MADetailsDocumentFieldsNotFoundException;

    MADetailsErrorMessage getGeneralErrorContent() throws MADetailsDocumentFieldsNotFoundException;
}
