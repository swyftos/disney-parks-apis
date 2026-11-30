package com.disney.wdpro.ma.orion.ui.pam.confirmation.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model.SeeImportantDetailsConfig;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\r\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J(\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086B¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory;", "", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "content", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSinglePassProductTitle", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMultiPassProductTitle", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderItemDomainModel;", "", "getSelectedMultiPassAttractions", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderItemDomainModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPremierPassProductTitle", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/commons/x;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedV2ViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedV2ViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,377:1\n1573#2:378\n1604#2,3:379\n1607#2:383\n1563#2:390\n1634#2,3:391\n1563#2:396\n1634#2,3:397\n113#3:382\n113#3:384\n113#3:385\n113#3:386\n113#3:387\n113#3:388\n113#3:389\n113#3:394\n113#3:395\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedV2ViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory\n*L\n188#1:378\n188#1:379,3\n188#1:383\n292#1:390\n292#1:391,3\n363#1:396\n363#1:397,3\n240#1:382\n246#1:384\n247#1:385\n267#1:386\n268#1:387\n283#1:388\n284#1:389\n313#1:394\n314#1:395\n*E\n"})
public final class OrionPamPaymentConfirmedV2ViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final OrionDestination orionDestination;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "OrderConfirmedFetchSuccessful", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionPamPaymentConfirmedScreenContent screenContent;

        @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b2\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J!\u0010>\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010E\u001a\u00020\u0018HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010G\u001a\u00020\u001bHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\t\u0010J\u001a\u00020\u001bHÆ\u0003Jç\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001bHÆ\u0001J\u0013\u0010L\u001a\u00020\u001b2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\nHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R)\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u00107R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0011\u0010\u001e\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b:\u00107¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState$OrderConfirmedFetchSuccessful;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/factory/OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "importantDetailsClickHandler", "Lkotlin/Function3;", "", "", "ctaActionHandler", "Lkotlin/Function0;", "viewMyDayCTAActionHandler", "planAnotherDayCTAActionHandler", "contactDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "paymentDetails", "", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PaymentDetails;", "purchaseType", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "completionDeeplink", "isModifyFlow", "", "dialActionHandler", "accessibilityDialActionHandler", "hasPaymentsUsed", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "getPurchasedProductDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function3;", "getCtaActionHandler", "()Lkotlin/jvm/functions/Function0;", "getViewMyDayCTAActionHandler", "getPlanAnotherDayCTAActionHandler", "getContactDetails", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "getPaymentDetails", "()Ljava/util/List;", "getPurchaseType", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "getCompletionDeeplink", "()Ljava/lang/String;", "()Z", "getDialActionHandler", "getAccessibilityDialActionHandler", "getHasPaymentsUsed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrderConfirmedFetchSuccessful extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> accessibilityDialActionHandler;

            @Nullable
            private final String completionDeeplink;

            @NotNull
            private final OrionPamPaymentConfirmedNavData.ContactDetails contactDetails;

            @NotNull
            private final Function0<Unit> ctaActionHandler;

            @NotNull
            private final Function0<Unit> dialActionHandler;
            private final boolean hasPaymentsUsed;

            @NotNull
            private final Function3<String, String, String, Unit> importantDetailsClickHandler;
            private final boolean isModifyFlow;

            @NotNull
            private final OrionPamPaymentConfirmedNavData.OrderDetails orderDetails;

            @NotNull
            private final List<OrionPamPaymentConfirmedNavData.PaymentDetails> paymentDetails;

            @NotNull
            private final Function0<Unit> planAnotherDayCTAActionHandler;

            @NotNull
            private final OrionPamPaymentConfirmedNavData.PriceDetails priceDetails;

            @NotNull
            private final OrionPamPaymentConfirmedNavData.PurchaseType purchaseType;

            @NotNull
            private final PlanningOrderDomainModel purchasedProductDetails;

            @NotNull
            private final OrionPamPaymentConfirmedScreenContent screenContent;

            @NotNull
            private final Function0<Unit> viewMyDayCTAActionHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OrderConfirmedFetchSuccessful(@NotNull OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent, @NotNull OrionPamPaymentConfirmedNavData.OrderDetails orderDetails, @NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull Function3<? super String, ? super String, ? super String, Unit> function3, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull OrionPamPaymentConfirmedNavData.ContactDetails contactDetails, @NotNull OrionPamPaymentConfirmedNavData.PriceDetails priceDetails, @NotNull List<OrionPamPaymentConfirmedNavData.PaymentDetails> list, @NotNull OrionPamPaymentConfirmedNavData.PurchaseType purchaseType, @Nullable String str, boolean z, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5, boolean z2) {
                super(orionPamPaymentConfirmedScreenContent, null);
                Intrinsics.checkNotNullParameter(orionPamPaymentConfirmedScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(planningOrderDomainModel, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(function3, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(function0, "ctaActionHandler");
                Intrinsics.checkNotNullParameter(function1, "viewMyDayCTAActionHandler");
                Intrinsics.checkNotNullParameter(function2, "planAnotherDayCTAActionHandler");
                Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(list, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                Intrinsics.checkNotNullParameter(function4, "dialActionHandler");
                Intrinsics.checkNotNullParameter(function5, "accessibilityDialActionHandler");
                this.screenContent = orionPamPaymentConfirmedScreenContent;
                this.orderDetails = orderDetails;
                this.purchasedProductDetails = planningOrderDomainModel;
                this.importantDetailsClickHandler = function3;
                this.ctaActionHandler = function0;
                this.viewMyDayCTAActionHandler = function1;
                this.planAnotherDayCTAActionHandler = function2;
                this.contactDetails = contactDetails;
                this.priceDetails = priceDetails;
                this.paymentDetails = list;
                this.purchaseType = purchaseType;
                this.completionDeeplink = str;
                this.isModifyFlow = z;
                this.dialActionHandler = function4;
                this.accessibilityDialActionHandler = function5;
                this.hasPaymentsUsed = z2;
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPamPaymentConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<OrionPamPaymentConfirmedNavData.PaymentDetails> component10() {
                return this.paymentDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component11, reason: from getter */
            public final OrionPamPaymentConfirmedNavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @Nullable
            /* JADX INFO: renamed from: component12, reason: from getter */
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            /* JADX INFO: renamed from: component13, reason: from getter */
            public final boolean getIsModifyFlow() {
                return this.isModifyFlow;
            }

            @NotNull
            public final Function0<Unit> component14() {
                return this.dialActionHandler;
            }

            @NotNull
            public final Function0<Unit> component15() {
                return this.accessibilityDialActionHandler;
            }

            /* JADX INFO: renamed from: component16, reason: from getter */
            public final boolean getHasPaymentsUsed() {
                return this.hasPaymentsUsed;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionPamPaymentConfirmedNavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final PlanningOrderDomainModel getPurchasedProductDetails() {
                return this.purchasedProductDetails;
            }

            @NotNull
            public final Function3<String, String, String, Unit> component4() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.viewMyDayCTAActionHandler;
            }

            @NotNull
            public final Function0<Unit> component7() {
                return this.planAnotherDayCTAActionHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final OrionPamPaymentConfirmedNavData.ContactDetails getContactDetails() {
                return this.contactDetails;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final OrionPamPaymentConfirmedNavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            public final OrderConfirmedFetchSuccessful copy(@NotNull OrionPamPaymentConfirmedScreenContent screenContent, @NotNull OrionPamPaymentConfirmedNavData.OrderDetails orderDetails, @NotNull PlanningOrderDomainModel purchasedProductDetails, @NotNull Function3<? super String, ? super String, ? super String, Unit> importantDetailsClickHandler, @NotNull Function0<Unit> ctaActionHandler, @NotNull Function0<Unit> viewMyDayCTAActionHandler, @NotNull Function0<Unit> planAnotherDayCTAActionHandler, @NotNull OrionPamPaymentConfirmedNavData.ContactDetails contactDetails, @NotNull OrionPamPaymentConfirmedNavData.PriceDetails priceDetails, @NotNull List<OrionPamPaymentConfirmedNavData.PaymentDetails> paymentDetails, @NotNull OrionPamPaymentConfirmedNavData.PurchaseType purchaseType, @Nullable String completionDeeplink, boolean isModifyFlow, @NotNull Function0<Unit> dialActionHandler, @NotNull Function0<Unit> accessibilityDialActionHandler, boolean hasPaymentsUsed) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
                Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(ctaActionHandler, "ctaActionHandler");
                Intrinsics.checkNotNullParameter(viewMyDayCTAActionHandler, "viewMyDayCTAActionHandler");
                Intrinsics.checkNotNullParameter(planAnotherDayCTAActionHandler, "planAnotherDayCTAActionHandler");
                Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
                Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
                Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
                Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
                Intrinsics.checkNotNullParameter(dialActionHandler, "dialActionHandler");
                Intrinsics.checkNotNullParameter(accessibilityDialActionHandler, "accessibilityDialActionHandler");
                return new OrderConfirmedFetchSuccessful(screenContent, orderDetails, purchasedProductDetails, importantDetailsClickHandler, ctaActionHandler, viewMyDayCTAActionHandler, planAnotherDayCTAActionHandler, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink, isModifyFlow, dialActionHandler, accessibilityDialActionHandler, hasPaymentsUsed);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrderConfirmedFetchSuccessful)) {
                    return false;
                }
                OrderConfirmedFetchSuccessful orderConfirmedFetchSuccessful = (OrderConfirmedFetchSuccessful) other;
                return Intrinsics.areEqual(this.screenContent, orderConfirmedFetchSuccessful.screenContent) && Intrinsics.areEqual(this.orderDetails, orderConfirmedFetchSuccessful.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orderConfirmedFetchSuccessful.purchasedProductDetails) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderConfirmedFetchSuccessful.importantDetailsClickHandler) && Intrinsics.areEqual(this.ctaActionHandler, orderConfirmedFetchSuccessful.ctaActionHandler) && Intrinsics.areEqual(this.viewMyDayCTAActionHandler, orderConfirmedFetchSuccessful.viewMyDayCTAActionHandler) && Intrinsics.areEqual(this.planAnotherDayCTAActionHandler, orderConfirmedFetchSuccessful.planAnotherDayCTAActionHandler) && Intrinsics.areEqual(this.contactDetails, orderConfirmedFetchSuccessful.contactDetails) && Intrinsics.areEqual(this.priceDetails, orderConfirmedFetchSuccessful.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orderConfirmedFetchSuccessful.paymentDetails) && this.purchaseType == orderConfirmedFetchSuccessful.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orderConfirmedFetchSuccessful.completionDeeplink) && this.isModifyFlow == orderConfirmedFetchSuccessful.isModifyFlow && Intrinsics.areEqual(this.dialActionHandler, orderConfirmedFetchSuccessful.dialActionHandler) && Intrinsics.areEqual(this.accessibilityDialActionHandler, orderConfirmedFetchSuccessful.accessibilityDialActionHandler) && this.hasPaymentsUsed == orderConfirmedFetchSuccessful.hasPaymentsUsed;
            }

            @NotNull
            public final Function0<Unit> getAccessibilityDialActionHandler() {
                return this.accessibilityDialActionHandler;
            }

            @Nullable
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final OrionPamPaymentConfirmedNavData.ContactDetails getContactDetails() {
                return this.contactDetails;
            }

            @NotNull
            public final Function0<Unit> getCtaActionHandler() {
                return this.ctaActionHandler;
            }

            @NotNull
            public final Function0<Unit> getDialActionHandler() {
                return this.dialActionHandler;
            }

            public final boolean getHasPaymentsUsed() {
                return this.hasPaymentsUsed;
            }

            @NotNull
            public final Function3<String, String, String, Unit> getImportantDetailsClickHandler() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final OrionPamPaymentConfirmedNavData.OrderDetails getOrderDetails() {
                return this.orderDetails;
            }

            @NotNull
            public final List<OrionPamPaymentConfirmedNavData.PaymentDetails> getPaymentDetails() {
                return this.paymentDetails;
            }

            @NotNull
            public final Function0<Unit> getPlanAnotherDayCTAActionHandler() {
                return this.planAnotherDayCTAActionHandler;
            }

            @NotNull
            public final OrionPamPaymentConfirmedNavData.PriceDetails getPriceDetails() {
                return this.priceDetails;
            }

            @NotNull
            public final OrionPamPaymentConfirmedNavData.PurchaseType getPurchaseType() {
                return this.purchaseType;
            }

            @NotNull
            public final PlanningOrderDomainModel getPurchasedProductDetails() {
                return this.purchasedProductDetails;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState
            @NotNull
            public OrionPamPaymentConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> getViewMyDayCTAActionHandler() {
                return this.viewMyDayCTAActionHandler;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((((((((this.screenContent.hashCode() * 31) + this.orderDetails.hashCode()) * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.importantDetailsClickHandler.hashCode()) * 31) + this.ctaActionHandler.hashCode()) * 31) + this.viewMyDayCTAActionHandler.hashCode()) * 31) + this.planAnotherDayCTAActionHandler.hashCode()) * 31) + this.contactDetails.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
                String str = this.completionDeeplink;
                return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isModifyFlow)) * 31) + this.dialActionHandler.hashCode()) * 31) + this.accessibilityDialActionHandler.hashCode()) * 31) + Boolean.hashCode(this.hasPaymentsUsed);
            }

            public final boolean isModifyFlow() {
                return this.isModifyFlow;
            }

            @NotNull
            public String toString() {
                return "OrderConfirmedFetchSuccessful(screenContent=" + this.screenContent + ", orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", ctaActionHandler=" + this.ctaActionHandler + ", viewMyDayCTAActionHandler=" + this.viewMyDayCTAActionHandler + ", planAnotherDayCTAActionHandler=" + this.planAnotherDayCTAActionHandler + ", contactDetails=" + this.contactDetails + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ", isModifyFlow=" + this.isModifyFlow + ", dialActionHandler=" + this.dialActionHandler + ", accessibilityDialActionHandler=" + this.accessibilityDialActionHandler + ", hasPaymentsUsed=" + this.hasPaymentsUsed + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionPamPaymentConfirmedScreenContent);
        }

        @NotNull
        public OrionPamPaymentConfirmedScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent) {
            this.screenContent = orionPamPaymentConfirmedScreenContent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanningOrderProductDomainModel.ProductType.values().length];
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.ULTIMATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.INDIVIDUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.MULTI_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$getSelectedMultiPassAttractions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory", f = "OrionPamPaymentConfirmedV2ViewTypeFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {364}, m = "getSelectedMultiPassAttractions", n = {OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-OrionPamPaymentConfirmedV2ViewTypeFactory$getSelectedMultiPassAttractions$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamPaymentConfirmedV2ViewTypeFactory.this.getSelectedMultiPassAttractions(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$getSinglePassProductTitle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory", f = "OrionPamPaymentConfirmedV2ViewTypeFactory.kt", i = {0, 0}, l = {351}, m = "getSinglePassProductTitle", n = {"content", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT}, s = {"L$0", "L$1"}, v = 1)
    static final class C01321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01321(Continuation<? super C01321> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamPaymentConfirmedV2ViewTypeFactory.this.getSinglePassProductTitle(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$invoke$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory", f = "OrionPamPaymentConfirmedV2ViewTypeFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {OppErrorCodes.CART_VAL_ERR_INVALID_QTY, OppErrorCodes.DISNEY_ERR_CODE_INIT_FAILED}, m = "invoke", n = {"screenState", "orderDetails", "content", "productDetails", "contactDetails", "priceDetails", "email", "confirmationMessage", "confirmationNumber", "today", "tomorrow", "orderDateLocalDate", "orderDatePrefix", "displayDateContent", OrionDeepLinkConstants.DISPLAY_DATE_KEY, "contactUsDescription", "currencyCode", "pricePaidDetails", "$this$invoke_u24lambda_u240", "totalProducts", "$this$mapIndexed$iv", "$this$mapIndexedTo$iv$iv", "destination$iv$iv", "item$iv$iv", "orderItem", "datePattern", "validOnPrefix", "validOn", "date", "$i$a$-buildList-OrionPamPaymentConfirmedV2ViewTypeFactory$invoke$items$1", "$i$f$mapIndexed", "$i$f$mapIndexedTo", "index$iv$iv", "index", "$i$a$-mapIndexed-OrionPamPaymentConfirmedV2ViewTypeFactory$invoke$items$1$1", "screenState", "orderDetails", "content", "productDetails", "contactDetails", "priceDetails", "email", "confirmationMessage", "confirmationNumber", "today", "tomorrow", "orderDateLocalDate", "orderDatePrefix", "displayDateContent", OrionDeepLinkConstants.DISPLAY_DATE_KEY, "contactUsDescription", "currencyCode", "pricePaidDetails", "$this$invoke_u24lambda_u240", "totalProducts", "$this$mapIndexed$iv", "$this$mapIndexedTo$iv$iv", "destination$iv$iv", "item$iv$iv", "orderItem", "datePattern", "validOnPrefix", "validOn", "productTitle", "date", "$i$a$-buildList-OrionPamPaymentConfirmedV2ViewTypeFactory$invoke$items$1", "$i$f$mapIndexed", "$i$f$mapIndexedTo", "index$iv$iv", "index", "$i$a$-mapIndexed-OrionPamPaymentConfirmedV2ViewTypeFactory$invoke$items$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$19", "L$20", "L$21", "L$22", "L$23", "L$25", "L$26", "L$28", "L$29", "L$30", "L$31", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$19", "L$20", "L$21", "L$22", "L$23", "L$25", "L$26", "L$28", "L$29", "L$30", "L$31", "L$32", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"}, v = 1)
    static final class C01331 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$27;
        Object L$28;
        Object L$29;
        Object L$3;
        Object L$30;
        Object L$31;
        Object L$32;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C01331(Continuation<? super C01331> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamPaymentConfirmedV2ViewTypeFactory.this.invoke(null, this);
        }
    }

    @Inject
    public OrionPamPaymentConfirmedV2ViewTypeFactory(@NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionDestination orionDestination, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.facilityRepository = mAFacilityRepository;
        this.orionDestination = orionDestination;
        this.time = xVar;
    }

    private final TextWithAccessibility getMultiPassProductTitle(OrionPamPaymentConfirmedScreenContent content, PlanningOrderProductDomainModel product) {
        return content.getMultiPassProductNameWithAccessibility(product.getProductContentId());
    }

    private final TextWithAccessibility getPremierPassProductTitle(OrionPamPaymentConfirmedScreenContent content, PlanningOrderProductDomainModel product) {
        return content.getPremierPassProductNameWithAccessibility(product.getProductContentId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c6 -> B:23:0x00ca). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getSelectedMultiPassAttractions(com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel r18, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.ma.support.core.common.TextWithAccessibility>> r19) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory.getSelectedMultiPassAttractions(com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSinglePassProductTitle(OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent, PlanningOrderProductDomainModel planningOrderProductDomainModel, Continuation<? super TextWithAccessibility> continuation) {
        C01321 c01321;
        String name;
        if (continuation instanceof C01321) {
            c01321 = (C01321) continuation;
            int i = c01321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01321.label = i - Integer.MIN_VALUE;
            } else {
                c01321 = new C01321(continuation);
            }
        } else {
            c01321 = new C01321(continuation);
        }
        Object objFindWithIdAndNoEntityType = c01321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdAndNoEntityType);
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            String facilityId = planningOrderProductDomainModel.getFacilityId();
            c01321.L$0 = orionPamPaymentConfirmedScreenContent;
            c01321.L$1 = SpillingKt.nullOutSpilledVariable(planningOrderProductDomainModel);
            c01321.label = 1;
            objFindWithIdAndNoEntityType = mAFacilityRepository.findWithIdAndNoEntityType(facilityId, c01321);
            if (objFindWithIdAndNoEntityType == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            orionPamPaymentConfirmedScreenContent = (OrionPamPaymentConfirmedScreenContent) c01321.L$0;
            ResultKt.throwOnFailure(objFindWithIdAndNoEntityType);
        }
        MAFacility mAFacility = (MAFacility) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objFindWithIdAndNoEntityType);
        if (mAFacility == null || (name = mAFacility.getName()) == null) {
            name = "";
        }
        return orionPamPaymentConfirmedScreenContent.getSinglePassProductNameWithAccessibility(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0$0$0(ScreenState screenState, TextWithAccessibility textWithAccessibility, PlanningOrderItemDomainModel planningOrderItemDomainModel, SeeImportantDetailsConfig seeImportantDetailsConfig) {
        Intrinsics.checkNotNullParameter(seeImportantDetailsConfig, "it");
        ((ScreenState.OrderConfirmedFetchSuccessful) screenState).getImportantDetailsClickHandler().invoke(textWithAccessibility.getText(), planningOrderItemDomainModel.getPlanningProduct().getProductContentId(), planningOrderItemDomainModel.getId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x047b A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0485 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x049a A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x04a4 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x04bc A[PHI: r37
  0x04bc: PHI (r37v13 java.util.Iterator) = (r37v12 java.util.Iterator), (r37v12 java.util.Iterator), (r37v18 java.util.Iterator) binds: [B:59:0x04c5, B:61:0x04cf, B:56:0x04ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x04bf A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x04c7 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x04ea A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x04f3 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0500 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x050a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0537  */
    /* JADX WARN: Code duplicated, block: B:79:0x053a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x053d A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0561 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0567 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0626  */
    /* JADX WARN: Code duplicated, block: B:87:0x0629  */
    /* JADX WARN: Code duplicated, block: B:89:0x068e A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:92:0x06d5 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0799  */
    /* JADX WARN: Code duplicated, block: B:97:0x0806 A[Catch: Exception -> 0x0ac8, TryCatch #0 {Exception -> 0x0ac8, blocks: (B:13:0x00ec, B:96:0x07c2, B:98:0x084f, B:46:0x0475, B:48:0x047b, B:50:0x0485, B:51:0x0488, B:53:0x049a, B:55:0x04a4, B:63:0x04e4, B:65:0x04ea, B:68:0x04fa, B:70:0x0500, B:75:0x050d, B:81:0x053d, B:90:0x06be, B:92:0x06d5, B:97:0x0806, B:82:0x0561, B:83:0x0566, B:84:0x0567, B:88:0x0657, B:89:0x068e, B:67:0x04f3, B:58:0x04bf, B:60:0x04c7, B:62:0x04d1, B:99:0x0952, B:101:0x0960, B:103:0x098a, B:104:0x09b9, B:106:0x09e4, B:107:0x09fd, B:109:0x0a03, B:110:0x0a47, B:111:0x0a53, B:18:0x01f0, B:21:0x0230, B:23:0x0234, B:25:0x028a, B:27:0x0294, B:29:0x02b1, B:31:0x02e8, B:35:0x038f, B:37:0x03d4, B:39:0x0429, B:41:0x042f, B:43:0x043b, B:45:0x0441, B:38:0x03f1, B:32:0x031c, B:34:0x0328, B:113:0x0abc, B:114:0x0ac1, B:115:0x0ac2, B:116:0x0ac7), top: B:120:0x002c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0799 -> B:96:0x07c2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0806 -> B:98:0x084f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:82:0x0561
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory.ScreenState r57, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.support.core.result.Result<? extends com.disney.wdpro.ma.orion.compose.ui.pam.confirm.PaymentConfirmedUiState>> r58) {
        /*
            Method dump skipped, instruction units count: 2767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory.invoke(com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory$ScreenState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
