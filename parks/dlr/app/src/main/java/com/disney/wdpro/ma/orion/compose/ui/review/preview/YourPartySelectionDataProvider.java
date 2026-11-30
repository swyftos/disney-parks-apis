package com.disney.wdpro.ma.orion.compose.ui.review.preview;

import com.disney.wdpro.ma.orion.compose.ui.review.YourPartySelectionData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/YourPartySelectionDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class YourPartySelectionDataProvider implements w3.a<YourPartySelectionData> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<YourPartySelectionData> values = SequencesKt.sequenceOf(new YourPartySelectionData(new TextWithAccessibility("Your Party (3)", "Your Party (3)"), new TextWithAccessibility("Edit", "Edit"), YourPartySelectionDataProviderKt.getPartyGuestModel(), null, false, new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.preview.a
        public final Object invoke() {
            return YourPartySelectionDataProvider.values$lambda$0();
        }
    }, new TextWithAccessibility("Ineligible Guests", (String) null, 2, (DefaultConstructorMarker) null), YourPartySelectionDataProviderKt.getPartyGuestModel(), 8, null));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit values$lambda$0() {
        System.out.println((Object) "Clicked on Change Party");
        return Unit.INSTANCE;
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<YourPartySelectionData> getValues() {
        return this.values;
    }
}
