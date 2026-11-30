package com.disney.hkdlprofile.utils;

import androidx.lifecycle.e0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlprofile/utils/SingleLiveEvent;", "T", "Landroidx/lifecycle/r0;", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/s0;", "observer", "", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "t", "setValue", "(Ljava/lang/Object;)V", "call", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class SingleLiveEvent<T> extends r0<T> {
    private static final String TAG = "SingleLiveEvent";
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$0(SingleLiveEvent singleLiveEvent, s0 s0Var, Object obj) {
        if (singleLiveEvent.mPending.compareAndSet(true, false)) {
            s0Var.onChanged(obj);
        }
        return Unit.INSTANCE;
    }

    public final void call() {
        setValue(null);
    }

    public void observe(e0 owner, final s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (hasActiveObservers()) {
            LogInstrumentation.w(TAG, "Multiple observers registered but only one will be notified of changes.");
        }
        super/*androidx.lifecycle.m0*/.observe(owner, new SingleLiveEvent$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlprofile.utils.s
            public final Object invoke(Object obj) {
                return SingleLiveEvent.observe$lambda$0(this.a, observer, obj);
            }
        }));
    }

    public void setValue(T t) {
        this.mPending.set(true);
        super.setValue(t);
    }
}
