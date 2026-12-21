package com.disney.cruise.disneycruise.di.mble;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.network.mble.MBleNASApiClient;
import com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl;
import com.disney.cruise.disneycruise.network.mble.MBleRemoteResource;
import com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Module;
import dagger.Provides;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleNASApiClientModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/MBleNASApiClientModule;", "", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "context", "Landroid/content/Context;", "<init>", "(Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/cache/GuestData;Landroid/content/Context;)V", "provideMbleUiAssemblyApiClient", "Lcom/disney/cruise/disneycruise/network/mble/MBleNASApiClient;", "provideMBleRemoteResource", "Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;", "client", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MBleNASApiClientModule {
    private final Context context;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public MBleNASApiClientModule(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, GuestData guestData, Context context) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.retrofitHelper = retrofitHelper;
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
        this.context = context;
    }

    @Provides
    public final MBleNASApiClient provideMbleUiAssemblyApiClient() {
        return new MBleNASApiClientImpl(this.retrofitHelper, this.remoteConfig, this.guestData, this.context);
    }

    @Provides
    public final MBleRemoteResource provideMBleRemoteResource(MBleNASApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new MBleRemoteResourceImpl(client);
    }
}
