package u3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lu3/h;", "start", "stop", "", "fraction", "b", "(FFF)F", "width", "height", "Lu3/k;", "a", "(FF)J", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,435:1\n97#1:436\n254#1:441\n363#1:448\n424#1:458\n429#1:460\n139#2:437\n53#3,3:438\n53#3,3:442\n53#3,3:445\n53#3,3:450\n53#3,3:453\n58#4:449\n52#4:456\n52#4:457\n52#4:459\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n108#1:436\n265#1:441\n374#1:448\n434#1:458\n434#1:460\n166#1:437\n188#1:438,3\n280#1:442,3\n287#1:445,3\n379#1:450,3\n397#1:453,3\n379#1:449\n424#1:456\n429#1:457\n434#1:459\n*E\n"})
public final class i {
    public static final long a(float f6, float f7) {
        return k.d((((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32));
    }

    public static final float b(float f6, float f7, float f8) {
        return h.h(w3.c.b(f6, f7, f8));
    }
}
