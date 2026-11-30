package com.disney.wdpro.ma.orion.domain.repositories.planning;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamTransactionFlowType;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationgll.ModifyPurchaseGLLFulfillCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationgll.ModifyPurchaseGLLInitializeCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationill.ModifyPurchaseILLFulfillCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationill.ModifyPurchaseILLInitializeCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.ModifyPurchaseFulfillCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.ModifyPurchaseInitializeCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseorder.PlanningFulfillCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseorder.PlanningInitializeCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.FulfillCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.InitializeCheckoutPayload;
import com.disney.wdpro.ma.orion.services.ea.models.PaymentDetails;
import com.disney.wdpro.ma.orion.services.ea.models.PlanningModifyOrderCheckoutRequest;
import com.disney.wdpro.ma.orion.services.ea.models.PlanningModifyOrderFulfillmentRequest;
import com.disney.wdpro.ma.orion.services.ea.models.PlanningOrderCheckoutRequest;
import com.disney.wdpro.ma.orion.services.ea.models.PlanningOrderFulfillmentRequest;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001By\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001dj\b\u0012\u0004\u0012\u00020\b`\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001f\u0010 JH\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u001dj\b\u0012\u0004\u0012\u00020\u000b`\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCase;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningCheckoutResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "mapPamCheckoutInitializeMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderFulfillmentResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "mapPamCheckoutFulfillMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "mapModificationCheckoutInitializeMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "mapModificationCheckoutFulfillmentMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "newRelicReporter", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;)V", "", EADetailsManagerImpl.ORDER_ID, "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;", "reportData", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "initialize", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentClientId", "paymentSessionToken", "fulfill", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,577:1\n27#2,5:578\n27#2,5:583\n*S KotlinDebug\n*F\n+ 1 UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl\n*L\n62#1:578,5\n314#1:583,5\n*E\n"})
public final class UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl implements UltimateAndPamPurchaseOrdersCheckoutUseCase {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> mapModificationCheckoutFulfillmentMapper;

    @NotNull
    private final ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel> mapModificationCheckoutInitializeMapper;

    @NotNull
    private final ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> mapPamCheckoutFulfillMapper;

    @NotNull
    private final ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel> mapPamCheckoutInitializeMapper;

