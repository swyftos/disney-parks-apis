package com.disney.wdpro.recommender.core.manager.dashboard.helper;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/commons/x;)V", "", "maxCacheTimeout", "", "userSwid", "", "useCachedResponse", "(ILjava/lang/String;)Z", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "itineraryResponse", "", "saveGetHomeTileResponseToSharedPreferences", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/commons/x;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class RecommenderHomeTileInfoHelper {

    @NotNull
    private static final String LETTER_T = "T";

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderHomeTileInfoHelper(@NotNull SharedPreferences sharedPreferences, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.sharedPreferences = sharedPreferences;
        this.time = xVar;
    }

    public final void saveGetHomeTileResponseToSharedPreferences(@NotNull V1ItineraryResponse itineraryResponse, @NotNull String userSwid) {
        Intrinsics.checkNotNullParameter(itineraryResponse, "itineraryResponse");
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        String json = GsonInstrumentation.toJson(new Gson(), itineraryResponse);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(this.time.F());
        String str = simpleDateFormat.format(this.time.i().getTime());
        this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_HOME_TILE_CACHE, json).apply();
        this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_HOME_TILE_DATE, str).apply();
        this.sharedPreferences.edit().putString(RecommenderConstants.REC_GET_HOME_TILE_USER, userSwid).apply();
    }

    public final boolean useCachedResponse(int maxCacheTimeout, @Nullable String userSwid) {
        Date date;
        if (userSwid == null) {
            return false;
        }
        String string = this.sharedPreferences.getString(RecommenderConstants.REC_GET_HOME_TILE_DATE, null);
        String string2 = this.sharedPreferences.getString(RecommenderConstants.REC_GET_HOME_TILE_USER, null);
        SimpleDateFormat simpleDateFormat = (string == null || !StringsKt.contains$default(string, LETTER_T, false, 2, (Object) null)) ? new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()) : new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        if (string != null && (date = simpleDateFormat.parse(string)) != null) {
            long timeInMillis = this.time.i().getTimeInMillis() - date.getTime();
            if (1 <= timeInMillis && timeInMillis <= maxCacheTimeout && Intrinsics.areEqual(string2, userSwid)) {
                return true;
            }
        }
        return false;
    }
}
