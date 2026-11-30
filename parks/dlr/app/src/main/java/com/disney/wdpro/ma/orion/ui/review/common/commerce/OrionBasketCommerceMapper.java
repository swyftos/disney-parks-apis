package com.disney.wdpro.ma.orion.ui.review.common.commerce;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.ma.orion.domain.repositories.offer.BusinessContext;
import com.disney.wdpro.ma.orion.domain.repositories.offer.EAOrderConfig;
import com.disney.wdpro.ma.orion.domain.repositories.offer.GPOrderConfig;
import com.disney.wdpro.ma.orion.domain.repositories.offer.GuestIdentifier;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrderItem;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrderItemConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrderItemConfigurationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.offer.PartyMix;
import com.disney.wdpro.ma.orion.payments.domain.uc.OrionPaymentsUniversalCheckoutPayloadMapper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0096B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;", "orionCommerceConfiguration", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionCommerceConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionCommerceConfiguration;)V", "invoke", "", "originUrl", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "basket", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBasketCommerceMapper implements OrionPaymentsUniversalCheckoutPayloadMapper {
    public static final int $stable = 0;

    @NotNull
    private final OrionCommerceConfiguration orionCommerceConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper$invoke$2", f = "OrionBasketCommerceMapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionBasketCommerceMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBasketCommerceMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1563#2:159\n1634#2,2:160\n1563#2:162\n1634#2,3:163\n1563#2:166\n1634#2,3:167\n1563#2:170\n1634#2,3:171\n1636#2:174\n*S KotlinDebug\n*F\n+ 1 OrionBasketCommerceMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper$invoke$2\n*L\n26#1:159\n26#1:160,2\n27#1:162\n27#1:163,3\n31#1:166\n31#1:167,3\n40#1:170\n40#1:171,3\n26#1:174\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ OrionBasket $basket;
        final /* synthetic */ String $completionDeepLink;
        final /* synthetic */ String $originUrl;
        int label;
        final /* synthetic */ OrionBasketCommerceMapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OrionBasket orionBasket, OrionBasketCommerceMapper orionBasketCommerceMapper, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$basket = orionBasket;
            this.this$0 = orionBasketCommerceMapper;
            this.$originUrl = str;
            this.$completionDeepLink = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$basket, this.this$0, this.$originUrl, this.$completionDeepLink, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionBasket orionBasket;
            TicketOrder.Item item;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionBasket orionBasket2 = this.$basket;
            OrionBasketCommerceMapper orionBasketCommerceMapper = this.this$0;
            String str = this.$originUrl;
            String str2 = this.$completionDeepLink;
            String siteId = orionBasketCommerceMapper.orionCommerceConfiguration.getSiteId();
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("HH:mm:ss");
            List<OrderItem> items = orionBasket2.getBasket().getCommerceInput().getItems();
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            for (OrderItem orderItem : items) {
                List<PartyMix> partyMix = orderItem.getPartyMix();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(partyMix, i));
                for (PartyMix partyMix2 : partyMix) {
                    arrayList2.add(new TicketOrder.Item.PartyMix(partyMix2.getAgeGroup(), partyMix2.getQuantity(), CollectionsKt.emptyList(), (Integer) null, (TicketOrder.Item.UnitPrice) null, 24, (DefaultConstructorMarker) null));
                }
                List<GuestIdentifier> guests = orderItem.getConfiguration().getGuests();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, i));
                for (GuestIdentifier guestIdentifier : guests) {
                    arrayList3.add(new TicketOrder.Item.Guest(guestIdentifier.getId(), guestIdentifier.getIdType()));
                }
                OrderItemConfiguration.EaOrderItemConfiguration configuration = orderItem.getConfiguration();
                if (configuration instanceof OrderItemConfiguration.EaOrderItemConfiguration) {
                    OrderItemConfiguration.EaOrderItemConfiguration eaOrderItemConfiguration = configuration;
                    String str3 = eaOrderItemConfiguration.getStartTime().format(dateTimeFormatterOfPattern);
                    String str4 = eaOrderItemConfiguration.getEndTime().format(dateTimeFormatterOfPattern);
                    List experiences = eaOrderItemConfiguration.getExperiences();
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(experiences, i));
                    Iterator it = experiences.iterator();
                    while (it.hasNext()) {
                        OrderItemConfigurationExperience orderItemConfigurationExperience = (OrderItemConfigurationExperience) it.next();
                        arrayList4.add(new TicketOrder.Item.Experiences(new TicketOrder.Item.Experience(orderItemConfigurationExperience.getExperience().getId(), orderItemConfigurationExperience.getExperience().getType()), new TicketOrder.Item.Park(orderItemConfigurationExperience.getPark().getId()), str3, str4));
                        it = it;
                        orionBasket2 = orionBasket2;
                    }
                    orionBasket = orionBasket2;
                    item = new TicketOrder.Item(orderItem.getType().name(), new TicketOrder.Item.ProductId(orderItem.getProductId().getValue()), Integer.parseInt(orderItem.getQuantity()), arrayList2, new TicketOrder.Item.Configuration(eaOrderItemConfiguration.getStartDate().toString(), eaOrderItemConfiguration.getStartDate().toString(), (String) null, "", "", Boxing.boxInt(0), Boxing.boxBoolean(false), "", str3, str4, "", arrayList3, arrayList4, (String) null, 8192, (DefaultConstructorMarker) null), orderItem.getPrice());
                } else {
                    orionBasket = orionBasket2;
                    if (!(configuration instanceof OrderItemConfiguration.GpOrderItemConfiguration)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str5 = ((OrderItemConfiguration.GpOrderItemConfiguration) configuration).getValidityDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
                    item = new TicketOrder.Item(orderItem.getType().name(), new TicketOrder.Item.ProductId(orderItem.getProductId().getValue()), Integer.parseInt(orderItem.getQuantity()), arrayList2, new TicketOrder.Item.Configuration(str5, str5, (String) null, (String) null, (String) null, (Integer) null, Boxing.boxBoolean(false), (String) null, (String) null, (String) null, "", arrayList3, (List) null, str5), orderItem.getPrice());
                }
                arrayList.add(item);
                str2 = str2;
                orionBasket2 = orionBasket;
                i = 10;
            }
            String str6 = str2;
            OrionBasket orionBasket3 = orionBasket2;
            EAOrderConfig ea = orionBasket3.getBasket().getCommerceInput().getOrderConfiguration().getEa();
            TicketOrder.Basket basket = ea != null ? new TicketOrder.Basket(ea.getBasketId(), new TicketOrder.PricingSummary(String.valueOf(ea.getPricingSummary().getSubtotal()))) : null;
            GPOrderConfig gp = orionBasket3.getBasket().getCommerceInput().getOrderConfiguration().getGp();
            TicketOrder.GpBasket gpBasket = gp != null ? new TicketOrder.GpBasket(gp.getCheckoutId(), new TicketOrder.PricingSummary(String.valueOf(gp.getPricingSummary().getSubtotal()))) : null;
            boolean z = basket != null;
            BusinessContext businessContext = orionBasket3.getBasket().getCommerceInput().getBusinessContext();
            return new TicketOrder(siteId, str, false, arrayList, (TicketOrder.PaymentSessionInfo) null, Boxing.boxBoolean(false), Boxing.boxBoolean(false), "", (TicketOrder.Analytics) null, true, "", (TicketOrder.PriceChangeResolutionDetails) null, new TicketOrder.BusinessContext(businessContext.getSalesFlow(), businessContext.getStoreId()), new TicketOrder.OrderConfiguration(basket, gpBasket, (TicketOrder.TotalCost) null, 4, (DefaultConstructorMarker) null), z, str6, true, true, true, false, 526336, (DefaultConstructorMarker) null).encodeTicketOrder();
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionBasketCommerceMapper(@NotNull OrionCommerceConfiguration orionCommerceConfiguration) {
        Intrinsics.checkNotNullParameter(orionCommerceConfiguration, "orionCommerceConfiguration");
        this.orionCommerceConfiguration = orionCommerceConfiguration;
    }

    @Nullable
    public Object invoke(@NotNull String str, @Nullable String str2, @NotNull OrionBasket orionBasket, @NotNull Continuation<? super String> continuation) {
        return i.g(g1.b(), new AnonymousClass2(orionBasket, this, str, str2, null), continuation);
    }
}
