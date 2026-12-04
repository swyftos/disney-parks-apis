package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.contentsquare.android.core.communication.compose.ComposeLazyScroller;
import com.contentsquare.android.core.communication.compose.ComposePageScroller;
import com.contentsquare.android.core.communication.compose.ComposeScroller;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureSnapshot$1", f = "OverlayViewModel.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
public final class F3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public AbstractC0111b6 a;
    public int b;
    public final /* synthetic */ H3 c;
    public final /* synthetic */ Function2<AbstractC0111b6, Continuation<? super Boolean>, Object> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F3(H3 h3, com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.d.a aVar, Continuation continuation) {
        super(2, continuation);
        this.c = h3;
        this.d = aVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new F3(this.c, (com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.d.a) this.d, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new F3(this.c, (com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.d.a) this.d, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bc  */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AbstractC0111b6 bVar;
        AbstractC0111b6 abstractC0111b6;
        LifecycleOwner lifecycleOwner;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C0141e6 c0141e6 = this.c.j;
            c0141e6.getClass();
            try {
                Mutex.DefaultImpls.unlock$default(c0141e6.a, (Object) null, 1, (Object) null);
            } catch (IllegalStateException unused) {
            }
            H3 h3 = this.c;
            ViewGroup viewGroup = ((C0197k2) h3.f).h.get();
            if (viewGroup != null) {
                C0121c6 c0121c6 = h3.g;
                c0121c6.getClass();
                Intrinsics.checkNotNullParameter(viewGroup, "rootView");
                List listMutableListOf = CollectionsKt.mutableListOf(new View[]{viewGroup});
                while (true) {
                    View view = (View) listMutableListOf.remove(0);
                    if (Intrinsics.areEqual(c0121c6.d.invoke(view), "com.facebook.react.ReactRootView")) {
                        c0121c6.e.d("Snapshot config: React Native Screen found, returning RegularSnapshot");
                        bVar = AbstractC0111b6.a.a;
                        break;
                    }
                    if (view instanceof ViewGroup) {
                        CollectionsKt.addAll(listMutableListOf, ViewGroupKt.getChildren((ViewGroup) view));
                    }
                    if (listMutableListOf.isEmpty()) {
                        AbstractC0111b6 abstractC0111b6A = c0121c6.a(viewGroup, true);
                        if (!(abstractC0111b6A instanceof AbstractC0111b6.a) && !(abstractC0111b6A instanceof AbstractC0111b6.b)) {
                            c0121c6.e.d("Snapshot config: preferVerticalScroll == true, returning " + abstractC0111b6A);
                            bVar = abstractC0111b6A;
                            break;
                        }
                        AbstractC0111b6 abstractC0111b6A2 = c0121c6.a(viewGroup, false);
                        c0121c6.e.d("Snapshot config: preferVerticalScroll == false, returning " + abstractC0111b6A2);
                        bVar = abstractC0111b6A2;
                        break;
                    }
                }
                if (bVar == null) {
                    bVar = new AbstractC0111b6.b();
                }
            } else {
                bVar = new AbstractC0111b6.b();
            }
            abstractC0111b6 = bVar;
            Function2<AbstractC0111b6, Continuation<? super Boolean>, Object> function2 = this.d;
            this.a = abstractC0111b6;
            this.b = 1;
            obj = function2.invoke(abstractC0111b6, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC0111b6 = this.a;
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        H3 h4 = this.c;
        ViewGroup viewGroup2 = ((C0197k2) h4.f).h.get();
        Lifecycle lifecycle = (viewGroup2 == null || (lifecycleOwner = ViewTreeLifecycleOwner.get(viewGroup2)) == null) ? null : lifecycleOwner.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(h4.n);
        }
        H3 h5 = this.c;
        if (h5.m < 26) {
            h5.l.e("Minimum API level for snapshot is not met: " + this.c.m);
            H3 h6 = this.c;
            MutableStateFlow<Z4> mutableStateFlow = h6.i;
            Z4.b.C0035b c0035b = Z4.b.C0035b.a;
            String str = ((C0197k2) h6.f).e;
            mutableStateFlow.tryEmit(new Z4.a(c0035b, str != null ? str : ""));
            return Unit.INSTANCE;
        }
        if (abstractC0111b6 instanceof AbstractC0111b6.a) {
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new D3(h5, null), 3, (Object) null);
        } else if (abstractC0111b6 instanceof AbstractC0318w5.b) {
            AbstractC0318w5.b bVar2 = (AbstractC0318w5.b) abstractC0111b6;
            if (bVar2.a instanceof RecyclerView) {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new C3(h5, bVar2, null), 3, (Object) null);
            } else {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new E3(h5, bVar2, null), 3, (Object) null);
            }
        } else if (abstractC0111b6 instanceof AbstractC0111b6.b) {
            h5.l.e("Unknown snapshot configuration: " + ((AbstractC0111b6.b) abstractC0111b6).a);
            H3 h7 = this.c;
            MutableStateFlow<Z4> mutableStateFlow2 = h7.i;
            Z4.b.e eVar = Z4.b.e.a;
            String str2 = ((C0197k2) h7.f).e;
            mutableStateFlow2.tryEmit(new Z4.a(eVar, str2 != null ? str2 : ""));
        } else if (abstractC0111b6 instanceof AbstractC0313w0.a) {
            ComposeScroller composeScroller = ((AbstractC0313w0.a) abstractC0111b6).a;
            if (composeScroller instanceof ComposeLazyScroller) {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new A3(h5, (ComposeLazyScroller) composeScroller, null), 3, (Object) null);
            } else if (composeScroller instanceof ComposePageScroller) {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new B3(h5, (ComposePageScroller) composeScroller, null), 3, (Object) null);
            }
        } else {
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h5.k), (CoroutineContext) null, (CoroutineStart) null, new D3(h5, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
