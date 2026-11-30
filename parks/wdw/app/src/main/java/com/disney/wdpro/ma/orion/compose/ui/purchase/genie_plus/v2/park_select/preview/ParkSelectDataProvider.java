package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.preview;

import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParkSelectContinueCTAComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.UiState;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkSelectDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "getAllAvailableConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "getMixedAvailabilityConfig", "getAllUnavailableConfig", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "getTopHeader", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;", "getUnavailableHeaderItem", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$Header;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$LegalDisclaimer;", "getLegalDisclaimerItem", "()Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$LegalDisclaimer;", "", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "items", "addDividers", "(Ljava/util/List;)Ljava/util/List;", "", AnnotatedPrivateKey.LABEL, "getDateLabelHeader", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$TopHeader;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "continueCTAConfig", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "Companion", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkSelectDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkSelectDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkSelectDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1563#2:113\n1634#2,3:114\n1563#2:117\n1634#2,3:118\n1563#2:121\n1634#2,3:122\n1563#2:125\n1634#2,3:126\n1878#2,3:129\n*S KotlinDebug\n*F\n+ 1 ParkSelectDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkSelectDataProvider\n*L\n31#1:113\n31#1:114,3\n49#1:117\n49#1:118,3\n51#1:121\n51#1:122,3\n70#1:125\n70#1:126,3\n93#1:129,3\n*E\n"})
public final class ParkSelectDataProvider implements a<UiState> {

    @NotNull
    private static final String LEGAL_DISCLAIMER = "Legal copy FPO: Attractions, experience and arrival windows included with this service are limited in availability, may vary by date, are subject to change, and may not be available at all on the date of visit or at the time you make a selection. Lorem ipsum dolor sit amet, consectetur adipiscing elit. Mauris ac enim ex. Class aptent taciti sociosqu ad litora torquent per conubia nostra, per inceptos himenaeos. Morbi augue est, consequat in tortor sit amet, egestas finibus nibh. Fusce viverra elit sit amet justo tempus ultrices.";

    @NotNull
    private final ParkSelectContinueCTAComposableConfig continueCTAConfig = new ParkSelectContinueCTAComposableConfig(new TextWithAccessibility("Continue", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: v00.i
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    });

    @NotNull
    private final Sequence<UiState> values = SequencesKt.sequenceOf(new UiState.ParksWithCtaState[]{getAllAvailableConfig(), getMixedAvailabilityConfig(), getAllUnavailableConfig()});
    public static final int $stable = 8;

    private final List<ParkSelectItem> addDividers(List<? extends ParkSelectItem> items) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ParkSelectItem parkSelectItem = (ParkSelectItem) obj;
            listCreateListBuilder.add(parkSelectItem);
            if ((parkSelectItem instanceof ParkSelectItem.AvailablePark) && i < CollectionsKt.getLastIndex(items) && (items.get(i2) instanceof ParkSelectItem.AvailablePark)) {
                listCreateListBuilder.add(ParkSelectItem.Divider.INSTANCE);
            }
            i = i2;
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    private final UiState.ParksWithCtaState getAllAvailableConfig() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(getDateLabelHeader("22 November"));
        listCreateListBuilder.add(ParkSelectItem.Divider.INSTANCE);
        listCreateListBuilder.add(getTopHeader());
        listCreateListBuilder.add(ParkItemDataProvider.INSTANCE.getMultipleParksItem(true));
        IntRange intRange = new IntRange(1, 10);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(ParkItemDataProvider.INSTANCE.getParkItem(it.nextInt(), true));
        }
        listCreateListBuilder.addAll(arrayList);
        listCreateListBuilder.add(getLegalDisclaimerItem());
        return new UiState.ParksWithCtaState(TextWithAccessibility.Companion.toAccessibilityText("Screen Title", "ScreenTitle"), addDividers(CollectionsKt.build(listCreateListBuilder)), null, this.continueCTAConfig);
    }

    private final UiState.ParksWithCtaState getAllUnavailableConfig() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(getDateLabelHeader("Tomorrow, 16 December"));
        listCreateListBuilder.add(ParkSelectItem.Divider.INSTANCE);
        listCreateListBuilder.add(getTopHeader());
        listCreateListBuilder.add(getUnavailableHeaderItem());
        listCreateListBuilder.add(ParkItemDataProvider.INSTANCE.getMultipleParksItem(false));
        IntRange intRange = new IntRange(1, 10);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(ParkItemDataProvider.INSTANCE.getParkItem(it.nextInt(), false));
        }
        listCreateListBuilder.addAll(arrayList);
        listCreateListBuilder.add(getLegalDisclaimerItem());
        return new UiState.ParksWithCtaState(TextWithAccessibility.Companion.toAccessibilityText("Screen Title", "ScreenTitle"), addDividers(CollectionsKt.build(listCreateListBuilder)), null, this.continueCTAConfig);
    }

    private final ParkSelectItem.TopHeader getDateLabelHeader(String label) {
        return new ParkSelectItem.TopHeader(new TextWithAccessibility(label, label), null, null, 6, null);
    }

    private final ParkSelectItem.LegalDisclaimer getLegalDisclaimerItem() {
        return new ParkSelectItem.LegalDisclaimer(new TextWithAccessibility(LEGAL_DISCLAIMER, (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final UiState.ParksWithCtaState getMixedAvailabilityConfig() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(getDateLabelHeader("Today, 15 December"));
        listCreateListBuilder.add(ParkSelectItem.Divider.INSTANCE);
        listCreateListBuilder.add(getTopHeader());
        listCreateListBuilder.add(ParkItemDataProvider.INSTANCE.getMultipleParksItem(true));
        IntRange intRange = new IntRange(1, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(ParkItemDataProvider.INSTANCE.getParkItem(it.nextInt(), true));
        }
        listCreateListBuilder.addAll(arrayList);
        listCreateListBuilder.add(getUnavailableHeaderItem());
        IntRange intRange2 = new IntRange(4, 6);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
        IntIterator it2 = intRange2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(ParkItemDataProvider.INSTANCE.getParkItem(it2.nextInt(), false));
        }
        listCreateListBuilder.addAll(arrayList2);
        listCreateListBuilder.add(getLegalDisclaimerItem());
        return new UiState.ParksWithCtaState(TextWithAccessibility.Companion.toAccessibilityText("Screen Title", "ScreenTitle"), addDividers(CollectionsKt.build(listCreateListBuilder)), null, this.continueCTAConfig);
    }

    private final ParkSelectItem.TopHeader getTopHeader() {
        return new ParkSelectItem.TopHeader(TextWithAccessibility.Companion.toAccessibilityText("Select a Park:", "Select a Park:"), null, null, 6, null);
    }

    private final ParkSelectItem.Header getUnavailableHeaderItem() {
        return new ParkSelectItem.Header(TextWithAccessibility.Companion.toAccessibilityText("Currently Unavailable", "Currently Unavailable"));
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<UiState> getValues() {
        return this.values;
    }
}
