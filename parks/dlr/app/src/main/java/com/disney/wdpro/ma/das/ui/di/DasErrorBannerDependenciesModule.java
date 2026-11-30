package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessage;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepository;
import com.disney.wdpro.ma.das.ui.errors.DasErrorMessageContentRepositoryImpl;
import com.disney.wdpro.ma.das.ui.errors.party_selection.DasDynamicDataPartySelectionContentRepository;
import com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0001¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/di/DasErrorBannerDependenciesModule;", "", "<init>", "()V", "provideDefaultErrorMessage", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "context", "Landroid/content/Context;", "provideDefaultErrorMessage$ma_das_ui_release", "provideErrorBannersContentRepository", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;", "errorMessagesContentRepoImpl", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepositoryImpl;", "provideErrorBannersContentRepository$ma_das_ui_release", "providePartySelectionBannerContentRepository", "Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;", "partySelectionErrorMessagesContentRepository", "Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasDynamicDataPartySelectionContentRepository;", "providePartySelectionBannerContentRepository$ma_das_ui_release", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasErrorBannerDependenciesModule {
    public static final int $stable = 0;

    @NotNull
    public final DasErrorMessage provideDefaultErrorMessage$ma_das_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DasErrorMessage(null, context.getString(R.string.das_general_something_went_wrong));
    }

    @NotNull
    public final DasErrorMessageContentRepository provideErrorBannersContentRepository$ma_das_ui_release(@NotNull DasErrorMessageContentRepositoryImpl errorMessagesContentRepoImpl) {
        Intrinsics.checkNotNullParameter(errorMessagesContentRepoImpl, "errorMessagesContentRepoImpl");
        return errorMessagesContentRepoImpl;
    }

    @NotNull
    public final DasPartySelectionContentRepository providePartySelectionBannerContentRepository$ma_das_ui_release(@NotNull DasDynamicDataPartySelectionContentRepository partySelectionErrorMessagesContentRepository) {
        Intrinsics.checkNotNullParameter(partySelectionErrorMessagesContentRepository, "partySelectionErrorMessagesContentRepository");
        return partySelectionErrorMessagesContentRepository;
    }
}
