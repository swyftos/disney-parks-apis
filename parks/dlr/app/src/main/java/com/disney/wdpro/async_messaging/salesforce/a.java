package com.disney.wdpro.async_messaging.salesforce;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/async_messaging/salesforce/s;", "viewModel", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/s;)V", "Landroidx/lifecycle/e0;", "owner", "", "onDestroy", "(Landroidx/lifecycle/e0;)V", "Lcom/disney/wdpro/async_messaging/salesforce/s;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    @NotNull
    private final s viewModel;

    public a(@NotNull s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "viewModel");
        this.viewModel = sVar;
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public void onDestroy(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.viewModel.G(true);
    }

    public /* bridge */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public /* bridge */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
