package ak;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class s7 {

    @NotNull
    public final po0.d0 a;

    @NotNull
    public final Application b;

    @NotNull
    public final WindowManager c;

    @NotNull
    public final jb d;
    public View e;
    public WindowManager.LayoutParams f;
    public ValueAnimator g;

    @Nullable
    public r2 h;

    @Nullable
    public mg i;
    public int j;
    public int k;

    @Nullable
    public aa l;

    @Nullable
    public kotlinx.coroutines.f2 m;

    public final class a implements View.OnClickListener {

        @NotNull
        public final c a;
        public final /* synthetic */ s7 b;

        public a(s7 s7Var, @NotNull c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "fabTouchedListener");
            this.b = s7Var;
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NotNull View view) {
            aa aaVar;
            Intrinsics.checkNotNullParameter(view, "view");
            if (!this.a.e || (aaVar = this.b.l) == null) {
                return;
            }
            xd xdVar = aaVar.a.b;
            if (xdVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                xdVar = null;
            }
            s7 s7Var = aaVar.a.c;
            if (s7Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
                s7Var = null;
            }
            p9 p9Var = new p9(s7Var);
            xdVar.getClass();
            Intrinsics.checkNotNullParameter(p9Var, "setUp");
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar.k.plus(kotlinx.coroutines.g1.c())), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new zc(xdVar, p9Var, null), 3, (Object) null);
        }
    }

    public final class b implements View.OnLongClickListener {

        @NotNull
        public final c a;
        public final /* synthetic */ s7 b;

        public b(s7 s7Var, @NotNull c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "fabTouchedListener");
            this.b = s7Var;
            this.a = cVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(@NotNull View view) {
            aa aaVar;
            Intrinsics.checkNotNullParameter(view, "view");
            if (!this.a.e || (aaVar = this.b.l) == null) {
                return true;
            }
            xd xdVar = aaVar.a.b;
            if (xdVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                xdVar = null;
            }
            u0 u0Var = xdVar.h;
            u0Var.getClass();
            int i = SettingsActivity.h;
            Application application = u0Var.a;
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.content.Context");
            Intrinsics.checkNotNullParameter(application, "context");
            Intent intent = new Intent(application, (Class<?>) SettingsActivity.class);
            intent.addFlags(268435456);
            application.startActivity(intent);
            return true;
        }
    }

    public final class c implements View.OnTouchListener {
        public int a;
        public int b;
        public float c;
        public float d;
        public boolean e = true;

        public c() {
        }

        public static final void b(WindowManager.LayoutParams layoutParams, s7 s7Var, View view, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(layoutParams, "$fabParams");
            Intrinsics.checkNotNullParameter(s7Var, "this$0");
            Intrinsics.checkNotNullParameter(view, "$fabLayout");
            Intrinsics.checkNotNullParameter(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.x = (int) ((Float) animatedValue).floatValue();
            s7Var.c.updateViewLayout(view, layoutParams);
        }

        public final void a(final View view, final WindowManager.LayoutParams layoutParams, int i) {
            s7.this.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            int width = view.getWidth();
            int i2 = i - width;
            if ((width / 2) + layoutParams.x < i / 2) {
                i2 = 0;
            }
            ValueAnimator valueAnimator = s7.this.g;
            if (valueAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fabAnimator");
                valueAnimator = null;
            }
            final s7 s7Var = s7.this;
            valueAnimator.setFloatValues(layoutParams.x, i2);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ak.t7
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    s7.c.b(layoutParams, s7Var, view, valueAnimator2);
                }
            });
            valueAnimator.start();
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            int action = motionEvent.getAction();
            WindowManager.LayoutParams layoutParams = null;
            if (action == 0) {
                this.e = true;
                WindowManager.LayoutParams layoutParams2 = s7.this.f;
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
                View viewA = s7.this.a();
                WindowManager.LayoutParams layoutParams3 = s7.this.f;
                if (layoutParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                } else {
                    layoutParams = layoutParams3;
                }
                a(viewA, layoutParams, s7.this.k);
            } else if (action == 2) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(this.a - ((int) (motionEvent.getRawX() - this.c)), 0);
                s7 s7Var = s7.this;
                int i = s7Var.k;
                View viewA2 = s7Var.a();
                Intrinsics.checkNotNullParameter(viewA2, "view");
                int iCoerceAtMost = RangesKt.coerceAtMost(i - viewA2.getWidth(), iCoerceAtLeast);
                int i2 = s7.this.j / 2;
                Pair pair = new Pair(Integer.valueOf(iCoerceAtMost), Integer.valueOf(RangesKt.coerceAtMost(i2, RangesKt.coerceAtLeast(this.b + ((int) (motionEvent.getRawY() - this.d)), -i2))));
                WindowManager.LayoutParams layoutParams4 = s7.this.f;
                if (layoutParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                    layoutParams4 = null;
                }
                layoutParams4.x = ((Number) pair.getFirst()).intValue();
                WindowManager.LayoutParams layoutParams5 = s7.this.f;
                if (layoutParams5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fabParams");
                    layoutParams5 = null;
                }
                layoutParams5.y = ((Number) pair.getSecond()).intValue();
                s7 s7Var2 = s7.this;
                WindowManager windowManager = s7Var2.c;
                View viewA3 = s7Var2.a();
                WindowManager.LayoutParams layoutParams6 = s7.this.f;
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
    }

    public final class d implements po0.j<t1> {
        public d() {
        }

        public final Object emit(Object obj, Continuation continuation) {
            r2 r2Var;
            fi fiVar;
            kk.b bVar;
            int i;
            t1 t1Var = (t1) s7.this.a.getValue();
            if (!(t1Var instanceof t1.c)) {
                if (t1Var instanceof t1.a) {
                    r2 r2Var2 = s7.this.h;
                    if (r2Var2 != null) {
                        t1.a aVar = (t1.a) t1Var;
                        Intrinsics.checkNotNullParameter(aVar, "failureState");
                        fi fiVar2 = r2Var2.d;
                        if (fiVar2 != null) {
                            t1.b bVar2 = aVar.a;
                            if (bVar2 instanceof t1.b.d) {
                                i = uh.p.contentsquare_snapshot_status_failed_no_screenview;
                            } else if (bVar2 instanceof t1.b.c) {
                                i = uh.p.contentsquare_snapshot_status_failed_network;
                            } else {
                                i = bVar2 instanceof t1.b.C0014b ? uh.p.contentsquare_snapshot_status_failed_min_api_level : uh.p.contentsquare_snapshot_status_failed;
                            }
                            fiVar2.invoke(new sj(new kk.a(i), new kk.a(uh.p.contentsquare_snapshot_cancel_summary), new s1.b(uh.m.contentsquare_img_snapshot_failure), null, new dj(uh.p.contentsquare_snapshot_status_cancel, new k1(r2Var2)), 8));
                        }
                    }
                } else if (t1Var instanceof t1.h) {
                    r2 r2Var3 = s7.this.h;
                    if (r2Var3 != null) {
                        t1.h hVar = (t1.h) t1Var;
                        Intrinsics.checkNotNullParameter(hVar, "successState");
                        Activity activity = r2Var3.a.a.get();
                        if (activity != null) {
                            String string = activity.getString(uh.p.contentsquare_snapshot_screenname_prefix, hVar.a);
                            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri… successState.screenName)");
                            SpannableString spannableString = new SpannableString(string);
                            spannableString.setSpan(new StyleSpan(1), string.length() - hVar.a.length(), string.length(), 33);
                            bVar = new kk.b(spannableString);
                        } else {
                            bVar = null;
                        }
                        kk.b bVar3 = bVar;
                        fi fiVar3 = r2Var3.d;
                        if (fiVar3 != null) {
                            fiVar3.invoke(new sj(new kk.a(uh.p.contentsquare_snapshot_status_saved), bVar3, new s1.b(uh.m.contentsquare_img_snapshot_success), null, null, 24));
                        }
                        hj hjVar = r2Var3.c;
                        if (hjVar != null) {
                            hjVar.b();
                        }
                    }
                } else if (t1Var instanceof t1.g) {
                    r2 r2Var4 = s7.this.h;
                    if (r2Var4 != null && (fiVar = r2Var4.d) != null) {
                        fiVar.invoke(new sj(new kk.a(uh.p.contentsquare_snapshot_status_sending_title), new kk.a(uh.p.contentsquare_snapshot_status_sending_summary), s1.a.a, null, null, 24));
                    }
                } else if (t1Var instanceof t1.d) {
                    s7 s7Var = s7.this;
                    aa aaVar = s7Var.l;
                    if (aaVar != null && (r2Var = s7Var.h) != null) {
                        r8 r8Var = new r8(aaVar);
                        c9 c9Var = new c9(aaVar);
                        Intrinsics.checkNotNullParameter(r8Var, "onResume");
                        Intrinsics.checkNotNullParameter(c9Var, "onCancel");
                        fi fiVar4 = r2Var.d;
                        if (fiVar4 != null) {
                            fiVar4.invoke(new sj(new kk.a(uh.p.contentsquare_snapshot_cancel_title), new kk.a(uh.p.contentsquare_snapshot_cancel_summary), null, new dj(uh.p.contentsquare_snapshot_cancel_yes, new v1(r2Var, c9Var)), new dj(uh.p.contentsquare_snapshot_cancel_no, new i2(r8Var)), 4));
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } else if (t1Var instanceof t1.e) {
                    s7.this.c(((t1.e) t1Var).c, true);
                } else if (t1Var instanceof t1.f) {
                    s7.this.c(100, false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            View viewA = s7.this.a();
            if (viewA != null) {
                viewA.setVisibility(0);
            }
            return Unit.INSTANCE;
        }
    }

    public static final class f extends Lambda implements Function0<Unit> {
        public f() {
            super(0);
        }

        public final Object invoke() {
            View viewA = s7.this.a();
            if (viewA != null) {
                viewA.setVisibility(0);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayLayoutManager$initViews$4", f = "OverlayLayoutManager.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return s7.this.new g(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return s7.this.new g((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                s7 s7Var = s7.this;
                po0.d0 d0Var = s7Var.a;
                d dVar = s7Var.new d();
                this.o = 1;
                if (d0Var.collect(dVar, this) == coroutine_suspended) {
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

    public static final class h extends Lambda implements Function0<Unit> {
        public h() {
            super(0);
        }

        public final Object invoke() {
            aa aaVar = s7.this.l;
            if (aaVar != null) {
                xd xdVar = aaVar.a.b;
                if (xdVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    xdVar = null;
                }
                wo0.a.a.b(xdVar.j.a, (Object) null, 1, (Object) null);
                xdVar.b.c.a.set(true);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayLayoutManager", f = "OverlayLayoutManager.kt", i = {0, 0}, l = {220}, m = "showSnapshotDialog", n = {"this", "config"}, s = {"L$0", "L$1"})
    public static final class i extends ContinuationImpl {
        public s7 o;
        public l6 p;
        public /* synthetic */ Object q;
        public int s;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return s7.this.b(null, this);
        }
    }

    public s7(@NotNull po0.d0 d0Var, @NotNull Application application, @NotNull WindowManager windowManager, @NotNull jb jbVar) {
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        this.a = d0Var;
        this.b = application;
        this.c = windowManager;
        this.d = jbVar;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull l6 l6Var, @NotNull Continuation<? super Boolean> continuation) {
        i iVar;
        mg mgVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.s = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object obj = iVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.s;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            View viewFindViewById = a().findViewById(uh.n.profile_session_replay);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewA = a();
            if (viewA != null) {
                viewA.setVisibility(8);
            }
            if (((l6Var instanceof zd.b) || (l6Var instanceof g0.a)) && (mgVar = this.i) != null) {
                dj.d dVar = mgVar.b;
                dj.c cVar = dj.c.LONG_SNAPSHOT_EXPLANATION_SHOWN;
                if (!dVar.b(cVar, false)) {
                    mg mgVar2 = this.i;
                    if (mgVar2 != null) {
                        mgVar2.b.h(cVar, true);
                        kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new mf(mgVar2, null), 3, (Object) null);
                    }
                }
                return Boxing.boxBoolean(z);
            }
            r2 r2Var = this.h;
            if (r2Var != null) {
                iVar.o = this;
                iVar.p = l6Var;
                iVar.s = 1;
                if (r2Var.b(iVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l6Var = iVar.p;
            this = iVar.o;
            ResultKt.throwOnFailure(obj);
        }
        this.c(0, !(l6Var instanceof l6.a));
        z = true;
        return Boxing.boxBoolean(z);
    }

    public final void c(int i2, boolean z) {
        r2 r2Var = this.h;
        if (r2Var != null) {
            h hVar = z ? new h() : null;
            fi fiVar = r2Var.d;
            if (fiVar != null) {
                fiVar.invoke(new sj(new kk.a(uh.p.contentsquare_snapshot_status_in_progress), new kk.a(uh.p.contentsquare_snapshot_status_in_progress_summary), new s1.c(i2), hVar != null ? new dj(uh.p.contentsquare_snapshot_status_cancel, hVar) : null, null, 16));
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public final void d() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new AccelerateInterpolator());
        valueAnimator.setDuration(250L);
        this.g = valueAnimator;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "layoutInflater");
        View viewInflate = layoutInflaterFrom.inflate(uh.o.contentsquare_floating_widget_layout, (ViewGroup) null, false);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 262184, -3);
        layoutParams.windowAnimations = R.style.Animation.Translucent;
        layoutParams.gravity = 8388629;
        this.f = layoutParams;
        this.c.addView(viewInflate, layoutParams);
        c cVar = new c();
        View viewFindViewById = viewInflate.findViewById(uh.n.client_mode_icon_id);
        ImageView imageView = (ImageView) viewFindViewById;
        imageView.setOnTouchListener(cVar);
        imageView.setOnClickListener(new a(this, cVar));
        imageView.setOnLongClickListener(new b(this, cVar));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "floatingButtonLayout.fin…uchedListener))\n        }");
        Intrinsics.checkNotNullExpressionValue(viewInflate, "floatingButtonLayout");
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new f8(this));
        Intrinsics.checkNotNullParameter(viewInflate, "<set-?>");
        this.e = viewInflate;
        this.i = new mg(this.d, pi.a.INSTANCE.c(this.b).getPreferencesStore(), new e());
        this.h = new r2(this.d, new f());
        this.m = kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(null), 3, (Object) null);
    }

    public final void e() {
        boolean zContains;
        View viewFindViewById;
        com.contentsquare.android.internal.features.sessionreplay.a aVar = (com.contentsquare.android.internal.features.sessionreplay.a) com.contentsquare.android.internal.features.sessionreplay.a.f.getValue();
        com.contentsquare.android.internal.features.sessionreplay.a.b bVar = com.contentsquare.android.internal.features.sessionreplay.a.b.ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS;
        synchronized (aVar) {
            zContains = aVar.d.contains(bVar);
        }
        if (!zContains || (viewFindViewById = a().findViewById(uh.n.profile_session_replay)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }
}
