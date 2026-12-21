package com.allegion.accesshub.api;

import com.allegion.accesshub.enums.Header;
import com.allegion.accesshub.exceptions.AlMAHException;
import com.allegion.accesshub.interfaces.HubConfiguration;
import com.allegion.alsecurity.AlEcc;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.amplitude.core.events.Identify;
import java.nio.charset.Charset;
import java.security.PrivateKey;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Request;
import org.bouncycastle.util.encoders.Base64;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesshub/api/AlMAHHeaderBuilder;", "", "Lokhttp3/Request$Builder;", "builder", "", "Lcom/allegion/accesshub/enums/Header;", "headers", "", "body", "Lcom/allegion/accesshub/interfaces/HubConfiguration;", "config", "", "headerBuilder", "(Lokhttp3/Request$Builder;[Lcom/allegion/accesshub/enums/Header;Ljava/lang/String;Lcom/allegion/accesshub/interfaces/HubConfiguration;)V", "<init>", "()V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class AlMAHHeaderBuilder {

    @NotNull
    public static final AlMAHHeaderBuilder INSTANCE = new AlMAHHeaderBuilder();
    private static int a = 3600000;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 3})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Header.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Header.CONTENT_TYPE_JSON.ordinal()] = 1;
            iArr[Header.SUBSCRIPTION_KEY.ordinal()] = 2;
            iArr[Header.DEVICE_SIG.ordinal()] = 3;
            iArr[Header.AUTH.ordinal()] = 4;
            iArr[Header.AUTOMATED_TEST.ordinal()] = 5;
        }
    }

    private AlMAHHeaderBuilder() {
    }

    private static void a(Request.Builder builder, HubConfiguration hubConfiguration) throws AlMAHException {
        String string = hubConfiguration.getDeviceID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "config.deviceID.toString()");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-d'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = string + "_" + simpleDateFormat.format(Long.valueOf(new Date().getTime() + ((long) a)));
        AlEcc alEcc = new AlEcc();
        try {
            PrivateKey deviceSigningKey = hubConfiguration.getDeviceSigningKey();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = (str + ":" + Hex.toHexString(alEcc.sign(deviceSigningKey, bytes))).getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            builder.addHeader(Header.AUTH.getValue(), "Maa " + Base64.toBase64String(bytes2));
        } catch (AlSecurityException e) {
            throw new AlMAHException("Exception thrown getting device keys", e);
        }
    }

    public final void headerBuilder(@NotNull Request.Builder builder, @NotNull Header[] headers, @Nullable String body, @NotNull HubConfiguration config) throws AlMAHException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(config, "config");
        Objects.requireNonNull(headers, "Headers are null");
        for (Header header : headers) {
            int i = WhenMappings.$EnumSwitchMapping$0[header.ordinal()];
            if (i == 1) {
                builder.addHeader(Header.CONTENT_TYPE_JSON.getValue(), "application/json");
            } else if (i == 2) {
                String value = Header.SUBSCRIPTION_KEY.getValue();
                String string = config.getSubscriptionKey().toString();
                Intrinsics.checkNotNullExpressionValue(string, "config.subscriptionKey.toString()");
                builder.addHeader(value, StringsKt.replace$default(string, Identify.UNSET_VALUE, "", false, 4, (Object) null));
            } else if (i == 3) {
                Objects.requireNonNull(body, "Body is null and required for device signature header");
                Intrinsics.checkNotNullExpressionValue(body, "Objects.requireNonNull<S…er\"\n                    )");
                AlEcc alEcc = new AlEcc();
                try {
                    PrivateKey deviceSigningKey = config.getDeviceSigningKey();
                    byte[] bytes = body.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    builder.addHeader(Header.DEVICE_SIG.getValue(), Hex.toHexString(alEcc.sign(deviceSigningKey, bytes)));
                } catch (AlSecurityException e) {
                    throw new AlMAHException("Exception thrown getting device keys", e);
                }
            } else if (i == 4) {
                a(builder, config);
            } else if (i == 5) {
                builder.addHeader(Header.AUTOMATED_TEST.getValue(), "true");
            }
        }
    }
}
