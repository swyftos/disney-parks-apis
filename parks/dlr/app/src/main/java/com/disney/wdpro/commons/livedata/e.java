package com.disney.wdpro.commons.livedata;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/livedata/e;", "E", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/m0;", "liveData", "", "delayMillis", "<init>", "(Landroidx/lifecycle/m0;J)V", "Landroidx/lifecycle/m0;", "J", "lastEvent", "Ljava/lang/Object;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e<E> extends p0<E> {
    private final long delayMillis;

    @Nullable
    private E lastEvent;

    @NotNull
    private final m0<E> liveData;

    public e(@NotNull m0<E> m0Var, long j) {
        Intrinsics.checkNotNullParameter(m0Var, "liveData");
        this.liveData = m0Var;
        this.delayMillis = j;
        addSource(m0Var, new k.a(new Function1() { // from class: com.disney.wdpro.commons.livedata.c
            public final Object invoke(Object obj) {
                return e.c(this.a, obj);
            }
        }));
    }

    public static void a(e eVar) {
        eVar.setValue(eVar.lastEvent);
        eVar.lastEvent = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c(final e eVar, Object obj) {
        if (eVar.lastEvent == null) {
            eVar.lastEvent = obj;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.commons.livedata.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(this.a);
                }
            }, eVar.delayMillis);
        } else {
            eVar.lastEvent = obj;
        }
        return Unit.INSTANCE;
    }
}
