package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.AllOrionParkEligibilityGuests;
import com.disney.wdpro.ma.support.core.result.Result;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00160\nj\b\u0012\u0004\u0012\u00020\u0016`\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/analytics/o;)V", "", "json", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "decodeAllGuests", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "guests", "", "saveGuests", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;)V", "dateTime", "saveSelectionTime", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardEligibilityGuestsCache;", "cache", "saveEligibilityGuests", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardEligibilityGuestsCache;)V", "getEligibilityGuestsCache", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/analytics/o;", "ORION_ELIGIBILITY_GUESTS_ID", "Ljava/lang/String;", "ORION_ELIGIBILITY_GUESTS_TIME", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionEligibilityGuestsCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibilityGuestsCacheHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,72:1\n27#2,5:73\n27#2,5:78\n62#3,2:83\n*S KotlinDebug\n*F\n+ 1 OrionEligibilityGuestsCacheHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper\n*L\n49#1:73,5\n55#1:78,5\n57#1:83,2\n*E\n"})
public final class OrionEligibilityGuestsCacheHelper {

    @NotNull
    private final String ORION_ELIGIBILITY_GUESTS_ID;

    @NotNull
    private final String ORION_ELIGIBILITY_GUESTS_TIME;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public OrionEligibilityGuestsCacheHelper(@OrionPreferences @NotNull SharedPreferences sharedPreferences, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sharedPreferences = sharedPreferences;
        this.crashHelper = oVar;
        this.ORION_ELIGIBILITY_GUESTS_ID = "ORION_ELIGIBILITY_GUESTS_ID";
        this.ORION_ELIGIBILITY_GUESTS_TIME = "ORION_ELIGIBILITY_GUESTS_TIME";
    }

    private final Result<AllOrionParkEligibilityGuests> decodeAllGuests(String json) {
        o oVar = this.crashHelper;
        try {
            return new Result.Success((AllOrionParkEligibilityGuests) GsonInstrumentation.fromJson(new Gson(), json, AllOrionParkEligibilityGuests.class));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    private final void saveGuests(AllOrionParkEligibilityGuests guests) {
        Result.Success failure;
        o oVar = this.crashHelper;
        try {
            failure = new Result.Success(GsonInstrumentation.toJson(new Gson(), guests));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        if (failure instanceof Result.Success) {
            this.sharedPreferences.edit().putString(this.ORION_ELIGIBILITY_GUESTS_ID, (String) failure.getData()).apply();
        }
    }

    private final void saveSelectionTime(String dateTime) {
        this.sharedPreferences.edit().putString(this.ORION_ELIGIBILITY_GUESTS_TIME, dateTime).apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Result<OrionTipBoardEligibilityGuestsCache> getEligibilityGuestsCache() throws NoWhenBranchMatchedException {
        String string = this.sharedPreferences.getString(this.ORION_ELIGIBILITY_GUESTS_ID, "");
        if (string == null) {
            string = "";
        }
        String string2 = this.sharedPreferences.getString(this.ORION_ELIGIBILITY_GUESTS_TIME, "");
        String str = string2 != null ? string2 : "";
        Result.Success successDecodeAllGuests = decodeAllGuests(string);
        if (successDecodeAllGuests instanceof Result.Success) {
            return new Result.Success(new OrionTipBoardEligibilityGuestsCache.Builder(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).localDateTime(str).guests((AllOrionParkEligibilityGuests) successDecodeAllGuests.getData()).build());
        }
        if (successDecodeAllGuests instanceof Result.Failure) {
            return successDecodeAllGuests;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void saveEligibilityGuests(@NotNull OrionTipBoardEligibilityGuestsCache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        saveGuests(cache.getGuests());
        saveSelectionTime(cache.getLocalDateTime());
    }
}
