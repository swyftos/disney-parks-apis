package com.disney.wdpro.ma.das.ui.errors;

import android.content.Context;
import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.PrimaryGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepositoryImpl;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;", "documentDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDynamicData;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Landroid/content/Context;)V", "getCreateDasBookingError", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "getExperienceAvailabilityError", "getGeneralErrorMessage", "getFdsPartyRetrievalError", "getCancelEntitlementsFailureError", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasErrorMessageContentRepositoryImpl implements DasErrorMessageContentRepository {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> documentDao;

    @Inject
    public DasErrorMessageContentRepositoryImpl(@NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        Intrinsics.checkNotNullParameter(context, "context");
        this.documentDao = magicAccessDynamicData;
        this.context = context;
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository
    @NotNull
    public DasErrorMessage getCancelEntitlementsFailureError() throws DasDocumentFieldsNotFoundException {
        CancelParty cancelParty;
        CancelParty.ErrorBanners errorBanners;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.documentDao.getDocument();
        if (dasCMSDocument == null || (cancelParty = dasCMSDocument.getCancelParty()) == null || (errorBanners = cancelParty.getErrorBanners()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new DasErrorMessage(errorBanners.getCancelFailureTitle(), errorBanners.getCancelFailureMessage());
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository
    @NotNull
    public DasErrorMessage getCreateDasBookingError() throws DasDocumentFieldsNotFoundException {
        Review review;
        Review.ErrorBanners errorBanners;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.documentDao.getDocument();
        if (dasCMSDocument == null || (review = dasCMSDocument.getReview()) == null || (errorBanners = review.getErrorBanners()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new DasErrorMessage(errorBanners.getUnableToLoadSomeInformationBannerTitle(), errorBanners.getUnableToLoadSomeInformationBannerMessage());
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository
    @NotNull
    public DasErrorMessage getExperienceAvailabilityError() throws DasDocumentFieldsNotFoundException {
        Review review;
        Review.BookingNotAvailableError bookingNotAvailableError;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.documentDao.getDocument();
        if (dasCMSDocument == null || (review = dasCMSDocument.getReview()) == null || (bookingNotAvailableError = review.getBookingNotAvailableError()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "bookingNotAvailableError", null, 4, null);
        }
        return new DasErrorMessage(bookingNotAvailableError.getTitle(), bookingNotAvailableError.getDescription());
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository
    @NotNull
    public DasErrorMessage getFdsPartyRetrievalError() throws DasDocumentFieldsNotFoundException {
        PrimaryGuest primaryGuest;
        PrimaryGuest.ErrorBanners errorBanners;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.documentDao.getDocument();
        if (dasCMSDocument == null || (primaryGuest = dasCMSDocument.getPrimaryGuest()) == null || (errorBanners = primaryGuest.getErrorBanners()) == null) {
            throw new DasDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new DasErrorMessage(errorBanners.getUnableToDisplayTitle(), errorBanners.getUnableToDisplayMessage());
    }

    @Override // com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository
    @NotNull
    public DasErrorMessage getGeneralErrorMessage() {
        return new DasErrorMessage(null, this.context.getResources().getString(R.string.das_general_something_went_wrong));
    }
}
