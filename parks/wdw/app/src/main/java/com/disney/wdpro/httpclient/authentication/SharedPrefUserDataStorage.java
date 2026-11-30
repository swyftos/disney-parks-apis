package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.b0;
import com.disney.wdpro.httpclient.g;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 A2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\f\"\b\b\u0000\u0010\u0011*\u00020\b2\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0011*\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010 J\u001f\u0010+\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\f2\u0006\u00101\u001a\u00020\u00062\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00100J\u0017\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010 J\u000f\u0010>\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "key", "", "obj", "Ljava/lang/Class;", "type", "", "putObject", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V", "deleteObject", "(Ljava/lang/String;Ljava/lang/String;)V", "T", "getObject", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "getDeobfuscated", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getSharedPref", "()Landroid/content/SharedPreferences;", "compactProfile", "storeCompactProfile", "(Ljava/lang/Object;)V", "getCompactProfile", "(Ljava/lang/Class;)Ljava/lang/Object;", "deleteCompactProfile", "()V", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "storeUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "getUserData", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "deleteUserData", "appName", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "data", "storeApplicationData", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;)V", "getApplicationData", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "deleteApplicationData", "(Ljava/lang/String;)V", CreditCardViewModel.CLIENT_ID, "Lcom/disney/wdpro/httpclient/authentication/PublicToken;", "getPublicToken", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/PublicToken;", CreditCardViewModel.SESSION_TOKEN, "storePublicToken", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/PublicToken;)V", "deletePublicToken", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "setSessionEvent", "(Lcom/disney/wdpro/httpclient/g;)V", "resetSessionEvent", "getSessionEvent", "()Lcom/disney/wdpro/httpclient/g;", "Landroid/content/Context;", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSharedPrefUserDataStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPrefUserDataStorage.kt\ncom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n41#2,12:117\n41#2,12:129\n41#2,12:141\n41#2,12:153\n1#3:165\n*S KotlinDebug\n*F\n+ 1 SharedPrefUserDataStorage.kt\ncom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage\n*L\n59#1:117,12\n64#1:129,12\n75#1:141,12\n80#1:153,12\n*E\n"})
public final class SharedPrefUserDataStorage implements UserDataStorage {

    @NotNull
    public static final String COMPACT_PROFILE_KEY = "disney_compact_profile";

    @NotNull
    public static final String DISNEY_APP_KEY = "disney_app_key%s";

    @NotNull
    public static final String DISNEY_USER_KEY = "disney_user_key";

    @NotNull
    public static final String PREF_NAME = "user_data_pref";

    @NotNull
    public static final String PUBLIC_TOKEN_PREFIX_KEY = "disney_public_token%s";

    @NotNull
    private final Context context;

    public SharedPrefUserDataStorage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final void deleteObject(String key, String type) {
        SharedPreferences sharedPref = getSharedPref();
        Intrinsics.checkNotNullExpressionValue(sharedPref, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPref.edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    private final String getDeobfuscated(String key) {
        try {
            String string = getSharedPref().getString(key, null);
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    return b0.INSTANCE.a(string);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final <T> T getObject(String key, Class<?> type) {
        try {
            String deobfuscated = getDeobfuscated(key);
            if (deobfuscated == null) {
                return null;
            }
            T t = (T) GsonInstrumentation.fromJson(new Gson(), deobfuscated, type);
            type.getSimpleName();
            Objects.toString(t);
            return t;
        } catch (Exception unused) {
            type.getSimpleName();
            return null;
        }
    }

    private final SharedPreferences getSharedPref() {
        return this.context.getSharedPreferences(PREF_NAME, 0);
    }

    private final void putObject(String key, Object obj, Class<?> type) {
        SharedPreferences sharedPref = getSharedPref();
        Intrinsics.checkNotNullExpressionValue(sharedPref, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPref.edit();
        type.getSimpleName();
        Objects.toString(obj);
        b0 b0Var = b0.INSTANCE;
        String json = GsonInstrumentation.toJson(new Gson(), obj, type);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        editorEdit.putString(key, b0Var.b(json));
        editorEdit.apply();
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteApplicationData(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        String str = String.format(DISNEY_APP_KEY, Arrays.copyOf(new Object[]{appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String simpleName = DisneyApplications.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        deleteObject(str, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteCompactProfile() {
        deleteObject(COMPACT_PROFILE_KEY, "CompactProfile");
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deletePublicToken(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String simpleName = PublicToken.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        deleteObject(str, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void deleteUserData() {
        String simpleName = DisneyUser.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        deleteObject(DISNEY_USER_KEY, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    @Nullable
    public DisneyApplications getApplicationData(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        String str = String.format(DISNEY_APP_KEY, Arrays.copyOf(new Object[]{appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return (DisneyApplications) getObject(str, DisneyApplications.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    @Nullable
    public <T> T getCompactProfile(@NotNull Class<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) getObject(COMPACT_PROFILE_KEY, type);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    @Nullable
    public PublicToken getPublicToken(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return (PublicToken) getObject(str, PublicToken.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    @NotNull
    public g getSessionEvent() {
        String string = getSharedPref().getString("sessionEvent", "GENERIC");
        return g.valueOf(string != null ? string : "GENERIC");
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    @Nullable
    public DisneyUser getUserData() {
        try {
            return DisneyUser.INSTANCE.fromJson(getDeobfuscated(DISNEY_USER_KEY));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void resetSessionEvent() {
        SharedPreferences sharedPref = getSharedPref();
        Intrinsics.checkNotNullExpressionValue(sharedPref, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPref.edit();
        editorEdit.putString("sessionEvent", "GENERIC");
        editorEdit.apply();
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void setSessionEvent(@NotNull g sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        SharedPreferences sharedPref = getSharedPref();
        Intrinsics.checkNotNullExpressionValue(sharedPref, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPref.edit();
        Objects.toString(sessionEvent);
        editorEdit.putString("sessionEvent", sessionEvent.name());
        editorEdit.apply();
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storeApplicationData(@NotNull String appName, @NotNull DisneyApplications data) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(data, "data");
        String str = String.format(DISNEY_APP_KEY, Arrays.copyOf(new Object[]{appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        putObject(str, data, DisneyApplications.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public <T> void storeCompactProfile(@NotNull T compactProfile) {
        Intrinsics.checkNotNullParameter(compactProfile, "compactProfile");
        putObject(COMPACT_PROFILE_KEY, compactProfile, compactProfile.getClass());
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storePublicToken(@NotNull String clientId, @NotNull PublicToken token) {
        Intrinsics.checkNotNullParameter(clientId, CreditCardViewModel.CLIENT_ID);
        Intrinsics.checkNotNullParameter(token, CreditCardViewModel.SESSION_TOKEN);
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        putObject(str, token, PublicToken.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataStorage
    public void storeUserData(@NotNull DisneyUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        putObject(DISNEY_USER_KEY, user, DisneyUser.class);
    }
}
