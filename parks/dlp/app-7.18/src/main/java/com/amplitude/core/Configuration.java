package com.amplitude.core;

import androidx.profileinstaller.ProfileVerifier;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.IngestionMetadata;
import com.amplitude.core.events.Plan;
import com.amplitude.core.utilities.ConsoleLoggerProvider;
import com.amplitude.core.utilities.InMemoryStorageProvider;
import com.amplitude.core.utilities.http.HttpClientInterface;
import com.amplitude.id.IMIdentityStorageProvider;
import com.amplitude.id.IdentityStorageProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bR\b\u0016\u0018\u0000 |2\u00020\u0001:\u0001|B»\u0002\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012F\b\u0002\u0010\u0010\u001a@\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011j\u0004\u0018\u0001`\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+¢\u0006\u0002\u0010,J\r\u0010x\u001a\u00020\u0003H\u0000¢\u0006\u0002\byJ\b\u0010z\u001a\u00020\tH\u0002J\u0006\u0010{\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.RX\u0010\u0010\u001a@\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011j\u0004\u0018\u0001`\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010(\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00105R\u001a\u0010\u0006\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010\u0019\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00107\"\u0004\b;\u00109R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00107\"\u0004\b=\u00109R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010\"\u001a\u00020#X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010$\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010%\u001a\u00020&X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010\u0007\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010.\"\u0004\bS\u00105R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010Z\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001e\u0010'\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u0010\n\u0002\u0010_\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010.\"\u0004\be\u00105R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010.\"\u0004\bk\u00105R\u001a\u0010\u001b\u001a\u00020\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001e\u0010)\u001a\u0004\u0018\u00010#X\u0096\u000e¢\u0006\u0010\n\u0002\u0010t\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010GR\u001a\u0010\u001a\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010a\"\u0004\bw\u0010c¨\u0006}"}, d2 = {"Lcom/amplitude/core/Configuration;", "", "apiKey", "", "flushQueueSize", "", "flushIntervalMillis", "instanceName", "optOut", "", "storageProvider", "Lcom/amplitude/core/StorageProvider;", "loggerProvider", "Lcom/amplitude/core/LoggerProvider;", "minIdLength", "partnerId", "callback", "Lkotlin/Function3;", "Lcom/amplitude/core/events/BaseEvent;", "Lkotlin/ParameterName;", "name", "status", "message", "", "Lcom/amplitude/core/EventCallBack;", "flushMaxRetries", "useBatch", "serverZone", "Lcom/amplitude/core/ServerZone;", "serverUrl", "plan", "Lcom/amplitude/core/events/Plan;", "ingestionMetadata", "Lcom/amplitude/core/events/IngestionMetadata;", "identifyBatchIntervalMillis", "", "identifyInterceptStorageProvider", "identityStorageProvider", "Lcom/amplitude/id/IdentityStorageProvider;", "offline", "deviceId", "sessionId", "httpClient", "Lcom/amplitude/core/utilities/http/HttpClientInterface;", "(Ljava/lang/String;IILjava/lang/String;ZLcom/amplitude/core/StorageProvider;Lcom/amplitude/core/LoggerProvider;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function3;IZLcom/amplitude/core/ServerZone;Ljava/lang/String;Lcom/amplitude/core/events/Plan;Lcom/amplitude/core/events/IngestionMetadata;JLcom/amplitude/core/StorageProvider;Lcom/amplitude/id/IdentityStorageProvider;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Lcom/amplitude/core/utilities/http/HttpClientInterface;)V", "getApiKey", "()Ljava/lang/String;", "getCallback", "()Lkotlin/jvm/functions/Function3;", "setCallback", "(Lkotlin/jvm/functions/Function3;)V", "getDeviceId", "setDeviceId", "(Ljava/lang/String;)V", "getFlushIntervalMillis", "()I", "setFlushIntervalMillis", "(I)V", "getFlushMaxRetries", "setFlushMaxRetries", "getFlushQueueSize", "setFlushQueueSize", "getHttpClient", "()Lcom/amplitude/core/utilities/http/HttpClientInterface;", "setHttpClient", "(Lcom/amplitude/core/utilities/http/HttpClientInterface;)V", "getIdentifyBatchIntervalMillis", "()J", "setIdentifyBatchIntervalMillis", "(J)V", "getIdentifyInterceptStorageProvider", "()Lcom/amplitude/core/StorageProvider;", "setIdentifyInterceptStorageProvider", "(Lcom/amplitude/core/StorageProvider;)V", "getIdentityStorageProvider", "()Lcom/amplitude/id/IdentityStorageProvider;", "setIdentityStorageProvider", "(Lcom/amplitude/id/IdentityStorageProvider;)V", "getIngestionMetadata", "()Lcom/amplitude/core/events/IngestionMetadata;", "setIngestionMetadata", "(Lcom/amplitude/core/events/IngestionMetadata;)V", "getInstanceName", "setInstanceName", "getLoggerProvider", "()Lcom/amplitude/core/LoggerProvider;", "getMinIdLength", "()Ljava/lang/Integer;", "setMinIdLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOffline", "()Ljava/lang/Boolean;", "setOffline", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOptOut", "()Z", "setOptOut", "(Z)V", "getPartnerId", "setPartnerId", "getPlan", "()Lcom/amplitude/core/events/Plan;", "setPlan", "(Lcom/amplitude/core/events/Plan;)V", "getServerUrl", "setServerUrl", "getServerZone", "()Lcom/amplitude/core/ServerZone;", "setServerZone", "(Lcom/amplitude/core/ServerZone;)V", "getSessionId", "()Ljava/lang/Long;", "setSessionId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStorageProvider", "getUseBatch", "setUseBatch", "getApiHost", "getApiHost$core", "isMinIdLengthValid", "isValid", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Configuration {

    @NotNull
    public static final String DEFAULT_INSTANCE = "$default_instance";
    public static final int FLUSH_INTERVAL_MILLIS = 30000;
    public static final int FLUSH_MAX_RETRIES = 5;
    public static final int FLUSH_QUEUE_SIZE = 30;
    public static final long IDENTIFY_BATCH_INTERVAL_MILLIS = 30000;
    private final String apiKey;
    private Function3 callback;
    private String deviceId;
    private int flushIntervalMillis;
    private int flushMaxRetries;
    private int flushQueueSize;
    private HttpClientInterface httpClient;
    private long identifyBatchIntervalMillis;
    private StorageProvider identifyInterceptStorageProvider;
    private IdentityStorageProvider identityStorageProvider;
    private IngestionMetadata ingestionMetadata;
    private String instanceName;
    private final LoggerProvider loggerProvider;
    private Integer minIdLength;
    private Boolean offline;
    private boolean optOut;
    private String partnerId;
    private Plan plan;
    private String serverUrl;
    private ServerZone serverZone;
    private Long sessionId;
    private final StorageProvider storageProvider;
    private boolean useBatch;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str) {
        this(str, 0, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388606, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i) {
        this(str, i, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388604, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2) {
        this(str, i, i2, null, false, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388600, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2) {
        this(str, i, i2, str2, false, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388592, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z) {
        this(str, i, i2, str2, z, null, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388576, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider) {
        this(str, i, i2, str2, z, storageProvider, null, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388544, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, null, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388480, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, null, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388352, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, null, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8388096, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, 0, false, null, null, null, null, 0L, null, null, null, null, null, null, 8387584, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, false, null, null, null, null, 0L, null, null, null, null, null, null, 8386560, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, null, null, null, null, 0L, null, null, null, null, null, null, 8384512, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, null, null, null, 0L, null, null, null, null, null, null, 8380416, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, null, null, 0L, null, null, null, null, null, null, 8372224, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, null, 0L, null, null, null, null, null, null, 8355840, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, 0L, null, null, null, null, null, null, 8323072, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, null, null, null, null, null, null, 8257536, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, storageProvider2, null, null, null, null, null, 8126464, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, storageProvider2, identityStorageProvider, null, null, null, null, 7864320, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, @Nullable Boolean bool) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, storageProvider2, identityStorageProvider, bool, null, null, null, 7340032, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, @Nullable Boolean bool, @Nullable String str5) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, storageProvider2, identityStorageProvider, bool, str5, null, null, 6291456, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, @Nullable Boolean bool, @Nullable String str5, @Nullable Long l) {
        this(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j, storageProvider2, identityStorageProvider, bool, str5, l, null, 4194304, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    @JvmOverloads
    public Configuration(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, long j, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, @Nullable Boolean bool, @Nullable String str5, @Nullable Long l, @Nullable HttpClientInterface httpClientInterface) {
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
        this.apiKey = str;
        this.flushQueueSize = i;
        this.flushIntervalMillis = i2;
        this.instanceName = str2;
        this.optOut = z;
        this.storageProvider = storageProvider;
        this.loggerProvider = loggerProvider;
        this.minIdLength = num;
        this.partnerId = str3;
        this.callback = function3;
        this.flushMaxRetries = i3;
        this.useBatch = z2;
        this.serverZone = serverZone;
        this.serverUrl = str4;
        this.plan = plan;
        this.ingestionMetadata = ingestionMetadata;
        this.identifyBatchIntervalMillis = j;
        this.identifyInterceptStorageProvider = storageProvider2;
        this.identityStorageProvider = identityStorageProvider;
        this.offline = bool;
        this.deviceId = str5;
        this.sessionId = l;
        this.httpClient = httpClientInterface;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    public int getFlushQueueSize() {
        return this.flushQueueSize;
    }

    public void setFlushQueueSize(int i) {
        this.flushQueueSize = i;
    }

    public int getFlushIntervalMillis() {
        return this.flushIntervalMillis;
    }

    public void setFlushIntervalMillis(int i) {
        this.flushIntervalMillis = i;
    }

    public /* synthetic */ Configuration(String str, int i, int i2, String str2, boolean z, StorageProvider storageProvider, LoggerProvider loggerProvider, Integer num, String str3, Function3 function3, int i3, boolean z2, ServerZone serverZone, String str4, Plan plan, IngestionMetadata ingestionMetadata, long j, StorageProvider storageProvider2, IdentityStorageProvider identityStorageProvider, Boolean bool, String str5, Long l, HttpClientInterface httpClientInterface, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? 30 : i, (i4 & 4) != 0 ? 30000 : i2, (i4 & 8) != 0 ? DEFAULT_INSTANCE : str2, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? new InMemoryStorageProvider() : storageProvider, (i4 & 64) != 0 ? new ConsoleLoggerProvider() : loggerProvider, (i4 & 128) != 0 ? null : num, (i4 & 256) != 0 ? null : str3, (i4 & 512) != 0 ? null : function3, (i4 & 1024) != 0 ? 5 : i3, (i4 & 2048) == 0 ? z2 : false, (i4 & 4096) != 0 ? ServerZone.US : serverZone, (i4 & 8192) != 0 ? null : str4, (i4 & 16384) != 0 ? null : plan, (i4 & 32768) != 0 ? null : ingestionMetadata, (i4 & 65536) != 0 ? 30000L : j, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ) != 0 ? new InMemoryStorageProvider() : storageProvider2, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION) != 0 ? new IMIdentityStorageProvider() : identityStorageProvider, (i4 & 524288) != 0 ? Boolean.FALSE : bool, (i4 & com.amazonaws.services.s3.internal.Constants.MB) != 0 ? null : str5, (i4 & 2097152) != 0 ? null : l, (i4 & 4194304) == 0 ? httpClientInterface : null);
    }

    @NotNull
    public String getInstanceName() {
        return this.instanceName;
    }

    public void setInstanceName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instanceName = str;
    }

    public boolean getOptOut() {
        return this.optOut;
    }

    public void setOptOut(boolean z) {
        this.optOut = z;
    }

    @NotNull
    public StorageProvider getStorageProvider() {
        return this.storageProvider;
    }

    @NotNull
    public LoggerProvider getLoggerProvider() {
        return this.loggerProvider;
    }

    @Nullable
    public Integer getMinIdLength() {
        return this.minIdLength;
    }

    public void setMinIdLength(@Nullable Integer num) {
        this.minIdLength = num;
    }

    @Nullable
    public String getPartnerId() {
        return this.partnerId;
    }

    public void setPartnerId(@Nullable String str) {
        this.partnerId = str;
    }

    @Nullable
    public Function3<BaseEvent, Integer, String, Unit> getCallback() {
        return this.callback;
    }

    public void setCallback(@Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3) {
        this.callback = function3;
    }

    public int getFlushMaxRetries() {
        return this.flushMaxRetries;
    }

    public void setFlushMaxRetries(int i) {
        this.flushMaxRetries = i;
    }

    public boolean getUseBatch() {
        return this.useBatch;
    }

    public void setUseBatch(boolean z) {
        this.useBatch = z;
    }

    @NotNull
    public ServerZone getServerZone() {
        return this.serverZone;
    }

    public void setServerZone(@NotNull ServerZone serverZone) {
        Intrinsics.checkNotNullParameter(serverZone, "<set-?>");
        this.serverZone = serverZone;
    }

    @Nullable
    public String getServerUrl() {
        return this.serverUrl;
    }

    public void setServerUrl(@Nullable String str) {
        this.serverUrl = str;
    }

    @Nullable
    public Plan getPlan() {
        return this.plan;
    }

    public void setPlan(@Nullable Plan plan) {
        this.plan = plan;
    }

    @Nullable
    public IngestionMetadata getIngestionMetadata() {
        return this.ingestionMetadata;
    }

    public void setIngestionMetadata(@Nullable IngestionMetadata ingestionMetadata) {
        this.ingestionMetadata = ingestionMetadata;
    }

    public long getIdentifyBatchIntervalMillis() {
        return this.identifyBatchIntervalMillis;
    }

    public void setIdentifyBatchIntervalMillis(long j) {
        this.identifyBatchIntervalMillis = j;
    }

    @NotNull
    public StorageProvider getIdentifyInterceptStorageProvider() {
        return this.identifyInterceptStorageProvider;
    }

    public void setIdentifyInterceptStorageProvider(@NotNull StorageProvider storageProvider) {
        Intrinsics.checkNotNullParameter(storageProvider, "<set-?>");
        this.identifyInterceptStorageProvider = storageProvider;
    }

    @NotNull
    public IdentityStorageProvider getIdentityStorageProvider() {
        return this.identityStorageProvider;
    }

    public void setIdentityStorageProvider(@NotNull IdentityStorageProvider identityStorageProvider) {
        Intrinsics.checkNotNullParameter(identityStorageProvider, "<set-?>");
        this.identityStorageProvider = identityStorageProvider;
    }

    @Nullable
    public Boolean getOffline() {
        return this.offline;
    }

    public void setOffline(@Nullable Boolean bool) {
        this.offline = bool;
    }

    @Nullable
    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    @Nullable
    public Long getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(@Nullable Long l) {
        this.sessionId = l;
    }

    @Nullable
    public HttpClientInterface getHttpClient() {
        return this.httpClient;
    }

    public void setHttpClient(@Nullable HttpClientInterface httpClientInterface) {
        this.httpClient = httpClientInterface;
    }

    public final boolean isValid() {
        return !StringsKt.isBlank(this.apiKey) && getFlushQueueSize() > 0 && getFlushIntervalMillis() > 0 && isMinIdLengthValid();
    }

    private final boolean isMinIdLengthValid() {
        Integer minIdLength = getMinIdLength();
        return minIdLength == null || minIdLength.intValue() > 0;
    }

    @NotNull
    public final String getApiHost$core() {
        String str;
        String serverUrl = getServerUrl();
        if (serverUrl != null) {
            return serverUrl;
        }
        ServerZone serverZone = getServerZone();
        ServerZone serverZone2 = ServerZone.EU;
        if (serverZone == serverZone2 && getUseBatch()) {
            str = Constants.EU_BATCH_API_HOST;
        } else if (getServerZone() == serverZone2) {
            str = Constants.EU_DEFAULT_API_HOST;
        } else {
            str = getUseBatch() ? Constants.BATCH_API_HOST : Constants.DEFAULT_API_HOST;
        }
        return str;
    }
}
