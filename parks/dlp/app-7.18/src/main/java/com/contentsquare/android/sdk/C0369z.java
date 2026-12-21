package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0369z {

    @NotNull
    public static final Logger b = new Logger("AppBarHandler");

    @NotNull
    public final CoroutineDispatcher a;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.z$a */
    public static final class a {

        @NotNull
        public final WeakReference<View> a;

        @NotNull
        public final WeakReference<View> b;
        public final int c;

        public a(@NotNull WeakReference<View> weakReference, @NotNull WeakReference<View> weakReference2, int i) {
            Intrinsics.checkNotNullParameter(weakReference, "appBarLayout");
            Intrinsics.checkNotNullParameter(weakReference2, "scrollContainer");
            this.a = weakReference;
            this.b = weakReference2;
            this.c = i;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.z$b */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.AppBarHandler$prepareAppBar$2", f = "AppBarHandler.kt", i = {0, 0, 1, 1}, l = {Currencies.BSD, 49}, m = "invokeSuspend", n = {"uiState", "scrollContainerYBefore", "uiState", "scrollContainerDeltaY"}, s = {"L$0", "F$0", "L$0", "I$0"})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super a>, Object> {
        public a a;
        public float b;
        public int c;
        public int d;
        public final /* synthetic */ View e;
        public final /* synthetic */ View f;
        public final /* synthetic */ C0369z g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, View view2, C0369z c0369z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.e = view;
            this.f = view2;
            this.g = c0369z;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.e, this.f, this.g, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            float y;
            int i;
            a aVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.d;
            if (i2 != 0) {
                if (i2 == 1) {
                    y = this.b;
                    a aVar3 = this.a;
                    ResultKt.throwOnFailure(obj);
                    aVar = aVar3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.c;
                    aVar2 = this.a;
                    ResultKt.throwOnFailure(obj);
                }
                this.f.scrollBy(0, i);
                return aVar2;
            }
            ResultKt.throwOnFailure(obj);
            aVar = new a(new WeakReference(this.e), new WeakReference(this.f), this.f.getLayoutParams().height);
            y = this.f.getY();
            C0369z.a(this.g, this.e, true);
            View view = this.e;
            this.a = aVar;
            this.b = y;
            this.d = 1;
            if (C0263n8.a(view, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            int y2 = (int) (this.f.getY() - y);
            ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
            layoutParams.height = this.f.getHeight() - y2;
            this.f.setLayoutParams(layoutParams);
            View view2 = this.f;
            this.a = aVar;
            this.c = y2;
            this.d = 2;
            if (C0263n8.a(view2, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = y2;
            aVar2 = aVar;
            this.f.scrollBy(0, i);
            return aVar2;
        }
    }

    public C0369z() {
        MainCoroutineDispatcher main = Dispatchers.getMain();
        Intrinsics.checkNotNullParameter(main, "dispatcherMain");
        this.a = main;
    }

    public static final void a(C0369z c0369z, View view, boolean z) {
        c0369z.getClass();
        if (Intrinsics.areEqual(view.getClass().getName(), "com.google.android.material.appbar.AppBarLayout")) {
            try {
                Class<?> cls = view.getClass();
                Class cls2 = Boolean.TYPE;
                cls.getMethod("setExpanded", cls2, cls2).invoke(view, Boolean.valueOf(z), Boolean.FALSE);
            } catch (NoSuchMethodException | SecurityException e) {
                Q2.a(b, "Error while expanding/collapsing AppBarLayout", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    @Nullable
    public final Object a(@NotNull AbstractC0348w5 abstractC0348w5, @NotNull Continuation<? super a> continuation) {
        View view;
        Sequence children;
        Sequence sequenceFilter;
        View viewA = abstractC0348w5.a();
        ViewParent parent = viewA.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "view.parent");
        if (ExtensionsKt.isDerivedInstanceOf(parent, "CoordinatorLayout")) {
            ViewParent parent2 = viewA.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup == null || (children = ViewGroupKt.getChildren(viewGroup)) == null || (sequenceFilter = SequencesKt.filter(children, A.a)) == null) {
                view = null;
            } else {
                view = (View) SequencesKt.firstOrNull(sequenceFilter);
            }
        } else {
            view = null;
        }
        if (view == null) {
            return null;
        }
        Object objWithContext = BuildersKt.withContext(this.a, new b(view, viewA, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : (a) objWithContext;
    }
}
