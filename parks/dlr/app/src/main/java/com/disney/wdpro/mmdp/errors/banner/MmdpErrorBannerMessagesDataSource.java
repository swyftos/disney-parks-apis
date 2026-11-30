package com.disney.wdpro.mmdp.errors.banner;

import com.disney.wdpro.ma.support.banner.BannerContent;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpErrorMessage;
import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\f\u0010\n\u001a\u00020\b*\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "errorMessagesContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpErrorMessagesContentRepository;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpErrorMessagesContentRepository;)V", "getBannerContentForMessageType", "Lcom/disney/wdpro/ma/support/banner/BannerContent;", "errorType", "toBannerErrorContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpErrorMessage;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpErrorBannerMessagesDataSource implements BannerMessagesDataSource<MmdpUiErrors> {

    @NotNull
    private final MmdpErrorMessagesContentRepository errorMessagesContentRepository;

    @Inject
    public MmdpErrorBannerMessagesDataSource(@NotNull MmdpErrorMessagesContentRepository mmdpErrorMessagesContentRepository) {
        Intrinsics.checkNotNullParameter(mmdpErrorMessagesContentRepository, "errorMessagesContentRepository");
        this.errorMessagesContentRepository = mmdpErrorMessagesContentRepository;
    }

    private final BannerContent toBannerErrorContent(MmdpErrorMessage mmdpErrorMessage) {
        return new BannerContent(mmdpErrorMessage.getTitle(), mmdpErrorMessage.getMessage());
    }

    @NotNull
    public BannerContent getBannerContentForMessageType(@NotNull MmdpUiErrors errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (errorType instanceof MmdpUiErrors.NoGuestSelected) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getNoOneSelectedError());
        }
        if (errorType instanceof MmdpUiErrors.ConnectionError) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getWeakOrNoConnectivityError());
        }
        if (errorType instanceof MmdpUiErrors.CantChangeDesign) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getCantChangeThemeError());
        }
        if (errorType instanceof MmdpUiErrors.FailToAddToWallet) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getFailToAddToWalletError());
        }
        return errorType instanceof MmdpUiErrors.SomePassesHaveErrors ? toBannerErrorContent(this.errorMessagesContentRepository.getNotAllGuestWereAbleToBeLoadedError()) : toBannerErrorContent(this.errorMessagesContentRepository.getGeneralErrorContent());
    }
}
