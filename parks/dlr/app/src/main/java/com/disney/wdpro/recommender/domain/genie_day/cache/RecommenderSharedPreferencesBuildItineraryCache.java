package com.disney.wdpro.recommender.domain.genie_day.cache;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderSharedPreferencesBuildItineraryCache;", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderBuildItineraryCache;", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)V", "save", "", "swid", "", "itineraryDate", "myDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderMyDayCacheData;", "get-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class RecommenderSharedPreferencesBuildItineraryCache implements RecommenderBuildItineraryCache {

    @NotNull
    private static final String REC_BUILD_ITINERARY_CACHE = "recommenderItineraryCache";

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public RecommenderSharedPreferencesBuildItineraryCache(@NotNull SharedPreferences sharedPreferences, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache
    @Nullable
    public Object clear(@NotNull Continuation<? super Unit> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            this.sharedPreferences.edit().remove("recommenderItineraryCache").apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache
    @Nullable
    /* JADX INFO: renamed from: get-IoAF18A */
    public Object mo264getIoAF18A(@NotNull Continuation<? super Result<RecommenderMyDayCacheData>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            String string = this.sharedPreferences.getString("recommenderItineraryCache", null);
            Gson gson = this.gson;
            return Result.constructor-impl((RecommenderMyDayCacheData) (gson == null ? gson.fromJson(string, RecommenderMyDayCacheData.class) : GsonInstrumentation.fromJson(gson, string, RecommenderMyDayCacheData.class)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.cache.RecommenderBuildItineraryCache
    @Nullable
    public Object save(@NotNull String str, @NotNull String str2, @NotNull RecommenderGenieDay recommenderGenieDay, @NotNull Continuation<? super Unit> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            String str3 = LocalDateTime.now().format(DateTimeFormatter.ofPattern(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            RecommenderMyDayCacheData recommenderMyDayCacheData = new RecommenderMyDayCacheData(str, str3, str2, recommenderGenieDay);
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            Gson gson = this.gson;
            editorEdit.putString("recommenderItineraryCache", gson == null ? gson.toJson(recommenderMyDayCacheData) : GsonInstrumentation.toJson(gson, recommenderMyDayCacheData)).apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
