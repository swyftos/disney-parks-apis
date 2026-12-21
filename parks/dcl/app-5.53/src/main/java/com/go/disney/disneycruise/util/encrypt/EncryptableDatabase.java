package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.util.EncryptionState;
import com.go.disney.disneycruise.util.EncryptionType;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptableDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptableDatabase;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getFile", "Ljava/io/File;", "getPassword", "", "getEncryptionState", "Lcom/go/disney/disneycruise/util/EncryptionState;", "getEncryptionType", "Lcom/go/disney/disneycruise/util/EncryptionType;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class EncryptableDatabase {
    private final Context context;

    public abstract EncryptionState getEncryptionState();

    public abstract EncryptionType getEncryptionType();

    public abstract File getFile();

    public EncryptableDatabase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getPassword() {
        CryptoSecurityUtilsImpl cryptoSecurityUtilsImpl = new CryptoSecurityUtilsImpl();
        SharedPreferences encryptedSharedPreferences = cryptoSecurityUtilsImpl.getEncryptedSharedPreferences(this.context, "DATABASE_ENCRYPT_PREFERENCES");
        Object applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        AppMetricsHelper appMetricsHelperProvideAppMetricsHelper = ((DclCommonsComponentProvider) applicationContext).getDclCommonsComponent().provideAppMetricsHelper();
        String password = cryptoSecurityUtilsImpl.getPassword(this.context);
        Intrinsics.checkNotNull(appMetricsHelperProvideAppMetricsHelper);
        return new DatabaseEncryptPreferences(encryptedSharedPreferences, password, appMetricsHelperProvideAppMetricsHelper).getOrCreatePassword();
    }
}
