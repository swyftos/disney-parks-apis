package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsentTokenStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000bJ \u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "", "prefs", "Landroid/content/SharedPreferences;", "keyStoreHelper", "Lcom/go/disney/disneycruise/util/KeyStoreHelper;", "metricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Landroid/content/SharedPreferences;Lcom/go/disney/disneycruise/util/KeyStoreHelper;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "save", "", "oneTrustToken", "", AnalyticsConstants.EVENT_ID, "idType", "get", "Lcom/go/disney/disneycruise/util/ConsentTokenData;", "hasToken", "", "clear", "storeEncrypted", "editor", "Landroid/content/SharedPreferences$Editor;", "key", "value", "getDecrypted", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ConsentTokenStorage {
    private final KeyStoreHelper keyStoreHelper;
    private final AppMetricsHelper metricsHelper;
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    @Inject
    public ConsentTokenStorage(@Named("consentTokenData") SharedPreferences sharedPreferences, KeyStoreHelper keyStoreHelper, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "prefs");
        Intrinsics.checkNotNullParameter(keyStoreHelper, "keyStoreHelper");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "metricsHelper");
        this.prefs = sharedPreferences;
        this.keyStoreHelper = keyStoreHelper;
        this.metricsHelper = appMetricsHelper;
    }

    public final void save(String oneTrustToken, String id, String idType) {
        Intrinsics.checkNotNullParameter(oneTrustToken, "oneTrustToken");
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(idType, "idType");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNull(editorEdit);
        storeEncrypted(editorEdit, "ot_consent_token", oneTrustToken);
        storeEncrypted(editorEdit, "ot_consent_id", id);
        storeEncrypted(editorEdit, "ot_consent_id_type", idType);
        editorEdit.apply();
    }

    public final ConsentTokenData get() {
        String decrypted;
        String decrypted2;
        String decrypted3 = getDecrypted("ot_consent_token");
        if (decrypted3 == null || (decrypted = getDecrypted("ot_consent_id")) == null || (decrypted2 = getDecrypted("ot_consent_id_type")) == null) {
            return null;
        }
        return new ConsentTokenData(decrypted3, decrypted, decrypted2);
    }

    public final boolean hasToken() {
        return get() != null;
    }

    public final void clear() {
        this.prefs.edit().remove("ot_consent_token").remove("ot_consent_id").remove("ot_consent_id_type").commit();
    }

    private final void storeEncrypted(SharedPreferences.Editor editor, String key, String value) {
        try {
            editor.putString(key, this.keyStoreHelper.encrypt(value));
        } catch (IllegalArgumentException e) {
            this.metricsHelper.recordHandledException(e, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        } catch (InvalidKeyException e2) {
            this.metricsHelper.recordHandledException(e2, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        } catch (NoSuchAlgorithmException e3) {
            this.metricsHelper.recordHandledException(e3, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        } catch (BadPaddingException e4) {
            this.metricsHelper.recordHandledException(e4, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        } catch (IllegalBlockSizeException e5) {
            this.metricsHelper.recordHandledException(e5, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        } catch (NoSuchPaddingException e6) {
            this.metricsHelper.recordHandledException(e6, MapsKt.mapOf(TuplesKt.to("task", "encrypt")));
        }
    }

    private final String getDecrypted(String key) {
        String string = this.prefs.getString(key, null);
        if (string == null) {
            return null;
        }
        try {
            return this.keyStoreHelper.decrypt(string);
        } catch (IllegalArgumentException e) {
            this.metricsHelper.recordHandledException(e, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (InvalidAlgorithmParameterException e2) {
            this.metricsHelper.recordHandledException(e2, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (InvalidKeyException e3) {
            this.metricsHelper.recordHandledException(e3, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (NoSuchAlgorithmException e4) {
            this.metricsHelper.recordHandledException(e4, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (BadPaddingException e5) {
            this.metricsHelper.recordHandledException(e5, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (IllegalBlockSizeException e6) {
            this.metricsHelper.recordHandledException(e6, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        } catch (NoSuchPaddingException e7) {
            this.metricsHelper.recordHandledException(e7, MapsKt.mapOf(TuplesKt.to("task", "decrypt")));
            return null;
        }
    }
}
