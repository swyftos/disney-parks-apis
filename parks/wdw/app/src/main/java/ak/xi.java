package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class xi extends Lambda implements Function1<JsonConfig.MaskingRulesTextMasking, List<? extends String>> {
    public static final xi l = new xi();

    public xi() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking = (JsonConfig.MaskingRulesTextMasking) obj;
        Intrinsics.checkNotNullParameter(maskingRulesTextMasking, "it");
        return maskingRulesTextMasking.b();
    }
}
