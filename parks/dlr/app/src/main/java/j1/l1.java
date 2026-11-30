package j1;

import androidx.compose.ui.graphics.SolidColor;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u000e"}, d2 = {"Lj1/l1;", "", "<init>", "()V", "Lm2/d;", "b", "Lm2/d;", "_keyboardArrowLeft", "c", "_keyboardArrowRight", "a", "()Lm2/d;", "KeyboardArrowLeft", "KeyboardArrowRight", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Icons.kt\nandroidx/compose/material3/internal/Icons$AutoMirrored$Filled\n+ 2 Icons.kt\nandroidx/compose/material3/internal/IconsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 5 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,420:1\n396#2:421\n388#2,3:422\n391#2,4:426\n399#2,15:430\n416#2:464\n397#2:465\n396#2:466\n388#2,3:467\n391#2,4:471\n399#2,15:475\n416#2:509\n397#2:510\n123#3:425\n123#3:470\n640#4,2:445\n653#4,2:447\n655#4,11:453\n640#4,2:490\n653#4,2:492\n655#4,11:498\n73#5,4:449\n73#5,4:494\n*S KotlinDebug\n*F\n+ 1 Icons.kt\nandroidx/compose/material3/internal/Icons$AutoMirrored$Filled\n*L\n40#1:421\n40#1:422,3\n40#1:426,4\n44#1:430,15\n44#1:464\n40#1:465\n66#1:466\n66#1:467,3\n66#1:471,4\n70#1:475,15\n70#1:509\n66#1:510\n40#1:425\n66#1:470\n44#1:445,2\n44#1:447,2\n44#1:453,11\n70#1:490,2\n70#1:492,2\n70#1:498,11\n44#1:449,4\n70#1:494,4\n*E\n"})
public final class l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static m2.d _keyboardArrowLeft;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static m2.d _keyboardArrowRight;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l1 f16586a = new l1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16589d = 8;

    private l1() {
    }

    @NotNull
    public final m2.d a() {
        m2.d dVar = _keyboardArrowLeft;
        if (dVar != null) {
            Intrinsics.checkNotNull(dVar);
            return dVar;
        }
        m2.d.a aVar = new m2.d.a("AutoMirrored.Filled.KeyboardArrowLeft", x3.h.h(24.0f), x3.h.h(24.0f), 24.0f, 24.0f, 0L, 0, true, 96, null);
        int iA = m2.o.a();
        SolidColor solidColor = new SolidColor(androidx.compose.ui.graphics.i0.INSTANCE.a(), null);
        int iA2 = androidx.compose.ui.graphics.z1.INSTANCE.a();
        int iA3 = androidx.compose.ui.graphics.a2.INSTANCE.a();
        m2.f fVar = new m2.f();
        fVar.h(15.41f, 16.59f);
        fVar.f(10.83f, 12.0f);
        fVar.g(4.58f, -4.59f);
        fVar.f(14.0f, 6.0f);
        fVar.g(-6.0f, 6.0f);
        fVar.g(6.0f, 6.0f);
        fVar.g(1.41f, -1.41f);
        fVar.a();
        m2.d dVarF = aVar.c(fVar.c(), (14336 & 2) != 0 ? m2.o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? m2.o.b() : iA2, (14336 & 512) != 0 ? m2.o.c() : iA3, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & NotificationCompat.FLAG_BUBBLE) == 0 ? 0.0f : 1.0f, (14336 & 8192) != 0 ? 0.0f : 0.0f).f();
        _keyboardArrowLeft = dVarF;
        Intrinsics.checkNotNull(dVarF);
        return dVarF;
    }

    @NotNull
    public final m2.d b() {
        m2.d dVar = _keyboardArrowRight;
        if (dVar != null) {
            Intrinsics.checkNotNull(dVar);
            return dVar;
        }
        m2.d.a aVar = new m2.d.a("AutoMirrored.Filled.KeyboardArrowRight", x3.h.h(24.0f), x3.h.h(24.0f), 24.0f, 24.0f, 0L, 0, true, 96, null);
        int iA = m2.o.a();
        SolidColor solidColor = new SolidColor(androidx.compose.ui.graphics.i0.INSTANCE.a(), null);
        int iA2 = androidx.compose.ui.graphics.z1.INSTANCE.a();
        int iA3 = androidx.compose.ui.graphics.a2.INSTANCE.a();
        m2.f fVar = new m2.f();
        fVar.h(8.59f, 16.59f);
        fVar.f(13.17f, 12.0f);
        fVar.f(8.59f, 7.41f);
        fVar.f(10.0f, 6.0f);
        fVar.g(6.0f, 6.0f);
        fVar.g(-6.0f, 6.0f);
        fVar.g(-1.41f, -1.41f);
        fVar.a();
        m2.d dVarF = aVar.c(fVar.c(), (14336 & 2) != 0 ? m2.o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? m2.o.b() : iA2, (14336 & 512) != 0 ? m2.o.c() : iA3, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & NotificationCompat.FLAG_BUBBLE) == 0 ? 0.0f : 1.0f, (14336 & 8192) != 0 ? 0.0f : 0.0f).f();
        _keyboardArrowRight = dVarF;
        Intrinsics.checkNotNull(dVarF);
        return dVarF;
    }
}
