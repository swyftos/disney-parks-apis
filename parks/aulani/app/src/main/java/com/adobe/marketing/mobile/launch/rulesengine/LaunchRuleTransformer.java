package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.util.UrlEncoder;
import com.adobe.marketing.mobile.rulesengine.Transformer;
import com.adobe.marketing.mobile.rulesengine.TransformerBlock;
import com.adobe.marketing.mobile.rulesengine.Transforming;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LaunchRuleTransformer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRuleTransformer;", "", "()V", "addConsequenceTransform", "", "transformer", "Lcom/adobe/marketing/mobile/rulesengine/Transformer;", "addTypeTransform", "createTransforming", "Lcom/adobe/marketing/mobile/rulesengine/Transforming;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LaunchRuleTransformer {
    public static final LaunchRuleTransformer INSTANCE = new LaunchRuleTransformer();

    private LaunchRuleTransformer() {
    }

    public final Transforming createTransforming() {
        Transformer transformer = new Transformer();
        addConsequenceTransform(transformer);
        addTypeTransform(transformer);
        return transformer;
    }

    private final void addConsequenceTransform(Transformer transformer) {
        transformer.register(LaunchRulesEngineConstants.Transform.URL_ENCODING_FUNCTION, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addConsequenceTransform$lambda$0(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addConsequenceTransform$lambda$0(Object obj) {
        return obj instanceof String ? UrlEncoder.urlEncode((String) obj) : obj;
    }

    private final void addTypeTransform(Transformer transformer) {
        transformer.register(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_INT, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$1(obj);
            }
        });
        transformer.register(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$2(obj);
            }
        });
        transformer.register(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_DOUBLE, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$3(obj);
            }
        });
        transformer.register(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_BOOL, new TransformerBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRuleTransformer$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.rulesengine.TransformerBlock
            public final Object transform(Object obj) {
                return LaunchRuleTransformer.addTypeTransform$lambda$4(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$1(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "value");
            Integer intOrNull = StringsKt.toIntOrNull((String) obj);
            return intOrNull == null ? obj : intOrNull;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "value");
        return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$2(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$3(Object obj) {
        if (obj instanceof String) {
            Intrinsics.checkNotNullExpressionValue(obj, "value");
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) obj);
            return doubleOrNull == null ? obj : doubleOrNull;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "value");
        return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addTypeTransform$lambda$4(Object obj) {
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        if (!(obj instanceof Number)) {
            return obj;
        }
        Number number = (Number) obj;
        return Boolean.valueOf(number.longValue() == 1 && number.doubleValue() == 1.0d);
    }
}
