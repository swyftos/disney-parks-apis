package com.disney.wdpro.ma.das.ui.errors;

import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;", "", "getGeneralErrorMessage", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "getFdsPartyRetrievalError", "getCreateDasBookingError", "getExperienceAvailabilityError", "getCancelEntitlementsFailureError", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface DasErrorMessageContentRepository {
    @NotNull
    DasErrorMessage getCancelEntitlementsFailureError() throws DasDocumentFieldsNotFoundException;

    @NotNull
    DasErrorMessage getCreateDasBookingError() throws DasDocumentFieldsNotFoundException;

    @NotNull
    DasErrorMessage getExperienceAvailabilityError() throws DasDocumentFieldsNotFoundException;

    @NotNull
    DasErrorMessage getFdsPartyRetrievalError() throws DasDocumentFieldsNotFoundException;

    @NotNull
    DasErrorMessage getGeneralErrorMessage();
}
