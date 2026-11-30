package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.IconWithTextConfig;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAAction;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemRemovalErrorModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsDockedCtasModel;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsUiState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalData;
import com.disney.wdpro.ma.orion.compose.ui.review.model.OrionReviewDetailsItem;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\t\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "peptasiaAssetHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderDetailsFetchSuccessful;", "screenState", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "getOrderItemsAvailableUiState", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderDetailsFetchSuccessful;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "content", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "", "ctaActionHandler", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "getBasketEmptyUiState", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "ReviewDetailsScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewDetailsV2ViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewDetailsV2ViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,221:1\n1563#2:222\n1634#2,2:223\n1617#2,9:225\n1869#2:234\n1870#2:236\n1626#2:237\n1761#2,3:239\n1636#2:242\n1#3:235\n113#4:238\n113#4:243\n113#4:244\n113#4:245\n*S KotlinDebug\n*F\n+ 1 OrionReviewDetailsV2ViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory\n*L\n127#1:222\n127#1:223,2\n136#1:225,9\n136#1:234\n136#1:236\n136#1:237\n162#1:239,3\n127#1:242\n136#1:235\n161#1:238\n168#1:243\n169#1:244\n170#1:245\n*E\n"})
public final class OrionReviewDetailsV2ViewItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final CustomAssetColorHelper peptasiaAssetHelper;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", "", "<init>", "()V", "OrderDetailsFetchSuccessful", "OrderItemRemovalFailed", "LastOrderItemRemoved", "SelectionExpired", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$LastOrderItemRemoved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderDetailsFetchSuccessful;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderItemRemovalFailed;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$SelectionExpired;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReviewDetailsScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$LastOrderItemRemoved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "ctaActionHandler", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function1;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getCtaActionHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LastOrderItemRemoved extends ReviewDetailsScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function1<MAReviewDetailCTAAction, Unit> ctaActionHandler;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LastOrderItemRemoved(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function1, "ctaActionHandler");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.ctaActionHandler = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LastOrderItemRemoved copy$default(LastOrderItemRemoved lastOrderItemRemoved, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = lastOrderItemRemoved.screenContent;
                }
                if ((i & 2) != 0) {
                    function1 = lastOrderItemRemoved.ctaActionHandler;
                }
                return lastOrderItemRemoved.copy(orionGenieReviewDetailsV2ScreenContent, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> component2() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final LastOrderItemRemoved copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> ctaActionHandler) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(ctaActionHandler, "ctaActionHandler");
                return new LastOrderItemRemoved(screenContent, ctaActionHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LastOrderItemRemoved)) {
                    return false;
                }
                LastOrderItemRemoved lastOrderItemRemoved = (LastOrderItemRemoved) other;
                return Intrinsics.areEqual(this.screenContent, lastOrderItemRemoved.screenContent) && Intrinsics.areEqual(this.ctaActionHandler, lastOrderItemRemoved.ctaActionHandler);
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> getCtaActionHandler() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.ctaActionHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "LastOrderItemRemoved(screenContent=" + this.screenContent + ", ctaActionHandler=" + this.ctaActionHandler + ")";
            }
        }

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J_\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderDetailsFetchSuccessful;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", OrionDeepLinkConstants.TRIPS_DETAILS, "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "importantDetailsClickHandler", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "", "removeClickHandler", "ctaActionHandler", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function1;", "getRemoveClickHandler", "getCtaActionHandler", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderDetailsFetchSuccessful extends ReviewDetailsScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function1<MAReviewDetailCTAAction, Unit> ctaActionHandler;

            @NotNull
            private final OrionGeniePlusOrderDetails details;

            @NotNull
            private final Function1<OrderItemDetails, Unit> importantDetailsClickHandler;

            @NotNull
            private final Function1<OrderItemDetails, Unit> removeClickHandler;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrderDetailsFetchSuccessful(@NotNull OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, @NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function1<? super OrderItemDetails, Unit> function1, @NotNull Function1<? super OrderItemDetails, Unit> function2, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> function3) {
                super(null);
                Intrinsics.checkNotNullParameter(orionGeniePlusOrderDetails, OrionDeepLinkConstants.TRIPS_DETAILS);
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function1, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(function2, "removeClickHandler");
                Intrinsics.checkNotNullParameter(function3, "ctaActionHandler");
                this.details = orionGeniePlusOrderDetails;
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.importantDetailsClickHandler = function1;
                this.removeClickHandler = function2;
                this.ctaActionHandler = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrderDetailsFetchSuccessful copy$default(OrderDetailsFetchSuccessful orderDetailsFetchSuccessful, OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function1 function1, Function1 function2, Function1 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGeniePlusOrderDetails = orderDetailsFetchSuccessful.details;
                }
                if ((i & 2) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = orderDetailsFetchSuccessful.screenContent;
                }
                if ((i & 4) != 0) {
                    function1 = orderDetailsFetchSuccessful.importantDetailsClickHandler;
                }
                if ((i & 8) != 0) {
                    function2 = orderDetailsFetchSuccessful.removeClickHandler;
                }
                if ((i & 16) != 0) {
                    function3 = orderDetailsFetchSuccessful.ctaActionHandler;
                }
                Function1 function4 = function3;
                Function1 function5 = function1;
                return orderDetailsFetchSuccessful.copy(orionGeniePlusOrderDetails, orionGenieReviewDetailsV2ScreenContent, function5, function2, function4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGeniePlusOrderDetails getDetails() {
                return this.details;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<OrderItemDetails, Unit> component3() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final Function1<OrderItemDetails, Unit> component4() {
                return this.removeClickHandler;
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> component5() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final OrderDetailsFetchSuccessful copy(@NotNull OrionGeniePlusOrderDetails details, @NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function1<? super OrderItemDetails, Unit> importantDetailsClickHandler, @NotNull Function1<? super OrderItemDetails, Unit> removeClickHandler, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> ctaActionHandler) {
                Intrinsics.checkNotNullParameter(details, OrionDeepLinkConstants.TRIPS_DETAILS);
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(removeClickHandler, "removeClickHandler");
                Intrinsics.checkNotNullParameter(ctaActionHandler, "ctaActionHandler");
                return new OrderDetailsFetchSuccessful(details, screenContent, importantDetailsClickHandler, removeClickHandler, ctaActionHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderDetailsFetchSuccessful)) {
                    return false;
                }
                OrderDetailsFetchSuccessful orderDetailsFetchSuccessful = (OrderDetailsFetchSuccessful) other;
                return Intrinsics.areEqual(this.details, orderDetailsFetchSuccessful.details) && Intrinsics.areEqual(this.screenContent, orderDetailsFetchSuccessful.screenContent) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderDetailsFetchSuccessful.importantDetailsClickHandler) && Intrinsics.areEqual(this.removeClickHandler, orderDetailsFetchSuccessful.removeClickHandler) && Intrinsics.areEqual(this.ctaActionHandler, orderDetailsFetchSuccessful.ctaActionHandler);
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> getCtaActionHandler() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final OrionGeniePlusOrderDetails getDetails() {
                return this.details;
            }

            @NotNull
            public final Function1<OrderItemDetails, Unit> getImportantDetailsClickHandler() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final Function1<OrderItemDetails, Unit> getRemoveClickHandler() {
                return this.removeClickHandler;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((this.details.hashCode() * 31) + this.screenContent.hashCode()) * 31) + this.importantDetailsClickHandler.hashCode()) * 31) + this.removeClickHandler.hashCode()) * 31) + this.ctaActionHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrderDetailsFetchSuccessful(details=" + this.details + ", screenContent=" + this.screenContent + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", removeClickHandler=" + this.removeClickHandler + ", ctaActionHandler=" + this.ctaActionHandler + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$OrderItemRemovalFailed;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "reloadCtaListener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getReloadCtaListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderItemRemovalFailed extends ReviewDetailsScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> reloadCtaListener;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrderItemRemovalFailed(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "reloadCtaListener");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.reloadCtaListener = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrderItemRemovalFailed copy$default(OrderItemRemovalFailed orderItemRemovalFailed, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = orderItemRemovalFailed.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = orderItemRemovalFailed.reloadCtaListener;
                }
                return orderItemRemovalFailed.copy(orionGenieReviewDetailsV2ScreenContent, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.reloadCtaListener;
            }

            @NotNull
            public final OrderItemRemovalFailed copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function0<Unit> reloadCtaListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(reloadCtaListener, "reloadCtaListener");
                return new OrderItemRemovalFailed(screenContent, reloadCtaListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderItemRemovalFailed)) {
                    return false;
                }
                OrderItemRemovalFailed orderItemRemovalFailed = (OrderItemRemovalFailed) other;
                return Intrinsics.areEqual(this.screenContent, orderItemRemovalFailed.screenContent) && Intrinsics.areEqual(this.reloadCtaListener, orderItemRemovalFailed.reloadCtaListener);
            }

            @NotNull
            public final Function0<Unit> getReloadCtaListener() {
                return this.reloadCtaListener;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.reloadCtaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrderItemRemovalFailed(screenContent=" + this.screenContent + ", reloadCtaListener=" + this.reloadCtaListener + ")";
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState$SelectionExpired;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2ViewItemsFactory$ReviewDetailsScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "ctaActionHandler", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function1;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getCtaActionHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectionExpired extends ReviewDetailsScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function1<MAReviewDetailCTAAction, Unit> ctaActionHandler;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectionExpired(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function1, "ctaActionHandler");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.ctaActionHandler = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectionExpired copy$default(SelectionExpired selectionExpired, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = selectionExpired.screenContent;
                }
                if ((i & 2) != 0) {
                    function1 = selectionExpired.ctaActionHandler;
                }
                return selectionExpired.copy(orionGenieReviewDetailsV2ScreenContent, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> component2() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final SelectionExpired copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> ctaActionHandler) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(ctaActionHandler, "ctaActionHandler");
                return new SelectionExpired(screenContent, ctaActionHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectionExpired)) {
                    return false;
                }
                SelectionExpired selectionExpired = (SelectionExpired) other;
                return Intrinsics.areEqual(this.screenContent, selectionExpired.screenContent) && Intrinsics.areEqual(this.ctaActionHandler, selectionExpired.ctaActionHandler);
            }

            @NotNull
            public final Function1<MAReviewDetailCTAAction, Unit> getCtaActionHandler() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.ctaActionHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelectionExpired(screenContent=" + this.screenContent + ", ctaActionHandler=" + this.ctaActionHandler + ")";
            }
        }

        public /* synthetic */ ReviewDetailsScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ReviewDetailsScreenState() {
        }
    }

    @Inject
    public OrionReviewDetailsV2ViewItemsFactory(@NotNull x xVar, @NotNull CustomAssetColorHelper customAssetColorHelper) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "peptasiaAssetHelper");
        this.time = xVar;
        this.peptasiaAssetHelper = customAssetColorHelper;
    }

    private final ReviewDetailsUiState.EmptyBasket getBasketEmptyUiState(OrionGenieReviewDetailsV2ScreenContent content, Function1<? super MAReviewDetailCTAAction, Unit> ctaActionHandler) {
        return new ReviewDetailsUiState.EmptyBasket(content.getEmptyState().getText(), this.peptasiaAssetHelper.getPeptasiaIconWithColorAndSize(content.getEmptyState().getAsset(), "#798E99", Float.valueOf(56.0f)), new ReviewDetailsDockedCtasModel(new MAReviewDetailCTAModel(content.getPrimaryCTA(), content.getSecondaryCTA(), false, false, 8, (DefaultConstructorMarker) null), ctaActionHandler));
    }

    private final ReviewDetailsUiState.OrderDetailsFetched getOrderItemsAvailableUiState(ReviewDetailsScreenState.OrderDetailsFetchSuccessful screenState) {
        OrionGeniePlusOrderDetails details = screenState.getDetails();
        OrionGenieReviewDetailsV2ScreenContent screenContent = screenState.getScreenContent();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> items = details.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        boolean z = false;
        for (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails : items) {
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(orionGeniePlusOrderItemDetails.getProductName(), (String) null, 2, (DefaultConstructorMarker) null);
            TextWithAccessibility validDateWithTodayText = screenContent.getValidDateWithTodayText(orionGeniePlusOrderItemDetails.getDate(), this.time);
            List guests = orionGeniePlusOrderItemDetails.getGuests();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = guests.iterator();
            while (it.hasNext()) {
                String displayName = ((Guest) it.next()).getDisplayName();
                if (displayName != null) {
                    arrayList2.add(displayName);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            TextWithAccessibility text = screenContent.getImportantDetails().getText();
            TextWithAccessibility removeCTA = screenContent.getRemoveCTA();
            OrderItemDetails orderItemDetails = new OrderItemDetails(orionGeniePlusOrderItemDetails.getId(), orionGeniePlusOrderItemDetails.getProductId(), orionGeniePlusOrderItemDetails.getProductName(), orionGeniePlusOrderItemDetails.getDate(), orionGeniePlusOrderItemDetails.getTotalPrice(), orionGeniePlusOrderItemDetails.getSubTotalPrice(), orionGeniePlusOrderItemDetails.getGuests().size(), orionGeniePlusOrderItemDetails.getProductContentId(), orionGeniePlusOrderItemDetails.getProductPricePer());
            OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsWarningStateScreenContent orionReviewDetailsWarningStateScreenContent = (OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsWarningStateScreenContent) screenContent.getWarningStates().get(orionGeniePlusOrderItemDetails.getWarningStatus());
            listCreateListBuilder.add(new OrionReviewDetailsItem.OrderItem(new MAReviewDetailProductDisplayData(orderItemDetails, textWithAccessibility, validDateWithTodayText, strJoinToString$default, text, removeCTA, orionReviewDetailsWarningStateScreenContent != null ? new IconWithTextConfig(orionReviewDetailsWarningStateScreenContent.getAsset(), orionReviewDetailsWarningStateScreenContent.getText()) : null), screenState.getImportantDetailsClickHandler(), screenState.getRemoveClickHandler()));
            listCreateListBuilder.add(new OrionReviewDetailsItem.Spacer(h.h(6), (DefaultConstructorMarker) null));
            List items2 = details.getItems();
            if (!(items2 instanceof Collection) || !items2.isEmpty()) {
                Iterator it2 = items2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) it2.next()).getWarningStatus() != null) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
                break;
            }
            arrayList.add(Unit.INSTANCE);
        }
        float f = 16;
        listCreateListBuilder.add(new OrionReviewDetailsItem.Divider(new MAPadding(h.h(14), 0.0f, h.h(f), h.h(f), 2, (DefaultConstructorMarker) null)));
        listCreateListBuilder.add(new OrionReviewDetailsItem.SubtotalItem(new ReviewSubTotalData(screenContent.getLegalDisclaimerText(), screenContent.getSubTotalTextWithAccessibility(details.getSubTotalPrice()), details.getSubTotalPrice())));
        return new ReviewDetailsUiState.OrderDetailsFetched(CollectionsKt.build(listCreateListBuilder), new ReviewDetailsDockedCtasModel(new MAReviewDetailCTAModel(screenContent.getPrimaryCTA(), screenContent.getSecondaryCTA(), !z, false, 8, (DefaultConstructorMarker) null), screenState.getCtaActionHandler()), z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<ReviewDetailsUiState> invoke(@NotNull ReviewDetailsScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ReviewDetailsScreenState.OrderDetailsFetchSuccessful) {
                return new Result.Success(((ReviewDetailsScreenState.OrderDetailsFetchSuccessful) screenState).getDetails().getItems().isEmpty() ? getBasketEmptyUiState(((ReviewDetailsScreenState.OrderDetailsFetchSuccessful) screenState).getScreenContent(), ((ReviewDetailsScreenState.OrderDetailsFetchSuccessful) screenState).getCtaActionHandler()) : getOrderItemsAvailableUiState((ReviewDetailsScreenState.OrderDetailsFetchSuccessful) screenState));
            }
            if (screenState instanceof ReviewDetailsScreenState.OrderItemRemovalFailed) {
                OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent experienceLoadingFailedError = ((ReviewDetailsScreenState.OrderItemRemovalFailed) screenState).getScreenContent().getExperienceLoadingFailedError();
                return new Result.Success(new ReviewDetailsUiState.OrderItemRemovalError(new OrderItemRemovalErrorModel(this.peptasiaAssetHelper.getPeptasiaIconWithColorAndSize(experienceLoadingFailedError.getAssetId(), "#5E1977", Float.valueOf(14.0f)), experienceLoadingFailedError.getTitle(), experienceLoadingFailedError.getDescription(), experienceLoadingFailedError.getRetryLink(), ((ReviewDetailsScreenState.OrderItemRemovalFailed) screenState).getReloadCtaListener())));
            }
            if (screenState instanceof ReviewDetailsScreenState.LastOrderItemRemoved) {
                return new Result.Success(getBasketEmptyUiState(((ReviewDetailsScreenState.LastOrderItemRemoved) screenState).getScreenContent(), ((ReviewDetailsScreenState.LastOrderItemRemoved) screenState).getCtaActionHandler()));
            }
            if (screenState instanceof ReviewDetailsScreenState.SelectionExpired) {
                return new Result.Success(getBasketEmptyUiState(((ReviewDetailsScreenState.SelectionExpired) screenState).getScreenContent(), ((ReviewDetailsScreenState.SelectionExpired) screenState).getCtaActionHandler()));
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
