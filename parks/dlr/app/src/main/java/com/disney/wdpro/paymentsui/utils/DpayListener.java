package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "", "onError", "", "title", "", "subtitle", "error", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DpayListener {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onError(@NotNull DpayListener dpayListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subtitle");
            DpayListener.super.onError(str, str2, th);
        }
    }

    default void onError(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
    }
}
