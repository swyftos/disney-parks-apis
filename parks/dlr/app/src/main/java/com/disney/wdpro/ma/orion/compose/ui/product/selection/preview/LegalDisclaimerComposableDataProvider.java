package com.disney.wdpro.ma.orion.compose.ui.product.selection.preview;

import com.disney.wdpro.ma.orion.compose.ui.product.selection.LegalDisclaimerComposableData;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/product/selection/preview/LegalDisclaimerComposableDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LegalDisclaimerComposableDataProvider implements a<LegalDisclaimerComposableData> {
    public static final int $stable = 0;

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<LegalDisclaimerComposableData> getValues() {
        return SequencesKt.sequenceOf(LegalDisclaimerComposableDataProviderKt.getData());
    }
}
