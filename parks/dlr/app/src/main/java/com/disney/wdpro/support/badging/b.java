package com.disney.wdpro.support.badging;

import androidx.lifecycle.m0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/badging/b;", "", "", "subscriber", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/support/badging/h;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "c", "(Ljava/lang/String;)Lcom/disney/wdpro/support/badging/h;", "badgeCounterEntity", "", "b", "(Lcom/disney/wdpro/support/badging/h;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @NotNull
    m0<h> a(@NotNull String subscriber);

    void b(@NotNull h badgeCounterEntity);

    @Nullable
    h c(@NotNull String subscriber);
}
