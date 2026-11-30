package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B'\u0012\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016R&\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformerFunction;", "Ljava/util/function/Function;", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "transformerMap", "", "Ljava/lang/Class;", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer;", "<init>", "(Ljava/util/Map;)V", "apply", "input", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryItemTransformerFunction implements Function<ItineraryItem, UIRecommenderItem> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<?>, ItineraryItemTransformer<?, ?>> transformerMap;

    /* JADX WARN: Multi-variable type inference failed */
    public ItineraryItemTransformerFunction(@NotNull Map<Class<?>, ? extends ItineraryItemTransformer<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "transformerMap");
        this.transformerMap = map;
    }

    @Override // java.util.function.Function
    @Nullable
    public UIRecommenderItem apply(@Nullable ItineraryItem input) {
        Map<Class<?>, ItineraryItemTransformer<?, ?>> map = this.transformerMap;
        Intrinsics.checkNotNull(input);
        ItineraryItemTransformer<?, ?> itineraryItemTransformer = map.get(input.getClass());
        if (itineraryItemTransformer == null) {
            return null;
        }
        return ItineraryItemTransformer.transform$default(itineraryItemTransformer, input, false, false, null, 14, null);
    }
}
