package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0013j\b\u0012\u0004\u0012\u00020\u000f`\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/analytics/o;)V", "", "id", "", "saveParkId", "(Ljava/lang/String;)V", "dateTime", "saveSelectionTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParkPreference;", "parkPreference", "savePreference", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParkPreference;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPreference", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/analytics/o;", "PARK_PREFERENCE_ID", "Ljava/lang/String;", "PARK_PREFERENCE_TIME", "OrionTipBoardPreferenceParkIDMissingException", "OrionTipBoardPreferenceParkTimeMissingException", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionParkSelectionPreferenceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkSelectionPreferenceHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,71:1\n27#2,5:72\n*S KotlinDebug\n*F\n+ 1 OrionParkSelectionPreferenceHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper\n*L\n27#1:72,5\n*E\n"})
public final class OrionParkSelectionPreferenceHelper {

    @NotNull
    private final String PARK_PREFERENCE_ID;

    @NotNull
    private final String PARK_PREFERENCE_TIME;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper$OrionTipBoardPreferenceParkIDMissingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionTipBoardPreferenceParkIDMissingException extends Exception {

        @NotNull
        private final String message;

        public OrionTipBoardPreferenceParkIDMissingException(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        public static /* synthetic */ OrionTipBoardPreferenceParkIDMissingException copy$default(OrionTipBoardPreferenceParkIDMissingException orionTipBoardPreferenceParkIDMissingException, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionTipBoardPreferenceParkIDMissingException.message;
            }
            return orionTipBoardPreferenceParkIDMissingException.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final OrionTipBoardPreferenceParkIDMissingException copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new OrionTipBoardPreferenceParkIDMissingException(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionTipBoardPreferenceParkIDMissingException) && Intrinsics.areEqual(this.message, ((OrionTipBoardPreferenceParkIDMissingException) other).message);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "OrionTipBoardPreferenceParkIDMissingException(message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper$OrionTipBoardPreferenceParkTimeMissingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionTipBoardPreferenceParkTimeMissingException extends Exception {

        @NotNull
        private final String message;

        public OrionTipBoardPreferenceParkTimeMissingException(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        public static /* synthetic */ OrionTipBoardPreferenceParkTimeMissingException copy$default(OrionTipBoardPreferenceParkTimeMissingException orionTipBoardPreferenceParkTimeMissingException, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionTipBoardPreferenceParkTimeMissingException.message;
            }
            return orionTipBoardPreferenceParkTimeMissingException.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final OrionTipBoardPreferenceParkTimeMissingException copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new OrionTipBoardPreferenceParkTimeMissingException(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionTipBoardPreferenceParkTimeMissingException) && Intrinsics.areEqual(this.message, ((OrionTipBoardPreferenceParkTimeMissingException) other).message);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "OrionTipBoardPreferenceParkTimeMissingException(message=" + this.message + ")";
        }
    }

    @Inject
    public OrionParkSelectionPreferenceHelper(@OrionPreferences @NotNull SharedPreferences sharedPreferences, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sharedPreferences = sharedPreferences;
        this.crashHelper = oVar;
        this.PARK_PREFERENCE_ID = "ORION_PARK_PREFERENCE_ID";
        this.PARK_PREFERENCE_TIME = "ORION_PARK_PREFERENCE_TIME";
    }

    private final void saveParkId(String id) {
        this.sharedPreferences.edit().putString(this.PARK_PREFERENCE_ID, id).apply();
    }

    private final void saveSelectionTime(String dateTime) {
        this.sharedPreferences.edit().putString(this.PARK_PREFERENCE_TIME, dateTime).apply();
    }

    @NotNull
    public final Result<OrionTipBoardParkPreference> getPreference() {
        String str = "";
        o oVar = this.crashHelper;
        try {
            String string = this.sharedPreferences.getString(this.PARK_PREFERENCE_ID, "");
            if (string == null) {
                string = "";
            }
            String string2 = this.sharedPreferences.getString(this.PARK_PREFERENCE_TIME, "");
            if (string2 != null) {
                str = string2;
            }
            if (string.length() == 0) {
                return new Result.Failure(new OrionTipBoardPreferenceParkIDMissingException("No Park ID in shared prefs"));
            }
            return str.length() == 0 ? new Result.Failure(new OrionTipBoardPreferenceParkTimeMissingException("No Park time in shared prefs")) : new Result.Success(new OrionTipBoardParkPreference.Builder(null, null, 3, null).localDateTime(str).parkId(string).build());
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    public final void savePreference(@NotNull OrionTipBoardParkPreference parkPreference) {
        Intrinsics.checkNotNullParameter(parkPreference, "parkPreference");
        saveParkId(parkPreference.getParkId());
        saveSelectionTime(parkPreference.getLocalDateTime());
    }
}
