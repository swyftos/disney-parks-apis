package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class e6 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        Boolean boolValueOf;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        yh yhVarA = this.l.a();
        boolean zB = false;
        if (yhVarA == null || (maskingRulesTextMasking = yhVarA.a) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf((maskingRulesTextMasking.getMaskAllText() || maskingRulesTextMasking.getMaskOnly() == null) ? false : true);
        }
        if (boolValueOf == null) {
            zB = this.l.a.b(dj.c.SESSION_REPLAY_DEFAULT_MASKING, true);
        } else if (!boolValueOf.booleanValue()) {
            zB = true;
        }
        return zB ? new wh.b("DefaultTextMask") : new wh.c("DefaultTextMask");
    }
}
