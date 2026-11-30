package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProviderImpl;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProviderListener;", "callback", "", "getMapDetailsContract", "(Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProviderListener;)V", "Lco/i;", "mapContract", "updateMapContract", "(Lco/i;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "_mapDetailContract", "Lco/i;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderMapDetailsProviderImpl implements RecommenderMapDetailsProvider {
    public static final int $stable = 8;

    @NotNull
    private co.i _mapDetailContract;

    @NotNull
    private final Context context;

    @Inject
    public RecommenderMapDetailsProviderImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._mapDetailContract = new co.i((List) null, (co.j) null, (co.h) null, (co.a) null, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider
    public void getMapDetailsContract(@NotNull RecommenderMapDetailsProviderListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onChange(this._mapDetailContract);
    }

    public final void updateMapContract(@NotNull co.i mapContract) {
        Intrinsics.checkNotNullParameter(mapContract, "mapContract");
        this._mapDetailContract = mapContract;
    }
}
