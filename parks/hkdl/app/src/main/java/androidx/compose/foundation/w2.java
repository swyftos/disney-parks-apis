package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "reverseScrolling", "Lc0/w0;", "flingBehavior", "Le0/m;", "interactionSource", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Lc0/s;", "bringIntoViewSpec", "a", "(Landroidx/compose/ui/Modifier;Lc0/y1;Lc0/j1;ZZLc0/w0;Le0/m;ZLandroidx/compose/foundation/OverscrollEffect;Lc0/s;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w2 {
    public static final Modifier a(Modifier modifier, p002c0.y1 y1Var, p002c0.j1 j1Var, boolean z6, boolean z7, p002c0.w0 w0Var, e0.m mVar, boolean z8, OverscrollEffect overscrollEffect, p002c0.s sVar) {
        return d0.a(modifier, j1Var).then(new ScrollingContainerElement(y1Var, j1Var, z6, z7, w0Var, mVar, sVar, z8, overscrollEffect));
    }
}
