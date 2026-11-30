package com.disney.id.android;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.StringExtensionsKt;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BaseGCResponse;
import com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback;
import com.disney.id.android.services.GCResponseError;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.utils.GsonUtils;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.AuthenticatorConstants;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import org.jivesoftware.smackx.bookmarks.Bookmarks;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\f*\u0002Õ\u0001\b\u0000\u0018\u0000 Þ\u00012\u00020\u0001:\u0004Þ\u0001ß\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 JW\u0010-\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010)H\u0000¢\u0006\u0004\b+\u0010,J#\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J+\u00107\u001a\u00020\n2\u0006\u00106\u001a\u0002052\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b7\u00108J#\u0010=\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\u00192\b\u0010:\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u00104J\u001b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020?H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020E*\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020\n2\u0006\u0010B\u001a\u00020?2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bN\u0010\u0017J\u001f\u0010P\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\rH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010R\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\bR\u0010SJ'\u0010T\u001a\u00020\n2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bT\u00101J\u000f\u0010U\u001a\u00020\nH\u0002¢\u0006\u0004\bU\u0010\u0003J+\u0010Y\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010W\u001a\u00020V2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bY\u0010ZJ/\u0010]\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010y\u001a\u00020x8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0080\u0001\u001a\u00020\u007f8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010¿\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R'\u0010Â\u0001\u001a\u00030Á\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bÂ\u0001\u0010Ã\u0001\u0012\u0005\bÆ\u0001\u0010\u0003\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010Ç\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001c\u0010Ê\u0001\u001a\u00070É\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R#\u0010Ó\u0001\u001a\f\u0012\u0005\u0012\u00030Ò\u0001\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R0\u0010Ý\u0001\u001a\u0005\u0018\u00010Ò\u00012\n\u0010Ø\u0001\u001a\u0005\u0018\u00010Ò\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006à\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSession;", "Lcom/disney/id/android/Session;", "<init>", "()V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "", "refreshTokenExpired", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Z", "shouldGuestBeRefreshed", "", "loadGuestFromStorage", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "", "delayUntilRefresh", "", "conversationId", "sourceEventInfo", "scheduleTokenRefresh", "(JLjava/lang/String;Ljava/lang/String;)V", "", "attemptCount", "nextTokenRefreshInterval$OneID_release", "(I)J", "nextTokenRefreshInterval", "Lcom/google/gson/JsonElement;", "data", "Lcom/google/gson/JsonObject;", "processNewToken$OneID_release", "(Lcom/google/gson/JsonElement;Lcom/disney/id/android/tracker/TrackerEventKey;)Lcom/google/gson/JsonObject;", "processNewToken", "refreshToken$OneID_release", "(Ljava/lang/String;Ljava/lang/String;)V", "refreshToken", "Lcom/disney/id/android/OneIDError;", "error", "Lorg/json/JSONObject;", "ppuData", "", "", "ppus", "Lkotlin/Function0;", "onCompletion", "handleCompletions$OneID_release", "(Lcom/disney/id/android/OneIDError;Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "handleCompletions", "Lcom/disney/id/android/OptionalConfigs;", "optionalConfigs", "end", "(Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "notifyOwnerOfLogout", "isLoggedIn", "()Z", "Lcom/disney/id/android/Session$ResultCallback;", "callback", "refreshGuest", "(Lcom/disney/id/android/Session$ResultCallback;Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "guestJsonElement", "tokenJsonElement", "saveGuestOrTokenToStorage$OneID_release", "(Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;)V", "saveGuestOrTokenToStorage", "highTrust", "Lcom/disney/id/android/Guest;", "getGuestObject", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Lcom/disney/id/android/Guest;", "guest", "setExpiration", "(Lcom/disney/id/android/Guest;)V", "Lcom/disney/id/android/Token;", "exp", "setAccessTokenExpiration", "(Lcom/disney/id/android/Token;Ljava/lang/Long;)Lcom/disney/id/android/Token;", "initiateScheduledRefresh", "(Lcom/disney/id/android/Guest;Ljava/lang/String;)V", "timestamp", "secondsUntilExpiration", "(Ljava/lang/Long;)J", "calculateRefreshIntervalForExpiredToken", "tokenTTL", "calculateRefreshIntervalForValidToken", "(IJ)J", "clearLocalStorage", "(Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)V", "remoteLogout", "setGuestFreshnessTimestamp", "", "throwable", "loggerMessage", "buildErrorFromOnError", "(Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/Throwable;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lretrofit2/Response;", SaslNonza.Response.ELEMENT, "buildErrorFromResponseFailure", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lretrofit2/Response;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lcom/disney/id/android/services/GCResponseError;", "errorBody", "buildErrorFromResponse", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/services/GCResponseError;)Lcom/disney/id/android/OneIDError;", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/Connectivity;", AnalyticsConstants.CONNECTIVITY, "Lcom/disney/id/android/Connectivity;", "getConnectivity$OneID_release", "()Lcom/disney/id/android/Connectivity;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/Connectivity;)V", "Lcom/disney/id/android/localdata/LocalStorage;", Bookmarks.ELEMENT, "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Lcom/disney/id/android/localdata/ExposedStorage;", "oneIdStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getOneIdStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setOneIdStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/GuestHandler;", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/services/GCService;", "gcService", "Lcom/disney/id/android/services/GCService;", "getGcService$OneID_release", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "Lcom/disney/id/android/SCALPController;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "Lcom/disney/id/android/RecoveryContext;", "recoveryContext", "Lcom/disney/id/android/RecoveryContext;", "getRecoveryContext$OneID_release", "()Lcom/disney/id/android/RecoveryContext;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/RecoveryContext;)V", "Lcom/disney/id/android/HeadlessListenerHolder;", "headlessListenerHolder", "Lcom/disney/id/android/HeadlessListenerHolder;", "getHeadlessListenerHolder$OneID_release", "()Lcom/disney/id/android/HeadlessListenerHolder;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/HeadlessListenerHolder;)V", "Landroid/os/HandlerThread;", "refreshThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "refreshHandler", "Landroid/os/Handler;", "getRefreshHandler$OneID_release", "()Landroid/os/Handler;", "getRefreshHandler$OneID_release$annotations", "guestStalenessTTLInMilliseconds", "J", "Lcom/disney/id/android/OneIDSession$RefreshRunner;", "refreshRunner", "Lcom/disney/id/android/OneIDSession$RefreshRunner;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshingToken", "Ljava/util/concurrent/atomic/AtomicBoolean;", "tokenRefreshRetryAttempts", "I", "Ljava/lang/ref/WeakReference;", "Lcom/disney/id/android/Session$Owner;", "weakOwner", "Ljava/lang/ref/WeakReference;", "com/disney/id/android/OneIDSession$tokenConnectivityListener$1", "tokenConnectivityListener", "Lcom/disney/id/android/OneIDSession$tokenConnectivityListener$1;", "value", "getOwner", "()Lcom/disney/id/android/Session$Owner;", "setOwner", "(Lcom/disney/id/android/Session$Owner;)V", "owner", "Companion", "RefreshRunner", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOneIDSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDSession.kt\ncom/disney/id/android/OneIDSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2712:1\n1#2:2713\n766#3:2714\n857#3,2:2715\n1855#3,2:2717\n*S KotlinDebug\n*F\n+ 1 OneIDSession.kt\ncom/disney/id/android/OneIDSession\n*L\n915#1:2714\n915#1:2715,2\n923#1:2717,2\n*E\n"})
public final class OneIDSession implements Session {
    private static final String TAG = OneIDSession.class.getSimpleName();

