package com.segment.analytics.kotlin.core.platform;

import com.rnmaps.maps.MapModule;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.Constants;
import com.segment.analytics.kotlin.core.EventsKt;
import com.segment.analytics.kotlin.core.HTTPClient;
import com.segment.analytics.kotlin.core.HTTPException;
import com.segment.analytics.kotlin.core.ScreenEvent;
import com.segment.analytics.kotlin.core.Storage;
import com.segment.analytics.kotlin.core.platform.plugins.logger.LogKind;
import com.segment.analytics.kotlin.core.platform.plugins.logger.LoggerKt;
import com.segment.analytics.kotlin.core.platform.plugins.logger.SegmentLogKt;
import com.segment.analytics.kotlin.core.platform.policies.FlushPolicy;
import com.segment.analytics.kotlin.core.utilities.JsonUtils;
import com.urbanairship.AirshipConfigOptions;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0001?B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\u0006\u0010+\u001a\u00020,J\u001c\u0010-\u001a\u00020\u001b2\n\u0010.\u001a\u00060/j\u0002`02\u0006\u00101\u001a\u000202H\u0002J\u000e\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020*J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J\u0006\u00107\u001a\u00020,J\u0006\u00108\u001a\u00020,J\u0010\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020*H\u0016J\b\u0010;\u001a\u00020,H\u0002J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/EventPipeline;", "", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "logTag", "", "apiKey", "flushPolicies", "", "Lcom/segment/analytics/kotlin/core/platform/policies/FlushPolicy;", "apiHost", "(Lcom/segment/analytics/kotlin/core/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getApiHost", "()Ljava/lang/String;", "setApiHost", "(Ljava/lang/String;)V", "fileIODispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getFileIODispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "httpClient", "Lcom/segment/analytics/kotlin/core/HTTPClient;", "getHttpClient", "()Lcom/segment/analytics/kotlin/core/HTTPClient;", "networkIODispatcher", "getNetworkIODispatcher", "<set-?>", "", "running", "getRunning", "()Z", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "storage", "Lcom/segment/analytics/kotlin/core/Storage;", "getStorage", "()Lcom/segment/analytics/kotlin/core/Storage;", "uploadChannel", "Lkotlinx/coroutines/channels/Channel;", "writeChannel", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "flush", "", "handleUploadException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", MapModule.SNAPSHOT_RESULT_FILE, "Ljava/io/File;", "put", "event", "registerShutdownHook", "schedule", "start", "stop", "stringifyBaseEvent", "payload", "unschedule", "upload", "Lkotlinx/coroutines/Job;", "write", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventPipeline.kt\ncom/segment/analytics/kotlin/core/platform/EventPipeline\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n211#2:219\n540#3:220\n525#3,6:221\n113#4:227\n1855#5,2:228\n1855#5,2:230\n1#6:232\n*S KotlinDebug\n*F\n+ 1 EventPipeline.kt\ncom/segment/analytics/kotlin/core/platform/EventPipeline\n*L\n95#1:219\n96#1:220\n96#1:221,6\n101#1:227\n170#1:228,2\n174#1:230,2\n*E\n"})
public class EventPipeline {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final ScreenEvent FLUSH_EVENT;

    @NotNull
    public static final String FLUSH_POISON = "#!flush";

    @NotNull
    public static final String UPLOAD_SIG = "#!upload";
    private final Analytics analytics;
    private String apiHost;
    private final List flushPolicies;
    private final HTTPClient httpClient;
    private final String logTag;
    private boolean running;
    private Channel uploadChannel;
    private Channel writeChannel;

    public EventPipeline(@NotNull Analytics analytics, @NotNull String str, @NotNull String str2, @NotNull List<? extends FlushPolicy> list, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(analytics, AirshipConfigOptions.FEATURE_ANALYTICS);
        Intrinsics.checkNotNullParameter(str, "logTag");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        Intrinsics.checkNotNullParameter(list, "flushPolicies");
        Intrinsics.checkNotNullParameter(str3, "apiHost");
        this.analytics = analytics;
        this.logTag = str;
        this.flushPolicies = list;
        this.apiHost = str3;
        this.httpClient = new HTTPClient(str2, analytics.getConfiguration().getRequestFactory());
        this.running = false;
        this.writeChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.uploadChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        registerShutdownHook();
    }

    public /* synthetic */ EventPipeline(Analytics analytics, String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(analytics, str, str2, list, (i & 16) != 0 ? Constants.DEFAULT_API_HOST : str3);
    }

    @NotNull
    public final String getApiHost() {
        return this.apiHost;
    }

    public final void setApiHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apiHost = str;
    }

    @NotNull
    protected HTTPClient getHttpClient() {
        return this.httpClient;
    }

    @NotNull
    protected Storage getStorage() {
        return this.analytics.getStorage();
    }

    @NotNull
    protected CoroutineScope getScope() {
        return this.analytics.getAnalyticsScope();
    }

    @NotNull
    protected CoroutineDispatcher getFileIODispatcher() {
        return this.analytics.getFileIODispatcher();
    }

    @NotNull
    protected CoroutineDispatcher getNetworkIODispatcher() {
        return this.analytics.getNetworkIODispatcher();
    }

    public final boolean getRunning() {
        return this.running;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/EventPipeline$Companion;", "", "()V", "FLUSH_EVENT", "Lcom/segment/analytics/kotlin/core/ScreenEvent;", "getFLUSH_EVENT$core", "()Lcom/segment/analytics/kotlin/core/ScreenEvent;", "FLUSH_POISON", "", "UPLOAD_SIG", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final ScreenEvent getFLUSH_EVENT$core() {
            return EventPipeline.FLUSH_EVENT;
        }
    }

    static {
        ScreenEvent screenEvent = new ScreenEvent(FLUSH_POISON, FLUSH_POISON, EventsKt.getEmptyJsonObject());
        screenEvent.setMessageId(FLUSH_POISON);
        FLUSH_EVENT = screenEvent;
    }

    public final void put(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.writeChannel.trySend-JP2dKIU(event);
    }

    public final void flush() {
        this.writeChannel.trySend-JP2dKIU(FLUSH_EVENT);
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        if (this.writeChannel.isClosedForSend() || this.writeChannel.isClosedForReceive()) {
            this.writeChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
            this.uploadChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        }
        schedule();
        write();
        upload();
    }

    public final void stop() {
        if (this.running) {
            this.running = false;
            ReceiveChannel.DefaultImpls.cancel$default(this.uploadChannel, (CancellationException) null, 1, (Object) null);
            ReceiveChannel.DefaultImpls.cancel$default(this.writeChannel, (CancellationException) null, 1, (Object) null);
            unschedule();
        }
    }

    @NotNull
    public String stringifyBaseEvent(@NotNull BaseEvent payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Json encodeDefaultsJson = JsonUtils.getEncodeDefaultsJson();
        encodeDefaultsJson.getSerializersModule();
        JsonObject jsonObject = JsonElementKt.getJsonObject(encodeDefaultsJson.encodeToJsonElement(BaseEvent.INSTANCE.serializer(), payload));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (!Intrinsics.areEqual(str, "userId") || !StringsKt.isBlank(JsonElementKt.getJsonPrimitive(jsonElement).getContent())) {
                if (!Intrinsics.areEqual(str, "traits") || !Intrinsics.areEqual(jsonElement, EventsKt.getEmptyJsonObject())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Json.Default r4 = Json.Default;
        r4.getSerializersModule();
        return r4.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, JsonElementSerializer.INSTANCE), linkedHashMap);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.platform.EventPipeline$write$1, reason: invalid class name and case insensitive filesystem */
    static final class C00661 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        C00661(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return EventPipeline.this.new C00661(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0103  */
        /* JADX WARN: Code duplicated, block: B:47:0x012a A[LOOP:2: B:45:0x0124->B:47:0x012a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:53:0x003f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x010f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:1: B:40:0x00fd->B:55:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0067 -> B:31:0x00c3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a6 -> B:26:0x00a9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.segment.analytics.kotlin.core.platform.EventPipeline.C00661.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Job write() {
        return BuildersKt.launch$default(getScope(), getFileIODispatcher(), (CoroutineStart) null, new C00661(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.platform.EventPipeline$upload$1, reason: invalid class name and case insensitive filesystem */
    static final class C00651 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C00651(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return EventPipeline.this.new C00651(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0059 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x005a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0065 A[Catch: all -> 0x0021, TryCatch #1 {all -> 0x0021, blocks: (B:7:0x001b, B:27:0x009f, B:28:0x00b1, B:18:0x004b, B:22:0x005d, B:24:0x0065, B:42:0x0137, B:30:0x00b7, B:32:0x00c8, B:34:0x00da, B:37:0x00f7, B:41:0x0125, B:39:0x0118, B:14:0x0038, B:17:0x0047), top: B:51:0x0009, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x00b7 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #1 {all -> 0x0021, blocks: (B:7:0x001b, B:27:0x009f, B:28:0x00b1, B:18:0x004b, B:22:0x005d, B:24:0x0065, B:42:0x0137, B:30:0x00b7, B:32:0x00c8, B:34:0x00da, B:37:0x00f7, B:41:0x0125, B:39:0x0118, B:14:0x0038, B:17:0x0047), top: B:51:0x0009, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00da A[Catch: all -> 0x0021, Exception -> 0x00f5, TryCatch #2 {Exception -> 0x00f5, blocks: (B:32:0x00c8, B:34:0x00da, B:37:0x00f7), top: B:53:0x00c8, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0137 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #1 {all -> 0x0021, blocks: (B:7:0x001b, B:27:0x009f, B:28:0x00b1, B:18:0x004b, B:22:0x005d, B:24:0x0065, B:42:0x0137, B:30:0x00b7, B:32:0x00c8, B:34:0x00da, B:37:0x00f7, B:41:0x0125, B:39:0x0118, B:14:0x0038, B:17:0x0047), top: B:51:0x0009, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x0125 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00b1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x009c -> B:8:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.segment.analytics.kotlin.core.platform.EventPipeline.C00651.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Job upload() {
        return BuildersKt.launch$default(getScope(), getNetworkIODispatcher(), (CoroutineStart) null, new C00651(null), 2, (Object) null);
    }

    private final void schedule() {
        Iterator it = this.flushPolicies.iterator();
        while (it.hasNext()) {
            ((FlushPolicy) it.next()).schedule(this.analytics);
        }
    }

    private final void unschedule() {
        Iterator it = this.flushPolicies.iterator();
        while (it.hasNext()) {
            ((FlushPolicy) it.next()).unschedule();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean handleUploadException(Exception e, File file) {
        if (e instanceof HTTPException) {
            LoggerKt.log$default(this.analytics, this.logTag + " exception while uploading, " + e.getMessage(), null, 2, null);
            HTTPException hTTPException = (HTTPException) e;
            if (hTTPException.is4xx() && hTTPException.getResponseCode() != 429) {
                SegmentLogKt.segmentLog(Analytics.INSTANCE, "Payloads were rejected by server. Marked for removal.", LogKind.ERROR);
                return true;
            }
            SegmentLogKt.segmentLog(Analytics.INSTANCE, "Error while uploading payloads", LogKind.ERROR);
        } else {
            SegmentLogKt.segmentLog(Analytics.INSTANCE, StringsKt.trimMargin$default("\n                    | Error uploading events from batch file\n                    | fileUrl=\"" + file.getPath() + "\"\n                    | msg=" + e.getMessage() + "\n                ", (String) null, 1, (Object) null), LogKind.ERROR);
        }
        return false;
    }

    private final void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: com.segment.analytics.kotlin.core.platform.EventPipeline.registerShutdownHook.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EventPipeline.this.stop();
            }
        });
    }
}
