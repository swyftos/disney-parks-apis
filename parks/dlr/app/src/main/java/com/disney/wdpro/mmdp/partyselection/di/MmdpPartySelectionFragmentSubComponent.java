package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentSubComponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment;", "Builder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpPartySelectionFragmentSubComponent {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentSubComponent$Builder;", "", "partySelectionModule", "module", "Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentModule;", "nfcDisabledDialogModule", "Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionNfcDialogModule;", "build", "Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentSubComponent;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        MmdpPartySelectionFragmentSubComponent build();

        @NotNull
        Builder nfcDisabledDialogModule(@NotNull MmdpPartySelectionNfcDialogModule module);

        @NotNull
        Builder partySelectionModule(@NotNull MmdpPartySelectionFragmentModule module);
    }

    void inject(@NotNull MmdpPartySelectionFragment fragment);
}
