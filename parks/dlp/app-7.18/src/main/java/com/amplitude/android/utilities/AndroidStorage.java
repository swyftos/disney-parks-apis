package com.amplitude.android.utilities;

import android.content.Context;
import android.content.SharedPreferences;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.android.storage.AndroidStorageV2;
import com.amplitude.common.Logger;
import com.amplitude.core.Configuration;
import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.platform.EventPipeline;
import com.amplitude.core.utilities.Diagnostics;
import com.amplitude.core.utilities.EventsFileStorage;
import com.amplitude.core.utilities.http.ResponseHandler;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0018\u001a\u00020\u0006H\u0002JN\u0010\u0019\u001a@\u0012\u0004\u0012\u00020\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!\u0018\u00010\u001aj\u0004\u0018\u0001`\"2\u0006\u0010#\u001a\u00020\u0006H\u0016J\u0019\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0006H\u0002J(\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u000205H\u0016J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020&07H\u0016J\u0010\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\u0006H\u0016J\u0019\u0010:\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0006H\u0016J\u0010\u0010=\u001a\u00020>2\u0006\u00109\u001a\u00020\u0006H\u0016J\u0011\u0010?\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010@J\u0018\u0010A\u001a\u00020!2\u0006\u00109\u001a\u00020\u00062\u0006\u0010B\u001a\u00020CH\u0016J!\u0010D\u001a\u00020!2\u0006\u00104\u001a\u0002052\u0006\u0010E\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010FJ\u0019\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010IR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006K"}, d2 = {"Lcom/amplitude/android/utilities/AndroidStorage;", "Lcom/amplitude/core/Storage;", "Lcom/amplitude/core/utilities/EventsFileStorage;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "storageKey", "", "logger", "Lcom/amplitude/common/Logger;", "prefix", "diagnostics", "Lcom/amplitude/core/utilities/Diagnostics;", "(Landroid/content/Context;Ljava/lang/String;Lcom/amplitude/common/Logger;Ljava/lang/String;Lcom/amplitude/core/utilities/Diagnostics;)V", "getPrefix$android_release", "()Ljava/lang/String;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "getStorageKey", "storageV2", "Lcom/amplitude/android/storage/AndroidStorageV2;", "getStorageV2$android_release", "()Lcom/amplitude/android/storage/AndroidStorageV2;", "getDir", "getEventCallback", "Lkotlin/Function3;", "Lcom/amplitude/core/events/BaseEvent;", "", "Lkotlin/ParameterName;", "name", "status", "message", "", "Lcom/amplitude/core/EventCallBack;", "insertId", "getEventsString", LiveUpdateRequest.CONTENT, "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrefix", "getResponseHandler", "Lcom/amplitude/core/utilities/http/ResponseHandler;", "eventPipeline", "Lcom/amplitude/core/platform/EventPipeline;", "configuration", "Lcom/amplitude/core/Configuration;", Action.SCOPE_ATTRIBUTE, "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "read", "key", "Lcom/amplitude/core/Storage$Constants;", "readEventsContent", "", "releaseFile", "filePath", "remove", "(Lcom/amplitude/core/Storage$Constants;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeEventCallback", "removeFile", "", "rollover", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "splitEventFile", "events", "Lorg/json/JSONArray;", "write", "value", "(Lcom/amplitude/core/Storage$Constants;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeEvent", DatabaseConstants.EVENT_FIELD, "(Lcom/amplitude/core/events/BaseEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidStorage implements Storage, EventsFileStorage {

    @NotNull
    public static final String STORAGE_PREFIX = "amplitude-android";
    private final String prefix;
    private final SharedPreferences sharedPreferences;
    private final String storageKey;
    private final AndroidStorageV2 storageV2;

    public AndroidStorage(@NotNull Context context, @NotNull String str, @NotNull Logger logger, @Nullable String str2, @NotNull Diagnostics diagnostics) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str, "storageKey");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
        this.storageKey = str;
        this.prefix = str2;
        SharedPreferences sharedPreferences = context.getSharedPreferences(getPrefix() + CoreConstants.DASH_CHAR + str, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…le, Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
        File dir = context.getDir(getDir(), 0);
        Intrinsics.checkNotNullExpressionValue(dir, "storageDirectory");
        this.storageV2 = new AndroidStorageV2(str, logger, sharedPreferences, dir, diagnostics);
    }

    @NotNull
    public final String getStorageKey() {
        return this.storageKey;
    }

    @Nullable
    /* JADX INFO: renamed from: getPrefix$android_release, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    /* JADX INFO: renamed from: getStorageV2$android_release, reason: from getter */
    public final AndroidStorageV2 getStorageV2() {
        return this.storageV2;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public Object writeEvent(@NotNull BaseEvent baseEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objWriteEvent = this.storageV2.writeEvent(baseEvent, continuation);
        return objWriteEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWriteEvent : Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public Object write(@NotNull Storage.Constants constants, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objWrite = this.storageV2.write(constants, str, continuation);
        return objWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWrite : Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public Object remove(@NotNull Storage.Constants constants, @NotNull Continuation<? super Unit> continuation) {
        Object objRemove = this.storageV2.remove(constants, continuation);
        return objRemove == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemove : Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Object rollover(@NotNull Continuation<? super Unit> continuation) {
        Object objRollover = this.storageV2.rollover(continuation);
        return objRollover == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRollover : Unit.INSTANCE;
    }

    @Override // com.amplitude.core.Storage
    @Nullable
    public String read(@NotNull Storage.Constants key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.storageV2.read(key);
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @NotNull
    public List<Object> readEventsContent() {
        return this.storageV2.readEventsContent();
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void releaseFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.storageV2.releaseFile(filePath);
    }

    @Override // com.amplitude.core.Storage, com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Object getEventsString(@NotNull Object obj, @NotNull Continuation<? super String> continuation) {
        return this.storageV2.getEventsString(obj, continuation);
    }

    @Override // com.amplitude.core.Storage
    @NotNull
    public ResponseHandler getResponseHandler(@NotNull EventPipeline eventPipeline, @NotNull Configuration configuration, @NotNull CoroutineScope scope, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(eventPipeline, "eventPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(scope, Action.SCOPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return this.storageV2.getResponseHandler(eventPipeline, configuration, scope, dispatcher);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public boolean removeFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.storageV2.removeFile(filePath);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    @Nullable
    public Function3<BaseEvent, Integer, String, Unit> getEventCallback(@NotNull String insertId) {
        Intrinsics.checkNotNullParameter(insertId, "insertId");
        return this.storageV2.getEventCallback(insertId);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void removeEventCallback(@NotNull String insertId) {
        Intrinsics.checkNotNullParameter(insertId, "insertId");
        this.storageV2.removeEventCallback(insertId);
    }

    @Override // com.amplitude.core.utilities.EventsFileStorage
    public void splitEventFile(@NotNull String filePath, @NotNull JSONArray events) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(events, "events");
        this.storageV2.splitEventFile(filePath, events);
    }

    private final String getPrefix() {
        String str = this.prefix;
        return str == null ? STORAGE_PREFIX : str;
    }

    private final String getDir() {
        if (this.prefix != null) {
            return this.prefix + "-disk-queue";
        }
        return "amplitude-disk-queue";
    }
}
