package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.c0;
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

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 >2\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\f\"\b\b\u0000\u0010\u0011*\u00020\b2\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0011*\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010 J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u00062\u0006\u00102\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010-J\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010 J\u000f\u0010;\u001a\u000206H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/m;", "Lcom/disney/wdpro/httpclient/authentication/o;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "key", "", "obj", "Ljava/lang/Class;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "s", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V", "o", "(Ljava/lang/String;Ljava/lang/String;)V", "T", "q", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "p", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "r", "()Landroid/content/SharedPreferences;", "compactProfile", "g", "(Ljava/lang/Object;)V", "j", "(Ljava/lang/Class;)Ljava/lang/Object;", "h", "()V", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "k", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "b", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "c", "appName", "Lcom/disney/wdpro/httpclient/authentication/model/c;", "f", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/c;", "e", "(Ljava/lang/String;)V", DineCrashHelper.DINE_APP_CLIENT_ID, "Lcom/disney/wdpro/httpclient/authentication/l;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/l;", "token", "l", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/l;)V", "m", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "d", "(Lcom/disney/wdpro/httpclient/g;)V", "n", "i", "()Lcom/disney/wdpro/httpclient/g;", "Landroid/content/Context;", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSharedPrefUserDataStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPrefUserDataStorage.kt\ncom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n41#2,12:117\n41#2,12:129\n41#2,12:141\n41#2,12:153\n1#3:165\n*S KotlinDebug\n*F\n+ 1 SharedPrefUserDataStorage.kt\ncom/disney/wdpro/httpclient/authentication/SharedPrefUserDataStorage\n*L\n59#1:117,12\n64#1:129,12\n75#1:141,12\n80#1:153,12\n*E\n"})
public final class m implements o {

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

    public m(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final void o(String key, String type) {
        SharedPreferences sharedPreferencesR = r();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesR, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesR.edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    private final String p(String key) {
        try {
            String string = r().getString(key, null);
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    return c0.INSTANCE.a(string);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final <T> T q(String key, Class<?> type) {
        try {
            String strP = p(key);
            if (strP == null) {
                return null;
            }
            T t = (T) GsonInstrumentation.fromJson(new Gson(), strP, type);
            type.getSimpleName();
            Objects.toString(t);
            return t;
        } catch (Exception unused) {
            type.getSimpleName();
            return null;
        }
    }

    private final SharedPreferences r() {
        return this.context.getSharedPreferences(PREF_NAME, 0);
    }

    private final void s(String key, Object obj, Class<?> type) {
        SharedPreferences sharedPreferencesR = r();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesR, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesR.edit();
        type.getSimpleName();
        Objects.toString(obj);
        c0 c0Var = c0.INSTANCE;
        String json = GsonInstrumentation.toJson(new Gson(), obj, type);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        editorEdit.putString(key, c0Var.b(json));
        editorEdit.apply();
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    @Nullable
    public PublicToken a(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return (PublicToken) q(str, PublicToken.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    @Nullable
    public DisneyUser b() {
        try {
            return DisneyUser.INSTANCE.a(p(DISNEY_USER_KEY));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void c() {
        String simpleName = DisneyUser.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        o(DISNEY_USER_KEY, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void d(@NotNull com.disney.wdpro.httpclient.g sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        SharedPreferences sharedPreferencesR = r();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesR, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesR.edit();
        Objects.toString(sessionEvent);
        editorEdit.putString("sessionEvent", sessionEvent.name());
        editorEdit.apply();
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void e(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        String str = String.format(DISNEY_APP_KEY, Arrays.copyOf(new Object[]{appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String simpleName = com.disney.wdpro.httpclient.authentication.model.c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        o(str, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    @Nullable
    public com.disney.wdpro.httpclient.authentication.model.c f(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        String str = String.format(DISNEY_APP_KEY, Arrays.copyOf(new Object[]{appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return (com.disney.wdpro.httpclient.authentication.model.c) q(str, com.disney.wdpro.httpclient.authentication.model.c.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public <T> void g(@NotNull T compactProfile) {
        Intrinsics.checkNotNullParameter(compactProfile, "compactProfile");
        s(COMPACT_PROFILE_KEY, compactProfile, compactProfile.getClass());
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void h() {
        o(COMPACT_PROFILE_KEY, "CompactProfile");
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    @NotNull
    public com.disney.wdpro.httpclient.g i() {
        String string = r().getString("sessionEvent", "GENERIC");
        return com.disney.wdpro.httpclient.g.valueOf(string != null ? string : "GENERIC");
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    @Nullable
    public <T> T j(@NotNull Class<?> type) {
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        return (T) q(COMPACT_PROFILE_KEY, type);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void k(@NotNull DisneyUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        s(DISNEY_USER_KEY, user, DisneyUser.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void l(@NotNull String clientId, @NotNull PublicToken token) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(token, "token");
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        s(str, token, PublicToken.class);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void m(@NotNull String clientId) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        String str = String.format(PUBLIC_TOKEN_PREFIX_KEY, Arrays.copyOf(new Object[]{clientId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String simpleName = PublicToken.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        o(str, simpleName);
    }

    @Override // com.disney.wdpro.httpclient.authentication.o
    public void n() {
        SharedPreferences sharedPreferencesR = r();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesR, "getSharedPref(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesR.edit();
        editorEdit.putString("sessionEvent", "GENERIC");
        editorEdit.apply();
    }
}
