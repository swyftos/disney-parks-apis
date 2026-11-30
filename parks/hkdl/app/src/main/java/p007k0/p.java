package p007k0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p006j0.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "beyondViewportPageCount", "Lj0/n;", "a", "(Lk0/d1;ILandroidx/compose/runtime/Composer;I)Lj0/n;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,62:1\n1282#2,6:63\n*S KotlinDebug\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n*L\n27#1:63,6\n*E\n"})
public final class p {
    public static final n a(d1 d1Var, int i6, Composer composer, int i7) {
        if (d.P()) {
            d.Y(373558254, i7, -1, "androidx.compose.foundation.pager.rememberPagerBeyondBoundsState (PagerBeyondBoundsModifier.kt:25)");
        }
        boolean z6 = ((((i7 & 14) ^ 6) > 4 && composer.changed(d1Var)) || (i7 & 6) == 4) | ((((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.z(i6)) || (i7 & 48) == 32);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new q(d1Var, i6);
            composer.I(objO);
        }
        q qVar = (q) objO;
        if (d.P()) {
            d.X();
        }
        return qVar;
    }
}
