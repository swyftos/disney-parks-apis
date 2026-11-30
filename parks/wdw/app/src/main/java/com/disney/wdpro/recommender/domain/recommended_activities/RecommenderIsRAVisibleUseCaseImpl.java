package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderMaxRACardDisplayImpressionsConfig;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.StringUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096B¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCaseImpl;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "raInteractionRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "maxRACardDisplayImpressionsData", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;Lcom/disney/wdpro/analytics/o;)V", "Ljava/time/LocalDate;", "itineraryDate", "", "considerInteractions", "", RecommenderThemerConstants.TYPE, "invoke", "(Ljava/time/LocalDate;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderIsRAVisibleUseCaseImpl implements RecommenderIsRAVisibleUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @Nullable
    private final RecommenderMaxRACardDisplayImpressionsConfig maxRACardDisplayImpressionsData;

    @NotNull
    private final RecommenderRAInteractionRepository raInteractionRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCaseImpl$invoke$2", f = "RecommenderIsRAVisibleUseCase.kt", i = {0, 1, 1, 1, 2, 2}, l = {32, 51, PriorityOrderConstantsGenieCards.NON_STANDARD_ADR_AGSR_MULTIPLE_EXP_ORDER_LEVEL}, m = "invokeSuspend", n = {"currentLoggedInGuestSwid", "currentLoggedInGuestSwid", "lastInteraction", "maxImpressions", "currentLoggedInGuestSwid", "lastInteraction"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderIsRAVisibleUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderIsRAVisibleUseCase.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCaseImpl$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n295#2,2:74\n*S KotlinDebug\n*F\n+ 1 RecommenderIsRAVisibleUseCase.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCaseImpl$invoke$2\n*L\n42#1:74,2\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ boolean $considerInteractions;
        final /* synthetic */ LocalDate $itineraryDate;
        final /* synthetic */ String $type;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocalDate localDate, String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$itineraryDate = localDate;
            this.$type = str;
            this.$considerInteractions = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderIsRAVisibleUseCaseImpl.this.new AnonymousClass2(this.$itineraryDate, this.$type, this.$considerInteractions, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0121, code lost:
        
            if (r3.save(r5, r18) == r1) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0153, code lost:
        
            if (r2.save(r8, r18) == r1) goto L64;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String loggedInUserSwid;
            Object objMo309getBWLJW6A;
            int maxImpressions;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    loggedInUserSwid = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo309getBWLJW6A = ((Result) obj).unbox-impl();
                } else {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                z = true;
                return Boxing.boxBoolean(z);
            }
            ResultKt.throwOnFailure(obj);
            loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(RecommenderIsRAVisibleUseCaseImpl.this.authenticationManager);
            if (loggedInUserSwid == null) {
                return Boxing.boxBoolean(false);
            }
            RecommenderRAInteractionRepository recommenderRAInteractionRepository = RecommenderIsRAVisibleUseCaseImpl.this.raInteractionRepository;
            LocalDate localDate = this.$itineraryDate;
            String str = this.$type;
            this.L$0 = loggedInUserSwid;
            this.label = 1;
            objMo309getBWLJW6A = recommenderRAInteractionRepository.mo309getBWLJW6A(loggedInUserSwid, localDate, str, this);
            if (objMo309getBWLJW6A != coroutine_suspended) {
            }
            return coroutine_suspended;
            String str2 = loggedInUserSwid;
            RecommenderIsRAVisibleUseCaseImpl recommenderIsRAVisibleUseCaseImpl = RecommenderIsRAVisibleUseCaseImpl.this;
            Throwable th = Result.exceptionOrNull-impl(objMo309getBWLJW6A);
            if (th != null) {
                if (th instanceof Exception) {
                    recommenderIsRAVisibleUseCaseImpl.crashHelper.recordHandledException((Exception) th);
                } else {
                    recommenderIsRAVisibleUseCaseImpl.crashHelper.recordHandledException(new Exception(th));
                }
                return Boxing.boxBoolean(false);
            }
            Object obj2 = null;
            if (Result.isFailure-impl(objMo309getBWLJW6A)) {
                objMo309getBWLJW6A = null;
            }
            RecommenderRAInteraction recommenderRAInteraction = (RecommenderRAInteraction) objMo309getBWLJW6A;
            Objects.toString(recommenderRAInteraction);
            if (recommenderRAInteraction == null) {
                RecommenderRAInteractionRepository recommenderRAInteractionRepository2 = RecommenderIsRAVisibleUseCaseImpl.this.raInteractionRepository;
                RecommenderRAInteraction recommenderRAInteraction2 = new RecommenderRAInteraction(str2, this.$itineraryDate, this.$considerInteractions ? 1 : 0, false, this.$type);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderRAInteraction);
                this.label = 3;
            } else if (this.$considerInteractions) {
                if (RecommenderIsRAVisibleUseCaseImpl.this.maxRACardDisplayImpressionsData != null) {
                    List<RecommenderMaxRACardDisplayImpressionsConfig.MaxRACardDisplayImpressionsValues> values = RecommenderIsRAVisibleUseCaseImpl.this.maxRACardDisplayImpressionsData.getValues();
                    String str3 = this.$type;
                    for (Object obj3 : values) {
                        RecommenderMaxRACardDisplayImpressionsConfig.MaxRACardDisplayImpressionsValues maxRACardDisplayImpressionsValues = (RecommenderMaxRACardDisplayImpressionsConfig.MaxRACardDisplayImpressionsValues) obj3;
                        String type = maxRACardDisplayImpressionsValues.getType();
                        if (Intrinsics.areEqual(type != null ? StringUtils.getRACardType(type, maxRACardDisplayImpressionsValues.getOnboardingActivityType()) : null, str3)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    RecommenderMaxRACardDisplayImpressionsConfig.MaxRACardDisplayImpressionsValues maxRACardDisplayImpressionsValues2 = (RecommenderMaxRACardDisplayImpressionsConfig.MaxRACardDisplayImpressionsValues) obj2;
                    if (maxRACardDisplayImpressionsValues2 != null) {
                        maxImpressions = maxRACardDisplayImpressionsValues2.getMaxImpressions();
                    } else {
                        maxImpressions = 0;
                    }
                } else {
                    maxImpressions = 0;
                }
                if (!recommenderRAInteraction.getRemovedByUser() && recommenderRAInteraction.getInteractionCount() <= maxImpressions) {
                    RecommenderRAInteractionRepository recommenderRAInteractionRepository3 = RecommenderIsRAVisibleUseCaseImpl.this.raInteractionRepository;
                    RecommenderRAInteraction recommenderRAInteractionCopy$default = RecommenderRAInteraction.copy$default(recommenderRAInteraction, null, null, recommenderRAInteraction.getInteractionCount() + 1, false, null, 27, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(recommenderRAInteraction);
                    this.I$0 = maxImpressions;
                    this.label = 2;
                }
            } else if (!recommenderRAInteraction.getRemovedByUser()) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderIsRAVisibleUseCaseImpl(@NotNull RecommenderRAInteractionRepository recommenderRAInteractionRepository, @NotNull AuthenticationManager authenticationManager, @Nullable RecommenderMaxRACardDisplayImpressionsConfig recommenderMaxRACardDisplayImpressionsConfig, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(recommenderRAInteractionRepository, "raInteractionRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.raInteractionRepository = recommenderRAInteractionRepository;
        this.authenticationManager = authenticationManager;
        this.maxRACardDisplayImpressionsData = recommenderMaxRACardDisplayImpressionsConfig;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase
    @Nullable
    public Object invoke(@NotNull LocalDate localDate, boolean z, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(g1.b(), new AnonymousClass2(localDate, str, z, null), continuation);
    }
}
