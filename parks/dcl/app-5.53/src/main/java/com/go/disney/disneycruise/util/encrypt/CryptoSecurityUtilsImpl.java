package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.security.KeyStore;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CryptoSecurityUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtilsImpl;", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "<init>", "()V", "getMasterKey", "Landroidx/security/crypto/MasterKey;", "context", "Landroid/content/Context;", "getEncryptedSharedPreferences", "Landroid/content/SharedPreferences;", "preferencesName", "", "createEncryptedPreferences", "clearCorruptedKeystore", "", "getPassword", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCryptoSecurityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CryptoSecurityUtils.kt\ncom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtilsImpl\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,91:1\n45#2,8:92\n*S KotlinDebug\n*F\n+ 1 CryptoSecurityUtils.kt\ncom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtilsImpl\n*L\n72#1:92,8\n*E\n"})
public final class CryptoSecurityUtilsImpl implements CryptoSecurityUtils {
    @Inject
    public CryptoSecurityUtilsImpl() {
    }

    private final MasterKey getMasterKey(Context context) {
        MasterKey masterKeyBuild = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
        Intrinsics.checkNotNullExpressionValue(masterKeyBuild, "build(...)");
        return masterKeyBuild;
    }

    @Override // com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils
    public SharedPreferences getEncryptedSharedPreferences(Context context, String preferencesName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesName, "preferencesName");
        try {
            return createEncryptedPreferences(context, preferencesName);
        } catch (Exception e) {
            DLog.e("SecurePrefs", new Object[]{"Error creating encrypted preferences", e});
            clearCorruptedKeystore(context, preferencesName);
            return createEncryptedPreferences(context, preferencesName);
        }
    }

    public final SharedPreferences createEncryptedPreferences(Context context, String preferencesName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesName, "preferencesName");
        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(context, preferencesName, getMasterKey(context), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
        return sharedPreferencesCreate;
    }

    public final void clearCorruptedKeystore(Context context, String preferencesName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesName, "preferencesName");
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias("_androidx_security_master_key_")) {
                keyStore.deleteEntry("_androidx_security_master_key_");
                DLog.d("SecurePrefs", new Object[]{"Deleted corrupted master key"});
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(preferencesName, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.commit();
        } catch (Exception e) {
            DLog.e("SecurePrefs", new Object[]{"Error clearing keystore", e});
        }
    }

    public String getPassword(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = getMasterKey(context).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        char[] charArray = string.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        String string2 = Arrays.toString(charArray);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
