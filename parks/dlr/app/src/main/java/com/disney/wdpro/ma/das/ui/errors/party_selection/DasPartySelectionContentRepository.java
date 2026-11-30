package com.disney.wdpro.ma.das.ui.errors.party_selection;

import com.disney.wdpro.ma.das.ui.errors.DasDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessage;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;", "", "getMaxPartyMessage", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "partySize", "", "getEligibilityFailureMessage", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface DasPartySelectionContentRepository {
    @NotNull
    DasErrorMessage getEligibilityFailureMessage() throws DasDocumentFieldsNotFoundException;

    @NotNull
    DasErrorMessage getMaxPartyMessage(int partySize) throws DasDocumentFieldsNotFoundException;
}
