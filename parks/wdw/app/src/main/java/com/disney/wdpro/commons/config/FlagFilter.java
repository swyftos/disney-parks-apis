package com.disney.wdpro.commons.config;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/config/FlagFilter;", "", "Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;", "featureFlagEvaluator", "<init>", "(Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;)V", "Llo/a;", "T", "", HybridUtilities.PARAM_KEY_ITEMS, "Lkotlin/Function1;", "", "itemDescriptor", "filter", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlagFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlagFilter.kt\ncom/disney/wdpro/commons/config/FlagFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n774#2:60\n865#2,2:61\n*S KotlinDebug\n*F\n+ 1 FlagFilter.kt\ncom/disney/wdpro/commons/config/FlagFilter\n*L\n41#1:60\n41#1:61,2\n*E\n"})
public final class FlagFilter {

    @NotNull
    private final FeatureFlagEvaluator featureFlagEvaluator;

    @Inject
    public FlagFilter(@NotNull FeatureFlagEvaluator featureFlagEvaluator) {
        Intrinsics.checkNotNullParameter(featureFlagEvaluator, "featureFlagEvaluator");
        this.featureFlagEvaluator = featureFlagEvaluator;
    }

    public static /* synthetic */ List filter$default(FlagFilter flagFilter, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.disney.wdpro.commons.config.b
                public final Object invoke(Object obj2) {
                    return FlagFilter.filter$lambda$0((lo.a) obj2);
                }
            };
        }
        return flagFilter.filter(list, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String filter$lambda$0(lo.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return "Item";
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @NotNull
    public final <T extends lo.a> List<T> filter(@NotNull List<? extends T> items, @NotNull Function1<? super T, String> itemDescriptor) {
        Intrinsics.checkNotNullParameter(items, HybridUtilities.PARAM_KEY_ITEMS);
        Intrinsics.checkNotNullParameter(itemDescriptor, "itemDescriptor");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            lo.a aVar = (lo.a) obj;
            String flag = aVar.getFlag();
            boolean zEvaluate = false;
            boolean z = flag == null || StringsKt.isBlank(flag);
            String inverseFlag = aVar.getInverseFlag();
            boolean z2 = inverseFlag == null || StringsKt.isBlank(inverseFlag);
            if (!z && !z2) {
                boolean zEvaluate2 = this.featureFlagEvaluator.evaluate(aVar.getFlag(), false);
                boolean zEvaluate3 = this.featureFlagEvaluator.evaluate(aVar.getInverseFlag(), true);
                if (zEvaluate2 && zEvaluate3) {
                    zEvaluate = true;
                }
            } else if (!z) {
                zEvaluate = this.featureFlagEvaluator.evaluate(aVar.getFlag(), false);
            } else if (z2) {
                zEvaluate = true;
            } else {
                zEvaluate = this.featureFlagEvaluator.evaluate(aVar.getInverseFlag(), true);
            }
            if (zEvaluate) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
