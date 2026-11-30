package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.Guest;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.ObfuscationUtil;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.google.common.base.Strings;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedPrefUserDataStorage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J!\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\b\b\u0000\u0010\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002J%\u0010\u0018\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\"\u0010 \u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0010H\u0016J\u001f\u0010$\u001a\u00020\u0006\"\b\b\u0000\u0010\u0012*\u00020\u00132\u0006\u0010%\u001a\u0002H\u0012H\u0016¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001bH\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "deleteApplicationData", "", "appName", "", "deleteCompactProfile", "deleteObject", "key", "deletePublicToken", "clientId", "deleteUserData", "getApplicationData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "getCompactProfile", "T", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getDeobfuscated", "getObject", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getPublicToken", "Lcom/disney/wdpro/httpclient/authentication/PublicToken;", "getSharedPref", "Landroid/content/SharedPreferences;", "getUserData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "putObject", "o", "storeApplicationData", Guest.DATA, "storeCompactProfile", "compactProfile", "(Ljava/lang/Object;)V", "storePublicToken", "token", "storeUserData", "user", "oauth-http-client"}, k = 1, mv = {1, 1, 13})
public final class SharedPrefUserDataStorage implements UserDataStorage {
    private final Context context;

    public SharedPrefUserDataStorage(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public <T> void storeCompactProfile(T compactProfile) {
        Intrinsics.checkParameterIsNotNull(compactProfile, "compactProfile");
        DLog.d("store compact profile: " + compactProfile, new Object[0]);
        putObject("disney_compact_profile", compactProfile, compactProfile.getClass());
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public <T> T getCompactProfile(Type type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return (T) getObject("disney_compact_profile", type);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteCompactProfile() {
        deleteObject("disney_compact_profile");
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storeUserData(DisneyUser user) {
        Intrinsics.checkParameterIsNotNull(user, "user");
        DLog.d("store user data: " + user, new Object[0]);
        putObject("disney_user_key", user, DisneyUser.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public DisneyUser getUserData() {
        DLog.d("gets user data", new Object[0]);
        try {
            return DisneyUser.fromJson(getDeobfuscated("disney_user_key"));
        } catch (Exception e) {
            DLog.d(e, "Used data corrupted", new Object[0]);
            return null;
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteUserData() {
        DLog.d("deletes user data", new Object[0]);
        deleteObject("disney_user_key");
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storeApplicationData(String appName, DisneyApplications data) {
        Intrinsics.checkParameterIsNotNull(appName, "appName");
        Intrinsics.checkParameterIsNotNull(data, Guest.DATA);
        DLog.d("store app data. App: " + appName + ", data: " + data, new Object[0]);
        putObject("disney_app_key" + appName, data, DisneyApplications.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public DisneyApplications getApplicationData(String appName) {
        Intrinsics.checkParameterIsNotNull(appName, "appName");
        DisneyApplications disneyApplications = (DisneyApplications) getObject("disney_app_key" + appName, DisneyApplications.class);
        DLog.d("gets app data: " + disneyApplications, new Object[0]);
        return disneyApplications;
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteApplicationData(String appName) {
        Intrinsics.checkParameterIsNotNull(appName, "appName");
        DLog.d("delete app data: " + appName, new Object[0]);
        deleteObject("disney_app_key" + appName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public PublicToken getPublicToken(String clientId) {
        Intrinsics.checkParameterIsNotNull(clientId, "clientId");
        PublicToken publicToken = (PublicToken) getObject("disney_public_token" + clientId, PublicToken.class);
        DLog.d("gets public token " + publicToken, new Object[0]);
        return publicToken;
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storePublicToken(String clientId, PublicToken token) {
        Intrinsics.checkParameterIsNotNull(clientId, "clientId");
        Intrinsics.checkParameterIsNotNull(token, "token");
        DLog.d("store public token " + token, new Object[0]);
        putObject("disney_public_token" + clientId, token, PublicToken.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deletePublicToken(String clientId) {
        Intrinsics.checkParameterIsNotNull(clientId, "clientId");
        DLog.d("delete public token", new Object[0]);
        deleteObject("disney_public_token" + clientId);
    }

    private final void putObject(String key, Object o, Type type) {
        Gson gson = new Gson();
        String json = !(gson instanceof Gson) ? gson.toJson(o, type) : GsonInstrumentation.toJson(gson, o, type);
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        ObfuscationUtil obfuscationUtil = ObfuscationUtil.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(json, "json");
        editorEdit.putString(key, obfuscationUtil.obfuscate(json)).apply();
    }

    private final void deleteObject(String key) {
        getSharedPref().edit().remove(key).apply();
    }

    private final <T> T getObject(String key, Type type) {
        try {
            String string = getSharedPref().getString(key, "");
            if (Strings.isNullOrEmpty(string)) {
                return null;
            }
            Gson gson = new Gson();
            ObfuscationUtil obfuscationUtil = ObfuscationUtil.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(string, "json");
            String strDeobfuscate = obfuscationUtil.deobfuscate(string);
            if (!(gson instanceof Gson)) {
                return (T) gson.fromJson(strDeobfuscate, type);
            }
            return (T) GsonInstrumentation.fromJson(gson, strDeobfuscate, type);
        } catch (Exception e) {
            DLog.d(e, "Used data corrupted", new Object[0]);
            return null;
        }
    }

    private final String getDeobfuscated(String key) {
        try {
            String string = getSharedPref().getString(key, "");
            if (Strings.isNullOrEmpty(string)) {
                return null;
            }
            ObfuscationUtil obfuscationUtil = ObfuscationUtil.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(string, "json");
            return obfuscationUtil.deobfuscate(string);
        } catch (Exception e) {
            DLog.d(e, "Used data corrupted", new Object[0]);
            return null;
        }
    }

    private final SharedPreferences getSharedPref() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("user_data_pref", 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }
}
