package com.go.disney.disneycruise.unity.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.ix.asset.domain.model.Progress;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DuaInterstitialActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "duaAssetManager", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "resourceProvider", "<init>", "(Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "", "skipFeatureCheck", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "requestAssetsWithProgress", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "Landroidx/lifecycle/MutableLiveData;", "", "_timeRemaining", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "getTimeRemaining", "()Landroidx/lifecycle/LiveData;", "timeRemaining", "Companion", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DuaInterstitialActivityViewModel extends ViewModel {
    private final MutableLiveData<String> _timeRemaining;
    private final DuaAssetManager duaAssetManager;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final ResourceProvider resourceProvider;

    public DuaInterstitialActivityViewModel(DuaAssetManager duaAssetManager, NetworkConnectionHelper networkConnectionHelper, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(duaAssetManager, "duaAssetManager");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.duaAssetManager = duaAssetManager;
        this.networkConnectionHelper = networkConnectionHelper;
        this.resourceProvider = resourceProvider;
        this._timeRemaining = new MutableLiveData<>();
    }

    public final LiveData<String> getTimeRemaining() {
        return this._timeRemaining;
    }

    public final Object requestAssetsWithProgress(boolean z, Continuation<? super Flow<? extends Progress>> continuation) {
        return this.duaAssetManager.requestAssetsWithProgress(z, continuation);
    }
}
