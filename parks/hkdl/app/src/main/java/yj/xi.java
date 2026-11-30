package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class xi extends Lambda implements Function1<JsonConfig.MaskingRulesTextMasking, List<? extends String>> {
    public static final xi a = new xi();

    public xi() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking = (JsonConfig.MaskingRulesTextMasking) obj;
        Intrinsics.checkNotNullParameter(maskingRulesTextMasking, "it");
        return maskingRulesTextMasking.b();
    }
}
