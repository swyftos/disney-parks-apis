package com.disney.wdpro.dash.util;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dash/util/d;", "", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "d", "()V", "c", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "", "_userSwid", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isUserAuthenticated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "a", "()Ljava/lang/String;", "userSwid", "b", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isUserAuthenticated", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    @Nullable
    private AtomicBoolean _isUserAuthenticated;

    @Nullable
    private String _userSwid;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Inject
    public d(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    @Nullable
    public final String a() {
        String str = this._userSwid;
        if (str != null) {
            return str;
        }
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            return null;
        }
        this._userSwid = userSwid;
        return userSwid;
    }

    @NotNull
    public final AtomicBoolean b() {
        AtomicBoolean atomicBoolean = this._isUserAuthenticated;
        if (atomicBoolean != null) {
            return atomicBoolean;
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(this.authenticationManager.isUserAuthenticated());
        this._isUserAuthenticated = atomicBoolean2;
        return atomicBoolean2;
    }

    public final void c() {
        this._userSwid = null;
        this._isUserAuthenticated = null;
    }

    public final void d() {
        this._userSwid = this.authenticationManager.getUserSwid();
        this._isUserAuthenticated = new AtomicBoolean(this.authenticationManager.isUserAuthenticated());
    }
}
