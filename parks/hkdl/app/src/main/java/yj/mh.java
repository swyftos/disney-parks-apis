package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class mh extends Lambda implements Function1<JsonConfig.MaskingRulesImageMasking, List<? extends String>> {
    public static final mh a = new mh();

    public mh() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonConfig.MaskingRulesImageMasking maskingRulesImageMasking = (JsonConfig.MaskingRulesImageMasking) obj;
        Intrinsics.checkNotNullParameter(maskingRulesImageMasking, "it");
        return maskingRulesImageMasking.b();
    }
}
