package com.disney.wdpro.recommender.domain.recommended_activities;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.di.genie_day.recommended_activities.RecommenderGsonInstance;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.List;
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
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012H\u0002J0\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository;", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)V", "listTypeToken", "com/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$listTypeToken$1", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$listTypeToken$1;", "getAll", "Lkotlin/Result;", "", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;", "getAll-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllInteractions", "", "", "get", "swid", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "get-BWLJW6A", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "interaction", "(Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class RecommenderSharedPreferencesRAInteractionRepository implements RecommenderRAInteractionRepository {

    @NotNull
    private static final String RECOMMENDER_RA_INTERACTION_KEY = "RECOMMENDER_RA_INTERACTION_KEY";

    @NotNull
    private final Gson gson;

    @NotNull
    private final RecommenderSharedPreferencesRAInteractionRepository$listTypeToken$1 listTypeToken;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$clear$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$clear$2", f = "RecommenderRAInteractionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderRAInteractionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRAInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$clear$2\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,64:1\n45#2,8:65\n*S KotlinDebug\n*F\n+ 1 RecommenderRAInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$clear$2\n*L\n55#1:65,8\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderSharedPreferencesRAInteractionRepository.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SharedPreferences.Editor editorEdit = RecommenderSharedPreferencesRAInteractionRepository.this.sharedPreferences.edit();
            editorEdit.remove(RecommenderSharedPreferencesRAInteractionRepository.RECOMMENDER_RA_INTERACTION_KEY);
            editorEdit.commit();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$save$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository", f = "RecommenderRAInteractionRepository.kt", i = {0, 0}, l = {44}, m = "save", n = {"interaction", "$i$a$-runCatching-RecommenderSharedPreferencesRAInteractionRepository$save$2"}, s = {"L$0", "I$0"}, v = 1)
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
            return RecommenderSharedPreferencesRAInteractionRepository.this.save(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$listTypeToken$1] */
    @Inject
    public RecommenderSharedPreferencesRAInteractionRepository(@NotNull SharedPreferences sharedPreferences, @RecommenderGsonInstance @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
        this.listTypeToken = new TypeToken<Map<String, ? extends RecommenderRAInteraction>>() { // from class: com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$listTypeToken$1
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, RecommenderRAInteraction> getAllInteractions() {
        String string = this.sharedPreferences.getString(RECOMMENDER_RA_INTERACTION_KEY, null);
        Gson gson = this.gson;
        Type type = getType();
        return (Map) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
    }

    @Override // com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRAInteractionRepository
    @Nullable
    public Object clear(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.b(), new AnonymousClass2(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRAInteractionRepository
    @Nullable
    /* JADX INFO: renamed from: get-BWLJW6A */
    public Object mo309getBWLJW6A(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, @NotNull Continuation<? super Result<RecommenderRAInteraction>> continuation) {
        RecommenderSharedPreferencesRAInteractionRepository$get$1 recommenderSharedPreferencesRAInteractionRepository$get$1;
        if (continuation instanceof RecommenderSharedPreferencesRAInteractionRepository$get$1) {
            recommenderSharedPreferencesRAInteractionRepository$get$1 = (RecommenderSharedPreferencesRAInteractionRepository$get$1) continuation;
            int i = recommenderSharedPreferencesRAInteractionRepository$get$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderSharedPreferencesRAInteractionRepository$get$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderSharedPreferencesRAInteractionRepository$get$1 = new RecommenderSharedPreferencesRAInteractionRepository$get$1(this, continuation);
            }
        } else {
            recommenderSharedPreferencesRAInteractionRepository$get$1 = new RecommenderSharedPreferencesRAInteractionRepository$get$1(this, continuation);
        }
        Object objG = recommenderSharedPreferencesRAInteractionRepository$get$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderSharedPreferencesRAInteractionRepository$get$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                RecommenderSharedPreferencesRAInteractionRepository$get$2$1 recommenderSharedPreferencesRAInteractionRepository$get$2$1 = new RecommenderSharedPreferencesRAInteractionRepository$get$2$1(this, str, localDate, str2, null);
                recommenderSharedPreferencesRAInteractionRepository$get$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                recommenderSharedPreferencesRAInteractionRepository$get$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
                recommenderSharedPreferencesRAInteractionRepository$get$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                recommenderSharedPreferencesRAInteractionRepository$get$1.I$0 = 0;
                recommenderSharedPreferencesRAInteractionRepository$get$1.label = 1;
                objG = i.g(l0VarB, recommenderSharedPreferencesRAInteractionRepository$get$2$1, recommenderSharedPreferencesRAInteractionRepository$get$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((RecommenderRAInteraction) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRAInteractionRepository
    @Nullable
    /* JADX INFO: renamed from: getAll-IoAF18A */
    public Object mo310getAllIoAF18A(@NotNull Continuation<? super Result<? extends List<RecommenderRAInteraction>>> continuation) {
        RecommenderSharedPreferencesRAInteractionRepository$getAll$1 recommenderSharedPreferencesRAInteractionRepository$getAll$1;
        if (continuation instanceof RecommenderSharedPreferencesRAInteractionRepository$getAll$1) {
            recommenderSharedPreferencesRAInteractionRepository$getAll$1 = (RecommenderSharedPreferencesRAInteractionRepository$getAll$1) continuation;
            int i = recommenderSharedPreferencesRAInteractionRepository$getAll$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderSharedPreferencesRAInteractionRepository$getAll$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderSharedPreferencesRAInteractionRepository$getAll$1 = new RecommenderSharedPreferencesRAInteractionRepository$getAll$1(this, continuation);
            }
        } else {
            recommenderSharedPreferencesRAInteractionRepository$getAll$1 = new RecommenderSharedPreferencesRAInteractionRepository$getAll$1(this, continuation);
        }
        Object objG = recommenderSharedPreferencesRAInteractionRepository$getAll$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderSharedPreferencesRAInteractionRepository$getAll$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1 recommenderSharedPreferencesRAInteractionRepository$getAll$2$1 = new RecommenderSharedPreferencesRAInteractionRepository$getAll$2$1(this, null);
                recommenderSharedPreferencesRAInteractionRepository$getAll$1.I$0 = 0;
                recommenderSharedPreferencesRAInteractionRepository$getAll$1.label = 1;
                objG = i.g(l0VarB, recommenderSharedPreferencesRAInteractionRepository$getAll$2$1, recommenderSharedPreferencesRAInteractionRepository$getAll$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((List) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRAInteractionRepository
    @Nullable
    public Object save(@NotNull RecommenderRAInteraction recommenderRAInteraction, @NotNull Continuation<? super Unit> continuation) {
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
                RecommenderSharedPreferencesRAInteractionRepository$save$2$1 recommenderSharedPreferencesRAInteractionRepository$save$2$1 = new RecommenderSharedPreferencesRAInteractionRepository$save$2$1(this, recommenderRAInteraction, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderRAInteraction);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (i.g(l0VarB, recommenderSharedPreferencesRAInteractionRepository$save$2$1, anonymousClass1) == coroutine_suspended) {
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
