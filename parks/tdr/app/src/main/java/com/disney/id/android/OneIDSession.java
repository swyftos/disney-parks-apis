package com.disney.id.android;

import V3.C0717d;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.disney.id.android.services.BaseGCResponse;
import com.disney.id.android.services.GCResponseError;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.TrackerEventKey;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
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
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\t*\u0002Ó\u0001\b\u0000\u0018\u0000 I2\u00020\u0001:\u0002\b,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJW\u0010&\u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010$H\u0000¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0006J+\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b0\u00101J#\u00104\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u000206H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020<*\u00020<2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b>\u0010?J#\u0010@\u001a\u00020\u00072\u0006\u00109\u001a\u0002062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010\u0013J\u001f\u0010G\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bI\u0010JJ'\u0010K\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bK\u0010+J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0003J+\u0010P\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010N\u001a\u00020M2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bP\u0010QJ/\u0010T\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010S\u001a\u0006\u0012\u0002\b\u00030R2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010X\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YR\"\u0010`\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\b\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010g\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010n\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010}\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0005\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0084\u0001\u001a\u00020~8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b*\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u008b\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b-\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R)\u0010\u0092\u0001\u001a\u00030\u008c\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\u000e\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u009a\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010ª\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010²\u0001\u001a\u00030«\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010º\u0001\u001a\u00030³\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R'\u0010Å\u0001\u001a\u00030¿\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bÀ\u0001\u0010Á\u0001\u0012\u0005\bÄ\u0001\u0010\u0003\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010Ç\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÆ\u0001\u0010&R\u001b\u0010Ê\u0001\u001a\u00070È\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010É\u0001R\u0019\u0010Í\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010Ì\u0001R\u0018\u0010Î\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u0096\u0001R\"\u0010Ò\u0001\u001a\f\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010Ñ\u0001R\u0017\u0010Õ\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010Ô\u0001R/\u0010Ú\u0001\u001a\u0005\u0018\u00010Ð\u00012\n\u0010Ö\u0001\u001a\u0005\u0018\u00010Ð\u00018V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0005\bp\u0010Ù\u0001¨\u0006Û\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSession;", "Lcom/disney/id/android/c0;", "<init>", "()V", "", "e", "()Z", "Lza/G;", "a", "", "delayUntilRefresh", "", "conversationId", "sourceEventInfo", "h", "(JLjava/lang/String;Ljava/lang/String;)V", "", "attemptCount", "M", "(I)J", "Lq6/k;", Guest.DATA, "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lq6/m;", "N", "(Lq6/k;Lcom/disney/id/android/tracker/TrackerEventKey;)Lq6/m;", "O", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/OneIDError;", "error", "Lorg/json/JSONObject;", "ppuData", "", "", "ppus", "Lkotlin/Function0;", "onCompletion", "J", "(Lcom/disney/id/android/OneIDError;Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;LKa/a;)V", "Lcom/disney/id/android/OptionalConfigs;", "optionalConfigs", "f", "(Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "b", "g", "Lcom/disney/id/android/c0$c;", "callback", "c", "(Lcom/disney/id/android/c0$c;Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "guestJsonElement", "tokenJsonElement", "Q", "(Lq6/k;Lq6/k;)V", "Lcom/disney/id/android/Guest;", "A", "()Lcom/disney/id/android/Guest;", "guest", "U", "(Lcom/disney/id/android/Guest;)V", "Lcom/disney/id/android/Token;", "exp", "T", "(Lcom/disney/id/android/Token;Ljava/lang/Long;)Lcom/disney/id/android/Token;", "L", "(Lcom/disney/id/android/Guest;Ljava/lang/String;)V", "timestamp", "S", "(Ljava/lang/Long;)J", "t", "tokenTTL", "u", "(IJ)J", "v", "(Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)V", "P", "V", "", "throwable", "loggerMessage", "q", "(Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/Throwable;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lretrofit2/Response;", "response", "s", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lretrofit2/Response;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lcom/disney/id/android/services/GCResponseError;", "errorBody", "r", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/services/GCResponseError;)Lcom/disney/id/android/OneIDError;", "Landroid/content/Context;", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "appContext", "LY3/a;", "LY3/a;", "C", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lcom/disney/id/android/h;", "Lcom/disney/id/android/h;", "x", "()Lcom/disney/id/android/h;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/h;)V", "connectivity", "LX3/d;", "d", "LX3/d;", "G", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "LX3/c;", "LX3/c;", "D", "()LX3/c;", "setOneIdStorage$OneID_release", "(LX3/c;)V", "oneIdStorage", "Lcom/disney/id/android/f;", "Lcom/disney/id/android/f;", "w", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "H", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/k;", "Lcom/disney/id/android/k;", "z", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Lb4/n;", "i", "Lb4/n;", "I", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/services/GCService;", "j", "Lcom/disney/id/android/services/GCService;", "y", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "gcService", "Lcom/disney/id/android/Y;", "k", "Lcom/disney/id/android/Y;", "getScalpController$OneID_release", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lcom/disney/id/android/V;", "l", "Lcom/disney/id/android/V;", "getRecoveryContext$OneID_release", "()Lcom/disney/id/android/V;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/V;)V", "recoveryContext", "Lcom/disney/id/android/l;", "m", "Lcom/disney/id/android/l;", "B", "()Lcom/disney/id/android/l;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/l;)V", "headlessListenerHolder", "Landroid/os/HandlerThread;", "n", "Landroid/os/HandlerThread;", "refreshThread", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "F", "()Landroid/os/Handler;", "getRefreshHandler$OneID_release$annotations", "refreshHandler", "p", "guestStalenessTTLInMilliseconds", "Lcom/disney/id/android/OneIDSession$b;", "Lcom/disney/id/android/OneIDSession$b;", "refreshRunner", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshingToken", "tokenRefreshRetryAttempts", "Ljava/lang/ref/WeakReference;", "Lcom/disney/id/android/c0$b;", "Ljava/lang/ref/WeakReference;", "weakOwner", "com/disney/id/android/OneIDSession$f", "Lcom/disney/id/android/OneIDSession$f;", "tokenConnectivityListener", "value", "E", "()Lcom/disney/id/android/c0$b;", "(Lcom/disney/id/android/c0$b;)V", "owner", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class OneIDSession implements c0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f16255w = OneIDSession.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Context appContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1123h connectivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.c oneIdStorage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1121f configHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1126k guestHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public GCService gcService;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y scalpController;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public V recoveryContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1127l headlessListenerHolder;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final HandlerThread refreshThread;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Handler refreshHandler;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final b refreshRunner;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int tokenRefreshRetryAttempts;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private WeakReference<c0.b> weakOwner;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final f tokenConnectivityListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long guestStalenessTTLInMilliseconds = 86400000;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean refreshingToken = new AtomicBoolean(false);

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\t\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/OneIDSession$b;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "(Lcom/disney/id/android/OneIDSession;)V", "Lza/G;", "run", "()V", "", "a", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "conversationId", "b", "getSourceEventInfo", "sourceEventInfo", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String conversationId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String sourceEventInfo;

        public b() {
        }

        public final void a(String str) {
            this.conversationId = str;
        }

        public final void b(String str) {
            this.sourceEventInfo = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            OneIDSession.this.O(this.conversationId, this.sourceEventInfo);
            this.conversationId = null;
            this.sourceEventInfo = null;
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$c", "La4/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "Lq6/k;", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements a4.e<BaseGCResponse<q6.k>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c0.c f16282c;

        c(TrackerEventKey trackerEventKey, c0.c cVar) {
            this.f16281b = trackerEventKey;
            this.f16282c = cVar;
        }

        @Override // a4.e
        public void a(Response<BaseGCResponse<q6.k>> response, Response<BaseGCResponse<q6.k>> unconvertedResponse) {
            GCResponseError error;
            kotlin.jvm.internal.t.f(response, "response");
            kotlin.jvm.internal.t.f(unconvertedResponse, "unconvertedResponse");
            BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
            if (baseGCResponse != null && (error = baseGCResponse.getError()) != null) {
                this.f16282c.b(OneIDSession.this.r(this.f16281b, error));
                return;
            }
            BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
            if ((baseGCResponse2 != null ? (q6.k) baseGCResponse2.getData() : null) == null) {
                b4.n.a.a(OneIDSession.this.I(), this.f16281b, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", null, false, 48, null);
                Y3.a aVarC = OneIDSession.this.C();
                String str = OneIDSession.f16255w;
                kotlin.jvm.internal.t.e(str, "TAG");
                Y3.a.C0062a.d(aVarC, str, "Guest returned from GC caused an unexpected error", null, 4, null);
                this.f16282c.b(new OneIDError(OneIDError.UNKNOWN, "Guest returned from GC caused an unexpected error", new Exception(response.toString())));
                return;
            }
            Y3.a aVarC2 = OneIDSession.this.C();
            String str2 = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str2, "TAG");
            Y3.a.C0062a.a(aVarC2, str2, "Guest successfully returned from GC", null, 4, null);
            b4.n.a.a(OneIDSession.this.I(), this.f16281b, false, null, null, null, false, 62, null);
            OneIDSession oneIDSession = OneIDSession.this;
            BaseGCResponse baseGCResponse3 = (BaseGCResponse) response.body();
            oneIDSession.Q(baseGCResponse3 != null ? (q6.k) baseGCResponse3.getData() : null, OneIDSession.this.z().getTransientToken());
            OneIDSession.this.a();
            this.f16282c.a();
        }

        @Override // a4.e
        public void b(Response<?> response) {
            kotlin.jvm.internal.t.f(response, "response");
            this.f16282c.b(OneIDSession.this.s(this.f16281b, response, "Failed getting guest from GC"));
        }

        @Override // a4.e
        public void onError(Throwable throwable) {
            kotlin.jvm.internal.t.f(throwable, "throwable");
            this.f16282c.b(OneIDSession.this.q(this.f16281b, throwable, "Error getting guest from GC"));
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$d", "La4/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "Lq6/k;", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class d implements a4.e<BaseGCResponse<q6.k>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16286d;

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends kotlin.jvm.internal.v implements Ka.a<za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OneIDSession f16287a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f16288b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f16289c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OneIDSession oneIDSession, String str, String str2) {
                super(0);
                this.f16287a = oneIDSession;
                this.f16288b = str;
                this.f16289c = str2;
            }

            public final void a() {
                OneIDSession oneIDSession = this.f16287a;
                oneIDSession.tokenRefreshRetryAttempts++;
                oneIDSession.h(oneIDSession.M(oneIDSession.tokenRefreshRetryAttempts), this.f16288b, this.f16289c);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class b extends kotlin.jvm.internal.v implements Ka.a<za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OneIDSession f16290a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f16291b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f16292c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(OneIDSession oneIDSession, String str, String str2) {
                super(0);
                this.f16290a = oneIDSession;
                this.f16291b = str;
                this.f16292c = str2;
            }

            public final void a() {
                OneIDSession oneIDSession = this.f16290a;
                oneIDSession.tokenRefreshRetryAttempts++;
                oneIDSession.h(oneIDSession.M(oneIDSession.tokenRefreshRetryAttempts), this.f16291b, this.f16292c);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class c extends kotlin.jvm.internal.v implements Ka.a<za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f16293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ OneIDSession f16294b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(boolean z4, OneIDSession oneIDSession) {
                super(0);
                this.f16293a = z4;
                this.f16294b = oneIDSession;
            }

            public final void a() {
                if (this.f16293a) {
                    return;
                }
                this.f16294b.a();
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        d(String str, TrackerEventKey trackerEventKey, boolean z4) {
            this.f16284b = str;
            this.f16285c = trackerEventKey;
            this.f16286d = z4;
        }

        @Override // a4.e
        public void a(Response<BaseGCResponse<q6.k>> response, Response<BaseGCResponse<q6.k>> unconvertedResponse) throws JSONException {
            q6.k kVar;
            String str;
            kotlin.jvm.internal.t.f(response, "response");
            kotlin.jvm.internal.t.f(unconvertedResponse, "unconvertedResponse");
            Y3.a aVarC = OneIDSession.this.C();
            String str2 = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str2, "TAG");
            Y3.a.C0062a.a(aVarC, str2, "refreshToken // onResponseSuccess", null, 4, null);
            if (this.f16284b == null) {
                OneIDSession.this.B().a();
            }
            BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
            GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
            kotlin.jvm.internal.N n5 = new kotlin.jvm.internal.N();
            if (error != null) {
                OneIDSession oneIDSession = OneIDSession.this;
                TrackerEventKey trackerEventKey = this.f16285c;
                Y3.a aVarC2 = oneIDSession.C();
                String str3 = OneIDSession.f16255w;
                kotlin.jvm.internal.t.e(str3, "TAG");
                Y3.a.C0062a.a(aVarC2, str3, "refreshToken // have error body // " + error, null, 4, null);
                String keyErrorCode = error.getKeyErrorCode();
                String keyCategory = error.getKeyCategory();
                if (Ua.s.A(keyCategory, "GUEST_BLOCKED", false, 2, (Object) null) || kotlin.jvm.internal.t.a(keyErrorCode, "AUTHORIZATION_INVALID_REFRESH_TOKEN")) {
                    b4.k kVarH = oneIDSession.I().h(trackerEventKey);
                    String strC = kVarH != null ? kVarH.c() : null;
                    b4.n nVarI = oneIDSession.I();
                    b4.k kVarH2 = nVarI.h(trackerEventKey);
                    if (kVarH2 != null) {
                        b4.k.b(kVarH2, keyErrorCode, keyCategory, null, 4, null);
                        str = keyCategory;
                    } else {
                        str = keyCategory;
                    }
                    b4.n.a.a(nVarI, trackerEventKey, false, null, null, null, false, 62, null);
                    c0.a.a(oneIDSession, null, strC, 1, null);
                    OneIDSession.K(oneIDSession, new OneIDError(keyErrorCode, str, new Exception(error.toString())), null, null, null, null, 30, null);
                    return;
                }
                if (kotlin.jvm.internal.t.a(keyCategory, "ADVISORY") || kotlin.jvm.internal.t.a(keyCategory, "ACTIONABLE_INPUT") || kotlin.jvm.internal.t.a(keyCategory, "PPU_ACTIONABLE_INPUT")) {
                    qb.u uVarHeaders = unconvertedResponse.headers();
                    JSONObject jSONObject = new JSONObject();
                    int size = uVarHeaders.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        jSONObject.put(uVarHeaders.d(i5), uVarHeaders.i(i5));
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
                    jSONObject2.put("headers", jSONObject);
                    jSONObject2.put("status", unconvertedResponse.code());
                    jSONObject2.put("response", new JSONObject(eVarB.q(response.body())));
                    n5.a = jSONObject2;
                }
            }
            BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
            if (baseGCResponse2 == null || (kVar = (q6.k) baseGCResponse2.getData()) == null) {
                OneIDSession oneIDSession2 = OneIDSession.this;
                TrackerEventKey trackerEventKey2 = this.f16285c;
                Y3.a aVarC3 = oneIDSession2.C();
                String str4 = OneIDSession.f16255w;
                kotlin.jvm.internal.t.e(str4, "TAG");
                Y3.a.C0062a.e(aVarC3, str4, "Lack of data in response, code should have exited before now.", null, 4, null);
                b4.n.a.a(oneIDSession2.I(), trackerEventKey2, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(data)", false, 32, null);
                return;
            }
            OneIDSession oneIDSession3 = OneIDSession.this;
            TrackerEventKey trackerEventKey3 = this.f16285c;
            boolean z4 = this.f16286d;
            String str5 = this.f16284b;
            q6.m mVarN = oneIDSession3.N(kVar, trackerEventKey3);
            if (mVarN == null) {
                Y3.a aVarC4 = oneIDSession3.C();
                String str6 = OneIDSession.f16255w;
                kotlin.jvm.internal.t.e(str6, "TAG");
                Y3.a.C0062a.e(aVarC4, str6, "refreshToken // token is missing // " + response.body(), null, 4, null);
                b4.n.a.a(oneIDSession3.I(), trackerEventKey3, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(token)", false, 32, null);
                OneIDSession.K(oneIDSession3, new OneIDError(OneIDError.MISSING_VALUE, "missing(token)", null, 4, null), null, null, null, null, 30, null);
                za.G g5 = za.G.a;
                return;
            }
            b4.n.a.a(oneIDSession3.I(), trackerEventKey3, false, null, null, null, false, 62, null);
            Y3.a aVarC5 = oneIDSession3.C();
            String str7 = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str7, "TAG");
            Y3.a.C0062a.a(aVarC5, str7, "refreshToken // have token // " + mVarN, null, 4, null);
            if (z4) {
                oneIDSession3.z().b(mVarN);
            } else {
                oneIDSession3.Q(null, mVarN);
            }
            OneIDSession.K(oneIDSession3, null, (JSONObject) n5.a, str5, null, new c(z4, oneIDSession3), 9, null);
            za.G g6 = za.G.a;
        }

        @Override // a4.e
        public void b(Response<?> response) {
            kotlin.jvm.internal.t.f(response, "response");
            OneIDError oneIDErrorS = OneIDSession.this.s(this.f16285c, response, "refreshToken // onResponseFailure");
            String message = oneIDErrorS.getMessage();
            if (message == null) {
                message = "no message";
            }
            OneIDSession oneIDSession = OneIDSession.this;
            OneIDSession.K(oneIDSession, oneIDErrorS, null, null, null, new b(oneIDSession, this.f16284b, "source(refreshTokenResponseFailure),sourceError(" + message + ")"), 14, null);
        }

        @Override // a4.e
        public void onError(Throwable throwable) {
            kotlin.jvm.internal.t.f(throwable, "throwable");
            OneIDError oneIDErrorQ = OneIDSession.this.q(this.f16285c, throwable, "refreshToken // onError");
            String message = oneIDErrorQ.getMessage();
            if (message == null) {
                message = "no message";
            }
            OneIDSession oneIDSession = OneIDSession.this;
            OneIDSession.K(oneIDSession, oneIDErrorQ, null, null, null, new a(oneIDSession, this.f16284b, "source(refreshTokenError),sourceError(" + message + ")"), 14, null);
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$e", "La4/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class e implements a4.e<BaseGCResponse<String>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16296b;

        e(TrackerEventKey trackerEventKey) {
            this.f16296b = trackerEventKey;
        }

        @Override // a4.e
        public void a(Response<BaseGCResponse<String>> response, Response<BaseGCResponse<String>> unconvertedResponse) {
            kotlin.jvm.internal.t.f(response, "response");
            kotlin.jvm.internal.t.f(unconvertedResponse, "unconvertedResponse");
            Y3.a aVarC = OneIDSession.this.C();
            String str = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.c(aVarC, str, "GuestController service: logout success", null, 4, null);
            b4.n.a.a(OneIDSession.this.I(), this.f16296b, false, null, null, null, false, 62, null);
        }

        @Override // a4.e
        public void b(Response<?> response) {
            kotlin.jvm.internal.t.f(response, "response");
            Y3.a aVarC = OneIDSession.this.C();
            String str = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.d(aVarC, str, "Failed to logout at server", null, 4, null);
            b4.n.a.a(OneIDSession.this.I(), this.f16296b, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
        }

        @Override // a4.e
        public void onError(Throwable throwable) {
            kotlin.jvm.internal.t.f(throwable, "throwable");
            OneIDSession.this.q(this.f16296b, throwable, "Unable to logout at server");
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/id/android/OneIDSession$f", "Lcom/disney/id/android/h$a;", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class f implements InterfaceC1123h.a {
        f() {
        }

        @Override // com.disney.id.android.InterfaceC1123h.a
        public void a() {
            Y3.a aVarC = OneIDSession.this.C();
            String str = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarC, str, "Received onConnect", null, 4, null);
            Guest guest = OneIDSession.this.z().get();
            if (guest != null) {
                OneIDSession.this.L(guest, "source(onConnected)");
            }
        }

        @Override // com.disney.id.android.InterfaceC1123h.a
        public void b() {
            Y3.a aVarC = OneIDSession.this.C();
            String str = OneIDSession.f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarC, str, "Received onDisconnect", null, 4, null);
            OneIDSession.this.getRefreshHandler().removeCallbacks(OneIDSession.this.refreshRunner);
        }
    }

    public OneIDSession() {
        C0717d.a().o(this);
        HandlerThread handlerThread = new HandlerThread("OneID Token Refresh");
        this.refreshThread = handlerThread;
        handlerThread.start();
        this.refreshHandler = new Handler(handlerThread.getLooper());
        this.refreshRunner = new b();
        this.tokenConnectivityListener = new f();
    }

    private final Guest A() {
        q6.k kVar;
        String str = G().get(w().get().getClientId() + ".guest");
        Guest guest = null;
        if (str != null) {
            q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
            try {
                kVar = (q6.k) eVarB.h(str, q6.k.class);
            } catch (Exception e5) {
                Y3.a aVarC = C();
                String str2 = f16255w;
                kotlin.jvm.internal.t.e(str2, "TAG");
                aVarC.c(str2, "Invalid guest or token object found in storage", e5);
                kVar = null;
            }
            try {
                guest = (Guest) eVarB.h(str, Guest.class);
            } catch (Exception e6) {
                Y3.a aVarC2 = C();
                String str3 = f16255w;
                kotlin.jvm.internal.t.e(str3, "TAG");
                aVarC2.c(str3, "Invalid guest object found in storage.  Guest not loaded", e6);
            }
            if (guest != null) {
                U(guest);
                guest.setRawGuest$OneID_release(kVar);
            }
        }
        return guest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(OneIDSession oneIDSession, OneIDError oneIDError, JSONObject jSONObject, String str, List list, Ka.a aVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            oneIDError = null;
        }
        if ((i5 & 2) != 0) {
            jSONObject = null;
        }
        if ((i5 & 4) != 0) {
            str = null;
        }
        if ((i5 & 8) != 0) {
            list = null;
        }
        if ((i5 & 16) != 0) {
            aVar = null;
        }
        oneIDSession.J(oneIDError, jSONObject, str, list, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(Guest guest, String sourceEventInfo) {
        Token token$OneID_release;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Initiating scheduled refresh sequence", null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        this.tokenRefreshRetryAttempts = 0;
        if (!x().b() || (token$OneID_release = guest.getToken$OneID_release()) == null) {
            return;
        }
        long jS = S(token$OneID_release.getAccessExp());
        long jB = jS < 480 ? 0L : Ma.a.b(jS * 0.9d);
        Y3.a aVarC2 = C();
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC2, str, "Scheduling initial refresh of token in " + jB + " seconds", null, 4, null);
        h(jB, null, sourceEventInfo);
    }

    private final void P(OptionalConfigs optionalConfigs, String conversationId) {
        Token token$OneID_release;
        String refreshToken;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Calling logout service", null, 4, null);
        TrackerEventKey trackerEventKeyC = b4.n.a.c(I(), conversationId, b4.c.f13407C0, H().get(), null, optionalConfigs, 8, null);
        if (!x().b()) {
            b4.n nVarI = I();
            b4.k kVarH = nVarI.h(trackerEventKeyC);
            if (kVarH != null) {
                b4.k.b(kVarH, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            b4.n.a.a(nVarI, trackerEventKeyC, false, null, null, null, false, 62, null);
            return;
        }
        Guest guest = z().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && (refreshToken = token$OneID_release.getRefreshToken()) != null) {
            HashMap map = new HashMap();
            map.put("tokens", new String[]{refreshToken});
            y().logout(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), H().get(), map).a(new TypeToken<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$typeToken$1
            }, new e(trackerEventKeyC));
        } else {
            Y3.a aVarC2 = C();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.e(aVarC2, str, "remote logout can't find token.", null, 4, null);
            b4.n.a.a(I(), trackerEventKeyC, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(refreshToken)", false, 32, null);
        }
    }

    private static final void R(OneIDSession oneIDSession, long j5, long j6, String str, String str2) {
        Y3.a aVarC = oneIDSession.C();
        String str3 = f16255w;
        kotlin.jvm.internal.t.e(str3, "TAG");
        Y3.a.C0062a.a(aVarC, str3, "Clearing refresh runner before reschedule", null, 4, null);
        oneIDSession.refreshHandler.removeCallbacks(oneIDSession.refreshRunner);
        if (j5 >= 0) {
            Y3.a aVarC2 = oneIDSession.C();
            kotlin.jvm.internal.t.e(str3, "TAG");
            Y3.a.C0062a.a(aVarC2, str3, "Posting refresh runner with " + j6 + "ms delay", null, 4, null);
            oneIDSession.refreshRunner.a(str);
            oneIDSession.refreshRunner.b(str2);
            oneIDSession.refreshHandler.postDelayed(oneIDSession.refreshRunner, j6);
        }
    }

    private final long S(Long timestamp) {
        return ((timestamp != null ? new Date(timestamp.longValue()) : new Date()).getTime() - new Date().getTime()) / 1000;
    }

    private final Token T(Token token, Long l5) {
        return Token.copy$default(token, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, l5, null, null, 229375, null);
    }

    private final void U(Guest guest) {
        if (guest.getToken$OneID_release() == null || !D().getBoolean("expireToken", false)) {
            return;
        }
        long time = new Date().getTime() - ((long) 600);
        Token token$OneID_release = guest.getToken$OneID_release();
        guest.setToken$OneID_release(token$OneID_release != null ? T(token$OneID_release, Long.valueOf(time)) : null);
    }

    private final void V() {
        q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
        GuestFreshnessTimestamp guestFreshnessTimestamp = new GuestFreshnessTimestamp(new Date().getTime());
        G().a(w().get().getClientId() + ".lastDateRetrieved", eVarB.q(guestFreshnessTimestamp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError q(TrackerEventKey trackerEventKey, Throwable throwable, String loggerMessage) {
        Object localizedMessage = throwable.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = throwable;
        }
        boolean zT = Ua.s.T(String.valueOf(localizedMessage), "timeout", false, 2, (Object) null);
        String str = OneIDError.TIMED_OUT;
        String str2 = zT ? OneIDError.TIMED_OUT : "SERVICE_INTERACTION_ERROR";
        Object localizedMessage2 = throwable.getLocalizedMessage();
        if (localizedMessage2 == null) {
            localizedMessage2 = throwable;
        }
        String str3 = (Ua.s.T(String.valueOf(localizedMessage2), "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) ? OneIDError.INVALID_JSON : "UNEXPECTED_RESPONSE";
        b4.n.a.a(I(), trackerEventKey, false, str3, str2, "throwable(" + throwable.getMessage() + ")", false, 32, null);
        if (loggerMessage != null) {
            Y3.a aVarC = C();
            String str4 = f16255w;
            kotlin.jvm.internal.t.e(str4, "TAG");
            Y3.a.C0062a.d(aVarC, str4, loggerMessage, null, 4, null);
        }
        Object localizedMessage3 = throwable.getLocalizedMessage();
        if (localizedMessage3 == null) {
            localizedMessage3 = throwable;
        }
        if (Ua.s.T(String.valueOf(localizedMessage3), "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) {
            str = OneIDError.INVALID_JSON;
        } else {
            Object localizedMessage4 = throwable.getLocalizedMessage();
            if (localizedMessage4 == null) {
                localizedMessage4 = throwable;
            }
            if (!Ua.s.T(String.valueOf(localizedMessage4), "timeout", false, 2, (Object) null)) {
                str = OneIDError.UNKNOWN;
            }
        }
        return new OneIDError(str, throwable.getLocalizedMessage(), throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError r(TrackerEventKey trackerEventKey, GCResponseError errorBody) {
        String keyErrorCode = errorBody.getKeyErrorCode();
        b4.n.a.a(I(), trackerEventKey, false, keyErrorCode, errorBody.getKeyCategory(), null, false, 48, null);
        return new OneIDError(keyErrorCode, errorBody.getKeyErrorMessage(), new Exception(errorBody.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError s(TrackerEventKey trackerEventKey, Response<?> response, String loggerMessage) {
        b4.n.a.a(I(), trackerEventKey, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
        if (loggerMessage != null) {
            Y3.a aVarC = C();
            String str = f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.d(aVarC, str, loggerMessage, null, 4, null);
        }
        return new OneIDError(String.valueOf(response.code()), response.message(), new Exception(String.valueOf(response.errorBody())));
    }

    private final long t(int attemptCount) {
        if (attemptCount == 0) {
            return 30L;
        }
        if (attemptCount > 12) {
            return 3600L;
        }
        return Math.min((long) (t(attemptCount - 1) * 1.5d), 3600L);
    }

    private final long u(int attemptCount, long tokenTTL) {
        long j5 = (long) (tokenTTL * (attemptCount == 0 ? 0.9d : 0.5d));
        return tokenTTL < 480 ? Math.max(j5, 30L) : Math.max(j5, 300L);
    }

    private final void v(String conversationId, OptionalConfigs optionalConfigs) {
        TrackerEventKey trackerEventKeyC = b4.n.a.c(I(), conversationId, b4.c.f13443m0, H().get(), null, optionalConfigs, 8, null);
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Clearing local storage", null, 4, null);
        boolean zG = g();
        z().a(null);
        Set<String> setKeySet = G().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Ua.s.N((String) obj, w().get().getClientId(), false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        b4.n.a.a(I(), trackerEventKeyC, false, null, null, "clearResult(" + arrayList + ")", false, 44, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            G().remove((String) it.next());
        }
        if (zG) {
            H().c();
        }
    }

    public final InterfaceC1127l B() {
        InterfaceC1127l interfaceC1127l = this.headlessListenerHolder;
        if (interfaceC1127l != null) {
            return interfaceC1127l;
        }
        kotlin.jvm.internal.t.w("headlessListenerHolder");
        return null;
    }

    public final Y3.a C() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final X3.c D() {
        X3.c cVar = this.oneIdStorage;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.t.w("oneIdStorage");
        return null;
    }

    public c0.b E() {
        WeakReference<c0.b> weakReference = this.weakOwner;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Handler getRefreshHandler() {
        return this.refreshHandler;
    }

    public final X3.d G() {
        X3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.t.w("storage");
        return null;
    }

    public final Z H() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n I() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    public final void J(OneIDError error, JSONObject ppuData, String conversationId, List<Object> ppus, Ka.a<za.G> onCompletion) {
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Refreshing token complete", null, 4, null);
        this.refreshingToken.set(false);
        if (onCompletion != null) {
            onCompletion.invoke();
        }
        if (error != null) {
            c0.b bVarE = E();
            if (bVarE != null) {
                bVarE.d(error);
                return;
            }
            return;
        }
        if (ppuData != null && conversationId != null) {
            c0.b bVarE2 = E();
            if (bVarE2 != null) {
                bVarE2.c(ppuData, conversationId);
                return;
            }
            return;
        }
        if (ppus != null) {
            c0.b bVarE3 = E();
            if (bVarE3 != null) {
                bVarE3.a(ppus);
                return;
            }
            return;
        }
        if (ppuData != null) {
            c0.b bVarE4 = E();
            if (bVarE4 != null) {
                bVarE4.c(ppuData, conversationId);
                return;
            }
            return;
        }
        c0.b bVarE5 = E();
        if (bVarE5 != null) {
            bVarE5.c(null, null);
        }
    }

    public final long M(int attemptCount) {
        Token token$OneID_release;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Calculating refresh interval for attempt " + attemptCount, null, 4, null);
        if (!g()) {
            return -1L;
        }
        Guest guest = z().get();
        long jS = S((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessExp());
        return jS <= 0 ? t(attemptCount) : u(attemptCount, jS);
    }

    public final q6.m N(q6.k data, TrackerEventKey trackerEventKey) {
        q6.k kVarY;
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        kotlin.jvm.internal.t.f(trackerEventKey, "trackerEventKey");
        q6.m mVarH = null;
        try {
            q6.m mVarH2 = data.h();
            if (mVarH2 != null && (kVarY = mVarH2.y("token")) != null) {
                mVarH = kVarY.h();
            }
        } catch (Exception e5) {
            Y3.a aVarC = C();
            String str = f16255w;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarC.c(str, "Invalid token json", e5);
            b4.k kVarH = I().h(trackerEventKey);
            if (kVarH != null) {
                kVarH.a(OneIDError.INVALID_JSON, OneIDError.UNKNOWN, "exception(" + e5.getMessage() + ")");
            }
        }
        if (mVarH != null) {
            mVarH.v("created", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZ", Locale.US).format(new Date()));
        }
        return mVarH;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c  */
    public final void O(String conversationId, String sourceEventInfo) {
        String str;
        Token token$OneID_release;
        if (!this.refreshingToken.compareAndSet(false, true)) {
            Y3.a aVarC = C();
            String str2 = f16255w;
            kotlin.jvm.internal.t.e(str2, "TAG");
            Y3.a.C0062a.e(aVarC, str2, "Attempting to refresh token while already refreshing", null, 4, null);
            return;
        }
        Y3.a aVarC2 = C();
        String str3 = f16255w;
        kotlin.jvm.internal.t.e(str3, "TAG");
        Y3.a.C0062a.a(aVarC2, str3, "Attempting to refresh token", null, 4, null);
        if (Thread.currentThread().getId() != this.refreshThread.getId()) {
            Y3.a aVarC3 = C();
            kotlin.jvm.internal.t.e(str3, "TAG");
            Y3.a.C0062a.d(aVarC3, str3, "Refresh token should only occur via the refresh handler thread", null, 4, null);
            if (sourceEventInfo == null) {
                str = "incorrect(thread)";
            } else {
                str = sourceEventInfo;
            }
        } else {
            str = sourceEventInfo;
        }
        String externalRefreshToken = z().getExternalRefreshToken();
        if (externalRefreshToken != null) {
            String str4 = "externaltoken(" + com.disney.id.android.extensions.b.c(externalRefreshToken, 0, false, 3, null) + ")";
            if (str == null) {
                str = str4;
            }
        }
        TrackerEventKey trackerEventKeyC = b4.n.a.c(I(), conversationId, b4.c.f13413F0, H().get(), str, null, 16, null);
        if (!x().b()) {
            Y3.a aVarC4 = C();
            kotlin.jvm.internal.t.e(str3, "TAG");
            Y3.a.C0062a.a(aVarC4, str3, "No connection.  Not attempting token refresh.", null, 4, null);
            b4.n nVarI = I();
            b4.k kVarH = nVarI.h(trackerEventKeyC);
            if (kVarH != null) {
                b4.k.b(kVarH, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            b4.n.a.a(nVarI, trackerEventKeyC, false, null, null, null, false, 62, null);
            K(this, new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null), null, null, null, null, 30, null);
            return;
        }
        boolean z4 = externalRefreshToken != null;
        if (externalRefreshToken == null) {
            Guest guest = z().get();
            externalRefreshToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getRefreshToken();
        }
        if (externalRefreshToken != null) {
            Y3.a aVarC5 = C();
            kotlin.jvm.internal.t.e(str3, "TAG");
            Y3.a.C0062a.a(aVarC5, str3, "Enqueueing refresh call", null, 4, null);
            y().refreshAuth(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), D().getBoolean("JWTEnabled", false), kotlin.collections.M.e(za.w.a("refreshToken", externalRefreshToken))).a(new TypeToken<BaseGCResponse<q6.k>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$typeToken$1
            }, new d(conversationId, trackerEventKeyC, z4));
            return;
        }
        Y3.a aVarC6 = C();
        kotlin.jvm.internal.t.e(str3, "TAG");
        Y3.a.C0062a.d(aVarC6, str3, "A refreshToken call was made but we are missing the current refresh token", null, 4, null);
        b4.n.a.a(I(), trackerEventKeyC, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", "missing(refreshToken)", false, 32, null);
        K(this, new OneIDError(OneIDError.GUEST_MISSING, null, null, 6, null), null, null, null, null, 30, null);
        b4.k kVarH2 = I().h(trackerEventKeyC);
        c0.a.a(this, null, kVarH2 != null ? kVarH2.c() : null, 1, null);
    }

    public final void Q(q6.k guestJsonElement, q6.k tokenJsonElement) {
        q6.m mVarH;
        q6.k kVarY;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Saving guest or token to storage", null, 4, null);
        q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
        Guest guest = z().get();
        q6.k rawGuest$OneID_release = guest != null ? guest.getRawGuest$OneID_release() : null;
        if (guestJsonElement == null) {
            guestJsonElement = rawGuest$OneID_release;
        }
        if (tokenJsonElement == null) {
            tokenJsonElement = (rawGuest$OneID_release == null || (mVarH = rawGuest$OneID_release.h()) == null || (kVarY = mVarH.y("token")) == null) ? null : kVarY.h();
        }
        if (guestJsonElement == null || tokenJsonElement == null) {
            Y3.a aVarC2 = C();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.e(aVarC2, str, "Attempt to save a null guest or token.  Both are required.", null, 4, null);
            return;
        }
        guestJsonElement.h().t("token", tokenJsonElement);
        V();
        String strS = eVarB.s(guestJsonElement);
        G().a(w().get().getClientId() + ".guest", strS);
    }

    @Override // com.disney.id.android.c0
    public void a() {
        String swid;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Loading guest from storage", null, 4, null);
        Guest guestA = A();
        z().a(guestA);
        if (guestA != null) {
            if (g()) {
                x().c(this.tokenConnectivityListener);
                L(guestA, "source(loadGuestFromStorage)");
            }
            Token token$OneID_release = guestA.getToken$OneID_release();
            if (token$OneID_release == null || (swid = token$OneID_release.getSwid()) == null) {
                return;
            }
            H().b(swid);
            Y3.a aVarC2 = C();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarC2, str, "Guest loaded // " + swid, null, 4, null);
        }
    }

    @Override // com.disney.id.android.c0
    public void b() {
        c0.b bVarE = E();
        if (bVarE != null) {
            bVarE.b();
        }
    }

    @Override // com.disney.id.android.c0
    public void c(c0.c callback, OptionalConfigs optionalConfigs, String conversationId) {
        kotlin.jvm.internal.t.f(callback, "callback");
        TrackerEventKey trackerEventKeyC = b4.n.a.c(I(), conversationId, b4.c.f13411E0, H().get(), null, optionalConfigs, 8, null);
        y().getGuest(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), H().get()).a(new TypeToken<BaseGCResponse<q6.k>>() { // from class: com.disney.id.android.OneIDSession$refreshGuest$typeToken$1
        }, new c(trackerEventKeyC, callback));
    }

    @Override // com.disney.id.android.c0
    public void d(c0.b bVar) {
        this.weakOwner = bVar != null ? new WeakReference<>(bVar) : null;
    }

    @Override // com.disney.id.android.c0
    public boolean e() {
        Token token$OneID_release;
        Long refreshExp;
        Guest guestA = A();
        if (guestA == null || (token$OneID_release = guestA.getToken$OneID_release()) == null || (refreshExp = token$OneID_release.getRefreshExp()) == null) {
            return true;
        }
        return new Date(refreshExp.longValue()).before(new Date());
    }

    @Override // com.disney.id.android.c0
    public void f(OptionalConfigs optionalConfigs, String conversationId) {
        c0.b bVarE;
        Token token$OneID_release;
        Guest guest = z().get();
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Ending session // " + ((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getSwid()), null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        x().e(this.tokenConnectivityListener);
        if (g()) {
            P(optionalConfigs, conversationId);
        }
        v(conversationId, optionalConfigs);
        if (guest == null || (bVarE = E()) == null) {
            return;
        }
        bVarE.b();
    }

    @Override // com.disney.id.android.c0
    public boolean g() {
        Token token$OneID_release;
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarC, str, "Retrieving the login status", null, 4, null);
        Guest guest = z().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
            String refreshToken = token$OneID_release.getRefreshToken();
            boolean z4 = refreshToken != null ? !Ua.s.i0(refreshToken) : false;
            boolean z5 = S(token$OneID_release.getRefreshExp()) > 0;
            if (z4 && z5) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.id.android.c0
    public void h(long delayUntilRefresh, String conversationId, String sourceEventInfo) {
        long j5 = delayUntilRefresh * 1000;
        if (!this.refreshingToken.get()) {
            R(this, delayUntilRefresh, j5, conversationId, sourceEventInfo);
            return;
        }
        Y3.a aVarC = C();
        String str = f16255w;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.d(aVarC, str, "Token refresh happening already, consolidating requests", null, 4, null);
    }

    public final InterfaceC1121f w() {
        InterfaceC1121f interfaceC1121f = this.configHandler;
        if (interfaceC1121f != null) {
            return interfaceC1121f;
        }
        kotlin.jvm.internal.t.w("configHandler");
        return null;
    }

    public final InterfaceC1123h x() {
        InterfaceC1123h interfaceC1123h = this.connectivity;
        if (interfaceC1123h != null) {
            return interfaceC1123h;
        }
        kotlin.jvm.internal.t.w("connectivity");
        return null;
    }

    public final GCService y() {
        GCService gCService = this.gcService;
        if (gCService != null) {
            return gCService;
        }
        kotlin.jvm.internal.t.w("gcService");
        return null;
    }

    public final InterfaceC1126k z() {
        InterfaceC1126k interfaceC1126k = this.guestHandler;
        if (interfaceC1126k != null) {
            return interfaceC1126k;
        }
        kotlin.jvm.internal.t.w("guestHandler");
        return null;
    }
}
