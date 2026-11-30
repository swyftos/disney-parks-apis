package h0;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "beyondBoundsItemCount", "Lj0/n;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/Composer;I)Lj0/n;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,61:1\n1282#2,6:62\n*S KotlinDebug\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n*L\n29#1:62,6\n*E\n"})
public final class j {
    public static final p006j0.n a(LazyListState lazyListState, int i6, Composer composer, int i7) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1877443446, i7, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:27)");
        }
        boolean z6 = ((((i7 & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i7 & 6) == 4) | ((((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.z(i6)) || (i7 & 48) == 32);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new k(lazyListState, i6);
            composer.I(objO);
        }
        k kVar = (k) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return kVar;
    }
}
