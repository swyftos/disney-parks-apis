package xj0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import java.io.File;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aQ\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a2\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljava/io/File;", "file", "Lkotlin/Function1;", "", "", "onZoomChanged", "Lkotlin/Function0;", "onClick", "", "contentDescription", "j", "(Landroidx/compose/ui/Modifier;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "", "attachment", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/z;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentViewport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentViewport.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentViewportKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,80:1\n30#2:81\n30#2:89\n80#3:82\n80#3:90\n1282#4,6:83\n1282#4,6:91\n*S KotlinDebug\n*F\n+ 1 AttachmentViewport.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentViewportKt\n*L\n30#1:81\n53#1:89\n30#1:82\n53#1:90\n31#1:83,6\n54#1:91,6\n*E\n"})
public final class o {
    private static final void h(final Modifier modifier, Function3<? super androidx.compose.foundation.layout.z, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        final Function3<? super androidx.compose.foundation.layout.z, ? super Composer, ? super Integer, Unit> function4;
        Composer composerD = composer.D(-772909886);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function3) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-772909886, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentPreviewContainer (AttachmentViewport.kt:65)");
            }
            function4 = function3;
            androidx.compose.foundation.layout.y.c(g3.f(modifier, 0.0f, 1, (Object) null), y1.e.a.e(), false, function4, composerD, ((i3 << 6) & 7168) | 48, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function4 = function3;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: xj0.k
                public final Object invoke(Object obj, Object obj2) {
                    return o.i(modifier, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        h(modifier, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void j(Modifier modifier, final File file, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, String str, Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        boolean z;
        final String str3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(function1, "onZoomChanged");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-1058353103);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(file) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                str2 = str;
                i3 |= composerD.changed(str2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier = Modifier.a;
                }
                if (i5 != 0) {
                    str2 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1058353103, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport (AttachmentViewport.kt:22)");
                }
                h(modifier, s1.v.e(698578012, true, new Function3() { // from class: xj0.h
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o.l(file, str2, function1, function0, (androidx.compose.foundation.layout.z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, (i3 & 14) | 48, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            str3 = str2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier2 = modifier;
                d3VarF.a(new Function2() { // from class: xj0.i
                    public final Object invoke(Object obj, Object obj2) {
                        return o.n(modifier2, file, function1, function0, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str2 = str;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (i5 != 0) {
                str2 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1058353103, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport (AttachmentViewport.kt:22)");
            }
            h(modifier, s1.v.e(698578012, true, new Function3() { // from class: xj0.h
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o.l(file, str2, function1, function0, (androidx.compose.foundation.layout.z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, (i3 & 14) | 48, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        str3 = str2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier;
            d3VarF.a(new Function2() { // from class: xj0.i
                public final Object invoke(Object obj, Object obj2) {
                    return o.n(modifier3, file, function1, function0, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void k(Modifier modifier, final Object obj, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, String str, Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        boolean z;
        final String str3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(function1, "onZoomChanged");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-1784891895);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                str2 = str;
                i3 |= composerD.changed(str2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier = Modifier.a;
                }
                if (i5 != 0) {
                    str2 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1784891895, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport (AttachmentViewport.kt:45)");
                }
                h(modifier, s1.v.e(-2005311362, true, new Function3() { // from class: xj0.l
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return o.o(obj, str2, function1, function0, (androidx.compose.foundation.layout.z) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerD, 54), composerD, (i3 & 14) | 48, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            str3 = str2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier2 = modifier;
                d3VarF.a(new Function2() { // from class: xj0.m
                    public final Object invoke(Object obj2, Object obj3) {
                        return o.q(modifier2, obj, function1, function0, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str2 = str;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (i5 != 0) {
                str2 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1784891895, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport (AttachmentViewport.kt:45)");
            }
            h(modifier, s1.v.e(-2005311362, true, new Function3() { // from class: xj0.l
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return o.o(obj, str2, function1, function0, (androidx.compose.foundation.layout.z) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composerD, (i3 & 14) | 48, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        str3 = str2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier;
            d3VarF.a(new Function2() { // from class: xj0.m
                public final Object invoke(Object obj2, Object obj3) {
                    return o.q(modifier3, obj, function1, function0, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(File file, String str, final Function1 function1, Function0 function0, androidx.compose.foundation.layout.z zVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(zVar, "$this$AttachmentPreviewContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(zVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(698578012, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport.<anonymous> (AttachmentViewport.kt:23)");
            }
            long jC = u3.r.c((((long) u3.b.l(zVar.c())) << 32) | (((long) u3.b.k(zVar.c())) & 4294967295L));
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function3() { // from class: xj0.j
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o.m(function1, ((Float) obj).floatValue(), (e2.e) obj2, ((Float) obj3).floatValue());
                    }
                };
                composer.I(objO);
            }
            p003zj0.v.r(null, file, null, null, null, str, true, false, true, jC, (Function3) objO, function0, 0.0f, composer, 114822144, 0, 4117);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, float f, e2.e eVar, float f2) {
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Modifier modifier, File file, Function1 function1, Function0 function0, String str, int i, int i2, Composer composer, int i3) {
        j(modifier, file, function1, function0, str, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Object obj, String str, final Function1 function1, Function0 function0, androidx.compose.foundation.layout.z zVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(zVar, "$this$AttachmentPreviewContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(zVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2005311362, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentViewport.<anonymous> (AttachmentViewport.kt:46)");
            }
            long jC = u3.r.c((((long) u3.b.l(zVar.c())) << 32) | (((long) u3.b.k(zVar.c())) & 4294967295L));
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function3() { // from class: xj0.n
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return o.p(function1, ((Float) obj2).floatValue(), (e2.e) obj3, ((Float) obj4).floatValue());
                    }
                };
                composer.I(objO);
            }
            p003zj0.v.r(null, obj, null, null, null, str, true, false, true, jC, (Function3) objO, function0, 0.0f, composer, 114822144, 0, 4117);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function1 function1, float f, e2.e eVar, float f2) {
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, Object obj, Function1 function1, Function0 function0, String str, int i, int i2, Composer composer, int i3) {
        k(modifier, obj, function1, function0, str, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
