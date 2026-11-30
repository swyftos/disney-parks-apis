package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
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
import p004d3.f0;
import p004d3.u;
import p008k1.b0;
import p008k1.d3;
import p008k1.g2;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import p008k1.q3;
import u2.c0;
import u2.d0;
import u2.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aA\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u000f*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\" \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u0012\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/q;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/r;", "properties", "content", "a", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/r;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "", "focusable", "Landroidx/compose/ui/window/s;", "securePolicy", "clippingEnabled", "", "g", "(ZLandroidx/compose/ui/window/s;Z)I", "Landroid/view/View;", "i", "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "h", "(Landroidx/compose/ui/window/r;Z)I", "Landroid/graphics/Rect;", "Lu3/p;", "j", "(Landroid/graphics/Rect;)Lu3/p;", "Lk1/g2;", "", "Lk1/g2;", "getLocalPopupTestTag", "()Lk1/g2;", "LocalPopupTestTag", "currentContent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,955:1\n32#2:956\n80#3:957\n1282#4,6:958\n1282#4,6:968\n1282#4,6:974\n1282#4,6:980\n1282#4,6:986\n1282#4,6:992\n1282#4,6:998\n1282#4,6:1004\n1282#4,6:1010\n1282#4,6:1046\n75#5:964\n75#5:965\n75#5:966\n75#5:967\n80#6,6:1016\n87#6,3:1031\n90#6,2:1040\n94#6:1045\n80#6,6:1052\n87#6,3:1067\n90#6,2:1076\n94#6:1081\n391#7,9:1022\n400#7,3:1042\n391#7,9:1058\n400#7,3:1078\n4360#8,6:1034\n4360#8,6:1070\n85#9:1082\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n123#1:956\n123#1:957\n271#1:958,6\n305#1:968,6\n306#1:974,6\n333#1:980,6\n348#1:986,6\n357#1:992,6\n369#1:998,6\n382#1:1004,6\n390#1:1010,6\n432#1:1046,6\n299#1:964\n300#1:965\n301#1:966\n302#1:967\n379#1:1016,6\n379#1:1031,3\n379#1:1040,2\n379#1:1045\n432#1:1052,6\n432#1:1067,3\n432#1:1076,2\n432#1:1081\n379#1:1022,9\n379#1:1042,3\n432#1:1058,9\n432#1:1078,3\n379#1:1034,6\n432#1:1070,6\n304#1:1082\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<String> f6229a = b0.h(null, a.f6230a, 1, null);

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6230a = new a();

        a() {
            super(0);
        }

        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,955:1\n66#2,5:956\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n341#1:956,5\n*E\n"})
    static final class C0081b extends Lambda implements Function1<n0, m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f6233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f6234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3.t f6235e;

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$b$a */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/b$b$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n1#1,69:1\n342#2,4:70\n*E\n"})
        public static final class a implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ PopupLayout f6236a;

            public a(PopupLayout popupLayout) {
                this.f6236a = popupLayout;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f6236a.f();
                this.f6236a.n();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0081b(PopupLayout popupLayout, Function0<Unit> function0, r rVar, String str, u3.t tVar) {
            super(1);
            this.f6231a = popupLayout;
            this.f6232b = function0;
            this.f6233c = rVar;
            this.f6234d = str;
            this.f6235e = tVar;
        }

        public final m0 invoke(n0 n0Var) {
            this.f6231a.s();
            this.f6231a.u(this.f6232b, this.f6233c, this.f6234d, this.f6235e);
            return new a(this.f6231a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f6239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f6240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3.t f6241e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PopupLayout popupLayout, Function0<Unit> function0, r rVar, String str, u3.t tVar) {
            super(0);
            this.f6237a = popupLayout;
            this.f6238b = function0;
            this.f6239c = rVar;
            this.f6240d = str;
            this.f6241e = tVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m49invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m49invoke() {
            this.f6237a.u(this.f6238b, this.f6239c, this.f6240d, this.f6241e);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,955:1\n66#2,5:956\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n360#1:956,5\n*E\n"})
    static final class d extends Lambda implements Function1<n0, m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f6243b;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/b$d$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n1#1,69:1\n360#2:70\n*E\n"})
        public static final class a implements m0 {
            @Override // p008k1.m0
            public void dispose() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PopupLayout popupLayout, q qVar) {
            super(1);
            this.f6242a = popupLayout;
            this.f6243b = qVar;
        }

        public final m0 invoke(n0 n0Var) {
            this.f6242a.setPositionProvider(this.f6243b);
            this.f6242a.y();
            return new a();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", i = {0}, l = {371}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f6244j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f6245k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6246l;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<Long, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f6247a = new a();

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
            this.f6246l = popupLayout;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f6246l, continuation);
            eVar.f6245k = obj;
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
                int r1 = r3.f6244j
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.f6245k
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
                java.lang.Object r4 = r3.f6245k
                kotlinx.coroutines.p0 r4 = (kotlinx.coroutines.p0) r4
                r1 = r4
            L23:
                boolean r4 = kotlinx.coroutines.q0.i(r1)
                if (r4 == 0) goto L3c
                androidx.compose.ui.window.b$e$a r4 = androidx.compose.ui.window.b.e.a.f6247a
                r3.f6245k = r1
                r3.f6244j = r2
                java.lang.Object r4 = androidx.compose.ui.platform.t1.a(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.PopupLayout r4 = r3.f6246l
                r4.q()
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu2/r;", "childCoordinates", "", "a", "(Lu2/r;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<u2.r, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6248a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(PopupLayout popupLayout) {
            super(1);
            this.f6248a = popupLayout;
        }

        public final void a(u2.r rVar) {
            u2.r rVarN = rVar.N();
            Intrinsics.checkNotNull(rVarN);
            this.f6248a.w(rVarN);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((u2.r) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "<unused var>", "Lu3/b;", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class g implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u3.t f6250b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f6251a = new a();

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

        g(PopupLayout popupLayout, u3.t tVar) {
            this.f6249a = popupLayout;
            this.f6250b = tVar;
        }

        @Override // u2.d0
        public final e0 e(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) {
            this.f6249a.setParentLayoutDirection(this.f6250b);
            return androidx.compose.ui.layout.m.q1(mVar, 0, 0, null, a.f6251a, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f6252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f6254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f6255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f6257f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(q qVar, Function0<Unit> function0, r rVar, Function2<? super Composer, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6252a = qVar;
            this.f6253b = function0;
            this.f6254c = rVar;
            this.f6255d = function2;
            this.f6256e = i6;
            this.f6257f = i7;
        }

        public final void a(Composer composer, int i6) {
            b.a(this.f6252a, this.f6253b, this.f6254c, this.f6255d, composer, k2.a(this.f6256e | 1), this.f6257f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f6258a = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,955:1\n1282#2,6:956\n1282#2,6:962\n1282#2,6:970\n431#3,2:968\n458#3:1006\n80#4,6:976\n87#4,3:991\n90#4,2:1000\n94#4:1005\n391#5,9:982\n400#5,3:1002\n4360#6,6:994\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n*L\n319#1:956,6\n321#1:962,6\n318#1:970,6\n318#1:968,2\n318#1:1006\n318#1:976,6\n318#1:991,3\n318#1:1000,2\n318#1:1005\n318#1:982,9\n318#1:1002,3\n318#1:994,6\n*E\n"})
    static final class j extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<Function2<Composer, Integer, Unit>> f6260b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld3/f0;", "", "invoke", "(Ld3/f0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<f0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f6261a = new a();

            a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(f0 f0Var) {
                p004d3.d0.Q(f0Var);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$j$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
        static final class C0082b extends Lambda implements Function1<u3.r, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ PopupLayout f6262a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0082b(PopupLayout popupLayout) {
                super(1);
                this.f6262a = popupLayout;
            }

            public final void a(long j6) {
                this.f6262a.m44setPopupContentSizefhxjrPA(u3.r.b(j6));
                this.f6262a.y();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((u3.r) obj).getPackedValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(PopupLayout popupLayout, n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
            super(2);
            this.f6259a = popupLayout;
            this.f6260b = n3Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-297523940, i6, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:317)");
            }
            Modifier.Companion aVar = Modifier.INSTANCE;
            Object objO = composer.O();
            Composer.Companion aVar2 = Composer.INSTANCE;
            if (objO == aVar2.a()) {
                objO = a.f6261a;
                composer.I(objO);
            }
            Modifier modifierF = u.f(aVar, false, (Function1) objO, 1, null);
            boolean zR = composer.R(this.f6259a);
            PopupLayout popupLayout = this.f6259a;
            Object objO2 = composer.O();
            if (zR || objO2 == aVar2.a()) {
                objO2 = new C0082b(popupLayout);
                composer.I(objO2);
            }
            Modifier modifierA = c2.a.a(androidx.compose.ui.layout.s.a(modifierF, (Function1) objO2), this.f6259a.getCanCalculatePosition() ? 1.0f : 0.0f);
            Function2 function2B = b.b(this.f6260b);
            Object objO3 = composer.O();
            if (objO3 == aVar2.a()) {
                objO3 = androidx.compose.ui.window.c.f6263a;
                composer.I(objO3);
            }
            d0 d0Var = (d0) objO3;
            int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion aVar3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = aVar3.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0Var, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2<w2.g, Integer, Unit> function2B2 = aVar3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B2);
            }
            q3.b(composerA, modifierE, aVar3.f());
            function2B.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void a(q qVar, Function0<Unit> function0, r rVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7) {
        int i8;
        Function0<Unit> function1;
        int i9;
        r rVar2;
        int i10;
        int i11;
        boolean z6;
        Function0<Unit> function3;
        r rVar3;
        d3 d3VarF;
        Function0<Unit> function4;
        r rVar4;
        View view;
        u3.d dVar;
        String str;
        u3.t tVar;
        p008k1.t tVarE;
        n3 n3VarO;
        Object objO;
        Composer.Companion aVar;
        UUID uuid;
        Object objO2;
        String str2;
        boolean z7;
        char c7;
        PopupLayout popupLayout;
        int i12;
        boolean z8;
        int i13;
        boolean z9;
        boolean zChanged;
        Object objO3;
        boolean z10;
        boolean z11;
        boolean zChanged2;
        Object objO4;
        int i14;
        boolean z12;
        boolean z13;
        Object objO5;
        boolean zR;
        Object objO6;
        boolean zR2;
        Object objO7;
        boolean zR3;
        Object objO8;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        q qVar2 = qVar;
        Composer composerD = composer.D(-1772091631);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(qVar2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i8 |= composerD.R(function1) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    rVar2 = rVar;
                    if (composerD.changed(rVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (composerD.R(function2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                    }
                    view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
                    dVar = (u3.d) composerD.p(g1.f());
                    str = (String) composerD.p(f6229a);
                    tVar = (u3.t) composerD.p(g1.l());
                    tVarE = p008k1.g.e(composerD, 0);
                    n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i8 >> 9) & 14);
                    Object[] objArr = new Object[0];
                    objO = composerD.O();
                    aVar = Composer.INSTANCE;
                    if (objO == aVar.a()) {
                        objO = i.f6258a;
                        composerD.I(objO);
                    }
                    uuid = (UUID) u1.h.g(objArr, (Function0) objO, composerD, 48);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        str2 = str;
                        c7 = 256;
                        PopupLayout popupLayout2 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                        qVar2 = qVar2;
                        z7 = true;
                        popupLayout2.r(tVarE, s1.v.c(-297523940, true, new j(popupLayout2, n3VarO)));
                        composerD.I(popupLayout2);
                        objO2 = popupLayout2;
                    } else {
                        str2 = str;
                        z7 = true;
                        c7 = 256;
                    }
                    popupLayout = (PopupLayout) objO2;
                    boolean zR4 = composerD.R(popupLayout);
                    i12 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i12 == 32) {
                        z8 = z7;
                    } else {
                        z8 = false;
                    }
                    boolean z14 = zR4 | z8;
                    i13 = i8 & 896;
                    if (i13 == c7) {
                        z9 = z7;
                    } else {
                        z9 = false;
                    }
                    zChanged = z14 | z9 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                    objO3 = composerD.O();
                    if (zChanged || objO3 == aVar.a()) {
                        objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(popupLayout, (Function1) objO3, composerD, 0);
                    boolean zR5 = composerD.R(popupLayout);
                    if (i12 == 32) {
                        z10 = z7;
                    } else {
                        z10 = false;
                    }
                    boolean z15 = zR5 | z10;
                    if (i13 == c7) {
                        z11 = z7;
                    } else {
                        z11 = false;
                    }
                    zChanged2 = z15 | z11 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                    objO4 = composerD.O();
                    if (zChanged2 || objO4 == aVar.a()) {
                        objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                        composerD.I(objO4);
                    }
                    p008k1.Function0.i((Function0) objO4, composerD, 0);
                    boolean zR6 = composerD.R(popupLayout);
                    i14 = i8 & 14;
                    if (i14 == 4) {
                        z12 = z7;
                    } else {
                        z12 = false;
                    }
                    z13 = zR6 | z12;
                    objO5 = composerD.O();
                    if (z13 || objO5 == aVar.a()) {
                        objO5 = new d(popupLayout, qVar2);
                        composerD.I(objO5);
                    }
                    p008k1.Function0.c(qVar2, (Function1) objO5, composerD, i14);
                    zR = composerD.R(popupLayout);
                    objO6 = composerD.O();
                    if (zR || objO6 == aVar.a()) {
                        objO6 = new e(popupLayout, null);
                        composerD.I(objO6);
                    }
                    p008k1.Function0.g(popupLayout, (Function2) objO6, composerD, 0);
                    Modifier.Companion aVar2 = Modifier.INSTANCE;
                    zR2 = composerD.R(popupLayout);
                    objO7 = composerD.O();
                    if (zR2 || objO7 == aVar.a()) {
                        objO7 = new f(popupLayout);
                        composerD.I(objO7);
                    }
                    Modifier modifierA = androidx.compose.ui.layout.o.a(aVar2, (Function1) objO7);
                    zR3 = composerD.R(popupLayout) | composerD.z(tVar.ordinal());
                    objO8 = composerD.O();
                    if (zR3 || objO8 == aVar.a()) {
                        objO8 = new g(popupLayout, tVar);
                        composerD.I(objO8);
                    }
                    d0 d0Var = (d0) objO8;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion aVar3 = w2.g.INSTANCE;
                    function0A = aVar3.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var, aVar3.e());
                    q3.b(composerA, c0VarI, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar3.f());
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function4;
                    rVar3 = rVar4;
                } else {
                    composerD.r();
                    function3 = function1;
                    rVar3 = rVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new h(qVar2, function3, rVar3, function2, i6, i7));
                }
            }
            i8 |= 384;
            rVar2 = rVar;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                }
                view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
                dVar = (u3.d) composerD.p(g1.f());
                str = (String) composerD.p(f6229a);
                tVar = (u3.t) composerD.p(g1.l());
                tVarE = p008k1.g.e(composerD, 0);
                n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i8 >> 9) & 14);
                Object[] objArr2 = new Object[0];
                objO = composerD.O();
                aVar = Composer.INSTANCE;
                if (objO == aVar.a()) {
                    objO = i.f6258a;
                    composerD.I(objO);
                }
                uuid = (UUID) u1.h.g(objArr2, (Function0) objO, composerD, 48);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    str2 = str;
                    c7 = 256;
                    PopupLayout popupLayout3 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                    qVar2 = qVar2;
                    z7 = true;
                    popupLayout3.r(tVarE, s1.v.c(-297523940, true, new j(popupLayout3, n3VarO)));
                    composerD.I(popupLayout3);
                    objO2 = popupLayout3;
                } else {
                    str2 = str;
                    z7 = true;
                    c7 = 256;
                }
                popupLayout = (PopupLayout) objO2;
                boolean zR7 = composerD.R(popupLayout);
                i12 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i12 == 32) {
                    z8 = z7;
                } else {
                    z8 = false;
                }
                boolean z16 = zR7 | z8;
                i13 = i8 & 896;
                if (i13 == c7) {
                    z9 = z7;
                } else {
                    z9 = false;
                }
                zChanged = z16 | z9 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO3);
                } else {
                    objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO3);
                }
                p008k1.Function0.c(popupLayout, (Function1) objO3, composerD, 0);
                boolean zR8 = composerD.R(popupLayout);
                if (i12 == 32) {
                    z10 = z7;
                } else {
                    z10 = false;
                }
                boolean z17 = zR8 | z10;
                if (i13 == c7) {
                    z11 = z7;
                } else {
                    z11 = false;
                }
                zChanged2 = z17 | z11 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                objO4 = composerD.O();
                if (zChanged2) {
                    objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO4);
                } else {
                    objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO4);
                }
                p008k1.Function0.i((Function0) objO4, composerD, 0);
                boolean zR9 = composerD.R(popupLayout);
                i14 = i8 & 14;
                if (i14 == 4) {
                    z12 = z7;
                } else {
                    z12 = false;
                }
                z13 = zR9 | z12;
                objO5 = composerD.O();
                if (z13) {
                    objO5 = new d(popupLayout, qVar2);
                    composerD.I(objO5);
                } else {
                    objO5 = new d(popupLayout, qVar2);
                    composerD.I(objO5);
                }
                p008k1.Function0.c(qVar2, (Function1) objO5, composerD, i14);
                zR = composerD.R(popupLayout);
                objO6 = composerD.O();
                if (zR) {
                    objO6 = new e(popupLayout, null);
                    composerD.I(objO6);
                } else {
                    objO6 = new e(popupLayout, null);
                    composerD.I(objO6);
                }
                p008k1.Function0.g(popupLayout, (Function2) objO6, composerD, 0);
                Modifier.Companion aVar4 = Modifier.INSTANCE;
                zR2 = composerD.R(popupLayout);
                objO7 = composerD.O();
                if (zR2) {
                    objO7 = new f(popupLayout);
                    composerD.I(objO7);
                } else {
                    objO7 = new f(popupLayout);
                    composerD.I(objO7);
                }
                Modifier modifierA2 = androidx.compose.ui.layout.o.a(aVar4, (Function1) objO7);
                zR3 = composerD.R(popupLayout) | composerD.z(tVar.ordinal());
                objO8 = composerD.O();
                if (zR3) {
                    objO8 = new g(popupLayout, tVar);
                    composerD.I(objO8);
                } else {
                    objO8 = new g(popupLayout, tVar);
                    composerD.I(objO8);
                }
                d0 d0Var2 = (d0) objO8;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA2);
                w2.g.Companion aVar5 = w2.g.INSTANCE;
                function0A = aVar5.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var2, aVar5.e());
                q3.b(composerA, c0VarI2, aVar5.g());
                function2B = aVar5.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar5.f());
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function4;
                rVar3 = rVar4;
            } else {
                composerD.r();
                function3 = function1;
                rVar3 = rVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new h(qVar2, function3, rVar3, function2, i6, i7));
            }
        }
        i8 |= 48;
        function1 = function0;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                rVar2 = rVar;
                if (composerD.changed(rVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
                }
                view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
                dVar = (u3.d) composerD.p(g1.f());
                str = (String) composerD.p(f6229a);
                tVar = (u3.t) composerD.p(g1.l());
                tVarE = p008k1.g.e(composerD, 0);
                n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i8 >> 9) & 14);
                Object[] objArr3 = new Object[0];
                objO = composerD.O();
                aVar = Composer.INSTANCE;
                if (objO == aVar.a()) {
                    objO = i.f6258a;
                    composerD.I(objO);
                }
                uuid = (UUID) u1.h.g(objArr3, (Function0) objO, composerD, 48);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    str2 = str;
                    c7 = 256;
                    PopupLayout popupLayout4 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                    qVar2 = qVar2;
                    z7 = true;
                    popupLayout4.r(tVarE, s1.v.c(-297523940, true, new j(popupLayout4, n3VarO)));
                    composerD.I(popupLayout4);
                    objO2 = popupLayout4;
                } else {
                    str2 = str;
                    z7 = true;
                    c7 = 256;
                }
                popupLayout = (PopupLayout) objO2;
                boolean zR10 = composerD.R(popupLayout);
                i12 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i12 == 32) {
                    z8 = z7;
                } else {
                    z8 = false;
                }
                boolean z18 = zR10 | z8;
                i13 = i8 & 896;
                if (i13 == c7) {
                    z9 = z7;
                } else {
                    z9 = false;
                }
                zChanged = z18 | z9 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO3);
                } else {
                    objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO3);
                }
                p008k1.Function0.c(popupLayout, (Function1) objO3, composerD, 0);
                boolean zR11 = composerD.R(popupLayout);
                if (i12 == 32) {
                    z10 = z7;
                } else {
                    z10 = false;
                }
                boolean z19 = zR11 | z10;
                if (i13 == c7) {
                    z11 = z7;
                } else {
                    z11 = false;
                }
                zChanged2 = z19 | z11 | composerD.changed(str2) | composerD.z(tVar.ordinal());
                objO4 = composerD.O();
                if (zChanged2) {
                    objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO4);
                } else {
                    objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                    composerD.I(objO4);
                }
                p008k1.Function0.i((Function0) objO4, composerD, 0);
                boolean zR12 = composerD.R(popupLayout);
                i14 = i8 & 14;
                if (i14 == 4) {
                    z12 = z7;
                } else {
                    z12 = false;
                }
                z13 = zR12 | z12;
                objO5 = composerD.O();
                if (z13) {
                    objO5 = new d(popupLayout, qVar2);
                    composerD.I(objO5);
                } else {
                    objO5 = new d(popupLayout, qVar2);
                    composerD.I(objO5);
                }
                p008k1.Function0.c(qVar2, (Function1) objO5, composerD, i14);
                zR = composerD.R(popupLayout);
                objO6 = composerD.O();
                if (zR) {
                    objO6 = new e(popupLayout, null);
                    composerD.I(objO6);
                } else {
                    objO6 = new e(popupLayout, null);
                    composerD.I(objO6);
                }
                p008k1.Function0.g(popupLayout, (Function2) objO6, composerD, 0);
                Modifier.Companion aVar6 = Modifier.INSTANCE;
                zR2 = composerD.R(popupLayout);
                objO7 = composerD.O();
                if (zR2) {
                    objO7 = new f(popupLayout);
                    composerD.I(objO7);
                } else {
                    objO7 = new f(popupLayout);
                    composerD.I(objO7);
                }
                Modifier modifierA3 = androidx.compose.ui.layout.o.a(aVar6, (Function1) objO7);
                zR3 = composerD.R(popupLayout) | composerD.z(tVar.ordinal());
                objO8 = composerD.O();
                if (zR3) {
                    objO8 = new g(popupLayout, tVar);
                    composerD.I(objO8);
                } else {
                    objO8 = new g(popupLayout, tVar);
                    composerD.I(objO8);
                }
                d0 d0Var3 = (d0) objO8;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA3);
                w2.g.Companion aVar7 = w2.g.INSTANCE;
                function0A = aVar7.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var3, aVar7.e());
                q3.b(composerA, c0VarI3, aVar7.g());
                function2B = aVar7.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar7.f());
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function4;
                rVar3 = rVar4;
            } else {
                composerD.r();
                function3 = function1;
                rVar3 = rVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new h(qVar2, function3, rVar3, function2, i6, i7));
            }
        }
        i8 |= 384;
        rVar2 = rVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.R(function2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1772091631, i8, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
            }
            view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
            dVar = (u3.d) composerD.p(g1.f());
            str = (String) composerD.p(f6229a);
            tVar = (u3.t) composerD.p(g1.l());
            tVarE = p008k1.g.e(composerD, 0);
            n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i8 >> 9) & 14);
            Object[] objArr4 = new Object[0];
            objO = composerD.O();
            aVar = Composer.INSTANCE;
            if (objO == aVar.a()) {
                objO = i.f6258a;
                composerD.I(objO);
            }
            uuid = (UUID) u1.h.g(objArr4, (Function0) objO, composerD, 48);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                str2 = str;
                c7 = 256;
                PopupLayout popupLayout5 = new PopupLayout(function4, rVar4, str2, view, dVar, qVar2, uuid, null, 128, null);
                qVar2 = qVar2;
                z7 = true;
                popupLayout5.r(tVarE, s1.v.c(-297523940, true, new j(popupLayout5, n3VarO)));
                composerD.I(popupLayout5);
                objO2 = popupLayout5;
            } else {
                str2 = str;
                z7 = true;
                c7 = 256;
            }
            popupLayout = (PopupLayout) objO2;
            boolean zR13 = composerD.R(popupLayout);
            i12 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
            if (i12 == 32) {
                z8 = z7;
            } else {
                z8 = false;
            }
            boolean z110 = zR13 | z8;
            i13 = i8 & 896;
            if (i13 == c7) {
                z9 = z7;
            } else {
                z9 = false;
            }
            zChanged = z110 | z9 | composerD.changed(str2) | composerD.z(tVar.ordinal());
            objO3 = composerD.O();
            if (zChanged) {
                objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                composerD.I(objO3);
            } else {
                objO3 = new C0081b(popupLayout, function4, rVar4, str2, tVar);
                composerD.I(objO3);
            }
            p008k1.Function0.c(popupLayout, (Function1) objO3, composerD, 0);
            boolean zR14 = composerD.R(popupLayout);
            if (i12 == 32) {
                z10 = z7;
            } else {
                z10 = false;
            }
            boolean z111 = zR14 | z10;
            if (i13 == c7) {
                z11 = z7;
            } else {
                z11 = false;
            }
            zChanged2 = z111 | z11 | composerD.changed(str2) | composerD.z(tVar.ordinal());
            objO4 = composerD.O();
            if (zChanged2) {
                objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                composerD.I(objO4);
            } else {
                objO4 = new c(popupLayout, function4, rVar4, str2, tVar);
                composerD.I(objO4);
            }
            p008k1.Function0.i((Function0) objO4, composerD, 0);
            boolean zR15 = composerD.R(popupLayout);
            i14 = i8 & 14;
            if (i14 == 4) {
                z12 = z7;
            } else {
                z12 = false;
            }
            z13 = zR15 | z12;
            objO5 = composerD.O();
            if (z13) {
                objO5 = new d(popupLayout, qVar2);
                composerD.I(objO5);
            } else {
                objO5 = new d(popupLayout, qVar2);
                composerD.I(objO5);
            }
            p008k1.Function0.c(qVar2, (Function1) objO5, composerD, i14);
            zR = composerD.R(popupLayout);
            objO6 = composerD.O();
            if (zR) {
                objO6 = new e(popupLayout, null);
                composerD.I(objO6);
            } else {
                objO6 = new e(popupLayout, null);
                composerD.I(objO6);
            }
            p008k1.Function0.g(popupLayout, (Function2) objO6, composerD, 0);
            Modifier.Companion aVar8 = Modifier.INSTANCE;
            zR2 = composerD.R(popupLayout);
            objO7 = composerD.O();
            if (zR2) {
                objO7 = new f(popupLayout);
                composerD.I(objO7);
            } else {
                objO7 = new f(popupLayout);
                composerD.I(objO7);
            }
            Modifier modifierA4 = androidx.compose.ui.layout.o.a(aVar8, (Function1) objO7);
            zR3 = composerD.R(popupLayout) | composerD.z(tVar.ordinal());
            objO8 = composerD.O();
            if (zR3) {
                objO8 = new g(popupLayout, tVar);
                composerD.I(objO8);
            } else {
                objO8 = new g(popupLayout, tVar);
                composerD.I(objO8);
            }
            d0 d0Var4 = (d0) objO8;
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierA4);
            w2.g.Companion aVar9 = w2.g.INSTANCE;
            function0A = aVar9.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0Var4, aVar9.e());
            q3.b(composerA, c0VarI4, aVar9.g());
            function2B = aVar9.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar9.f());
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function3 = function4;
            rVar3 = rVar4;
        } else {
            composerD.r();
            function3 = function1;
            rVar3 = rVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new h(qVar2, function3, rVar3, function2, i6, i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<Composer, Integer, Unit> b(n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
        return n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(boolean z6, s sVar, boolean z7) {
        int i6 = !z6 ? 262152 : 262144;
        if (sVar == s.SecureOn) {
            i6 |= 8192;
        }
        return !z7 ? i6 | 512 : i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(r rVar, boolean z6) {
        if (rVar.getInheritSecurePolicy() && z6) {
            return rVar.getFlags() | 8192;
        }
        return (!rVar.getInheritSecurePolicy() || z6) ? rVar.getFlags() : rVar.getFlags() & (-8193);
    }

    public static final boolean i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.p j(Rect rect) {
        return new u3.p(rect.left, rect.top, rect.right, rect.bottom);
    }
}
