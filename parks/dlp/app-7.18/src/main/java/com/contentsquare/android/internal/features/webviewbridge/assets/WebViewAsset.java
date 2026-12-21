package com.contentsquare.android.internal.features.webviewbridge.assets;

import androidx.webkit.ProxyConfig;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Serializable
public final class WebViewAsset {

    @NotNull
    public static final c Companion = new c();

    @NotNull
    public static final List<String> h = CollectionsKt.listOf(new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS});

    @NotNull
    public static final Lazy<MessageDigest> i = LazyKt.lazy(b.a);

    @NotNull
    public static final Logger j = new Logger("WebViewAsset");

    @JvmField
    @NotNull
    public static final KSerializer<Object>[] k = {null, null, null, null, null, EnumsKt.createSimpleEnumSerializer("com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset.AssetType", a.values()), null};

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @Nullable
    public WebViewAssetContent d;

    @Nullable
    public final String e;

    @NotNull
    public final a f;

    @Nullable
    public String g;

    public enum a {
        DATA_CSS,
        DATA,
        REMOTE,
        UNSUPPORTED
    }

    public static final class b extends Lambda implements Function0<MessageDigest> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            return MessageDigest.getInstance("SHA-256");
        }
    }

    public static final class c {
        @NotNull
        public final KSerializer<WebViewAsset> serializer() {
            return WebViewAsset$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public WebViewAsset(int i2, @SerialName("assetId") String str, @SerialName("assetRawPath") String str2, @SerialName("assetBasePath") String str3, @SerialName("retrievedAssetContent") WebViewAssetContent webViewAssetContent, String str4, a aVar, String str5) {
        String hexString;
        byte[] bArr;
        if (7 != (i2 & 7)) {
            WebViewAsset$$serializer.INSTANCE.getClass();
            PluginExceptionsKt.throwMissingFieldException(i2, 7, WebViewAsset$$serializer.a);
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = webViewAssetContent;
        }
        if ((i2 & 16) == 0) {
            WebViewAssetContent webViewAssetContent2 = this.d;
            if (webViewAssetContent2 == null || (bArr = webViewAssetContent2.c) == null) {
                hexString = null;
            } else {
                Companion.getClass();
                Object value = i.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-hashMessageDigest>(...)");
                byte[] bArrDigest = ((MessageDigest) value).digest(bArr);
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "hashMessageDigest.digest(it)");
                hexString = ExtensionsKt.toHexString(bArrDigest);
            }
            this.e = hexString;
        } else {
            this.e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f = b() ? a.DATA_CSS : a() ? a.DATA : c() ? a.REMOTE : a.UNSUPPORTED;
        } else {
            this.f = aVar;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
    }

    public final boolean a() {
        return (this.d == null && this.e == null) ? false : true;
    }

    public final boolean b() {
        if (!a()) {
            return false;
        }
        WebViewAssetContent webViewAssetContent = this.d;
        return Intrinsics.areEqual(webViewAssetContent != null ? webViewAssetContent.a : null, "text/css") || StringsKt.endsWith$default(this.a, ".css", false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    public final boolean c() {
        boolean zContains;
        List groupValues;
        if (a()) {
            return false;
        }
        String str = this.a;
        if (str != null) {
            String str2 = null;
            MatchResult matchResultFind$default = Regex.find$default(new Regex("^(.*?)://([^:/]+)(?:\\d+)?"), str, 0, 2, (Object) null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str2 = (String) CollectionsKt.getOrNull(groupValues, 1);
            }
            if (str2 != null) {
                List<String> list = h;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                zContains = list.contains(lowerCase);
                if (!zContains) {
                    j.w("Unsupported scheme found: " + str2 + " in " + str);
                }
            } else {
                zContains = false;
            }
        } else {
            zContains = false;
        }
        return zContains;
    }

    public WebViewAsset(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable WebViewAssetContent webViewAssetContent) {
        String hexString;
        Intrinsics.checkNotNullParameter(str, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(str2, "rawPath");
        Intrinsics.checkNotNullParameter(str3, "basePath");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = webViewAssetContent;
        byte[] bArr = webViewAssetContent.c;
        if (bArr != null) {
            Companion.getClass();
            Object value = i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-hashMessageDigest>(...)");
            byte[] bArrDigest = ((MessageDigest) value).digest(bArr);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "hashMessageDigest.digest(it)");
            hexString = ExtensionsKt.toHexString(bArrDigest);
        } else {
            hexString = null;
        }
        this.e = hexString;
        this.f = b() ? a.DATA_CSS : a() ? a.DATA : c() ? a.REMOTE : a.UNSUPPORTED;
    }
}
