package com.disney.id.android.core.configuration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.ui.BiometricActivity;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityConfig;", C4Constants.LogDomain.DEFAULT, "environment", "Lcom/disney/id/android/core/configuration/Environment;", "clientId", C4Constants.LogDomain.DEFAULT, BiometricActivity.EXTRA_LANGUAGE, "headerOverrides", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/configuration/Environment;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getEnvironment", "()Lcom/disney/id/android/core/configuration/Environment;", "getClientId", "()Ljava/lang/String;", "getLanguage", "getHeaderOverrides", "()Ljava/util/Map;", "validateLanguageFormat", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityConfig {
    public static final int $stable = 8;

    @SerializedName("clientId")
    @NotNull
    private final String clientId;

    @SerializedName("environment")
    @NotNull
    private final Environment environment;

    @Nullable
    private final Map<String, String> headerOverrides;

    @SerializedName(BiometricActivity.EXTRA_LANGUAGE)
    @NotNull
    private final String language;

    public IdentityConfig(@NotNull Environment environment, @NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) throws InvalidLanguageFormat, EmptyStringArgument {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, BiometricActivity.EXTRA_LANGUAGE);
        if (StringsKt.isBlank(str)) {
            throw new EmptyStringArgument("The clientId is blank or empty.");
        }
        if (!validateLanguageFormat(str2)) {
            throw new InvalidLanguageFormat("The language: " + str2 + " is invalid.");
        }
        this.environment = environment;
        String upperCase = StringsKt.trim(str).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.clientId = upperCase;
        this.language = str2;
        this.headerOverrides = map;
    }

    private final boolean validateLanguageFormat(String code) {
        return Language.INSTANCE.fromCode(code) != null;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final Environment getEnvironment() {
        return this.environment;
    }

    @Nullable
    public final Map<String, String> getHeaderOverrides() {
        return this.headerOverrides;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    public /* synthetic */ IdentityConfig(Environment environment, String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Environment.PROD.INSTANCE : environment, str, (i & 4) != 0 ? Language.EN_US.getCode() : str2, (i & 8) != 0 ? null : map);
    }
}
