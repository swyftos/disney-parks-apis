package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.q;
import androidx.compose.material3.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.v2;
import j1.a2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.y0;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p004i1.ij;
import p004i1.k8;
import p004i1.wa;
import p008n1.b2;
import p008n1.b3;
import p008n1.e4;
import p008n1.i0;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import p008n1.z1;
import p008n1.z4;
import t2.j0;
import t2.t0;
import x2.c0;
import x2.e0;
import x2.r;
import x2.s;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aN\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aa\u0010\u001a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\"\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010%\u001a\u00020\u001e*\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u000e\"\u0018\u0010-\u001a\u00020\u0000*\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0018\u0010/\u001a\u00020\u0000*\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,*8\b\u0007\u00108\"\u00020\f2\u00020\fB*\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u001c\b3\u0012\u0018\b\u000bB\u0014\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0006\b7\u0012\u0002\b\f¨\u0006<²\u0006\u0010\u00109\u001a\u0004\u0018\u00010$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "expanded", "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/material3/c;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Landroidx/compose/material3/b;", "that", "F", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lkotlin/Function0;", "anchorType", "Ln1/b2;", "alwaysFocusable", "", "expandedDescription", "collapsedDescription", "toggleDescription", "Landroidx/compose/ui/platform/v2;", "keyboardController", "B", "(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Ln1/b2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v2;)Landroidx/compose/ui/e;", "Lx3/p;", "windowBounds", "Lh2/g;", "anchorBounds", "", "verticalMargin", "A", "(Lx3/p;Lh2/g;I)I", "Lx2/r;", "E", "(Lx2/r;)Lh2/g;", "Lx3/h;", "a", "ExposedDropdownMenuItemHorizontalPadding", "Lr2/b;", "G", "(Landroid/view/KeyEvent;)Z", "isClick", "H", "isEnterMinusSpacebar", "Lkotlin/Deprecated;", "message", "Renamed to ExposedDropdownMenuAnchorType", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "ExposedDropdownMenuAnchorType", "imports", "MenuAnchorType", "anchorCoordinates", "anchorWidth", "menuMaxHeight", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1564\n1#3:1539\n1282#4,6:1540\n1282#4,6:1546\n1282#4,6:1552\n1282#4,6:1558\n1282#4,6:1568\n1282#4,6:1574\n1282#4,6:1580\n1282#4,6:1586\n1282#4,6:1633\n1282#4,6:1639\n1282#4,6:1645\n66#5:1565\n69#5:1566\n72#5:1567\n70#6:1592\n67#6,9:1593\n77#6:1632\n79#7,6:1602\n86#7,3:1617\n89#7,2:1626\n93#7:1631\n347#8,9:1608\n356#8,3:1628\n4206#9,6:1620\n85#10:1651\n117#10,2:1652\n78#11:1654\n111#11,2:1655\n78#11:1657\n111#11,2:1658\n54#12:1660\n85#13:1661\n113#14:1662\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n*L\n144#1:1538\n153#1:1564\n148#1:1540,6\n149#1:1546,6\n150#1:1552,6\n152#1:1558,6\n157#1:1568,6\n160#1:1574,6\n163#1:1580,6\n218#1:1586,6\n233#1:1633,6\n243#1:1639,6\n247#1:1645,6\n154#1:1565\n155#1:1566\n156#1:1567\n217#1:1592\n217#1:1593,9\n217#1:1632\n217#1:1602,6\n217#1:1617,3\n217#1:1626,2\n217#1:1631\n217#1:1608,9\n217#1:1628,3\n217#1:1620,6\n148#1:1651\n148#1:1652,2\n149#1:1654\n149#1:1655,2\n150#1:1657\n150#1:1658,2\n220#1:1660\n220#1:1661\n1536#1:1662\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4664a = x3.h.h(16);

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/material3/e$a", "Landroidx/compose/material3/d;", "Landroidx/compose/ui/e;", "Landroidx/compose/material3/b;", "type", "", "enabled", "k", "(Landroidx/compose/ui/e;Ljava/lang/String;Z)Landroidx/compose/ui/e;", "matchAnchorWidth", "h", "(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/e;", "j", "()Ljava/lang/String;", "anchorType", "i", "()Z", "alwaysFocusable", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f4665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f4667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f4668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f4670g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ v2 f4671h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b2<androidx.compose.material3.b> f4672i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f4673j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z1 f4674k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z1 f4675l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.focus.k kVar, boolean z5, b2<Boolean> b2Var, String str, String str2, String str3, v2 v2Var, b2<androidx.compose.material3.b> b2Var2, Function1<? super Boolean, Unit> function1, z1 z1Var, z1 z1Var2) {
            this.f4665b = kVar;
            this.f4666c = z5;
            this.f4667d = b2Var;
            this.f4668e = str;
            this.f4669f = str2;
            this.f4670g = str3;
            this.f4671h = v2Var;
            this.f4672i = b2Var2;
            this.f4673j = function1;
            this.f4674k = z1Var;
            this.f4675l = z1Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 q(boolean z5, z1 z1Var, z1 z1Var2, androidx.compose.ui.layout.m mVar, c0 c0Var, x3.b bVar) {
            int iG = x3.c.g(bVar.getValue(), e.p(z1Var));
            int iF = x3.c.f(bVar.getValue(), e.r(z1Var2));
            int iN = z5 ? iG : x3.b.n(bVar.getValue());
            if (!z5) {
                iG = x3.b.l(bVar.getValue());
            }
            final v vVarU0 = c0Var.u0(x3.b.d(bVar.getValue(), iN, iG, 0, iF, 4, null));
            return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: i1.w6
                public final Object invoke(Object obj) {
                    return e.a.r(vVarU0, (v.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit r(v vVar, v.a aVar) {
            v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(String str, b2 b2Var) {
            if (e.F(str, ((androidx.compose.material3.b) b2Var.getValue()).getName())) {
                b2Var.setValue(androidx.compose.material3.b.d(str));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit t(b2 b2Var, String str, Function1 function1, boolean z5) {
            b2Var.setValue(androidx.compose.material3.b.d(str));
            function1.invoke(Boolean.valueOf(!z5));
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.material3.c
        public androidx.compose.ui.e h(androidx.compose.ui.e eVar, final boolean z5) {
            final z1 z1Var = this.f4674k;
            final z1 z1Var2 = this.f4675l;
            return androidx.compose.ui.layout.j.a(eVar, new Function3() { // from class: i1.t6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.a.q(z5, z1Var, z1Var2, (m) obj, (c0) obj2, (b) obj3);
                }
            });
        }

        @Override // androidx.compose.material3.c
        public boolean i() {
            return this.f4667d.getValue().booleanValue();
        }

        @Override // androidx.compose.material3.c
        public String j() {
            return this.f4672i.getValue().getName();
        }

        @Override // androidx.compose.material3.c
        public androidx.compose.ui.e k(androidx.compose.ui.e eVar, final String str, boolean z5) {
            androidx.compose.ui.e eVarB;
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.l.a(eVar, this.f4665b);
            final b2<androidx.compose.material3.b> b2Var = this.f4672i;
            androidx.compose.ui.e eVarThen = eVarA.then(new ExposedDropdownMenuAnchorElement(new Function0() { // from class: i1.u6
                public final Object invoke() {
                    return e.a.s(str, b2Var);
                }
            }));
            if (z5) {
                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                final boolean z6 = this.f4666c;
                final b2<androidx.compose.material3.b> b2Var2 = this.f4672i;
                final Function1<Boolean, Unit> function1 = this.f4673j;
                eVarB = e.B(companion, z6, new Function0() { // from class: i1.v6
                    public final Object invoke() {
                        return e.a.t(b2Var2, str, function1, z6);
                    }
                }, str, this.f4667d, this.f4668e, this.f4669f, this.f4670g, this.f4671h);
            } else {
                eVarB = androidx.compose.ui.e.INSTANCE;
            }
            return eVarThen.then(eVarB);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4677b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ExposedDropdownMenuKt$expandable$1$1", f = "ExposedDropdownMenu.kt", i = {0}, l = {1426, 1430}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4678o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f4679p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ String f4680q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f4681r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f4680q = str;
                this.f4681r = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f4680q, this.f4681r, continuation);
                aVar.f4679p = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
            
                if (r11 == r0) goto L19;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.f4678o
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L24
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7 = r10
                    goto L5f
                L13:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1b:
                    java.lang.Object r1 = r10.f4679p
                    t2.c r1 = (t2.c) r1
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7 = r10
                    goto L3e
                L24:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = r10.f4679p
                    r4 = r11
                    t2.c r4 = (t2.c) r4
                    t2.q r6 = t2.q.Initial
                    r10.f4679p = r4
                    r10.f4678o = r3
                    r5 = 0
                    r8 = 1
                    r9 = 0
                    r7 = r10
                    java.lang.Object r11 = p001d0.e2.f(r4, r5, r6, r7, r8, r9)
                    if (r11 != r0) goto L3d
                    goto L5e
                L3d:
                    r1 = r4
                L3e:
                    t2.a0 r11 = (t2.PointerInputChange) r11
                    java.lang.String r10 = r7.f4680q
                    androidx.compose.material3.b$a r3 = androidx.compose.material3.b.INSTANCE
                    java.lang.String r3 = r3.c()
                    boolean r10 = androidx.compose.material3.b.g(r10, r3)
                    if (r10 == 0) goto L51
                    r11.a()
                L51:
                    t2.q r10 = t2.q.Initial
                    r11 = 0
                    r7.f4679p = r11
                    r7.f4678o = r2
                    java.lang.Object r11 = p001d0.e2.s(r1, r10, r7)
                    if (r11 != r0) goto L5f
                L5e:
                    return r0
                L5f:
                    t2.a0 r11 = (t2.PointerInputChange) r11
                    if (r11 == 0) goto L68
                    kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r7.f4681r
                    r10.invoke()
                L68:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.e.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(String str, Function0<Unit> function0) {
            this.f4676a = str;
            this.f4677b = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = y0.d(j0Var, new a(this.f4676a, this.f4677b, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function1<r2.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f4685d;

        c(String str, Function0<Unit> function0, boolean z5, b2<Boolean> b2Var) {
            this.f4682a = str;
            this.f4683b = function0;
            this.f4684c = z5;
            this.f4685d = b2Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (e.G(keyEvent)) {
                if (!androidx.compose.material3.b.g(this.f4682a, androidx.compose.material3.b.INSTANCE.a())) {
                    this.f4683b.invoke();
                } else if (e.H(keyEvent)) {
                    this.f4683b.invoke();
                    return Boolean.TRUE;
                }
            }
            if (androidx.compose.material3.b.g(this.f4682a, androidx.compose.material3.b.INSTANCE.a()) && this.f4684c) {
                long jA = r2.d.a(keyEvent);
                r2.a.Companion companion = r2.a.INSTANCE;
                if (r2.a.s(jA, companion.q()) || r2.a.s(r2.d.a(keyEvent), companion.c()) || r2.a.s(r2.d.a(keyEvent), companion.f())) {
                    b2<Boolean> b2Var = this.f4685d;
                    Boolean bool = Boolean.TRUE;
                    b2Var.setValue(bool);
                    return bool;
                }
            }
            b2<Boolean> b2Var2 = this.f4685d;
            Boolean bool2 = Boolean.FALSE;
            b2Var2.setValue(bool2);
            return bool2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((r2.b) obj).getNativeKeyEvent());
        }
    }

    private static final int A(x3.p pVar, h2.g gVar, int i6) {
        if (gVar == null) {
            return 0;
        }
        int top = pVar.getTop() + i6;
        int bottom = pVar.getBottom() - i6;
        return Math.max((gVar.getTop() > ((float) pVar.getBottom()) || gVar.getBottom() < ((float) pVar.getTop())) ? bottom - top : MathKt.roundToInt(Math.max(gVar.getTop() - top, bottom - gVar.getBottom())), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e B(androidx.compose.ui.e eVar, final boolean z5, final Function0<Unit> function0, final String str, b2<Boolean> b2Var, final String str2, final String str3, final String str4, final v2 v2Var) {
        return u.f(androidx.compose.ui.input.key.a.b(t0.c(eVar, function0, new b(str, function0)), new c(str, function0, z5, b2Var)), false, new Function1() { // from class: i1.r6
            public final Object invoke(Object obj) {
                return e.C(str, z5, str2, str3, str4, function0, v2Var, (g0) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(final String str, boolean z5, String str2, String str3, String str4, final Function0 function0, final v2 v2Var, g0 g0Var) {
        if (androidx.compose.material3.b.g(str, androidx.compose.material3.b.INSTANCE.c())) {
            d0.q0(g0Var, p002g3.j.INSTANCE.a());
            if (!z5) {
                str2 = str3;
            }
            d0.v0(g0Var, str2);
            d0.f0(g0Var, str4);
        } else {
            d0.q0(g0Var, p002g3.j.INSTANCE.d());
        }
        d0.C(g0Var, null, new Function0() { // from class: i1.s6
            public final Object invoke() {
                return Boolean.valueOf(e.D(function0, str, v2Var));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(Function0 function0, String str, v2 v2Var) {
        function0.invoke();
        if (!androidx.compose.material3.b.g(str, androidx.compose.material3.b.INSTANCE.a()) || v2Var == null) {
            return true;
        }
        v2Var.show();
        return true;
    }

    private static final h2.g E(r rVar) {
        return (rVar == null || !rVar.t()) ? h2.g.INSTANCE.a() : h2.h.c(s.f(rVar), x3.s.d(rVar.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(String str, String str2) {
        androidx.compose.material3.b.Companion companion = androidx.compose.material3.b.INSTANCE;
        if (androidx.compose.material3.b.g(str, companion.b()) || androidx.compose.material3.b.g(str, companion.a())) {
            return true;
        }
        if (androidx.compose.material3.b.g(str, companion.c())) {
            return androidx.compose.material3.b.g(str2, companion.c());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(KeyEvent keyEvent) {
        if (r2.c.e(r2.d.b(keyEvent), r2.c.INSTANCE.b())) {
            return H(keyEvent) || r2.a.s(r2.d.a(keyEvent), r2.a.INSTANCE.p());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(KeyEvent keyEvent) {
        long jA = r2.d.a(keyEvent);
        r2.a.Companion companion = r2.a.INSTANCE;
        return r2.a.s(jA, companion.b()) || r2.a.s(jA, companion.g()) || r2.a.s(jA, companion.m());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0239  */
    /* JADX WARN: Code duplicated, block: B:104:0x023d  */
    /* JADX WARN: Code duplicated, block: B:109:0x026c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0295  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:136:0x0305  */
    /* JADX WARN: Code duplicated, block: B:139:0x0319  */
    /* JADX WARN: Code duplicated, block: B:141:0x031e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0329  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x015b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0169  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175  */
    /* JADX WARN: Code duplicated, block: B:82:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0181  */
    /* JADX WARN: Code duplicated, block: B:88:0x019c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f0  */
    public static final void h(boolean z5, @NotNull final Function1<? super Boolean, Unit> function1, @Nullable androidx.compose.ui.e eVar, @NotNull Function3<? super androidx.compose.material3.c, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z6;
        final Function3<? super androidx.compose.material3.c, ? super p008n1.m, ? super Integer, Unit> function4;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        ij ijVarK;
        final int iR1;
        Object objN;
        p008n1.m.Companion companion;
        final b2 b2Var;
        Object objN2;
        z1 z1Var;
        Object objN3;
        z1 z1Var2;
        Object objN4;
        final androidx.compose.ui.focus.k kVar;
        v2 v2Var;
        String strB;
        String strB2;
        String strB3;
        Object objN5;
        b2 b2Var2;
        Object objN6;
        b2 b2Var3;
        int i10;
        boolean z7;
        int i11;
        boolean z8;
        boolean zChanged;
        Object aVar;
        z1 z1Var3;
        final z1 z1Var4;
        final ij ijVar;
        boolean zP;
        Object objN7;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        boolean z9;
        Object objN8;
        boolean z10;
        Object objN9;
        boolean zP2;
        Object objN10;
        final boolean z11 = z5;
        p008n1.m mVarA2 = mVar.A(1597265892);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.t(z11) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i12 = i7 & 4;
        if (i12 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA2.P(function3)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA2.e(z6, i8 & 1)) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1597265892, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)");
                }
                ijVarK = f.k(mVarA2, 0);
                x3.d dVar = (x3.d) mVarA2.l(g1.f());
                iR1 = dVar.r1(k8.n());
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = e4.a(0);
                    mVarA2.G(objN2);
                }
                z1Var = (z1) objN2;
                objN3 = mVarA2.N();
                if (objN3 == companion.a()) {
                    objN3 = e4.a(0);
                    mVarA2.G(objN3);
                }
                z1Var2 = (z1) objN3;
                objN4 = mVarA2.N();
                if (objN4 == companion.a()) {
                    objN4 = new androidx.compose.ui.focus.k();
                    mVarA2.G(objN4);
                }
                kVar = (androidx.compose.ui.focus.k) objN4;
                v2Var = (v2) mVarA2.l(g1.p());
                a2.Companion companion2 = a2.INSTANCE;
                strB = j1.b2.b(a2.a(wa.m3c_dropdown_menu_expanded), mVarA2, 0);
                strB2 = j1.b2.b(a2.a(wa.m3c_dropdown_menu_collapsed), mVarA2, 0);
                strB3 = j1.b2.b(a2.a(wa.m3c_dropdown_menu_toggle), mVarA2, 0);
                objN5 = mVarA2.N();
                if (objN5 == companion.a()) {
                    objN5 = q4.d(androidx.compose.material3.b.d(androidx.compose.material3.b.INSTANCE.b()), null, 2, null);
                    mVarA2.G(objN5);
                }
                b2Var2 = (b2) objN5;
                objN6 = mVarA2.N();
                if (objN6 == companion.a()) {
                    objN6 = q4.d(Boolean.FALSE, null, 2, null);
                    mVarA2.G(objN6);
                }
                b2Var3 = (b2) objN6;
                i10 = i8 & 14;
                if (i10 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                i11 = i8 & 112;
                if (i11 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = mVarA2.changed(dVar) | z7 | z8 | mVarA2.changed(ijVarK);
                Object objN11 = mVarA2.N();
                if (!zChanged || objN11 == companion.a()) {
                    z1Var3 = z1Var;
                    z1Var4 = z1Var2;
                    ijVar = ijVarK;
                    aVar = new a(kVar, z5, b2Var3, strB, strB2, strB3, v2Var, b2Var2, function1, z1Var3, z1Var4);
                    kVar = kVar;
                    z11 = z5;
                    mVarA2.G(aVar);
                } else {
                    z11 = z5;
                    z1Var3 = z1Var;
                    ijVar = ijVarK;
                    aVar = objN11;
                    z1Var4 = z1Var2;
                }
                a aVar2 = (a) aVar;
                zP = mVarA2.P(ijVar) | mVarA2.w(iR1);
                objN7 = mVarA2.N();
                if (zP || objN7 == companion.a()) {
                    final z1 z1Var5 = z1Var3;
                    final z1 z1Var6 = z1Var4;
                    final ij ijVar2 = ijVar;
                    objN7 = new Function1() { // from class: i1.m6
                        public final Object invoke(Object obj) {
                            return e.i(ijVar2, iR1, b2Var, z1Var5, z1Var6, (r) obj);
                        }
                    };
                    mVarA2.G(objN7);
                }
                androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(eVar4, (Function1) objN7);
                x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion3 = z2.g.INSTANCE;
                function0A = companion3.a();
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
                z4.b(mVarA, d0VarI, companion3.e());
                z4.b(mVarA, i0VarF, companion3.g());
                function2B = companion3.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function4 = function3;
                function4.invoke(aVar2, mVarA2, Integer.valueOf((i8 >> 6) & 112));
                mVarA2.i();
                if (z11) {
                    mVarA2.s(209894723);
                    zP2 = mVarA2.P(ijVar) | mVarA2.w(iR1);
                    objN10 = mVarA2.N();
                    if (zP2 || objN10 == companion.a()) {
                        objN10 = new Function0() { // from class: i1.n6
                            public final Object invoke() {
                                return e.j(ijVar, iR1, b2Var, z1Var4);
                            }
                        };
                        mVarA2.G(objN10);
                    }
                    f.d((Function0) objN10, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(210228190);
                    mVarA2.q();
                }
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN8 = mVarA2.N();
                if (z9 || objN8 == companion.a()) {
                    objN8 = new Function0() { // from class: i1.o6
                        public final Object invoke() {
                            return e.l(z11, kVar);
                        }
                    };
                    mVarA2.G(objN8);
                }
                p008n1.Function0.i((Function0) objN8, mVarA2, 0);
                if (i11 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objN9 = mVarA2.N();
                if (z10 || objN9 == companion.a()) {
                    objN9 = new Function0() { // from class: i1.p6
                        public final Object invoke() {
                            return e.m(function1);
                        }
                    };
                    mVarA2.G(objN9);
                }
                j1.d0.c(z11, (Function0) objN9, mVarA2, i10, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                function4 = function3;
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.q6
                    public final Object invoke(Object obj, Object obj2) {
                        return e.n(z11, function1, eVar3, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA2.P(function3)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA2.e(z6, i8 & 1)) {
            if (i12 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1597265892, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)");
            }
            ijVarK = f.k(mVarA2, 0);
            x3.d dVar2 = (x3.d) mVarA2.l(g1.f());
            iR1 = dVar2.r1(k8.n());
            objN = mVarA2.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(null, null, 2, null);
                mVarA2.G(objN);
            }
            b2Var = (b2) objN;
            objN2 = mVarA2.N();
            if (objN2 == companion.a()) {
                objN2 = e4.a(0);
                mVarA2.G(objN2);
            }
            z1Var = (z1) objN2;
            objN3 = mVarA2.N();
            if (objN3 == companion.a()) {
                objN3 = e4.a(0);
                mVarA2.G(objN3);
            }
            z1Var2 = (z1) objN3;
            objN4 = mVarA2.N();
            if (objN4 == companion.a()) {
                objN4 = new androidx.compose.ui.focus.k();
                mVarA2.G(objN4);
            }
            kVar = (androidx.compose.ui.focus.k) objN4;
            v2Var = (v2) mVarA2.l(g1.p());
            a2.Companion companion4 = a2.INSTANCE;
            strB = j1.b2.b(a2.a(wa.m3c_dropdown_menu_expanded), mVarA2, 0);
            strB2 = j1.b2.b(a2.a(wa.m3c_dropdown_menu_collapsed), mVarA2, 0);
            strB3 = j1.b2.b(a2.a(wa.m3c_dropdown_menu_toggle), mVarA2, 0);
            objN5 = mVarA2.N();
            if (objN5 == companion.a()) {
                objN5 = q4.d(androidx.compose.material3.b.d(androidx.compose.material3.b.INSTANCE.b()), null, 2, null);
                mVarA2.G(objN5);
            }
            b2Var2 = (b2) objN5;
            objN6 = mVarA2.N();
            if (objN6 == companion.a()) {
                objN6 = q4.d(Boolean.FALSE, null, 2, null);
                mVarA2.G(objN6);
            }
            b2Var3 = (b2) objN6;
            i10 = i8 & 14;
            if (i10 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            i11 = i8 & 112;
            if (i11 == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChanged = mVarA2.changed(dVar2) | z7 | z8 | mVarA2.changed(ijVarK);
            Object objN12 = mVarA2.N();
            if (zChanged) {
                z1Var3 = z1Var;
                z1Var4 = z1Var2;
                ijVar = ijVarK;
                aVar = new a(kVar, z5, b2Var3, strB, strB2, strB3, v2Var, b2Var2, function1, z1Var3, z1Var4);
                kVar = kVar;
                z11 = z5;
                mVarA2.G(aVar);
            } else {
                z1Var3 = z1Var;
                z1Var4 = z1Var2;
                ijVar = ijVarK;
                aVar = new a(kVar, z5, b2Var3, strB, strB2, strB3, v2Var, b2Var2, function1, z1Var3, z1Var4);
                kVar = kVar;
                z11 = z5;
                mVarA2.G(aVar);
            }
            a aVar3 = (a) aVar;
            zP = mVarA2.P(ijVar) | mVarA2.w(iR1);
            objN7 = mVarA2.N();
            if (zP) {
                final z1 z1Var7 = z1Var3;
                final z1 z1Var8 = z1Var4;
                final ij ijVar3 = ijVar;
                objN7 = new Function1() { // from class: i1.m6
                    public final Object invoke(Object obj) {
                        return e.i(ijVar3, iR1, b2Var, z1Var7, z1Var8, (r) obj);
                    }
                };
                mVarA2.G(objN7);
            } else {
                final z1 z1Var9 = z1Var3;
                final z1 z1Var10 = z1Var4;
                final ij ijVar4 = ijVar;
                objN7 = new Function1() { // from class: i1.m6
                    public final Object invoke(Object obj) {
                        return e.i(ijVar4, iR1, b2Var, z1Var9, z1Var10, (r) obj);
                    }
                };
                mVarA2.G(objN7);
            }
            androidx.compose.ui.e eVarA2 = androidx.compose.ui.layout.o.a(eVar4, (Function1) objN7);
            x2.d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA2);
            z2.g.Companion companion5 = z2.g.INSTANCE;
            function0A = companion5.a();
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
            z4.b(mVarA, d0VarI2, companion5.e());
            z4.b(mVarA, i0VarF2, companion5.g());
            function2B = companion5.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion5.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3814a;
            function4 = function3;
            function4.invoke(aVar3, mVarA2, Integer.valueOf((i8 >> 6) & 112));
            mVarA2.i();
            if (z11) {
                mVarA2.s(209894723);
                zP2 = mVarA2.P(ijVar) | mVarA2.w(iR1);
                objN10 = mVarA2.N();
                if (zP2) {
                    objN10 = new Function0() { // from class: i1.n6
                        public final Object invoke() {
                            return e.j(ijVar, iR1, b2Var, z1Var4);
                        }
                    };
                    mVarA2.G(objN10);
                } else {
                    objN10 = new Function0() { // from class: i1.n6
                        public final Object invoke() {
                            return e.j(ijVar, iR1, b2Var, z1Var4);
                        }
                    };
                    mVarA2.G(objN10);
                }
                f.d((Function0) objN10, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(210228190);
                mVarA2.q();
            }
            if (i10 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            objN8 = mVarA2.N();
            if (z9) {
                objN8 = new Function0() { // from class: i1.o6
                    public final Object invoke() {
                        return e.l(z11, kVar);
                    }
                };
                mVarA2.G(objN8);
            } else {
                objN8 = new Function0() { // from class: i1.o6
                    public final Object invoke() {
                        return e.l(z11, kVar);
                    }
                };
                mVarA2.G(objN8);
            }
            p008n1.Function0.i((Function0) objN8, mVarA2, 0);
            if (i11 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objN9 = mVarA2.N();
            if (z10) {
                objN9 = new Function0() { // from class: i1.p6
                    public final Object invoke() {
                        return e.m(function1);
                    }
                };
                mVarA2.G(objN9);
            } else {
                objN9 = new Function0() { // from class: i1.p6
                    public final Object invoke() {
                        return e.m(function1);
                    }
                };
                mVarA2.G(objN9);
            }
            j1.d0.c(z11, (Function0) objN9, mVarA2, i10, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            function4 = function3;
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.q6
                public final Object invoke(Object obj, Object obj2) {
                    return e.n(z11, function1, eVar3, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ij ijVar, int i6, b2 b2Var, z1 z1Var, z1 z1Var2, r rVar) {
        o(b2Var, rVar);
        q(z1Var, (int) (rVar.a() >> 32));
        s(z1Var2, A(ijVar.a(), E(k(b2Var)), i6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ij ijVar, int i6, b2 b2Var, z1 z1Var) {
        s(z1Var, A(ijVar.a(), E(k(b2Var)), i6));
        return Unit.INSTANCE;
    }

    private static final r k(b2<r> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z5, androidx.compose.ui.focus.k kVar) {
        if (z5) {
            androidx.compose.ui.focus.k.g(kVar, 0, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z5, Function1 function1, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, p008n1.m mVar, int i8) {
        h(z5, function1, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void o(b2<r> b2Var, r rVar) {
        b2Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(z1 z1Var) {
        return z1Var.c();
    }

    private static final void q(z1 z1Var, int i6) {
        z1Var.f(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(z1 z1Var) {
        return z1Var.c();
    }

    private static final void s(z1 z1Var, int i6) {
        z1Var.f(i6);
    }
}
