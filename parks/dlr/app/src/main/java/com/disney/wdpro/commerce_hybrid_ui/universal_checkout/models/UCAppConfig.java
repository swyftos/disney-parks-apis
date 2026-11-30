package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0006\u0010\r\u001a\u00020\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/UCAppConfig;", "", "pluginUrl", "", "pluginEnv", "domain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPluginUrl", "()Ljava/lang/String;", "getPluginEnv", "getDomain", "toString", "encode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final /* data */ class UCAppConfig {

    @Nullable
    private final String domain;

    @Nullable
    private final String pluginEnv;

    @Nullable
    private final String pluginUrl;

    @JvmOverloads
    public UCAppConfig(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.pluginUrl = str;
        this.pluginEnv = str2;
        this.domain = str3;
    }

    public static /* synthetic */ UCAppConfig copy$default(UCAppConfig uCAppConfig, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uCAppConfig.pluginUrl;
        }
        if ((i & 2) != 0) {
            str2 = uCAppConfig.pluginEnv;
        }
        if ((i & 4) != 0) {
            str3 = uCAppConfig.domain;
        }
        return uCAppConfig.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPluginUrl() {
        return this.pluginUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPluginEnv() {
        return this.pluginEnv;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final UCAppConfig copy(@Nullable String pluginUrl, @Nullable String pluginEnv, @Nullable String domain) {
        return new UCAppConfig(pluginUrl, pluginEnv, domain);
    }

    @NotNull
    public final String encode() throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(toString(), CheckoutConstants.UTF_8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, CheckoutConstants.PLUS_SIGN, "%20", false, 4, (Object) null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UCAppConfig)) {
            return false;
        }
        UCAppConfig uCAppConfig = (UCAppConfig) other;
        return Intrinsics.areEqual(this.pluginUrl, uCAppConfig.pluginUrl) && Intrinsics.areEqual(this.pluginEnv, uCAppConfig.pluginEnv) && Intrinsics.areEqual(this.domain, uCAppConfig.domain);
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final String getPluginEnv() {
        return this.pluginEnv;
    }

    @Nullable
    public final String getPluginUrl() {
        return this.pluginUrl;
    }

    public int hashCode() {
        String str = this.pluginUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pluginEnv;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.domain;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String json = GsonInstrumentation.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
