package com.go.disney.disneycruise.unity.presentation.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DuaInterstitialActivityViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "duaAssetManager", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DuaInterstitialActivityViewModelFactory implements ViewModelProvider.Factory {
    private final DuaAssetManager duaAssetManager;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final ResourceProvider resourceProvider;

    @Inject
    public DuaInterstitialActivityViewModelFactory(DuaAssetManager duaAssetManager, NetworkConnectionHelper networkConnectionHelper, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(duaAssetManager, "duaAssetManager");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.duaAssetManager = duaAssetManager;
        this.networkConnectionHelper = networkConnectionHelper;
        this.resourceProvider = resourceProvider;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(DuaInterstitialActivityViewModel.class)) {
            return new DuaInterstitialActivityViewModel(this.duaAssetManager, this.networkConnectionHelper, this.resourceProvider);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