    @Inject
    public Context appContext;

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Connectivity connectivity;

    @Inject
    public GCService gcService;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public HeadlessListenerHolder headlessListenerHolder;

    @Inject
    public Logger logger;

    @Inject
    public ExposedStorage oneIdStorage;

    @Inject
    public RecoveryContext recoveryContext;
    private final Handler refreshHandler;
    private final RefreshRunner refreshRunner;
    private final HandlerThread refreshThread;

    @Inject
    public SCALPController scalpController;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swid;
    private final OneIDSession$tokenConnectivityListener$1 tokenConnectivityListener;
    private int tokenRefreshRetryAttempts;

    @Inject
    public Tracker tracker;
    private WeakReference<Session.Owner> weakOwner;
    private long guestStalenessTTLInMilliseconds = 86400000;
    private AtomicBoolean refreshingToken = new AtomicBoolean(false);

    /* JADX WARN: Type inference failed for: r0v6, types: [com.disney.id.android.OneIDSession$tokenConnectivityListener$1] */
    public OneIDSession() {
        OneIDDagger.getComponent().inject(this);
        HandlerThread handlerThread = new HandlerThread("OneID Token Refresh");
        this.refreshThread = handlerThread;
        handlerThread.start();
        this.refreshHandler = new Handler(handlerThread.getLooper());
        this.refreshRunner = new RefreshRunner();
        this.tokenConnectivityListener = new Connectivity.Listener() { // from class: com.disney.id.android.OneIDSession$tokenConnectivityListener$1
            @Override // com.disney.id.android.Connectivity.Listener
            public void onConnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onConnect", null, 4, null);
                Guest guest = this.this$0.getGuestHandler$OneID_release().get();
                if (guest != null) {
                    this.this$0.initiateScheduledRefresh(guest, "source(onConnected)");
                }
            }

            @Override // com.disney.id.android.Connectivity.Listener
            public void onDisconnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onDisconnect", null, 4, null);
                this.this$0.getRefreshHandler().removeCallbacks(this.this$0.refreshRunner);
            }
        };
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final Connectivity getConnectivity$OneID_release() {
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            return connectivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.CONNECTIVITY);
        return null;
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Bookmarks.ELEMENT);
        return null;
    }

    public final ExposedStorage getOneIdStorage$OneID_release() {
        ExposedStorage exposedStorage = this.oneIdStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIdStorage");
        return null;
    }

    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final GCService getGcService$OneID_release() {
        GCService gCService = this.gcService;
        if (gCService != null) {
            return gCService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gcService");
        return null;
    }

    public final HeadlessListenerHolder getHeadlessListenerHolder$OneID_release() {
        HeadlessListenerHolder headlessListenerHolder = this.headlessListenerHolder;
        if (headlessListenerHolder != null) {
            return headlessListenerHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headlessListenerHolder");
        return null;
    }

    /* JADX INFO: renamed from: getRefreshHandler$OneID_release, reason: from getter */
    public final Handler getRefreshHandler() {
        return this.refreshHandler;
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/OneIDSession$RefreshRunner;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "(Lcom/disney/id/android/OneIDSession;)V", "", "run", "()V", "", "conversationId", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "sourceEventInfo", "getSourceEventInfo", "setSourceEventInfo", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class RefreshRunner implements Runnable {
        private String conversationId;
        private String sourceEventInfo;

        public RefreshRunner() {
        }

        public final void setConversationId(String str) {
            this.conversationId = str;
        }

        public final void setSourceEventInfo(String str) {
            this.sourceEventInfo = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            OneIDSession.this.refreshToken$OneID_release(this.conversationId, this.sourceEventInfo);
            this.conversationId = null;
            this.sourceEventInfo = null;
        }
    }

    public Session.Owner getOwner() {
        WeakReference<Session.Owner> weakReference = this.weakOwner;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.disney.id.android.Session
    public void setOwner(Session.Owner owner) {
        this.weakOwner = owner != null ? new WeakReference<>(owner) : null;
    }

    @Override // com.disney.id.android.Session
    public boolean refreshTokenExpired(TrackerEventKey trackerEventKey) {
        Token token$OneID_release;
        Long refreshExp;
        Guest guestObject = getGuestObject(trackerEventKey);
        if (guestObject == null || (token$OneID_release = guestObject.getToken$OneID_release()) == null || (refreshExp = token$OneID_release.getRefreshExp()) == null) {
            return true;
        }
        return new Date(refreshExp.longValue()).before(new Date());
    }

    private final Guest getGuestObject(TrackerEventKey trackerEventKey) {
        JsonElement jsonElement;
        String str = getStorage$OneID_release().get(getConfigHandler$OneID_release().get().getClientId() + ".guest");
        Guest guest = null;
        if (str != null) {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                jsonElement = (JsonElement) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(str, JsonElement.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, JsonElement.class));
            } catch (Exception e) {
                OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
                if (event != null) {
                    event.appendCodes$OneID_release("INVALID_JSON", "CLIENT_FAILURE", "error(rawguestloadfailure)");
                }
                Logger logger$OneID_release = getLogger$OneID_release();
                String TAG2 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                logger$OneID_release.e(TAG2, "Invalid guest or token object found in storage", e);
                jsonElement = null;
            }
            try {
                guest = (Guest) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(str, Guest.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, Guest.class));
            } catch (Exception e2) {
                OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
                if (event2 != null) {
                    event2.appendCodes$OneID_release("INVALID_JSON", "CLIENT_FAILURE", "error(guestloadfailure)");
                }
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String TAG3 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                logger$OneID_release2.e(TAG3, "Invalid guest object found in storage.  Guest not loaded", e2);
            }
            if (guest != null) {
                setExpiration(guest);
                guest.setRawGuest$OneID_release(jsonElement);
            }
        }
        return guest;
    }

    @Override // com.disney.id.android.Session
    public boolean shouldGuestBeRefreshed(TrackerEventKey trackerEventKey) {
        OneIDTrackerEvent event;
        String str = getStorage$OneID_release().get(getConfigHandler$OneID_release().get().getClientId() + ".lastDateRetrieved");
        long guestLastRetrieved = 0;
        if (str != null) {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                guestLastRetrieved = ((GuestFreshnessTimestamp) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(str, GuestFreshnessTimestamp.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, GuestFreshnessTimestamp.class))).getGuestLastRetrieved();
            } catch (Exception e) {
                if (trackerEventKey != null && (event = getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                    event.appendCodes$OneID_release("INVALID_JSON", "CLIENT_FAILURE", "error(lastDateRetrieved)");
                }
                Logger logger$OneID_release = getLogger$OneID_release();
                String TAG2 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                logger$OneID_release.e(TAG2, "Invalid last retrieved date found in storage.  date not loaded", e);
            }
        }
        return new Date().getTime() - guestLastRetrieved > this.guestStalenessTTLInMilliseconds;
    }

    @Override // com.disney.id.android.Session
    public void loadGuestFromStorage(TrackerEventKey trackerEventKey) {
        String swid;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Loading guest from storage", null, 4, null);
        Guest guestObject = getGuestObject(trackerEventKey);
        getGuestHandler$OneID_release().set(guestObject);
        if (guestObject != null) {
            if (isLoggedIn()) {
                getConnectivity$OneID_release().addListener(this.tokenConnectivityListener);
                initiateScheduledRefresh(guestObject, "source(loadGuestFromStorage)");
            }
            Token token$OneID_release = guestObject.getToken$OneID_release();
            if (token$OneID_release == null || (swid = token$OneID_release.getSwid()) == null) {
                return;
            }
            getSwid$OneID_release().set(swid);
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release2, TAG2, "Guest loaded // " + swid, null, 4, null);
        }
    }

    private final void setExpiration(Guest guest) {
        if (guest.getToken$OneID_release() == null || !getOneIdStorage$OneID_release().getBoolean("expireToken", false)) {
            return;
        }
        long time = new Date().getTime() - ((long) C4Constants.HttpError.STATUS_MAX);
        Token token$OneID_release = guest.getToken$OneID_release();
        guest.setToken$OneID_release(token$OneID_release != null ? setAccessTokenExpiration(token$OneID_release, Long.valueOf(time)) : null);
    }

    private final Token setAccessTokenExpiration(Token token, Long l) {
        return Token.copy$default(token, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, l, null, null, 229375, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initiateScheduledRefresh(Guest guest, String sourceEventInfo) {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Initiating scheduled refresh sequence", null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        this.tokenRefreshRetryAttempts = 0;
        if (!getConnectivity$OneID_release().isConnected() || (token$OneID_release = guest.getToken$OneID_release()) == null) {
            return;
        }
        long jSecondsUntilExpiration = secondsUntilExpiration(token$OneID_release.getAccessExp());
        long jRoundToLong = jSecondsUntilExpiration < 30 ? 0L : MathKt.roundToLong(jSecondsUntilExpiration * 0.9d);
        Logger logger$OneID_release2 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release2, TAG2, "Scheduling initial refresh of token in " + jRoundToLong + " seconds", null, 4, null);
        scheduleTokenRefresh(jRoundToLong, null, sourceEventInfo);
    }

    private final long secondsUntilExpiration(Long timestamp) {
        return ((timestamp != null ? new Date(timestamp.longValue()) : new Date()).getTime() - new Date().getTime()) / 1000;
    }

    private static final void scheduleTokenRefresh$scheduleRefresh(OneIDSession oneIDSession, long j, long j2, String str, String str2) {
        Logger logger$OneID_release = oneIDSession.getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Clearing refresh runner before reschedule", null, 4, null);
        oneIDSession.refreshHandler.removeCallbacks(oneIDSession.refreshRunner);
        if (j >= 0) {
            Logger logger$OneID_release2 = oneIDSession.getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release2, TAG2, "Posting refresh runner with " + j2 + "ms delay", null, 4, null);
            oneIDSession.refreshRunner.setConversationId(str);
            oneIDSession.refreshRunner.setSourceEventInfo(str2);
            oneIDSession.refreshHandler.postDelayed(oneIDSession.refreshRunner, j2);
        }
    }

    @Override // com.disney.id.android.Session
    public void scheduleTokenRefresh(long delayUntilRefresh, String conversationId, String sourceEventInfo) {
        long j = delayUntilRefresh * 1000;
        if (this.refreshingToken.get()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, "Token refresh happening already, consolidating requests", null, 4, null);
            return;
        }
        scheduleTokenRefresh$scheduleRefresh(this, delayUntilRefresh, j, conversationId, sourceEventInfo);
    }

    private final long calculateRefreshIntervalForExpiredToken(int attemptCount) {
        if (attemptCount == 0) {
            return 30L;
        }
        return attemptCount > 12 ? AuthenticatorConstants.SYNC_FREQUENCY : Math.min((long) (calculateRefreshIntervalForExpiredToken(attemptCount - 1) * 1.5d), AuthenticatorConstants.SYNC_FREQUENCY);
    }

    private final long calculateRefreshIntervalForValidToken(int attemptCount, long tokenTTL) {
        long j = (long) (tokenTTL * (attemptCount == 0 ? 0.9d : 0.5d));
        if (tokenTTL < 480) {
            return Math.max(j, 30L);
        }
        return Math.max(j, 300L);
    }

    public final long nextTokenRefreshInterval$OneID_release(int attemptCount) {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Calculating refresh interval for attempt " + attemptCount, null, 4, null);
        if (!isLoggedIn()) {
            return -1L;
        }
        Guest guest = getGuestHandler$OneID_release().get();
        long jSecondsUntilExpiration = secondsUntilExpiration((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessExp());
        if (jSecondsUntilExpiration <= 0) {
            return calculateRefreshIntervalForExpiredToken(attemptCount);
        }
        return calculateRefreshIntervalForValidToken(attemptCount, jSecondsUntilExpiration);
    }

    public final JsonObject processNewToken$OneID_release(JsonElement data, TrackerEventKey trackerEventKey) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
        JsonObject asJsonObject = null;
        try {
            JsonObject asJsonObject2 = data.getAsJsonObject();
            if (asJsonObject2 != null && (jsonElement = asJsonObject2.get("token")) != null) {
                asJsonObject = jsonElement.getAsJsonObject();
            }
        } catch (Exception e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logger$OneID_release.e(TAG2, "Invalid token json", e);
            OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event != null) {
                event.appendCodes$OneID_release("INVALID_JSON", OneIDError.UNKNOWN, "exception(" + e.getMessage() + ")");
            }
        }
        if (asJsonObject != null) {
            asJsonObject.addProperty("created", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZ", Locale.US).format(new Date()));
        }
        return asJsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005d  */
    public final void refreshToken$OneID_release(final String conversationId, String sourceEventInfo) {
        String str;
        Token token$OneID_release;
        if (!this.refreshingToken.compareAndSet(false, true)) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release, TAG2, "Attempting to refresh token while already refreshing", null, 4, null);
            return;
        }
        Logger logger$OneID_release2 = getLogger$OneID_release();
        String TAG3 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release2, TAG3, "Attempting to refresh token", null, 4, null);
        if (Thread.currentThread().getId() != this.refreshThread.getId()) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release3, TAG3, "Refresh token should only occur via the refresh handler thread", null, 4, null);
            if (sourceEventInfo == null) {
                str = "incorrect(thread)";
            } else {
                str = sourceEventInfo;
            }
        } else {
            str = sourceEventInfo;
        }
        String externalRefreshToken = getGuestHandler$OneID_release().getExternalRefreshToken();
        if (externalRefreshToken != null) {
            String str2 = "externaltoken(" + StringExtensionsKt.truncateFromStart$default(externalRefreshToken, 0, false, 3, null) + ")";
            if (str == null) {
                str = str2;
            }
        }
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_REFRESH_TOKEN, getSwid$OneID_release().get(), str, null, 16, null);
        if (!getConnectivity$OneID_release().isConnected()) {
            Logger logger$OneID_release4 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release4, TAG3, "No connection.  Not attempting token refresh.", null, 4, null);
            Tracker tracker$OneID_release = getTracker$OneID_release();
            OneIDTrackerEvent event = tracker$OneID_release.getEvent(trackerEventKeyStartTransactionEvent$default);
            if (event != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
            handleCompletions$OneID_release$default(this, new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null), null, null, null, null, 30, null);
            return;
        }
        final boolean z = externalRefreshToken != null;
        if (externalRefreshToken == null) {
            Guest guest = getGuestHandler$OneID_release().get();
            externalRefreshToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getRefreshToken();
        }
        if (externalRefreshToken != null) {
            Logger logger$OneID_release5 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release5, TAG3, "Enqueueing refresh call", null, 4, null);
            Boolean optionalBoolean = getOneIdStorage$OneID_release().getOptionalBoolean("JWTEnabled", null);
            (optionalBoolean != null ? getGcService$OneID_release().refreshAuth(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), optionalBoolean, MapsKt.mapOf(TuplesKt.to("refreshToken", externalRefreshToken))) : getGcService$OneID_release().refreshAuth(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), MapsKt.mapOf(TuplesKt.to("refreshToken", externalRefreshToken)))).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$typeToken$1
            }, new GCErrorHandlingAdapter$GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v13, types: [T, org.json.JSONObject] */
                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                    JsonElement data;
                    String str3;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                    Logger logger$OneID_release6 = this.this$0.getLogger$OneID_release();
                    String str4 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release6, str4, "refreshToken // onResponseSuccess", null, 4, null);
                    OneIDTrackerEvent event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                    if (event2 != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "httpstatus(" + response.code() + ")", 3, null);
                    }
                    if (conversationId == null) {
                        this.this$0.getHeadlessListenerHolder$OneID_release().getHeadlessListener();
                    }
                    BaseGCResponse<JsonElement> baseGCResponseBody = response.body();
                    GCResponseError error = baseGCResponseBody != null ? baseGCResponseBody.getError() : null;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (error != null) {
                        OneIDSession oneIDSession = this.this$0;
                        TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                        Logger logger$OneID_release7 = oneIDSession.getLogger$OneID_release();
                        String str5 = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.d$default(logger$OneID_release7, str5, "refreshToken // have error body // " + error, null, 4, null);
                        String keyErrorCode = error.getKeyErrorCode();
                        String keyCategory = error.getKeyCategory();
                        if (StringsKt.equals$default(keyCategory, "GUEST_BLOCKED", false, 2, null) || Intrinsics.areEqual(keyErrorCode, "AUTHORIZATION_INVALID_REFRESH_TOKEN")) {
                            OneIDTrackerEvent event3 = oneIDSession.getTracker$OneID_release().getEvent(trackerEventKey);
                            String conversationId$OneID_release = event3 != null ? event3.getConversationId$OneID_release() : null;
                            Tracker tracker$OneID_release2 = oneIDSession.getTracker$OneID_release();
                            OneIDTrackerEvent event4 = tracker$OneID_release2.getEvent(trackerEventKey);
                            if (event4 != null) {
                                OneIDTrackerEvent.appendCodes$OneID_release$default(event4, keyErrorCode, keyCategory, null, 4, null);
                                str3 = keyCategory;
                            } else {
                                str3 = keyCategory;
                            }
                            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release2, trackerEventKey, false, null, null, null, false, 62, null);
                            Session.DefaultImpls.end$default(oneIDSession, null, conversationId$OneID_release, 1, null);
                            OneIDSession.handleCompletions$OneID_release$default(oneIDSession, new OneIDError(keyErrorCode, str3, new Exception(error.toString())), null, null, null, null, 30, null);
                            return;
                        }
                        if (Intrinsics.areEqual(keyCategory, "ADVISORY") || Intrinsics.areEqual(keyCategory, "ACTIONABLE_INPUT") || Intrinsics.areEqual(keyCategory, "PPU_ACTIONABLE_INPUT")) {
                            Headers headers = unconvertedResponse.headers();
                            JSONObject jSONObject = new JSONObject();
                            int size = headers.size();
                            for (int i = 0; i < size; i++) {
                                jSONObject.put(headers.name(i), headers.value(i));
                            }
                            ?? jSONObject2 = new JSONObject();
                            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                            jSONObject2.put("headers", jSONObject);
                            jSONObject2.put("status", unconvertedResponse.code());
                            BaseGCResponse<JsonElement> baseGCResponseBody2 = response.body();
                            jSONObject2.put(SaslNonza.Response.ELEMENT, new JSONObject(gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(baseGCResponseBody2) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, baseGCResponseBody2)));
                            objectRef.element = jSONObject2;
                        }
                    }
                    BaseGCResponse<JsonElement> baseGCResponseBody3 = response.body();
                    if (baseGCResponseBody3 != null && (data = baseGCResponseBody3.getData()) != null) {
                        final OneIDSession oneIDSession2 = this.this$0;
                        final TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                        final boolean z2 = z;
                        String str6 = conversationId;
                        JsonObject jsonObjectProcessNewToken$OneID_release = oneIDSession2.processNewToken$OneID_release(data, trackerEventKey2);
                        if (jsonObjectProcessNewToken$OneID_release != null) {
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey2, false, null, null, null, false, 62, null);
                            Logger logger$OneID_release8 = oneIDSession2.getLogger$OneID_release();
                            String str7 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release8, str7, "refreshToken // have token // " + jsonObjectProcessNewToken$OneID_release, null, 4, null);
                            if (z2) {
                                oneIDSession2.getGuestHandler$OneID_release().setTransientToken(jsonObjectProcessNewToken$OneID_release);
                            } else {
                                oneIDSession2.saveGuestOrTokenToStorage$OneID_release(null, jsonObjectProcessNewToken$OneID_release);
                            }
                            OneIDSession.handleCompletions$OneID_release$default(oneIDSession2, null, (JSONObject) objectRef.element, str6, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onResponseSuccess$2$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (z2) {
                                        return;
                                    }
                                    oneIDSession2.loadGuestFromStorage(trackerEventKey2);
                                }
                            }, 9, null);
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                        Logger logger$OneID_release9 = oneIDSession2.getLogger$OneID_release();
                        String str8 = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str8, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.wtf$default(logger$OneID_release9, str8, "refreshToken // token is missing // " + response.body(), null, 4, null);
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey2, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(token)", false, 32, null);
                        OneIDSession.handleCompletions$OneID_release$default(oneIDSession2, new OneIDError(OneIDError.MISSING_VALUE, "missing(token)", null, 4, null), null, null, null, null, 30, null);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    OneIDSession oneIDSession3 = this.this$0;
                    TrackerEventKey trackerEventKey3 = trackerEventKeyStartTransactionEvent$default;
                    Logger logger$OneID_release10 = oneIDSession3.getLogger$OneID_release();
                    String str9 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str9, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release10, str9, "Lack of data in response, code should have exited before now.", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey3, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(data)", false, 32, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onResponseFailure(Response<?> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    OneIDError oneIDErrorBuildErrorFromResponseFailure = this.this$0.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "refreshToken // onResponseFailure");
                    String message = oneIDErrorBuildErrorFromResponseFailure.getMessage();
                    if (message == null) {
                        message = "no message";
                    }
                    final String str3 = "source(refreshTokenResponseFailure),sourceError(" + message + ")";
                    final OneIDSession oneIDSession = this.this$0;
                    final String str4 = conversationId;
                    OneIDSession.handleCompletions$OneID_release$default(oneIDSession, oneIDErrorBuildErrorFromResponseFailure, null, null, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onResponseFailure$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            OneIDSession oneIDSession2 = oneIDSession;
                            oneIDSession2.tokenRefreshRetryAttempts++;
                            oneIDSession2.scheduleTokenRefresh(oneIDSession2.nextTokenRefreshInterval$OneID_release(oneIDSession2.tokenRefreshRetryAttempts), str4, str3);
                        }
                    }, 14, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    OneIDError oneIDErrorBuildErrorFromOnError = this.this$0.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "refreshToken // onError");
                    String message = oneIDErrorBuildErrorFromOnError.getMessage();
                    if (message == null) {
                        message = "no message";
                    }
                    final String str3 = "source(refreshTokenError),sourceError(" + message + ")";
                    final OneIDSession oneIDSession = this.this$0;
                    final String str4 = conversationId;
                    OneIDSession.handleCompletions$OneID_release$default(oneIDSession, oneIDErrorBuildErrorFromOnError, null, null, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onError$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            OneIDSession oneIDSession2 = oneIDSession;
                            oneIDSession2.tokenRefreshRetryAttempts++;
                            oneIDSession2.scheduleTokenRefresh(oneIDSession2.nextTokenRefreshInterval$OneID_release(oneIDSession2.tokenRefreshRetryAttempts), str4, str3);
                        }
                    }, 14, null);
                }
            });
            return;
        }
        Logger logger$OneID_release6 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        Logger.DefaultImpls.w$default(logger$OneID_release6, TAG3, "A refreshToken call was made but we are missing the current refresh token", null, 4, null);
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", "missing(refreshToken)", false, 32, null);
        handleCompletions$OneID_release$default(this, new OneIDError(OneIDError.GUEST_MISSING, null, null, 6, null), null, null, null, null, 30, null);
        OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
        Session.DefaultImpls.end$default(this, null, event2 != null ? event2.getConversationId$OneID_release() : null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleCompletions$OneID_release$default(OneIDSession oneIDSession, OneIDError oneIDError, JSONObject jSONObject, String str, List list, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            oneIDError = null;
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        oneIDSession.handleCompletions$OneID_release(oneIDError, jSONObject, str, list, function0);
    }

    public final void handleCompletions$OneID_release(OneIDError error, JSONObject ppuData, String conversationId, List<Object> ppus, Function0<Unit> onCompletion) {
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Refreshing token complete", null, 4, null);
        this.refreshingToken.set(false);
        if (onCompletion != null) {
            onCompletion.invoke();
        }
        if (error != null) {
            Session.Owner owner = getOwner();
            if (owner != null) {
                owner.tokenRefreshFailure(error);
                return;
            }
            return;
        }
        if (ppuData != null && conversationId != null) {
            Session.Owner owner2 = getOwner();
            if (owner2 != null) {
                owner2.tokenRefreshSuccess(ppuData, conversationId);
                return;
            }
            return;
        }
        if (ppus != null) {
            Session.Owner owner3 = getOwner();
            if (owner3 != null) {
                owner3.tokenRefreshPPU(ppus);
                return;
            }
            return;
        }
        if (ppuData != null) {
            Session.Owner owner4 = getOwner();
            if (owner4 != null) {
                owner4.tokenRefreshSuccess(ppuData, conversationId);
                return;
            }
            return;
        }
        Session.Owner owner5 = getOwner();
        if (owner5 != null) {
            owner5.tokenRefreshSuccess(null, null);
        }
    }

    @Override // com.disney.id.android.Session
    public void end(OptionalConfigs optionalConfigs, String conversationId) {
        Session.Owner owner;
        Token token$OneID_release;
        Guest guest = getGuestHandler$OneID_release().get();
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Ending session // " + ((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getSwid()), null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        getConnectivity$OneID_release().removeListener(this.tokenConnectivityListener);
        if (isLoggedIn()) {
            remoteLogout(optionalConfigs, conversationId);
        }
        clearLocalStorage(conversationId, optionalConfigs);
        if (guest == null || (owner = getOwner()) == null) {
            return;
        }
        owner.notifyOfLogout();
    }

    @Override // com.disney.id.android.Session
    public void notifyOwnerOfLogout() {
        Session.Owner owner = getOwner();
        if (owner != null) {
            owner.notifyOfLogout();
        }
    }

    private final void clearLocalStorage(String conversationId, OptionalConfigs optionalConfigs) {
        TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.LOG_CLEAR_STORAGE, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Clearing local storage", null, 4, null);
        boolean zIsLoggedIn = isLoggedIn();
        getGuestHandler$OneID_release().set(null);
        Set<String> setKeySet = getStorage$OneID_release().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt.startsWith$default((String) obj, getConfigHandler$OneID_release().get().getClientId(), false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, "clearResult(" + arrayList + ")", false, 44, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            getStorage$OneID_release().remove((String) it.next());
        }
        if (zIsLoggedIn) {
            getSwid$OneID_release().reset();
        }
    }

    private final void remoteLogout(OptionalConfigs optionalConfigs, String conversationId) {
        Token token$OneID_release;
        String refreshToken;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Calling logout service", null, 4, null);
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_LOGOUT, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        if (!getConnectivity$OneID_release().isConnected()) {
            Tracker tracker$OneID_release = getTracker$OneID_release();
            OneIDTrackerEvent event = tracker$OneID_release.getEvent(trackerEventKeyStartTransactionEvent$default);
            if (event != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
            return;
        }
        Guest guest = getGuestHandler$OneID_release().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && (refreshToken = token$OneID_release.getRefreshToken()) != null) {
            HashMap map = new HashMap();
            map.put("tokens", new String[]{refreshToken});
            getGcService$OneID_release().logout(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getSwid$OneID_release().get(), map).enqueue(new TypeToken<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$typeToken$1
            }, new GCErrorHandlingAdapter$GCCallback<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$1
                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onResponseSuccess(Response<BaseGCResponse<String>> response, Response<BaseGCResponse<String>> unconvertedResponse) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String str = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.i$default(logger$OneID_release2, str, "GuestController service: logout success", null, 4, null);
                    OneIDTrackerEvent event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                    if (event2 != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "httpstatus(" + response.code() + ")", 3, null);
                    }
                    Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onResponseFailure(Response<?> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String str = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.w$default(logger$OneID_release2, str, "Failed to logout at server", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
                public void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.this$0.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Unable to logout at server");
                }
            });
        } else {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release2, TAG2, "remote logout can't find token.", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(refreshToken)", false, 32, null);
        }
    }

    @Override // com.disney.id.android.Session
    public boolean isLoggedIn() {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Retrieving the login status", null, 4, null);
        Guest guest = getGuestHandler$OneID_release().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
            String refreshToken = token$OneID_release.getRefreshToken();
            boolean z = refreshToken != null ? !StringsKt.isBlank(refreshToken) : false;
            boolean z2 = secondsUntilExpiration(token$OneID_release.getRefreshExp()) > 0;
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    private final void setGuestFreshnessTimestamp() {
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        GuestFreshnessTimestamp guestFreshnessTimestamp = new GuestFreshnessTimestamp(new Date().getTime());
        getStorage$OneID_release().put(getConfigHandler$OneID_release().get().getClientId() + ".lastDateRetrieved", gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(guestFreshnessTimestamp) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, guestFreshnessTimestamp));
    }

    @Override // com.disney.id.android.Session
    public void refreshGuest(final Session.ResultCallback callback, OptionalConfigs optionalConfigs, String conversationId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_REFRESH_GUEST, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().getGuest(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getSwid$OneID_release().get()).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshGuest$typeToken$1
        }, new GCErrorHandlingAdapter$GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.refreshGuest.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                GCResponseError error;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse<JsonElement> baseGCResponseBody = response.body();
                if (baseGCResponseBody != null && (error = baseGCResponseBody.getError()) != null) {
                    callback.onFailure(OneIDSession.this.buildErrorFromResponse(trackerEventKeyStartTransactionEvent$default, error));
                    return;
                }
                BaseGCResponse<JsonElement> baseGCResponseBody2 = response.body();
                if ((baseGCResponseBody2 != null ? baseGCResponseBody2.getData() : null) != null) {
                    Logger logger$OneID_release = OneIDSession.this.getLogger$OneID_release();
                    String str = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release, str, "Guest successfully returned from GC", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                    OneIDSession oneIDSession = OneIDSession.this;
                    BaseGCResponse<JsonElement> baseGCResponseBody3 = response.body();
                    oneIDSession.saveGuestOrTokenToStorage$OneID_release(baseGCResponseBody3 != null ? baseGCResponseBody3.getData() : null, OneIDSession.this.getGuestHandler$OneID_release().getTransientToken());
                    OneIDSession.this.loadGuestFromStorage(trackerEventKeyStartTransactionEvent$default);
                    callback.onSuccess();
                    return;
                }
                Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", null, false, 48, null);
                Logger logger$OneID_release2 = OneIDSession.this.getLogger$OneID_release();
                String str2 = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.w$default(logger$OneID_release2, str2, "Guest returned from GC caused an unexpected error", null, 4, null);
                callback.onFailure(new OneIDError(OneIDError.UNKNOWN, "Guest returned from GC caused an unexpected error", new Exception(response.toString())));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed getting guest from GC"));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error getting guest from GC"));
            }
        });
    }

    public final void saveGuestOrTokenToStorage$OneID_release(JsonElement guestJsonElement, JsonElement tokenJsonElement) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, TAG2, "Saving guest or token to storage", null, 4, null);
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        Guest guest = getGuestHandler$OneID_release().get();
        JsonElement rawGuest$OneID_release = guest != null ? guest.getRawGuest$OneID_release() : null;
        if (guestJsonElement == null) {
            guestJsonElement = rawGuest$OneID_release;
        }
        if (tokenJsonElement == null) {
            tokenJsonElement = (rawGuest$OneID_release == null || (asJsonObject = rawGuest$OneID_release.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("token")) == null) ? null : jsonElement.getAsJsonObject();
        }
        if (guestJsonElement != null && tokenJsonElement != null) {
            guestJsonElement.getAsJsonObject().add("token", tokenJsonElement);
            setGuestFreshnessTimestamp();
            String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(guestJsonElement) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, guestJsonElement);
            getStorage$OneID_release().put(getConfigHandler$OneID_release().get().getClientId() + ".guest", json);
            return;
        }
        Logger logger$OneID_release2 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.wtf$default(logger$OneID_release2, TAG2, "Attempt to save a null guest or token.  Both are required.", null, 4, null);
    }

    @Override // com.disney.id.android.Session
    public boolean highTrust() {
        Token token$OneID_release;
        Guest guest = getGuestHandler$OneID_release().get();
        return secondsUntilExpiration((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getHighTrustExp()) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromOnError(TrackerEventKey trackerEventKey, Throwable throwable, String loggerMessage) {
        Object localizedMessage = throwable.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = throwable;
        }
        boolean zContains$default = StringsKt.contains$default((CharSequence) String.valueOf(localizedMessage), (CharSequence) "timeout", false, 2, (Object) null);
        String str = OneIDError.TIMED_OUT;
        String str2 = zContains$default ? OneIDError.TIMED_OUT : "SERVICE_INTERACTION_ERROR";
        Object localizedMessage2 = throwable.getLocalizedMessage();
        if (localizedMessage2 == null) {
            localizedMessage2 = throwable;
        }
        String str3 = (StringsKt.contains$default((CharSequence) String.valueOf(localizedMessage2), (CharSequence) "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) ? "INVALID_JSON" : "UNEXPECTED_RESPONSE";
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, str3, str2, "throwable(" + throwable.getMessage() + ")", false, 32, null);
        if (loggerMessage != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, loggerMessage, null, 4, null);
        }
        Object localizedMessage3 = throwable.getLocalizedMessage();
        if (localizedMessage3 == null) {
            localizedMessage3 = throwable;
        }
        if (StringsKt.contains$default((CharSequence) String.valueOf(localizedMessage3), (CharSequence) "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) {
            str = "INVALID_JSON";
        } else {
            Object localizedMessage4 = throwable.getLocalizedMessage();
            if (localizedMessage4 == null) {
                localizedMessage4 = throwable;
            }
            if (!StringsKt.contains$default((CharSequence) String.valueOf(localizedMessage4), (CharSequence) "timeout", false, 2, (Object) null)) {
                str = OneIDError.UNKNOWN;
            }
        }
        return new OneIDError(str, throwable.getLocalizedMessage(), throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromResponseFailure(TrackerEventKey trackerEventKey, Response<?> response, String loggerMessage) {
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
        if (loggerMessage != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, loggerMessage, null, 4, null);
        }
        return new OneIDError(String.valueOf(response.code()), response.message(), new Exception(String.valueOf(response.errorBody())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromResponse(TrackerEventKey trackerEventKey, GCResponseError errorBody) {
        String keyErrorCode = errorBody.getKeyErrorCode();
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, keyErrorCode, errorBody.getKeyCategory(), null, false, 48, null);
        return new OneIDError(keyErrorCode, errorBody.getKeyErrorMessage(), new Exception(errorBody.toString()));
    }
}
