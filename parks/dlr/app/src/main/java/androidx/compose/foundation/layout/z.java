package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lb2/e;", "contentAlignment", "", "propagateMinConstraints", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/a0;", "", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/compose/ui/e;Lb2/e;ZLkotlin/jvm/functions/Function3;Ln1/m;II)V", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1282#2,6:129\n1#3:135\n*S KotlinDebug\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n*L\n64#1:129,6\n*E\n"})
public final class z {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<a0, p008n1.m, Integer, Unit> f3869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BoxWithConstraintsScopeImpl f3870b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super a0, ? super p008n1.m, ? super Integer, Unit> function3, BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl) {
            this.f3869a = function3;
            this.f3870b = boxWithConstraintsScopeImpl;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-431986394, i6, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:65)");
            }
            this.f3869a.invoke(this.f3870b, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void c(@Nullable androidx.compose.ui.e eVar, @Nullable b2.e eVar2, boolean z5, @NotNull final Function3<? super a0, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        androidx.compose.ui.e eVar3;
        int i8;
        b2.e eVar4;
        int i9;
        boolean z6;
        int i10;
        int i11;
        boolean z7;
        androidx.compose.ui.e eVar5;
        b2.e eVarO;
        p008n1.w3 w3VarC;
        final x2.d0 d0VarI;
        boolean zChanged;
        Object objN;
        p008n1.m mVarA = mVar.A(380139498);
        int i12 = i7 & 1;
        if (i12 != 0) {
            i8 = i6 | 6;
            eVar3 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar3 = eVar;
            i8 = (mVarA.changed(eVar3) ? 4 : 2) | i6;
        } else {
            eVar3 = eVar;
            i8 = i6;
        }
        int i13 = i7 & 2;
        if (i13 == 0) {
            if ((i6 & 48) == 0) {
                eVar4 = eVar2;
                i8 |= mVarA.changed(eVar4) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (mVarA.P(function3)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i12 != 0) {
                        eVar5 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i13 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    } else {
                        eVarO = eVar4;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                    }
                    d0VarI = q.i(eVarO, z6);
                    zChanged = mVarA.changed(d0VarI) | ((i8 & 7168) == 2048);
                    objN = mVarA.N();
                    if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                        objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                            public final Object invoke(Object obj, Object obj2) {
                                return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.layout.f0.a(eVar5, (Function2) objN, mVarA, i8 & 14, 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA.n();
                    eVar5 = eVar3;
                    eVarO = eVar4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar6 = eVar5;
                    final b2.e eVar7 = eVarO;
                    final boolean z8 = z6;
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.layout.y
                        public final Object invoke(Object obj, Object obj2) {
                            return z.e(eVar6, eVar7, z8, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.P(function3)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i12 != 0) {
                    eVar5 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar5 = eVar3;
                }
                if (i13 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                } else {
                    eVarO = eVar4;
                }
                if (i9 != 0) {
                    z6 = false;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                d0VarI = q.i(eVarO, z6);
                zChanged = mVarA.changed(d0VarI) | ((i8 & 7168) == 2048);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                        public final Object invoke(Object obj, Object obj2) {
                            return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                        public final Object invoke(Object obj, Object obj2) {
                            return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.layout.f0.a(eVar5, (Function2) objN, mVarA, i8 & 14, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA.n();
                eVar5 = eVar3;
                eVarO = eVar4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar8 = eVar5;
                final b2.e eVar9 = eVarO;
                final boolean z9 = z6;
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.layout.y
                    public final Object invoke(Object obj, Object obj2) {
                        return z.e(eVar8, eVar9, z9, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar4 = eVar2;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.P(function3)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i12 != 0) {
                    eVar5 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar5 = eVar3;
                }
                if (i13 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                } else {
                    eVarO = eVar4;
                }
                if (i9 != 0) {
                    z6 = false;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                d0VarI = q.i(eVarO, z6);
                zChanged = mVarA.changed(d0VarI) | ((i8 & 7168) == 2048);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                        public final Object invoke(Object obj, Object obj2) {
                            return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                        public final Object invoke(Object obj, Object obj2) {
                            return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.layout.f0.a(eVar5, (Function2) objN, mVarA, i8 & 14, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA.n();
                eVar5 = eVar3;
                eVarO = eVar4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar10 = eVar5;
                final b2.e eVar11 = eVarO;
                final boolean z10 = z6;
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.layout.y
                    public final Object invoke(Object obj, Object obj2) {
                        return z.e(eVar10, eVar11, z10, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA.P(function3)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i12 != 0) {
                eVar5 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar5 = eVar3;
            }
            if (i13 != 0) {
                eVarO = b2.e.INSTANCE.o();
            } else {
                eVarO = eVar4;
            }
            if (i9 != 0) {
                z6 = false;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
            }
            d0VarI = q.i(eVarO, z6);
            zChanged = mVarA.changed(d0VarI) | ((i8 & 7168) == 2048);
            objN = mVarA.N();
            if (zChanged) {
                objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                    public final Object invoke(Object obj, Object obj2) {
                        return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function2() { // from class: androidx.compose.foundation.layout.x
                    public final Object invoke(Object obj, Object obj2) {
                        return z.d(d0VarI, function3, (x2.w0) obj, (x3.b) obj2);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.layout.f0.a(eVar5, (Function2) objN, mVarA, i8 & 14, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
            eVar5 = eVar3;
            eVarO = eVar4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar12 = eVar5;
            final b2.e eVar13 = eVarO;
            final boolean z11 = z6;
            w3VarC.a(new Function2() { // from class: androidx.compose.foundation.layout.y
                public final Object invoke(Object obj, Object obj2) {
                    return z.e(eVar12, eVar13, z11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 d(x2.d0 d0Var, Function3 function3, x2.w0 w0Var, x3.b bVar) {
        return d0Var.c(w0Var, w0Var.W0(Unit.INSTANCE, v1.v.c(-431986394, true, new a(function3, new BoxWithConstraintsScopeImpl(w0Var, bVar.getValue(), null)))), bVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.ui.e eVar, b2.e eVar2, boolean z5, Function3 function3, int i6, int i7, p008n1.m mVar, int i8) {
        c(eVar, eVar2, z5, function3, mVar, p008n1.b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
