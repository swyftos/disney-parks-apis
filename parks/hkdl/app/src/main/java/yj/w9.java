package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w9 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah a;
    public final /* synthetic */ wi.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(ah ahVar, wi.c cVar) {
        super(0);
        this.a = ahVar;
        this.b = cVar;
    }

    public final Object invoke() {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        JsonConfig.MaskingRulesTextMaskingMaskOnly maskOnly;
        List<JsonConfig.MaskingRulesTextMaskedPatterns> listC;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking2;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking3;
        ah ahVar = this.a;
        String strValueOf = String.valueOf(this.b.getText());
        ahVar.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "text");
        yh yhVarB = ahVar.b();
        if (yhVarB == null || (maskingRulesTextMasking3 = yhVarB.a) == null || !maskingRulesTextMasking3.getMaskAllText()) {
            if (yhVarB != null && (maskingRulesTextMasking2 = yhVarB.a) != null && !maskingRulesTextMasking2.getMaskAllText() && yhVarB.a.getMaskOnly() == null) {
                ti.c.a.c(ub.a, "Text masking rule with maskAllText set to false is missing the maskOnly field", null, 2, null);
            }
            if (yhVarB != null && (maskingRulesTextMasking = yhVarB.a) != null && (maskOnly = maskingRulesTextMasking.getMaskOnly()) != null && (listC = maskOnly.c()) != null && !listC.isEmpty()) {
                for (JsonConfig.MaskingRulesTextMaskedPatterns maskingRulesTextMaskedPatterns : listC) {
                    Regex regexA = yhVarB.a(maskingRulesTextMaskedPatterns.getFastLookupRegex());
                    Regex regexA2 = yhVarB.a(maskingRulesTextMaskedPatterns.getRegex());
                    if (regexA == null || regexA.containsMatchIn(strValueOf)) {
                        if (regexA2 == null || !regexA2.containsMatchIn(strValueOf)) {
                        }
                    }
                }
            }
            return wh.a.a;
        }
        return new wh.b("TextRemote");
    }
}
