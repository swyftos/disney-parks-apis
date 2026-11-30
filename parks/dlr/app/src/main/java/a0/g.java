package a0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z.y;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052<\u0010\r\u001a8\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Luk0/h;", "layoutInfo", "La0/a0;", Utils.Str.EMPTY_STRING, "decayAnimationSpec", "La0/k;", "springAnimationSpec", "Lkotlin/Function3;", Utils.Str.EMPTY_STRING, "Lkotlin/ParameterName;", "name", SpellCheckPlugin.START_INDEX_KEY, "targetIndex", "snapIndex", "Luk0/e;", "a", "(Luk0/h;La0/a0;La0/k;Lkotlin/jvm/functions/Function3;Ln1/m;II)Luk0/e;", "lib_release"}, k = 2, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class g {
    @NotNull
    public static final e a(@NotNull h layoutInfo, @Nullable a0<Float> a0Var, @Nullable k<Float> kVar, @NotNull Function3<? super h, ? super Integer, ? super Integer, Integer> snapIndex, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
        mVar.L(-632874525);
        int i3 = 0;
        if ((i2 & 2) != 0) {
            a0Var = y.b(mVar, 0);
        }
        if ((i2 & 4) != 0) {
            kVar = f.a.b();
        }
        Object[] objArr = {layoutInfo, a0Var, kVar, snapIndex};
        mVar.L(-3685570);
        boolean zChanged = false;
        while (i3 < 4) {
            Object obj = objArr[i3];
            i3++;
            zChanged |= mVar.changed(obj);
        }
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            objN = new e(layoutInfo, a0Var, kVar, snapIndex);
            mVar.G(objN);
        }
        mVar.X();
        e eVar = (e) objN;
        mVar.X();
        return eVar;
    }
}
