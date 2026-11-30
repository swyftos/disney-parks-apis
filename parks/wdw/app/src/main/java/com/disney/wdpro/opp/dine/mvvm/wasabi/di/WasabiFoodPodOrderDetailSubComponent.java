package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/di/WasabiFoodPodOrderDetailSubComponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel;", "wasabiFoodPodViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WasabiFoodPodOrderDetailSubComponent {
    @NotNull
    k<VendedOrderDetailsViewModel> wasabiFoodPodViewModelFactory();
}
