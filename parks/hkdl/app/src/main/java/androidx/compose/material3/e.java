package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.material3.e;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.t2;
import com.baidu.location.LocationConst;
import h1.a2;
import h1.b2;
import kotlin.Metadata;
import kotlin.ResultKt;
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
import p002c0.d2;
import p002c0.y0;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p005g1.ai;
import p005g1.f8;
import p005g1.ra;
import p008k1.d3;
import p008k1.h3;
import p008k1.k2;
import p008k1.m1;
import p008k1.o1;
import p008k1.q3;
import q2.PointerInputChange;
import q2.j0;
import q2.q;
import q2.t0;
import u2.c0;
import u2.e0;
import u2.r;
import u2.s;
import u3.b;
import u3.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aN\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aa\u0010\u001a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\"\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010%\u001a\u00020\u001e*\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u000e\"\u0018\u0010-\u001a\u00020\u0000*\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0018\u0010/\u001a\u00020\u0000*\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,*8\b\u0007\u00108\"\u00020\f2\u00020\fB*\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u001c\b3\u0012\u0018\b\u000bB\u0014\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0006\b7\u0012\u0002\b\f¨\u0006<²\u0006\u0010\u00109\u001a\u0004\u0018\u00010$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "expanded", "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/c;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/b;", "that", "F", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lkotlin/Function0;", "anchorType", "Lk1/o1;", "alwaysFocusable", "", "expandedDescription", "collapsedDescription", "toggleDescription", "Landroidx/compose/ui/platform/t2;", "keyboardController", "B", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lk1/o1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/t2;)Landroidx/compose/ui/Modifier;", "Lu3/p;", "windowBounds", "Le2/g;", "anchorBounds", "", "verticalMargin", "A", "(Lu3/p;Le2/g;I)I", "Lu2/r;", "E", "(Lu2/r;)Le2/g;", "Lu3/h;", "a", "ExposedDropdownMenuItemHorizontalPadding", "Lo2/b;", "G", "(Landroid/view/KeyEvent;)Z", "isClick", "H", "isEnterMinusSpacebar", "Lkotlin/Deprecated;", "message", "Renamed to ExposedDropdownMenuAnchorType", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "ExposedDropdownMenuAnchorType", "imports", "MenuAnchorType", "anchorCoordinates", "anchorWidth", "menuMaxHeight", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1564\n1#3:1539\n1282#4,6:1540\n1282#4,6:1546\n1282#4,6:1552\n1282#4,6:1558\n1282#4,6:1568\n1282#4,6:1574\n1282#4,6:1580\n1282#4,6:1586\n1282#4,6:1633\n1282#4,6:1639\n1282#4,6:1645\n66#5:1565\n69#5:1566\n72#5:1567\n70#6:1592\n67#6,9:1593\n77#6:1632\n79#7,6:1602\n86#7,3:1617\n89#7,2:1626\n93#7:1631\n347#8,9:1608\n356#8,3:1628\n4206#9,6:1620\n85#10:1651\n117#10,2:1652\n78#11:1654\n111#11,2:1655\n78#11:1657\n111#11,2:1658\n54#12:1660\n85#13:1661\n113#14:1662\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n*L\n144#1:1538\n153#1:1564\n148#1:1540,6\n149#1:1546,6\n150#1:1552,6\n152#1:1558,6\n157#1:1568,6\n160#1:1574,6\n163#1:1580,6\n218#1:1586,6\n233#1:1633,6\n243#1:1639,6\n247#1:1645,6\n154#1:1565\n155#1:1566\n156#1:1567\n217#1:1592\n217#1:1593,9\n217#1:1632\n217#1:1602,6\n217#1:1617,3\n217#1:1626,2\n217#1:1631\n217#1:1608,9\n217#1:1628,3\n217#1:1620,6\n148#1:1651\n148#1:1652,2\n149#1:1654\n149#1:1655,2\n150#1:1657\n150#1:1658,2\n220#1:1660\n220#1:1661\n1536#1:1662\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4417a = u3.h.h(16);

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/material3/e$a", "Landroidx/compose/material3/d;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/material3/b;", "type", "", "enabled", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Z)Landroidx/compose/ui/Modifier;", "matchAnchorWidth", "h", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "j", "()Ljava/lang/String;", "anchorType", "i", "()Z", "alwaysFocusable", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f4418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f4420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f4421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4422f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f4423g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ t2 f4424h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ o1<androidx.compose.material3.b> f4425i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f4426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ m1 f4427k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ m1 f4428l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.focus.k kVar, boolean z6, o1<Boolean> o1Var, String str, String str2, String str3, t2 t2Var, o1<androidx.compose.material3.b> o1Var2, Function1<? super Boolean, Unit> function1, m1 m1Var, m1 m1Var2) {
            this.f4418b = kVar;
            this.f4419c = z6;
            this.f4420d = o1Var;
            this.f4421e = str;
            this.f4422f = str2;
            this.f4423g = str3;
            this.f4424h = t2Var;
            this.f4425i = o1Var2;
            this.f4426j = function1;
            this.f4427k = m1Var;
            this.f4428l = m1Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 p(boolean z6, m1 m1Var, m1 m1Var2, androidx.compose.ui.layout.m mVar, c0 c0Var, u3.b bVar) {
            int iG = u3.c.g(bVar.getValue(), e.p(m1Var));
            int iF = u3.c.f(bVar.getValue(), e.r(m1Var2));
            int iN = z6 ? iG : u3.b.n(bVar.getValue());
            if (!z6) {
                iG = u3.b.l(bVar.getValue());
            }
            final v vVarN0 = c0Var.n0(u3.b.d(bVar.getValue(), iN, iG, 0, iF, 4, null));
            return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: g1.s6
                public final Object invoke(Object obj) {
                    return e.a.q(vVarN0, (v.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(v vVar, v.a aVar) {
            v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit r(String str, o1 o1Var) {
            if (e.F(str, ((androidx.compose.material3.b) o1Var.getValue()).getName())) {
                o1Var.setValue(androidx.compose.material3.b.d(str));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(o1 o1Var, String str, Function1 function1, boolean z6) {
            o1Var.setValue(androidx.compose.material3.b.d(str));
            function1.invoke(Boolean.valueOf(!z6));
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.material3.c
        public Modifier h(Modifier modifier, final boolean z6) {
            final m1 m1Var = this.f4427k;
            final m1 m1Var2 = this.f4428l;
            return androidx.compose.ui.layout.j.a(modifier, new Function3() { // from class: g1.r6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.a.p(z6, m1Var, m1Var2, (m) obj, (c0) obj2, (b) obj3);
                }
            });
        }

        @Override // androidx.compose.material3.c
        public boolean i() {
            return this.f4420d.getValue().booleanValue();
        }

        @Override // androidx.compose.material3.c
        public String j() {
            return this.f4425i.getValue().getName();
        }

        @Override // androidx.compose.material3.c
        public Modifier k(Modifier modifier, final String str, boolean z6) {
            Modifier modifierB;
            Modifier modifierA = androidx.compose.ui.focus.l.a(modifier, this.f4418b);
            final o1<androidx.compose.material3.b> o1Var = this.f4425i;
            Modifier modifierThen = modifierA.then(new ExposedDropdownMenuAnchorElement(new Function0() { // from class: g1.p6
                public final Object invoke() {
                    return e.a.r(str, o1Var);
                }
            }));
            if (z6) {
                Modifier.Companion companion = Modifier.INSTANCE;
                final boolean z7 = this.f4419c;
                final o1<androidx.compose.material3.b> o1Var2 = this.f4425i;
                final Function1<Boolean, Unit> function1 = this.f4426j;
                modifierB = e.B(companion, z7, new Function0() { // from class: g1.q6
                    public final Object invoke() {
                        return e.a.s(o1Var2, str, function1, z7);
                    }
                }, str, this.f4420d, this.f4421e, this.f4422f, this.f4423g, this.f4424h);
            } else {
                modifierB = Modifier.INSTANCE;
            }
            return modifierThen.then(modifierB);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4430b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ExposedDropdownMenuKt$expandable$1$1", f = "ExposedDropdownMenu.kt", i = {0}, l = {1426, 1430}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f4431j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f4432k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ String f4433l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f4434m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f4433l = str;
                this.f4434m = function0;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f4433l, this.f4434m, continuation);
                aVar.f4432k = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
            
                if (r11 == r0) goto L19;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                q2.c cVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4431j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    q2.c cVar2 = (q2.c) this.f4432k;
                    q qVar = q.Initial;
                    this.f4432k = cVar2;
                    this.f4431j = 1;
                    aVar = this;
                    obj = d2.f(cVar2, false, qVar, aVar, 1, null);
                    if (obj != coroutine_suspended) {
                        cVar = cVar2;
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    cVar = (q2.c) this.f4432k;
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                }
                if (((PointerInputChange) obj) != null) {
                    aVar.f4434m.invoke();
                }
                return Unit.INSTANCE;
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                if (androidx.compose.material3.b.g(aVar.f4433l, androidx.compose.material3.b.INSTANCE.c())) {
                    pointerInputChange.a();
                }
                q qVar2 = q.Initial;
                aVar.f4432k = null;
                aVar.f4431j = 2;
                obj = d2.s(cVar, qVar2, aVar);
            }
        }

        b(String str, Function0<Unit> function0) {
            this.f4429a = str;
            this.f4430b = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = y0.d(j0Var, new a(this.f4429a, this.f4430b, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function1<o2.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f4438d;

        c(String str, Function0<Unit> function0, boolean z6, o1<Boolean> o1Var) {
            this.f4435a = str;
            this.f4436b = function0;
            this.f4437c = z6;
            this.f4438d = o1Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (e.G(keyEvent)) {
                if (!androidx.compose.material3.b.g(this.f4435a, androidx.compose.material3.b.INSTANCE.a())) {
                    this.f4436b.invoke();
                } else if (e.H(keyEvent)) {
                    this.f4436b.invoke();
                    return Boolean.TRUE;
                }
            }
            if (androidx.compose.material3.b.g(this.f4435a, androidx.compose.material3.b.INSTANCE.a()) && this.f4437c) {
                long jA = o2.d.a(keyEvent);
                o2.a.Companion companion = o2.a.INSTANCE;
                if (o2.a.q(jA, companion.o()) || o2.a.q(o2.d.a(keyEvent), companion.c()) || o2.a.q(o2.d.a(keyEvent), companion.f())) {
                    o1<Boolean> o1Var = this.f4438d;
                    Boolean bool = Boolean.TRUE;
                    o1Var.setValue(bool);
                    return bool;
                }
            }
            o1<Boolean> o1Var2 = this.f4438d;
            Boolean bool2 = Boolean.FALSE;
            o1Var2.setValue(bool2);
            return bool2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((o2.b) obj).getNativeKeyEvent());
        }
    }

    private static final int A(p pVar, e2.g gVar, int i6) {
        if (gVar == null) {
            return 0;
        }
        int top = pVar.getTop() + i6;
        int bottom = pVar.getBottom() - i6;
        return Math.max((gVar.getTop() > ((float) pVar.getBottom()) || gVar.getBottom() < ((float) pVar.getTop())) ? bottom - top : MathKt.roundToInt(Math.max(gVar.getTop() - top, bottom - gVar.getBottom())), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier B(Modifier modifier, final boolean z6, final Function0<Unit> function0, final String str, o1<Boolean> o1Var, final String str2, final String str3, final String str4, final t2 t2Var) {
        return u.f(androidx.compose.ui.input.key.a.b(t0.c(modifier, function0, new b(str, function0)), new c(str, function0, z6, o1Var)), false, new Function1() { // from class: g1.n6
            public final Object invoke(Object obj) {
                return e.C(str, z6, str2, str3, str4, function0, t2Var, (f0) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(final String str, boolean z6, String str2, String str3, String str4, final Function0 function0, final t2 t2Var, f0 f0Var) {
        if (androidx.compose.material3.b.g(str, androidx.compose.material3.b.INSTANCE.c())) {
            d0.m0(f0Var, p004d3.j.INSTANCE.a());
            if (!z6) {
                str2 = str3;
            }
            d0.r0(f0Var, str2);
            d0.d0(f0Var, str4);
        } else {
            d0.m0(f0Var, p004d3.j.INSTANCE.d());
        }
        d0.A(f0Var, null, new Function0() { // from class: g1.o6
            public final Object invoke() {
                return Boolean.valueOf(e.D(function0, str, t2Var));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(Function0 function0, String str, t2 t2Var) {
        function0.invoke();
        if (!androidx.compose.material3.b.g(str, androidx.compose.material3.b.INSTANCE.a()) || t2Var == null) {
            return true;
        }
        t2Var.show();
        return true;
    }

    private static final e2.g E(r rVar) {
        return (rVar == null || !rVar.t()) ? e2.g.INSTANCE.a() : e2.h.b(s.f(rVar), u3.s.d(rVar.a()));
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
        if (o2.c.e(o2.d.b(keyEvent), o2.c.INSTANCE.b())) {
            return H(keyEvent) || o2.a.q(o2.d.a(keyEvent), o2.a.INSTANCE.n());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(KeyEvent keyEvent) {
        long jA = o2.d.a(keyEvent);
        o2.a.Companion companion = o2.a.INSTANCE;
        return o2.a.q(jA, companion.b()) || o2.a.q(jA, companion.g()) || o2.a.q(jA, companion.k());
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
    public static final void h(boolean z6, final Function1<? super Boolean, Unit> function1, Modifier modifier, Function3<? super androidx.compose.material3.c, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        final Function3<? super androidx.compose.material3.c, ? super Composer, ? super Integer, Unit> function4;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        ai aiVarK;
        final int iO1;
        Object objO;
        Composer.Companion companion;
        final o1 o1Var;
        Object objO2;
        m1 m1Var;
        Object objO3;
        m1 m1Var2;
        Object objO4;
        final androidx.compose.ui.focus.k kVar;
        t2 t2Var;
        String strB;
        String strB2;
        String strB3;
        Object objO5;
        o1 o1Var2;
        Object objO6;
        o1 o1Var3;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        boolean zChanged;
        Object aVar;
        m1 m1Var3;
        final m1 m1Var4;
        final ai aiVar;
        boolean zR;
        Object objO7;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        boolean z10;
        Object objO8;
        boolean z11;
        Object objO9;
        boolean zR2;
        Object objO10;
        final boolean z12 = z6;
        Composer composerD = composer.D(1597265892);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z12) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function1) ? 32 : 16;
        }
        int i12 = i7 & 4;
        if (i12 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function3)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i8 & 1)) {
                if (i12 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1597265892, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)");
                }
                aiVarK = f.k(composerD, 0);
                u3.d dVar = (u3.d) composerD.p(g1.f());
                iO1 = dVar.o1(f8.n());
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = h3.a(0);
                    composerD.I(objO2);
                }
                m1Var = (m1) objO2;
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = h3.a(0);
                    composerD.I(objO3);
                }
                m1Var2 = (m1) objO3;
                objO4 = composerD.O();
                if (objO4 == companion.a()) {
                    objO4 = new androidx.compose.ui.focus.k();
                    composerD.I(objO4);
                }
                kVar = (androidx.compose.ui.focus.k) objO4;
                t2Var = (t2) composerD.p(g1.p());
                a2.Companion companion2 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.F), composerD, 0);
                strB2 = b2.b(a2.a(ra.E), composerD, 0);
                strB3 = b2.b(a2.a(ra.G), composerD, 0);
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = k0.d(androidx.compose.material3.b.d(androidx.compose.material3.b.INSTANCE.b()), null, 2, null);
                    composerD.I(objO5);
                }
                o1Var2 = (o1) objO5;
                objO6 = composerD.O();
                if (objO6 == companion.a()) {
                    objO6 = k0.d(Boolean.FALSE, null, 2, null);
                    composerD.I(objO6);
                }
                o1Var3 = (o1) objO6;
                i10 = i8 & 14;
                if (i10 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i11 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i11 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zChanged = composerD.changed(dVar) | z8 | z9 | composerD.changed(aiVarK);
                Object objO11 = composerD.O();
                if (!zChanged || objO11 == companion.a()) {
                    m1Var3 = m1Var;
                    m1Var4 = m1Var2;
                    aiVar = aiVarK;
                    aVar = new a(kVar, z6, o1Var3, strB, strB2, strB3, t2Var, o1Var2, function1, m1Var3, m1Var4);
                    kVar = kVar;
                    z12 = z6;
                    composerD.I(aVar);
                } else {
                    z12 = z6;
                    m1Var3 = m1Var;
                    aiVar = aiVarK;
                    aVar = objO11;
                    m1Var4 = m1Var2;
                }
                a aVar2 = (a) aVar;
                zR = composerD.R(aiVar) | composerD.z(iO1);
                objO7 = composerD.O();
                if (zR || objO7 == companion.a()) {
                    final m1 m1Var5 = m1Var3;
                    final m1 m1Var6 = m1Var4;
                    final ai aiVar2 = aiVar;
                    objO7 = new Function1() { // from class: g1.i6
                        public final Object invoke(Object obj) {
                            return e.i(aiVar2, iO1, o1Var, m1Var5, m1Var6, (r) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                Modifier modifierA = o.a(modifier4, (Function1) objO7);
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                function0A = companion3.a();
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
                q3.b(composerA, d0VarI, companion3.e());
                q3.b(composerA, c0VarI, companion3.g());
                function2B = companion3.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                function4 = function3;
                function4.invoke(aVar2, composerD, Integer.valueOf((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                composerD.l();
                if (z12) {
                    composerD.v(209894723);
                    zR2 = composerD.R(aiVar) | composerD.z(iO1);
                    objO10 = composerD.O();
                    if (zR2 || objO10 == companion.a()) {
                        objO10 = new Function0() { // from class: g1.j6
                            public final Object invoke() {
                                return e.j(aiVar, iO1, o1Var, m1Var4);
                            }
                        };
                        composerD.I(objO10);
                    }
                    f.d((Function0) objO10, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(210228190);
                    composerD.t();
                }
                if (i10 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO8 = composerD.O();
                if (z10 || objO8 == companion.a()) {
                    objO8 = new Function0() { // from class: g1.k6
                        public final Object invoke() {
                            return e.l(z12, kVar);
                        }
                    };
                    composerD.I(objO8);
                }
                p008k1.Function0.i((Function0) objO8, composerD, 0);
                if (i11 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO9 = composerD.O();
                if (z11 || objO9 == companion.a()) {
                    objO9 = new Function0() { // from class: g1.l6
                        public final Object invoke() {
                            return e.m(function1);
                        }
                    };
                    composerD.I(objO9);
                }
                h1.d0.c(z12, (Function0) objO9, composerD, i10, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                function4 = function3;
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.m6
                    public final Object invoke(Object obj, Object obj2) {
                        return e.n(z12, function1, modifier3, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.R(function3)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) != 1170) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i8 & 1)) {
            if (i12 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1597265892, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)");
            }
            aiVarK = f.k(composerD, 0);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            iO1 = dVar2.o1(f8.n());
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = k0.d(null, null, 2, null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = h3.a(0);
                composerD.I(objO2);
            }
            m1Var = (m1) objO2;
            objO3 = composerD.O();
            if (objO3 == companion.a()) {
                objO3 = h3.a(0);
                composerD.I(objO3);
            }
            m1Var2 = (m1) objO3;
            objO4 = composerD.O();
            if (objO4 == companion.a()) {
                objO4 = new androidx.compose.ui.focus.k();
                composerD.I(objO4);
            }
            kVar = (androidx.compose.ui.focus.k) objO4;
            t2Var = (t2) composerD.p(g1.p());
            a2.Companion companion4 = a2.INSTANCE;
            strB = b2.b(a2.a(ra.F), composerD, 0);
            strB2 = b2.b(a2.a(ra.E), composerD, 0);
            strB3 = b2.b(a2.a(ra.G), composerD, 0);
            objO5 = composerD.O();
            if (objO5 == companion.a()) {
                objO5 = k0.d(androidx.compose.material3.b.d(androidx.compose.material3.b.INSTANCE.b()), null, 2, null);
                composerD.I(objO5);
            }
            o1Var2 = (o1) objO5;
            objO6 = composerD.O();
            if (objO6 == companion.a()) {
                objO6 = k0.d(Boolean.FALSE, null, 2, null);
                composerD.I(objO6);
            }
            o1Var3 = (o1) objO6;
            i10 = i8 & 14;
            if (i10 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            i11 = i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
            if (i11 == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            zChanged = composerD.changed(dVar2) | z8 | z9 | composerD.changed(aiVarK);
            Object objO12 = composerD.O();
            if (zChanged) {
                m1Var3 = m1Var;
                m1Var4 = m1Var2;
                aiVar = aiVarK;
                aVar = new a(kVar, z6, o1Var3, strB, strB2, strB3, t2Var, o1Var2, function1, m1Var3, m1Var4);
                kVar = kVar;
                z12 = z6;
                composerD.I(aVar);
            } else {
                m1Var3 = m1Var;
                m1Var4 = m1Var2;
                aiVar = aiVarK;
                aVar = new a(kVar, z6, o1Var3, strB, strB2, strB3, t2Var, o1Var2, function1, m1Var3, m1Var4);
                kVar = kVar;
                z12 = z6;
                composerD.I(aVar);
            }
            a aVar3 = (a) aVar;
            zR = composerD.R(aiVar) | composerD.z(iO1);
            objO7 = composerD.O();
            if (zR) {
                final m1 m1Var7 = m1Var3;
                final m1 m1Var8 = m1Var4;
                final ai aiVar3 = aiVar;
                objO7 = new Function1() { // from class: g1.i6
                    public final Object invoke(Object obj) {
                        return e.i(aiVar3, iO1, o1Var, m1Var7, m1Var8, (r) obj);
                    }
                };
                composerD.I(objO7);
            } else {
                final m1 m1Var9 = m1Var3;
                final m1 m1Var10 = m1Var4;
                final ai aiVar4 = aiVar;
                objO7 = new Function1() { // from class: g1.i6
                    public final Object invoke(Object obj) {
                        return e.i(aiVar4, iO1, o1Var, m1Var9, m1Var10, (r) obj);
                    }
                };
                composerD.I(objO7);
            }
            Modifier modifierA2 = o.a(modifier4, (Function1) objO7);
            u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA2);
            w2.g.Companion companion5 = w2.g.INSTANCE;
            function0A = companion5.a();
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
            q3.b(composerA, d0VarI2, companion5.e());
            q3.b(composerA, c0VarI2, companion5.g());
            function2B = companion5.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion5.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
            function4 = function3;
            function4.invoke(aVar3, composerD, Integer.valueOf((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            composerD.l();
            if (z12) {
                composerD.v(209894723);
                zR2 = composerD.R(aiVar) | composerD.z(iO1);
                objO10 = composerD.O();
                if (zR2) {
                    objO10 = new Function0() { // from class: g1.j6
                        public final Object invoke() {
                            return e.j(aiVar, iO1, o1Var, m1Var4);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function0() { // from class: g1.j6
                        public final Object invoke() {
                            return e.j(aiVar, iO1, o1Var, m1Var4);
                        }
                    };
                    composerD.I(objO10);
                }
                f.d((Function0) objO10, composerD, 0);
                composerD.t();
            } else {
                composerD.v(210228190);
                composerD.t();
            }
            if (i10 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO8 = composerD.O();
            if (z10) {
                objO8 = new Function0() { // from class: g1.k6
                    public final Object invoke() {
                        return e.l(z12, kVar);
                    }
                };
                composerD.I(objO8);
            } else {
                objO8 = new Function0() { // from class: g1.k6
                    public final Object invoke() {
                        return e.l(z12, kVar);
                    }
                };
                composerD.I(objO8);
            }
            p008k1.Function0.i((Function0) objO8, composerD, 0);
            if (i11 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objO9 = composerD.O();
            if (z11) {
                objO9 = new Function0() { // from class: g1.l6
                    public final Object invoke() {
                        return e.m(function1);
                    }
                };
                composerD.I(objO9);
            } else {
                objO9 = new Function0() { // from class: g1.l6
                    public final Object invoke() {
                        return e.m(function1);
                    }
                };
                composerD.I(objO9);
            }
            h1.d0.c(z12, (Function0) objO9, composerD, i10, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            function4 = function3;
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.m6
                public final Object invoke(Object obj, Object obj2) {
                    return e.n(z12, function1, modifier3, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ai aiVar, int i6, o1 o1Var, m1 m1Var, m1 m1Var2, r rVar) {
        o(o1Var, rVar);
        q(m1Var, (int) (rVar.a() >> 32));
        s(m1Var2, A(aiVar.a(), E(k(o1Var)), i6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ai aiVar, int i6, o1 o1Var, m1 m1Var) {
        s(m1Var, A(aiVar.a(), E(k(o1Var)), i6));
        return Unit.INSTANCE;
    }

    private static final r k(o1<r> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z6, androidx.compose.ui.focus.k kVar) {
        if (z6) {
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
    public static final Unit n(boolean z6, Function1 function1, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        h(z6, function1, modifier, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void o(o1<r> o1Var, r rVar) {
        o1Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(m1 m1Var) {
        return m1Var.c();
    }

    private static final void q(m1 m1Var, int i6) {
        m1Var.g(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(m1 m1Var) {
        return m1Var.c();
    }

    private static final void s(m1 m1Var, int i6) {
        m1Var.g(i6);
    }
}
