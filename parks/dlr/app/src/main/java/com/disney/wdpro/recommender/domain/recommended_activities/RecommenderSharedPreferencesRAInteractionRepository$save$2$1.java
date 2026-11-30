package com.disney.wdpro.recommender.domain.recommended_activities;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.recommended_activities.RecommenderSharedPreferencesRAInteractionRepository$save$2$1", f = "RecommenderRAInteractionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@Instrumented
@SourceDebugExtension({"SMAP\nRecommenderRAInteractionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRAInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$save$2$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,64:1\n45#2,8:65\n*S KotlinDebug\n*F\n+ 1 RecommenderRAInteractionRepository.kt\ncom/disney/wdpro/recommender/domain/recommended_activities/RecommenderSharedPreferencesRAInteractionRepository$save$2$1\n*L\n47#1:65,8\n*E\n"})
final class RecommenderSharedPreferencesRAInteractionRepository$save$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecommenderRAInteraction $interaction;
    int label;
    final /* synthetic */ RecommenderSharedPreferencesRAInteractionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderSharedPreferencesRAInteractionRepository$save$2$1(RecommenderSharedPreferencesRAInteractionRepository recommenderSharedPreferencesRAInteractionRepository, RecommenderRAInteraction recommenderRAInteraction, Continuation<? super RecommenderSharedPreferencesRAInteractionRepository$save$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderSharedPreferencesRAInteractionRepository;
        this.$interaction = recommenderRAInteraction;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderSharedPreferencesRAInteractionRepository$save$2$1(this.this$0, this.$interaction, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Map linkedHashMap;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Map allInteractions = this.this$0.getAllInteractions();
        if (allInteractions == null || (linkedHashMap = MapsKt.toMutableMap(allInteractions)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap.put(this.$interaction.getSwid() + this.$interaction.getItineraryDate() + this.$interaction.getType(), this.$interaction);
        SharedPreferences sharedPreferences = this.this$0.sharedPreferences;
        RecommenderSharedPreferencesRAInteractionRepository recommenderSharedPreferencesRAInteractionRepository = this.this$0;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Gson gson = recommenderSharedPreferencesRAInteractionRepository.gson;
        editorEdit.putString("RECOMMENDER_RA_INTERACTION_KEY", gson == null ? gson.toJson(linkedHashMap) : GsonInstrumentation.toJson(gson, linkedHashMap));
        editorEdit.commit();
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
