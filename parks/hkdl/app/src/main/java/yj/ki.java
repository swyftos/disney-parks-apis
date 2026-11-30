package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ki extends Lambda implements Function1<JsonConfig.MaskingRulesTextMasking, Boolean> {
    public static final ki a = new ki();

    public ki() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking = (JsonConfig.MaskingRulesTextMasking) obj;
        Intrinsics.checkNotNullParameter(maskingRulesTextMasking, "it");
        return Boolean.valueOf(maskingRulesTextMasking.getIsEnabled());
    }
}
