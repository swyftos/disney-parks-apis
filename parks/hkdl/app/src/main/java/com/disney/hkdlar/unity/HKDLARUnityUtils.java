package com.disney.hkdlar.unity;

import android.app.Activity;
import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlar.unity.interfaces.HKDLARUnityEventListener;
import com.disney.hkdlar.unity.interfaces.OnCreateUnityViewCallback;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.unity3d.player.IUnityPlayerLifecycleEvents;
import com.unity3d.player.UnityPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlar/unity/HKDLARUnityUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARUnityUtils {
    private static final String LOG_TAG = "HKDLARUnityUtils";
    private static Activity activity;
    private static boolean unityLoaded;
    private static boolean unityPaused;
    private static UnityPlayer unityPlayer;
    private static boolean viewStaggered;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String language = "en";
    private static Gson gson = new Gson();
    private static List<JsonObject> bufferedMessages = new ArrayList();
    private static CopyOnWriteArraySet<HKDLARUnityEventListener> unityEventListeners = new CopyOnWriteArraySet<>();

    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020*J\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020*J\u0018\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103J\u0006\u00104\u001a\u00020,J\u0006\u00105\u001a\u00020,J\u0006\u00106\u001a\u00020,J\u0006\u00107\u001a\u00020,J\u0006\u00108\u001a\u00020,J\u0006\u00109\u001a\u00020,J\u001e\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050;2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>H\u0002J \u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0005H\u0002J\u0010\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020\u0005H\u0007J\u000e\u0010E\u001a\u00020,2\u0006\u0010D\u001a\u00020\u0005J\u000e\u0010F\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020\u0005J\u0016\u0010I\u001a\u00020,2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KJ\u001a\u0010M\u001a\u00020,2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130OJ\u000e\u0010P\u001a\u00020,2\u0006\u0010Q\u001a\u00020\u0005J&\u0010R\u001a\u00020,2\u0006\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u0001J6\u0010V\u001a\u00020,2\u0006\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u0005J\u0006\u0010I\u001a\u00020,J\u0006\u0010Z\u001a\u00020,J\u0006\u0010[\u001a\u00020,J\u000e\u0010\\\u001a\u00020,2\u0006\u0010]\u001a\u00020\u0013J\u000e\u0010^\u001a\u00020,2\u0006\u0010]\u001a\u00020\u0013J\u000e\u0010_\u001a\u00020,2\u0006\u0010]\u001a\u00020\u0013J\u000e\u0010`\u001a\u00020,2\u0006\u0010]\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020,2\u0006\u0010b\u001a\u00020\u0005J(\u0010c\u001a\u00020,2\u0006\u0010d\u001a\u00020\u00052\u0006\u0010e\u001a\u00020>2\u0006\u0010f\u001a\u00020\u00132\u0006\u0010g\u001a\u00020\u0013H\u0007J\u0010\u0010h\u001a\u00020,2\u0006\u0010B\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/disney/hkdlar/unity/HKDLARUnityUtils$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LOG_TAG", C4Constants.LogDomain.DEFAULT, "unityPlayer", "Lcom/unity3d/player/UnityPlayer;", "getUnityPlayer", "()Lcom/unity3d/player/UnityPlayer;", "setUnityPlayer", "(Lcom/unity3d/player/UnityPlayer;)V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "unityPaused", C4Constants.LogDomain.DEFAULT, "getUnityPaused", "()Z", "setUnityPaused", "(Z)V", "unityLoaded", "getUnityLoaded", "setUnityLoaded", "viewStaggered", "getViewStaggered", "setViewStaggered", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, "getLanguage", "()Ljava/lang/String;", "setLanguage", "(Ljava/lang/String;)V", "gson", "Lcom/google/gson/Gson;", "bufferedMessages", C4Constants.LogDomain.DEFAULT, "Lcom/google/gson/JsonObject;", "unityEventListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/disney/hkdlar/unity/interfaces/HKDLARUnityEventListener;", "addUnityEventListener", C4Constants.LogDomain.DEFAULT, "listener", "removeUnityEventListener", "createUnityPlayer", "ule", "Lcom/unity3d/player/IUnityPlayerLifecycleEvents;", "callback", "Lcom/disney/hkdlar/unity/interfaces/OnCreateUnityViewCallback;", "focus", "pause", "resume", "unload", "quitPlayer", "restartScene", "splitStringIntoFixedLen", C4Constants.LogDomain.DEFAULT, "str", "size", C4Constants.LogDomain.DEFAULT, "sendMessage", "gameObject", "methodName", "message", "setAPIBaseURL", "url", "setCDNBaseURL", "setUnityLanguage", "setARWorld", "world", "setLocation", "latitude", C4Constants.LogDomain.DEFAULT, "longitude", "setUserFeatureFlags", "featureFlags", C4Constants.LogDomain.DEFAULT, "setCollectibleIDMapping", "mappingJsonStr", "sendAPIResultSuccess", "requestID", "method", "result", "sendAPIResultFailure", "errorMessage", "errorCode", "statusCode", "setLoggedIn", "setGuest", "getBaiduMapPermissionResponse", "value", "setBaiduMapPermissionResponse", "sendIsLoggedIn", "sendLoginResponse", "sendCollectibleConfig", "request", "onUnitySceneLoaded", "name", "buildIndex", "isLoaded", "isValid", "onUnityMessage", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    @SourceDebugExtension({"SMAP\nHKDLARUnityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLARUnityUtils.kt\ncom/disney/hkdlar/unity/HKDLARUnityUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,543:1\n1#2:544\n216#3,2:545\n*S KotlinDebug\n*F\n+ 1 HKDLARUnityUtils.kt\ncom/disney/hkdlar/unity/HKDLARUnityUtils$Companion\n*L\n284#1:545,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void sendMessage(String gameObject, String methodName, String message) {
            String asString;
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(message, JsonObject.class) : GsonInstrumentation.fromJson(gson, message, JsonObject.class));
            JsonElement jsonElement = jsonObject.get("value");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                return;
            }
            if (asString.length() == 0) {
                Gson gson2 = HKDLARUnityUtils.gson;
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("action", jsonObject.get("action").getAsString());
                jsonObject2.addProperty("value", C4Constants.LogDomain.DEFAULT);
                jsonObject2.addProperty("messageId", UUID.randomUUID().toString());
                UnityPlayer.UnitySendMessage(gameObject, methodName, (gson2 == null ? gson2.toJson(jsonObject2) : GsonInstrumentation.toJson(gson2, jsonObject2)).toString());
                return;
            }
            List<String> listSplitStringIntoFixedLen = HKDLARUnityUtils.INSTANCE.splitStringIntoFixedLen(asString, 800);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            for (String str : listSplitStringIntoFixedLen) {
                Gson gson3 = HKDLARUnityUtils.gson;
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("action", jsonObject.get("action").getAsString());
                jsonObject3.addProperty("value", str);
                jsonObject3.addProperty("messageId", string);
                jsonObject3.addProperty("index", Integer.valueOf(listSplitStringIntoFixedLen.indexOf(str)));
                jsonObject3.addProperty("total", Integer.valueOf(listSplitStringIntoFixedLen.size()));
                UnityPlayer.UnitySendMessage(gameObject, methodName, (gson3 == null ? gson3.toJson(jsonObject3) : GsonInstrumentation.toJson(gson3, jsonObject3)).toString());
            }
        }

        private final List<String> splitStringIntoFixedLen(String str, int size) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < str.length()) {
                int i2 = i + size;
                String strSubstring = str.substring(i, Math.min(i2, str.length()));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                i = i2;
            }
            return arrayList;
        }

        public final void addUnityEventListener(HKDLARUnityEventListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            HKDLARUnityUtils.unityEventListeners.add(listener);
        }

        public final void createUnityPlayer(IUnityPlayerLifecycleEvents ule, OnCreateUnityViewCallback callback) {
            Intrinsics.checkNotNullParameter(ule, "ule");
            if (getActivity() == null) {
                LogInstrumentation.d(HKDLARUnityUtils.LOG_TAG, "Unity activity is null");
                throw new Exception("Unity activity is null");
            }
            if (getUnityPlayer() != null) {
                setUnityLoaded(true);
                UnityPlayer unityPlayer = getUnityPlayer();
                Intrinsics.checkNotNull(unityPlayer);
                unityPlayer.bringToFront();
                UnityPlayer unityPlayer2 = getUnityPlayer();
                Intrinsics.checkNotNull(unityPlayer2);
                unityPlayer2.requestLayout();
                focus();
                if (callback != null) {
                    callback.onReady();
                    return;
                }
                return;
            }
            try {
                Activity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                setUnityPlayer(new HKDLARCustomUnityPlayer(activity, ule));
                setUnityLoaded(true);
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                activity2.getWindow().clearFlags(1024);
                focus();
                if (callback != null) {
                    callback.onReady();
                }
            } catch (Exception e) {
                LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, ExceptionsKt.stackTraceToString(e));
            }
        }

        public final void focus() {
            try {
                UnityPlayer unityPlayer = getUnityPlayer();
                Intrinsics.checkNotNull(unityPlayer);
                UnityPlayer unityPlayer2 = getUnityPlayer();
                Intrinsics.checkNotNull(unityPlayer2);
                unityPlayer.windowFocusChanged(unityPlayer2.requestFocus());
                UnityPlayer unityPlayer3 = getUnityPlayer();
                Intrinsics.checkNotNull(unityPlayer3);
                unityPlayer3.resume();
            } catch (Exception e) {
                LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, e.toString());
            }
        }

        public final Activity getActivity() {
            return HKDLARUnityUtils.activity;
        }

        public final void getBaiduMapPermissionResponse(boolean value) {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "GetBaiduMapPermissionResponse");
            jsonObject.addProperty("value", Boolean.valueOf(value));
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final String getLanguage() {
            return HKDLARUnityUtils.language;
        }

        public final boolean getUnityLoaded() {
            return HKDLARUnityUtils.unityLoaded;
        }

        public final boolean getUnityPaused() {
            return HKDLARUnityUtils.unityPaused;
        }

        public final UnityPlayer getUnityPlayer() {
            return HKDLARUnityUtils.unityPlayer;
        }

        public final boolean getViewStaggered() {
            return HKDLARUnityUtils.viewStaggered;
        }

        @JvmStatic
        public final void onUnityMessage(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(message, JsonObject.class) : GsonInstrumentation.fromJson(gson, message, JsonObject.class));
            if (HKDLARUnityUtils.unityEventListeners.isEmpty()) {
                List list = HKDLARUnityUtils.bufferedMessages;
                Intrinsics.checkNotNull(jsonObject);
                list.add(jsonObject);
                return;
            }
            Iterator it = HKDLARUnityUtils.unityEventListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                HKDLARUnityEventListener hKDLARUnityEventListener = (HKDLARUnityEventListener) it.next();
                Iterator it2 = HKDLARUnityUtils.bufferedMessages.iterator();
                while (it2.hasNext()) {
                    try {
                        hKDLARUnityEventListener.onMessage((JsonObject) it2.next());
                    } catch (Exception e) {
                        String message2 = e.getMessage();
                        if (message2 != null) {
                            LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, message2);
                        }
                    }
                }
                try {
                    Intrinsics.checkNotNull(jsonObject);
                    hKDLARUnityEventListener.onMessage(jsonObject);
                } catch (Exception e2) {
                    String message3 = e2.getMessage();
                    if (message3 != null) {
                        LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, message3);
                    }
                }
            }
            HKDLARUnityUtils.bufferedMessages.clear();
        }

        @JvmStatic
        public final void onUnitySceneLoaded(String name, int buildIndex, boolean isLoaded, boolean isValid) {
            Intrinsics.checkNotNullParameter(name, "name");
            Iterator it = HKDLARUnityUtils.unityEventListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                try {
                    ((HKDLARUnityEventListener) it.next()).onSceneLoaded(name, buildIndex, isLoaded, isValid);
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message != null) {
                        LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, message);
                    }
                }
            }
        }

        public final void pause() {
            try {
                if (getUnityPlayer() != null) {
                    UnityPlayer unityPlayer = getUnityPlayer();
                    Intrinsics.checkNotNull(unityPlayer);
                    unityPlayer.pause();
                    setUnityPaused(true);
                }
            } catch (Exception e) {
                LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, e.toString());
            }
        }

        public final void quitPlayer() {
            try {
                if (getUnityPlayer() != null) {
                    UnityPlayer unityPlayer = getUnityPlayer();
                    Intrinsics.checkNotNull(unityPlayer);
                    unityPlayer.quit();
                    setUnityLoaded(false);
                }
            } catch (Error e) {
                String message = e.getMessage();
                if (message != null) {
                    LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, message);
                }
            }
        }

        public final void removeUnityEventListener(HKDLARUnityEventListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            HKDLARUnityUtils.unityEventListeners.remove(listener);
        }

        public final void restartScene() {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "LoadStartScene");
            jsonObject.addProperty("value", C4Constants.LogDomain.DEFAULT);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void resume() {
            try {
                if (getUnityPlayer() != null) {
                    UnityPlayer unityPlayer = getUnityPlayer();
                    Intrinsics.checkNotNull(unityPlayer);
                    unityPlayer.resume();
                    setUnityPaused(false);
                }
            } catch (Exception e) {
                LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, e.toString());
            }
        }

        public final void sendAPIResultFailure(String requestID, String method, String url, String errorMessage, String errorCode, String statusCode) {
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(statusCode, "statusCode");
            Gson gson = HKDLARUnityUtils.gson;
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("request_id", requestID), TuplesKt.to("success", Boolean.FALSE), TuplesKt.to("method", method), TuplesKt.to("url", url), TuplesKt.to("errorCode", errorCode), TuplesKt.to("errorDescription", errorMessage), TuplesKt.to("statusCode", statusCode)});
            String json = gson == null ? gson.toJson(mapMapOf) : GsonInstrumentation.toJson(gson, mapMapOf);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetAPIResult");
            jsonObject.addProperty("value", strEncodeToString);
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            String json2 = gsonCreate == null ? gsonCreate.toJson(jsonObject) : GsonInstrumentation.toJson(gsonCreate, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json2);
        }

        public final void sendAPIResultSuccess(String requestID, String method, String url, Object result) {
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(result, "result");
            Gson gson = HKDLARUnityUtils.gson;
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("request_id", requestID), TuplesKt.to("success", Boolean.TRUE), TuplesKt.to("method", method), TuplesKt.to("url", url), TuplesKt.to("statusCode", 200), TuplesKt.to(MethodChannelParams.DATA, result)});
            String json = gson == null ? gson.toJson(mapMapOf) : GsonInstrumentation.toJson(gson, mapMapOf);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetAPIResult");
            jsonObject.addProperty("value", strEncodeToString);
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            String json2 = gsonCreate == null ? gsonCreate.toJson(jsonObject) : GsonInstrumentation.toJson(gsonCreate, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json2);
        }

        public final void sendCollectibleConfig(String request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetCollectibleConfig");
            byte[] bytes = request.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            jsonObject.addProperty("value", Base64.encodeToString(bytes, 2));
            Unit unit = Unit.INSTANCE;
            String json = gsonCreate == null ? gsonCreate.toJson(jsonObject) : GsonInstrumentation.toJson(gsonCreate, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void sendIsLoggedIn(boolean value) {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetIsLoggedIn");
            jsonObject.addProperty("value", String.valueOf(value));
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void sendLoginResponse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetLoginResponse");
            jsonObject.addProperty("value", value);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        @Deprecated(message = "Not in use")
        public final void setAPIBaseURL(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetApiEndpoint");
            jsonObject.addProperty("value", url);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setARWorld(String world) {
            Intrinsics.checkNotNullParameter(world, "world");
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetArWorld");
            jsonObject.addProperty("value", world);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setActivity(Activity activity) {
            HKDLARUnityUtils.activity = activity;
        }

        public final void setBaiduMapPermissionResponse(boolean value) {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetBaiduMapPermissionResponse");
            jsonObject.addProperty("value", Boolean.valueOf(value));
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setCDNBaseURL(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetCdnEndpoint");
            jsonObject.addProperty("value", url);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setCollectibleIDMapping(String mappingJsonStr) {
            Intrinsics.checkNotNullParameter(mappingJsonStr, "mappingJsonStr");
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetFilterCollectibleIDMappingJSON");
            byte[] bytes = mappingJsonStr.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            jsonObject.addProperty("value", Base64.encodeToString(bytes, 2));
            Unit unit = Unit.INSTANCE;
            String json = gsonCreate == null ? gsonCreate.toJson(jsonObject) : GsonInstrumentation.toJson(gsonCreate, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setGuest() {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetAccountType");
            jsonObject.addProperty("value", "Guest");
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setLanguage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLARUnityUtils.language = str;
        }

        public final void setLocation(double latitude, double longitude) {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "PassCurrentLocation");
            jsonObject.addProperty("value", latitude + "," + longitude);
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setLoggedIn() {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetAccountType");
            jsonObject.addProperty("value", "Logged_In");
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x007a  */
        public final void setUnityLanguage(String language) {
            Intrinsics.checkNotNullParameter(language, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = language.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3241) {
                if (iHashCode != 3383) {
                    if (iHashCode != 3428) {
                        if (iHashCode != 115814250) {
                            if (iHashCode == 115814402 && lowerCase.equals("zh-hk")) {
                                HKDLARUnityUtils.INSTANCE.setLanguage("zh-HK");
                            } else {
                                HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
                            }
                        } else if (lowerCase.equals("zh-cn")) {
                            HKDLARUnityUtils.INSTANCE.setLanguage("zh-CN");
                        } else {
                            HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
                        }
                    } else if (lowerCase.equals("ko")) {
                        HKDLARUnityUtils.INSTANCE.setLanguage("ko");
                    } else {
                        HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
                    }
                } else if (lowerCase.equals("ja")) {
                    HKDLARUnityUtils.INSTANCE.setLanguage("ja");
                } else {
                    HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
                }
            } else if (lowerCase.equals("en")) {
                HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
            } else {
                HKDLARUnityUtils.INSTANCE.setLanguage("en-US");
            }
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "SetAppLanguage");
            jsonObject.addProperty("value", HKDLARUnityUtils.INSTANCE.getLanguage());
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }

        public final void setUnityLoaded(boolean z) {
            HKDLARUnityUtils.unityLoaded = z;
        }

        public final void setUnityPaused(boolean z) {
            HKDLARUnityUtils.unityPaused = z;
        }

        public final void setUnityPlayer(UnityPlayer unityPlayer) {
            HKDLARUnityUtils.unityPlayer = unityPlayer;
        }

        public final void setUserFeatureFlags(Map<String, Boolean> featureFlags) {
            Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            JsonArray jsonArray = new JsonArray();
            for (Map.Entry<String, Boolean> entry : featureFlags.entrySet()) {
                String key = entry.getKey();
                Boolean value = entry.getValue();
                value.booleanValue();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("featureFlag", key);
                jsonObject.addProperty("isOn", value);
                jsonArray.add(jsonObject);
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("mappings", jsonArray);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("action", "SetUserFeatureFlag");
            String json = gsonCreate == null ? gsonCreate.toJson(jsonObject2) : GsonInstrumentation.toJson(gsonCreate, jsonObject2);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            jsonObject3.addProperty("value", Base64.encodeToString(bytes, 2));
            Unit unit = Unit.INSTANCE;
            String json2 = gsonCreate == null ? gsonCreate.toJson(jsonObject3) : GsonInstrumentation.toJson(gsonCreate, jsonObject3);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json2);
        }

        public final void setViewStaggered(boolean z) {
            HKDLARUnityUtils.viewStaggered = z;
        }

        public final void unload() {
            try {
                if (getUnityPlayer() != null) {
                    UnityPlayer unityPlayer = getUnityPlayer();
                    Intrinsics.checkNotNull(unityPlayer);
                    unityPlayer.unload();
                    setUnityLoaded(false);
                }
            } catch (Exception e) {
                LogInstrumentation.e(HKDLARUnityUtils.LOG_TAG, e.toString());
            }
        }

        private Companion() {
        }

        public final void setLocation() {
            Gson gson = HKDLARUnityUtils.gson;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "PassCurrentLocation");
            jsonObject.addProperty("value", "ERROR");
            Unit unit = Unit.INSTANCE;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sendMessage("NativeMessageReceiver", "SendMessageToDispatcher", json);
        }
    }

    @JvmStatic
    public static final void onUnityMessage(String str) {
        INSTANCE.onUnityMessage(str);
    }

    @JvmStatic
    public static final void onUnitySceneLoaded(String str, int i, boolean z, boolean z2) {
        INSTANCE.onUnitySceneLoaded(str, i, z, z2);
    }
}
