package p004i1;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.material3.e;
import f2.k;
import j1.m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Li1/l6;", "", "<init>", "()V", "", "expanded", "Landroidx/compose/ui/e;", "modifier", "", "b", "(ZLandroidx/compose/ui/e;Ln1/m;II)V", "Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/foundation/layout/s2;", "getItemContentPadding", "()Landroidx/compose/foundation/layout/s2;", "ItemContentPadding", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1539\n75#2:1540\n75#2:1541\n75#2:1542\n75#2:1543\n113#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n*L\n579#1:1538\n740#1:1539\n866#1:1540\n978#1:1541\n1089#1:1542\n1188#1:1543\n845#1:1544\n*E\n"})
public final class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l6 f14123a = new l6();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 ItemContentPadding = p2.f(e.f4670a, h.h(0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14125c = 0;

    private l6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(l6 l6Var, boolean z5, androidx.compose.ui.e eVar, int i6, int i7, m mVar, int i8) {
        l6Var.b(z5, eVar, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public final void b(final boolean z5, @Nullable androidx.compose.ui.e eVar, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        m mVarA = mVar.A(-1732824199);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (w.P()) {
                w.Y(-1732824199, i8, -1, "androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:511)");
            }
            p7.e(m1.f16604a.a(), null, k.a(eVar, z5 ? 180.0f : 0.0f), 0L, mVarA, 48, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final androidx.compose.ui.e eVar2 = eVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.k6
                public final Object invoke(Object obj, Object obj2) {
                    return l6.c(this.f14007a, z5, eVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
