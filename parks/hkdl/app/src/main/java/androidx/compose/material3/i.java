package androidx.compose.material3;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.k3;
import androidx.compose.ui.window.s;
import androidx.core.view.e1;
import androidx.core.view.m1;
import androidx.p000activity.BackEventCompat;
import androidx.p000activity.o0;
import androidx.p000activity.z;
import androidx.p001lifecycle.C0328z1;
import g9.n;
import h1.e0;
import h1.x1;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p005g1.j9;
import p005g1.sa;
import u3.t;
import z.o;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001?Ba\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b#\u0010$J3\u0010%\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010(R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Landroidx/compose/material3/i;", "Landroidx/activity/z;", "Landroidx/compose/ui/platform/k3;", "Lkotlin/Function0;", "", "onDismissRequest", "Lg1/j9;", "properties", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Landroid/view/View;", "composeView", "Lu3/t;", "layoutDirection", "Lu3/d;", "density", "Ljava/util/UUID;", "dialogId", "Lz/b;", "", "Lz/o;", "predictiveBackProgress", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Lg1/j9;JLandroid/view/View;Lu3/t;Lu3/d;Ljava/util/UUID;Lz/b;Lkotlinx/coroutines/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "n", "(Lu3/t;)V", "Landroidx/compose/ui/window/s;", "securePolicy", "o", "(Landroidx/compose/ui/window/s;)V", "Lk1/t;", "parentComposition", "children", "m", "(Lk1/t;Lkotlin/jvm/functions/Function2;)V", "p", "(Lkotlin/jvm/functions/Function0;Lg1/j9;JLu3/t;)V", "l", "()V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "e", "Lkotlin/jvm/functions/Function0;", "f", "Lg1/j9;", "g", "J", "h", "Landroid/view/View;", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "i", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "dialogLayout", "Lu3/h;", "j", "F", "maxSupportedElevation", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,655:1\n113#2:656\n1#3:657\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n*L\n470#1:656\n*E\n"})
final class i extends z implements k3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> onDismissRequest;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j9 properties;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long contentColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ModalBottomSheetDialogLayout dialogLayout;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final float maxSupportedElevation;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material3/i$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/material3/i$b;", "Landroidx/activity/o0;", "", "isEnabled", "Lkotlinx/coroutines/p0;", "scope", "Lz/b;", "", "Lz/o;", "predictiveBackProgress", "Lkotlin/Function0;", "", "onDismissRequest", "<init>", "(ZLkotlinx/coroutines/p0;Lz/b;Lkotlin/jvm/functions/Function0;)V", "Landroidx/activity/e;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/e;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "a", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "b", "Lz/b;", "()Lz/b;", "c", "Lkotlin/jvm/functions/Function0;", "getOnDismissRequest", "()Lkotlin/jvm/functions/Function0;", "setOnDismissRequest", "(Lkotlin/jvm/functions/Function0;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p0 scope;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final z.b<Float, o> predictiveBackProgress;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Function0<Unit> onDismissRequest;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", i = {}, l = {638}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f4455j;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4455j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    z.b<Float, o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    this.f4455j = 1;
                    if (z.b.f(bVarA, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material3.i$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", f = "ModalBottomSheet.android.kt", i = {}, l = {627}, m = "invokeSuspend", n = {}, s = {})
        static final class C0048b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f4457j;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ BackEventCompat f4459l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0048b(BackEventCompat backEventCompat, Continuation<? super C0048b> continuation) {
                super(2, continuation);
                this.f4459l = backEventCompat;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C0048b(this.f4459l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4457j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    z.b<Float, o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(x1.f16475a.a(this.f4459l.getProgress()));
                    this.f4457j = 1;
                    if (bVarA.t(fBoxFloat, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", f = "ModalBottomSheet.android.kt", i = {}, l = {620}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f4460j;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ BackEventCompat f4462l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(BackEventCompat backEventCompat, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f4462l = backEventCompat;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f4462l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4460j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    z.b<Float, o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(x1.f16475a.a(this.f4462l.getProgress()));
                    this.f4460j = 1;
                    if (bVarA.t(fBoxFloat, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(boolean z6, p0 p0Var, z.b<Float, o> bVar, Function0<Unit> function0) {
            super(z6);
            this.scope = p0Var;
            this.predictiveBackProgress = bVar;
            this.onDismissRequest = function0;
        }

        public final z.b<Float, o> a() {
            return this.predictiveBackProgress;
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackCancelled() {
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackPressed() {
            this.onDismissRequest.invoke();
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackProgressed(BackEventCompat backEvent) {
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new C0048b(backEvent, null), 3, (Object) null);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackStarted(BackEventCompat backEvent) {
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(backEvent, null), 3, (Object) null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4463a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4463a = iArr;
        }
    }

    public /* synthetic */ i(Function0 function0, j9 j9Var, long j6, View view, t tVar, u3.d dVar, UUID uuid, z.b bVar, p0 p0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, j9Var, j6, view, tVar, dVar, uuid, bVar, p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(i iVar) {
        iVar.onDismissRequest.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void n(t layoutDirection) throws NoWhenBranchMatchedException {
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = this.dialogLayout;
        int i6 = c.f4463a[layoutDirection.ordinal()];
        int i7 = 1;
        if (i6 == 1) {
            i7 = 0;
        } else if (i6 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        modalBottomSheetDialogLayout.setLayoutDirection(i7);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o(s securePolicy) throws NoWhenBranchMatchedException {
        boolean zA = e0.a(securePolicy, m.m(this.composeView));
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(zA ? 8192 : -8193, 8192);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public final void l() {
        this.dialogLayout.f();
    }

    public final void m(p008k1.t parentComposition, Function2<? super Composer, ? super Integer, Unit> children) {
        this.dialogLayout.n(parentComposition, children);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            this.onDismissRequest.invoke();
        }
        return zOnTouchEvent;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void p(Function0<Unit> onDismissRequest, j9 properties, long contentColor, t layoutDirection) throws NoWhenBranchMatchedException {
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        this.contentColor = contentColor;
        o(properties.getSecurePolicy());
        n(layoutDirection);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private i(Function0<Unit> function0, j9 j9Var, long j6, View view, t tVar, u3.d dVar, UUID uuid, z.b<Float, o> bVar, p0 p0Var) throws NoWhenBranchMatchedException {
        super(new ContextThemeWrapper(view.getContext(), sa.f14778a), 0, 2, null);
        this.onDismissRequest = function0;
        this.properties = j9Var;
        this.contentColor = j6;
        this.composeView = view;
        float fH = u3.h.h(8);
        this.maxSupportedElevation = fH;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        e1.c(window, false);
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = new ModalBottomSheetDialogLayout(getContext(), window);
        modalBottomSheetDialogLayout.setTag(y1.l.H, "Dialog:" + uuid);
        modalBottomSheetDialogLayout.setClipChildren(false);
        modalBottomSheetDialogLayout.setElevation(dVar.V1(fH));
        modalBottomSheetDialogLayout.setOutlineProvider(new a());
        this.dialogLayout = modalBottomSheetDialogLayout;
        setContentView(modalBottomSheetDialogLayout);
        androidx.p001lifecycle.View.b(modalBottomSheetDialogLayout, androidx.p001lifecycle.View.a(view));
        C0328z1.b(modalBottomSheetDialogLayout, C0328z1.a(view));
        n.b(modalBottomSheetDialogLayout, n.a(view));
        p(this.onDismissRequest, this.properties, this.contentColor, tVar);
        m1 m1VarB = e1.b(window, window.getDecorView());
        Boolean isAppearanceLightStatusBars = this.properties.getIsAppearanceLightStatusBars();
        m1VarB.d(isAppearanceLightStatusBars != null ? isAppearanceLightStatusBars.booleanValue() : m.l(this.contentColor));
        Boolean isAppearanceLightNavigationBars = this.properties.getIsAppearanceLightNavigationBars();
        m1VarB.c(isAppearanceLightNavigationBars != null ? isAppearanceLightNavigationBars.booleanValue() : m.l(this.contentColor));
        getOnBackPressedDispatcher().g(this, new b(this.properties.getShouldDismissOnBackPress(), p0Var, bVar, new Function0() { // from class: androidx.compose.material3.h
            public final Object invoke() {
                return i.k(this.f4445a);
            }
        }));
    }
}
