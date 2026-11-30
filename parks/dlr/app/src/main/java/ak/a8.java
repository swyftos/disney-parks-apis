package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class a8 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        yh yhVarA = this.l.a();
        return (yhVarA == null || (maskingRulesTextMasking = yhVarA.a) == null || !maskingRulesTextMasking.getMaskAllText()) ? wh.a.a : new wh.b("AllTextRemote");
    }
}
