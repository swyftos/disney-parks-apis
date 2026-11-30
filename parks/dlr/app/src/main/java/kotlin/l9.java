package kotlin;

import androidx.compose.ui.graphics.i0;
import f0.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.v4;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0012\u0010\u000eJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000eJ-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lc1/l9;", "", "", "enabled", "Ln1/v4;", "Landroidx/compose/ui/graphics/i0;", "d", "(ZLn1/m;I)Ln1/v4;", "backgroundColor", "b", "error", "Lf0/k;", "interactionSource", "i", "(ZZLf0/k;Ln1/m;I)Ln1/v4;", "isError", "c", "(ZZLn1/m;I)Ln1/v4;", "a", "e", "f", "g", "h", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l9 {
    @NotNull
    default v4<i0> a(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        mVar.s(-1036335134);
        if (w.P()) {
            w.Y(-1036335134, i6, -1, "androidx.compose.material.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:123)");
        }
        v4<i0> v4VarC = c(z5, z6, mVar, (i6 & 126) | ((i6 >> 3) & 896));
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarC;
    }

    @NotNull
    v4<i0> b(boolean z5, @Nullable m mVar, int i6);

    @NotNull
    v4<i0> backgroundColor(boolean z5, @Nullable m mVar, int i6);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use/implement overload with interactionSource parameter", replaceWith = @ReplaceWith(expression = "leadingIconColor(enabled, isError, interactionSource)", imports = {}))
    @NotNull
    v4<i0> c(boolean z5, boolean z6, @Nullable m mVar, int i6);

    @NotNull
    v4<i0> d(boolean z5, @Nullable m mVar, int i6);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use/implement overload with interactionSource parameter", replaceWith = @ReplaceWith(expression = "trailingIconColor(enabled, isError, interactionSource)", imports = {}))
    @NotNull
    v4<i0> e(boolean z5, boolean z6, @Nullable m mVar, int i6);

    @NotNull
    default v4<i0> f(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        mVar.s(454310320);
        if (w.P()) {
            w.Y(454310320, i6, -1, "androidx.compose.material.TextFieldColors.trailingIconColor (TextFieldDefaults.kt:155)");
        }
        v4<i0> v4VarE = e(z5, z6, mVar, (i6 & 126) | ((i6 >> 3) & 896));
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarE;
    }

    @NotNull
    v4<i0> g(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6);

    @NotNull
    v4<i0> h(boolean z5, @Nullable m mVar, int i6);

    @NotNull
    v4<i0> i(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6);
}
