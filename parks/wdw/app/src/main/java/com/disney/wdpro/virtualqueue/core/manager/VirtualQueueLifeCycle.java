package com.disney.wdpro.virtualqueue.core.manager;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueLifeCycle;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lim0/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lim0/a;)V", "Landroidx/lifecycle/e0;", "owner", "", "onResume", "(Landroidx/lifecycle/e0;)V", "onPause", "Lim0/a;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueLifeCycle implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    @NotNull
    private final im0.a<AuthenticationManager> authenticationManager;

    @Inject
    public VirtualQueueLifeCycle(@NotNull im0.a<AuthenticationManager> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "authenticationManager");
        this.authenticationManager = aVar;
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public /* bridge */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
