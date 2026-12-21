package com.disney.id.android;

import U3.C1869d;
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
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\t*\u0002Ó\u0001\b\u0000\u0018\u0000 I2\u00020\u0001:\u0002\b,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJW\u0010&\u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010$H\u0000¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0006J+\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b0\u00101J#\u00104\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u000206H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020<*\u00020<2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b>\u0010?J#\u0010@\u001a\u00020\u00072\u0006\u00109\u001a\u0002062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010\u0013J\u001f\u0010G\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bI\u0010JJ'\u0010K\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bK\u0010+J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0003J+\u0010P\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010N\u001a\u00020M2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bP\u0010QJ/\u0010T\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010S\u001a\u0006\u0012\u0002\b\u00030R2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010X\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YR\"\u0010`\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\b\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010g\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010n\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010}\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0005\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0084\u0001\u001a\u00020~8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b*\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u008b\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b-\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R)\u0010\u0092\u0001\u001a\u00030\u008c\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\u000e\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u009a\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010ª\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010²\u0001\u001a\u00030«\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010º\u0001\u001a\u00030³\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R'\u0010Å\u0001\u001a\u00030¿\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bÀ\u0001\u0010Á\u0001\u0012\u0005\bÄ\u0001\u0010\u0003\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010Ç\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÆ\u0001\u0010&R\u001b\u0010Ê\u0001\u001a\u00070È\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010É\u0001R\u0019\u0010Í\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010Ì\u0001R\u0018\u0010Î\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u0096\u0001R\"\u0010Ò\u0001\u001a\f\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010Ñ\u0001R\u0017\u0010Õ\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010Ô\u0001R/\u0010Ú\u0001\u001a\u0005\u0018\u00010Ð\u00012\n\u0010Ö\u0001\u001a\u0005\u0018\u00010Ð\u00018V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0005\bp\u0010Ù\u0001¨\u0006Û\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSession;", "Lcom/disney/id/android/c0;", "<init>", "()V", "", "e", "()Z", "Lza/G;", "a", "", "delayUntilRefresh", "", "conversationId", "sourceEventInfo", "h", "(JLjava/lang/String;Ljava/lang/String;)V", "", "attemptCount", "M", "(I)J", "Lm6/k;", Guest.DATA, "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lm6/m;", "N", "(Lm6/k;Lcom/disney/id/android/tracker/TrackerEventKey;)Lm6/m;", "O", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/OneIDError;", "error", "Lorg/json/JSONObject;", "ppuData", "", "", "ppus", "Lkotlin/Function0;", "onCompletion", "J", "(Lcom/disney/id/android/OneIDError;Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;LKa/a;)V", "Lcom/disney/id/android/OptionalConfigs;", "optionalConfigs", "f", "(Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "b", "g", "Lcom/disney/id/android/c0$c;", "callback", "c", "(Lcom/disney/id/android/c0$c;Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "guestJsonElement", "tokenJsonElement", "Q", "(Lm6/k;Lm6/k;)V", "Lcom/disney/id/android/Guest;", "A", "()Lcom/disney/id/android/Guest;", "guest", "U", "(Lcom/disney/id/android/Guest;)V", "Lcom/disney/id/android/Token;", "exp", "T", "(Lcom/disney/id/android/Token;Ljava/lang/Long;)Lcom/disney/id/android/Token;", "L", "(Lcom/disney/id/android/Guest;Ljava/lang/String;)V", "timestamp", "S", "(Ljava/lang/Long;)J", "t", "tokenTTL", "u", "(IJ)J", "v", "(Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)V", "P", "V", "", "throwable", "loggerMessage", "q", "(Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/Throwable;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lretrofit2/Response;", "response", "s", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lretrofit2/Response;Ljava/lang/String;)Lcom/disney/id/android/OneIDError;", "Lcom/disney/id/android/services/GCResponseError;", "errorBody", "r", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/services/GCResponseError;)Lcom/disney/id/android/OneIDError;", "Landroid/content/Context;", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "appContext", "LX3/a;", "LX3/a;", "C", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/h;", "Lcom/disney/id/android/h;", "x", "()Lcom/disney/id/android/h;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/h;)V", "connectivity", "LW3/d;", "d", "LW3/d;", "G", "()LW3/d;", "setStorage$OneID_release", "(LW3/d;)V", "storage", "LW3/c;", "LW3/c;", "D", "()LW3/c;", "setOneIdStorage$OneID_release", "(LW3/c;)V", "oneIdStorage", "Lcom/disney/id/android/f;", "Lcom/disney/id/android/f;", "w", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "H", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/k;", "Lcom/disney/id/android/k;", "z", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "La4/n;", "i", "La4/n;", "I", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/services/GCService;", "j", "Lcom/disney/id/android/services/GCService;", "y", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "gcService", "Lcom/disney/id/android/Y;", "k", "Lcom/disney/id/android/Y;", "getScalpController$OneID_release", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lcom/disney/id/android/V;", "l", "Lcom/disney/id/android/V;", "getRecoveryContext$OneID_release", "()Lcom/disney/id/android/V;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/V;)V", "recoveryContext", "Lcom/disney/id/android/l;", "m", "Lcom/disney/id/android/l;", "B", "()Lcom/disney/id/android/l;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/l;)V", "headlessListenerHolder", "Landroid/os/HandlerThread;", "n", "Landroid/os/HandlerThread;", "refreshThread", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "F", "()Landroid/os/Handler;", "getRefreshHandler$OneID_release$annotations", "refreshHandler", "p", "guestStalenessTTLInMilliseconds", "Lcom/disney/id/android/OneIDSession$b;", "Lcom/disney/id/android/OneIDSession$b;", "refreshRunner", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshingToken", "tokenRefreshRetryAttempts", "Ljava/lang/ref/WeakReference;", "Lcom/disney/id/android/c0$b;", "Ljava/lang/ref/WeakReference;", "weakOwner", "com/disney/id/android/OneIDSession$f", "Lcom/disney/id/android/OneIDSession$f;", "tokenConnectivityListener", "value", "E", "()Lcom/disney/id/android/c0$b;", "(Lcom/disney/id/android/c0$b;)V", "owner", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class OneIDSession implements c0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f25733w = OneIDSession.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Context appContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2539h connectivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.d storage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.c oneIdStorage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2537f configHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public GCService gcService;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y scalpController;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V recoveryContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2543l headlessListenerHolder;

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
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\t\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/OneIDSession$b;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "(Lcom/disney/id/android/OneIDSession;)V", "Lza/G;", "run", "()V", "", "a", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "conversationId", "b", "getSourceEventInfo", "sourceEventInfo", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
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
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$c", "LZ3/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "Lm6/k;", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements Z3.e<BaseGCResponse<p165m6.k>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c0.c f25760c;

        c(TrackerEventKey trackerEventKey, c0.c cVar) {
            this.f25759b = trackerEventKey;
            this.f25760c = cVar;
        }

        @Override // Z3.e
        public void a(Response<BaseGCResponse<p165m6.k>> response, Response<BaseGCResponse<p165m6.k>> unconvertedResponse) {
            GCResponseError error;
            C4448t.f(response, "response");
            C4448t.f(unconvertedResponse, "unconvertedResponse");
            BaseGCResponse<p165m6.k> baseGCResponseBody = response.body();
            if (baseGCResponseBody != null && (error = baseGCResponseBody.getError()) != null) {
                this.f25760c.b(OneIDSession.this.r(this.f25759b, error));
                return;
            }
            BaseGCResponse<p165m6.k> baseGCResponseBody2 = response.body();
            if ((baseGCResponseBody2 != null ? baseGCResponseBody2.getData() : null) == null) {
                a4.n.a.a(OneIDSession.this.I(), this.f25759b, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", null, false, 48, null);
                X3.a aVarC = OneIDSession.this.C();
                String TAG = OneIDSession.f25733w;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.d(aVarC, TAG, "Guest returned from GC caused an unexpected error", null, 4, null);
                this.f25760c.b(new OneIDError(OneIDError.UNKNOWN, "Guest returned from GC caused an unexpected error", new Exception(response.toString())));
                return;
            }
            X3.a aVarC2 = OneIDSession.this.C();
            String TAG2 = OneIDSession.f25733w;
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.a(aVarC2, TAG2, "Guest successfully returned from GC", null, 4, null);
            a4.n.a.a(OneIDSession.this.I(), this.f25759b, false, null, null, null, false, 62, null);
            OneIDSession oneIDSession = OneIDSession.this;
            BaseGCResponse<p165m6.k> baseGCResponseBody3 = response.body();
            oneIDSession.Q(baseGCResponseBody3 != null ? baseGCResponseBody3.getData() : null, OneIDSession.this.z().getTransientToken());
            OneIDSession.this.a();
            this.f25760c.a();
        }

        @Override // Z3.e
        public void b(Response<?> response) {
            C4448t.f(response, "response");
            this.f25760c.b(OneIDSession.this.s(this.f25759b, response, "Failed getting guest from GC"));
        }

        @Override // Z3.e
        public void onError(Throwable throwable) {
            C4448t.f(throwable, "throwable");
            this.f25760c.b(OneIDSession.this.q(this.f25759b, throwable, "Error getting guest from GC"));
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$d", "LZ3/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "Lm6/k;", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class d implements Z3.e<BaseGCResponse<p165m6.k>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f25764d;

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends AbstractC4450v implements Ka.a<p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OneIDSession f25765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25766b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f25767c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OneIDSession oneIDSession, String str, String str2) {
                super(0);
                this.f25765a = oneIDSession;
                this.f25766b = str;
                this.f25767c = str2;
            }

            public final void a() {
                OneIDSession oneIDSession = this.f25765a;
                oneIDSession.tokenRefreshRetryAttempts++;
                oneIDSession.h(oneIDSession.M(oneIDSession.tokenRefreshRetryAttempts), this.f25766b, this.f25767c);
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ p337za.G invoke() {
                a();
                return p337za.G.f62060a;
            }
        }

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class b extends AbstractC4450v implements Ka.a<p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OneIDSession f25768a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25769b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f25770c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(OneIDSession oneIDSession, String str, String str2) {
                super(0);
                this.f25768a = oneIDSession;
                this.f25769b = str;
                this.f25770c = str2;
            }

            public final void a() {
                OneIDSession oneIDSession = this.f25768a;
                oneIDSession.tokenRefreshRetryAttempts++;
                oneIDSession.h(oneIDSession.M(oneIDSession.tokenRefreshRetryAttempts), this.f25769b, this.f25770c);
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ p337za.G invoke() {
                a();
                return p337za.G.f62060a;
            }
        }

        /* JADX INFO: compiled from: OneIDSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class c extends AbstractC4450v implements Ka.a<p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f25771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ OneIDSession f25772b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(boolean z10, OneIDSession oneIDSession) {
                super(0);
                this.f25771a = z10;
                this.f25772b = oneIDSession;
            }

            public final void a() {
                if (this.f25771a) {
                    return;
                }
                this.f25772b.a();
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ p337za.G invoke() {
                a();
                return p337za.G.f62060a;
            }
        }

        d(String str, TrackerEventKey trackerEventKey, boolean z10) {
            this.f25762b = str;
            this.f25763c = trackerEventKey;
            this.f25764d = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v11, types: [T, org.json.JSONObject] */
        @Override // Z3.e
        public void a(Response<BaseGCResponse<p165m6.k>> response, Response<BaseGCResponse<p165m6.k>> unconvertedResponse) throws JSONException {
            p165m6.k data;
            String str;
            C4448t.f(response, "response");
            C4448t.f(unconvertedResponse, "unconvertedResponse");
            X3.a aVarC = OneIDSession.this.C();
            String TAG = OneIDSession.f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarC, TAG, "refreshToken // onResponseSuccess", null, 4, null);
            if (this.f25762b == null) {
                OneIDSession.this.B().a();
            }
            BaseGCResponse<p165m6.k> baseGCResponseBody = response.body();
            GCResponseError error = baseGCResponseBody != null ? baseGCResponseBody.getError() : null;
            p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
            if (error != null) {
                OneIDSession oneIDSession = OneIDSession.this;
                TrackerEventKey trackerEventKey = this.f25763c;
                X3.a aVarC2 = oneIDSession.C();
                String TAG2 = OneIDSession.f25733w;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarC2, TAG2, "refreshToken // have error body // " + error, null, 4, null);
                String keyErrorCode = error.getKeyErrorCode();
                String keyCategory = error.getKeyCategory();
                if (Ua.s.A(keyCategory, "GUEST_BLOCKED", false, 2, null) || C4448t.a(keyErrorCode, "AUTHORIZATION_INVALID_REFRESH_TOKEN")) {
                    p005a4.k kVarH = oneIDSession.I().h(trackerEventKey);
                    String strC = kVarH != null ? kVarH.c() : null;
                    p005a4.n nVarI = oneIDSession.I();
                    p005a4.k kVarH2 = nVarI.h(trackerEventKey);
                    if (kVarH2 != null) {
                        p005a4.k.b(kVarH2, keyErrorCode, keyCategory, null, 4, null);
                        str = keyCategory;
                    } else {
                        str = keyCategory;
                    }
                    a4.n.a.a(nVarI, trackerEventKey, false, null, null, null, false, 62, null);
                    c0.a.a(oneIDSession, null, strC, 1, null);
                    OneIDSession.K(oneIDSession, new OneIDError(keyErrorCode, str, new Exception(error.toString())), null, null, null, null, 30, null);
                    return;
                }
                if (C4448t.a(keyCategory, "ADVISORY") || C4448t.a(keyCategory, "ACTIONABLE_INPUT") || C4448t.a(keyCategory, "PPU_ACTIONABLE_INPUT")) {
                    p221qb.u uVarHeaders = unconvertedResponse.headers();
                    JSONObject jSONObject = new JSONObject();
                    int size = uVarHeaders.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        jSONObject.put(uVarHeaders.d(i10), uVarHeaders.i(i10));
                    }
                    ?? jSONObject2 = new JSONObject();
                    p165m6.e eVarB = p019b4.b.Companion.b(p019b4.b.INSTANCE, false, false, 3, null);
                    jSONObject2.put("headers", jSONObject);
                    jSONObject2.put("status", unconvertedResponse.code());
                    jSONObject2.put("response", new JSONObject(eVarB.r(response.body())));
                    n10.f47257a = jSONObject2;
                }
            }
            BaseGCResponse<p165m6.k> baseGCResponseBody2 = response.body();
            if (baseGCResponseBody2 == null || (data = baseGCResponseBody2.getData()) == null) {
                OneIDSession oneIDSession2 = OneIDSession.this;
                TrackerEventKey trackerEventKey2 = this.f25763c;
                X3.a aVarC3 = oneIDSession2.C();
                String TAG3 = OneIDSession.f25733w;
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.e(aVarC3, TAG3, "Lack of data in response, code should have exited before now.", null, 4, null);
                a4.n.a.a(oneIDSession2.I(), trackerEventKey2, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(data)", false, 32, null);
                return;
            }
            OneIDSession oneIDSession3 = OneIDSession.this;
            TrackerEventKey trackerEventKey3 = this.f25763c;
            boolean z10 = this.f25764d;
            String str2 = this.f25762b;
            p165m6.m mVarN = oneIDSession3.N(data, trackerEventKey3);
            if (mVarN == null) {
                X3.a aVarC4 = oneIDSession3.C();
                String TAG4 = OneIDSession.f25733w;
                C4448t.e(TAG4, "TAG");
                X3.a.C0149a.e(aVarC4, TAG4, "refreshToken // token is missing // " + response.body(), null, 4, null);
                a4.n.a.a(oneIDSession3.I(), trackerEventKey3, false, "INVALID_RESPONSE", "SERVICE_INTERACTION_ERROR", "missing(token)", false, 32, null);
                OneIDSession.K(oneIDSession3, new OneIDError(OneIDError.MISSING_VALUE, "missing(token)", null, 4, null), null, null, null, null, 30, null);
                p337za.G g10 = p337za.G.f62060a;
                return;
            }
            a4.n.a.a(oneIDSession3.I(), trackerEventKey3, false, null, null, null, false, 62, null);
            X3.a aVarC5 = oneIDSession3.C();
            String TAG5 = OneIDSession.f25733w;
            C4448t.e(TAG5, "TAG");
            X3.a.C0149a.a(aVarC5, TAG5, "refreshToken // have token // " + mVarN, null, 4, null);
            if (z10) {
                oneIDSession3.z().a(mVarN);
            } else {
                oneIDSession3.Q(null, mVarN);
            }
            OneIDSession.K(oneIDSession3, null, (JSONObject) n10.f47257a, str2, null, new c(z10, oneIDSession3), 9, null);
            p337za.G g11 = p337za.G.f62060a;
        }

        @Override // Z3.e
        public void b(Response<?> response) {
            C4448t.f(response, "response");
            OneIDError oneIDErrorS = OneIDSession.this.s(this.f25763c, response, "refreshToken // onResponseFailure");
            String message = oneIDErrorS.getMessage();
            if (message == null) {
                message = "no message";
            }
            OneIDSession oneIDSession = OneIDSession.this;
            OneIDSession.K(oneIDSession, oneIDErrorS, null, null, null, new b(oneIDSession, this.f25762b, "source(refreshTokenResponseFailure),sourceError(" + message + ")"), 14, null);
        }

        @Override // Z3.e
        public void onError(Throwable throwable) {
            C4448t.f(throwable, "throwable");
            OneIDError oneIDErrorQ = OneIDSession.this.q(this.f25763c, throwable, "refreshToken // onError");
            String message = oneIDErrorQ.getMessage();
            if (message == null) {
                message = "no message";
            }
            OneIDSession oneIDSession = OneIDSession.this;
            OneIDSession.K(oneIDSession, oneIDErrorQ, null, null, null, new a(oneIDSession, this.f25762b, "source(refreshTokenError),sourceError(" + message + ")"), 14, null);
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/id/android/OneIDSession$e", "LZ3/e;", "Lcom/disney/id/android/services/BaseGCResponse;", "", "Lretrofit2/Response;", "response", "unconvertedResponse", "Lza/G;", "a", "(Lretrofit2/Response;Lretrofit2/Response;)V", "b", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class e implements Z3.e<BaseGCResponse<String>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f25774b;

        e(TrackerEventKey trackerEventKey) {
            this.f25774b = trackerEventKey;
        }

        @Override // Z3.e
        public void a(Response<BaseGCResponse<String>> response, Response<BaseGCResponse<String>> unconvertedResponse) {
            C4448t.f(response, "response");
            C4448t.f(unconvertedResponse, "unconvertedResponse");
            X3.a aVarC = OneIDSession.this.C();
            String TAG = OneIDSession.f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.c(aVarC, TAG, "GuestController service: logout success", null, 4, null);
            a4.n.a.a(OneIDSession.this.I(), this.f25774b, false, null, null, null, false, 62, null);
        }

        @Override // Z3.e
        public void b(Response<?> response) {
            C4448t.f(response, "response");
            X3.a aVarC = OneIDSession.this.C();
            String TAG = OneIDSession.f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarC, TAG, "Failed to logout at server", null, 4, null);
            a4.n.a.a(OneIDSession.this.I(), this.f25774b, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
        }

        @Override // Z3.e
        public void onError(Throwable throwable) {
            C4448t.f(throwable, "throwable");
            OneIDSession.this.q(this.f25774b, throwable, "Unable to logout at server");
        }
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/id/android/OneIDSession$f", "Lcom/disney/id/android/h$a;", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class f implements InterfaceC2539h.a {
        f() {
        }

        @Override // com.disney.id.android.InterfaceC2539h.a
        public void a() {
            X3.a aVarC = OneIDSession.this.C();
            String TAG = OneIDSession.f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarC, TAG, "Received onConnect", null, 4, null);
            Guest guest = OneIDSession.this.z().get();
            if (guest != null) {
                OneIDSession.this.L(guest, "source(onConnected)");
            }
        }

        @Override // com.disney.id.android.InterfaceC2539h.a
        public void b() {
            X3.a aVarC = OneIDSession.this.C();
            String TAG = OneIDSession.f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarC, TAG, "Received onDisconnect", null, 4, null);
            OneIDSession.this.getRefreshHandler().removeCallbacks(OneIDSession.this.refreshRunner);
        }
    }

    public OneIDSession() {
        C1869d.a().l(this);
        HandlerThread handlerThread = new HandlerThread("OneID Token Refresh");
        this.refreshThread = handlerThread;
        handlerThread.start();
        this.refreshHandler = new Handler(handlerThread.getLooper());
        this.refreshRunner = new b();
        this.tokenConnectivityListener = new f();
    }

    private final Guest A() {
        p165m6.k kVar;
        String str = G().get(w().get().getClientId() + ".guest");
        Guest guest = null;
        if (str != null) {
            p165m6.e eVarB = p019b4.b.Companion.b(p019b4.b.INSTANCE, false, false, 3, null);
            try {
                kVar = (p165m6.k) eVarB.i(str, p165m6.k.class);
            } catch (Exception e10) {
                X3.a aVarC = C();
                String TAG = f25733w;
                C4448t.e(TAG, "TAG");
                aVarC.c(TAG, "Invalid guest or token object found in storage", e10);
                kVar = null;
            }
            try {
                guest = (Guest) eVarB.i(str, Guest.class);
            } catch (Exception e11) {
                X3.a aVarC2 = C();
                String TAG2 = f25733w;
                C4448t.e(TAG2, "TAG");
                aVarC2.c(TAG2, "Invalid guest object found in storage.  Guest not loaded", e11);
            }
            if (guest != null) {
                U(guest);
                guest.setRawGuest$OneID_release(kVar);
            }
        }
        return guest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(OneIDSession oneIDSession, OneIDError oneIDError, JSONObject jSONObject, String str, List list, Ka.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            oneIDError = null;
        }
        if ((i10 & 2) != 0) {
            jSONObject = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            list = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        oneIDSession.J(oneIDError, jSONObject, str, list, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(Guest guest, String sourceEventInfo) {
        Token token$OneID_release;
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Initiating scheduled refresh sequence", null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        this.tokenRefreshRetryAttempts = 0;
        if (!x().b() || (token$OneID_release = guest.getToken$OneID_release()) == null) {
            return;
        }
        long jS = S(token$OneID_release.getAccessExp());
        long jB = jS < 480 ? 0L : Ma.a.b(jS * 0.9d);
        X3.a aVarC2 = C();
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC2, TAG, "Scheduling initial refresh of token in " + jB + " seconds", null, 4, null);
        h(jB, null, sourceEventInfo);
    }

    private final void P(OptionalConfigs optionalConfigs, String conversationId) {
        Token token$OneID_release;
        String refreshToken;
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Calling logout service", null, 4, null);
        TrackerEventKey trackerEventKeyC = a4.n.a.c(I(), conversationId, p005a4.c.f14628C0, H().get(), null, optionalConfigs, 8, null);
        if (!x().b()) {
            p005a4.n nVarI = I();
            p005a4.k kVarH = nVarI.h(trackerEventKeyC);
            if (kVarH != null) {
                p005a4.k.b(kVarH, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            a4.n.a.a(nVarI, trackerEventKeyC, false, null, null, null, false, 62, null);
            return;
        }
        Guest guest = z().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && (refreshToken = token$OneID_release.getRefreshToken()) != null) {
            HashMap map = new HashMap();
            map.put("tokens", new String[]{refreshToken});
            y().logout(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), H().get(), map).a(new TypeToken<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$typeToken$1
            }, new e(trackerEventKeyC));
        } else {
            X3.a aVarC2 = C();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.e(aVarC2, TAG, "remote logout can't find token.", null, 4, null);
            a4.n.a.a(I(), trackerEventKeyC, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(refreshToken)", false, 32, null);
        }
    }

    private static final void R(OneIDSession oneIDSession, long j10, long j11, String str, String str2) {
        X3.a aVarC = oneIDSession.C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Clearing refresh runner before reschedule", null, 4, null);
        oneIDSession.refreshHandler.removeCallbacks(oneIDSession.refreshRunner);
        if (j10 >= 0) {
            X3.a aVarC2 = oneIDSession.C();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarC2, TAG, "Posting refresh runner with " + j11 + "ms delay", null, 4, null);
            oneIDSession.refreshRunner.a(str);
            oneIDSession.refreshRunner.b(str2);
            oneIDSession.refreshHandler.postDelayed(oneIDSession.refreshRunner, j11);
        }
    }

    private final long S(Long timestamp) {
        return ((timestamp != null ? new Date(timestamp.longValue()) : new Date()).getTime() - new Date().getTime()) / 1000;
    }

    private final Token T(Token token, Long l10) {
        return Token.copy$default(token, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, l10, null, null, 229375, null);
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
        p165m6.e eVarB = p019b4.b.Companion.b(p019b4.b.INSTANCE, false, false, 3, null);
        GuestFreshnessTimestamp guestFreshnessTimestamp = new GuestFreshnessTimestamp(new Date().getTime());
        G().a(w().get().getClientId() + ".lastDateRetrieved", eVarB.r(guestFreshnessTimestamp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError q(TrackerEventKey trackerEventKey, Throwable throwable, String loggerMessage) {
        Object localizedMessage = throwable.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = throwable;
        }
        boolean zT = Ua.s.T(String.valueOf(localizedMessage), "timeout", false, 2, null);
        String str = OneIDError.TIMED_OUT;
        String str2 = zT ? OneIDError.TIMED_OUT : "SERVICE_INTERACTION_ERROR";
        Object localizedMessage2 = throwable.getLocalizedMessage();
        if (localizedMessage2 == null) {
            localizedMessage2 = throwable;
        }
        String str3 = (Ua.s.T(String.valueOf(localizedMessage2), "malformed JSON", false, 2, null) || (throwable instanceof JsonSyntaxException)) ? OneIDError.INVALID_JSON : "UNEXPECTED_RESPONSE";
        a4.n.a.a(I(), trackerEventKey, false, str3, str2, "throwable(" + throwable.getMessage() + ")", false, 32, null);
        if (loggerMessage != null) {
            X3.a aVarC = C();
            String TAG = f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarC, TAG, loggerMessage, null, 4, null);
        }
        Object localizedMessage3 = throwable.getLocalizedMessage();
        if (localizedMessage3 == null) {
            localizedMessage3 = throwable;
        }
        if (Ua.s.T(String.valueOf(localizedMessage3), "malformed JSON", false, 2, null) || (throwable instanceof JsonSyntaxException)) {
            str = OneIDError.INVALID_JSON;
        } else {
            Object localizedMessage4 = throwable.getLocalizedMessage();
            if (localizedMessage4 == null) {
                localizedMessage4 = throwable;
            }
            if (!Ua.s.T(String.valueOf(localizedMessage4), "timeout", false, 2, null)) {
                str = OneIDError.UNKNOWN;
            }
        }
        return new OneIDError(str, throwable.getLocalizedMessage(), throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError r(TrackerEventKey trackerEventKey, GCResponseError errorBody) {
        String keyErrorCode = errorBody.getKeyErrorCode();
        a4.n.a.a(I(), trackerEventKey, false, keyErrorCode, errorBody.getKeyCategory(), null, false, 48, null);
        return new OneIDError(keyErrorCode, errorBody.getKeyErrorMessage(), new Exception(errorBody.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError s(TrackerEventKey trackerEventKey, Response<?> response, String loggerMessage) {
        a4.n.a.a(I(), trackerEventKey, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "httpstatus(" + response.code() + ")", false, 32, null);
        if (loggerMessage != null) {
            X3.a aVarC = C();
            String TAG = f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarC, TAG, loggerMessage, null, 4, null);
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
        long j10 = (long) (tokenTTL * (attemptCount == 0 ? 0.9d : 0.5d));
        return tokenTTL < 480 ? Math.max(j10, 30L) : Math.max(j10, 300L);
    }

    private final void v(String conversationId, OptionalConfigs optionalConfigs) {
        TrackerEventKey trackerEventKeyC = a4.n.a.c(I(), conversationId, p005a4.c.f14664m0, H().get(), null, optionalConfigs, 8, null);
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Clearing local storage", null, 4, null);
        boolean zG = g();
        z().b(null);
        Set<String> setKeySet = G().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Ua.s.N((String) obj, w().get().getClientId(), false, 2, null)) {
                arrayList.add(obj);
            }
        }
        a4.n.a.a(I(), trackerEventKeyC, false, null, null, "clearResult(" + arrayList + ")", false, 44, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            G().remove((String) it.next());
        }
        if (zG) {
            H().b();
        }
    }

    public final InterfaceC2543l B() {
        InterfaceC2543l interfaceC2543l = this.headlessListenerHolder;
        if (interfaceC2543l != null) {
            return interfaceC2543l;
        }
        C4448t.w("headlessListenerHolder");
        return null;
    }

    public final X3.a C() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final W3.c D() {
        W3.c cVar = this.oneIdStorage;
        if (cVar != null) {
            return cVar;
        }
        C4448t.w("oneIdStorage");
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

    public final W3.d G() {
        W3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("storage");
        return null;
    }

    public final Z H() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n I() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }

    public final void J(OneIDError error, JSONObject ppuData, String conversationId, List<Object> ppus, Ka.a<p337za.G> onCompletion) {
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Refreshing token complete", null, 4, null);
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
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Calculating refresh interval for attempt " + attemptCount, null, 4, null);
        if (!g()) {
            return -1L;
        }
        Guest guest = z().get();
        long jS = S((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessExp());
        return jS <= 0 ? t(attemptCount) : u(attemptCount, jS);
    }

    public final p165m6.m N(p165m6.k data, TrackerEventKey trackerEventKey) {
        p165m6.k kVarY;
        C4448t.f(data, "data");
        C4448t.f(trackerEventKey, "trackerEventKey");
        p165m6.m mVarH = null;
        try {
            p165m6.m mVarH2 = data.h();
            if (mVarH2 != null && (kVarY = mVarH2.y("token")) != null) {
                mVarH = kVarY.h();
            }
        } catch (Exception e10) {
            X3.a aVarC = C();
            String TAG = f25733w;
            C4448t.e(TAG, "TAG");
            aVarC.c(TAG, "Invalid token json", e10);
            p005a4.k kVarH = I().h(trackerEventKey);
            if (kVarH != null) {
                kVarH.a(OneIDError.INVALID_JSON, OneIDError.UNKNOWN, "exception(" + e10.getMessage() + ")");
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
            X3.a aVarC = C();
            String TAG = f25733w;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.e(aVarC, TAG, "Attempting to refresh token while already refreshing", null, 4, null);
            return;
        }
        X3.a aVarC2 = C();
        String TAG2 = f25733w;
        C4448t.e(TAG2, "TAG");
        X3.a.C0149a.a(aVarC2, TAG2, "Attempting to refresh token", null, 4, null);
        if (Thread.currentThread().getId() != this.refreshThread.getId()) {
            X3.a aVarC3 = C();
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.d(aVarC3, TAG2, "Refresh token should only occur via the refresh handler thread", null, 4, null);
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
            String str2 = "externaltoken(" + com.disney.id.android.extensions.b.c(externalRefreshToken, 0, false, 3, null) + ")";
            if (str == null) {
                str = str2;
            }
        }
        TrackerEventKey trackerEventKeyC = a4.n.a.c(I(), conversationId, p005a4.c.f14634F0, H().get(), str, null, 16, null);
        if (!x().b()) {
            X3.a aVarC4 = C();
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.a(aVarC4, TAG2, "No connection.  Not attempting token refresh.", null, 4, null);
            p005a4.n nVarI = I();
            p005a4.k kVarH = nVarI.h(trackerEventKeyC);
            if (kVarH != null) {
                p005a4.k.b(kVarH, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, 4, null);
            }
            a4.n.a.a(nVarI, trackerEventKeyC, false, null, null, null, false, 62, null);
            K(this, new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null), null, null, null, null, 30, null);
            return;
        }
        boolean z10 = externalRefreshToken != null;
        if (externalRefreshToken == null) {
            Guest guest = z().get();
            externalRefreshToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getRefreshToken();
        }
        if (externalRefreshToken != null) {
            X3.a aVarC5 = C();
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.a(aVarC5, TAG2, "Enqueueing refresh call", null, 4, null);
            y().refreshAuth(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), D().getBoolean("JWTEnabled", false), p144kotlin.collections.M.e(p337za.w.a("refreshToken", externalRefreshToken))).a(new TypeToken<BaseGCResponse<p165m6.k>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$typeToken$1
            }, new d(conversationId, trackerEventKeyC, z10));
            return;
        }
        X3.a aVarC6 = C();
        C4448t.e(TAG2, "TAG");
        X3.a.C0149a.d(aVarC6, TAG2, "A refreshToken call was made but we are missing the current refresh token", null, 4, null);
        a4.n.a.a(I(), trackerEventKeyC, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", "missing(refreshToken)", false, 32, null);
        K(this, new OneIDError(OneIDError.GUEST_MISSING, null, null, 6, null), null, null, null, null, 30, null);
        p005a4.k kVarH2 = I().h(trackerEventKeyC);
        c0.a.a(this, null, kVarH2 != null ? kVarH2.c() : null, 1, null);
    }

    public final void Q(p165m6.k guestJsonElement, p165m6.k tokenJsonElement) {
        p165m6.m mVarH;
        p165m6.k kVarY;
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Saving guest or token to storage", null, 4, null);
        p165m6.e eVarB = p019b4.b.Companion.b(p019b4.b.INSTANCE, false, false, 3, null);
        Guest guest = z().get();
        p165m6.k rawGuest$OneID_release = guest != null ? guest.getRawGuest$OneID_release() : null;
        if (guestJsonElement == null) {
            guestJsonElement = rawGuest$OneID_release;
        }
        if (tokenJsonElement == null) {
            tokenJsonElement = (rawGuest$OneID_release == null || (mVarH = rawGuest$OneID_release.h()) == null || (kVarY = mVarH.y("token")) == null) ? null : kVarY.h();
        }
        if (guestJsonElement == null || tokenJsonElement == null) {
            X3.a aVarC2 = C();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.e(aVarC2, TAG, "Attempt to save a null guest or token.  Both are required.", null, 4, null);
            return;
        }
        guestJsonElement.h().t("token", tokenJsonElement);
        V();
        String strT = eVarB.t(guestJsonElement);
        G().a(w().get().getClientId() + ".guest", strT);
    }

    @Override // com.disney.id.android.c0
    public void a() {
        String swid;
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Loading guest from storage", null, 4, null);
        Guest guestA = A();
        z().b(guestA);
        if (guestA != null) {
            if (g()) {
                x().c(this.tokenConnectivityListener);
                L(guestA, "source(loadGuestFromStorage)");
            }
            Token token$OneID_release = guestA.getToken$OneID_release();
            if (token$OneID_release == null || (swid = token$OneID_release.getSwid()) == null) {
                return;
            }
            H().c(swid);
            X3.a aVarC2 = C();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarC2, TAG, "Guest loaded // " + swid, null, 4, null);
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
        C4448t.f(callback, "callback");
        TrackerEventKey trackerEventKeyC = a4.n.a.c(I(), conversationId, p005a4.c.f14632E0, H().get(), null, optionalConfigs, 8, null);
        y().getGuest(trackerEventKeyC.getId(), trackerEventKeyC.getActionName(), H().get()).a(new TypeToken<BaseGCResponse<p165m6.k>>() { // from class: com.disney.id.android.OneIDSession$refreshGuest$typeToken$1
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
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Ending session // " + ((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getSwid()), null, 4, null);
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
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarC, TAG, "Retrieving the login status", null, 4, null);
        Guest guest = z().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
            String refreshToken = token$OneID_release.getRefreshToken();
            boolean z10 = refreshToken != null ? !Ua.s.i0(refreshToken) : false;
            boolean z11 = S(token$OneID_release.getRefreshExp()) > 0;
            if (z10 && z11) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.id.android.c0
    public void h(long delayUntilRefresh, String conversationId, String sourceEventInfo) {
        long j10 = delayUntilRefresh * 1000;
        if (!this.refreshingToken.get()) {
            R(this, delayUntilRefresh, j10, conversationId, sourceEventInfo);
            return;
        }
        X3.a aVarC = C();
        String TAG = f25733w;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.d(aVarC, TAG, "Token refresh happening already, consolidating requests", null, 4, null);
    }

    public final InterfaceC2537f w() {
        InterfaceC2537f interfaceC2537f = this.configHandler;
        if (interfaceC2537f != null) {
            return interfaceC2537f;
        }
        C4448t.w("configHandler");
        return null;
    }

    public final InterfaceC2539h x() {
        InterfaceC2539h interfaceC2539h = this.connectivity;
        if (interfaceC2539h != null) {
            return interfaceC2539h;
        }
        C4448t.w("connectivity");
        return null;
    }

    public final GCService y() {
        GCService gCService = this.gcService;
        if (gCService != null) {
            return gCService;
        }
        C4448t.w("gcService");
        return null;
    }

    public final InterfaceC2542k z() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }
}
