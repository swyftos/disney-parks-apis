package com.disney.wdpro.ma.support.legal.ui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.ma.support.core.vm.ViewModelKey;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/di/MALegalDetailsFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel;", "viewModel", "Landroidx/lifecycle/r1;", "bindSampleBannerViewModel", "(Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel;)Landroidx/lifecycle/r1;", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MALegalDetailsFragmentModule {
    @ViewModelKey(MALegalDetailsViewModel.class)
    @NotNull
    public abstract r1 bindSampleBannerViewModel(@NotNull MALegalDetailsViewModel viewModel);
}
