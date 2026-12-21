package com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.R;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.sdk.AbstractC0141b6;
import com.contentsquare.android.sdk.AbstractC0159d4;
import com.contentsquare.android.sdk.AbstractC0331u7;
import com.contentsquare.android.sdk.AbstractC0343w0;
import com.contentsquare.android.sdk.AbstractC0348w5;
import com.contentsquare.android.sdk.C0156d1;
import com.contentsquare.android.sdk.C0235l0;
import com.contentsquare.android.sdk.DialogFragmentC0146c1;
import com.contentsquare.android.sdk.M2;
import com.contentsquare.android.sdk.N6;
import com.contentsquare.android.sdk.O6;
import com.contentsquare.android.sdk.P6;
import com.contentsquare.android.sdk.Q6;
import com.contentsquare.android.sdk.U2;
import com.contentsquare.android.sdk.ViewTreeObserverOnGlobalLayoutListenerC0373z3;
import com.contentsquare.android.sdk.W2;
import com.contentsquare.android.sdk.Z4;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class a {

    @NotNull
    public final StateFlow<Z4> a;

    @NotNull
    public final Context b;

    @NotNull
    public final WindowManager c;

    @NotNull
    public final M2 d;
    public View e;
    public WindowManager.LayoutParams f;
    public ValueAnimator g;

    @Nullable
    public N6 h;

    @Nullable
    public W2 i;
    public int j;
    public int k;

    @Nullable
    public InterfaceC0025a l;

    @Nullable
    public Job m;

    /* JADX INFO: renamed from: com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a$a, reason: collision with other inner class name */
    public interface InterfaceC0025a {
        void a();

        void b();

        void c();

        void d();

        void e();
    }

    public final class b implements View.OnClickListener {

        @NotNull
        public final d a;
        public final /* synthetic */ a b;

        public b(@NotNull a aVar, d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "fabTouchedListener");
            this.b = aVar;
            this.a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NotNull View view) {
            InterfaceC0025a interfaceC0025a;
            Intrinsics.checkNotNullParameter(view, "view");
            if (!this.a.e || (interfaceC0025a = this.b.l) == null) {
                return;
            }
            interfaceC0025a.c();
        }
    }

    public final class c implements View.OnLongClickListener {

        @NotNull
        public final d a;
        public final /* synthetic */ a b;

        public c(@NotNull a aVar, d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "fabTouchedListener");
            this.b = aVar;
            this.a = dVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(@NotNull View view) {
            InterfaceC0025a interfaceC0025a;
            Intrinsics.checkNotNullParameter(view, "view");
            if (!this.a.e || (interfaceC0025a = this.b.l) == null) {
                return true;
            }
            interfaceC0025a.b();
            return true;
        }
    }

    public final class e implements FlowCollector<Z4> {
        public e() {
        }

        public final Object emit(Object obj, Continuation continuation) {
            a aVar;
            int i;
            N6 n6;
            Function1<? super C0156d1, Unit> function1;
            AbstractC0331u7.b bVar;
            int i2;
            Z4 z4 = (Z4) a.this.a.getValue();
            if (!(z4 instanceof Z4.c)) {
                if (z4 instanceof Z4.a) {
                    N6 n7 = a.this.h;
                    if (n7 != null) {
                        Z4.a aVar2 = (Z4.a) z4;
                        Intrinsics.checkNotNullParameter(aVar2, "failureState");
                        Function1<? super C0156d1, Unit> function2 = n7.d;
                        if (function2 != null) {
                            Z4.b bVar2 = aVar2.a;
                            if (bVar2 instanceof Z4.b.d) {
                                i2 = R.string.contentsquare_snapshot_status_failed_no_screenview;
                            } else if (bVar2 instanceof Z4.b.c) {
                                i2 = R.string.contentsquare_snapshot_status_failed_network;
                            } else {
                                i2 = bVar2 instanceof Z4.b.C0032b ? R.string.contentsquare_snapshot_status_failed_min_api_level : R.string.contentsquare_snapshot_status_failed;
                            }
                            function2.invoke(new C0156d1(new AbstractC0331u7.a(i2), new AbstractC0331u7.a(R.string.contentsquare_snapshot_cancel_summary), new AbstractC0159d4.b(R.drawable.contentsquare_img_snapshot_failure), null, new C0235l0(R.string.contentsquare_snapshot_status_cancel, new O6(n7)), 8));
                        }
                    }
                } else {
                    boolean z = true;
                    if (z4 instanceof Z4.h) {
                        N6 n8 = a.this.h;
                        if (n8 != null) {
                            Z4.h hVar = (Z4.h) z4;
                            Intrinsics.checkNotNullParameter(hVar, "successState");
                            Activity activity = n8.a.a.get();
                            if (activity != null) {
                                String string = activity.getString(R.string.contentsquare_snapshot_screenname_prefix, hVar.a);
                                Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri… successState.screenName)");
                                SpannableString spannableString = new SpannableString(string);
                                spannableString.setSpan(new StyleSpan(1), string.length() - hVar.a.length(), string.length(), 33);
                                bVar = new AbstractC0331u7.b(spannableString);
                            } else {
                                bVar = null;
                            }
                            AbstractC0331u7.b bVar3 = bVar;
                            Function1<? super C0156d1, Unit> function3 = n8.d;
                            if (function3 != null) {
                                function3.invoke(new C0156d1(new AbstractC0331u7.a(R.string.contentsquare_snapshot_status_saved), bVar3, new AbstractC0159d4.b(R.drawable.contentsquare_img_snapshot_success), null, null, 24));
                            }
                            DialogFragmentC0146c1 dialogFragmentC0146c1 = n8.c;
                            if (dialogFragmentC0146c1 != null) {
                                dialogFragmentC0146c1.a();
                            }
                        }
                    } else if (z4 instanceof Z4.g) {
                        N6 n9 = a.this.h;
                        if (n9 != null && (function1 = n9.d) != null) {
                            function1.invoke(new C0156d1(new AbstractC0331u7.a(R.string.contentsquare_snapshot_status_sending_title), new AbstractC0331u7.a(R.string.contentsquare_snapshot_status_sending_summary), AbstractC0159d4.a.a, null, null, 24));
                        }
                    } else if (z4 instanceof Z4.d) {
                        a aVar3 = a.this;
                        InterfaceC0025a interfaceC0025a = aVar3.l;
                        if (interfaceC0025a != null && (n6 = aVar3.h) != null) {
                            com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.b bVar4 = new com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.b(interfaceC0025a);
                            com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.c cVar = new com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.c(interfaceC0025a);
                            Intrinsics.checkNotNullParameter(bVar4, "onResume");
                            Intrinsics.checkNotNullParameter(cVar, "onCancel");
                            Function1<? super C0156d1, Unit> function4 = n6.d;
                            if (function4 != null) {
                                function4.invoke(new C0156d1(new AbstractC0331u7.a(R.string.contentsquare_snapshot_cancel_title), new AbstractC0331u7.a(R.string.contentsquare_snapshot_cancel_summary), null, new C0235l0(R.string.contentsquare_snapshot_cancel_yes, new P6(n6, cVar)), new C0235l0(R.string.contentsquare_snapshot_cancel_no, new Q6(bVar4)), 4));
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } else {
                        if (z4 instanceof Z4.e) {
                            aVar = a.this;
                            i = ((Z4.e) z4).c;
                        } else if (z4 instanceof Z4.f) {
                            aVar = a.this;
                            i = 100;
                            z = false;
                        }
                        aVar.a(i, z);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final class f extends Lambda implements Function0<Unit> {
        public f() {
            super(0);
        }

        public final Object invoke() {
            View viewA = a.this.a();
            if (viewA != null) {
                viewA.setVisibility(0);
            }
            return Unit.INSTANCE;
        }
    }

    public static final class g extends Lambda implements Function0<Unit> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            View viewA = a.this.a();
            if (viewA != null) {
                viewA.setVisibility(0);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayLayoutManager$initViews$4", f = "OverlayLayoutManager.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return a.this.new h(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return a.this.new h((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                StateFlow<Z4> stateFlow = aVar.a;
                e eVar = aVar.new e();
                this.a = 1;
                if (stateFlow.collect(eVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public static final class i extends Lambda implements Function0<Unit> {
        public i() {
            super(0);
        }

        public final Object invoke() {
            InterfaceC0025a interfaceC0025a = a.this.l;
            if (interfaceC0025a != null) {
                interfaceC0025a.a();
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayLayoutManager", f = "OverlayLayoutManager.kt", i = {0, 0}, l = {219}, m = "showSnapshotDialog", n = {"this", "config"}, s = {"L$0", "L$1"})
    public static final class j extends ContinuationImpl {
        public a a;
        public AbstractC0141b6 b;
        public /* synthetic */ Object c;
        public int e;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return a.this.a((AbstractC0141b6) null, (Continuation<? super Boolean>) this);
        }
    }

    public a(@NotNull MutableStateFlow mutableStateFlow, @NotNull Context context, @NotNull WindowManager windowManager, @NotNull M2 m2) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        this.a = mutableStateFlow;
        this.b = context;
        this.c = windowManager;
        this.d = m2;
    }

    @NotNull
    public final View a() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fabLayout");
        return null;
    }

    @SuppressLint({"InflateParams"})
    public final void b() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new AccelerateInterpolator());
        valueAnimator.setDuration(250L);
        this.g = valueAnimator;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "layoutInflater");
        View viewInflate = layoutInflaterFrom.inflate(R.layout.contentsquare_floating_widget_layout, (ViewGroup) null, false);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 262184, -3);
        layoutParams.windowAnimations = android.R.style.Animation.Translucent;
        layoutParams.gravity = 8388629;
        this.f = layoutParams;
        this.c.addView(viewInflate, layoutParams);
        d dVar = new d();
        View viewFindViewById = viewInflate.findViewById(R.id.client_mode_icon_id);
        ImageView imageView = (ImageView) viewFindViewById;
        imageView.setOnTouchListener(dVar);
        InstrumentationCallbacks.setOnClickListenerCalled(imageView, new b(this, dVar));
        imageView.setOnLongClickListener(new c(this, dVar));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "floatingButtonLayout.fin…uchedListener))\n        }");
        Intrinsics.checkNotNullExpressionValue(viewInflate, "floatingButtonLayout");
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0373z3(this));
        Intrinsics.checkNotNullParameter(viewInflate, "<set-?>");
        this.e = viewInflate;
        this.i = new W2(this.d, CoreModule.INSTANCE.safeInstance(this.b).getPreferencesStore(), new f());
        this.h = new N6(this.d, new g());
        this.m = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new h(null), 3, (Object) null);
    }

    public final void a(int i2, boolean z) {
        N6 n6 = this.h;
        if (n6 != null) {
            i iVar = z ? new i() : null;
            Function1<? super C0156d1, Unit> function1 = n6.d;
            if (function1 != null) {
                function1.invoke(new C0156d1(new AbstractC0331u7.a(R.string.contentsquare_snapshot_status_in_progress), new AbstractC0331u7.a(R.string.contentsquare_snapshot_status_in_progress_summary), new AbstractC0159d4.c(i2), iVar != null ? new C0235l0(R.string.contentsquare_snapshot_status_cancel, iVar) : null, null, 16));
            }
        }
    }

    public final class d implements View.OnTouchListener {
        public int a;
        public int b;
        public float c;
        public float d;
        public boolean e = true;

        public d() {
        }

        public final void a(final View view, final WindowManager.LayoutParams layoutParams, int i) {
            a.this.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            int width = view.getWidth();
            int i2 = i - width;
            if ((width / 2) + layoutParams.x < i / 2) {
                i2 = 0;
            }
            ValueAnimator valueAnimator = a.this.g;
            if (valueAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fabAnimator");
                valueAnimator = null;
            }
            final a aVar = a.this;
            valueAnimator.setFloatValues(layoutParams.x, i2);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a$d$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    a.d.a(layoutParams, aVar, view, valueAnimator2);
                }
            });
            valueAnimator.start();
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            int action = motionEvent.getAction();
            WindowManager.LayoutParams layoutParams = null;
            if (action == 0) {
                this.e = true;
                WindowManager.LayoutParams layoutParams2 = a.this.f;
                if (layoutParams2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                } else {
                    layoutParams = layoutParams2;
                }
                this.a = layoutParams.x;
                this.b = layoutParams.y;
                this.c = motionEvent.getRawX();
                this.d = motionEvent.getRawY();
            } else if (action == 1) {
                View viewA = a.this.a();
                WindowManager.LayoutParams layoutParams3 = a.this.f;
                if (layoutParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                } else {
                    layoutParams = layoutParams3;
                }
                a(viewA, layoutParams, a.this.k);
            } else if (action == 2) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(this.a - ((int) (motionEvent.getRawX() - this.c)), 0);
                a aVar = a.this;
                int i = aVar.k;
                View viewA2 = aVar.a();
                Intrinsics.checkNotNullParameter(viewA2, "view");
                int iCoerceAtMost = RangesKt.coerceAtMost(i - viewA2.getWidth(), iCoerceAtLeast);
                int i2 = a.this.j / 2;
                Pair pair = new Pair(Integer.valueOf(iCoerceAtMost), Integer.valueOf(RangesKt.coerceAtMost(i2, RangesKt.coerceAtLeast(this.b + ((int) (motionEvent.getRawY() - this.d)), -i2))));
                WindowManager.LayoutParams layoutParams4 = a.this.f;
                if (layoutParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                    layoutParams4 = null;
                }
                layoutParams4.x = ((Number) pair.getFirst()).intValue();
                WindowManager.LayoutParams layoutParams5 = a.this.f;
                if (layoutParams5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                    layoutParams5 = null;
                }
                layoutParams5.y = ((Number) pair.getSecond()).intValue();
                a aVar2 = a.this;
                WindowManager windowManager = aVar2.c;
                View viewA3 = aVar2.a();
                WindowManager.LayoutParams layoutParams6 = a.this.f;
                if (layoutParams6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                } else {
                    layoutParams = layoutParams6;
                }
                windowManager.updateViewLayout(viewA3, layoutParams);
                if (this.e) {
                    this.e = Math.abs(this.c - motionEvent.getRawX()) < 70.0f && Math.abs(this.d - motionEvent.getRawY()) < 70.0f;
                }
            }
            return false;
        }

        public static final void a(WindowManager.LayoutParams layoutParams, a aVar, View view, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(layoutParams, "$fabParams");
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(view, "$fabLayout");
            Intrinsics.checkNotNullParameter(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.x = (int) ((Float) animatedValue).floatValue();
            aVar.c.updateViewLayout(view, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull AbstractC0141b6 abstractC0141b6, @NotNull Continuation<? super Boolean> continuation) {
        j jVar;
        W2 w2;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.e = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object obj = jVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.e;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            View viewA = a();
            if (viewA != null) {
                viewA.setVisibility(8);
            }
            if (((abstractC0141b6 instanceof AbstractC0348w5.b) || (abstractC0141b6 instanceof AbstractC0343w0.a)) && (w2 = this.i) != null) {
                PreferencesStore preferencesStore = w2.b;
                PreferencesKey preferencesKey = PreferencesKey.LONG_SNAPSHOT_EXPLANATION_SHOWN;
                if (!preferencesStore.getBoolean(preferencesKey, false)) {
                    W2 w3 = this.i;
                    if (w3 != null) {
                        w3.b.putBoolean(preferencesKey, true);
                        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new U2(w3, null), 3, (Object) null);
                    }
                }
                return Boxing.boxBoolean(z);
            }
            N6 n6 = this.h;
            if (n6 != null) {
                jVar.a = this;
                jVar.b = abstractC0141b6;
                jVar.e = 1;
                if (n6.a((Continuation<? super Unit>) jVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC0141b6 = jVar.b;
            this = jVar.a;
            ResultKt.throwOnFailure(obj);
        }
        this.a(0, !(abstractC0141b6 instanceof AbstractC0141b6.a));
        z = true;
        return Boxing.boxBoolean(z);
    }
}
