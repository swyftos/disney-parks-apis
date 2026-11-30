package androidx.compose.foundation;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/e1;", "", "Lf0/k;", "interactionSource", "Landroidx/compose/foundation/f1;", "a", "(Lf0/k;Ln1/m;I)Landroidx/compose/foundation/f1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e1 {
    @Deprecated(level = DeprecationLevel.ERROR, message = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com")
    @NotNull
    default f1 a(@NotNull f0.k kVar, @Nullable p008n1.m mVar, int i6) {
        mVar.s(1257603829);
        if (p008n1.w.P()) {
            p008n1.w.Y(1257603829, i6, -1, "androidx.compose.foundation.Indication.rememberUpdatedInstance (Indication.kt:74)");
        }
        u1 u1Var = u1.f4477a;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        mVar.q();
        return u1Var;
    }
}
