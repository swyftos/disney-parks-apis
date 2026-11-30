package androidx.compose.material3;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.ui.platform.m3;
import androidx.compose.ui.window.s;
import androidx.core.app.NotificationCompat;
import androidx.core.view.f1;
import androidx.core.view.n1;
import androidx.lifecycle.y1;
import androidx.lifecycle.z1;
import androidx.p000activity.BackEventCompat;
import androidx.p000activity.o0;
import androidx.p000activity.z;
import j1.e0;
import j1.x1;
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
import org.jetbrains.annotations.NotNull;
import p004i1.o9;
import p004i1.xa;
import p008n1.y;
import x3.t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u00011Ba\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b#\u0010$J3\u0010%\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010(R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010<¨\u0006>"}, d2 = {"Landroidx/compose/material3/i;", "Landroidx/activity/z;", "Landroidx/compose/ui/platform/m3;", "Lkotlin/Function0;", "", "onDismissRequest", "Li1/o9;", "properties", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Landroid/view/View;", "composeView", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Ljava/util/UUID;", "dialogId", "La0/b;", "", "La0/o;", "predictiveBackProgress", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Li1/o9;JLandroid/view/View;Lx3/t;Lx3/d;Ljava/util/UUID;La0/b;Lkotlinx/coroutines/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "h", "(Lx3/t;)V", "Landroidx/compose/ui/window/s;", "securePolicy", "i", "(Landroidx/compose/ui/window/s;)V", "Ln1/y;", "parentComposition", "children", "g", "(Ln1/y;Lkotlin/jvm/functions/Function2;)V", "j", "(Lkotlin/jvm/functions/Function0;Li1/o9;JLx3/t;)V", "f", "()V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "a", "Lkotlin/jvm/functions/Function0;", "b", "Li1/o9;", "c", "J", "d", "Landroid/view/View;", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "e", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "dialogLayout", "Lx3/h;", "F", "maxSupportedElevation", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,655:1\n113#2:656\n1#3:657\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n*L\n470#1:656\n*E\n"})
final class i extends z implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> onDismissRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o9 properties;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long contentColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View composeView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ModalBottomSheetDialogLayout dialogLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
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

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/material3/i$b;", "Landroidx/activity/o0;", "", "isEnabled", "Lkotlinx/coroutines/p0;", "scope", "La0/b;", "", "La0/o;", "predictiveBackProgress", "Lkotlin/Function0;", "", "onDismissRequest", "<init>", "(ZLkotlinx/coroutines/p0;La0/b;Lkotlin/jvm/functions/Function0;)V", "Landroidx/activity/e;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/e;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "a", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "b", "La0/b;", "()La0/b;", "c", "Lkotlin/jvm/functions/Function0;", "getOnDismissRequest", "()Lkotlin/jvm/functions/Function0;", "setOnDismissRequest", "(Lkotlin/jvm/functions/Function0;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p0 scope;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final a0.b<Float, a0.o> predictiveBackProgress;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private Function0<Unit> onDismissRequest;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", i = {}, l = {638}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4702o;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4702o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a0.b<Float, a0.o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    this.f4702o = 1;
                    if (a0.b.g(bVarA, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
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
        static final class C0050b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4704o;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ BackEventCompat f4706q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0050b(BackEventCompat backEventCompat, Continuation<? super C0050b> continuation) {
                super(2, continuation);
                this.f4706q = backEventCompat;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C0050b(this.f4706q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4704o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a0.b<Float, a0.o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(x1.f16191a.a(this.f4706q.getProgress()));
                    this.f4704o = 1;
                    if (bVarA.u(fBoxFloat, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4707o;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ BackEventCompat f4709q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(BackEventCompat backEventCompat, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f4709q = backEventCompat;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f4709q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4707o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a0.b<Float, a0.o> bVarA = b.this.a();
                    Float fBoxFloat = Boxing.boxFloat(x1.f16191a.a(this.f4709q.getProgress()));
                    this.f4707o = 1;
                    if (bVarA.u(fBoxFloat, this) == coroutine_suspended) {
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

        public b(boolean z5, @NotNull p0 p0Var, @NotNull a0.b<Float, a0.o> bVar, @NotNull Function0<Unit> function0) {
            super(z5);
            this.scope = p0Var;
            this.predictiveBackProgress = bVar;
            this.onDismissRequest = function0;
        }

        @NotNull
        public final a0.b<Float, a0.o> a() {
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
        public void handleOnBackProgressed(@NotNull BackEventCompat backEvent) {
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new C0050b(backEvent, null), 3, (Object) null);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackStarted(@NotNull BackEventCompat backEvent) {
            kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(backEvent, null), 3, (Object) null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4710a;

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
            f4710a = iArr;
        }
    }

    public /* synthetic */ i(Function0 function0, o9 o9Var, long j6, View view, t tVar, x3.d dVar, UUID uuid, a0.b bVar, p0 p0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, o9Var, j6, view, tVar, dVar, uuid, bVar, p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(i iVar) {
        iVar.onDismissRequest.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void h(t layoutDirection) throws NoWhenBranchMatchedException {
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = this.dialogLayout;
        int i6 = c.f4710a[layoutDirection.ordinal()];
        int i7 = 1;
        if (i6 == 1) {
            i7 = 0;
        } else if (i6 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        modalBottomSheetDialogLayout.setLayoutDirection(i7);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i(s securePolicy) throws NoWhenBranchMatchedException {
        boolean zA = e0.a(securePolicy, m.m(this.composeView));
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(zA ? 8192 : -8193, 8192);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public final void f() {
        this.dialogLayout.disposeComposition();
    }

    public final void g(@NotNull y parentComposition, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> children) {
        this.dialogLayout.d(parentComposition, children);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j(@NotNull Function0<Unit> onDismissRequest, @NotNull o9 properties, long contentColor, @NotNull t layoutDirection) throws NoWhenBranchMatchedException {
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        this.contentColor = contentColor;
        i(properties.getSecurePolicy());
        h(layoutDirection);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            this.onDismissRequest.invoke();
        }
        return zOnTouchEvent;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private i(Function0<Unit> function0, o9 o9Var, long j6, View view, t tVar, x3.d dVar, UUID uuid, a0.b<Float, a0.o> bVar, p0 p0Var) throws NoWhenBranchMatchedException {
        super(new ContextThemeWrapper(view.getContext(), xa.EdgeToEdgeFloatingDialogWindowTheme), 0, 2, null);
        this.onDismissRequest = function0;
        this.properties = o9Var;
        this.contentColor = j6;
        this.composeView = view;
        float fH = x3.h.h(8);
        this.maxSupportedElevation = fH;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        f1.c(window, false);
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = new ModalBottomSheetDialogLayout(getContext(), window);
        modalBottomSheetDialogLayout.setTag(b2.l.compose_view_saveable_id_tag, "Dialog:" + uuid);
        modalBottomSheetDialogLayout.setClipChildren(false);
        modalBottomSheetDialogLayout.setElevation(dVar.T1(fH));
        modalBottomSheetDialogLayout.setOutlineProvider(new a());
        this.dialogLayout = modalBottomSheetDialogLayout;
        setContentView(modalBottomSheetDialogLayout);
        y1.b(modalBottomSheetDialogLayout, y1.a(view));
        z1.b(modalBottomSheetDialogLayout, z1.a(view));
        n9.n.b(modalBottomSheetDialogLayout, n9.n.a(view));
        j(this.onDismissRequest, this.properties, this.contentColor, tVar);
        n1 n1VarB = f1.b(window, window.getDecorView());
        Boolean isAppearanceLightStatusBars = this.properties.getIsAppearanceLightStatusBars();
        n1VarB.d(isAppearanceLightStatusBars != null ? isAppearanceLightStatusBars.booleanValue() : m.l(this.contentColor));
        Boolean isAppearanceLightNavigationBars = this.properties.getIsAppearanceLightNavigationBars();
        n1VarB.c(isAppearanceLightNavigationBars != null ? isAppearanceLightNavigationBars.booleanValue() : m.l(this.contentColor));
        getOnBackPressedDispatcher().g(this, new b(this.properties.getShouldDismissOnBackPress(), p0Var, bVar, new Function0() { // from class: androidx.compose.material3.h
            public final Object invoke() {
                return i.e(this.f4692a);
            }
        }));
    }
}
