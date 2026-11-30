package z1;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.collection.t0;
import androidx.compose.ui.platform.r2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.a0;
import p004d3.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/view/ViewStructure;", "Ld3/q;", "semanticsInfo", "Landroid/view/autofill/AutofillId;", "rootAutofillId", "", "packageName", "Le3/b;", "rectManager", "", "a", "(Landroid/view/ViewStructure;Ld3/q;Landroid/view/autofill/AutofillId;Ljava/lang/String;Le3/b;)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPopulateViewStructure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,192:1\n357#2,4:193\n329#2,6:197\n339#2,3:204\n342#2,9:208\n361#2:217\n357#2,4:218\n329#2,6:222\n339#2,3:229\n342#2,9:233\n361#2:242\n1399#3:203\n1270#3:207\n1399#3:228\n1270#3:232\n1#4:243\n35#5,5:244\n*S KotlinDebug\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n*L\n70#1:193,4\n70#1:197,6\n70#1:204,3\n70#1:208,9\n70#1:217\n93#1:218,4\n93#1:222,6\n93#1:229,3\n93#1:233,9\n93#1:242\n70#1:203\n70#1:207\n93#1:228\n93#1:232\n160#1:244,5\n*E\n"})
public final class w {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "left", "top", "right", "bottom", "", "a", "(IIII)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f24689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewStructure f24690b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar, ViewStructure viewStructure) {
            super(4);
            this.f24689a = iVar;
            this.f24690b = viewStructure;
        }

        public final void a(int i6, int i7, int i8, int i9) {
            this.f24689a.r(this.f24690b, i6, i7, 0, 0, i8 - i6, i9 - i7);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:175:0x01aa A[EDGE_INSN: B:175:0x01aa->B:66:0x01aa BREAK  A[LOOP:0: B:9:0x0041->B:64:0x0189], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0187 A[DONT_INVERT, PHI: r21 r22 r23 r24 r25 r26 r27 r28 r29
  0x0187: PHI (r21v6 z1.q) = (r21v5 z1.q), (r21v7 z1.q) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r22v6 boolean) = (r22v5 boolean), (r22v7 boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r23v10 f3.a) = (r23v9 f3.a), (r23v11 f3.a) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r24v6 z1.s) = (r24v5 z1.s), (r24v7 z1.s) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r26v6 d3.j) = (r26v5 d3.j), (r26v7 d3.j) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r28v6 java.lang.Integer) = (r28v5 java.lang.Integer), (r28v7 java.lang.Integer) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r29v6 g3.e) = (r29v5 g3.e), (r29v7 g3.e) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0189 A[LOOP:0: B:9:0x0041->B:64:0x0189, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(ViewStructure viewStructure, p004d3.q qVar, AutofillId autofillId, String str, e3.b bVar) {
        long j6;
        char c7;
        long j7;
        f3.a aVar;
        q qVar2;
        boolean z6;
        s sVar;
        Boolean bool;
        p004d3.j jVar;
        boolean z7;
        Integer num;
        g3.e eVar;
        List list;
        Integer numValueOf;
        String strE;
        String[] strArrB;
        String[] strArrB2;
        t0<e0<?>, Object> t0VarO;
        a0 a0Var;
        a0 a0Var2;
        t0<e0<?>, Object> t0VarO2;
        f3.a aVar2;
        int i6;
        i iVar = i.f24642a;
        a0 a0Var3 = a0.f11719a;
        p004d3.n nVar = p004d3.n.f11821a;
        p004d3.o oVarB = qVar.b();
        int i7 = 8;
        if (oVarB == null || (t0VarO2 = oVarB.o()) == null) {
            j6 = 255;
            c7 = 7;
            j7 = -9187201950435737472L;
            aVar = null;
            qVar2 = null;
            z6 = false;
            sVar = null;
            bool = null;
            jVar = null;
            z7 = false;
            num = null;
            eVar = null;
        } else {
            Object[] objArr = t0VarO2.keys;
            j6 = 255;
            Object[] objArr2 = t0VarO2.values;
            long[] jArr = t0VarO2.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 0;
                c7 = 7;
                qVar2 = null;
                z6 = false;
                aVar2 = null;
                sVar = null;
                bool = null;
                jVar = null;
                z7 = false;
                num = null;
                eVar = null;
                j7 = -9187201950435737472L;
                while (true) {
                    long j8 = jArr[i8];
                    Object[] objArr3 = objArr2;
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        int i10 = 0;
                        while (i10 < i9) {
                            if ((j8 & 255) < 128) {
                                int i11 = (i8 << 3) + i10;
                                Object obj = objArr[i11];
                                Object obj2 = objArr3[i11];
                                e0 e0Var = (e0) obj;
                                i6 = i7;
                                if (Intrinsics.areEqual(e0Var, a0Var3.c())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    qVar2 = (q) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.d())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    String str2 = (String) CollectionsKt.firstOrNull((List) obj2);
                                    if (str2 != null) {
                                        iVar.p(viewStructure, str2);
                                    }
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.e())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    sVar = (s) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.g())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    eVar = (g3.e) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.i())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    iVar.u(viewStructure, ((Boolean) obj2).booleanValue());
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.z())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    num = (Integer) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.B())) {
                                    z7 = true;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.D())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                    jVar = (p004d3.j) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.F())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    bool = (Boolean) obj2;
                                } else if (Intrinsics.areEqual(e0Var, a0Var3.M())) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                    aVar2 = (f3.a) obj2;
                                } else if (Intrinsics.areEqual(e0Var, nVar.l())) {
                                    iVar.o(viewStructure, true);
                                } else if (Intrinsics.areEqual(e0Var, nVar.n())) {
                                    iVar.x(viewStructure, true);
                                } else if (Intrinsics.areEqual(e0Var, nVar.t())) {
                                    iVar.t(viewStructure, true);
                                } else if (Intrinsics.areEqual(e0Var, nVar.z())) {
                                    z6 = true;
                                }
                            } else {
                                i6 = i7;
                            }
                            j8 >>= i6;
                            i10++;
                            i7 = i6;
                        }
                        if (i9 != i7) {
                            break;
                        }
                        if (i8 != length) {
                            break;
                        }
                        i8++;
                        objArr2 = objArr3;
                        i7 = 8;
                    } else if (i8 != length) {
                        break;
                        break;
                    } else {
                        i8++;
                        objArr2 = objArr3;
                        i7 = 8;
                    }
                }
            } else {
                c7 = 7;
                j7 = -9187201950435737472L;
                qVar2 = null;
                z6 = false;
                aVar2 = null;
                sVar = null;
                bool = null;
                jVar = null;
                z7 = false;
                num = null;
                eVar = null;
            }
            aVar = aVar2;
        }
        p004d3.o oVarA = p004d3.r.a(qVar);
        if (oVarA == null || (t0VarO = oVarA.o()) == null) {
            list = null;
        } else {
            Object[] objArr4 = t0VarO.keys;
            Object[] objArr5 = t0VarO.values;
            long[] jArr2 = t0VarO.metadata;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i12 = 0;
                list = null;
                while (true) {
                    long j9 = jArr2[i12];
                    if ((((~j9) << c7) & j9 & j7) != j7) {
                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j9 & j6) < 128) {
                                int i15 = (i12 << 3) + i14;
                                Object obj3 = objArr4[i15];
                                Object obj4 = objArr5[i15];
                                e0 e0Var2 = (e0) obj3;
                                a0Var2 = a0Var3;
                                if (Intrinsics.areEqual(e0Var2, a0Var2.f())) {
                                    iVar.s(viewStructure, false);
                                } else if (Intrinsics.areEqual(e0Var2, a0Var2.J())) {
                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj4;
                                }
                            } else {
                                a0Var2 = a0Var3;
                            }
                            j9 >>= 8;
                            i14++;
                            a0Var3 = a0Var2;
                        }
                        a0Var = a0Var3;
                        if (i13 != 8) {
                            break;
                        }
                    } else {
                        a0Var = a0Var3;
                    }
                    if (i12 == length2) {
                        break;
                    }
                    i12++;
                    a0Var3 = a0Var;
                }
            } else {
                list = null;
            }
        }
        Integer numValueOf2 = Integer.valueOf(qVar.getSemanticsId());
        if (qVar.l() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        iVar.i(viewStructure, autofillId, iIntValue);
        iVar.v(viewStructure, iIntValue, str, null, null);
        if (qVar2 != null) {
            numValueOf = Integer.valueOf(r.b(qVar2));
        } else if (z6) {
            numValueOf = 1;
        } else {
            numValueOf = aVar != null ? 2 : null;
        }
        if (numValueOf != null) {
            iVar.j(viewStructure, numValueOf.intValue());
        }
        if (sVar != null && (strArrB2 = t.b(sVar)) != null) {
            iVar.h(viewStructure, strArrB2);
        }
        bVar.getRects().l(qVar.getSemanticsId(), new a(iVar, viewStructure));
        if (bool != null) {
            iVar.y(viewStructure, bool.booleanValue());
        }
        if (aVar != null) {
            iVar.l(viewStructure, true);
            iVar.m(viewStructure, aVar == f3.a.On);
        } else if (bool != null) {
            if (!(jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.h()))) {
                iVar.l(viewStructure, true);
                iVar.m(viewStructure, bool.booleanValue());
            }
        }
        boolean z8 = z7 || (sVar != null && (strArrB = t.b(sVar)) != null && ArraysKt.contains(strArrB, (String) ArraysKt.first(t.b(s.INSTANCE.a()))));
        if (z8) {
            iVar.q(viewStructure, true);
        }
        iVar.A(viewStructure, qVar.j() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String str3 = "";
            for (int i16 = 0; i16 < size; i16++) {
                str3 = str3 + ((g3.e) list.get(i16)).getText() + '\n';
            }
            iVar.z(viewStructure, str3);
            iVar.n(viewStructure, "android.widget.TextView");
        }
        if (qVar.i().isEmpty() && jVar != null && (strE = r2.e(jVar.getValue())) != null) {
            iVar.n(viewStructure, strE);
        }
        if (z6) {
            iVar.n(viewStructure, "android.widget.EditText");
            if (num != null) {
                k.f24644a.a(viewStructure, num.intValue());
            }
            if (eVar != null) {
                iVar.k(viewStructure, iVar.b(eVar.getText()));
            }
            if (z8) {
                iVar.w(viewStructure, 129);
            }
        }
    }
}
