package p003jj0;

import a0.e0;
import a0.g1;
import a0.l;
import a0.o0;
import a0.r1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import i1.z7;
import j2.f;
import j2.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.b3;
import n1.m;
import n1.r2;
import n1.v4;
import n1.w;
import n1.w3;
import n1.y1;
import n1.z0;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import zj0.k;

/* JADX INFO: renamed from: jj0.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lx3/h;", "size", "Landroidx/compose/ui/graphics/i0;", "color", "", "durationMillis", "", "j", "(FJILn1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "", "startAlpha", "endAlpha", "La0/r1;", "initialStartOffset", "d", "(Landroidx/compose/ui/e;JFIFFJLn1/m;II)V", "targetAlpha", "dotAlphaAnimated", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedEllipsis.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedEllipsis.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedEllipsisKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,87:1\n99#2:88\n95#2,10:89\n106#2:129\n80#3,6:99\n87#3,3:114\n90#3,2:123\n94#3:128\n391#4,9:105\n400#4,3:125\n4360#5,6:117\n1282#6,6:130\n1282#6,6:136\n1282#6,6:142\n81#7:148\n114#7,2:149\n85#8:151\n*S KotlinDebug\n*F\n+ 1 AnimatedEllipsis.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedEllipsisKt\n*L\n35#1:88\n35#1:89,10\n35#1:129\n35#1:99,6\n35#1:114,3\n35#1:123,2\n35#1:128\n35#1:105,9\n35#1:125,3\n35#1:117,6\n52#1:130,6\n64#1:136,6\n73#1:142,6\n52#1:148\n52#1:149,2\n53#1:151\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: jj0.d$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedEllipsisKt$AnimatedDot$1$1", f = "AnimatedEllipsis.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ float p;
        final /* synthetic */ y1 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f, y1 y1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = f;
            this.q = y1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h.f(this.q, this.p);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0181  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x015d  */
    private static final void d(e eVar, final long j, final float f, final int i, float f2, float f3, long j2, m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        float f4;
        int i6;
        int i7;
        long jC;
        int i8;
        boolean z;
        m mVar2;
        final e eVar2;
        final float f5;
        final long j3;
        final float f6;
        w3 w3VarC;
        e eVar3;
        float f7;
        float f8;
        Object objN;
        m.a aVar;
        y1 y1Var;
        float f9;
        final v4 v4VarE;
        boolean z2;
        Object objN2;
        boolean zChanged;
        Object objN3;
        m mVarA = mVar.A(409664002);
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.x(j) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.u(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.w(i) ? NewHope.SENDB_BYTES : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                i4 |= mVarA.u(f2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                i4 |= 196608;
                f4 = f3;
            } else {
                f4 = f3;
                if ((i2 & 196608) == 0) {
                    if (mVarA.u(f4)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i4 |= 1572864;
                jC = j2;
            } else {
                jC = j2;
                if ((i2 & 1572864) == 0) {
                    if (mVarA.x(jC)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i9 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i10 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f2;
                }
                if (i5 != 0) {
                    f8 = 0.4f;
                } else {
                    f8 = f4;
                }
                if (i7 != 0) {
                    jC = r1.c(0, 0, 2, (DefaultConstructorMarker) null);
                }
                if (w.P()) {
                    w.Y(409664002, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedDot (AnimatedEllipsis.kt:50)");
                }
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = r2.a(f7);
                    mVarA.G(objN);
                }
                y1Var = (y1) objN;
                f9 = f8;
                float f10 = f7;
                v4VarE = a0.e.e(e(y1Var), l.d(l.l(i, 0, (e0) null, 6, (Object) null), g1.Reverse, jC), 0.0f, "TypingIndicatorAnimation", (Function1) null, mVarA, (o0.d << 3) | 3072, 20);
                mVar2 = mVarA;
                Unit unit = Unit.INSTANCE;
                if ((458752 & i4) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVar2.N();
                if (z2 || objN2 == aVar.a()) {
                    objN2 = new a(f9, y1Var, null);
                    mVar2.G(objN2);
                }
                z0.g(unit, (Function2) objN2, mVar2, 6);
                e eVarN = p2.n(i3.r(eVar3, f), zj0.a.c.a.e());
                zChanged = ((i4 & 112) == 32) | mVar2.changed(v4VarE);
                objN3 = mVar2.N();
                if (zChanged || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: jj0.b
                        public final Object invoke(Object obj) {
                            return h.h(j, v4VarE, (f) obj);
                        }
                    };
                    mVar2.G(objN3);
                }
                androidx.compose.foundation.w.b(eVarN, (Function1) objN3, mVar2, 0);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                j3 = jC;
                f6 = f9;
                f5 = f10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                f5 = f2;
                j3 = jC;
                f6 = f4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return h.i(eVar2, j, f, i, f5, f6, j3, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        i5 = i3 & 32;
        if (i5 != 0) {
            i4 |= 196608;
            f4 = f3;
        } else {
            f4 = f3;
            if ((i2 & 196608) == 0) {
                if (mVarA.u(f4)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
            jC = j2;
        } else {
            jC = j2;
            if ((i2 & 1572864) == 0) {
                if (mVarA.x(jC)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
        }
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            if (i9 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar;
            }
            if (i10 != 0) {
                f7 = 1.0f;
            } else {
                f7 = f2;
            }
            if (i5 != 0) {
                f8 = 0.4f;
            } else {
                f8 = f4;
            }
            if (i7 != 0) {
                jC = r1.c(0, 0, 2, (DefaultConstructorMarker) null);
            }
            if (w.P()) {
                w.Y(409664002, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedDot (AnimatedEllipsis.kt:50)");
            }
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = r2.a(f7);
                mVarA.G(objN);
            }
            y1Var = (y1) objN;
            f9 = f8;
            float f11 = f7;
            v4VarE = a0.e.e(e(y1Var), l.d(l.l(i, 0, (e0) null, 6, (Object) null), g1.Reverse, jC), 0.0f, "TypingIndicatorAnimation", (Function1) null, mVarA, (o0.d << 3) | 3072, 20);
            mVar2 = mVarA;
            Unit unit2 = Unit.INSTANCE;
            if ((458752 & i4) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN2 = mVar2.N();
            if (z2) {
                objN2 = new a(f9, y1Var, null);
                mVar2.G(objN2);
            } else {
                objN2 = new a(f9, y1Var, null);
                mVar2.G(objN2);
            }
            z0.g(unit2, (Function2) objN2, mVar2, 6);
            e eVarN2 = p2.n(i3.r(eVar3, f), zj0.a.c.a.e());
            zChanged = ((i4 & 112) == 32) | mVar2.changed(v4VarE);
            objN3 = mVar2.N();
            if (zChanged) {
                objN3 = new Function1() { // from class: jj0.b
                    public final Object invoke(Object obj) {
                        return h.h(j, v4VarE, (f) obj);
                    }
                };
                mVar2.G(objN3);
            } else {
                objN3 = new Function1() { // from class: jj0.b
                    public final Object invoke(Object obj) {
                        return h.h(j, v4VarE, (f) obj);
                    }
                };
                mVar2.G(objN3);
            }
            androidx.compose.foundation.w.b(eVarN2, (Function1) objN3, mVar2, 0);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
            j3 = jC;
            f6 = f9;
            f5 = f11;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
            f5 = f2;
            j3 = jC;
            f6 = f4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return h.i(eVar2, j, f, i, f5, f6, j3, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float e(y1 y1Var) {
        return y1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(y1 y1Var, float f) {
        y1Var.n(f);
    }

    private static final float g(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(long j, v4 v4Var, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.i0(fVar, i0.q(j, g(v4Var), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, 0.0f, (g) null, (j0) null, 0, 126, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(e eVar, long j, float f, int i, float f2, float f3, long j2, int i2, int i3, m mVar, int i4) {
        d(eVar, j, f, i, f2, f3, j2, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x0133  */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void j(float f, long j, int i, @Nullable m mVar, final int i2, final int i3) {
        float f2;
        int i4;
        long typingIndicatorText;
        int i5;
        boolean z;
        final float f3;
        final long j2;
        final int i6;
        w3 w3VarC;
        float fA;
        long j3;
        int i7;
        float f4;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        m mVarA2 = mVar.A(1806686748);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            f2 = f;
        } else if ((i2 & 6) == 0) {
            f2 = f;
            i4 = (mVarA2.u(f2) ? 4 : 2) | i2;
        } else {
            f2 = f;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                typingIndicatorText = j;
                int i9 = mVarA2.x(typingIndicatorText) ? 32 : 16;
                i4 |= i9;
            } else {
                typingIndicatorText = j;
            }
            i4 |= i9;
        } else {
            typingIndicatorText = j;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                i5 = i;
                i4 |= mVarA2.w(i5) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i4 & 1)) {
                mVarA2.Q();
                if ((i2 & 1) != 0 || mVarA2.p()) {
                    if (i8 != 0) {
                        fA = zj0.a.b.a.a();
                    } else {
                        fA = f2;
                    }
                    if ((i3 & 2) != 0) {
                        typingIndicatorText = k.j(z7.a, mVarA2, z7.b).getChatFeed().getTypingIndicatorText();
                        i4 &= -113;
                    }
                    if (i10 != 0) {
                        f4 = fA;
                        i7 = 500;
                        j3 = typingIndicatorText;
                    } else {
                        j3 = typingIndicatorText;
                        i7 = i5;
                        f4 = fA;
                    }
                } else {
                    mVarA2.n();
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                    }
                    j3 = typingIndicatorText;
                    i7 = i5;
                    f4 = f2;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1806686748, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedEllipsis (AnimatedEllipsis.kt:33)");
                }
                j.f fVarH = j.a.h();
                e.a aVar = e.a;
                d0 d0VarB = c3.b(fVarH, b2.e.a.l(), mVarA2, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, aVar);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g3 g3Var = g3.a;
                int i11 = i4 & 112;
                int i12 = (i4 << 6) & 896;
                int i13 = (i4 << 3) & 7168;
                d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(0, 0, 2, (DefaultConstructorMarker) null), mVarA2, 1572864 | i11 | i12 | i13, 49);
                int i14 = i11 | i12 | i13;
                d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(i7 / 2, 0, 2, (DefaultConstructorMarker) null), mVarA2, i14, 49);
                d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(i7, 0, 2, (DefaultConstructorMarker) null), mVarA2, i14, 49);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                j2 = j3;
                f3 = f4;
                i6 = i7;
            } else {
                mVarA2.n();
                f3 = f2;
                j2 = typingIndicatorText;
                i6 = i5;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return h.k(f3, j2, i6, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= KyberEngine.KyberPolyBytes;
        i5 = i;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i4 & 1)) {
            mVarA2.Q();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    fA = zj0.a.b.a.a();
                } else {
                    fA = f2;
                }
                if ((i3 & 2) != 0) {
                    typingIndicatorText = k.j(z7.a, mVarA2, z7.b).getChatFeed().getTypingIndicatorText();
                    i4 &= -113;
                }
                if (i10 != 0) {
                    f4 = fA;
                    i7 = 500;
                    j3 = typingIndicatorText;
                } else {
                    j3 = typingIndicatorText;
                    i7 = i5;
                    f4 = fA;
                }
            } else {
                if (i8 != 0) {
                    fA = zj0.a.b.a.a();
                } else {
                    fA = f2;
                }
                if ((i3 & 2) != 0) {
                    typingIndicatorText = k.j(z7.a, mVarA2, z7.b).getChatFeed().getTypingIndicatorText();
                    i4 &= -113;
                }
                if (i10 != 0) {
                    f4 = fA;
                    i7 = 500;
                    j3 = typingIndicatorText;
                } else {
                    j3 = typingIndicatorText;
                    i7 = i5;
                    f4 = fA;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(1806686748, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedEllipsis (AnimatedEllipsis.kt:33)");
            }
            j.f fVarH2 = j.a.h();
            e.a aVar3 = e.a;
            d0 d0VarB2 = c3.b(fVarH2, b2.e.a.l(), mVarA2, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, aVar3);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            g3 g3Var2 = g3.a;
            int i15 = i4 & 112;
            int i16 = (i4 << 6) & 896;
            int i17 = (i4 << 3) & 7168;
            d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(0, 0, 2, (DefaultConstructorMarker) null), mVarA2, 1572864 | i15 | i16 | i17, 49);
            int i18 = i15 | i16 | i17;
            d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(i7 / 2, 0, 2, (DefaultConstructorMarker) null), mVarA2, i18, 49);
            d(null, j3, f4, i7, 0.0f, 0.0f, r1.c(i7, 0, 2, (DefaultConstructorMarker) null), mVarA2, i18, 49);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            j2 = j3;
            f3 = f4;
            i6 = i7;
        } else {
            mVarA2.n();
            f3 = f2;
            j2 = typingIndicatorText;
            i6 = i5;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.a
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(f3, j2, i6, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(float f, long j, int i, int i2, int i3, m mVar, int i4) {
        j(f, j, i, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
