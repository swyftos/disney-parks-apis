package p007k0;

import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "isVertical", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "a", "(Lk0/d1;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,30:1\n1282#2,6:31\n*S KotlinDebug\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n*L\n28#1:31,6\n*E\n"})
public final class w0 {
    public static final LazyLayoutSemanticState a(d1 d1Var, boolean z6, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-786344289, i6, -1, "androidx.compose.foundation.pager.rememberPagerSemanticState (PagerSemantics.kt:26)");
        }
        boolean z7 = ((((i6 & 14) ^ 6) > 4 && composer.changed(d1Var)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z6)) || (i6 & 48) == 32);
        Object objO = composer.O();
        if (z7 || objO == Composer.INSTANCE.a()) {
            objO = l.a(d1Var, z6);
            composer.I(objO);
        }
        LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objO;
        if (d.P()) {
            d.X();
        }
        return lazyLayoutSemanticState;
    }
}
