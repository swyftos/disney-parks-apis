package com.disney.wdpro.facility.flex.gradient;

import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.k;
import zm0.n0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/util/gradient/b;", "", "<init>", "()V", "", "", "", "defaults", "", "b", "(Ljava/util/Map;)V", "tabId", "d", "(Ljava/lang/String;)V", "visible", "c", "(Ljava/lang/String;Z)V", "Lzm0/d0;", "_tabGradientMap", "Lzm0/d0;", "_selectedTabId", "Lkotlinx/coroutines/flow/StateFlow;", "selectedTabGradientVisibility", "Lkotlinx/coroutines/flow/StateFlow;", "a", "()Lkotlinx/coroutines/flow/StateFlow;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final d0<String> _selectedTabId;

    @NotNull
    private final d0<Map<String, Boolean>> _tabGradientMap;

    @NotNull
    private final StateFlow<Boolean> selectedTabGradientVisibility;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "tabId", "", "map", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.util.gradient.GradientVisibilityState$selectedTabGradientVisibility$1", f = "GradientVisibilityState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function3<String, Map<String, ? extends Boolean>, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, Map<String, Boolean> map, Continuation<? super Boolean> continuation) {
            a aVar = new a(continuation);
            aVar.L$0 = str;
            aVar.L$1 = map;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            String str = (String) this.L$0;
            Map map = (Map) this.L$1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = true;
            if (str != null && (bool = (Boolean) map.get(str)) != null) {
                zBooleanValue = bool.booleanValue();
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
    }

    @Inject
    public b() {
        d0<Map<String, Boolean>> d0VarA = s0.a(MapsKt.emptyMap());
        this._tabGradientMap = d0VarA;
        d0<String> d0VarA2 = s0.a((Object) null);
        this._selectedTabId = d0VarA2;
        this.selectedTabGradientVisibility = k.e0(k.m(d0VarA2, d0VarA, new a(null)), q0.a(g1.c().getImmediate()), n0.a.c(), Boolean.TRUE);
    }

    @NotNull
    public final StateFlow<Boolean> a() {
        return this.selectedTabGradientVisibility;
    }

    public final void b(@NotNull Map<String, Boolean> defaults) {
        Intrinsics.checkNotNullParameter(defaults, "defaults");
        this._tabGradientMap.setValue(defaults);
    }

    public final void c(@NotNull String tabId, boolean visible) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        d0<Map<String, Boolean>> d0Var = this._tabGradientMap;
        Map mutableMap = MapsKt.toMutableMap((Map) d0Var.getValue());
        mutableMap.put(tabId, Boolean.valueOf(visible));
        d0Var.setValue(mutableMap);
    }

    public final void d(@NotNull String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this._selectedTabId.setValue(tabId);
    }
}
