package com.disney.wdpro.recommender.core;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\tH\u0097@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCacheImpl;", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCache;", RecommenderConstants.PREFERENCES_DOCUMENT, "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "getOnboardingSelectedDate", "", "setOnboardingSelectedDate", "", "date", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeSelectedDate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderOnboardingPassthroughParamsCacheImpl implements RecommenderOnboardingPassthroughParamsCache {

    @NotNull
    public static final String ONBOARDING_SELECTED_DATE = "onboarding_selected_date";

    @NotNull
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    @Inject
    public RecommenderOnboardingPassthroughParamsCacheImpl(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, RecommenderConstants.PREFERENCES_DOCUMENT);
        this.preferences = sharedPreferences;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCache
    @Nullable
    public String getOnboardingSelectedDate() {
        return this.preferences.getString(ONBOARDING_SELECTED_DATE, null);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCache
    @SuppressLint({"ApplySharedPref"})
    @Nullable
    public Object removeSelectedDate(@NotNull Continuation<? super Unit> continuation) {
        this.preferences.edit().remove(ONBOARDING_SELECTED_DATE).commit();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCache
    @SuppressLint({"ApplySharedPref"})
    @Nullable
    public Object setOnboardingSelectedDate(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        this.preferences.edit().putString(ONBOARDING_SELECTED_DATE, str).commit();
        return Unit.INSTANCE;
    }
}
