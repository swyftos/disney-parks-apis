package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.j4;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import p008n1.w2;
import p008n1.w3;
import p008n1.y;
import p008n1.z4;
import x2.c0;
import x2.d0;
import x2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aA\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u000f*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\" \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u0012\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/q;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/r;", "properties", "content", "a", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/r;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "", "focusable", "Landroidx/compose/ui/window/s;", "securePolicy", "clippingEnabled", "", "g", "(ZLandroidx/compose/ui/window/s;Z)I", "Landroid/view/View;", "i", "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "h", "(Landroidx/compose/ui/window/r;Z)I", "Landroid/graphics/Rect;", "Lx3/p;", "j", "(Landroid/graphics/Rect;)Lx3/p;", "Ln1/w2;", "", "Ln1/w2;", "getLocalPopupTestTag", "()Ln1/w2;", "LocalPopupTestTag", "currentContent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,955:1\n32#2:956\n80#3:957\n1282#4,6:958\n1282#4,6:968\n1282#4,6:974\n1282#4,6:980\n1282#4,6:986\n1282#4,6:992\n1282#4,6:998\n1282#4,6:1004\n1282#4,6:1010\n1282#4,6:1046\n75#5:964\n75#5:965\n75#5:966\n75#5:967\n80#6,6:1016\n87#6,3:1031\n90#6,2:1040\n94#6:1045\n80#6,6:1052\n87#6,3:1067\n90#6,2:1076\n94#6:1081\n391#7,9:1022\n400#7,3:1042\n391#7,9:1058\n400#7,3:1078\n4360#8,6:1034\n4360#8,6:1070\n85#9:1082\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n123#1:956\n123#1:957\n271#1:958,6\n305#1:968,6\n306#1:974,6\n333#1:980,6\n348#1:986,6\n357#1:992,6\n369#1:998,6\n382#1:1004,6\n390#1:1010,6\n432#1:1046,6\n299#1:964\n300#1:965\n301#1:966\n302#1:967\n379#1:1016,6\n379#1:1031,3\n379#1:1040,2\n379#1:1045\n432#1:1052,6\n432#1:1067,3\n432#1:1076,2\n432#1:1081\n379#1:1022,9\n379#1:1042,3\n432#1:1058,9\n432#1:1078,3\n379#1:1034,6\n432#1:1070,6\n304#1:1082\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<String> f6308a = h0.h(null, a.f6309l, 1, null);

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f6309l = new a();

        a() {
            super(0);
        }

        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,955:1\n66#2,5:956\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n341#1:956,5\n*E\n"})
    static final class C0077b extends Lambda implements Function1<w0, v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6310l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6311p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r f6312q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f6313r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ x3.t f6314s;

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$b$a */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/b$b$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n1#1,69:1\n342#2,4:70\n*E\n"})
        public static final class a implements v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ PopupLayout f6315a;

            public a(PopupLayout popupLayout) {
                this.f6315a = popupLayout;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f6315a.disposeComposition();
                this.f6315a.d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0077b(PopupLayout popupLayout, Function0<Unit> function0, r rVar, String str, x3.t tVar) {
            super(1);
            this.f6310l = popupLayout;
            this.f6311p = function0;
            this.f6312q = rVar;
            this.f6313r = str;
            this.f6314s = tVar;
        }

        public final v0 invoke(w0 w0Var) {
            this.f6310l.i();
            this.f6310l.k(this.f6311p, this.f6312q, this.f6313r, this.f6314s);
            return new a(this.f6310l);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6316l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6317p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r f6318q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f6319r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ x3.t f6320s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PopupLayout popupLayout, Function0<Unit> function0, r rVar, String str, x3.t tVar) {
            super(0);
            this.f6316l = popupLayout;
            this.f6317p = function0;
            this.f6318q = rVar;
            this.f6319r = str;
            this.f6320s = tVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m53invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m53invoke() {
            this.f6316l.k(this.f6317p, this.f6318q, this.f6319r, this.f6320s);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,955:1\n66#2,5:956\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n360#1:956,5\n*E\n"})
    static final class d extends Lambda implements Function1<w0, v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6321l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ q f6322p;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/b$d$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n1#1,69:1\n360#2:70\n*E\n"})
        public static final class a implements v0 {
            @Override // p008n1.v0
            public void dispose() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PopupLayout popupLayout, q qVar) {
            super(1);
            this.f6321l = popupLayout;
            this.f6322p = qVar;
        }

        public final v0 invoke(w0 w0Var) {
            this.f6321l.setPositionProvider(this.f6322p);
            this.f6321l.o();
            return new a();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", i = {0}, l = {371}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f6323o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f6324p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6325q;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<Long, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f6326l = new a();

            a() {
                super(1);
            }

            public final void a(long j6) {
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).longValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PopupLayout popupLayout, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f6325q = popupLayout;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f6325q, continuation);
            eVar.f6324p = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029  */
        /* JADX WARN: Code duplicated, block: B:13:0x0035 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.f6323o
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.f6324p
                kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
                kotlin.ResultKt.throwOnFailure(r4)
                goto L36
            L13:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L1b:
                kotlin.ResultKt.throwOnFailure(r4)
                java.lang.Object r4 = r3.f6324p
                kotlinx.coroutines.p0 r4 = (kotlinx.coroutines.p0) r4
                r1 = r4
            L23:
                boolean r4 = kotlinx.coroutines.q0.i(r1)
                if (r4 == 0) goto L3c
                androidx.compose.ui.window.b$e$a r4 = androidx.compose.ui.window.b.e.a.f6326l
                r3.f6324p = r1
                r3.f6323o = r2
                java.lang.Object r4 = androidx.compose.ui.platform.t1.a(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.PopupLayout r4 = r3.f6325q
                r4.g()
                goto L23
            L3c:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.b.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/r;", "childCoordinates", "", "a", "(Lx2/r;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<x2.r, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6327l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(PopupLayout popupLayout) {
            super(1);
            this.f6327l = popupLayout;
        }

        public final void a(x2.r rVar) {
            x2.r rVarQ = rVar.Q();
            Intrinsics.checkNotNull(rVarQ);
            this.f6327l.m(rVarQ);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x2.r) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "<unused var>", "Lx3/b;", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class g implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x3.t f6329b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f6330l = new a();

            a() {
                super(1);
            }

            public final void a(v.a aVar) {
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        g(PopupLayout popupLayout, x3.t tVar) {
            this.f6328a = popupLayout;
            this.f6329b = tVar;
        }

        @Override // x2.d0
        public final e0 c(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) {
            this.f6328a.setParentLayoutDirection(this.f6329b);
            return androidx.compose.ui.layout.m.s1(mVar, 0, 0, null, a.f6330l, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ q f6331l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6332p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r f6333q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6334r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f6335s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f6336t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(q qVar, Function0<Unit> function0, r rVar, Function2<? super p008n1.m, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6331l = qVar;
            this.f6332p = function0;
            this.f6333q = rVar;
            this.f6334r = function2;
            this.f6335s = i6;
            this.f6336t = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            b.a(this.f6331l, this.f6332p, this.f6333q, this.f6334r, mVar, b3.a(this.f6335s | 1), this.f6336t);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final i f6337l = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,955:1\n1282#2,6:956\n1282#2,6:962\n1282#2,6:970\n431#3,2:968\n458#3:1006\n80#4,6:976\n87#4,3:991\n90#4,2:1000\n94#4:1005\n391#5,9:982\n400#5,3:1002\n4360#6,6:994\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n*L\n319#1:956,6\n321#1:962,6\n318#1:970,6\n318#1:968,2\n318#1:1006\n318#1:976,6\n318#1:991,3\n318#1:1000,2\n318#1:1005\n318#1:982,9\n318#1:1002,3\n318#1:994,6\n*E\n"})
    static final class j extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6338l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ v4<Function2<p008n1.m, Integer, Unit>> f6339p;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg3/g0;", "", "invoke", "(Lg3/g0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<g0, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f6340l = new a();

            a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(g0 g0Var) {
                p002g3.d0.S(g0Var);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$j$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
        static final class C0078b extends Lambda implements Function1<x3.r, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ PopupLayout f6341l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0078b(PopupLayout popupLayout) {
                super(1);
                this.f6341l = popupLayout;
            }

            public final void a(long j6) {
                this.f6341l.m48setPopupContentSizefhxjrPA(x3.r.b(j6));
                this.f6341l.o();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((x3.r) obj).getPackedValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(PopupLayout popupLayout, v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
            super(2);
            this.f6338l = popupLayout;
            this.f6339p = v4Var;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-297523940, i6, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:317)");
            }
            androidx.compose.ui.e.Companion aVar = androidx.compose.ui.e.INSTANCE;
            Object objN = mVar.N();
            p008n1.m.Companion aVar2 = p008n1.m.INSTANCE;
            if (objN == aVar2.a()) {
                objN = a.f6340l;
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(aVar, false, (Function1) objN, 1, null);
            boolean zP = mVar.P(this.f6338l);
            PopupLayout popupLayout = this.f6338l;
            Object objN2 = mVar.N();
            if (zP || objN2 == aVar2.a()) {
                objN2 = new C0078b(popupLayout);
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarA = f2.a.a(androidx.compose.ui.layout.s.a(eVarF, (Function1) objN2), this.f6338l.getCanCalculatePosition() ? 1.0f : 0.0f);
            Function2 function2B = b.b(this.f6339p);
            Object objN3 = mVar.N();
            if (objN3 == aVar2.a()) {
                objN3 = androidx.compose.ui.window.c.f6342a;
                mVar.G(objN3);
            }
            d0 d0Var = (d0) objN3;
            int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion aVar3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = aVar3.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0Var, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2<z2.g, Integer, Unit> function2B2 = aVar3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B2);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            function2B.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:109:0x020b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:114:0x022b  */
    /* JADX WARN: Code duplicated, block: B:117:0x024c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0252  */
    /* JADX WARN: Code duplicated, block: B:122:0x0278  */
    /* JADX WARN: Code duplicated, block: B:125:0x0284  */
    /* JADX WARN: Code duplicated, block: B:126:0x0288  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02db  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x0199  */
    /* JADX WARN: Code duplicated, block: B:87:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e0  */
    public static final void a(@NotNull q qVar, @Nullable Function0<Unit> function0, @Nullable r rVar, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        Function0<Unit> function1;
        int i9;
        r rVar2;
        int i10;
        int i11;
        boolean z5;
        Function0<Unit> function3;
        r rVar3;
        w3 w3VarC;
        Function0<Unit> function4;
        r rVar4;
        View view;
        x3.d dVar;
        String str;
        x3.t tVar;
        y yVarE;
        v4 v4VarO;
        Object objN;
        p008n1.m.Companion aVar;
        UUID uuid;
        Object objN2;
        String str2;
        boolean z6;
        char c6;
        PopupLayout popupLayout;
        int i12;
        boolean z7;
        int i13;
        boolean z8;
        boolean zChanged;
        Object objN3;
        boolean z9;
        boolean z10;
        boolean zChanged2;
        Object objN4;
        int i14;
        boolean z11;
        boolean z12;
        Object objN5;
        boolean zP;
        Object objN6;
        boolean zP2;
        Object objN7;
        boolean zP3;
        Object objN8;
        int iHashCode;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        q qVar2 = qVar;
        p008n1.m mVarA2 = mVar.A(-1772091631);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(qVar2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i8 |= mVarA2.P(function1) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    rVar2 = rVar;
                    if (mVarA2.changed(rVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (mVarA2.P(function2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        function4 = null;
                    } else {
                        function4 = function1;
                    }
                    if (i9 != 0) {
                        rVar4 = new r(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        rVar4 = rVar2;
                    }
                    if (w.P()) {
                        w.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                    }
                    view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
                    dVar = (x3.d) mVarA2.l(g1.f());
                    str = (String) mVarA2.l(f6308a);
                    tVar = (x3.t) mVarA2.l(g1.l());
                    yVarE = p008n1.h.e(mVarA2, 0);
                    v4VarO = j4.o(function2, mVarA2, (i8 >> 9) & 14);
                    Object[] objArr = new Object[0];
                    objN = mVarA2.N();
                    aVar = p008n1.m.INSTANCE;
                    if (objN == aVar.a()) {
                        objN = i.f6337l;
                        mVarA2.G(objN);
                    }
                    uuid = (UUID) x1.h.g(objArr, (Function0) objN, mVarA2, 48);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        str2 = str;
                        c6 = 256;
                        PopupLayout popupLayout2 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                        qVar2 = qVar2;
                        z6 = true;
                        popupLayout2.h(yVarE, v1.v.c(-297523940, true, new j(popupLayout2, v4VarO)));
                        mVarA2.G(popupLayout2);
                        objN2 = popupLayout2;
                    } else {
                        str2 = str;
                        z6 = true;
                        c6 = 256;
                    }
                    popupLayout = (PopupLayout) objN2;
                    boolean zP4 = mVarA2.P(popupLayout);
                    i12 = i8 & 112;
                    if (i12 == 32) {
                        z7 = z6;
                    } else {
                        z7 = false;
                    }
                    boolean z13 = zP4 | z7;
                    i13 = i8 & 896;
                    if (i13 == c6) {
                        z8 = z6;
                    } else {
                        z8 = false;
                    }
                    zChanged = z13 | z8 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                    objN3 = mVarA2.N();
                    if (zChanged || objN3 == aVar.a()) {
                        objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(popupLayout, (Function1) objN3, mVarA2, 0);
                    boolean zP5 = mVarA2.P(popupLayout);
                    if (i12 == 32) {
                        z9 = z6;
                    } else {
                        z9 = false;
                    }
                    boolean z14 = zP5 | z9;
                    if (i13 == c6) {
                        z10 = z6;
                    } else {
                        z10 = false;
                    }
                    zChanged2 = z14 | z10 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                    objN4 = mVarA2.N();
                    if (zChanged2 || objN4 == aVar.a()) {
                        objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                        mVarA2.G(objN4);
                    }
                    p008n1.Function0.i((Function0) objN4, mVarA2, 0);
                    boolean zP6 = mVarA2.P(popupLayout);
                    i14 = i8 & 14;
                    if (i14 == 4) {
                        z11 = z6;
                    } else {
                        z11 = false;
                    }
                    z12 = zP6 | z11;
                    objN5 = mVarA2.N();
                    if (z12 || objN5 == aVar.a()) {
                        objN5 = new d(popupLayout, qVar2);
                        mVarA2.G(objN5);
                    }
                    p008n1.Function0.c(qVar2, (Function1) objN5, mVarA2, i14);
                    zP = mVarA2.P(popupLayout);
                    objN6 = mVarA2.N();
                    if (zP || objN6 == aVar.a()) {
                        objN6 = new e(popupLayout, null);
                        mVarA2.G(objN6);
                    }
                    p008n1.Function0.g(popupLayout, (Function2) objN6, mVarA2, 0);
                    androidx.compose.ui.e.Companion aVar2 = androidx.compose.ui.e.INSTANCE;
                    zP2 = mVarA2.P(popupLayout);
                    objN7 = mVarA2.N();
                    if (zP2 || objN7 == aVar.a()) {
                        objN7 = new f(popupLayout);
                        mVarA2.G(objN7);
                    }
                    androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(aVar2, (Function1) objN7);
                    zP3 = mVarA2.P(popupLayout) | mVarA2.w(tVar.ordinal());
                    objN8 = mVarA2.N();
                    if (zP3 || objN8 == aVar.a()) {
                        objN8 = new g(popupLayout, tVar);
                        mVarA2.G(objN8);
                    }
                    d0 d0Var = (d0) objN8;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion aVar3 = z2.g.INSTANCE;
                    function0A = aVar3.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var, aVar3.e());
                    z4.b(mVarA, i0VarF, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar3.f());
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    rVar3 = rVar4;
                } else {
                    mVarA2.n();
                    function3 = function1;
                    rVar3 = rVar2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new h(qVar2, function3, rVar3, function2, i6, i7));
                }
            }
            i8 |= 384;
            rVar2 = rVar;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA2.P(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i9 != 0) {
                    rVar4 = new r(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    rVar4 = rVar2;
                }
                if (w.P()) {
                    w.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                }
                view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
                dVar = (x3.d) mVarA2.l(g1.f());
                str = (String) mVarA2.l(f6308a);
                tVar = (x3.t) mVarA2.l(g1.l());
                yVarE = p008n1.h.e(mVarA2, 0);
                v4VarO = j4.o(function2, mVarA2, (i8 >> 9) & 14);
                Object[] objArr2 = new Object[0];
                objN = mVarA2.N();
                aVar = p008n1.m.INSTANCE;
                if (objN == aVar.a()) {
                    objN = i.f6337l;
                    mVarA2.G(objN);
                }
                uuid = (UUID) x1.h.g(objArr2, (Function0) objN, mVarA2, 48);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    str2 = str;
                    c6 = 256;
                    PopupLayout popupLayout3 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                    qVar2 = qVar2;
                    z6 = true;
                    popupLayout3.h(yVarE, v1.v.c(-297523940, true, new j(popupLayout3, v4VarO)));
                    mVarA2.G(popupLayout3);
                    objN2 = popupLayout3;
                } else {
                    str2 = str;
                    z6 = true;
                    c6 = 256;
                }
                popupLayout = (PopupLayout) objN2;
                boolean zP7 = mVarA2.P(popupLayout);
                i12 = i8 & 112;
                if (i12 == 32) {
                    z7 = z6;
                } else {
                    z7 = false;
                }
                boolean z15 = zP7 | z7;
                i13 = i8 & 896;
                if (i13 == c6) {
                    z8 = z6;
                } else {
                    z8 = false;
                }
                zChanged = z15 | z8 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                objN3 = mVarA2.N();
                if (zChanged) {
                    objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN3);
                } else {
                    objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(popupLayout, (Function1) objN3, mVarA2, 0);
                boolean zP8 = mVarA2.P(popupLayout);
                if (i12 == 32) {
                    z9 = z6;
                } else {
                    z9 = false;
                }
                boolean z16 = zP8 | z9;
                if (i13 == c6) {
                    z10 = z6;
                } else {
                    z10 = false;
                }
                zChanged2 = z16 | z10 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                objN4 = mVarA2.N();
                if (zChanged2) {
                    objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN4);
                } else {
                    objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN4);
                }
                p008n1.Function0.i((Function0) objN4, mVarA2, 0);
                boolean zP9 = mVarA2.P(popupLayout);
                i14 = i8 & 14;
                if (i14 == 4) {
                    z11 = z6;
                } else {
                    z11 = false;
                }
                z12 = zP9 | z11;
                objN5 = mVarA2.N();
                if (z12) {
                    objN5 = new d(popupLayout, qVar2);
                    mVarA2.G(objN5);
                } else {
                    objN5 = new d(popupLayout, qVar2);
                    mVarA2.G(objN5);
                }
                p008n1.Function0.c(qVar2, (Function1) objN5, mVarA2, i14);
                zP = mVarA2.P(popupLayout);
                objN6 = mVarA2.N();
                if (zP) {
                    objN6 = new e(popupLayout, null);
                    mVarA2.G(objN6);
                } else {
                    objN6 = new e(popupLayout, null);
                    mVarA2.G(objN6);
                }
                p008n1.Function0.g(popupLayout, (Function2) objN6, mVarA2, 0);
                androidx.compose.ui.e.Companion aVar4 = androidx.compose.ui.e.INSTANCE;
                zP2 = mVarA2.P(popupLayout);
                objN7 = mVarA2.N();
                if (zP2) {
                    objN7 = new f(popupLayout);
                    mVarA2.G(objN7);
                } else {
                    objN7 = new f(popupLayout);
                    mVarA2.G(objN7);
                }
                androidx.compose.ui.e eVarA2 = androidx.compose.ui.layout.o.a(aVar4, (Function1) objN7);
                zP3 = mVarA2.P(popupLayout) | mVarA2.w(tVar.ordinal());
                objN8 = mVarA2.N();
                if (zP3) {
                    objN8 = new g(popupLayout, tVar);
                    mVarA2.G(objN8);
                } else {
                    objN8 = new g(popupLayout, tVar);
                    mVarA2.G(objN8);
                }
                d0 d0Var2 = (d0) objN8;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA2);
                z2.g.Companion aVar5 = z2.g.INSTANCE;
                function0A = aVar5.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var2, aVar5.e());
                z4.b(mVarA, i0VarF2, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar5.f());
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                rVar3 = rVar4;
            } else {
                mVarA2.n();
                function3 = function1;
                rVar3 = rVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new h(qVar2, function3, rVar3, function2, i6, i7));
            }
        }
        i8 |= 48;
        function1 = function0;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                rVar2 = rVar;
                if (mVarA2.changed(rVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA2.P(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                if (i9 != 0) {
                    rVar4 = new r(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    rVar4 = rVar2;
                }
                if (w.P()) {
                    w.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                }
                view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
                dVar = (x3.d) mVarA2.l(g1.f());
                str = (String) mVarA2.l(f6308a);
                tVar = (x3.t) mVarA2.l(g1.l());
                yVarE = p008n1.h.e(mVarA2, 0);
                v4VarO = j4.o(function2, mVarA2, (i8 >> 9) & 14);
                Object[] objArr3 = new Object[0];
                objN = mVarA2.N();
                aVar = p008n1.m.INSTANCE;
                if (objN == aVar.a()) {
                    objN = i.f6337l;
                    mVarA2.G(objN);
                }
                uuid = (UUID) x1.h.g(objArr3, (Function0) objN, mVarA2, 48);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    str2 = str;
                    c6 = 256;
                    PopupLayout popupLayout4 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                    qVar2 = qVar2;
                    z6 = true;
                    popupLayout4.h(yVarE, v1.v.c(-297523940, true, new j(popupLayout4, v4VarO)));
                    mVarA2.G(popupLayout4);
                    objN2 = popupLayout4;
                } else {
                    str2 = str;
                    z6 = true;
                    c6 = 256;
                }
                popupLayout = (PopupLayout) objN2;
                boolean zP10 = mVarA2.P(popupLayout);
                i12 = i8 & 112;
                if (i12 == 32) {
                    z7 = z6;
                } else {
                    z7 = false;
                }
                boolean z17 = zP10 | z7;
                i13 = i8 & 896;
                if (i13 == c6) {
                    z8 = z6;
                } else {
                    z8 = false;
                }
                zChanged = z17 | z8 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                objN3 = mVarA2.N();
                if (zChanged) {
                    objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN3);
                } else {
                    objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(popupLayout, (Function1) objN3, mVarA2, 0);
                boolean zP11 = mVarA2.P(popupLayout);
                if (i12 == 32) {
                    z9 = z6;
                } else {
                    z9 = false;
                }
                boolean z18 = zP11 | z9;
                if (i13 == c6) {
                    z10 = z6;
                } else {
                    z10 = false;
                }
                zChanged2 = z18 | z10 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
                objN4 = mVarA2.N();
                if (zChanged2) {
                    objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN4);
                } else {
                    objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    mVarA2.G(objN4);
                }
                p008n1.Function0.i((Function0) objN4, mVarA2, 0);
                boolean zP12 = mVarA2.P(popupLayout);
                i14 = i8 & 14;
                if (i14 == 4) {
                    z11 = z6;
                } else {
                    z11 = false;
                }
                z12 = zP12 | z11;
                objN5 = mVarA2.N();
                if (z12) {
                    objN5 = new d(popupLayout, qVar2);
                    mVarA2.G(objN5);
                } else {
                    objN5 = new d(popupLayout, qVar2);
                    mVarA2.G(objN5);
                }
                p008n1.Function0.c(qVar2, (Function1) objN5, mVarA2, i14);
                zP = mVarA2.P(popupLayout);
                objN6 = mVarA2.N();
                if (zP) {
                    objN6 = new e(popupLayout, null);
                    mVarA2.G(objN6);
                } else {
                    objN6 = new e(popupLayout, null);
                    mVarA2.G(objN6);
                }
                p008n1.Function0.g(popupLayout, (Function2) objN6, mVarA2, 0);
                androidx.compose.ui.e.Companion aVar6 = androidx.compose.ui.e.INSTANCE;
                zP2 = mVarA2.P(popupLayout);
                objN7 = mVarA2.N();
                if (zP2) {
                    objN7 = new f(popupLayout);
                    mVarA2.G(objN7);
                } else {
                    objN7 = new f(popupLayout);
                    mVarA2.G(objN7);
                }
                androidx.compose.ui.e eVarA3 = androidx.compose.ui.layout.o.a(aVar6, (Function1) objN7);
                zP3 = mVarA2.P(popupLayout) | mVarA2.w(tVar.ordinal());
                objN8 = mVarA2.N();
                if (zP3) {
                    objN8 = new g(popupLayout, tVar);
                    mVarA2.G(objN8);
                } else {
                    objN8 = new g(popupLayout, tVar);
                    mVarA2.G(objN8);
                }
                d0 d0Var3 = (d0) objN8;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarA3);
                z2.g.Companion aVar7 = z2.g.INSTANCE;
                function0A = aVar7.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var3, aVar7.e());
                z4.b(mVarA, i0VarF3, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar7.f());
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                rVar3 = rVar4;
            } else {
                mVarA2.n();
                function3 = function1;
                rVar3 = rVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new h(qVar2, function3, rVar3, function2, i6, i7));
            }
        }
        i8 |= 384;
        rVar2 = rVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA2.P(function2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i15 != 0) {
                function4 = null;
            } else {
                function4 = function1;
            }
            if (i9 != 0) {
                rVar4 = new r(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                rVar4 = rVar2;
            }
            if (w.P()) {
                w.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
            }
            view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
            dVar = (x3.d) mVarA2.l(g1.f());
            str = (String) mVarA2.l(f6308a);
            tVar = (x3.t) mVarA2.l(g1.l());
            yVarE = p008n1.h.e(mVarA2, 0);
            v4VarO = j4.o(function2, mVarA2, (i8 >> 9) & 14);
            Object[] objArr4 = new Object[0];
            objN = mVarA2.N();
            aVar = p008n1.m.INSTANCE;
            if (objN == aVar.a()) {
                objN = i.f6337l;
                mVarA2.G(objN);
            }
            uuid = (UUID) x1.h.g(objArr4, (Function0) objN, mVarA2, 48);
            objN2 = mVarA2.N();
            if (objN2 == aVar.a()) {
                str2 = str;
                c6 = 256;
                PopupLayout popupLayout5 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                qVar2 = qVar2;
                z6 = true;
                popupLayout5.h(yVarE, v1.v.c(-297523940, true, new j(popupLayout5, v4VarO)));
                mVarA2.G(popupLayout5);
                objN2 = popupLayout5;
            } else {
                str2 = str;
                z6 = true;
                c6 = 256;
            }
            popupLayout = (PopupLayout) objN2;
            boolean zP13 = mVarA2.P(popupLayout);
            i12 = i8 & 112;
            if (i12 == 32) {
                z7 = z6;
            } else {
                z7 = false;
            }
            boolean z19 = zP13 | z7;
            i13 = i8 & 896;
            if (i13 == c6) {
                z8 = z6;
            } else {
                z8 = false;
            }
            zChanged = z19 | z8 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
            objN3 = mVarA2.N();
            if (zChanged) {
                objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                mVarA2.G(objN3);
            } else {
                objN3 = new C0077b(popupLayout, function4, rVar4, str2, tVar);
                mVarA2.G(objN3);
            }
            p008n1.Function0.c(popupLayout, (Function1) objN3, mVarA2, 0);
            boolean zP14 = mVarA2.P(popupLayout);
            if (i12 == 32) {
                z9 = z6;
            } else {
                z9 = false;
            }
            boolean z110 = zP14 | z9;
            if (i13 == c6) {
                z10 = z6;
            } else {
                z10 = false;
            }
            zChanged2 = z110 | z10 | mVarA2.changed(str2) | mVarA2.w(tVar.ordinal());
            objN4 = mVarA2.N();
            if (zChanged2) {
                objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                mVarA2.G(objN4);
            } else {
                objN4 = new c(popupLayout, function4, rVar4, str2, tVar);
                mVarA2.G(objN4);
            }
            p008n1.Function0.i((Function0) objN4, mVarA2, 0);
            boolean zP15 = mVarA2.P(popupLayout);
            i14 = i8 & 14;
            if (i14 == 4) {
                z11 = z6;
            } else {
                z11 = false;
            }
            z12 = zP15 | z11;
            objN5 = mVarA2.N();
            if (z12) {
                objN5 = new d(popupLayout, qVar2);
                mVarA2.G(objN5);
            } else {
                objN5 = new d(popupLayout, qVar2);
                mVarA2.G(objN5);
            }
            p008n1.Function0.c(qVar2, (Function1) objN5, mVarA2, i14);
            zP = mVarA2.P(popupLayout);
            objN6 = mVarA2.N();
            if (zP) {
                objN6 = new e(popupLayout, null);
                mVarA2.G(objN6);
            } else {
                objN6 = new e(popupLayout, null);
                mVarA2.G(objN6);
            }
            p008n1.Function0.g(popupLayout, (Function2) objN6, mVarA2, 0);
            androidx.compose.ui.e.Companion aVar8 = androidx.compose.ui.e.INSTANCE;
            zP2 = mVarA2.P(popupLayout);
            objN7 = mVarA2.N();
            if (zP2) {
                objN7 = new f(popupLayout);
                mVarA2.G(objN7);
            } else {
                objN7 = new f(popupLayout);
                mVarA2.G(objN7);
            }
            androidx.compose.ui.e eVarA4 = androidx.compose.ui.layout.o.a(aVar8, (Function1) objN7);
            zP3 = mVarA2.P(popupLayout) | mVarA2.w(tVar.ordinal());
            objN8 = mVarA2.N();
            if (zP3) {
                objN8 = new g(popupLayout, tVar);
                mVarA2.G(objN8);
            } else {
                objN8 = new g(popupLayout, tVar);
                mVarA2.G(objN8);
            }
            d0 d0Var4 = (d0) objN8;
            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarA4);
            z2.g.Companion aVar9 = z2.g.INSTANCE;
            function0A = aVar9.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0Var4, aVar9.e());
            z4.b(mVarA, i0VarF4, aVar9.g());
            function2B = aVar9.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar9.f());
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            function3 = function4;
            rVar3 = rVar4;
        } else {
            mVarA2.n();
            function3 = function1;
            rVar3 = rVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new h(qVar2, function3, rVar3, function2, i6, i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<p008n1.m, Integer, Unit> b(v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
        return v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(boolean z5, s sVar, boolean z6) {
        int i6 = !z5 ? 262152 : 262144;
        if (sVar == s.SecureOn) {
            i6 |= 8192;
        }
        return !z6 ? i6 | 512 : i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(r rVar, boolean z5) {
        if (rVar.getInheritSecurePolicy() && z5) {
            return rVar.getFlags() | 8192;
        }
        return (!rVar.getInheritSecurePolicy() || z5) ? rVar.getFlags() : rVar.getFlags() & (-8193);
    }

    public static final boolean i(@NotNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.p j(Rect rect) {
        return new x3.p(rect.left, rect.top, rect.right, rect.bottom);
    }
}
