package com.go.disney.disneycruise.util.encrypt;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseEncryptPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/DatabaseEncryptPreferences;", "", "Landroid/content/SharedPreferences;", "preferences", "", "password", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Landroid/content/SharedPreferences;Ljava/lang/String;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "getOrCreatePassword", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "Ljava/lang/String;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DatabaseEncryptPreferences {
    private final AppMetricsHelper appMetricsHelper;
    private final String password;
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    public DatabaseEncryptPreferences(SharedPreferences sharedPreferences, String str, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        Intrinsics.checkNotNullParameter(str, "password");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.preferences = sharedPreferences;
        this.password = str;
        this.appMetricsHelper = appMetricsHelper;
    }

    public final String getOrCreatePassword() {
        try {
            String string = this.preferences.getString("PASSWORD_ENCRYPTED", "");
            if (string == null || string.length() == 0) {
                SharedPreferences.Editor editorEdit = this.preferences.edit();
                editorEdit.putString("PASSWORD_ENCRYPTED", this.password);
                editorEdit.apply();
            }
            String string2 = this.preferences.getString("PASSWORD_ENCRYPTED", "");
            return string2 == null ? "" : string2;
        } catch (GeneralSecurityException e) {
            this.appMetricsHelper.recordHandledException(e);
            return "";
        }
    }
}
