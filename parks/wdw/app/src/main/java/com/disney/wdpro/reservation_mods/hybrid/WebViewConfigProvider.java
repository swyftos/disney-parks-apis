package com.disney.wdpro.reservation_mods.hybrid;

import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import en.f;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider;", "", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;", "configuration", "Len/f;", "decryptionHandler", "<init>", "(Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;Len/f;)V", "", "checkViewIsSet", "()V", "Ljava/io/InputStream;", "input", "", "newValue", "replaceInInputStream", "(Ljava/io/InputStream;Ljava/lang/String;)Ljava/io/InputStream;", "openEnvHybridWebConfigFile", "()Ljava/io/InputStream;", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "path", "readEncryptedFile", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "getSuccessNavigationCallback", "()Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;", "Len/f;", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "cancelView", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "getCancelView", "()Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "setCancelView", "(Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;)V", "Companion", "MessageProtocol", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWebViewConfigProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewConfigProvider.kt\ncom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,112:1\n1#2:113\n32#3,2:114\n*S KotlinDebug\n*F\n+ 1 WebViewConfigProvider.kt\ncom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider\n*L\n66#1:114,2\n*E\n"})
public final class WebViewConfigProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String EMPTY_STRING = "";

    @Deprecated
    @NotNull
    public static final String ENVIRONMENT_KEY = "{environment}";

    @Deprecated
    @NotNull
    public static final String HYBRID_FILENAME = "hybrid";

    @Deprecated
    @NotNull
    public static final String NULL_VALUE = "null";

    @Deprecated
    @NotNull
    public static final String PROD_ENV = "production";

    @Deprecated
    @NotNull
    public static final String RESERVATION_NUMBER_PLACEHOLDER = "{reservationNumber}";
    public CancelReservationPresenter.CancelWebView cancelView;

    @NotNull
    private ReservationModsConfiguration configuration;

    @NotNull
    private f decryptionHandler;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider$Companion;", "", "<init>", "()V", "PROD_ENV", "", "HYBRID_FILENAME", "ENVIRONMENT_KEY", "RESERVATION_NUMBER_PLACEHOLDER", "EMPTY_STRING", "NULL_VALUE", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider$MessageProtocol;", "", "<init>", "()V", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MessageProtocol {

        @NotNull
        public static final String CANCEL_RESERVATION_SUCCESS_MESSAGE = "SUCCESS";

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final Pattern PHONE_LINK_PATTERN;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider$MessageProtocol$Companion;", "", "<init>", "()V", "CANCEL_RESERVATION_SUCCESS_MESSAGE", "", "PHONE_LINK_PATTERN", "Ljava/util/regex/Pattern;", "getPHONE_LINK_PATTERN", "()Ljava/util/regex/Pattern;", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Pattern getPHONE_LINK_PATTERN() {
                return MessageProtocol.PHONE_LINK_PATTERN;
            }

            private Companion() {
            }
        }

        static {
            Pattern patternCompile = Pattern.compile("tel:\\s*(.+)");
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            PHONE_LINK_PATTERN = patternCompile;
        }
    }

    @Inject
    public WebViewConfigProvider(@NotNull ReservationModsConfiguration reservationModsConfiguration, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(reservationModsConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(fVar, "decryptionHandler");
        this.configuration = reservationModsConfiguration;
        this.decryptionHandler = fVar;
    }

    private final void checkViewIsSet() {
        if (this.cancelView == null) {
            throw new IllegalStateException("Please set activity host.");
        }
    }

    private final InputStream openEnvHybridWebConfigFile() {
        byte[] bytes;
        try {
            String encryptedFile = readEncryptedFile("hybrid.bin");
            if (encryptedFile != null) {
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                bytes = encryptedFile.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            return new ByteArrayInputStream(bytes);
        } catch (Exception unused) {
            throw new IllegalStateException("No configuration provided for this environment " + this.configuration.getEnvironmentName());
        }
    }

    private final InputStream replaceInInputStream(InputStream input, String newValue) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(input, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            String strReplace$default = StringsKt.replace$default(text, ENVIRONMENT_KEY, newValue, false, 4, (Object) null);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = strReplace$default.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new ByteArrayInputStream(bytes);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final CancelReservationPresenter.CancelWebView getCancelView() {
        CancelReservationPresenter.CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            return cancelWebView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelView");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    @NotNull
    public final HybridWebConfig getHybridWebConfig() {
        String strReplace$default;
        String reservationNumber;
        checkViewIsSet();
        String environmentName = this.configuration.getEnvironmentName();
        InputStream inputStreamOpenEnvHybridWebConfigFile = openEnvHybridWebConfigFile();
        Intrinsics.checkNotNull(environmentName);
        StringBuilder sb = new StringBuilder(environmentName);
        if (Intrinsics.areEqual(environmentName, "production")) {
            sb = null;
        }
        if (sb != null) {
            sb.append(".");
        } else {
            sb = null;
        }
        HybridWebConfig hybridWebConfig = (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(replaceInInputStream(inputStreamOpenEnvHybridWebConfigFile, String.valueOf(sb)))), HybridWebConfig.class);
        if (hybridWebConfig == null) {
            throw new IllegalStateException("Configuration entry points and start URL should exist.");
        }
        for (EntryPointsConfig entryPointsConfig : hybridWebConfig.getEntryPoints()) {
            String startUrl = entryPointsConfig.getStartUrl();
            if (startUrl == null) {
                strReplace$default = null;
            } else {
                ResortItem reservationItem = getCancelView().getReservationItem();
                if (reservationItem == null || (reservationNumber = reservationItem.getReservationNumber()) == null) {
                    reservationNumber = "";
                }
                String strReplace = StringsKt.replace(startUrl, RESERVATION_NUMBER_PLACEHOLDER, reservationNumber, true);
                if (strReplace != null) {
                    strReplace$default = StringsKt.replace$default(strReplace, NULL_VALUE, "", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
            }
            entryPointsConfig.setStartUrl(strReplace$default);
            if (!b0.INSTANCE.a()) {
                entryPointsConfig.setRequiresSSO(false);
            }
        }
        return hybridWebConfig;
    }

    @Nullable
    public final ReservationModsConfiguration.CancelReservationCallback getSuccessNavigationCallback() {
        return this.configuration.getCancelReservationCallback();
    }

    @Nullable
    public final String readEncryptedFile(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.decryptionHandler.decryptAssetFile(path);
    }

    public final void setCancelView(@NotNull CancelReservationPresenter.CancelWebView cancelWebView) {
        Intrinsics.checkNotNullParameter(cancelWebView, "<set-?>");
        this.cancelView = cancelWebView;
    }
}
