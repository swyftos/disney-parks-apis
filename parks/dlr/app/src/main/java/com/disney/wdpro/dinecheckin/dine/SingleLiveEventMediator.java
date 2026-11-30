package com.disney.wdpro.dinecheckin.dine;

import androidx.lifecycle.e0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0004R&\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "T", "Landroidx/lifecycle/p0;", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/s0;", "observer", "", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "removeObserver", "(Landroidx/lifecycle/s0;)V", "t", "setValue", "(Ljava/lang/Object;)V", "call", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPendingObservers", "Ljava/util/Map;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleLiveEventMediator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleLiveEventMediator.kt\ncom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,69:1\n216#2,2:70\n*S KotlinDebug\n*F\n+ 1 SingleLiveEventMediator.kt\ncom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator\n*L\n43#1:70,2\n*E\n"})
public class SingleLiveEventMediator<T> extends p0<T> {
    public static final int $stable = 8;

    @NotNull
    private final Map<s0<T>, AtomicBoolean> mPendingObservers = new LinkedHashMap();

    public final void call() {
        setValue(null);
    }

    public void observe(@NotNull e0 owner, @NotNull final s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        s0<T> s0Var = new s0<T>(this) { // from class: com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator$observe$interceptor$1
            final /* synthetic */ SingleLiveEventMediator<T> this$0;

            {
                this.this$0 = this;
            }

            public void onChanged(T t) {
                Map map = ((SingleLiveEventMediator) this.this$0).mPendingObservers;
                SingleLiveEventMediator<T> singleLiveEventMediator = this.this$0;
                s0<? super T> s0Var2 = observer;
                synchronized (map) {
                    try {
                        AtomicBoolean atomicBoolean = (AtomicBoolean) ((SingleLiveEventMediator) singleLiveEventMediator).mPendingObservers.get(this);
                        if (atomicBoolean != null) {
                            if (atomicBoolean.compareAndSet(true, false)) {
                                s0Var2.onChanged(t);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        synchronized (this.mPendingObservers) {
            this.mPendingObservers.put(s0Var, new AtomicBoolean(false));
            super/*androidx.lifecycle.m0*/.observe(owner, s0Var);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void removeObserver(@NotNull s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.mPendingObservers) {
            try {
                for (Map.Entry<s0<T>, AtomicBoolean> entry : this.mPendingObservers.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), observer)) {
                        this.mPendingObservers.remove(entry.getKey());
                    }
                }
                super/*androidx.lifecycle.m0*/.removeObserver(observer);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setValue(@Nullable T t) {
        synchronized (this.mPendingObservers) {
            try {
                Iterator<AtomicBoolean> it = this.mPendingObservers.values().iterator();
                while (it.hasNext()) {
                    it.next().set(true);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        super/*androidx.lifecycle.r0*/.setValue(t);
    }
}
