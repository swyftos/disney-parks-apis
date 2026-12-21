package com.amplitude.core.utilities;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.common.Logger;
import com.amplitude.core.Configuration;
import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.platform.EventPipeline;
import com.amplitude.core.utilities.http.ResponseHandler;
import com.amplitude.id.utilities.PropertiesFile;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EB'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJN\u0010\u001d\u001a@\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rj\u0004\u0018\u0001`\u00152\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\u0019\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020\u0004H\u0002J(\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010/\u001a\u000200H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020!02H\u0016J\u0010\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0004H\u0016J\u0019\u00105\u001a\u00020\u00142\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\u0010\u00108\u001a\u0002092\u0006\u00104\u001a\u00020\u0004H\u0016J\u0011\u0010:\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u00042\u0006\u0010=\u001a\u00020>H\u0016J!\u0010?\u001a\u00020\u00142\u0006\u0010/\u001a\u0002002\u0006\u0010@\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010AJ\u0019\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010DR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000RT\u0010\u000b\u001aH\u0012\u0004\u0012\u00020\u0004\u0012>\u0012<\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\rj\u0002`\u00150\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006F"}, d2 = {"Lcom/amplitude/core/utilities/FileStorage;", "Lcom/amplitude/core/Storage;", "Lcom/amplitude/core/utilities/EventsFileStorage;", "storageKey", "", "logger", "Lcom/amplitude/common/Logger;", "prefix", "diagnostics", "Lcom/amplitude/core/utilities/Diagnostics;", "(Ljava/lang/String;Lcom/amplitude/common/Logger;Ljava/lang/String;Lcom/amplitude/core/utilities/Diagnostics;)V", "eventCallbacksMap", "", "Lkotlin/Function3;", "Lcom/amplitude/core/events/BaseEvent;", "", "Lkotlin/ParameterName;", "name", "status", "message", "", "Lcom/amplitude/core/EventCallBack;", "eventsFile", "Lcom/amplitude/core/utilities/EventsFileManager;", "propertiesFile", "Lcom/amplitude/id/utilities/PropertiesFile;", "storageDirectory", "Ljava/io/File;", "storageDirectoryEvents", "getEventCallback", "insertId", "getEventsString", LiveUpdateRequest.CONTENT, "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrefix", "getResponseHandler", "Lcom/amplitude/core/utilities/http/ResponseHandler;", "eventPipeline", "Lcom/amplitude/core/platform/EventPipeline;", "configuration", "Lcom/amplitude/core/Configuration;", Action.SCOPE_ATTRIBUTE, "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "read", "key", "Lcom/amplitude/core/Storage$Constants;", "readEventsContent", "", "releaseFile", "filePath", "remove", "(Lcom/amplitude/core/Storage$Constants;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeEventCallback", "removeFile", "", "rollover", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "splitEventFile", "events", "Lorg/json/JSONArray;", "write", "value", "(Lcom/amplitude/core/Storage$Constants;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeEvent", DatabaseConstants.EVENT_FIELD, "(Lcom/amplitude/core/events/BaseEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileStorage implements Storage, EventsFileStorage {

    @NotNull
    public static final String STORAGE_PREFIX = "amplitude-kotlin";
    private final Diagnostics diagnostics;
    private final Map eventCallbacksMap;
    private final EventsFileManager eventsFile;
    private final Logger logger;
    private final String prefix;
    private final PropertiesFile propertiesFile;
    private final File storageDirectory;
    private final File storageDirectoryEvents;

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileStorage$writeEvent$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileStorage.this.writeEvent(null, this);
        }
    }

    public FileStorage(@NotNull String str, @NotNull Logger logger, @Nullable String str2, @NotNull Diagnostics diagnostics) throws IOException {
        Intrinsics.checkNotNullParameter(str, "storageKey");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
        this.logger = logger;
        this.prefix = str2;
        this.diagnostics = diagnostics;
        File file = new File("/tmp/" + getPrefix() + '/' + str);
        this.storageDirectory = file;
        File file2 = new File(file, "events");
        this.storageDirectoryEvents = file2;
        PropertiesFile propertiesFile = new PropertiesFile(file, getPrefix() + CoreConstants.DASH_CHAR + str, null);
        this.propertiesFile = propertiesFile;
        this.eventsFile = new EventsFileManager(file2, str, propertiesFile, logger, diagnostics);
        this.eventCallbacksMap = new LinkedHashMap();
        propertiesFile.load();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amplitude.core.Storage
    @Nullable
    public Object writeEvent(@NotNull BaseEvent baseEvent, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String insertId;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            EventsFileManager eventsFileManager = this.eventsFile;
            String strEventToString = JSONUtil.INSTANCE.eventToString(baseEvent);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = baseEvent;
            anonymousClass1.label = 1;
            if (eventsFileManager.storeEvent(strEventToString, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baseEvent = (BaseEvent) anonymousClass1.L$1;
            this = (FileStorage) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Function3<BaseEvent, Integer, String, Unit> callback = baseEvent.getCallback();
        if (callback != null && (insertId = baseEvent.getInsertId()) != null) {
        }
        return Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public Object write(@NotNull Storage.Constants constants, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        this.propertiesFile.putString(constants.getRawVal(), str);
        return Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public Object remove(@NotNull Storage.Constants constants, @NotNull Continuation<? super Unit> continuation) {
        this.propertiesFile.remove(constants.getRawVal());
        return Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Object rollover(@NotNull Continuation<? super Unit> continuation) {
        Object objRollover = this.eventsFile.rollover(continuation);
        return objRollover == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRollover : Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public String read(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.propertiesFile.getString(key.getRawVal(), null);
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @NotNull
    public List<Object> readEventsContent() {
        return this.eventsFile.read();
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void releaseFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.eventsFile.release(filePath);
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Object getEventsString(@NotNull Object obj, @NotNull Continuation<? super String> continuation) {
        EventsFileManager eventsFileManager = this.eventsFile;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        return eventsFileManager.getEventString((String) obj, continuation);
    }

    @Override // com.amplitude.core.Storage
    @NotNull
    public ResponseHandler getResponseHandler(@NotNull EventPipeline eventPipeline, @NotNull Configuration configuration, @NotNull CoroutineScope scope, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(eventPipeline, "eventPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(scope, Action.SCOPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return new FileResponseHandler(this, eventPipeline, configuration, scope, dispatcher, this.logger);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public boolean removeFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.eventsFile.remove(filePath);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Function3<BaseEvent, Integer, String, Unit> getEventCallback(@NotNull String insertId) {
        Intrinsics.checkNotNullParameter(insertId, "insertId");
        return (Function3) this.eventCallbacksMap.getOrDefault(insertId, null);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void removeEventCallback(@NotNull String insertId) {
        Intrinsics.checkNotNullParameter(insertId, "insertId");
        this.eventCallbacksMap.remove(insertId);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void splitEventFile(@NotNull String filePath, @NotNull JSONArray events) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(events, "events");
        this.eventsFile.splitFile(filePath, events);
    }

    private final String getPrefix() {
        String str = this.prefix;
        return str == null ? "amplitude-kotlin" : str;
    }
}
