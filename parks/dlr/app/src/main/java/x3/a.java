package x3;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "context", "Lx3/d;", "a", "(Landroid/content/Context;)Lx3/d;", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @NotNull
    public static final d a(@NotNull Context context) {
        float f6 = context.getResources().getConfiguration().fontScale;
        float f7 = context.getResources().getDisplayMetrics().density;
        y3.a aVarB = y3.b.f22906a.b(f6);
        if (aVarB == null) {
            aVarB = new LinearFontScaleConverter(f6);
        }
        return new DensityWithConverter(f7, f6, aVarB);
    }
}
