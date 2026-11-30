package com.disney.wdpro.ma.orion.ui.pam.jam.factory;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.JamPurchaseUiState;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.model.OrionPamJamPurchaseItem;
import com.disney.wdpro.ma.orion.ui.pam.jam.factory.OrionPamJamPurchaseViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory;", "", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "screenState", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamJamPurchaseViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamJamPurchaseViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,123:1\n1573#2:124\n1604#2,3:125\n1563#2:128\n1634#2,3:129\n1607#2:135\n113#3:132\n113#3:133\n113#3:134\n*S KotlinDebug\n*F\n+ 1 OrionPamJamPurchaseViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory\n*L\n60#1:124\n60#1:125,3\n61#1:128\n61#1:129,3\n60#1:135\n99#1:132\n100#1:133\n105#1:134\n*E\n"})
public final class OrionPamJamPurchaseViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "OrderDetailFetchSuccessful", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState$OrderDetailFetchSuccessful;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionJamPurchaseModalScreenContent screenContent;

        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BJ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J$\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nHÆ\u0003JT\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R,\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState$OrderDetailFetchSuccessful;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "modifiableOrders", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifyGuestSelectionHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "orderDetail", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Lkotlin/jvm/functions/Function1;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "getModifiableOrders", "()Ljava/util/List;", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "getModifyGuestSelectionHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderDetailFetchSuccessful extends ScreenState {
            public static final int $stable = 8;

            @Nullable
            private final List<OrderDetails> modifiableOrders;

            @NotNull
            private final Function1<OrderDetails, Unit> modifyGuestSelectionHandler;

            @NotNull
            private final ModifyState modifyState;

            @NotNull
            private final OrionJamPurchaseModalScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OrderDetailFetchSuccessful(@NotNull OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent, @Nullable List<OrderDetails> list, @NotNull ModifyState modifyState, @NotNull Function1<? super OrderDetails, Unit> function1) {
                super(orionJamPurchaseModalScreenContent, null);
                Intrinsics.checkNotNullParameter(orionJamPurchaseModalScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(modifyState, "modifyState");
                Intrinsics.checkNotNullParameter(function1, "modifyGuestSelectionHandler");
                this.screenContent = orionJamPurchaseModalScreenContent;
                this.modifiableOrders = list;
                this.modifyState = modifyState;
                this.modifyGuestSelectionHandler = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrderDetailFetchSuccessful copy$default(OrderDetailFetchSuccessful orderDetailFetchSuccessful, OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent, List list, ModifyState modifyState, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionJamPurchaseModalScreenContent = orderDetailFetchSuccessful.screenContent;
                }
                if ((i & 2) != 0) {
                    list = orderDetailFetchSuccessful.modifiableOrders;
                }
                if ((i & 4) != 0) {
                    modifyState = orderDetailFetchSuccessful.modifyState;
                }
                if ((i & 8) != 0) {
                    function1 = orderDetailFetchSuccessful.modifyGuestSelectionHandler;
                }
                return orderDetailFetchSuccessful.copy(orionJamPurchaseModalScreenContent, list, modifyState, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionJamPurchaseModalScreenContent getScreenContent() {
                return this.screenContent;
            }

            @Nullable
            public final List<OrderDetails> component2() {
                return this.modifiableOrders;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final ModifyState getModifyState() {
                return this.modifyState;
            }

            @NotNull
            public final Function1<OrderDetails, Unit> component4() {
                return this.modifyGuestSelectionHandler;
            }

            @NotNull
            public final OrderDetailFetchSuccessful copy(@NotNull OrionJamPurchaseModalScreenContent screenContent, @Nullable List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState, @NotNull Function1<? super OrderDetails, Unit> modifyGuestSelectionHandler) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(modifyState, "modifyState");
                Intrinsics.checkNotNullParameter(modifyGuestSelectionHandler, "modifyGuestSelectionHandler");
                return new OrderDetailFetchSuccessful(screenContent, modifiableOrders, modifyState, modifyGuestSelectionHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderDetailFetchSuccessful)) {
                    return false;
                }
                OrderDetailFetchSuccessful orderDetailFetchSuccessful = (OrderDetailFetchSuccessful) other;
                return Intrinsics.areEqual(this.screenContent, orderDetailFetchSuccessful.screenContent) && Intrinsics.areEqual(this.modifiableOrders, orderDetailFetchSuccessful.modifiableOrders) && this.modifyState == orderDetailFetchSuccessful.modifyState && Intrinsics.areEqual(this.modifyGuestSelectionHandler, orderDetailFetchSuccessful.modifyGuestSelectionHandler);
            }

            @Nullable
            public final List<OrderDetails> getModifiableOrders() {
                return this.modifiableOrders;
            }

            @NotNull
            public final Function1<OrderDetails, Unit> getModifyGuestSelectionHandler() {
                return this.modifyGuestSelectionHandler;
            }

            @NotNull
            public final ModifyState getModifyState() {
                return this.modifyState;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.jam.factory.OrionPamJamPurchaseViewTypeFactory.ScreenState
            @NotNull
            public OrionJamPurchaseModalScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                int iHashCode = this.screenContent.hashCode() * 31;
                List<OrderDetails> list = this.modifiableOrders;
                return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.modifyState.hashCode()) * 31) + this.modifyGuestSelectionHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrderDetailFetchSuccessful(screenContent=" + this.screenContent + ", modifiableOrders=" + this.modifiableOrders + ", modifyState=" + this.modifyState + ", modifyGuestSelectionHandler=" + this.modifyGuestSelectionHandler + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionJamPurchaseModalScreenContent);
        }

        @NotNull
        public OrionJamPurchaseModalScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent) {
            this.screenContent = orionJamPurchaseModalScreenContent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModifyState.values().length];
            try {
                iArr[ModifyState.PREMIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModifyState.MULTI_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModifyState.SINGLE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionPamJamPurchaseViewTypeFactory(@NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.maParkAppConfiguration = mAParkAppConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0$0$1(ScreenState screenState, OrderDetails orderDetails) {
        ((ScreenState.OrderDetailFetchSuccessful) screenState).getModifyGuestSelectionHandler().invoke(orderDetails);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<JamPurchaseUiState> invoke(@NotNull final ScreenState screenState) throws NoWhenBranchMatchedException {
        OrionJamPurchaseModalScreenContent.ScreenContent premiumContent;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (!(screenState instanceof ScreenState.OrderDetailFetchSuccessful)) {
                throw new NoWhenBranchMatchedException();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[((ScreenState.OrderDetailFetchSuccessful) screenState).getModifyState().ordinal()];
            int i2 = 2;
            if (i == 1) {
                premiumContent = ((ScreenState.OrderDetailFetchSuccessful) screenState).getScreenContent().getPremiumContent();
            } else if (i == 2) {
                premiumContent = ((ScreenState.OrderDetailFetchSuccessful) screenState).getScreenContent().getMultiPassContent();
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                premiumContent = ((ScreenState.OrderDetailFetchSuccessful) screenState).getScreenContent().getSinglePassContent();
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(new OrionPamJamPurchaseItem.Header(premiumContent.getSubHeadingContent().getTitle(), premiumContent.getSubHeadingContent().getSubTitle()));
            List<OrderDetails> modifiableOrders = ((ScreenState.OrderDetailFetchSuccessful) screenState).getModifiableOrders();
            if (modifiableOrders != null) {
                List<OrderDetails> list = modifiableOrders;
                int i3 = 10;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i4 = 0;
                for (Object obj : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final OrderDetails orderDetails = (OrderDetails) obj;
                    List<JamModifiableGuests> jamModifiableGuests = orderDetails.getJamModifiableGuests();
                    if (jamModifiableGuests != null) {
                        List<JamModifiableGuests> list2 = jamModifiableGuests;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i3));
                        for (JamModifiableGuests jamModifiableGuests2 : list2) {
                            String displayName = jamModifiableGuests2.getDisplayName();
                            if (displayName == null) {
                                displayName = "";
                            }
                            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(displayName, (String) null, i2, (DefaultConstructorMarker) null);
                            MAAssetType.MAImageAsset guestAvatars = jamModifiableGuests2.getGuestAvatars();
                            if (guestAvatars == null) {
                                guestAvatars = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
                            }
                            arrayList.add(new JamGuestComposableConfig(textWithAccessibility, guestAvatars));
                        }
                    } else {
                        arrayList = null;
                    }
                    int size = orderDetails.getModifiableGuestIds().size();
                    OrionJamPurchaseModalScreenContent.PluralTemplates pluralTemplates = premiumContent.getPluralTemplates();
                    TextWithAccessibility textWithAccessibilityInsertPluralCopyText = size == 1 ? premiumContent.insertPluralCopyText(pluralTemplates.getPluralSuffixSingular(), premiumContent.insertGuestTemplateCopyText(pluralTemplates.getGuestTemplateSingular(), premiumContent.getSelectGuestButton())) : premiumContent.insertPluralCopyText(pluralTemplates.getPluralSuffixPlural(), premiumContent.insertGuestTemplateCopyText(pluralTemplates.getGuestTemplatePlural(), premiumContent.getSelectGuestButton()));
                    listCreateListBuilder.add(new OrionPamJamPurchaseItem.OrderItem(arrayList, textWithAccessibilityInsertPluralCopyText, new Function0() { // from class: s10.a
                        public final Object invoke() {
                            return OrionPamJamPurchaseViewTypeFactory.invoke$lambda$0$0$1(screenState, orderDetails);
                        }
                    }, "order-" + orderDetails.getOrderId()));
                    if (i4 <= size - 1) {
                        float f = 16;
                        listCreateListBuilder.add(new OrionPamJamPurchaseItem.Divider(new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null)));
                        listCreateListBuilder.add(new OrionPamJamPurchaseItem.Spacer(h.h(f), (DefaultConstructorMarker) null));
                    }
                    arrayList2.add(Unit.INSTANCE);
                    i4 = i5;
                    i2 = 2;
                    i3 = 10;
                }
            }
            return new Result.Success(new JamPurchaseUiState.JamOrderDetail(CollectionsKt.build(listCreateListBuilder)));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
