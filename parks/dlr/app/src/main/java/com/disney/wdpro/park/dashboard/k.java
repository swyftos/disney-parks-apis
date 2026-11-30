package com.disney.wdpro.park.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.Constraints;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/dashboard/k;", "", "Lcom/disney/wdpro/support/dashboard/Constraints;", "new", "", "a", "(Lcom/disney/wdpro/support/dashboard/Constraints;)V", "c", "()V", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/support/dashboard/CardItem;", "getAll", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/dashboard/p0;", "d", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface k {
    void a(@NotNull Constraints constraints);

    void b();

    void c();

    @NotNull
    androidx.lifecycle.m0<p0> d();

    @NotNull
    androidx.lifecycle.m0<List<CardItem>> getAll();
}
