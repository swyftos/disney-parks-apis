package kj0;

import androidx.compose.foundation.layout.f3;
import i1.jg;
import i1.z7;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import p003jj0.Function1;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "timestamp", "", "relativeTimestamp", "", "stringRes", "Lkotlin/Function0;", "", "leadingContent", "e", "(JZLjava/lang/Integer;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateBreakEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateBreakEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/DateBreakEntryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,73:1\n1282#2,6:74\n*S KotlinDebug\n*F\n+ 1 DateBreakEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/DateBreakEntryKt\n*L\n54#1:74,6\n*E\n"})
public final class d0 {
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x008e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0096  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void e(final long j, boolean z, @Nullable Integer num, @Nullable Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Integer num2;
        int i5;
        int i6;
        int i7;
        boolean z3;
        final Function2<? super n1.m, ? super Integer, Unit> function3;
        final boolean z4;
        final Integer num3;
        w3 w3VarC;
        final boolean z5;
        final Integer num4;
        final Function2<? super n1.m, ? super Integer, Unit> function4;
        n1.m mVarA = mVar.A(-485660477);
        if ((i & 6) == 0) {
            i3 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= mVarA.t(z2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    num2 = num;
                    if (mVarA.changed(num2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (mVarA.P(function2)) {
                            i7 = NewHope.SENDB_BYTES;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (mVarA.e(z3, i3 & 1)) {
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                        }
                        Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, 6);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function3 = function4;
                        z4 = z5;
                        num3 = num4;
                    } else {
                        mVarA.n();
                        function3 = function2;
                        z4 = z2;
                        num3 = num2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: kj0.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    mVarA.n();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: kj0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            num2 = num;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA.P(function2)) {
                        i7 = NewHope.SENDB_BYTES;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    mVarA.n();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: kj0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                mVarA.n();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                num2 = num;
                if (mVarA.changed(num2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA.P(function2)) {
                        i7 = NewHope.SENDB_BYTES;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    mVarA.n();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: kj0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                mVarA.n();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        num2 = num;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i7 = NewHope.SENDB_BYTES;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                mVarA.n();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i8 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (n1.w.P()) {
                n1.w.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
            }
            Function1.b(v1.v.e(-1457627232, true, new Function3() { // from class: kj0.z
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d0.f(function4, z5, j, num4, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
            function3 = function4;
            z4 = z5;
            num3 = num4;
        } else {
            mVarA.n();
            function3 = function2;
            z4 = z2;
            num3 = num2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.i(j, z4, num3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(final Function2 function2, final boolean z, final long j, final Integer num, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$PageBreak");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1457627232, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry.<anonymous> (DateBreakEntry.kt:29)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            n1.h0.c(jg.q().d(g3.c(z7Var.e(mVar, i2).g(), androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVar, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null)), v1.v.e(1418519648, true, new Function2() { // from class: kj0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.g(function2, z, j, num, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, n1.x2.i | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, boolean z, long j, Integer num, n1.m mVar, int i) {
        boolean z2;
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1418519648, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry.<anonymous>.<anonymous> (DateBreakEntry.kt:31)");
            }
            if (function2 == null) {
                mVar2.s(935644185);
            } else {
                mVar2.s(935644186);
                function2.invoke(mVar2, 0);
                if (num == null) {
                    mVar2.s(-90289065);
                    jg.j(e3.h.a(ui0.h.E0, mVar2, 0), (androidx.compose.ui.e) null, 0L, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, (g3) null, mVar, 0, 0, 262142);
                    mVar2 = mVar;
                } else {
                    mVar2.s(-91839716);
                }
                mVar2.q();
            }
            mVar2.q();
            String strK = z ? yi0.c.k(yi0.c.a, j, 0L, 2, null) : yi0.c.a.l(j);
            if (num == null) {
                mVar2.s(1692767085);
                mVar2.q();
                z2 = false;
            } else {
                mVar2.s(1692768456);
                z2 = false;
                strK = e3.h.b(num.intValue(), new Object[]{strK}, mVar2, 0);
                mVar2.q();
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVar2.N();
            if (objN == n1.m.a.a()) {
                objN = new kotlin.jvm.functions.Function1() { // from class: kj0.c0
                    public final Object invoke(Object obj) {
                        return d0.h((g3.g0) obj);
                    }
                };
                mVar2.G(objN);
            }
            jg.j(strK, g3.u.f(aVar, z2, (kotlin.jvm.functions.Function1) objN, 1, (Object) null), 0L, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, (g3) null, mVar, 0, 0, 262140);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(long j, boolean z, Integer num, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        e(j, z, num, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
