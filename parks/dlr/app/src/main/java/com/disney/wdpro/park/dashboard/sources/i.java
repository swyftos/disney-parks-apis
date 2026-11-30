package com.disney.wdpro.park.dashboard.sources;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/i;", "", "", "f", "()V", "g", "e", "", "", "d", "()Ljava/util/List;", "Lcom/disney/wdpro/park/dashboard/sources/d0;", "b", "()Lcom/disney/wdpro/park/dashboard/sources/d0;", "setMapConfigurations", "(Lcom/disney/wdpro/park/dashboard/sources/d0;)V", "mapConfigurations", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/dashboard/sources/w;", "a", "()Landroidx/lifecycle/r0;", "headerDetailsModule", "Lcom/disney/wdpro/park/dashboard/sources/n0;", "c", "profileModule", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface i {
    @NotNull
    androidx.lifecycle.r0<w> a();

    @Nullable
    d0 b();

    @NotNull
    androidx.lifecycle.r0<ThemeableHeaderProfileDetails> c();

    @NotNull
    List<String> d();

    void e();

    void f();

    void g();
}
