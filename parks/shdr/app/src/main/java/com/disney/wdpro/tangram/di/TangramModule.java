package com.disney.wdpro.tangram.di;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl;
import com.disney.wdpro.tangram.config.manger.RemoteTangramManger;
import com.disney.wdpro.tangram.config.manger.RemoteTangramMangerImpl;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/tangram/di/TangramModule;", "", "<init>", "()V", "provideRemoteTangramApiClient", "Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "remoteTangramApiClient", "Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClientImpl;", "provideRemoteTangramManger", "Lcom/disney/wdpro/tangram/config/manger/RemoteTangramManger;", "remoteTangramManger", "Lcom/disney/wdpro/tangram/config/manger/RemoteTangramMangerImpl;", "provideTangramDataRepository", "Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;", "application", "Landroid/app/Application;", "apiClient", "provideTabFragmentViewModel", "Landroidx/lifecycle/ViewModel;", "repository", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramModule {
    @Singleton
    public final RemoteTangramApiClient provideRemoteTangramApiClient(ProxyFactory proxyFactory, RemoteTangramApiClientImpl remoteTangramApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(remoteTangramApiClient, "remoteTangramApiClient");
        Object objCreateProxy = proxyFactory.createProxy(remoteTangramApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RemoteTangramApiClient) objCreateProxy;
    }

    @Singleton
    public final RemoteTangramManger provideRemoteTangramManger(ProxyFactory proxyFactory, RemoteTangramMangerImpl remoteTangramManger) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(remoteTangramManger, "remoteTangramManger");
        Object objCreateProxy = proxyFactory.createProxy(remoteTangramManger);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RemoteTangramManger) objCreateProxy;
    }

    @ViewModelKey(TangramViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideTabFragmentViewModel(TangramDataRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new TangramViewModel(repository);
    }

    @Singleton
    public final TangramDataRepository provideTangramDataRepository(Application application, RemoteTangramApiClient apiClient) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
        tangramDataRepository.setApplication(application);
        tangramDataRepository.setApiClient(apiClient);
        return tangramDataRepository;
    }
}
