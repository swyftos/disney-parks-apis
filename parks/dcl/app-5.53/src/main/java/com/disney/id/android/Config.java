package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import java.net.URL;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 )2\u00020\u0001:\u0001)B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R+\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/id/android/Config;", "", "Lcom/disney/id/android/OneID$Environment;", "environment", "", "clientId", "language", "Ljava/net/URL;", "cssOverrideUrl", "Lcom/disney/id/android/OneID$LogLevel;", "logLevel", "<init>", "(Lcom/disney/id/android/OneID$Environment;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Lcom/disney/id/android/OneID$LogLevel;)V", "languagePreference", "", "validateLanguageFormat", "(Ljava/lang/String;)Z", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/OneID$Environment;", "getEnvironment", "()Lcom/disney/id/android/OneID$Environment;", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "getLanguage", "Ljava/net/URL;", "getCssOverrideUrl", "()Ljava/net/URL;", "<set-?>", "logLevel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getLogLevel", "()Lcom/disney/id/android/OneID$LogLevel;", "setLogLevel", "(Lcom/disney/id/android/OneID$LogLevel;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Config.kt\ncom/disney/id/android/Config\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,76:1\n33#2,3:77\n*S KotlinDebug\n*F\n+ 1 Config.kt\ncom/disney/id/android/Config\n*L\n43#1:77,3\n*E\n"})
public final class Config {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Config.class, "logLevel", "getLogLevel()Lcom/disney/id/android/OneID$LogLevel;", 0))};
    private final String clientId;
    private final URL cssOverrideUrl;
    private final OneID.Environment environment;
    private final String language;

    /* JADX INFO: renamed from: logLevel$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty logLevel;

    @Inject
    public Logger logger;

    @JvmOverloads
    public Config(OneID.Environment environment, String str, String str2, URL url, final OneID.LogLevel logLevel) throws EmptyStringArgument, InvalidLanguageFormat {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, "language");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Delegates delegates = Delegates.INSTANCE;
        this.logLevel = new ObservableProperty<OneID.LogLevel>(logLevel) { // from class: com.disney.id.android.Config$special$$inlined$observable$1
            protected void afterChange(KProperty<?> property, OneID.LogLevel oldValue, OneID.LogLevel newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.getLogger$OneID_release().setLogLevel(newValue);
            }
        };
        OneIDDagger.getComponent().inject(this);
        if (StringsKt.isBlank(str)) {
            throw new EmptyStringArgument("The clientId is blank or empty");
        }
        if (!validateLanguageFormat(str2)) {
            throw new InvalidLanguageFormat("The language passed in is invalid.");
        }
        this.environment = environment;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.clientId = upperCase;
        this.language = str2;
        this.cssOverrideUrl = url;
        setLogLevel(logLevel);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final OneID.Environment getEnvironment() {
        return this.environment;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final URL getCssOverrideUrl() {
        return this.cssOverrideUrl;
    }

    public final OneID.LogLevel getLogLevel() {
        return (OneID.LogLevel) this.logLevel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setLogLevel(OneID.LogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "<set-?>");
        this.logLevel.setValue(this, $$delegatedProperties[0], logLevel);
    }

    private final boolean validateLanguageFormat(String languagePreference) {
        return new Regex("^[a-z]{2}-[A-Z]{2}$").matches(languagePreference);
    }
}
