package com.disney.wdpro.mmdp.data.repositories.content.common;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.R;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDocumentFieldsNotFoundException;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentErrorBanner;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentErrorBanners;
import com.disney.wdpro.mmdp.data.model.content.MmdpErrorMessage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpCouchbaseErrorMessageContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpErrorMessagesContentRepository;", "documentDao", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Landroid/content/Context;)V", "getNoOneSelectedError", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpErrorMessage;", "getGeneralErrorContent", "getWeakOrNoConnectivityError", "getCantChangeThemeError", "getFailToAddToWalletError", "getNotAllGuestWereAbleToBeLoadedError", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpCouchbaseErrorMessageContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpCouchbaseErrorMessageContentRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/content/common/MmdpCouchbaseErrorMessageContentRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
public final class MmdpCouchbaseErrorMessageContentRepository implements MmdpErrorMessagesContentRepository {

    @NotNull
    private final Context context;

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> documentDao;

    @Inject
    public MmdpCouchbaseErrorMessageContentRepository(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "documentDao");
        Intrinsics.checkNotNullParameter(context, "context");
        this.documentDao = mmdpDynamicData;
        this.context = context;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getCantChangeThemeError() throws MmdpDocumentFieldsNotFoundException {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner cantChangeTheme;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document == null || (errorBanners = document.getErrorBanners()) == null || (cantChangeTheme = errorBanners.getCantChangeTheme()) == null) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "cantChangeTheme", null, 4, null);
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = cantChangeTheme.isValid();
        if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        }
        return new MmdpErrorMessage(cantChangeTheme.getTitle(), cantChangeTheme.getMessage());
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getFailToAddToWalletError() throws MmdpDocumentFieldsNotFoundException {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner failToAddToWallet;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document == null || (errorBanners = document.getErrorBanners()) == null || (failToAddToWallet = errorBanners.getFailToAddToWallet()) == null) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "failToAddToWallet", null, 4, null);
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = failToAddToWallet.isValid();
        if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        }
        return new MmdpErrorMessage(failToAddToWallet.getTitle(), failToAddToWallet.getMessage());
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getGeneralErrorContent() {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner failToLoadAnything;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document != null && (errorBanners = document.getErrorBanners()) != null && (failToLoadAnything = errorBanners.getFailToLoadAnything()) != null) {
            if (!(failToLoadAnything.isValid() instanceof MmdpDocumentValidation.ValidationResult.Successful)) {
                failToLoadAnything = null;
            }
            if (failToLoadAnything != null) {
                return new MmdpErrorMessage(failToLoadAnything.getTitle(), failToLoadAnything.getMessage());
            }
        }
        return new MmdpErrorMessage(this.context.getResources().getString(R.string.mmdp_something_went_wrong_title), this.context.getResources().getString(R.string.mmdp_something_went_wrong_description));
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getNoOneSelectedError() throws MmdpDocumentFieldsNotFoundException {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner noOneSelected;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document == null || (errorBanners = document.getErrorBanners()) == null || (noOneSelected = errorBanners.getNoOneSelected()) == null) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "noOneSelected", null, 4, null);
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = noOneSelected.isValid();
        if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        }
        return new MmdpErrorMessage(noOneSelected.getTitle(), noOneSelected.getMessage());
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getNotAllGuestWereAbleToBeLoadedError() throws MmdpDocumentFieldsNotFoundException {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner notAllGuestsWereAbleToBeLoaded;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document == null || (errorBanners = document.getErrorBanners()) == null || (notAllGuestsWereAbleToBeLoaded = errorBanners.getNotAllGuestsWereAbleToBeLoaded()) == null) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "notAllGuestsWereAbleToBeLoaded", null, 4, null);
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = notAllGuestsWereAbleToBeLoaded.isValid();
        if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        }
        return new MmdpErrorMessage(notAllGuestsWereAbleToBeLoaded.getTitle(), notAllGuestsWereAbleToBeLoaded.getMessage());
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository
    @NotNull
    public MmdpErrorMessage getWeakOrNoConnectivityError() throws MmdpDocumentFieldsNotFoundException {
        MmdpDocumentErrorBanners errorBanners;
        MmdpDocumentErrorBanner weakOrNoInternetConnection;
        MmdpCMSDocument document = this.documentDao.getDocument();
        if (document == null || (errorBanners = document.getErrorBanners()) == null || (weakOrNoInternetConnection = errorBanners.getWeakOrNoInternetConnection()) == null) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "weakOrNoInternetConnection", null, 4, null);
        }
        MmdpDocumentValidation.ValidationResult validationResultIsValid = weakOrNoInternetConnection.isValid();
        if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
            throw new MmdpDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), CollectionsKt.joinToString$default(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), null, 4, null);
        }
        return new MmdpErrorMessage(weakOrNoInternetConnection.getTitle(), weakOrNoInternetConnection.getMessage());
    }
}
