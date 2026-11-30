package ak;

import android.widget.LinearLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class qf extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab l;
    public final /* synthetic */ LinearLayout p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf(ab abVar, LinearLayout linearLayout) {
        super(1);
        this.l = abVar;
        this.p = linearLayout;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.l.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.h.e = zBooleanValue;
        if (zBooleanValue) {
            LinearLayout linearLayout = this.p;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.p;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }
}
