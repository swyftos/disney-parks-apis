package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e6 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(ah ahVar) {
        super(0);
        this.a = ahVar;
    }

    public final Object invoke() {
        Boolean boolValueOf;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        yh yhVarB = this.a.b();
        boolean zB = false;
        if (yhVarB == null || (maskingRulesTextMasking = yhVarB.a) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf((maskingRulesTextMasking.getMaskAllText() || maskingRulesTextMasking.getMaskOnly() == null) ? false : true);
        }
        if (boolValueOf == null) {
            zB = this.a.a.b(bj.c.SESSION_REPLAY_DEFAULT_MASKING, true);
        } else if (!boolValueOf.booleanValue()) {
            zB = true;
        }
        return zB ? new wh.b("DefaultTextMask") : new wh.c("DefaultTextMask");
    }
}
