package f1;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.z1;
import androidx.core.app.NotificationCompat;
import d1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m2.d;
import m2.f;
import m2.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005¨\u0006\u0007"}, d2 = {"Lm2/d;", "a", "Lm2/d;", "_arrowBack", "Ld1/b;", "(Ld1/b;)Lm2/d;", "ArrowBack", "material-icons-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrowBack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrowBack.kt\nandroidx/compose/material/icons/automirrored/outlined/ArrowBackKt\n+ 2 Icons.kt\nandroidx/compose/material/icons/IconsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 5 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,48:1\n223#2:49\n216#2,3:50\n219#2,4:54\n233#2,18:58\n253#2:95\n174#3:53\n705#4,2:76\n717#4,2:78\n719#4,11:84\n72#5,4:80\n*S KotlinDebug\n*F\n+ 1 ArrowBack.kt\nandroidx/compose/material/icons/automirrored/outlined/ArrowBackKt\n*L\n29#1:49\n29#1:50,3\n29#1:54,4\n30#1:58,18\n30#1:95\n29#1:53\n30#1:76,2\n30#1:78,2\n30#1:84,11\n30#1:80,4\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static d f11129a;

    @NotNull
    public static final d a(@NotNull b bVar) {
        d dVar = f11129a;
        if (dVar != null) {
            Intrinsics.checkNotNull(dVar);
            return dVar;
        }
        d.a aVar = new d.a("AutoMirrored.Outlined.ArrowBack", h.h(24.0f), h.h(24.0f), 24.0f, 24.0f, 0L, 0, true, 96, null);
        int iA = o.a();
        SolidColor solidColor = new SolidColor(i0.INSTANCE.a(), null);
        int iA2 = z1.INSTANCE.a();
        int iA3 = a2.INSTANCE.a();
        f fVar = new f();
        fVar.h(20.0f, 11.0f);
        fVar.d(7.83f);
        fVar.g(5.59f, -5.59f);
        fVar.f(12.0f, 4.0f);
        fVar.g(-8.0f, 8.0f);
        fVar.g(8.0f, 8.0f);
        fVar.g(1.41f, -1.41f);
        fVar.f(7.83f, 13.0f);
        fVar.d(20.0f);
        fVar.j(-2.0f);
        fVar.a();
        d dVarF = aVar.c(fVar.c(), (14336 & 2) != 0 ? o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? o.b() : iA2, (14336 & 512) != 0 ? o.c() : iA3, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & NotificationCompat.FLAG_BUBBLE) == 0 ? 0.0f : 1.0f, (14336 & 8192) != 0 ? 0.0f : 0.0f).f();
        f11129a = dVarF;
        Intrinsics.checkNotNull(dVarF);
        return dVarF;
    }
}
