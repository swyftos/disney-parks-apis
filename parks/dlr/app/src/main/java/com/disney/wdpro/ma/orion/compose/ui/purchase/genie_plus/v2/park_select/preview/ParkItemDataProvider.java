package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.preview;

import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.preview.ParkItemDataProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005R.\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkItemDataProvider;", "Lw3/a;", "Lkotlin/Pair;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "Companion", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkItemDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkItemDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkItemDataProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class ParkItemDataProvider implements a<Pair<? extends ParkSelectItem, ? extends ParkSelectItem>> {

    @NotNull
    private final Sequence<Pair<ParkSelectItem, ParkSelectItem>> values;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final List<String> MOCK_PARK_NAMES = CollectionsKt.listOf(new String[]{"Multiple Parks", "Magic Kingdom", "Epcot", "Disney's Hollywood Studios 111 222 333 444", "Disney's Animal Kingdom 111 222"});

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkItemDataProvider$Companion;", "", "<init>", "()V", "MOCK_PARK_NAMES", "", "", "getMultipleParksItem", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "isAvailable", "", "getParkItem", "index", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nParkItemDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkItemDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/preview/ParkItemDataProvider$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getMultipleParksItem$lambda$5() {
            System.out.println((Object) "getMultipleParksItem - parkSelectedListener");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getMultipleParksItem$lambda$6() {
            System.out.println((Object) "getMultipleParksItem - linkPressedListener");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getParkItem$lambda$4() {
            System.out.println((Object) "getParkItem - parkSelectedListener");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getParkItem$lambda$5() {
            System.out.println((Object) "getParkItem - linkPressedListener");
            return Unit.INSTANCE;
        }

        @NotNull
        public final ParkSelectItem getMultipleParksItem(boolean isAvailable) {
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText = companion.toAccessibilityText("Multiple Parks", "Multiple Parks");
            return isAvailable ? new ParkSelectItem.AvailablePark(mAImageAsset, accessibilityText, companion.toAccessibilityText("Good for all four parks!", "Good for all four parks!"), companion.toAccessibilityText("See Experiences", "See Experiences"), companion.toAccessibilityText("$25", "$25"), companion.toAccessibilityText("Per Guest", "Per Guest"), new Function0() { // from class: h00.g
                public final Object invoke() {
                    return ParkItemDataProvider.Companion.getMultipleParksItem$lambda$5();
                }
            }, new Function0() { // from class: h00.h
                public final Object invoke() {
                    return ParkItemDataProvider.Companion.getMultipleParksItem$lambda$6();
                }
            }) : new ParkSelectItem.UnavailablePark(mAImageAsset, accessibilityText);
        }

        @NotNull
        public final ParkSelectItem getParkItem(int index, boolean isAvailable) {
            String str = (String) ParkItemDataProvider.MOCK_PARK_NAMES.get(index % ParkItemDataProvider.MOCK_PARK_NAMES.size());
            TextWithAccessibility accessibilityText = Intrinsics.areEqual(str, "Multiple Parks") ? TextWithAccessibility.Companion.toAccessibilityText("Good for all four parks!", "Good for all four parks!") : null;
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(str, str);
            return isAvailable ? new ParkSelectItem.AvailablePark(mAImageAsset, accessibilityText2, accessibilityText, companion.toAccessibilityText("See Experiences", "See Experiences"), companion.toAccessibilityText("$25", "$25"), companion.toAccessibilityText("Per Guest", "Per Guest"), new Function0() { // from class: h00.e
                public final Object invoke() {
                    return ParkItemDataProvider.Companion.getParkItem$lambda$4();
                }
            }, new Function0() { // from class: h00.f
                public final Object invoke() {
                    return ParkItemDataProvider.Companion.getParkItem$lambda$5();
                }
            }) : new ParkSelectItem.UnavailablePark(mAImageAsset, accessibilityText2);
        }

        private Companion() {
        }
    }

    public ParkItemDataProvider() {
        Companion companion = INSTANCE;
        Pair pair = TuplesKt.to(companion.getParkItem(0, true), (Object) null);
        ParkSelectItem parkItem = companion.getParkItem(1, true);
        Pair pair2 = TuplesKt.to(parkItem, parkItem);
        Pair pair3 = TuplesKt.to(companion.getParkItem(2, false), (Object) null);
        ParkSelectItem parkItem2 = companion.getParkItem(3, false);
        Pair pair4 = TuplesKt.to(parkItem2, parkItem2);
        Pair pair5 = TuplesKt.to(companion.getMultipleParksItem(true), (Object) null);
        ParkSelectItem multipleParksItem = companion.getMultipleParksItem(true);
        Pair pair6 = TuplesKt.to(multipleParksItem, multipleParksItem);
        Pair pair7 = TuplesKt.to(companion.getMultipleParksItem(false), (Object) null);
        ParkSelectItem multipleParksItem2 = companion.getMultipleParksItem(false);
        this.values = SequencesKt.sequenceOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(multipleParksItem2, multipleParksItem2)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<Pair<ParkSelectItem, ParkSelectItem>> getValues() {
        return this.values;
    }
}
