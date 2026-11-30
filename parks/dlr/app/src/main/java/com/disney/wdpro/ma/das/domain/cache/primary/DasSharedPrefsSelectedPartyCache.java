package com.disney.wdpro.ma.das.domain.cache.primary;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasSharedPreferences;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSharedPrefsSelectedPartyCache;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.MAResultExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B#\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSharedPrefsSelectedPartyCache;", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "setSelectedPrimaryId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedPrimaryId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "invalidate", "()V", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasSharedPrefsSelectedPartyCache implements DasSelectedPartyCache, MAResultExtensions {

    @NotNull
    private static final String STORED_PARTY_DATE = "STORED_PARTY_DATE";

    @NotNull
    private static final String STORED_PARTY_ID = "STORED_PRIMARY_ID";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final x time;

    @Inject
    public DasSharedPrefsSelectedPartyCache(@DasSharedPreferences @NotNull SharedPreferences sharedPreferences, @NotNull x xVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sharedPreferences = sharedPreferences;
        this.time = xVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getSelectedPrimaryId$lambda$0(DasSharedPrefsSelectedPartyCache dasSharedPrefsSelectedPartyCache) {
        String string = dasSharedPrefsSelectedPartyCache.sharedPreferences.getString(STORED_PARTY_DATE, null);
        LocalDate localDate = string != null ? LocalDate.parse(string) : null;
        String string2 = dasSharedPrefsSelectedPartyCache.sharedPreferences.getString(STORED_PARTY_ID, null);
        if (!Intrinsics.areEqual(localDate, TimeExtensionsKt.toLocalDate(dasSharedPrefsSelectedPartyCache.time)) || string2 == null) {
            return null;
        }
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setSelectedPrimaryId$lambda$0(DasSharedPrefsSelectedPartyCache dasSharedPrefsSelectedPartyCache, String str) {
        SharedPreferences.Editor editorEdit = dasSharedPrefsSelectedPartyCache.sharedPreferences.edit();
        editorEdit.putString(STORED_PARTY_DATE, TimeExtensionsKt.toLocalDate(dasSharedPrefsSelectedPartyCache.time).toString());
        editorEdit.putString(STORED_PARTY_ID, str);
        editorEdit.apply();
        return true;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @Override // com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache
    @Nullable
    public Object getSelectedPrimaryId(@NotNull Continuation<? super Result<String>> continuation) {
        return runCatchingWith(this.crashHelper, new Function0() { // from class: wy.a
            public final Object invoke() {
                return DasSharedPrefsSelectedPartyCache.getSelectedPrimaryId$lambda$0(this.a);
            }
        });
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache
    public void invalidate() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(STORED_PARTY_DATE);
        editorEdit.remove(STORED_PARTY_ID);
        editorEdit.apply();
    }

    @NotNull
    public /* bridge */ <R> Result<R> runCatchingWith(@NotNull o oVar, @NotNull Function0<? extends R> function0) {
        return super.runCatchingWith(oVar, function0);
    }

    @Override // com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache
    @Nullable
    public Object setSelectedPrimaryId(@NotNull final String str, @NotNull Continuation<? super Result<Boolean>> continuation) {
        return runCatchingWith(this.crashHelper, new Function0() { // from class: wy.b
            public final Object invoke() {
                return Boolean.valueOf(DasSharedPrefsSelectedPartyCache.setSelectedPrimaryId$lambda$0(this.a, str));
            }
        });
    }
}
