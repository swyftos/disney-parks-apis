package com.disney.id.android.core.configuration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.Config;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdentityConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityConfig;", "", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/disney/id/android/core/configuration/Environment;", "clientId", "", "language", "<init>", "(Lcom/disney/id/android/core/configuration/Environment;Ljava/lang/String;Ljava/lang/String;)V", "getEnvironment", "()Lcom/disney/id/android/core/configuration/Environment;", "getClientId", "()Ljava/lang/String;", "getLanguage", "legacyMappedClientId", "getLegacyMappedClientId", "validateLanguageFormat", "", "languagePreference", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityConfig {
    public static final int $stable = 0;
    private final String clientId;
    private final Environment environment;
    private final String language;

    public IdentityConfig(Environment environment, String str, String str2) throws InvalidLanguageFormat, EmptyStringArgument {
        Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, "language");
        String str3 = str;
        if (StringsKt.isBlank(str3)) {
            throw new EmptyStringArgument("The clientId is blank or empty.");
        }
        if (!validateLanguageFormat(str2)) {
            throw new InvalidLanguageFormat("The language passed in is invalid.");
        }
        this.environment = environment;
        String upperCase = StringsKt.trim(str3).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.clientId = upperCase;
        this.language = str2;
    }

    public /* synthetic */ IdentityConfig(Environment.PROD prod, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Environment.PROD.INSTANCE : prod, str, (i & 4) != 0 ? Config.LANGUAGE_DEFAULT : str2);
    }

    public final Environment getEnvironment() {
        return this.environment;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String getLegacyMappedClientId() throws NoWhenBranchMatchedException {
        return this.clientId + "-" + this.environment.getLegacyComponentEnvironmentMapping();
    }

    private final boolean validateLanguageFormat(String languagePreference) {
        return new Regex(Config.VALID_LANGUAGE_PATTERN).matches(languagePreference);
    }
}
