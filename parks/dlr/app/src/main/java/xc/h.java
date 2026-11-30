package xc;

import bd.LaunchRule;
import bd.k;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ld.k0;
import ld.t;
import ld.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001c"}, d2 = {"Lxc/h;", "", "Lbd/k;", "launchRulesEngine", "<init>", "(Lbd/k;)V", "Lcd/c;", "rulesLoader", "(Lbd/k;Lcd/c;)V", "", "rulesJson", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "f", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)Z", "c", "(Lcom/adobe/marketing/mobile/ExtensionApi;)Z", "url", "d", "api", "b", "a", "Lbd/k;", "Lcd/c;", "Lld/v;", "Lld/v;", "configDataStore", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final k launchRulesEngine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final cd.c rulesLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final v configDataStore;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull k kVar) {
        this(kVar, new cd.c("config.rules"));
        Intrinsics.checkNotNullParameter(kVar, "launchRulesEngine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(String str, h hVar, ExtensionApi extensionApi, cd.a aVar) {
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(extensionApi, "$extensionApi");
        cd.a.EnumC0016a enumC0016aB = aVar.b();
        Intrinsics.checkNotNullExpressionValue(enumC0016aB, "rulesDownloadResult.reason");
        t.e("Configuration", "ConfigurationRulesManager", "Rule Download result: " + enumC0016aB, new Object[0]);
        if (enumC0016aB != cd.a.EnumC0016a.NOT_MODIFIED) {
            t.e("Configuration", "ConfigurationRulesManager", "Attempting to replace rules with downloaded rules.", new Object[0]);
            hVar.f(aVar.a(), extensionApi);
            return;
        }
        t.a("Configuration", "ConfigurationRulesManager", "Rules from " + str + " have not been modified. Will not apply rules.", new Object[0]);
    }

    private final boolean f(String rulesJson, ExtensionApi extensionApi) {
        if (rulesJson == null) {
            t.a("Configuration", "ConfigurationRulesManager", "Rules file content is null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        List<LaunchRule> listA = dd.j.a(rulesJson, extensionApi);
        if (listA == null) {
            t.a("Configuration", "ConfigurationRulesManager", "Parsed rules are null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        t.e("Configuration", "ConfigurationRulesManager", "Replacing rules.", new Object[0]);
        this.launchRulesEngine.d(listA);
        return true;
    }

    public final boolean b(@NotNull ExtensionApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        cd.a aVarF = this.rulesLoader.f("ADBMobileConfig-rules.zip");
        Intrinsics.checkNotNullExpressionValue(aVarF, "rulesLoader.loadFromAsset(BUNDLED_RULES_FILE_NAME)");
        if (aVarF.b() == cd.a.EnumC0016a.SUCCESS) {
            t.e("Configuration", "ConfigurationRulesManager", "Attempting to replace rules with bundled rules", new Object[0]);
            return f(aVarF.a(), api);
        }
        t.a("Configuration", "ConfigurationRulesManager", "Cannot apply bundled rules - " + aVarF.b(), new Object[0]);
        return false;
    }

    public final boolean c(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        v vVar = this.configDataStore;
        if (vVar == null) {
            t.a("Configuration", "ConfigurationRulesManager", "Cannot load rules from AdobeMobile_ConfigState. Cannot apply cached rules", new Object[0]);
            return false;
        }
        String string = vVar.getString("config.last.rules.url", null);
        if (string == null || StringsKt.isBlank(string)) {
            t.a("Configuration", "ConfigurationRulesManager", "Persisted rules url is null or empty. Cannot apply cached rules", new Object[0]);
            return false;
        }
        cd.a aVarG = this.rulesLoader.g(string);
        Intrinsics.checkNotNullExpressionValue(aVarG, "rulesLoader.loadFromCache(persistedRulesUrl)");
        if (aVarG.b() == cd.a.EnumC0016a.SUCCESS) {
            t.e("Configuration", "ConfigurationRulesManager", "Attempting to replace rules with cached rules", new Object[0]);
            return f(aVarG.a(), extensionApi);
        }
        t.a("Configuration", "ConfigurationRulesManager", "Cannot apply cached rules - " + aVarG.b(), new Object[0]);
        return false;
    }

    public final boolean d(@NotNull final String url, @NotNull final ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        v vVar = this.configDataStore;
        if (vVar == null) {
            t.a("Configuration", "ConfigurationRulesManager", "Cannot load rules from AdobeMobile_ConfigState. Cannot apply downloaded rules", new Object[0]);
            return false;
        }
        vVar.setString("config.last.rules.url", url);
        this.rulesLoader.h(url, new AdobeCallback() { // from class: xc.g
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                h.e(url, this, extensionApi, (cd.a) obj);
            }
        });
        return true;
    }

    public h(@NotNull k kVar, @NotNull cd.c cVar) {
        Intrinsics.checkNotNullParameter(kVar, "launchRulesEngine");
        Intrinsics.checkNotNullParameter(cVar, "rulesLoader");
        this.launchRulesEngine = kVar;
        this.rulesLoader = cVar;
        this.configDataStore = k0.f().d().a("AdobeMobile_ConfigState");
    }
}
