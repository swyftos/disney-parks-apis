package com.amplitude.android;

import android.content.Context;
import androidx.profileinstaller.ProfileVerifier;
import androidx.work.WorkInfo;
import ch.qos.logback.core.CoreConstants;
import com.amazonaws.services.s3.internal.Constants;
import com.amplitude.android.storage.AndroidStorageContextV3;
import com.amplitude.android.utilities.AndroidLoggerProvider;
import com.amplitude.core.LoggerProvider;
import com.amplitude.core.ServerZone;
import com.amplitude.core.StorageProvider;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.IngestionMetadata;
import com.amplitude.core.events.Plan;
import com.amplitude.core.utilities.http.HttpClientInterface;
import com.amplitude.id.IdentityStorageProvider;
import java.io.File;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\ba\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 ¶\u00012\u00020\u0001:\u0002¶\u0001B±\u0003\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012F\b\u0002\u0010\u0012\u001a@\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0013j\u0004\u0018\u0001`\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020\u000b\u0012\b\b\u0002\u0010&\u001a\u00020\u000b\u0012\b\b\u0002\u0010'\u001a\u00020(\u0012\b\b\u0002\u0010)\u001a\u00020\u000b\u0012\b\b\u0002\u0010*\u001a\u00020\u000b\u0012\b\b\u0002\u0010+\u001a\u00020\u000b\u0012\b\b\u0002\u0010,\u001a\u00020-\u0012\b\b\u0002\u0010.\u001a\u00020\u000b\u0012\b\b\u0002\u0010/\u001a\u000200\u0012\b\b\u0002\u00101\u001a\u00020-\u0012\b\b\u0002\u00102\u001a\u00020\r\u0012\b\b\u0002\u00103\u001a\u000204\u0012\b\b\u0002\u00105\u001a\u00020\u000b\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010:¢\u0006\u0002\u0010;B«\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012F\b\u0002\u0010\u0012\u001a@\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0013j\u0004\u0018\u0001`\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020\u000b\u0012\b\b\u0002\u0010&\u001a\u00020\u000b\u0012\b\b\u0002\u0010'\u001a\u00020(\u0012\b\b\u0002\u0010)\u001a\u00020\u000b\u0012\b\b\u0002\u0010*\u001a\u00020\u000b\u0012\b\b\u0002\u0010+\u001a\u00020\u000b\u0012\b\b\u0002\u0010,\u001a\u00020-\u0012\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=\u0012\b\b\u0002\u00101\u001a\u00020-\u0012\b\b\u0002\u00102\u001a\u00020\r\u0012\b\b\u0002\u00103\u001a\u000204\u0012\b\b\u0002\u00105\u001a\u00020\u000b\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010:¢\u0006\u0002\u0010?J\u0010\u0010³\u0001\u001a\u00030£\u0001H\u0000¢\u0006\u0003\b´\u0001J\r\u0010µ\u0001\u001a\u00020\u0019*\u000200H\u0002R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020>0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=8F¢\u0006\u0006\u001a\u0004\bB\u0010CRX\u0010\u0012\u001a@\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0013j\u0004\u0018\u0001`\u001aX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR,\u0010/\u001a\u0002002\u0006\u0010J\u001a\u0002008\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001c\u00107\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010)\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010+\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010V\"\u0004\bZ\u0010XR\u001a\u0010\b\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010\u001b\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\\\"\u0004\b`\u0010^R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\\\"\u0004\bb\u0010^R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u00101\u001a\u00020-X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u00102\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u00103\u001a\u000204X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001a\u0010\t\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010R\"\u0004\bx\u0010TR\u001a\u0010*\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010V\"\u0004\bz\u0010XR\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001b\u00105\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010V\"\u0005\b\u0080\u0001\u0010XR#\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u0085\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010h\"\u0005\b\u0087\u0001\u0010jR\u001c\u0010&\u001a\u00020\u000bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010V\"\u0005\b\u0089\u0001\u0010XR#\u00106\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u008e\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010V\"\u0005\b\u0090\u0001\u0010XR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010R\"\u0005\b\u0092\u0001\u0010TR \u0010 \u001a\u0004\u0018\u00010!X\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010R\"\u0005\b\u0098\u0001\u0010TR\u001e\u0010\u001d\u001a\u00020\u001eX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R#\u00108\u001a\u0004\u0018\u00010-X\u0096\u000e¢\u0006\u0015\n\u0003\u0010¡\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010l\"\u0005\b¥\u0001\u0010nR\u001e\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R-\u0010.\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b8F@FX\u0087\u000e¢\u0006\u0015\u0012\u0005\bª\u0001\u0010L\u001a\u0005\b«\u0001\u0010V\"\u0005\b¬\u0001\u0010XR\u001c\u0010$\u001a\u00020\u000bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010V\"\u0005\b®\u0001\u0010XR\u001c\u0010%\u001a\u00020\u000bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010V\"\u0005\b°\u0001\u0010XR\u001c\u0010\u001c\u001a\u00020\u000bX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010V\"\u0005\b²\u0001\u0010X¨\u0006·\u0001"}, d2 = {"Lcom/amplitude/android/Configuration;", "Lcom/amplitude/core/Configuration;", "apiKey", "", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "flushQueueSize", "", "flushIntervalMillis", "instanceName", "optOut", "", "storageProvider", "Lcom/amplitude/core/StorageProvider;", "loggerProvider", "Lcom/amplitude/core/LoggerProvider;", "minIdLength", "partnerId", "callback", "Lkotlin/Function3;", "Lcom/amplitude/core/events/BaseEvent;", "Lkotlin/ParameterName;", "name", "status", "message", "", "Lcom/amplitude/core/EventCallBack;", "flushMaxRetries", "useBatch", "serverZone", "Lcom/amplitude/core/ServerZone;", "serverUrl", "plan", "Lcom/amplitude/core/events/Plan;", "ingestionMetadata", "Lcom/amplitude/core/events/IngestionMetadata;", "useAdvertisingIdForDeviceId", "useAppSetIdForDeviceId", "newDeviceIdPerInstall", "trackingOptions", "Lcom/amplitude/android/TrackingOptions;", "enableCoppaControl", "locationListening", "flushEventsOnClose", "minTimeBetweenSessionsMillis", "", "trackingSessionEvents", "defaultTracking", "Lcom/amplitude/android/DefaultTrackingOptions;", "identifyBatchIntervalMillis", "identifyInterceptStorageProvider", "identityStorageProvider", "Lcom/amplitude/id/IdentityStorageProvider;", "migrateLegacyData", "offline", "deviceId", "sessionId", "httpClient", "Lcom/amplitude/core/utilities/http/HttpClientInterface;", "(Ljava/lang/String;Landroid/content/Context;IILjava/lang/String;ZLcom/amplitude/core/StorageProvider;Lcom/amplitude/core/LoggerProvider;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function3;IZLcom/amplitude/core/ServerZone;Ljava/lang/String;Lcom/amplitude/core/events/Plan;Lcom/amplitude/core/events/IngestionMetadata;ZZZLcom/amplitude/android/TrackingOptions;ZZZJZLcom/amplitude/android/DefaultTrackingOptions;JLcom/amplitude/core/StorageProvider;Lcom/amplitude/id/IdentityStorageProvider;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Lcom/amplitude/core/utilities/http/HttpClientInterface;)V", "autocapture", "", "Lcom/amplitude/android/AutocaptureOption;", "(Ljava/lang/String;Landroid/content/Context;IILjava/lang/String;ZLcom/amplitude/core/StorageProvider;Lcom/amplitude/core/LoggerProvider;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function3;IZLcom/amplitude/core/ServerZone;Ljava/lang/String;Lcom/amplitude/core/events/Plan;Lcom/amplitude/core/events/IngestionMetadata;ZZZLcom/amplitude/android/TrackingOptions;ZZZJLjava/util/Set;JLcom/amplitude/core/StorageProvider;Lcom/amplitude/id/IdentityStorageProvider;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Lcom/amplitude/core/utilities/http/HttpClientInterface;)V", "_autocapture", "", "getAutocapture", "()Ljava/util/Set;", "getCallback", "()Lkotlin/jvm/functions/Function3;", "setCallback", "(Lkotlin/jvm/functions/Function3;)V", "getContext", "()Landroid/content/Context;", "value", "getDefaultTracking$annotations", "()V", "getDefaultTracking", "()Lcom/amplitude/android/DefaultTrackingOptions;", "setDefaultTracking", "(Lcom/amplitude/android/DefaultTrackingOptions;)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getEnableCoppaControl", "()Z", "setEnableCoppaControl", "(Z)V", "getFlushEventsOnClose", "setFlushEventsOnClose", "getFlushIntervalMillis", "()I", "setFlushIntervalMillis", "(I)V", "getFlushMaxRetries", "setFlushMaxRetries", "getFlushQueueSize", "setFlushQueueSize", "getHttpClient", "()Lcom/amplitude/core/utilities/http/HttpClientInterface;", "setHttpClient", "(Lcom/amplitude/core/utilities/http/HttpClientInterface;)V", "getIdentifyBatchIntervalMillis", "()J", "setIdentifyBatchIntervalMillis", "(J)V", "getIdentifyInterceptStorageProvider", "()Lcom/amplitude/core/StorageProvider;", "setIdentifyInterceptStorageProvider", "(Lcom/amplitude/core/StorageProvider;)V", "getIdentityStorageProvider", "()Lcom/amplitude/id/IdentityStorageProvider;", "setIdentityStorageProvider", "(Lcom/amplitude/id/IdentityStorageProvider;)V", "getIngestionMetadata", "()Lcom/amplitude/core/events/IngestionMetadata;", "setIngestionMetadata", "(Lcom/amplitude/core/events/IngestionMetadata;)V", "getInstanceName", "setInstanceName", "getLocationListening", "setLocationListening", "getLoggerProvider", "()Lcom/amplitude/core/LoggerProvider;", "setLoggerProvider", "(Lcom/amplitude/core/LoggerProvider;)V", "getMigrateLegacyData", "setMigrateLegacyData", "getMinIdLength", "()Ljava/lang/Integer;", "setMinIdLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMinTimeBetweenSessionsMillis", "setMinTimeBetweenSessionsMillis", "getNewDeviceIdPerInstall", "setNewDeviceIdPerInstall", "getOffline", "()Ljava/lang/Boolean;", "setOffline", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOptOut", "setOptOut", "getPartnerId", "setPartnerId", "getPlan", "()Lcom/amplitude/core/events/Plan;", "setPlan", "(Lcom/amplitude/core/events/Plan;)V", "getServerUrl", "setServerUrl", "getServerZone", "()Lcom/amplitude/core/ServerZone;", "setServerZone", "(Lcom/amplitude/core/ServerZone;)V", "getSessionId", "()Ljava/lang/Long;", "setSessionId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "storageDirectory", "Ljava/io/File;", "getStorageProvider", "setStorageProvider", "getTrackingOptions", "()Lcom/amplitude/android/TrackingOptions;", "setTrackingOptions", "(Lcom/amplitude/android/TrackingOptions;)V", "getTrackingSessionEvents$annotations", "getTrackingSessionEvents", "setTrackingSessionEvents", "getUseAdvertisingIdForDeviceId", "setUseAdvertisingIdForDeviceId", "getUseAppSetIdForDeviceId", "setUseAppSetIdForDeviceId", "getUseBatch", "setUseBatch", "getStorageDirectory", "getStorageDirectory$android_release", "updateAutocaptureOnPropertyChange", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Configuration extends com.amplitude.core.Configuration {
    public static final long MIN_TIME_BETWEEN_SESSIONS_MILLIS = 300000;
    private Set _autocapture;
    private Function3 callback;
    private final Context context;
    private DefaultTrackingOptions defaultTracking;
    private String deviceId;
    private boolean enableCoppaControl;
    private boolean flushEventsOnClose;
    private int flushIntervalMillis;
    private int flushMaxRetries;
    private int flushQueueSize;
    private HttpClientInterface httpClient;
    private long identifyBatchIntervalMillis;
    private StorageProvider identifyInterceptStorageProvider;
    private IdentityStorageProvider identityStorageProvider;
    private IngestionMetadata ingestionMetadata;
    private String instanceName;
    private boolean locationListening;
    private LoggerProvider loggerProvider;
    private boolean migrateLegacyData;
    private Integer minIdLength;
    private long minTimeBetweenSessionsMillis;
    private boolean newDeviceIdPerInstall;
    private Boolean offline;
    private boolean optOut;
    private String partnerId;
    private Plan plan;
    private String serverUrl;
    private ServerZone serverZone;
    private Long sessionId;
    private File storageDirectory;
    private StorageProvider storageProvider;
    private TrackingOptions trackingOptions;
    private boolean useAdvertisingIdForDeviceId;
    private boolean useAppSetIdForDeviceId;
    private boolean useBatch;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context) {
        this(str, context, 0, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -4, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i) {
        this(str, context, i, 0, null, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -8, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2) {
        this(str, context, i, i2, null, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -16, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2) {
        this(str, context, i, i2, str2, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -32, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z) {
        this(str, context, i, i2, str2, z, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -64, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider) {
        this(str, context, i, i2, str2, z, storageProvider, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -128, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, WorkInfo.STOP_REASON_NOT_STOPPED, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, WorkInfo.STOP_REASON_UNKNOWN, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -1024, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -2048, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, false, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -4096, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, null, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -8192, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, null, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -16384, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, null, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -32768, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, null, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -65536, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, false, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -131072, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, false, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -262144, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, false, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -524288, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, null, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -1048576, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, false, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -2097152, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, false, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -4194304, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, false, 0L, false, null, 0L, null, null, false, null, null, null, null, -8388608, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, 0L, false, null, 0L, null, null, false, null, null, null, null, -16777216, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, false, null, 0L, null, null, false, null, null, null, null, -33554432, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, null, 0L, null, null, false, null, null, null, null, -67108864, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, 0L, null, null, false, null, null, null, null, -134217728, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, null, null, false, null, null, null, null, -268435456, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, null, false, null, null, null, null, -536870912, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, identityStorageProvider, false, null, null, null, null, -1073741824, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z10) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, identityStorageProvider, z10, null, null, null, null, Integer.MIN_VALUE, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z10, @Nullable Boolean bool) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, identityStorageProvider, z10, bool, null, null, null, 0, 7, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z10, @Nullable Boolean bool, @Nullable String str5) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, identityStorageProvider, z10, bool, str5, null, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z10, @Nullable Boolean bool, @Nullable String str5, @Nullable Long l) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, z9, defaultTrackingOptions, j2, storageProvider2, identityStorageProvider, z10, bool, str5, l, null, 0, 4, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
    }

    @Deprecated(message = "Please use 'autocapture' instead", replaceWith = @ReplaceWith(expression = "autocapture", imports = {}))
    public static /* synthetic */ void getDefaultTracking$annotations() {
    }

    @Deprecated(message = "Please use 'autocapture' instead and set 'AutocaptureOptions.SESSIONS' to enable the option.")
    public static /* synthetic */ void getTrackingSessionEvents$annotations() {
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.amplitude.core.Configuration
    public int getFlushQueueSize() {
        return this.flushQueueSize;
    }

    @Override // com.amplitude.core.Configuration
    public void setFlushQueueSize(int i) {
        this.flushQueueSize = i;
    }

    @Override // com.amplitude.core.Configuration
    public int getFlushIntervalMillis() {
        return this.flushIntervalMillis;
    }

    @Override // com.amplitude.core.Configuration
    public void setFlushIntervalMillis(int i) {
        this.flushIntervalMillis = i;
    }

    public /* synthetic */ Configuration(String str, Context context, int i, int i2, String str2, boolean z, StorageProvider storageProvider, LoggerProvider loggerProvider, Integer num, String str3, Function3 function3, int i3, boolean z2, ServerZone serverZone, String str4, Plan plan, IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, Set set, long j2, StorageProvider storageProvider2, IdentityStorageProvider identityStorageProvider, boolean z9, Boolean bool, String str5, Long l, HttpClientInterface httpClientInterface, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, (i4 & 4) != 0 ? 30 : i, (i4 & 8) != 0 ? 30000 : i2, (i4 & 16) != 0 ? com.amplitude.core.Configuration.DEFAULT_INSTANCE : str2, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? AndroidStorageContextV3.INSTANCE.getEventsStorageProvider() : storageProvider, (i4 & 128) != 0 ? new AndroidLoggerProvider() : loggerProvider, (i4 & 256) != 0 ? null : num, (i4 & 512) != 0 ? null : str3, (Function3<? super BaseEvent, ? super Integer, ? super String, Unit>) ((i4 & 1024) != 0 ? null : function3), (i4 & 2048) != 0 ? 5 : i3, (i4 & 4096) != 0 ? false : z2, (i4 & 8192) != 0 ? ServerZone.US : serverZone, (i4 & 16384) != 0 ? null : str4, (i4 & 32768) != 0 ? null : plan, (i4 & 65536) != 0 ? null : ingestionMetadata, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ) != 0 ? false : z3, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION) != 0 ? false : z4, (i4 & 524288) != 0 ? false : z5, (i4 & Constants.MB) != 0 ? new TrackingOptions() : trackingOptions, (i4 & 2097152) == 0 ? z6 : false, (i4 & 4194304) != 0 ? true : z7, (i4 & 8388608) != 0 ? true : z8, (i4 & 16777216) != 0 ? 300000L : j, (Set<? extends AutocaptureOption>) ((i4 & 33554432) != 0 ? SetsKt.setOf(AutocaptureOption.SESSIONS) : set), (i4 & 67108864) != 0 ? 30000L : j2, (i4 & 134217728) != 0 ? AndroidStorageContextV3.INSTANCE.getIdentifyInterceptStorageProvider() : storageProvider2, (i4 & 268435456) != 0 ? AndroidStorageContextV3.INSTANCE.getIdentityStorageProvider() : identityStorageProvider, (i4 & 536870912) == 0 ? z9 : true, (i4 & 1073741824) != 0 ? Boolean.FALSE : bool, (i4 & Integer.MIN_VALUE) != 0 ? null : str5, (i5 & 1) != 0 ? null : l, (i5 & 2) == 0 ? httpClientInterface : null);
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public String getInstanceName() {
        return this.instanceName;
    }

    @Override // com.amplitude.core.Configuration
    public void setInstanceName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instanceName = str;
    }

    @Override // com.amplitude.core.Configuration
    public boolean getOptOut() {
        return this.optOut;
    }

    @Override // com.amplitude.core.Configuration
    public void setOptOut(boolean z) {
        this.optOut = z;
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public StorageProvider getStorageProvider() {
        return this.storageProvider;
    }

    public void setStorageProvider(@NotNull StorageProvider storageProvider) {
        Intrinsics.checkNotNullParameter(storageProvider, "<set-?>");
        this.storageProvider = storageProvider;
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public LoggerProvider getLoggerProvider() {
        return this.loggerProvider;
    }

    public void setLoggerProvider(@NotNull LoggerProvider loggerProvider) {
        Intrinsics.checkNotNullParameter(loggerProvider, "<set-?>");
        this.loggerProvider = loggerProvider;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public Integer getMinIdLength() {
        return this.minIdLength;
    }

    @Override // com.amplitude.core.Configuration
    public void setMinIdLength(@Nullable Integer num) {
        this.minIdLength = num;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public String getPartnerId() {
        return this.partnerId;
    }

    @Override // com.amplitude.core.Configuration
    public void setPartnerId(@Nullable String str) {
        this.partnerId = str;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public Function3<BaseEvent, Integer, String, Unit> getCallback() {
        return this.callback;
    }

    @Override // com.amplitude.core.Configuration
    public void setCallback(@Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3) {
        this.callback = function3;
    }

    @Override // com.amplitude.core.Configuration
    public int getFlushMaxRetries() {
        return this.flushMaxRetries;
    }

    @Override // com.amplitude.core.Configuration
    public void setFlushMaxRetries(int i) {
        this.flushMaxRetries = i;
    }

    @Override // com.amplitude.core.Configuration
    public boolean getUseBatch() {
        return this.useBatch;
    }

    @Override // com.amplitude.core.Configuration
    public void setUseBatch(boolean z) {
        this.useBatch = z;
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public ServerZone getServerZone() {
        return this.serverZone;
    }

    @Override // com.amplitude.core.Configuration
    public void setServerZone(@NotNull ServerZone serverZone) {
        Intrinsics.checkNotNullParameter(serverZone, "<set-?>");
        this.serverZone = serverZone;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public String getServerUrl() {
        return this.serverUrl;
    }

    @Override // com.amplitude.core.Configuration
    public void setServerUrl(@Nullable String str) {
        this.serverUrl = str;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public Plan getPlan() {
        return this.plan;
    }

    @Override // com.amplitude.core.Configuration
    public void setPlan(@Nullable Plan plan) {
        this.plan = plan;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public IngestionMetadata getIngestionMetadata() {
        return this.ingestionMetadata;
    }

    @Override // com.amplitude.core.Configuration
    public void setIngestionMetadata(@Nullable IngestionMetadata ingestionMetadata) {
        this.ingestionMetadata = ingestionMetadata;
    }

    public final boolean getUseAdvertisingIdForDeviceId() {
        return this.useAdvertisingIdForDeviceId;
    }

    public final void setUseAdvertisingIdForDeviceId(boolean z) {
        this.useAdvertisingIdForDeviceId = z;
    }

    public final boolean getUseAppSetIdForDeviceId() {
        return this.useAppSetIdForDeviceId;
    }

    public final void setUseAppSetIdForDeviceId(boolean z) {
        this.useAppSetIdForDeviceId = z;
    }

    public final boolean getNewDeviceIdPerInstall() {
        return this.newDeviceIdPerInstall;
    }

    public final void setNewDeviceIdPerInstall(boolean z) {
        this.newDeviceIdPerInstall = z;
    }

    @NotNull
    public final TrackingOptions getTrackingOptions() {
        return this.trackingOptions;
    }

    public final void setTrackingOptions(@NotNull TrackingOptions trackingOptions) {
        Intrinsics.checkNotNullParameter(trackingOptions, "<set-?>");
        this.trackingOptions = trackingOptions;
    }

    public final boolean getEnableCoppaControl() {
        return this.enableCoppaControl;
    }

    public final void setEnableCoppaControl(boolean z) {
        this.enableCoppaControl = z;
    }

    public final boolean getLocationListening() {
        return this.locationListening;
    }

    public final void setLocationListening(boolean z) {
        this.locationListening = z;
    }

    public final boolean getFlushEventsOnClose() {
        return this.flushEventsOnClose;
    }

    public final void setFlushEventsOnClose(boolean z) {
        this.flushEventsOnClose = z;
    }

    public final long getMinTimeBetweenSessionsMillis() {
        return this.minTimeBetweenSessionsMillis;
    }

    public final void setMinTimeBetweenSessionsMillis(long j) {
        this.minTimeBetweenSessionsMillis = j;
    }

    @Override // com.amplitude.core.Configuration
    public long getIdentifyBatchIntervalMillis() {
        return this.identifyBatchIntervalMillis;
    }

    @Override // com.amplitude.core.Configuration
    public void setIdentifyBatchIntervalMillis(long j) {
        this.identifyBatchIntervalMillis = j;
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public StorageProvider getIdentifyInterceptStorageProvider() {
        return this.identifyInterceptStorageProvider;
    }

    @Override // com.amplitude.core.Configuration
    public void setIdentifyInterceptStorageProvider(@NotNull StorageProvider storageProvider) {
        Intrinsics.checkNotNullParameter(storageProvider, "<set-?>");
        this.identifyInterceptStorageProvider = storageProvider;
    }

    @Override // com.amplitude.core.Configuration
    @NotNull
    public IdentityStorageProvider getIdentityStorageProvider() {
        return this.identityStorageProvider;
    }

    @Override // com.amplitude.core.Configuration
    public void setIdentityStorageProvider(@NotNull IdentityStorageProvider identityStorageProvider) {
        Intrinsics.checkNotNullParameter(identityStorageProvider, "<set-?>");
        this.identityStorageProvider = identityStorageProvider;
    }

    public final boolean getMigrateLegacyData() {
        return this.migrateLegacyData;
    }

    public final void setMigrateLegacyData(boolean z) {
        this.migrateLegacyData = z;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public Boolean getOffline() {
        return this.offline;
    }

    @Override // com.amplitude.core.Configuration
    public void setOffline(@Nullable Boolean bool) {
        this.offline = bool;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.amplitude.core.Configuration
    public void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public Long getSessionId() {
        return this.sessionId;
    }

    @Override // com.amplitude.core.Configuration
    public void setSessionId(@Nullable Long l) {
        this.sessionId = l;
    }

    @Override // com.amplitude.core.Configuration
    @Nullable
    public HttpClientInterface getHttpClient() {
        return this.httpClient;
    }

    @Override // com.amplitude.core.Configuration
    public void setHttpClient(@Nullable HttpClientInterface httpClientInterface) {
        this.httpClient = httpClientInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, @NotNull Set<? extends AutocaptureOption> set, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z9, @Nullable Boolean bool, @Nullable String str5, @Nullable Long l, @Nullable HttpClientInterface httpClientInterface) {
        super(str, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, j2, storageProvider2, identityStorageProvider, bool, str5, l, null, 4194304, null);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(set, "autocapture");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
        this.context = context;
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
        this.useAdvertisingIdForDeviceId = z3;
        this.useAppSetIdForDeviceId = z4;
        this.newDeviceIdPerInstall = z5;
        this.trackingOptions = trackingOptions;
        this.enableCoppaControl = z6;
        this.locationListening = z7;
        this.flushEventsOnClose = z8;
        this.minTimeBetweenSessionsMillis = j;
        this.identifyBatchIntervalMillis = j2;
        this.identifyInterceptStorageProvider = storageProvider2;
        this.identityStorageProvider = identityStorageProvider;
        this.migrateLegacyData = z9;
        this.offline = bool;
        this.deviceId = str5;
        this.sessionId = l;
        this.httpClient = httpClientInterface;
        this._autocapture = CollectionsKt.toMutableSet(set);
        this.defaultTracking = new DefaultTrackingOptions((Function1<? super DefaultTrackingOptions, Unit>) new Function1() { // from class: com.amplitude.android.Configuration$defaultTracking$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DefaultTrackingOptions) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(DefaultTrackingOptions defaultTrackingOptions) {
                Intrinsics.checkNotNullParameter(defaultTrackingOptions, "$this$$receiver");
                this.this$0.updateAutocaptureOnPropertyChange(defaultTrackingOptions);
            }
        });
    }

    public /* synthetic */ Configuration(String str, Context context, int i, int i2, String str2, boolean z, StorageProvider storageProvider, LoggerProvider loggerProvider, Integer num, String str3, Function3 function3, int i3, boolean z2, ServerZone serverZone, String str4, Plan plan, IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, DefaultTrackingOptions defaultTrackingOptions, long j2, StorageProvider storageProvider2, IdentityStorageProvider identityStorageProvider, boolean z10, Boolean bool, String str5, Long l, HttpClientInterface httpClientInterface, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, (i4 & 4) != 0 ? 30 : i, (i4 & 8) != 0 ? 30000 : i2, (i4 & 16) != 0 ? com.amplitude.core.Configuration.DEFAULT_INSTANCE : str2, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? AndroidStorageContextV3.INSTANCE.getEventsStorageProvider() : storageProvider, (i4 & 128) != 0 ? new AndroidLoggerProvider() : loggerProvider, (i4 & 256) != 0 ? null : num, (i4 & 512) != 0 ? null : str3, (i4 & 1024) != 0 ? null : function3, (i4 & 2048) != 0 ? 5 : i3, (i4 & 4096) != 0 ? false : z2, (i4 & 8192) != 0 ? ServerZone.US : serverZone, (i4 & 16384) != 0 ? null : str4, (i4 & 32768) != 0 ? null : plan, (i4 & 65536) != 0 ? null : ingestionMetadata, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ) != 0 ? false : z3, (i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION) != 0 ? false : z4, (i4 & 524288) != 0 ? false : z5, (i4 & Constants.MB) != 0 ? new TrackingOptions() : trackingOptions, (i4 & 2097152) == 0 ? z6 : false, (i4 & 4194304) != 0 ? true : z7, (i4 & 8388608) != 0 ? true : z8, (i4 & 16777216) != 0 ? 300000L : j, (i4 & 33554432) != 0 ? true : z9, (i4 & 67108864) != 0 ? new DefaultTrackingOptions(false, false, false, false, 15, null) : defaultTrackingOptions, (i4 & 134217728) != 0 ? 30000L : j2, (i4 & 268435456) != 0 ? AndroidStorageContextV3.INSTANCE.getIdentifyInterceptStorageProvider() : storageProvider2, (i4 & 536870912) != 0 ? AndroidStorageContextV3.INSTANCE.getIdentityStorageProvider() : identityStorageProvider, (i4 & 1073741824) == 0 ? z10 : true, (i4 & Integer.MIN_VALUE) != 0 ? Boolean.FALSE : bool, (i5 & 1) != 0 ? null : str5, (i5 & 2) != 0 ? null : l, (i5 & 4) == 0 ? httpClientInterface : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Please use the 'autocapture' parameter instead.")
    @JvmOverloads
    public Configuration(@NotNull String str, @NotNull Context context, int i, int i2, @NotNull String str2, boolean z, @NotNull StorageProvider storageProvider, @NotNull LoggerProvider loggerProvider, @Nullable Integer num, @Nullable String str3, @Nullable Function3<? super BaseEvent, ? super Integer, ? super String, Unit> function3, int i3, boolean z2, @NotNull ServerZone serverZone, @Nullable String str4, @Nullable Plan plan, @Nullable IngestionMetadata ingestionMetadata, boolean z3, boolean z4, boolean z5, @NotNull TrackingOptions trackingOptions, boolean z6, boolean z7, boolean z8, long j, boolean z9, @NotNull DefaultTrackingOptions defaultTrackingOptions, long j2, @NotNull StorageProvider storageProvider2, @NotNull IdentityStorageProvider identityStorageProvider, boolean z10, @Nullable Boolean bool, @Nullable String str5, @Nullable Long l, @Nullable HttpClientInterface httpClientInterface) {
        this(str, context, i, i2, str2, z, storageProvider, loggerProvider, num, str3, function3, i3, z2, serverZone, str4, plan, ingestionMetadata, z3, z4, z5, trackingOptions, z6, z7, z8, j, defaultTrackingOptions.getAutocaptureOptions$android_release(), j2, storageProvider2, identityStorageProvider, z10, bool, str5, l, httpClientInterface);
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str2, "instanceName");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
        Intrinsics.checkNotNullParameter(serverZone, "serverZone");
        Intrinsics.checkNotNullParameter(trackingOptions, "trackingOptions");
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "defaultTracking");
        Intrinsics.checkNotNullParameter(storageProvider2, "identifyInterceptStorageProvider");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
        if (!z9) {
            defaultTrackingOptions.setSessions(false);
        }
        setDefaultTracking(defaultTrackingOptions);
    }

    @NotNull
    public final Set<AutocaptureOption> getAutocapture() {
        return this._autocapture;
    }

    public final boolean getTrackingSessionEvents() {
        return this._autocapture.contains(AutocaptureOption.SESSIONS);
    }

    public final void setTrackingSessionEvents(boolean z) {
        if (z) {
            this._autocapture.add(AutocaptureOption.SESSIONS);
        } else {
            this._autocapture.remove(AutocaptureOption.SESSIONS);
        }
    }

    @NotNull
    public final DefaultTrackingOptions getDefaultTracking() {
        return this.defaultTracking;
    }

    public final void setDefaultTracking(@NotNull DefaultTrackingOptions defaultTrackingOptions) {
        Intrinsics.checkNotNullParameter(defaultTrackingOptions, "value");
        this.defaultTracking = defaultTrackingOptions;
        this._autocapture = defaultTrackingOptions.getAutocaptureOptions$android_release();
        defaultTrackingOptions.addPropertyChangeListener$android_release(new Function1() { // from class: com.amplitude.android.Configuration$defaultTracking$2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DefaultTrackingOptions) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(DefaultTrackingOptions defaultTrackingOptions2) {
                Intrinsics.checkNotNullParameter(defaultTrackingOptions2, "$this$addPropertyChangeListener");
                this.this$0.updateAutocaptureOnPropertyChange(defaultTrackingOptions2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAutocaptureOnPropertyChange(DefaultTrackingOptions defaultTrackingOptions) {
        this._autocapture = defaultTrackingOptions.getAutocaptureOptions$android_release();
    }

    @NotNull
    public final File getStorageDirectory$android_release() {
        if (this.storageDirectory == null) {
            File file = new File(this.context.getDir("amplitude", 0), this.context.getPackageName() + '/' + getInstanceName() + "/analytics/");
            this.storageDirectory = file;
            file.mkdirs();
        }
        File file2 = this.storageDirectory;
        Intrinsics.checkNotNull(file2);
        return file2;
    }
}
