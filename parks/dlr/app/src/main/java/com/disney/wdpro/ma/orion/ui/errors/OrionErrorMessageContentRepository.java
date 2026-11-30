package com.disney.wdpro.ma.orion.ui.errors;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "", "getGeneralErrorContent", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "getPartyLimitReachedError", "partySize", "", "getEligibilityRetrievalFailureError", "getBasketCreationError", "getPartySelectionUnableToDisplayError", "getCancelEntitlementsFailureError", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionErrorMessageContentRepository {
    @NotNull
    OrionErrorMessage getBasketCreationError() throws OrionDocumentFieldsNotFoundException;

    @NotNull
    OrionErrorMessage getCancelEntitlementsFailureError() throws OrionDocumentFieldsNotFoundException;

    @NotNull
    OrionErrorMessage getEligibilityRetrievalFailureError() throws OrionDocumentFieldsNotFoundException;

    @NotNull
    OrionErrorMessage getGeneralErrorContent() throws OrionDocumentFieldsNotFoundException;

    @NotNull
    OrionErrorMessage getPartyLimitReachedError(int partySize) throws OrionDocumentFieldsNotFoundException;

    @NotNull
    OrionErrorMessage getPartySelectionUnableToDisplayError() throws OrionDocumentFieldsNotFoundException;
}
