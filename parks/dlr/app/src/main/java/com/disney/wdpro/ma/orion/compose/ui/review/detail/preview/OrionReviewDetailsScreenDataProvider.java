package com.disney.wdpro.ma.orion.compose.ui.review.detail.preview;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionTwoButtonDialogModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.IconWithTextConfig;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAAction;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailEmptyStateComposableDefaults;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsDialogState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsDockedCtasModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsUiState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalData;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.preview.OrionReviewDetailsScreenDataProvider;
import com.disney.wdpro.ma.orion.compose.ui.review.model.OrionReviewDetailsItem;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/preview/OrionReviewDetailsScreenDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "getOrderDetailsFetchedState", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "getOrderDetailsFetchedStateWithWarning", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$RemoveProductDialog;", "getRemoveProductConfirmationDialogState", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$RemoveProductDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "getEmptyBasketState", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "Companion", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewDetailsScreenDataProvider implements a<OrionReviewDetailsScreenState> {
    public static final int $stable = 0;

    @NotNull
    private static final String DUPLICATED_ITEM_INFO_MESSAGE = "Guests who are purchasing Disney Genie+ for Multiple parks do not need to also purchase Disney Genie+ for a single park. Guests who have both can remove this product from their purchase.";

    @NotNull
    private static final String ORION_INFO_ICON = "\ue33a";

    @NotNull
    private static final MAAssetType.MAImageAsset violetInformationIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(ORION_INFO_ICON, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    private final ReviewDetailsUiState.EmptyBasket getEmptyBasketState() {
        return new ReviewDetailsUiState.EmptyBasket(new TextWithAccessibility("You don’t have any selections. Go make selections to continue.", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue028", 56.0f, new MAColorType.MAHexColor(ReviewDetailEmptyStateComposableDefaults.EMPTY_STATE_PEPTASIA_ASSET_HEX_COLOR_CODE)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new ReviewDetailsDockedCtasModel(new MAReviewDetailCTAModel(new TextWithAccessibility("Continue", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Add Another", (String) null, 2, (DefaultConstructorMarker) null), false, false, 8, null), new Function1() { // from class: l00.n
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getEmptyBasketState$lambda$0((MAReviewDetailCTAAction) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEmptyBasketState$lambda$0(MAReviewDetailCTAAction mAReviewDetailCTAAction) {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAAction, "it");
        return Unit.INSTANCE;
    }

    private final ReviewDetailsUiState.OrderDetailsFetched getOrderDetailsFetchedState() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        LocalDate localDateOf = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("1", "1", "", localDateOf, "$55.00", "$50.00", 5, OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, "13.0"), new TextWithAccessibility("Disney Genie+ Service", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null), new Function1() { // from class: l00.t
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$0((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.u
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$1((OrderItemDetails) obj);
            }
        }));
        LocalDate localDateOf2 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("2", "2", "", localDateOf2, "$550.00", "$500.00", 5, "MAGIC_KINGDOM", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Multiple Parks", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null), new Function1() { // from class: l00.v
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$2((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.c
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$3((OrderItemDetails) obj);
            }
        }));
        LocalDate localDateOf3 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf3, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("3", "3", "", localDateOf3, "$55.00", "$50.00", 5, "EPCOT", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Multiple Parks - Discount Price and some more text", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null), new Function1() { // from class: l00.d
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$4((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.e
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$5((OrderItemDetails) obj);
            }
        }));
        LocalDate localDateOf4 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf4, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("4", "4", "", localDateOf4, "$44.00", "$40.00", 5, "HOLLYWOOD_STUDIOS", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Multiple Parks - Discount Price and some more text", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null), new Function1() { // from class: l00.f
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$6((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.g
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$0$7((OrderItemDetails) obj);
            }
        }));
        listCreateListBuilder.add(new OrionReviewDetailsItem.SubtotalItem(new ReviewSubTotalData(new TextWithAccessibility("Prices in US Dollars (USD). Tax not included. Total calculated at checkout. Pricing reflects admission type.", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Subtotal", (String) null, 2, (DefaultConstructorMarker) null), "$690.00")));
        return new ReviewDetailsUiState.OrderDetailsFetched(CollectionsKt.build(listCreateListBuilder), new ReviewDetailsDockedCtasModel(new MAReviewDetailCTAModel(new TextWithAccessibility("Continue", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Add Another", (String) null, 2, (DefaultConstructorMarker) null), false, false, 12, null), new Function1() { // from class: l00.h
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedState$lambda$1((MAReviewDetailCTAAction) obj);
            }
        }), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$0(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$1(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$2(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$3(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$4(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$5(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$6(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$0$7(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedState$lambda$1(MAReviewDetailCTAAction mAReviewDetailCTAAction) {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAAction, "it");
        return Unit.INSTANCE;
    }

    private final ReviewDetailsUiState.OrderDetailsFetched getOrderDetailsFetchedStateWithWarning() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        LocalDate localDateOf = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        OrderItemDetails orderItemDetails = new OrderItemDetails("1", "1", "", localDateOf, "$55.00", "$50.00", 5, OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, "13.0");
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Disney Genie+ Service for Multiple Parks", (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null);
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null);
        MAAssetType.MAImageAsset mAImageAsset = violetInformationIcon;
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(orderItemDetails, textWithAccessibility, textWithAccessibility2, strJoinToString$default, textWithAccessibility3, textWithAccessibility4, new IconWithTextConfig(mAImageAsset, new TextWithAccessibility(DUPLICATED_ITEM_INFO_MESSAGE, (String) null, 2, (DefaultConstructorMarker) null))), new Function1() { // from class: l00.b
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$0((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.m
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$1((OrderItemDetails) obj);
            }
        }));
        LocalDate localDateOf2 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("2", "2", "", localDateOf2, "$550.00", "$500.00", 5, "MAGIC_KINGDOM", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Magic Kingdom", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), new IconWithTextConfig(mAImageAsset, new TextWithAccessibility(DUPLICATED_ITEM_INFO_MESSAGE, (String) null, 2, (DefaultConstructorMarker) null))), new Function1() { // from class: l00.o
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$2((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.p
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$3((OrderItemDetails) obj);
            }
        }));
        LocalDate localDateOf3 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf3, "of(...)");
        listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(new OrderItemDetails("4", "3", "", localDateOf3, "$44.00", "$40.00", 5, "EPCOT", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Animal Kingdom", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), new IconWithTextConfig(mAImageAsset, new TextWithAccessibility(DUPLICATED_ITEM_INFO_MESSAGE, (String) null, 2, (DefaultConstructorMarker) null))), new Function1() { // from class: l00.q
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$4((OrderItemDetails) obj);
            }
        }, new Function1() { // from class: l00.r
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$0$5((OrderItemDetails) obj);
            }
        }));
        return new ReviewDetailsUiState.OrderDetailsFetched(CollectionsKt.build(listCreateListBuilder), new ReviewDetailsDockedCtasModel(new MAReviewDetailCTAModel(new TextWithAccessibility("Continue", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Add Another", (String) null, 2, (DefaultConstructorMarker) null), false, false, 12, null), new Function1() { // from class: l00.s
            public final Object invoke(Object obj) {
                return OrionReviewDetailsScreenDataProvider.getOrderDetailsFetchedStateWithWarning$lambda$1((MAReviewDetailCTAAction) obj);
            }
        }), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$0(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$1(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$2(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$3(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$4(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$0$5(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOrderDetailsFetchedStateWithWarning$lambda$1(MAReviewDetailCTAAction mAReviewDetailCTAAction) {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAAction, "it");
        return Unit.INSTANCE;
    }

    private final ReviewDetailsDialogState.RemoveProductDialog getRemoveProductConfirmationDialogState() {
        return new ReviewDetailsDialogState.RemoveProductDialog(new OrionTwoButtonDialogModel(new TextWithAccessibility("Are You Sure?", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Are you sure you want to remove this selection?", (String) null, 2, (DefaultConstructorMarker) null), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(new TextWithAccessibility("Keep", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: l00.i
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: l00.j
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        })), new Function0() { // from class: l00.k
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: l00.l
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionReviewDetailsScreenState> getValues() {
        ReviewDetailsUiState.OrderDetailsFetched orderDetailsFetchedState = getOrderDetailsFetchedState();
        ReviewDetailsDialogState.NoDialog noDialog = ReviewDetailsDialogState.NoDialog.INSTANCE;
        return SequencesKt.sequenceOf(new OrionReviewDetailsScreenState[]{new OrionReviewDetailsScreenState(orderDetailsFetchedState, noDialog), new OrionReviewDetailsScreenState(getOrderDetailsFetchedStateWithWarning(), noDialog), new OrionReviewDetailsScreenState(getOrderDetailsFetchedState(), getRemoveProductConfirmationDialogState()), new OrionReviewDetailsScreenState(getEmptyBasketState(), noDialog)});
    }
}
