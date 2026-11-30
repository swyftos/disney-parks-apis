package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "a", "(F)F", "offset", "", "b", "(F)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "NestedScrollInteropConnectionKt")
@SourceDebugExtension({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,365:1\n65#2:366\n65#2:369\n65#2:372\n69#2:375\n69#2:378\n69#2:381\n65#2:388\n69#2:391\n60#3:367\n60#3:370\n60#3:373\n70#3:376\n70#3:379\n70#3:382\n53#3,3:385\n60#3:389\n70#3:392\n22#4:368\n22#4:371\n22#4:374\n22#4:377\n22#4:380\n22#4:383\n22#4:390\n22#4:393\n30#5:384\n75#6:394\n75#6:395\n1282#7,6:396\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n281#1:366\n282#1:369\n284#1:372\n288#1:375\n289#1:378\n291#1:381\n313#1:388\n316#1:391\n281#1:367\n282#1:370\n284#1:373\n288#1:376\n289#1:379\n291#1:382\n294#1:385,3\n313#1:389\n316#1:392\n281#1:368\n282#1:371\n284#1:374\n288#1:377\n289#1:380\n291#1:383\n313#1:390\n316#1:393\n294#1:384\n354#1:394\n356#1:395\n357#1:396,6\n*E\n"})
public final class g2 {
    private static final float a(float f6) {
        return (float) (f6 >= 0.0f ? Math.ceil(f6) : Math.floor(f6));
    }

    public static final int b(float f6) {
        return ((int) a(f6)) * (-1);
    }
}
