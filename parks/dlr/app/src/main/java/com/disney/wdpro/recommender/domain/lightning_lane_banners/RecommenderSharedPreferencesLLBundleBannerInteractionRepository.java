package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.di.genie_day.recommended_activities.RecommenderGsonInstance;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\t\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0002J0\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)V", "listTypeToken", "com/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository$listTypeToken$1", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository$listTypeToken$1;", "getAllInteractions", "", "", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;", "get", "Lkotlin/Result;", "swid", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "get-BWLJW6A", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "interaction", "(Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class RecommenderSharedPreferencesLLBundleBannerInteractionRepository implements RecommenderLLBundleBannerInteractionRepository {

    @NotNull
    private static final String RECOMMENDER_LL_BUNDLE_BANNER_INTERACTION_KEY = "RECOMMENDER_LL_BUNDLE_BANNER_INTERACTION_KEY";

    @NotNull
    private final Gson gson;

    @NotNull
    private final RecommenderSharedPreferencesLLBundleBannerInteractionRepository$listTypeToken$1 listTypeToken;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$clear$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$clear$2", f = "RecommenderLLBundleBannerInteractionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderLLBundleBannerInteractionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderLLBundleBannerInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository$clear$2\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,60:1\n45#2,8:61\n*S KotlinDebug\n*F\n+ 1 RecommenderLLBundleBannerInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderSharedPreferencesLLBundleBannerInteractionRepository$clear$2\n*L\n51#1:61,8\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderSharedPreferencesLLBundleBannerInteractionRepository.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SharedPreferences.Editor editorEdit = RecommenderSharedPreferencesLLBundleBannerInteractionRepository.this.sharedPreferences.edit();
            editorEdit.remove(RecommenderSharedPreferencesLLBundleBannerInteractionRepository.RECOMMENDER_LL_BUNDLE_BANNER_INTERACTION_KEY);
            editorEdit.commit();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$save$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository", f = "RecommenderLLBundleBannerInteractionRepository.kt", i = {0, 0}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_MULTIPLE_EXP_ORDER_LEVEL}, m = "save", n = {"interaction", "$i$a$-runCatching-RecommenderSharedPreferencesLLBundleBannerInteractionRepository$save$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderSharedPreferencesLLBundleBannerInteractionRepository.this.save(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$listTypeToken$1] */
    @Inject
    public RecommenderSharedPreferencesLLBundleBannerInteractionRepository(@NotNull SharedPreferences sharedPreferences, @RecommenderGsonInstance @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
        this.listTypeToken = new TypeToken<Map<String, ? extends RecommenderLLBundleBannerInteraction>>() { // from class: com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderSharedPreferencesLLBundleBannerInteractionRepository$listTypeToken$1
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, RecommenderLLBundleBannerInteraction> getAllInteractions() {
        String string = this.sharedPreferences.getString(RECOMMENDER_LL_BUNDLE_BANNER_INTERACTION_KEY, null);
        Gson gson = this.gson;
        Type type = getType();
        return (Map) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
    }

    @Override // com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBundleBannerInteractionRepository
    @Nullable
    public Object clear(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.b(), new AnonymousClass2(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBundleBannerInteractionRepository
    @Nullable
    /* JADX INFO: renamed from: get-BWLJW6A */
    public Object mo295getBWLJW6A(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, @NotNull Continuation<? super Result<RecommenderLLBundleBannerInteraction>> continuation) {
        RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1 recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1;
        if (continuation instanceof RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1) {
            recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1 = (RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1) continuation;
            int i = recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1 = new RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1(this, continuation);
            }
        } else {
            recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1 = new RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1(this, continuation);
        }
        Object objG = recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1 recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1 = new RecommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1(this, str, localDate, str2, null);
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.I$0 = 0;
                recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1.label = 1;
                objG = i.g(l0VarB, recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$2$1, recommenderSharedPreferencesLLBundleBannerInteractionRepository$get$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((RecommenderLLBundleBannerInteraction) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBundleBannerInteractionRepository
    @Nullable
    public Object save(@NotNull RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                RecommenderSharedPreferencesLLBundleBannerInteractionRepository$save$2$1 recommenderSharedPreferencesLLBundleBannerInteractionRepository$save$2$1 = new RecommenderSharedPreferencesLLBundleBannerInteractionRepository$save$2$1(this, recommenderLLBundleBannerInteraction, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderLLBundleBannerInteraction);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (i.g(l0VarB, recommenderSharedPreferencesLLBundleBannerInteractionRepository$save$2$1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