    @NotNull
    private final OrionPamNewRelicReporter newRelicReporter;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PamTransactionFlowType.Action.values().length];
            try {
                iArr[PamTransactionFlowType.Action.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PamTransactionFlowType.Action.MODIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PamTransactionFlowType.Flow.values().length];
            try {
                iArr2[PamTransactionFlowType.Flow.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PamTransactionFlowType.Flow.MULTI.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PamTransactionFlowType.Flow.PREMIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar, @NotNull ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel> modelMapper, @NotNull ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> modelMapper2, @NotNull ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel> modelMapper3, @NotNull ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> modelMapper4, @NotNull PamFlowTypeRepository pamFlowTypeRepository, @NotNull OrionPamNewRelicReporter orionPamNewRelicReporter) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "mapPamCheckoutInitializeMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "mapPamCheckoutFulfillMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "mapModificationCheckoutInitializeMapper");
        Intrinsics.checkNotNullParameter(modelMapper4, "mapModificationCheckoutFulfillmentMapper");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        Intrinsics.checkNotNullParameter(orionPamNewRelicReporter, "newRelicReporter");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
        this.mapPamCheckoutInitializeMapper = modelMapper;
        this.mapPamCheckoutFulfillMapper = modelMapper2;
        this.mapModificationCheckoutInitializeMapper = modelMapper3;
        this.mapModificationCheckoutFulfillmentMapper = modelMapper4;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this.newRelicReporter = orionPamNewRelicReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$0(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningOrderFulfillmentResponse planningOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutFulfillMapper.map(planningOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$10(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderFulfillmentResponse planningModifyOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutFulfillmentMapper.map(planningModifyOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$2(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderFulfillmentResponse planningModifyOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutFulfillmentMapper.map(planningModifyOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$4(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningOrderFulfillmentResponse planningOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutFulfillMapper.map(planningOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$6(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderFulfillmentResponse planningModifyOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutFulfillmentMapper.map(planningModifyOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningOrderFulfillmentResponseDomainModel fulfill$lambda$0$8(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningOrderFulfillmentResponse planningOrderFulfillmentResponse) {
        Intrinsics.checkNotNullParameter(planningOrderFulfillmentResponse, "it");
        return (PlanningOrderFulfillmentResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutFulfillMapper.map(planningOrderFulfillmentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$0(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningCheckoutResponse planningCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutInitializeMapper.map(planningCheckoutResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$10(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderCheckoutResponse planningModifyOrderCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutInitializeMapper.map(planningModifyOrderCheckoutResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$2(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderCheckoutResponse planningModifyOrderCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutInitializeMapper.map(planningModifyOrderCheckoutResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$4(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningCheckoutResponse planningCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutInitializeMapper.map(planningCheckoutResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$6(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningModifyOrderCheckoutResponse planningModifyOrderCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningModifyOrderCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapModificationCheckoutInitializeMapper.map(planningModifyOrderCheckoutResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanningCheckoutResponseDomainModel initialize$lambda$0$8(UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl, PlanningCheckoutResponse planningCheckoutResponse) {
        Intrinsics.checkNotNullParameter(planningCheckoutResponse, "it");
        return (PlanningCheckoutResponseDomainModel) ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl.mapPamCheckoutInitializeMapper.map(planningCheckoutResponse);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase
    @Nullable
    public Object fulfill(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull OrionPamNewRelicReporter.ReportData reportData, @NotNull p0 p0Var, @NotNull Continuation<? super Result<PlanningOrderFulfillmentResponseDomainModel>> continuation) {
        PlanningOrderFulfillmentResponseDomainModel planningOrderFulfillmentResponseDomainModel;
        OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.FULFILL;
        o oVar = this.crashHelper;
        try {
            this.newRelicReporter.reportEvent(attributeType, "Start Fulfill", reportData, p0Var);
            PamTransactionFlowType flowType = this.pamFlowTypeRepository.getFlowType();
            PamTransactionFlowType.Flow flow = flowType.getFlow();
            int i = flow == null ? -1 : WhenMappings.$EnumSwitchMapping$1[flow.ordinal()];
            if (i == 1) {
                PamTransactionFlowType.Action action = flowType.getAction();
                int i2 = action == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
                if (i2 == 1) {
                    try {
                        Object map = ResultKt.map(this.apiClient.planningPurchaseOrderResource().planningFulfillCheckout(new PlanningFulfillCheckoutPayload(new PlanningOrderFulfillmentRequest(str, str2, str3))), new Function1() { // from class: q00.i
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$0(this.a, (PlanningOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map;
                    } catch (Exception e) {
                        e.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e, reportData, p0Var);
                        throw e;
                    }
                } else {
                    if (i2 != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map2 = ResultKt.map(this.apiClient.planningPurchaseModificationILLResource().modifyPurchaseFulfillCheckout(new ModifyPurchaseILLFulfillCheckoutPayload(new PlanningModifyOrderFulfillmentRequest(str, new PaymentDetails(str2, str3)))), new Function1() { // from class: q00.j
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$2(this.a, (PlanningModifyOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map2;
                    } catch (Exception e2) {
                        e2.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e2, reportData, p0Var);
                        throw e2;
                    }
                }
            } else if (i == 2) {
                PamTransactionFlowType.Action action2 = flowType.getAction();
                int i3 = action2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action2.ordinal()];
                if (i3 == 1) {
                    try {
                        Object map3 = ResultKt.map(this.apiClient.planningPurchaseOrderResource().planningFulfillCheckout(new PlanningFulfillCheckoutPayload(new PlanningOrderFulfillmentRequest(str, str2, str3))), new Function1() { // from class: q00.k
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$4(this.a, (PlanningOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map3;
                    } catch (Exception e3) {
                        e3.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e3, reportData, p0Var);
                        throw e3;
                    }
                } else {
                    if (i3 != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map4 = ResultKt.map(this.apiClient.planningPurchaseModificationGLLResource().modifyPurchaseFulfillCheckout(new ModifyPurchaseGLLFulfillCheckoutPayload(new PlanningModifyOrderFulfillmentRequest(str, new PaymentDetails(str2, str3)))), new Function1() { // from class: q00.l
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$6(this.a, (PlanningModifyOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map4;
                    } catch (Exception e4) {
                        e4.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e4, reportData, p0Var);
                        throw e4;
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("Flow is null");
                }
                PamTransactionFlowType.Action action3 = flowType.getAction();
                int i4 = action3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action3.ordinal()];
                if (i4 == 1) {
                    try {
                        Object map5 = ResultKt.map(this.apiClient.planningPurchaseUltimateOrderResource().fulfillCheckout(new FulfillCheckoutPayload(new PlanningOrderFulfillmentRequest(str, str2, str3))), new Function1() { // from class: q00.b
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$8(this.a, (PlanningOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map5;
                    } catch (Exception e5) {
                        e5.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e5, reportData, p0Var);
                        throw e5;
                    }
                } else {
                    if (i4 != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map6 = ResultKt.map(this.apiClient.planningPurchaseModificationPremierOrderResource().modifyPurchaseFulfillCheckout(new ModifyPurchaseFulfillCheckoutPayload(new PlanningModifyOrderFulfillmentRequest(str, new PaymentDetails(str2, str3)))), new Function1() { // from class: q00.c
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.fulfill$lambda$0$10(this.a, (PlanningModifyOrderFulfillmentResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill succeeded", reportData, p0Var);
                        planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) map6;
                    } catch (Exception e6) {
                        e6.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Fulfill failed with error: " + e6, reportData, p0Var);
                        throw e6;
                    }
                }
            }
            return new Result.Success(planningOrderFulfillmentResponseDomainModel);
        } catch (Exception e7) {
            oVar.recordHandledException(e7);
            return new Result.Failure(e7);
        }
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase
    @Nullable
    public Object initialize(@NotNull String str, @NotNull OrionPamNewRelicReporter.ReportData reportData, @NotNull p0 p0Var, @NotNull Continuation<? super Result<PlanningCheckoutResponseDomainModel>> continuation) {
        PlanningCheckoutResponseDomainModel planningCheckoutResponseDomainModel;
        OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.INITIALIZE;
        o oVar = this.crashHelper;
        try {
            this.newRelicReporter.reportEvent(attributeType, "Start OneClick Flow", reportData, p0Var);
            PamTransactionFlowType flowType = this.pamFlowTypeRepository.getFlowType();
            PamTransactionFlowType.Flow flow = flowType.getFlow();
            int i = -1;
            int i2 = flow == null ? -1 : WhenMappings.$EnumSwitchMapping$1[flow.ordinal()];
            if (i2 == 1) {
                PamTransactionFlowType.Action action = flowType.getAction();
                if (action != null) {
                    i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
                }
                if (i == 1) {
                    try {
                        Object map = ResultKt.map(this.apiClient.planningPurchaseOrderResource().planningInitializeCheckout(new PlanningInitializeCheckoutPayload(new PlanningOrderCheckoutRequest(str))), new Function1() { // from class: q00.a
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$0(this.a, (PlanningCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "OneClick has initialized", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map;
                    } catch (Exception e) {
                        e.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e, reportData, p0Var);
                        throw e;
                    }
                } else {
                    if (i != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map2 = ResultKt.map(this.apiClient.planningPurchaseModificationILLResource().modifyPurchaseInitializeCheckout(new ModifyPurchaseILLInitializeCheckoutPayload(new PlanningModifyOrderCheckoutRequest(str))), new Function1() { // from class: q00.d
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$2(this.a, (PlanningModifyOrderCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "OneClick has initialized", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map2;
                    } catch (Exception e2) {
                        e2.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e2, reportData, p0Var);
                        throw e2;
                    }
                }
            } else if (i2 == 2) {
                PamTransactionFlowType.Action action2 = flowType.getAction();
                if (action2 != null) {
                    i = WhenMappings.$EnumSwitchMapping$0[action2.ordinal()];
                }
                if (i == 1) {
                    try {
                        Object map3 = ResultKt.map(this.apiClient.planningPurchaseOrderResource().planningInitializeCheckout(new PlanningInitializeCheckoutPayload(new PlanningOrderCheckoutRequest(str))), new Function1() { // from class: q00.e
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$4(this.a, (PlanningCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "OneClick has initialized", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map3;
                    } catch (Exception e3) {
                        e3.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e3, reportData, p0Var);
                        throw e3;
                    }
                } else {
                    if (i != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map4 = ResultKt.map(this.apiClient.planningPurchaseModificationGLLResource().modifyPurchaseInitializeCheckout(new ModifyPurchaseGLLInitializeCheckoutPayload(new PlanningModifyOrderCheckoutRequest(str))), new Function1() { // from class: q00.f
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$6(this.a, (PlanningModifyOrderCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "OneClick has initialized", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map4;
                    } catch (Exception e4) {
                        e4.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e4, reportData, p0Var);
                        throw e4;
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalArgumentException("Flow is null");
                }
                PamTransactionFlowType.Action action3 = flowType.getAction();
                if (action3 != null) {
                    i = WhenMappings.$EnumSwitchMapping$0[action3.ordinal()];
                }
                if (i == 1) {
                    try {
                        Object map5 = ResultKt.map(this.apiClient.planningPurchaseUltimateOrderResource().initializeCheckout(new InitializeCheckoutPayload(new PlanningOrderCheckoutRequest(str))), new Function1() { // from class: q00.g
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$8(this.a, (PlanningCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Start OneClick Flow", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map5;
                    } catch (Exception e5) {
                        e5.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e5, reportData, p0Var);
                        throw e5;
                    }
                } else {
                    if (i != 2) {
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: Action is " + flowType.getAction(), reportData, p0Var);
                        throw new IllegalArgumentException("Action is " + flowType.getAction());
                    }
                    try {
                        Object map6 = ResultKt.map(this.apiClient.planningPurchaseModificationPremierOrderResource().modifyPurchaseInitializeCheckout(new ModifyPurchaseInitializeCheckoutPayload(new PlanningModifyOrderCheckoutRequest(str))), new Function1() { // from class: q00.h
                            public final Object invoke(Object obj) {
                                return UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl.initialize$lambda$0$10(this.a, (PlanningModifyOrderCheckoutResponse) obj);
                            }
                        });
                        this.newRelicReporter.reportEvent(attributeType, "Start OneClick Flow", reportData, p0Var);
                        planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) map6;
                    } catch (Exception e6) {
                        e6.toString();
                        this.newRelicReporter.reportEvent(attributeType, "Sequence failed with error: " + e6, reportData, p0Var);
                        throw e6;
                    }
                }
            }
            return new Result.Success(planningCheckoutResponseDomainModel);
        } catch (Exception e7) {
            oVar.recordHandledException(e7);
            return new Result.Failure(e7);
        }
    }
}
