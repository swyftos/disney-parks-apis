package com.disney.wdpro.ma.das.ui.errors.party_selection;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.SelectGuest;
import com.disney.wdpro.ma.das.ui.errors.DasDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessage;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasDynamicDataPartySelectionContentRepository;", "Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getMaxPartyMessage", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "partySize", "", "getEligibilityFailureMessage", "Companion", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDynamicDataPartySelectionContentRepository implements DasPartySelectionContentRepository {

    @NotNull
    public static final String PARTY_SIZE_PLACEHOLDER = "{max}";

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dynamicDataDao;
    public static final int $stable = 8;

    @Inject
    public DasDynamicDataPartySelectionContentRepository(@NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        this.dynamicDataDao = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository
    @NotNull
    public DasErrorMessage getEligibilityFailureMessage() throws DasDocumentFieldsNotFoundException {
        SelectGuest selectGuest;
        SelectGuest.ErrorBanners errorBanners;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicDataDao.getDocument();
        if (dasCMSDocument == null || (selectGuest = dasCMSDocument.getSelectGuest()) == null || (errorBanners = selectGuest.getErrorBanners()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "errorBanners", null, 4, null);
        }
        return new DasErrorMessage(errorBanners.getEligibilityFailureTitle(), errorBanners.getEligibilityFailureMessage());
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository
    @NotNull
    public DasErrorMessage getMaxPartyMessage(int partySize) throws DasDocumentFieldsNotFoundException {
        SelectGuest selectGuest;
        SelectGuest.ErrorBanners errorBanners;
        String maxPartySelectedMessage;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicDataDao.getDocument();
        if (dasCMSDocument == null || (selectGuest = dasCMSDocument.getSelectGuest()) == null || (errorBanners = selectGuest.getErrorBanners()) == null || (maxPartySelectedMessage = errorBanners.getMaxPartySelectedMessage()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "maxPartySelectedMessage", "maxPartySelectedMessage in errorBanners not found");
        }
        return new DasErrorMessage(null, StringsKt.replace$default(maxPartySelectedMessage, PARTY_SIZE_PLACEHOLDER, String.valueOf(partySize), false, 4, (Object) null));
    }
}
