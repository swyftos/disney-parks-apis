package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly1/e;", "contentAlignment", "", "propagateMinConstraints", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/z;", "", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/compose/ui/Modifier;Ly1/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1282#2,6:129\n1#3:135\n*S KotlinDebug\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n*L\n64#1:129,6\n*E\n"})
public final class y {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<z, Composer, Integer, Unit> f3679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BoxWithConstraintsScopeImpl f3680b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super z, ? super Composer, ? super Integer, Unit> function3, BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl) {
            this.f3679a = function3;
            this.f3680b = boxWithConstraintsScopeImpl;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-431986394, i6, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:65)");
            }
            this.f3679a.invoke(this.f3680b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void c(Modifier modifier, y1.e eVar, boolean z6, final Function3<? super z, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        y1.e eVar2;
        int i9;
        boolean z7;
        int i10;
        int i11;
        boolean z8;
        Modifier modifier3;
        y1.e eVarO;
        p008k1.d3 d3VarF;
        final u2.d0 d0VarI;
        boolean zChanged;
        Object objO;
        Composer composerD = composer.D(380139498);
        int i12 = i7 & 1;
        if (i12 != 0) {
            i8 = i6 | 6;
            modifier2 = modifier;
        } else if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i8 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i8 = i6;
        }
        int i13 = i7 & 2;
        if (i13 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= composerD.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (composerD.R(function3)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i13 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    } else {
                        eVarO = eVar2;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                    }
                    d0VarI = p.i(eVarO, z7);
                    zChanged = composerD.changed(d0VarI) | ((i8 & 7168) == 2048);
                    objO = composerD.O();
                    if (zChanged || objO == Composer.INSTANCE.a()) {
                        objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                            public final Object invoke(Object obj, Object obj2) {
                                return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    androidx.compose.ui.layout.f0.a(modifier3, (Function2) objO, composerD, i8 & 14, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    eVarO = eVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    final y1.e eVar3 = eVarO;
                    final boolean z9 = z7;
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.x
                        public final Object invoke(Object obj, Object obj2) {
                            return y.e(modifier4, eVar3, z9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function3)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i13 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                } else {
                    eVarO = eVar2;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                d0VarI = p.i(eVarO, z7);
                zChanged = composerD.changed(d0VarI) | ((i8 & 7168) == 2048);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                        public final Object invoke(Object obj, Object obj2) {
                            return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                        public final Object invoke(Object obj, Object obj2) {
                            return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                androidx.compose.ui.layout.f0.a(modifier3, (Function2) objO, composerD, i8 & 14, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                eVarO = eVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                final y1.e eVar4 = eVarO;
                final boolean z10 = z7;
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.x
                    public final Object invoke(Object obj, Object obj2) {
                        return y.e(modifier5, eVar4, z10, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function3)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i13 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                } else {
                    eVarO = eVar2;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
                }
                d0VarI = p.i(eVarO, z7);
                zChanged = composerD.changed(d0VarI) | ((i8 & 7168) == 2048);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                        public final Object invoke(Object obj, Object obj2) {
                            return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                        public final Object invoke(Object obj, Object obj2) {
                            return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                androidx.compose.ui.layout.f0.a(modifier3, (Function2) objO, composerD, i8 & 14, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                eVarO = eVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                final y1.e eVar5 = eVarO;
                final boolean z11 = z7;
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.x
                    public final Object invoke(Object obj, Object obj2) {
                        return y.e(modifier6, eVar5, z11, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.R(function3)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i13 != 0) {
                eVarO = y1.e.INSTANCE.o();
            } else {
                eVarO = eVar2;
            }
            if (i9 != 0) {
                z7 = false;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(380139498, i8, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)");
            }
            d0VarI = p.i(eVarO, z7);
            zChanged = composerD.changed(d0VarI) | ((i8 & 7168) == 2048);
            objO = composerD.O();
            if (zChanged) {
                objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                    public final Object invoke(Object obj, Object obj2) {
                        return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function2() { // from class: androidx.compose.foundation.layout.w
                    public final Object invoke(Object obj, Object obj2) {
                        return y.d(d0VarI, function3, (u2.w0) obj, (u3.b) obj2);
                    }
                };
                composerD.I(objO);
            }
            androidx.compose.ui.layout.f0.a(modifier3, (Function2) objO, composerD, i8 & 14, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
            eVarO = eVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            final y1.e eVar6 = eVarO;
            final boolean z12 = z7;
            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.e(modifier7, eVar6, z12, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.e0 d(u2.d0 d0Var, Function3 function3, u2.w0 w0Var, u3.b bVar) {
        return d0Var.e(w0Var, w0Var.U0(Unit.INSTANCE, s1.v.c(-431986394, true, new a(function3, new BoxWithConstraintsScopeImpl(w0Var, bVar.getValue(), null)))), bVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, y1.e eVar, boolean z6, Function3 function3, int i6, int i7, Composer composer, int i8) {
        c(modifier, eVar, z6, function3, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
