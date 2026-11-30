package com.disney.wdpro.dash.dao;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dash/dao/k;", "T", "Lyn/e;", "Lcom/disney/wdpro/dash/dao/j;", "publicDao", "Lcom/disney/wdpro/dash/dao/l;", "semiPrivateDao", "Lcom/disney/wdpro/dash/dao/i;", "privateDao", "<init>", "(Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/dash/dao/l;Lcom/disney/wdpro/dash/dao/i;)V", "Lcom/disney/wdpro/dash/g;", "a", "()Lcom/disney/wdpro/dash/g;", "c", "d", "Lyn/g;", "b", "()Lyn/g;", "Lcom/disney/wdpro/dash/dao/j;", "getPublicDao", "()Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/dash/dao/l;", "Lcom/disney/wdpro/dash/dao/i;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class k<T> implements yn.e<T> {

    @Nullable
    private final i<T> privateDao;

    @NotNull
    private final j<T> publicDao;

    @Nullable
    private final l<T> semiPrivateDao;

    public k(@NotNull j<T> jVar, @Nullable l<T> lVar, @Nullable i<T> iVar) {
        Intrinsics.checkNotNullParameter(jVar, "publicDao");
        this.publicDao = jVar;
        this.semiPrivateDao = lVar;
        this.privateDao = iVar;
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> a() {
        return this.publicDao.b();
    }

    @NotNull
    public yn.g<T> b() {
        return this.publicDao;
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> c() {
        l<T> lVar = this.semiPrivateDao;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> d() {
        i<T> iVar = this.privateDao;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }
}
