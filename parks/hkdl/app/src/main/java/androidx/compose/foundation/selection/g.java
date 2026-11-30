package androidx.compose.foundation.selection;

import androidx.compose.foundation.b0;
import androidx.compose.foundation.k1;
import com.baidu.location.LocationConst;
import e0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004d3.d0;
import p004d3.f0;
import p004d3.j;
import w2.d2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/selection/g;", "Landroidx/compose/foundation/b0;", "Lf3/a;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Le0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "Ld3/j;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lf3/a;Le0/m;Landroidx/compose/foundation/k1;ZZLd3/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "B3", "(Lf3/a;Le0/m;Landroidx/compose/foundation/k1;ZZLd3/j;Lkotlin/jvm/functions/Function0;)V", "Ld3/f0;", "c3", "(Ld3/f0;)V", "A", "Lf3/a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g extends b0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private f3.a state;

    public /* synthetic */ g(f3.a aVar, m mVar, k1 k1Var, boolean z6, boolean z7, j jVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, mVar, k1Var, z6, z7, jVar, function0);
    }

    public final void B3(f3.a state, m interactionSource, k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, j role, Function0<Unit> onClick) {
        if (this.state != state) {
            this.state = state;
            d2.b(this);
        }
        super.A3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, null, role, onClick);
    }

    @Override // androidx.compose.foundation.c
    public void c3(f0 f0Var) {
        d0.A0(f0Var, this.state);
    }

    private g(f3.a aVar, m mVar, k1 k1Var, boolean z6, boolean z7, j jVar, Function0<Unit> function0) {
        super(mVar, k1Var, z6, z7, null, jVar, function0, null);
        this.state = aVar;
    }
}
