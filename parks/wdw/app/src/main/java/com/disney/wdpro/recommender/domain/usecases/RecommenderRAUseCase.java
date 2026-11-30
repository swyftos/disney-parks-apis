package com.disney.wdpro.recommender.domain.usecases;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/domain/usecases/RecommenderRAUseCase;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/commons/x;", "time", "", "maxRACardDisplayImpressions", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/commons/x;ILcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "", "canShowRACard", "()Z", "", "getEllipsesMenuButtonAccessibilityLabel", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/commons/x;", "I", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderRAUseCase {

    @NotNull
    public static final String RECOMMENDER_RA_CARD_DATE = "recommenderRACardDate";

    @NotNull
    public static final String RECOMMENDER_RA_CARD_DISPLAY_COUNT_KEY = "recommenderRACardDisplayCount";

    @NotNull
    public static final String RECOMMENDER_RA_CARD_LAST_USER_ID = "recommenderRACardLastUserId";

    @Nullable
    private final AuthenticationManager authenticationManager;
    private final int maxRACardDisplayImpressions;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Nullable
    private final SharedPreferences sharedPreferences;

    @Nullable
    private final x time;
    public static final int $stable = 8;

    public RecommenderRAUseCase(@Nullable SharedPreferences sharedPreferences, @Nullable x xVar, int i, @Nullable AuthenticationManager authenticationManager, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.sharedPreferences = sharedPreferences;
        this.time = xVar;
        this.maxRACardDisplayImpressions = i;
        this.authenticationManager = authenticationManager;
        this.recommenderThemer = recommenderThemer;
    }

    public final boolean canShowRACard() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager == null || this.sharedPreferences == null || this.time == null) {
            return false;
        }
        String userSwid = authenticationManager.getUserSwid();
        String string = this.sharedPreferences.getString(RECOMMENDER_RA_CARD_LAST_USER_ID, null);
        String str = this.time.b("yyyy-MM-dd").format(this.time.w());
        if (this.maxRACardDisplayImpressions < 1) {
            return false;
        }
        if (!Intrinsics.areEqual(string, userSwid)) {
            if (this.authenticationManager.isUserAuthenticated()) {
                this.sharedPreferences.edit().putString(RECOMMENDER_RA_CARD_LAST_USER_ID, this.authenticationManager.getUserSwid()).apply();
            }
            return true;
        }
        if (!Intrinsics.areEqual(str, this.sharedPreferences.getString(RECOMMENDER_RA_CARD_DATE, null))) {
            this.sharedPreferences.edit().putString(RECOMMENDER_RA_CARD_DATE, str).apply();
            this.sharedPreferences.edit().putInt(RECOMMENDER_RA_CARD_DISPLAY_COUNT_KEY, 1).apply();
            return true;
        }
        int i = this.sharedPreferences.getInt(RECOMMENDER_RA_CARD_DISPLAY_COUNT_KEY, 0);
        if (i >= this.maxRACardDisplayImpressions) {
            return false;
        }
        this.sharedPreferences.edit().putInt(RECOMMENDER_RA_CARD_DISPLAY_COUNT_KEY, i + 1).apply();
        return true;
    }

    @NotNull
    public final String getEllipsesMenuButtonAccessibilityLabel() {
        return this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, this.recommenderThemer.getString(MerlinStringType.ItineraryAccessibilityMoreOptions))));
    }

    public /* synthetic */ RecommenderRAUseCase(SharedPreferences sharedPreferences, x xVar, int i, AuthenticationManager authenticationManager, RecommenderThemer recommenderThemer, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : sharedPreferences, (i2 & 2) != 0 ? null : xVar, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : authenticationManager, recommenderThemer);
    }
}
