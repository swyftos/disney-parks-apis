package a0;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.g1;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.d;
import x3.h;
import z.y;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¿\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102<\u0010\u0015\u001a8\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u0012H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aa\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function2;", "Luk0/h;", "Lkotlin/ParameterName;", "name", "layoutInfo", "Luk0/i;", "item", Utils.Str.EMPTY_STRING, "snapOffsetForItem", "Lx3/h;", "endContentPadding", "La0/a0;", Utils.Str.EMPTY_STRING, "decayAnimationSpec", "La0/k;", "springAnimationSpec", "Lkotlin/Function3;", SpellCheckPlugin.START_INDEX_KEY, "targetIndex", "snapIndex", "Luk0/e;", "b", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;FLa0/a0;La0/k;Lkotlin/jvm/functions/Function3;Ln1/m;II)Luk0/e;", "Luk0/b;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;FLn1/m;II)Luk0/b;", "lib_release"}, k = 2, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a {
    @NotNull
    public static final b a(@NotNull LazyListState lazyListState, @Nullable Function2<? super h, ? super SnapperLayoutItemInfo, Integer> function2, float f, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        mVar.L(-1050829263);
        if ((i2 & 2) != 0) {
            function2 = d.a.a();
        }
        Function2<? super h, ? super SnapperLayoutItemInfo, Integer> function3 = function2;
        if ((i2 & 4) != 0) {
            f = h.h(0);
        }
        mVar.L(-3686552);
        boolean zChanged = mVar.changed(lazyListState) | mVar.changed(function3);
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            b bVar = new b(lazyListState, function3, 0, 4, null);
            mVar.G(bVar);
            objN = bVar;
        }
        mVar.X();
        b bVar2 = (b) objN;
        bVar2.o(((d) mVar.l(g1.f())).r1(f));
        mVar.X();
        return bVar2;
    }

    @NotNull
    public static final e b(@NotNull LazyListState lazyListState, @Nullable Function2<? super h, ? super SnapperLayoutItemInfo, Integer> function2, float f, @Nullable a0<Float> a0Var, @Nullable k<Float> kVar, @NotNull Function3<? super h, ? super Integer, ? super Integer, Integer> snapIndex, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
        mVar.L(-632875458);
        if ((i2 & 2) != 0) {
            function2 = d.a.a();
        }
        Function2<? super h, ? super SnapperLayoutItemInfo, Integer> function3 = function2;
        if ((i2 & 4) != 0) {
            f = h.h(0);
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            a0Var = y.b(mVar, 0);
        }
        if ((i2 & 16) != 0) {
            kVar = f.a.b();
        }
        e eVarA = g.a(a(lazyListState, function3, f2, mVar, i & 1022, 0), a0Var, kVar, snapIndex, mVar, ((i >> 6) & 7168) | n36.COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER, 0);
        mVar.X();
        return eVarA;
    }
}
