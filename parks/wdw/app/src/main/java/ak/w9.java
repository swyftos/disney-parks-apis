package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes13.dex */
public final class w9 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah l;
    public final /* synthetic */ yi.c p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(ah ahVar, yi.c cVar) {
        super(0);
        this.l = ahVar;
        this.p = cVar;
    }

    public final Object invoke() {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking;
        JsonConfig.MaskingRulesTextMaskingMaskOnly maskOnly;
        List<JsonConfig.MaskingRulesTextMaskedPatterns> listC;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking2;
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking3;
        ah ahVar = this.l;
        String strValueOf = String.valueOf(this.p.getText());
        ahVar.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "text");
        yh yhVarA = ahVar.a();
        if (yhVarA == null || (maskingRulesTextMasking3 = yhVarA.a) == null || !maskingRulesTextMasking3.getMaskAllText()) {
            if (yhVarA != null && (maskingRulesTextMasking2 = yhVarA.a) != null && !maskingRulesTextMasking2.getMaskAllText() && yhVarA.a.getMaskOnly() == null) {
                vi.c.a.c(ub.a, "Text masking rule with maskAllText set to false is missing the maskOnly field", null, 2, null);
            }
            if (yhVarA != null && (maskingRulesTextMasking = yhVarA.a) != null && (maskOnly = maskingRulesTextMasking.getMaskOnly()) != null && (listC = maskOnly.c()) != null && !listC.isEmpty()) {
                for (JsonConfig.MaskingRulesTextMaskedPatterns maskingRulesTextMaskedPatterns : listC) {
                    Regex regexA = yhVarA.a(maskingRulesTextMaskedPatterns.getFastLookupRegex());
                    Regex regexA2 = yhVarA.a(maskingRulesTextMaskedPatterns.getRegex());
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
