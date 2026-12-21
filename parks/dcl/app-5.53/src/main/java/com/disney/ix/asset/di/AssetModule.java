package com.disney.ix.asset.di;

import android.app.DownloadManager;
import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.data.provider.ActivePathProvider;
import com.disney.ix.asset.domain.provider.PathProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/ix/asset/di/AssetModule;", "", "<init>", "()V", "bindsActivePathProvider", "Lcom/disney/ix/asset/domain/provider/PathProvider;", "context", "Landroid/content/Context;", "providesDownloadManager", "Landroid/app/DownloadManager;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class AssetModule {
    @Provides
    public final PathProvider bindsActivePathProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ActivePathProvider(context);
    }

    @Provides
    public final DownloadManager providesDownloadManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("download");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        return (DownloadManager) systemService;
    }
}
