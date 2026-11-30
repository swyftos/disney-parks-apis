package com.disney.wdpro.commons.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.r;
import com.disney.wdpro.commons.s;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Charsets;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\"\b\u0017\u0018\u0000 A2\u00020\u0001:\u0003BCDB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\"R*\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010*\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0013R*\u0010/\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010\u0013R.\u00102\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\"R*\u00105\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-\"\u0004\b7\u0010\u0013R*\u00108\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0018\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\"R*\u0010;\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010-\"\u0004\b=\u0010\u0013R$\u0010@\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010'\"\u0004\b?\u0010)¨\u0006E"}, d2 = {"Lcom/disney/wdpro/commons/settings/f;", "", "Landroid/content/Context;", "context", "", "preferencesName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "Ljava/lang/Class;", "ofClass", "deserialize", "(Ljava/lang/Class;Landroid/content/Context;)Lcom/disney/wdpro/commons/settings/f;", "fetch", "()Lcom/disney/wdpro/commons/settings/f;", "", "runSynchronous", "", "save", "(Z)V", "restoreDefault", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getPreferencesName", "()Ljava/lang/String;", "Lcom/disney/wdpro/commons/settings/f$c;", "log", "Lcom/disney/wdpro/commons/settings/f$c;", "value", "selectedEnvironment", "getSelectedEnvironment", "setSelectedEnvironment", "(Ljava/lang/String;)V", "", "serviceTimeout", "I", "getServiceTimeout", "()I", "setServiceTimeout", "(I)V", "softLaunchEnabled", "Z", "getSoftLaunchEnabled", "()Z", "setSoftLaunchEnabled", "displayPropertyBoundsEnabled", "getDisplayPropertyBoundsEnabled", "setDisplayPropertyBoundsEnabled", "locationMock", "getLocationMock", "setLocationMock", "localCouchbaseEnabled", "getLocalCouchbaseEnabled", "setLocalCouchbaseEnabled", "localCouchbaseUrl", "getLocalCouchbaseUrl", "setLocalCouchbaseUrl", "forceConnectivityInterceptorFailure", "getForceConnectivityInterceptorFailure", "setForceConnectivityInterceptorFailure", "getLogLevel", "setLogLevel", "logLevel", "Companion", "c", "a", "b", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class f {

    @NotNull
    private static final String CURRENT_ENV = "current_env";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PREFS_NAME = "settings";

    @NotNull
    private final transient Context context;
    private boolean displayPropertyBoundsEnabled;
    private boolean forceConnectivityInterceptorFailure;
    private boolean localCouchbaseEnabled;

    @NotNull
    private String localCouchbaseUrl;

    @Nullable
    private String locationMock;

    @NotNull
    private c log;

    @NotNull
    private final transient String preferencesName;

    @NotNull
    private String selectedEnvironment;
    private int serviceTimeout;
    private boolean softLaunchEnabled;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.settings.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/settings/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "resId", "", "b", "(Landroid/content/Context;I)Ljava/lang/String;", "CURRENT_ENV", "Ljava/lang/String;", "PREFS_NAME", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(Context context, int resId) {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            return TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/settings/f$b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "ENABLED", "DISABLED", "REMOTE_CONFIG", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSecretConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecretConfig.kt\ncom/disney/wdpro/commons/settings/SecretConfig$FeatureState\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,161:1\n11561#2:162\n11896#2,3:163\n*S KotlinDebug\n*F\n+ 1 SecretConfig.kt\ncom/disney/wdpro/commons/settings/SecretConfig$FeatureState\n*L\n145#1:162\n145#1:163,3\n*E\n"})
    public enum b {
        ENABLED,
        DISABLED,
        REMOTE_CONFIG;


        @NotNull
        private static final List<String> stateNames;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.disney.wdpro.commons.settings.f$b$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/settings/f$b$a;", "", "<init>", "()V", "", "stateName", "Lcom/disney/wdpro/commons/settings/f$b;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/commons/settings/f$b;", "", "stateNames", "Ljava/util/List;", "b", "()Ljava/util/List;", "getStateNames$annotations", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSecretConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecretConfig.kt\ncom/disney/wdpro/commons/settings/SecretConfig$FeatureState$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,161:1\n1400#2,2:162\n*S KotlinDebug\n*F\n+ 1 SecretConfig.kt\ncom/disney/wdpro/commons/settings/SecretConfig$FeatureState$Companion\n*L\n154#1:162,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            public final b a(@NotNull String stateName) {
                b bVar;
                Intrinsics.checkNotNullParameter(stateName, "stateName");
                b[] bVarArrValues = b.values();
                int length = bVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        bVar = null;
                        break;
                    }
                    bVar = bVarArrValues[i];
                    if (Intrinsics.areEqual(bVar.name(), stateName)) {
                        break;
                    }
                    i++;
                }
                if (bVar != null) {
                    return bVar;
                }
                throw new IllegalArgumentException("The " + stateName + " doesn't correspond to any of the FeatureState enum values");
            }

            @NotNull
            public final List<String> b() {
                return b.stateNames;
            }

            private Companion() {
            }
        }

        static {
            b[] bVarArrValues = values();
            ArrayList arrayList = new ArrayList(bVarArrValues.length);
            for (b bVar : bVarArrValues) {
                arrayList.add(bVar.name());
            }
            stateNames = arrayList;
        }

        @JvmStatic
        @NotNull
        public static final b from(@NotNull String str) {
            return INSTANCE.a(str);
        }

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public static final List<String> getStateNames() {
            return INSTANCE.b();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/settings/f$c;", "", "<init>", "()V", "", "level", "I", "a", "()I", "b", "(I)V", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class c {
        private int level;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public final void b(int i) {
            this.level = i;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = null;
        this(context, str, 2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends f> T deserialize(Class<T> ofClass, Context context) {
        String string = context.getApplicationContext().getSharedPreferences(this.preferencesName, 0).getString(CURRENT_ENV, null);
        if (string == null) {
            string = INSTANCE.b(context, r.default_config);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.disney.wdpro.commons.settings.SecretConfig.deserialize");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(getClass(), new InstanceCreator() { // from class: com.disney.wdpro.commons.settings.e
            public final Object createInstance(Type type) {
                return f.deserialize$lambda$0(this.a, type);
            }
        }).create();
        if (gsonCreate == null) {
            gsonCreate.fromJson(string, ofClass);
            return this;
        }
        GsonInstrumentation.fromJson(gsonCreate, string, ofClass);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f deserialize$lambda$0(f fVar, Type type) {
        return fVar;
    }

    public static /* synthetic */ void save$default(f fVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        fVar.save(z);
    }

    @NotNull
    public final <T extends f> T fetch() {
        T t = (T) deserialize(getClass(), this.context);
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.wdpro.commons.settings.SecretConfig.fetch");
        return t;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final boolean getDisplayPropertyBoundsEnabled() {
        return this.displayPropertyBoundsEnabled;
    }

    public final boolean getForceConnectivityInterceptorFailure() {
        return this.forceConnectivityInterceptorFailure;
    }

    public final boolean getLocalCouchbaseEnabled() {
        return this.localCouchbaseEnabled;
    }

    @NotNull
    public final String getLocalCouchbaseUrl() {
        return this.localCouchbaseUrl;
    }

    @Nullable
    public String getLocationMock() {
        return this.locationMock;
    }

    public final int getLogLevel() {
        return this.log.getLevel();
    }

    @NotNull
    public final String getPreferencesName() {
        return this.preferencesName;
    }

    @NotNull
    public final String getSelectedEnvironment() {
        return this.selectedEnvironment;
    }

    public final int getServiceTimeout() {
        return this.serviceTimeout;
    }

    public final boolean getSoftLaunchEnabled() {
        return this.softLaunchEnabled;
    }

    @NotNull
    public final <T extends f> T restoreDefault() {
        this.context.getApplicationContext().getSharedPreferences(this.preferencesName, 0).edit().clear().apply();
        return (T) fetch();
    }

    @SuppressLint({"ApplySharedPref"})
    public final void save(boolean runSynchronous) {
        SharedPreferences.Editor editorPutString = this.context.getSharedPreferences(this.preferencesName, 0).edit().putString(CURRENT_ENV, GsonInstrumentation.toJson(new Gson(), this));
        if (runSynchronous) {
            editorPutString.commit();
        } else {
            editorPutString.apply();
        }
    }

    public final void setDisplayPropertyBoundsEnabled(boolean z) {
        this.displayPropertyBoundsEnabled = z;
        save$default(this, false, 1, null);
    }

    public final void setForceConnectivityInterceptorFailure(boolean z) {
        this.forceConnectivityInterceptorFailure = z;
        save$default(this, false, 1, null);
    }

    public final void setLocalCouchbaseEnabled(boolean z) {
        this.localCouchbaseEnabled = z;
        save$default(this, false, 1, null);
    }

    public final void setLocalCouchbaseUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.localCouchbaseUrl = str;
        save$default(this, false, 1, null);
    }

    public void setLocationMock(@Nullable String str) {
        this.locationMock = str;
        save$default(this, false, 1, null);
    }

    public final void setLogLevel(int i) {
        this.log.b(i);
        save$default(this, false, 1, null);
    }

    public final void setSelectedEnvironment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.selectedEnvironment = str;
        save(true);
    }

    public final void setServiceTimeout(int i) {
        this.serviceTimeout = i;
        save$default(this, false, 1, null);
    }

    public final void setSoftLaunchEnabled(boolean z) {
        this.softLaunchEnabled = z;
        save$default(this, false, 1, null);
    }

    @JvmOverloads
    public f(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "preferencesName");
        this.context = context;
        this.preferencesName = str;
        this.log = new c();
        this.selectedEnvironment = "";
        String string = context.getString(s.default_couchbase_url);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.localCouchbaseUrl = string;
    }

    public /* synthetic */ f(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? PREFS_NAME : str);
    }
}
