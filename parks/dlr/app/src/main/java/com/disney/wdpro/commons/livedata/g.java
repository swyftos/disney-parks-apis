package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/livedata/g;", "E", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/m0;", "source", "", "initial", "<init>", "(Landroidx/lifecycle/m0;Z)V", "", "c", "()V", "sticky", "Ljava/lang/Object;", "value", "throttle", "Z", "getThrottle", "()Z", "d", "(Z)V", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g<E> extends p0<E> {

    @Nullable
    private E sticky;
    private boolean throttle;

    public g(@NotNull m0<E> m0Var, boolean z) {
        Intrinsics.checkNotNullParameter(m0Var, "source");
        this.throttle = z;
        d(z);
        addSource(m0Var, new k.a(new Function1() { // from class: com.disney.wdpro.commons.livedata.f
            public final Object invoke(Object obj) {
                return g.b(this.a, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit b(g gVar, Object obj) {
        if (gVar.throttle) {
            gVar.sticky = obj;
        } else {
            gVar.setValue(obj);
        }
        return Unit.INSTANCE;
    }

    private final void c() {
        E e = this.sticky;
        if (e != null) {
            setValue(e);
            this.sticky = null;
        } else if (getValue() != null) {
            setValue(getValue());
        }
    }

    public final void d(boolean z) {
        this.throttle = z;
        if (z) {
            return;
        }
        c();
    }
}
