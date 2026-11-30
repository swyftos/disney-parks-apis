package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m8 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(ah ahVar) {
        super(0);
        this.a = ahVar;
    }

    public final Object invoke() {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        JsonConfig.MaskingRulesTextMaskingMaskOnly maskOnly;
        yh yhVarB = this.a.b();
        return (yhVarB == null || (maskingRulesTextMasking = yhVarB.a) == null || (!maskingRulesTextMasking.getMaskAllText() && ((maskOnly = maskingRulesTextMasking.getMaskOnly()) == null || !maskOnly.getMaskInputFields()))) ? wh.a.a : new wh.b("EditableTextRemote");
    }
}
