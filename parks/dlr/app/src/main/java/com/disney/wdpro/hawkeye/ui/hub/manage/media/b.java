package com.disney.wdpro.hawkeye.ui.hub.manage.media;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0010J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJL\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\rH&¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "", "Lkotlinx/coroutines/p0;", "coroutineScope", "", "debounceTime", "", "c", "(Lkotlinx/coroutines/p0;Ljava/lang/Long;)V", "", "tag", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "a", "(Ljava/lang/String;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Exception {
        public static final int $stable = 8;

        public a() {
            super("Please call initialize method or pass a coroutineScope as parameter");
        }
    }

    static /* synthetic */ f2 b(b bVar, String str, p0 p0Var, Function2 function2, int i, Object obj) throws a {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWithId");
        }
        if ((i & 2) != 0) {
            p0Var = null;
        }
        return bVar.a(str, p0Var, function2);
    }

    static /* synthetic */ void d(b bVar, p0 p0Var, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        if ((i & 2) != 0) {
            l = null;
        }
        bVar.c(p0Var, l);
    }

    @NotNull
    f2 a(@NotNull String tag, @Nullable p0 coroutineScope, @NotNull Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> block) throws a;

    void c(@NotNull p0 coroutineScope, @Nullable Long debounceTime);
}
