package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.e0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0004R(\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/livedata/b;", "T", "Landroidx/lifecycle/r0;", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/s0;", "observer", "", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "removeObserver", "(Landroidx/lifecycle/s0;)V", "t", "setValue", "(Ljava/lang/Object;)V", "call", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPendingObservers", "Ljava/util/Map;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b<T> extends r0<T> {

    @NotNull
    private final Map<s0<? super T>, AtomicBoolean> mPendingObservers = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/disney/wdpro/commons/livedata/b$a", "Landroidx/lifecycle/s0;", "t", "", "onChanged", "(Ljava/lang/Object;)V", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements s0<T> {
        final /* synthetic */ s0<? super T> $observer;
        final /* synthetic */ b<T> this$0;

        a(b<T> bVar, s0<? super T> s0Var) {
            this.this$0 = bVar;
            this.$observer = s0Var;
        }

        public void onChanged(T t) {
            Map map = ((b) this.this$0).mPendingObservers;
            b<T> bVar = this.this$0;
            s0<? super T> s0Var = this.$observer;
            synchronized (map) {
                try {
                    AtomicBoolean atomicBoolean = (AtomicBoolean) ((b) bVar).mPendingObservers.get(this);
                    if (atomicBoolean != null) {
                        if (atomicBoolean.compareAndSet(true, false)) {
                            s0Var.onChanged(t);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void call() {
        setValue(null);
    }

    public void observe(@NotNull e0 owner, @NotNull s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        a aVar = new a(this, observer);
        synchronized (this.mPendingObservers) {
            this.mPendingObservers.put(aVar, new AtomicBoolean(false));
            super/*androidx.lifecycle.m0*/.observe(owner, aVar);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void removeObserver(@NotNull s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<s0<? super T>, AtomicBoolean> map = this.mPendingObservers;
        if (map != null) {
            synchronized (map) {
                this.mPendingObservers.remove(observer);
                super/*androidx.lifecycle.m0*/.removeObserver(observer);
                Unit unit = Unit.INSTANCE;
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
        super.setValue(t);
    }
}
