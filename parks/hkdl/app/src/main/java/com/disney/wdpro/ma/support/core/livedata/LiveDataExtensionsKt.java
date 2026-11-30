package com.disney.wdpro.ma.support.core.livedata;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aQ\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00012\u0016\b\u0004\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000e\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {MMEConstants.EMPTY, "T", "Landroidx/lifecycle/m0;", "L", "Landroidx/lifecycle/e0;", "liveData", "Lkotlin/Function1;", MMEConstants.EMPTY, "body", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)V", "unObserve", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;)V", "observerCallback", "observeOnce", "(Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)V", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class LiveDataExtensionsKt {
    public static final <T, L extends m0<T>> void observe(e0 e0Var, L l, final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        Intrinsics.checkNotNullParameter(function1, "body");
        l.observe(e0Var, new s0() { // from class: com.disney.wdpro.ma.support.core.livedata.LiveDataExtensionsKt.observe.1
            public final void onChanged(T t) {
                function1.invoke(t);
            }
        });
    }

    public static final <T> void observeOnce(final m0<T> m0Var, final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "observerCallback");
        m0Var.observeForever(new s0<T>() { // from class: com.disney.wdpro.ma.support.core.livedata.LiveDataExtensionsKt.observeOnce.1
            public void onChanged(T value) {
                function1.invoke(value);
                m0Var.removeObserver(this);
            }
        });
    }

    public static final <T, L extends m0<T>> void unObserve(e0 e0Var, L l) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        l.removeObservers(e0Var);
    }
}
