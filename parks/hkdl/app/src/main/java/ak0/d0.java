package ak0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import g3.z2;
import k1.d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import p003zj0.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "timestamp", "", "relativeTimestamp", "", "stringRes", "Lkotlin/Function0;", "", "leadingContent", "e", "(JZLjava/lang/Integer;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void e(final long j, boolean z, Integer num, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Integer num2;
        int i5;
        int i6;
        int i7;
        boolean z3;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        final boolean z4;
        final Integer num3;
        d3 d3VarF;
        final boolean z5;
        final Integer num4;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        Composer composerD = composer.D(-485660477);
        if ((i & 6) == 0) {
            i3 = (composerD.A(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    num2 = num;
                    if (composerD.changed(num2)) {
                        i5 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (composerD.R(function2)) {
                            i7 = 2048;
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
                    if (composerD.g(z3, i3 & 1)) {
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                        }
                        Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, 6);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function4;
                        z4 = z5;
                        num3 = num4;
                    } else {
                        composerD.r();
                        function3 = function2;
                        z4 = z2;
                        num3 = num2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: ak0.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.g(z3, i3 & 1)) {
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    composerD.r();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ak0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            num2 = num;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerD.R(function2)) {
                        i7 = 2048;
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
                if (composerD.g(z3, i3 & 1)) {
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    composerD.r();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ak0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z3, i3 & 1)) {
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                composerD.r();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                num2 = num;
                if (composerD.changed(num2)) {
                    i5 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerD.R(function2)) {
                        i7 = 2048;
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
                if (composerD.g(z3, i3 & 1)) {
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                    }
                    Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function4;
                    z4 = z5;
                    num3 = num4;
                } else {
                    composerD.r();
                    function3 = function2;
                    z4 = z2;
                    num3 = num2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ak0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z3, i3 & 1)) {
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                composerD.r();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        num2 = num;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (composerD.R(function2)) {
                    i7 = 2048;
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
            if (composerD.g(z3, i3 & 1)) {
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
                }
                Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function4;
                z4 = z5;
                num3 = num4;
            } else {
                composerD.r();
                function3 = function2;
                z4 = z2;
                num3 = num2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z3, i3 & 1)) {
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-485660477, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry (DateBreakEntry.kt:27)");
            }
            Function1.b(s1.v.e(-1457627232, true, new Function3() { // from class: ak0.z
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d0.f(function4, z5, j, num4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function3 = function4;
            z4 = z5;
            num3 = num4;
        } else {
            composerD.r();
            function3 = function2;
            z4 = z2;
            num3 = num2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.i(j, z4, num3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(final Function2 function2, final boolean z, final long j, final Integer num, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$PageBreak");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1457627232, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry.<anonymous> (DateBreakEntry.kt:29)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k1.b0.c(af.i().d(z2.c(u7Var.e(composer, i2).e(), androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composer, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null)), s1.v.e(1418519648, true, new Function2() { // from class: ak0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.g(function2, z, j, num, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, k1.h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, boolean z, long j, Integer num, Composer composer, int i) {
        boolean z2;
        Composer composer2 = composer;
        if (composer2.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1418519648, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.DateBreakEntry.<anonymous>.<anonymous> (DateBreakEntry.kt:31)");
            }
            if (function2 == null) {
                composer2.v(935644185);
            } else {
                composer2.v(935644186);
                function2.invoke(composer2, 0);
                if (num == null) {
                    composer2.v(-90289065);
                    af.g(b3.h.a(kj0.h.E0, composer2, 0), (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, (z2) null, composer, 0, 0, 262142);
                    composer2 = composer;
                } else {
                    composer2.v(-91839716);
                }
                composer2.t();
            }
            composer2.t();
            String strK = z ? oj0.c.k(oj0.c.a, j, 0L, 2, null) : oj0.c.a.l(j);
            if (num == null) {
                composer2.v(1692767085);
                composer2.t();
                z2 = false;
            } else {
                composer2.v(1692768456);
                z2 = false;
                strK = b3.h.b(num.intValue(), new Object[]{strK}, composer2, 0);
                composer2.t();
            }
            Modifier.a aVar = Modifier.a;
            Object objO = composer2.O();
            if (objO == Composer.a.a()) {
                objO = new kotlin.jvm.functions.Function1() { // from class: ak0.c0
                    public final Object invoke(Object obj) {
                        return d0.h((d3.f0) obj);
                    }
                };
                composer2.I(objO);
            }
            af.g(strK, d3.u.f(aVar, z2, (kotlin.jvm.functions.Function1) objO, 1, (Object) null), 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1) null, (z2) null, composer, 0, 0, 262140);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.s(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(long j, boolean z, Integer num, Function2 function2, int i, int i2, Composer composer, int i3) {
        e(j, z, num, function2, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
