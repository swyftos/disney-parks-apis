package com.disney.id.android;

import U3.C1869d;
import U3.InterfaceC1868c;
import Xa.C2042c0;
import Xa.C2057k;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.webkit.WebView;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.TrackerEventKey;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ^2\u00020\u0001:\u0006T\\dlt|B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJa\u0010\u001b\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010$\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J;\u0010-\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020#H\u0000¢\u0006\u0004\b2\u00103J7\u00107\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00106\u001a\u00020#H\u0000¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00106\u001a\u00020#H\u0000¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020#¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010>\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b?\u0010@J\u001b\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u000f\u0010AJ3\u0010D\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020B0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010C\u001a\u00020#H\u0007¢\u0006\u0004\bD\u0010EJ1\u0010G\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020F0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bG\u0010HJ=\u0010J\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bJ\u0010.R\"\u0010R\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020s8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010\u0082\u0001\u001a\u00020{8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u008a\u0001\u001a\u00030\u0083\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R)\u0010©\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\f\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010±\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R)\u0010¸\u0001\u001a\u00030²\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b:\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010À\u0001\u001a\u00030¹\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R*\u0010È\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R1\u0010Ð\u0001\u001a\u00030É\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b¥\u0001\u0010Ê\u0001\u0012\u0005\bÏ\u0001\u00100\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R)\u0010×\u0001\u001a\u00030Ñ\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\bN\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010Ú\u0001\u001a\u00070Ø\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010Ù\u0001R8\u0010á\u0001\u001a\u0005\u0018\u00010Û\u00012\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u00018G@FX\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ý\u0001\u001a\u0006\bÂ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010æ\u0001\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÄ\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0005\bå\u0001\u0010AR\u001c\u0010é\u0001\u001a\u00070ç\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010è\u0001¨\u0006ê\u0001"}, d2 = {"Lcom/disney/id/android/p;", "", "LU3/c;", "oneidComponent", "<init>", "(LU3/c;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lkotlin/Function1;", "Landroid/content/Context;", "Lza/G;", "block", "l", "(Lcom/disney/id/android/tracker/TrackerEventKey;LKa/l;)V", "Lcom/disney/id/android/v;", "T", "context", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lcom/disney/id/android/OptionalConfigs;", "mergedOptionalConfigs", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "Lorg/json/JSONObject;", "params", "O", "(Landroid/content/Context;Lcom/disney/id/android/lightbox/k$b;Lcom/disney/id/android/OptionalConfigs;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;Lorg/json/JSONObject;)V", "Lcom/disney/id/android/Guest;", "guest", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "", "emailVerificationErrorCode", "", "J", "(Lcom/disney/id/android/Guest;Lcom/disney/id/android/NewslettersResult;Ljava/lang/String;Lcom/disney/id/android/c;)Z", "refreshToken", "W", "(Ljava/lang/String;)V", "activityContext", "guestEmail", "Lcom/disney/id/android/GuestCallbackData;", "optionalConfigs", "K", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;)V", "V", "()V", "delay", "a0", "(Z)V", "Ljava/lang/ref/WeakReference;", "weakRef", "disableThrottling", "X", "(Ljava/lang/ref/WeakReference;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Ljava/lang/Object;", "Lcom/disney/id/android/OneIDError;", "n", "(Lcom/disney/id/android/tracker/TrackerEventKey;Z)Lcom/disney/id/android/OneIDError;", "I", "()Z", "conversationId", "Q", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "(Lcom/disney/id/android/OptionalConfigs;)V", "Lcom/disney/id/android/TokenCallbackData;", "serverUpdate", "F", "(Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/UpdateProfileCallbackData;", "R", "(Landroid/content/Context;Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;)V", "loginValue", "M", "Lcom/disney/id/android/h;", "a", "Lcom/disney/id/android/h;", "r", "()Lcom/disney/id/android/h;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/h;)V", "connectivity", "Lcom/disney/id/android/f;", "b", "Lcom/disney/id/android/f;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "LX3/a;", "c", "LX3/a;", "w", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Z;", "d", "Lcom/disney/id/android/Z;", "E", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/k;", "e", "Lcom/disney/id/android/k;", "s", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Lcom/disney/id/android/n;", "f", "Lcom/disney/id/android/n;", "x", "()Lcom/disney/id/android/n;", "setMigrationHandler$OneID_release", "(Lcom/disney/id/android/n;)V", "migrationHandler", "La4/n;", "g", "La4/n;", "H", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/c0;", "h", "Lcom/disney/id/android/c0;", "D", "()Lcom/disney/id/android/c0;", "setSession$OneID_release", "(Lcom/disney/id/android/c0;)V", "session", "Lcom/disney/id/android/Y;", "i", "Lcom/disney/id/android/Y;", "C", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lcom/disney/id/android/lightbox/k;", "j", "Lcom/disney/id/android/lightbox/k;", "y", "()Lcom/disney/id/android/lightbox/k;", "Z", "(Lcom/disney/id/android/lightbox/k;)V", "oneIDWebView", "Lcom/disney/id/android/lightbox/r;", "k", "Lcom/disney/id/android/lightbox/r;", "z", "()Lcom/disney/id/android/lightbox/r;", "setOneIDWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/r;)V", "oneIDWebViewFactory", "LS3/a;", "LS3/a;", "q", "()LS3/a;", "setBundler$OneID_release", "(LS3/a;)V", "bundler", "Lcom/disney/id/android/services/GCService;", "m", "Lcom/disney/id/android/services/GCService;", "getGcService$OneID_release", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "gcService", "LW3/d;", "LW3/d;", "getStorage$OneID_release", "()LW3/d;", "setStorage$OneID_release", "(LW3/d;)V", "storage", "LW3/c;", "o", "LW3/c;", "A", "()LW3/c;", "setOneIdStorage$OneID_release", "(LW3/c;)V", "oneIdStorage", "Lcom/disney/id/android/m;", "p", "Lcom/disney/id/android/m;", "u", "()Lcom/disney/id/android/m;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/m;)V", "initializationCallbackHolder", "Lcom/disney/id/android/l;", "Lcom/disney/id/android/l;", "t", "()Lcom/disney/id/android/l;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/l;)V", "getHeadlessListenerHolder$OneID_release$annotations", "headlessListenerHolder", "Lcom/disney/id/android/W;", "Lcom/disney/id/android/W;", "B", "()Lcom/disney/id/android/W;", "setScalpBundleDownloader$OneID_release", "(Lcom/disney/id/android/W;)V", "scalpBundleDownloader", "Lcom/disney/id/android/p$e;", "Lcom/disney/id/android/p$e;", "sessionOwner", "Lcom/disney/id/android/E;", "value", "Lcom/disney/id/android/E;", "()Lcom/disney/id/android/E;", "Y", "(Lcom/disney/id/android/E;)V", "delegate", "Lcom/disney/id/android/OptionalConfigs;", "v", "()Lcom/disney/id/android/OptionalConfigs;", "setInternalDefaultOptions$OneID_release", "internalDefaultOptions", "Lcom/disney/id/android/p$f;", "Lcom/disney/id/android/p$f;", "webViewOwner", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2552p {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Context f25967y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static C2552p f25968z;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2539h connectivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2537f configHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2550n migrationHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public c0 session;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y scalpController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private com.disney.id.android.lightbox.k oneIDWebView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public com.disney.id.android.lightbox.r oneIDWebViewFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public S3.a bundler;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public GCService gcService;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.d storage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.c oneIdStorage;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2549m initializationCallbackHolder;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2543l headlessListenerHolder;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W scalpBundleDownloader;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final e sessionOwner;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private E delegate;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private OptionalConfigs internalDefaultOptions;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final f webViewOwner;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f25966x = C2552p.class.getSimpleName();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final p337za.k<C2558w> f25964A = p337za.l.a(a.f25991a);

    /* JADX INFO: renamed from: com.disney.id.android.p$a */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/disney/id/android/w;", "a", "()Lcom/disney/id/android/w;"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class a extends AbstractC4450v implements Ka.a<C2558w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25991a = new a();

        a() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2558w invoke() {
            return new C2558w();
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001c\u0010\"\u001a\n !*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010#¨\u0006."}, d2 = {"Lcom/disney/id/android/p$b;", "", "<init>", "()V", "Lcom/disney/id/android/d;", "config", "", "country", "Lcom/disney/id/android/E;", "delegate", "Landroid/content/Context;", "context", "externalRefreshToken", "Lcom/disney/id/android/Q;", "stateCallback", "Lza/G;", "e", "(Lcom/disney/id/android/d;Ljava/lang/String;Lcom/disney/id/android/E;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Q;)V", "Lcom/disney/id/android/f;", "c", "()Lcom/disney/id/android/f;", "a", "()Landroid/content/Context;", "refreshToken", "d", "(Lcom/disney/id/android/d;Lcom/disney/id/android/E;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Q;)V", "Lcom/disney/id/android/p;", "g", "()Lcom/disney/id/android/p;", "configHandler$delegate", "Lza/k;", "b", "configHandler", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "UIVERSION_KEY", "UNID", "UNID_DEPRECATED_REASON", "UNID_DEPRECATED_VALUE", "UNID_REASON", "appContext", "Landroid/content/Context;", "instance", "Lcom/disney/id/android/p;", "version", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.disney.id.android.p$b$a */
        /* JADX INFO: compiled from: OneID.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$4$1", f = "OneID.kt", l = {419, 432}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f25992j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f25993k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f25994l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f25995m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f25996n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f25997o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f25998p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C2552p f25999q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f26000r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Context f26001s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ String f26002t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ E f26003u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ p144kotlin.jvm.internal.K f26004v;

            /* JADX INFO: renamed from: com.disney.id.android.p$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OneID.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/id/android/p$b$a$a", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/GuestCallbackData;", Guest.DATA, "Lza/G;", "d", "(Lcom/disney/id/android/GuestCallbackData;)V", "c", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
            public static final class C0282a implements InterfaceC2556u<GuestCallbackData> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C2552p f26005a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ TrackerEventKey f26006b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ E f26007c;

                C0282a(C2552p c2552p, TrackerEventKey trackerEventKey, E e10) {
                    this.f26005a = c2552p;
                    this.f26006b = trackerEventKey;
                    this.f26007c = e10;
                }

                @Override // com.disney.id.android.InterfaceC2556u
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void b(GuestCallbackData data) {
                    C4448t.f(data, "data");
                    InterfaceC2549m interfaceC2549mU = this.f26005a.u();
                    P p10 = P.Ready;
                    interfaceC2549mU.e(p10);
                    this.f26007c.a();
                    X3.a aVarW = this.f26005a.w();
                    String TAG = C2552p.f25966x;
                    C4448t.e(TAG, "TAG");
                    X3.a.C0149a.b(aVarW, TAG, "Launching lightbox failed : " + data.getError(), null, 4, null);
                    a4.n.a.a(this.f26005a.H(), this.f26006b, false, null, null, "oneidstate(" + p10 + ")", false, 44, null);
                    this.f26005a.u().f(null);
                }

                @Override // com.disney.id.android.InterfaceC2556u
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void a(GuestCallbackData data) {
                    Token token$OneID_release;
                    C4448t.f(data, "data");
                    InterfaceC2549m interfaceC2549mU = this.f26005a.u();
                    P p10 = P.Ready;
                    interfaceC2549mU.e(p10);
                    a4.n.a.a(this.f26005a.H(), this.f26006b, false, null, null, "oneidstate(" + p10 + ")", false, 44, null);
                    String refreshToken = null;
                    this.f26005a.u().f(null);
                    Guest guest = data.getGuest();
                    if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
                        refreshToken = token$OneID_release.getRefreshToken();
                    }
                    if (refreshToken != null) {
                        this.f26007c.c();
                    } else {
                        this.f26007c.a();
                        refreshToken = "refresh token not found";
                    }
                    X3.a aVarW = this.f26005a.w();
                    String TAG = C2552p.f25966x;
                    C4448t.e(TAG, "TAG");
                    X3.a.C0149a.c(aVarW, TAG, "Refresh token: " + refreshToken, null, 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2552p c2552p, TrackerEventKey trackerEventKey, Context context, String str, E e10, p144kotlin.jvm.internal.K k10, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f25999q = c2552p;
                this.f26000r = trackerEventKey;
                this.f26001s = context;
                this.f26002t = str;
                this.f26003u = e10;
                this.f26004v = k10;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f25999q, this.f26000r, this.f26001s, this.f26002t, this.f26003u, this.f26004v, eVar);
            }

            @Override // Ka.p
            public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
            /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
            /* JADX WARN: Code duplicated, block: B:30:0x0123  */
            /* JADX WARN: Instruction removed from duplicated block: B:29:0x00eb, please report this as an issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ConfigData configData;
                TrackerEventKey trackerEventKey;
                Context context;
                E e10;
                Object objC;
                C2552p c2552p;
                String str;
                TrackerEventKey trackerEventKey2;
                p144kotlin.jvm.internal.K k10;
                Object objA;
                Object objF = Da.b.f();
                int i10 = this.f25998p;
                try {
                    if (i10 == 0) {
                        p337za.s.b(obj);
                        TrackerEventKey trackerEventKeyC = a4.n.a.c(this.f25999q.H(), this.f26000r.getId(), p005a4.c.f14674r0, this.f25999q.E().get(), "from(expiredsession)", null, 16, null);
                        W wB = this.f25999q.B();
                        this.f25992j = trackerEventKeyC;
                        this.f25998p = 1;
                        objA = wB.a(trackerEventKeyC, this);
                        i10 = trackerEventKeyC;
                        if (objA == objF) {
                        }
                        return objF;
                    }
                    if (i10 == 1) {
                        TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.f25992j;
                        p337za.s.b(obj);
                        objA = obj;
                        i10 = trackerEventKey3;
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k10 = (p144kotlin.jvm.internal.K) this.f25997o;
                        TrackerEventKey trackerEventKey4 = (TrackerEventKey) this.f25996n;
                        E e11 = (E) this.f25995m;
                        str = (String) this.f25994l;
                        Context context2 = (Context) this.f25993k;
                        C2552p c2552p2 = (C2552p) this.f25992j;
                        p337za.s.b(obj);
                        e10 = e11;
                        context = context2;
                        c2552p = c2552p2;
                        trackerEventKey2 = trackerEventKey4;
                        objC = obj;
                    }
                    if (((Boolean) objC).booleanValue()) {
                        k10.f47254a = false;
                        X3.a aVarW = c2552p.w();
                        String TAG = C2552p.f25966x;
                        C4448t.e(TAG, "TAG");
                        X3.a.C0149a.b(aVarW, TAG, "Bundler refresh failed", null, 4, null);
                    } else if (c2552p.C().b()) {
                        Context context3 = context;
                        C0282a c0282a = new C0282a(c2552p, trackerEventKey2, e10);
                        Context applicationContext = context3.getApplicationContext();
                        C4448t.e(applicationContext, "context.applicationContext");
                        C2552p.L(c2552p, applicationContext, str, c0282a, null, 8, null);
                    } else {
                        InterfaceC2549m interfaceC2549mU = c2552p.u();
                        P p10 = P.Ready;
                        interfaceC2549mU.e(p10);
                        e10.a();
                        a4.n.a.a(c2552p.H(), trackerEventKey2, false, null, null, "oneidstate(" + p10 + ")", false, 44, null);
                        c2552p.u().f(null);
                    }
                    return p337za.G.f62060a;
                    configData = (ConfigData) objA;
                    trackerEventKey = i10;
                } catch (Throwable unused) {
                    X3.a aVarW2 = this.f25999q.w();
                    String TAG2 = C2552p.f25966x;
                    C4448t.e(TAG2, "TAG");
                    X3.a.C0149a.b(aVarW2, TAG2, "SCALP refresh failed", null, 4, null);
                    configData = null;
                    trackerEventKey = i10;
                }
                if (configData != null) {
                    C2552p c2552p3 = this.f25999q;
                    context = this.f26001s;
                    String str2 = this.f26002t;
                    e10 = this.f26003u;
                    TrackerEventKey trackerEventKey5 = this.f26000r;
                    p144kotlin.jvm.internal.K k11 = this.f26004v;
                    W wB2 = c2552p3.B();
                    this.f25992j = c2552p3;
                    this.f25993k = context;
                    this.f25994l = str2;
                    this.f25995m = e10;
                    this.f25996n = trackerEventKey5;
                    this.f25997o = k11;
                    this.f25998p = 2;
                    objC = wB2.c(trackerEventKey, configData, this);
                    if (objC != objF) {
                        c2552p = c2552p3;
                        str = str2;
                        trackerEventKey2 = trackerEventKey5;
                        k10 = k11;
                        if (((Boolean) objC).booleanValue()) {
                            k10.f47254a = false;
                            X3.a aVarW3 = c2552p.w();
                            String TAG3 = C2552p.f25966x;
                            C4448t.e(TAG3, "TAG");
                            X3.a.C0149a.b(aVarW3, TAG3, "Bundler refresh failed", null, 4, null);
                        } else if (c2552p.C().b()) {
                            Context context4 = context;
                            C0282a c0282a2 = new C0282a(c2552p, trackerEventKey2, e10);
                            Context applicationContext2 = context4.getApplicationContext();
                            C4448t.e(applicationContext2, "context.applicationContext");
                            C2552p.L(c2552p, applicationContext2, str, c0282a2, null, 8, null);
                        } else {
                            InterfaceC2549m interfaceC2549mU2 = c2552p.u();
                            P p11 = P.Ready;
                            interfaceC2549mU2.e(p11);
                            e10.a();
                            a4.n.a.a(c2552p.H(), trackerEventKey2, false, null, null, "oneidstate(" + p11 + ")", false, 44, null);
                            c2552p.u().f(null);
                        }
                    }
                    return objF;
                }
                return p337za.G.f62060a;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OneID.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$5", f = "OneID.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class C0283b extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f26008j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C2552p f26009k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f26010l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f26011m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ p144kotlin.jvm.internal.K f26012n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0283b(C2552p c2552p, TrackerEventKey trackerEventKey, TrackerEventKey trackerEventKey2, p144kotlin.jvm.internal.K k10, Ca.e<? super C0283b> eVar) {
                super(2, eVar);
                this.f26009k = c2552p;
                this.f26010l = trackerEventKey;
                this.f26011m = trackerEventKey2;
                this.f26012n = k10;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
                return new C0283b(this.f26009k, this.f26010l, this.f26011m, this.f26012n, eVar);
            }

            @Override // Ka.p
            public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
                return ((C0283b) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f26008j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p337za.s.b(obj);
                S3.a.C0118a.a(this.f26009k.q(), this.f26010l.getId(), this.f26009k.C().a(), this.f26009k.C().i(), null, 8, null);
                if (this.f26009k.q().c()) {
                    p005a4.k kVarH = this.f26009k.H().h(this.f26011m);
                    if (kVarH != null) {
                        p005a4.k.b(kVarH, null, null, "bundle(cached)", 3, null);
                    }
                    this.f26012n.f47254a = W.a.a(this.f26009k.B(), this.f26010l, false, false, 6, null);
                } else {
                    a4.n.a.a(this.f26009k.H(), this.f26010l, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "missing(bundle)", false, 32, null);
                    this.f26012n.f47254a = false;
                }
                this.f26009k.a0(this.f26012n.f47254a);
                return p337za.G.f62060a;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$b$c */
        /* JADX INFO: compiled from: OneID.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$6", f = "OneID.kt", l = {579, 593}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super p337za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f26013j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f26014k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C2552p f26015l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f26016m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ p144kotlin.jvm.internal.K f26017n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C2552p c2552p, TrackerEventKey trackerEventKey, p144kotlin.jvm.internal.K k10, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f26015l = c2552p;
                this.f26016m = trackerEventKey;
                this.f26017n = k10;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
                return new c(this.f26015l, this.f26016m, this.f26017n, eVar);
            }

            @Override // Ka.p
            public final Object invoke(Xa.L l10, Ca.e<? super p337za.G> eVar) {
                return ((c) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ConfigData configData;
                p144kotlin.jvm.internal.K k10;
                boolean zBooleanValue;
                p144kotlin.jvm.internal.K k11;
                Object objF = Da.b.f();
                int i10 = this.f26014k;
                try {
                    if (i10 == 0) {
                        p337za.s.b(obj);
                        W wB = this.f26015l.B();
                        TrackerEventKey trackerEventKey = this.f26016m;
                        this.f26014k = 1;
                        obj = wB.a(trackerEventKey, this);
                        if (obj == objF) {
                        }
                        return objF;
                    }
                    if (i10 == 1) {
                        p337za.s.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k11 = (p144kotlin.jvm.internal.K) this.f26013j;
                        p337za.s.b(obj);
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    k10 = k11;
                    k10.f47254a = zBooleanValue;
                    this.f26015l.a0(this.f26017n.f47254a);
                    return p337za.G.f62060a;
                    configData = (ConfigData) obj;
                } catch (Throwable th) {
                    X3.a aVarW = this.f26015l.w();
                    String TAG = C2552p.f25966x;
                    C4448t.e(TAG, "TAG");
                    aVarW.c(TAG, "SCALP refresh failed", th);
                    configData = null;
                }
                k10 = this.f26017n;
                if (configData != null) {
                    W wB2 = this.f26015l.B();
                    TrackerEventKey trackerEventKey2 = this.f26016m;
                    this.f26013j = k10;
                    this.f26014k = 2;
                    obj = wB2.c(trackerEventKey2, configData, this);
                    if (obj != objF) {
                        k11 = k10;
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        k10 = k11;
                    }
                    return objF;
                }
                zBooleanValue = false;
                k10.f47254a = zBooleanValue;
                this.f26015l.a0(this.f26017n.f47254a);
                return p337za.G.f62060a;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final InterfaceC2537f b() {
            return (InterfaceC2537f) C2552p.f25964A.getValue();
        }

        private final void e(C2535d config, String country, E delegate, Context context, String externalRefreshToken, Q stateCallback) throws NotInitialized, PackageManager.NameNotFoundException {
            Profile profile;
            Token token$OneID_release;
            C2552p.f25967y = context.getApplicationContext();
            b().a(config);
            if (config.e().compareTo(d.DEBUG) >= 0 && c.PROD != config.getEnvironment()) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            C1869d.b();
            C2552p.f25968z = new C2552p(C1869d.a());
            C2552p c2552p = C2552p.f25968z;
            if (c2552p != null) {
                TrackerEventKey trackerEventKeyB = a4.n.a.b(c2552p.H(), null, p005a4.c.f14647Y, c2552p.E().get(), null, null, 25, null);
                c2552p.w().f(config.e());
                com.disney.id.android.lightbox.k kVarC = com.disney.id.android.lightbox.r.c(c2552p.z(), null, 1, null);
                if (kVarC == null) {
                    X3.a aVarW = c2552p.w();
                    String TAG = C2552p.f25966x;
                    C4448t.e(TAG, "TAG");
                    X3.a.C0149a.b(aVarW, TAG, "Unable to get webView", null, 4, null);
                    kVarC = null;
                }
                c2552p.Z(kVarC);
                p005a4.n nVarH = c2552p.H();
                com.disney.id.android.lightbox.k oneIDWebView = c2552p.getOneIDWebView();
                nVarH.b(oneIDWebView != null ? oneIDWebView.getUserAgent() : null);
                c2552p.Y(delegate);
                c2552p.u().a(stateCallback);
                c2552p.u().e(P.Initializing);
                c2552p.u().f(trackerEventKeyB);
                c2552p.D().d(c2552p.sessionOwner);
                if (externalRefreshToken == null || externalRefreshToken.length() == 0) {
                    c2552p.D().a();
                    c2552p.V();
                } else {
                    c2552p.W(externalRefreshToken);
                }
                c2552p.C().k(country);
                String strA = W3.c.a.a(c2552p.A(), "uiVersion", null, 2, null);
                if (strA != null) {
                    c2552p.C().h(strA);
                }
                if (c2552p.C().getForceVersion() == null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    C4448t.e(applicationInfo, "context.packageManager.g…                        )");
                    Y yC = c2552p.C();
                    Bundle bundle = applicationInfo.metaData;
                    yC.h(bundle != null ? bundle.getString("forceUIVersion") : null);
                }
                String strE = c2552p.C().getForceVersion();
                if (strE != null) {
                    X3.a aVarW2 = c2552p.w();
                    String TAG2 = C2552p.f25966x;
                    C4448t.e(TAG2, "TAG");
                    X3.a.C0149a.b(aVarW2, TAG2, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
                    if (!C4448t.a(strE, "v2") && !C4448t.a(strE, "v4")) {
                        a4.n.a.a(c2552p.H(), trackerEventKeyB, false, OneIDError.INVALID_VALUE, null, "oneidstate(" + P.PermanentFailure + ")", false, 40, null);
                        c2552p.u().f(null);
                        throw new NotInitialized("forceUIVersion is an invalid value. Can only be \"v2\" or \"v4\"");
                    }
                }
                c2552p.H().e(c2552p.C().getForceVersion());
                com.disney.id.android.lightbox.k oneIDWebView2 = c2552p.getOneIDWebView();
                if (oneIDWebView2 != null) {
                    oneIDWebView2.setOwner(c2552p.webViewOwner);
                }
                X3.a aVarW3 = c2552p.w();
                String TAG3 = C2552p.f25966x;
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.c(aVarW3, TAG3, "OneID SDK version: 4.10.3 231032019", null, 4, null);
                p144kotlin.jvm.internal.K k10 = new p144kotlin.jvm.internal.K();
                Guest guest = c2552p.s().get();
                if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && token$OneID_release.getRefreshToken() != null && c2552p.D().e()) {
                    c2552p.u().b(P.Renewing);
                    Profile profile2 = guest.getProfile();
                    String email = profile2 != null ? profile2.getEmail() : null;
                    c0.a.a(c2552p.D(), null, null, 3, null);
                    k10.f47254a = true;
                    C2057k.d(Xa.M.a(C2042c0.c()), null, null, new a(c2552p, trackerEventKeyB, context, email, delegate, k10, null), 3, null);
                }
                p144kotlin.jvm.internal.K k11 = new p144kotlin.jvm.internal.K();
                k11.f47254a = true;
                String ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
                String strD = c2552p.C().d(ageBand, c2552p.C().getForceVersion());
                if (strD != null) {
                    TrackerEventKey trackerEventKeyC = a4.n.a.c(c2552p.H(), trackerEventKeyB.getId(), p005a4.c.f14672q0, c2552p.E().get(), null, null, 24, null);
                    c2552p.C().j(strD, ageBand);
                    C2057k.d(Xa.M.a(C2042c0.c()), null, null, new C0283b(c2552p, trackerEventKeyC, trackerEventKeyB, k11, null), 3, null);
                } else if (k10.f47254a) {
                    c2552p.a0(k11.f47254a);
                } else {
                    C2057k.d(Xa.M.a(C2042c0.c()), null, null, new c(c2552p, trackerEventKeyB, k11, null), 3, null);
                }
                X3.a aVarW4 = c2552p.w();
                String TAG4 = C2552p.f25966x;
                C4448t.e(TAG4, "TAG");
                X3.a.C0149a.c(aVarW4, TAG4, "OneID initialization COMPLETE, config/bundle retrieval may still be in progress, Guest login status is: " + (c2552p.D().g() ? "LOGGED-IN" : "NOT logged-in."), null, 4, null);
            }
        }

        public static /* synthetic */ void f(Companion companion, C2535d c2535d, E e10, Context context, String str, Q q10, int i10, Object obj) throws NotInitialized, PackageManager.NameNotFoundException {
            if ((i10 & 8) != 0) {
                str = null;
            }
            if ((i10 & 16) != 0) {
                q10 = null;
            }
            companion.d(c2535d, e10, context, str, q10);
        }

        public final Context a() throws NotInitialized {
            Context context = C2552p.f25967y;
            if (context != null) {
                return context;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Context");
        }

        public final InterfaceC2537f c() throws NotInitialized {
            if (b().b()) {
                return b();
            }
            throw new NotInitialized("OneID has not been initialized yet. No Config");
        }

        public final void d(C2535d config, E delegate, Context context, String refreshToken, Q stateCallback) throws NotInitialized, PackageManager.NameNotFoundException {
            C4448t.f(config, "config");
            C4448t.f(delegate, "delegate");
            C4448t.f(context, "context");
            e(config, null, delegate, context, refreshToken, stateCallback);
        }

        public final C2552p g() throws NotInitialized {
            C2552p c2552p = C2552p.f25968z;
            if (c2552p != null) {
                return c2552p;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Instance");
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$c */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/p$c;", "", "", "env", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum c {
        EDNA("EDNA"),
        QA("QA"),
        STG("STG"),
        VAL("VAL"),
        PROD("PROD");


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String env;

        c(String str) {
            this.env = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEnv() {
            return this.env;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$d */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/p$d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getValue", "()I", "b", "c", "d", "e", "f", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum d {
        ERROR(0),
        WARN(1),
        INFO(2),
        DEBUG(3),
        TRACE(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int value;

        d(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$e */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/p$e;", "Lcom/disney/id/android/c0$b;", "<init>", "(Lcom/disney/id/android/p;)V", "Lorg/json/JSONObject;", "ppuData", "", "conversationId", "Lza/G;", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "", "", "ppus", "a", "(Ljava/util/List;)V", "Lcom/disney/id/android/OneIDError;", "error", "d", "(Lcom/disney/id/android/OneIDError;)V", "b", "()V", "", "Lcom/disney/id/android/p$g;", "Ljava/util/List;", "e", "()Ljava/util/List;", "setCallbackList", "callbackList", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    private final class e implements c0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private List<g> callbackList;

        public e() {
            List<g> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            C4448t.e(listSynchronizedList, "synchronizedList(ArrayLi…<RefreshTokenCallback>())");
            this.callbackList = listSynchronizedList;
        }

        @Override // com.disney.id.android.c0.b
        public void a(List<Object> ppus) {
            C4448t.f(ppus, "ppus");
            C2552p.this.t().a();
        }

        @Override // com.disney.id.android.c0.b
        public void b() {
            E delegate = C2552p.this.getDelegate();
            if (delegate != null) {
                delegate.a();
            }
        }

        @Override // com.disney.id.android.c0.b
        public void c(JSONObject ppuData, String conversationId) {
            if (ppuData != null) {
                C2552p.this.Q(ppuData, conversationId);
            }
            List<g> list = this.callbackList;
            C2552p c2552p = C2552p.this;
            synchronized (list) {
                try {
                    if (this.callbackList.isEmpty()) {
                        E delegate = c2552p.getDelegate();
                        if (delegate != null) {
                            delegate.c();
                            p337za.G g10 = p337za.G.f62060a;
                        }
                    } else {
                        for (g gVar : this.callbackList) {
                            gVar.a();
                            this.callbackList.remove(gVar);
                        }
                        p337za.G g11 = p337za.G.f62060a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.disney.id.android.c0.b
        public void d(OneIDError error) {
            List<g> list = this.callbackList;
            C2552p c2552p = C2552p.this;
            synchronized (list) {
                try {
                    if (this.callbackList.isEmpty()) {
                        E delegate = c2552p.getDelegate();
                        if (delegate != null) {
                            delegate.b();
                            p337za.G g10 = p337za.G.f62060a;
                        }
                    } else {
                        for (g gVar : this.callbackList) {
                            gVar.b(error);
                            this.callbackList.remove(gVar);
                        }
                        p337za.G g11 = p337za.G.f62060a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final List<g> e() {
            return this.callbackList;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$f */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u0010\u0012\u0002\b\u0003\u0018\u00010\u0015R\u00060\u0000R\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/p$f;", "Lcom/disney/id/android/lightbox/k$d;", "<init>", "(Lcom/disney/id/android/p;)V", "Lcom/disney/id/android/v;", "T", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "Lza/G;", "a", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;)V", "b", "()V", "Lcom/disney/id/android/LightboxData;", "lightboxData", "c", "(Lcom/disney/id/android/LightboxData;)V", "Lcom/disney/id/android/p$f$a;", "Lcom/disney/id/android/p;", "Lcom/disney/id/android/p$f$a;", "pageLaunchData", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class f implements com.disney.id.android.lightbox.k.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private a<?> pageLaunchData;

        /* JADX INFO: renamed from: com.disney.id.android.p$f$a */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/p$f$a;", "Lcom/disney/id/android/v;", "T", "", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "<init>", "(Lcom/disney/id/android/p$f;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;)V", "a", "Lcom/disney/id/android/tracker/TrackerEventKey;", "c", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "b", "Lcom/disney/id/android/u;", "()Lcom/disney/id/android/u;", "Lcom/disney/id/android/c;", "()Lcom/disney/id/android/c;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        private final class a<T extends C2557v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final TrackerEventKey trackerEventKey;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final InterfaceC2556u<T> callback;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final EnumC2534c callbackType;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f26039d;

            public a(f fVar, TrackerEventKey trackerEventKey, InterfaceC2556u<T> interfaceC2556u, EnumC2534c callbackType) {
                C4448t.f(trackerEventKey, "trackerEventKey");
                C4448t.f(callbackType, "callbackType");
                this.f26039d = fVar;
                this.trackerEventKey = trackerEventKey;
                this.callback = interfaceC2556u;
                this.callbackType = callbackType;
            }

            public final InterfaceC2556u<T> a() {
                return this.callback;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final EnumC2534c getCallbackType() {
                return this.callbackType;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final TrackerEventKey getTrackerEventKey() {
                return this.trackerEventKey;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$f$b */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f26040a;

            static {
                int[] iArr = new int[EnumC2534c.values().length];
                try {
                    iArr[EnumC2534c.PROFILE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2534c.LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2534c.PPU.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC2534c.REGISTER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC2534c.EXPIRED_SESSION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC2534c.EMAIL_VERIFICATION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC2534c.NEWSLETTERS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f26040a = iArr;
            }
        }

        public f() {
        }

        public final <T extends C2557v> void a(TrackerEventKey trackerEventKey, InterfaceC2556u<T> callback, EnumC2534c callbackType) {
            C4448t.f(trackerEventKey, "trackerEventKey");
            C4448t.f(callbackType, "callbackType");
            this.pageLaunchData = new a<>(this, trackerEventKey, callback, callbackType);
        }

        @Override // com.disney.id.android.lightbox.k.d
        public void b() {
            TrackerEventKey trackerEventKey;
            p005a4.k kVarH;
            c0 c0VarD = C2552p.this.D();
            OptionalConfigs internalDefaultOptions = C2552p.this.getInternalDefaultOptions();
            a<?> aVar = this.pageLaunchData;
            String strC = null;
            if (aVar != null && (trackerEventKey = aVar.getTrackerEventKey()) != null && (kVarH = C2552p.this.H().h(trackerEventKey)) != null) {
                strC = kVarH.c();
            }
            c0VarD.f(internalDefaultOptions, strC);
        }

        @Override // com.disney.id.android.lightbox.k.d
        public void c(LightboxData lightboxData) {
            InterfaceC2556u interfaceC2556u;
            TrackerEventKey trackerEventKey;
            p005a4.k kVarH;
            TrackerEventKey trackerEventKey2;
            C4448t.f(lightboxData, "lightboxData");
            if (lightboxData.getCancelled()) {
                OneIDError oneIDError = lightboxData.getDidLogout() ? new OneIDError(OneIDError.USER_LOGGED_OUT, null, null, 6, null) : new OneIDError(OneIDError.USER_CANCELLED, null, null, 6, null);
                a<?> aVar = this.pageLaunchData;
                if (aVar != null && (trackerEventKey2 = aVar.getTrackerEventKey()) != null) {
                    C2552p c2552p = C2552p.this;
                    if (lightboxData.getDidLogout()) {
                        a4.n.a.a(c2552p.H(), trackerEventKey2, false, null, null, "guest(loggedOut)", false, 44, null);
                    } else {
                        a4.n.a.a(c2552p.H(), trackerEventKey2, false, null, null, "guest(cancelled)", false, 44, null);
                    }
                }
                a<?> aVar2 = this.pageLaunchData;
                if (aVar2 != null) {
                    switch (b.f26040a[aVar2.getCallbackType().ordinal()]) {
                        case 1:
                            InterfaceC2556u interfaceC2556uA = aVar2.a();
                            interfaceC2556u = interfaceC2556uA != null ? interfaceC2556uA : null;
                            if (interfaceC2556u != null) {
                                interfaceC2556u.b(new UpdateProfileCallbackData(false, oneIDError, null, null, Boolean.valueOf(lightboxData.getDidReauth()), 8, null));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            InterfaceC2556u interfaceC2556uA2 = aVar2.a();
                            interfaceC2556u = interfaceC2556uA2 != null ? interfaceC2556uA2 : null;
                            if (interfaceC2556u != null) {
                                interfaceC2556u.b(new GuestCallbackData(false, oneIDError, null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2556u interfaceC2556uA3 = aVar2.a();
                            interfaceC2556u = interfaceC2556uA3 != null ? interfaceC2556uA3 : null;
                            if (interfaceC2556u != null) {
                                interfaceC2556u.b(new EmailVerificationCallbackData(false, oneIDError));
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            }
            C2552p.this.D().a();
            Guest guest = C2552p.this.s().get();
            C2552p c2552p2 = C2552p.this;
            NewslettersResult newslettersResult = lightboxData.getNewslettersResult();
            String emailVerificationErrorCode = lightboxData.getEmailVerificationErrorCode();
            a<?> aVar3 = this.pageLaunchData;
            boolean zJ = c2552p2.J(guest, newslettersResult, emailVerificationErrorCode, aVar3 != null ? aVar3.getCallbackType() : null);
            a<?> aVar4 = this.pageLaunchData;
            if (aVar4 != null && (trackerEventKey = aVar4.getTrackerEventKey()) != null) {
                p005a4.n nVarH = C2552p.this.H();
                if (!zJ && (kVarH = nVarH.h(trackerEventKey)) != null) {
                    kVarH.a(null, null, "guest(invalid)");
                }
                a4.n.a.a(nVarH, trackerEventKey, false, null, null, null, false, 62, null);
            }
            if (zJ) {
                a<?> aVar5 = this.pageLaunchData;
                if (aVar5 != null) {
                    switch (b.f26040a[aVar5.getCallbackType().ordinal()]) {
                        case 1:
                            InterfaceC2556u interfaceC2556uA4 = aVar5.a();
                            interfaceC2556u = interfaceC2556uA4 != null ? interfaceC2556uA4 : null;
                            if (interfaceC2556u != null) {
                                interfaceC2556u.a(new UpdateProfileCallbackData(true, null, guest, lightboxData.getUpdateProfileDelta(), Boolean.valueOf(lightboxData.getDidReauth())));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            InterfaceC2556u interfaceC2556uA5 = aVar5.a();
                            interfaceC2556u = interfaceC2556uA5 != null ? interfaceC2556uA5 : null;
                            if (interfaceC2556u != null) {
                                interfaceC2556u.a(new GuestCallbackData(true, null, guest, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC2556u interfaceC2556uA6 = aVar5.a();
                            if (interfaceC2556uA6 == null) {
                                interfaceC2556uA6 = null;
                            }
                            if (interfaceC2556uA6 != null) {
                                interfaceC2556uA6.a(new EmailVerificationCallbackData(true, null));
                                return;
                            }
                            return;
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC2556u interfaceC2556uA7 = aVar5.a();
                            if (interfaceC2556uA7 == null) {
                                interfaceC2556uA7 = null;
                            }
                            if (interfaceC2556uA7 != null) {
                                interfaceC2556uA7.a(new NewslettersCallbackData(true, null, lightboxData.getNewslettersResult()));
                                return;
                            }
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return;
            }
            a<?> aVar6 = this.pageLaunchData;
            if (aVar6 != null) {
                C2552p c2552p3 = C2552p.this;
                switch (b.f26040a[aVar6.getCallbackType().ordinal()]) {
                    case 1:
                        InterfaceC2556u interfaceC2556uA8 = aVar6.a();
                        if (interfaceC2556uA8 == null) {
                            interfaceC2556uA8 = null;
                        }
                        if (interfaceC2556uA8 != null) {
                            a<?> aVar7 = this.pageLaunchData;
                            interfaceC2556uA8.b(new UpdateProfileCallbackData(false, C2552p.o(c2552p3, aVar7 != null ? aVar7.getTrackerEventKey() : null, false, 2, null), null, null, Boolean.valueOf(lightboxData.getDidReauth()), 8, null));
                            return;
                        }
                        return;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        InterfaceC2556u interfaceC2556uA9 = aVar6.a();
                        if (interfaceC2556uA9 == null) {
                            interfaceC2556uA9 = null;
                        }
                        if (interfaceC2556uA9 != null) {
                            a<?> aVar8 = this.pageLaunchData;
                            interfaceC2556uA9.b(new GuestCallbackData(false, C2552p.o(c2552p3, aVar8 != null ? aVar8.getTrackerEventKey() : null, false, 2, null), null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                            return;
                        }
                        return;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        X3.a aVarW = c2552p3.w();
                        String TAG = C2552p.f25966x;
                        C4448t.e(TAG, "TAG");
                        aVarW.e(TAG, "Email Verification Error", new Throwable());
                        String emailVerificationErrorCode2 = lightboxData.getEmailVerificationErrorCode();
                        a4.n.a.a(c2552p3.H(), aVar6.getTrackerEventKey(), false, "EMAIL_VERIFY_ERROR", "FAILURE_BY_DESIGN", "errorcode(" + emailVerificationErrorCode2 + ")", false, 32, null);
                        OneIDError oneIDError2 = new OneIDError(OneIDError.EMAIL_VERIFICATION_FAILURE, String.valueOf(emailVerificationErrorCode2), null, 4, null);
                        InterfaceC2556u interfaceC2556uA10 = aVar6.a();
                        interfaceC2556u = interfaceC2556uA10 != null ? interfaceC2556uA10 : null;
                        if (interfaceC2556u != null) {
                            interfaceC2556u.b(new EmailVerificationCallbackData(false, oneIDError2));
                            return;
                        }
                        return;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        X3.a aVarW2 = c2552p3.w();
                        String TAG2 = C2552p.f25966x;
                        C4448t.e(TAG2, "TAG");
                        aVarW2.e(TAG2, "The client config does not contain the provided promotion id", new Throwable());
                        a4.n.a.a(c2552p3.H(), aVar6.getTrackerEventKey(), false, OneIDError.INVALID_PROMOTION_ID, "FAILURE_BY_DESIGN", "mismatch(promotionid)", false, 32, null);
                        OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_PROMOTION_ID, "The client config does not contain the provided promotion id", null, 4, null);
                        InterfaceC2556u interfaceC2556uA11 = aVar6.a();
                        if (interfaceC2556uA11 == null) {
                            interfaceC2556uA11 = null;
                        }
                        if (interfaceC2556uA11 != null) {
                            interfaceC2556uA11.b(new NewslettersCallbackData(false, oneIDError3, null));
                            return;
                        }
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$g */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/p$g;", "", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface g {
        void a();

        void b(OneIDError error);
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$h */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26041a;

        static {
            int[] iArr = new int[EnumC2534c.values().length];
            try {
                iArr[EnumC2534c.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2534c.PPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2534c.REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2534c.EXPIRED_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2534c.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2534c.NEWSLETTERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC2534c.EMAIL_VERIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f26041a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$i */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$i", "Lcom/disney/id/android/p$g;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class i implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WeakReference<InterfaceC2556u<TokenCallbackData>> f26043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f26044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f26045d;

        i(WeakReference<InterfaceC2556u<TokenCallbackData>> weakReference, TrackerEventKey trackerEventKey, boolean z10) {
            this.f26043b = weakReference;
            this.f26044c = trackerEventKey;
            this.f26045d = z10;
        }

        @Override // com.disney.id.android.C2552p.g
        public void a() {
            InterfaceC2556u interfaceC2556u = (InterfaceC2556u) C2552p.this.X(this.f26043b, this.f26044c, this.f26045d);
            if (interfaceC2556u != null) {
                Guest guest = C2552p.this.s().get();
                if (guest == null) {
                    interfaceC2556u.b(new TokenCallbackData(null, false, C2552p.o(C2552p.this, this.f26044c, false, 2, null)));
                    return;
                }
                a4.n.a.a(C2552p.this.H(), this.f26044c, false, null, null, null, this.f26045d, 30, null);
                Token token$OneID_release = guest.getToken$OneID_release();
                interfaceC2556u.a(new TokenCallbackData(token$OneID_release != null ? token$OneID_release.exposedCopy$OneID_release() : null, true, null, 4, null));
            }
        }

        @Override // com.disney.id.android.C2552p.g
        public void b(OneIDError error) {
            p005a4.k kVarH;
            Throwable throwable;
            InterfaceC2556u interfaceC2556u = (InterfaceC2556u) C2552p.this.X(this.f26043b, this.f26044c, this.f26045d);
            if (interfaceC2556u != null) {
                X3.a aVarW = C2552p.this.w();
                String TAG = C2552p.f25966x;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.a(aVarW, TAG, "getToken failed; invoking callback", null, 4, null);
                if (C4448t.a((error == null || (throwable = error.getThrowable()) == null) ? null : throwable.getLocalizedMessage(), "timeout") && (kVarH = C2552p.this.H().h(this.f26044c)) != null) {
                    kVarH.a(null, OneIDError.TIMED_OUT, null);
                }
                a4.n.a.a(C2552p.this.H(), this.f26044c, false, null, null, null, this.f26045d, 30, null);
                interfaceC2556u.b(new TokenCallbackData(null, false, error));
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$j */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "it", "Lza/G;", "a", "(Landroid/content/Context;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class j extends AbstractC4450v implements Ka.l<Context, p337za.G> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.disney.id.android.lightbox.k.b f26047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f26048c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(com.disney.id.android.lightbox.k.b bVar, TrackerEventKey trackerEventKey) {
            super(1);
            this.f26047b = bVar;
            this.f26048c = trackerEventKey;
        }

        public final void a(Context it) {
            C4448t.f(it, "it");
            C2552p c2552p = C2552p.this;
            C2552p.P(c2552p, it, this.f26047b, c2552p.getInternalDefaultOptions(), this.f26048c, null, EnumC2534c.PPU, null, 64, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p337za.G invoke(Context context) {
            a(context);
            return p337za.G.f62060a;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$k */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$k", "Lcom/disney/id/android/p$g;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class k implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f26050b;

        /* JADX INFO: renamed from: com.disney.id.android.p$k$a */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$k$a", "Lcom/disney/id/android/c0$c;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        public static final class a implements c0.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2552p f26051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f26052b;

            a(C2552p c2552p, TrackerEventKey trackerEventKey) {
                this.f26051a = c2552p;
                this.f26052b = trackerEventKey;
            }

            @Override // com.disney.id.android.c0.c
            public void a() {
                X3.a aVarW = this.f26051a.w();
                String TAG = C2552p.f25966x;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.a(aVarW, TAG, "getGuest completed successfully", null, 4, null);
                this.f26051a.s().d();
                E delegate = this.f26051a.getDelegate();
                if (delegate != null) {
                    delegate.c();
                }
                a4.n.a.a(this.f26051a.H(), this.f26052b, false, null, null, null, false, 62, null);
            }

            @Override // com.disney.id.android.c0.c
            public void b(OneIDError error) {
                C4448t.f(error, "error");
                X3.a aVarW = this.f26051a.w();
                String TAG = C2552p.f25966x;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.a(aVarW, TAG, "getGuest failed", null, 4, null);
                this.f26051a.s().d();
                E delegate = this.f26051a.getDelegate();
                if (delegate != null) {
                    delegate.b();
                }
                p005a4.k kVarH = this.f26051a.H().h(this.f26052b);
                if (kVarH != null) {
                    kVarH.a(error.getCode(), "SERVICE_INTERACTION_ERROR", null);
                }
                a4.n.a.a(this.f26051a.H(), this.f26052b, false, null, null, null, false, 62, null);
            }
        }

        k(TrackerEventKey trackerEventKey) {
            this.f26050b = trackerEventKey;
        }

        @Override // com.disney.id.android.C2552p.g
        public void a() {
            p165m6.m mVarH;
            p165m6.k kVarY;
            String strJ;
            a aVar = new a(C2552p.this, this.f26050b);
            p165m6.k kVarE = C2552p.this.s().getTransientToken();
            if (kVarE != null && (mVarH = kVarE.h()) != null && (kVarY = mVarH.y("swid")) != null && (strJ = kVarY.j()) != null) {
                C2552p c2552p = C2552p.this;
                TrackerEventKey trackerEventKey = this.f26050b;
                c2552p.E().c(strJ);
                c0 c0VarD = c2552p.D();
                p005a4.k kVarH = c2552p.H().h(trackerEventKey);
                c0VarD.c(aVar, null, kVarH != null ? kVarH.c() : null);
                return;
            }
            C2552p c2552p2 = C2552p.this;
            TrackerEventKey trackerEventKey2 = this.f26050b;
            X3.a aVarW = c2552p2.w();
            String TAG = C2552p.f25966x;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarW, TAG, "Unable to extract swid from refreshToken callback", null, 4, null);
            c2552p2.s().d();
            E delegate = c2552p2.getDelegate();
            if (delegate != null) {
                delegate.b();
            }
            p005a4.k kVarH2 = c2552p2.H().h(trackerEventKey2);
            if (kVarH2 != null) {
                kVarH2.a(null, OneIDError.UNKNOWN, null);
            }
            a4.n.a.a(c2552p2.H(), trackerEventKey2, false, null, null, null, false, 62, null);
        }

        @Override // com.disney.id.android.C2552p.g
        public void b(OneIDError error) {
            X3.a aVarW = C2552p.this.w();
            String TAG = C2552p.f25966x;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarW, TAG, "refreshToken with externalToken failed", null, 4, null);
            C2552p.this.s().d();
            E delegate = C2552p.this.getDelegate();
            if (delegate != null) {
                delegate.b();
            }
            p005a4.k kVarH = C2552p.this.H().h(this.f26050b);
            if (kVarH != null) {
                kVarH.a(error != null ? error.getCode() : null, "SERVICE_INTERACTION_ERROR", null);
            }
            a4.n.a.a(C2552p.this.H(), this.f26050b, false, null, null, null, false, 62, null);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$l */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "it", "Lza/G;", "a", "(Landroid/content/Context;)V"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class l extends AbstractC4450v implements Ka.l<Context, p337za.G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p030c2.q f26053a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(p030c2.q qVar) {
            super(1);
            this.f26053a = qVar;
        }

        public final void a(Context it) {
            C4448t.f(it, "it");
            p030c2.v.g(it).d("com.oneid.scalpPeriodicWorker", p030c2.d.REPLACE, this.f26053a);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p337za.G invoke(Context context) {
            a(context);
            return p337za.G.f62060a;
        }
    }

    public C2552p(InterfaceC1868c oneidComponent) {
        C4448t.f(oneidComponent, "oneidComponent");
        oneidComponent.m(this);
        this.sessionOwner = new e();
        this.webViewOwner = new f();
    }

    public static /* synthetic */ void G(C2552p c2552p, InterfaceC2556u interfaceC2556u, OptionalConfigs optionalConfigs, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            optionalConfigs = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c2552p.F(interfaceC2556u, optionalConfigs, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean J(Guest guest, NewslettersResult newslettersResult, String emailVerificationErrorCode, EnumC2534c callbackType) {
        if (EnumC2534c.PROFILE == callbackType || EnumC2534c.LOGIN == callbackType || EnumC2534c.PPU == callbackType || (EnumC2534c.REGISTER == callbackType && guest != null)) {
            return true;
        }
        if (EnumC2534c.NEWSLETTERS != callbackType || newslettersResult == null) {
            return (EnumC2534c.EMAIL_VERIFICATION == callbackType && emailVerificationErrorCode == null) || EnumC2534c.EXPIRED_SESSION == callbackType;
        }
        return true;
    }

    private final void K(Context activityContext, String guestEmail, InterfaceC2556u<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        O(activityContext, com.disney.id.android.lightbox.k.b.EXPIRED_SESSION, optionalConfigs3, a4.n.a.b(H(), null, p005a4.c.f14648Z, E().get(), null, optionalConfigs3, 9, null), callback, EnumC2534c.EXPIRED_SESSION, new JSONObject().put("email", guestEmail));
    }

    static /* synthetic */ void L(C2552p c2552p, Context context, String str, InterfaceC2556u interfaceC2556u, OptionalConfigs optionalConfigs, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            optionalConfigs = null;
        }
        c2552p.K(context, str, interfaceC2556u, optionalConfigs);
    }

    public static /* synthetic */ void N(C2552p c2552p, Context context, String str, InterfaceC2556u interfaceC2556u, OptionalConfigs optionalConfigs, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            optionalConfigs = null;
        }
        c2552p.M(context, str, interfaceC2556u, optionalConfigs);
    }

    private final <T extends C2557v> void O(Context context, com.disney.id.android.lightbox.k.b page, OptionalConfigs mergedOptionalConfigs, TrackerEventKey trackerEventKey, InterfaceC2556u<T> callback, EnumC2534c callbackType, JSONObject params) {
        if (!r().b()) {
            X3.a aVarW = w();
            String TAG = f25966x;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.d(aVarW, TAG, "No connectivity when attempting to launch OneID UI", null, 4, null);
            a4.n.a.a(H(), trackerEventKey, false, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, false, 48, null);
            OneIDError oneIDError = new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null);
            switch (h.f26041a[callbackType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (callback != null) {
                        callback.b(new GuestCallbackData(false, oneIDError, null, null, null, null, 60, null));
                        return;
                    }
                    return;
                case 5:
                    if (callback != null) {
                        callback.b(new UpdateProfileCallbackData(false, oneIDError, null, null, null, 28, null));
                        return;
                    }
                    return;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (callback != null) {
                        callback.b(new NewslettersCallbackData(false, oneIDError, null, 4, null));
                        return;
                    }
                    return;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (callback != null) {
                        callback.b(new EmailVerificationCallbackData(false, oneIDError));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
        if (this.oneIDWebView == null) {
            com.disney.id.android.lightbox.r rVarZ = z();
            p005a4.k kVarH = H().h(trackerEventKey);
            com.disney.id.android.lightbox.k kVarB = rVarZ.b(kVarH != null ? kVarH.c() : null);
            if (kVarB == null) {
                X3.a aVarW2 = w();
                String TAG2 = f25966x;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.b(aVarW2, TAG2, "Unable to get webView", null, 4, null);
                kVarB = null;
            }
            this.oneIDWebView = kVarB;
            if (kVarB == null) {
                OneIDError oneIDError2 = new OneIDError(OneIDError.INVALID_STATE, "Webview not available", null, 4, null);
                switch (h.f26041a[callbackType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        if (callback != null) {
                            callback.b(new GuestCallbackData(false, oneIDError2, null, null, null, null, 60, null));
                            return;
                        }
                        return;
                    case 5:
                        if (callback != null) {
                            callback.b(new UpdateProfileCallbackData(false, oneIDError2, null, null, null, 28, null));
                            return;
                        }
                        return;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (callback != null) {
                            callback.b(new NewslettersCallbackData(false, oneIDError2, null, 4, null));
                            return;
                        }
                        return;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (callback != null) {
                            callback.b(new EmailVerificationCallbackData(false, oneIDError2));
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
            if (kVarB != null) {
                kVarB.setOwner(this.webViewOwner);
            }
            a0(false);
        }
        LightboxActivity.Companion aVar = LightboxActivity.INSTANCE;
        synchronized (aVar.b()) {
            try {
                if (aVar.a()) {
                    X3.a aVarW3 = w();
                    String TAG3 = f25966x;
                    C4448t.e(TAG3, "TAG");
                    X3.a.C0149a.d(aVarW3, TAG3, "LightboxActivity already in use. Ensure the launch of email verification post-login is done outside of any callbacks.", null, 4, null);
                    a4.n.a.a(H(), trackerEventKey, false, "LIGHTBOX_ALREADY_IN_USE", "FAILURE_BY_DESIGN", null, false, 48, null);
                    OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_STATE, "LightboxActivity already in use. Ensure the launch of email verification post-login is done outside of any callbacks.", null, 4, null);
                    switch (h.f26041a[callbackType.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            if (callback != null) {
                                callback.b(new GuestCallbackData(false, oneIDError3, null, null, null, null, 60, null));
                            }
                            break;
                        case 5:
                            if (callback != null) {
                                callback.b(new UpdateProfileCallbackData(false, oneIDError3, null, null, null, 28, null));
                            }
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (callback != null) {
                                callback.b(new NewslettersCallbackData(false, oneIDError3, null, 4, null));
                            }
                            break;
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (callback != null) {
                                callback.b(new EmailVerificationCallbackData(false, oneIDError3));
                            }
                            break;
                    }
                    return;
                }
                aVar.c(true);
                p337za.G g10 = p337za.G.f62060a;
                this.webViewOwner.a(trackerEventKey, callback, callbackType);
                if (params != null) {
                    page.j(params);
                }
                page.k(mergedOptionalConfigs);
                Intent intent = new Intent(context, (Class<?>) LightboxActivity.class);
                intent.putExtra("page", page);
                OptionalConfigs optionalConfigs = page.getOptionalConfigs();
                if (optionalConfigs != null) {
                    intent.putExtra("optionalConfigs", optionalConfigs.g().toString());
                }
                intent.putExtra("eventId", trackerEventKey.getId());
                intent.putExtra("actionName", trackerEventKey.getActionName());
                String strE = C().getForceVersion();
                if (strE != null) {
                    intent.putExtra("forceVersion", strE);
                }
                Integer overrideActivityFlagValue = mergedOptionalConfigs != null ? mergedOptionalConfigs.getOverrideActivityFlagValue() : null;
                if (overrideActivityFlagValue != null) {
                    intent.addFlags(overrideActivityFlagValue.intValue());
                    String strA = new p019b4.a().a(intent.getFlags());
                    X3.a aVarW4 = w();
                    String TAG4 = f25966x;
                    C4448t.e(TAG4, "TAG");
                    X3.a.C0149a.a(aVarW4, TAG4, "added activity flags " + strA, null, 4, null);
                    p005a4.k kVarH2 = H().h(trackerEventKey);
                    if (kVarH2 != null) {
                        p005a4.k.b(kVarH2, null, null, "overrideActivityFlags(" + overrideActivityFlagValue + "), flagNames(" + strA + ")", 3, null);
                    }
                } else {
                    intent.addFlags(268435456);
                    X3.a aVarW5 = w();
                    String TAG5 = f25966x;
                    C4448t.e(TAG5, "TAG");
                    X3.a.C0149a.a(aVarW5, TAG5, "activity flag new task", null, 4, null);
                }
                context.startActivity(intent);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* synthetic */ void P(C2552p c2552p, Context context, com.disney.id.android.lightbox.k.b bVar, OptionalConfigs optionalConfigs, TrackerEventKey trackerEventKey, InterfaceC2556u interfaceC2556u, EnumC2534c enumC2534c, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            optionalConfigs = null;
        }
        if ((i10 & 64) != 0) {
            jSONObject = null;
        }
        c2552p.O(context, bVar, optionalConfigs, trackerEventKey, interfaceC2556u, enumC2534c, jSONObject);
    }

    public static /* synthetic */ void S(C2552p c2552p, Context context, InterfaceC2556u interfaceC2556u, OptionalConfigs optionalConfigs, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            optionalConfigs = null;
        }
        c2552p.R(context, interfaceC2556u, optionalConfigs);
    }

    public static /* synthetic */ void U(C2552p c2552p, OptionalConfigs optionalConfigs, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            optionalConfigs = null;
        }
        c2552p.T(optionalConfigs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        if (x().c()) {
            D().b();
        }
        x().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(String refreshToken) {
        TrackerEventKey trackerEventKeyB = a4.n.a.b(H(), null, p005a4.c.f14668o0, E().get(), null, null, 25, null);
        p005a4.k kVarH = H().h(trackerEventKeyB);
        String strC = kVarH != null ? kVarH.c() : null;
        s().f(refreshToken);
        c0.a.a(D(), null, strC, 1, null);
        this.sessionOwner.e().add(new k(trackerEventKeyB));
        D().h(0L, strC, "source(reloadGuest)");
    }

    private final void l(TrackerEventKey trackerEventKey, Ka.l<? super Context, p337za.G> block) {
        Context context = f25967y;
        if (context != null) {
            block.invoke(context);
            return;
        }
        X3.a aVarW = w();
        String TAG = f25966x;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.e(aVarW, TAG, "No appContext", null, 4, null);
        if (trackerEventKey != null) {
            a4.n.a.a(H(), trackerEventKey, true, null, "CLIENT_FAILURE", "missing(appContext)", false, 36, null);
        }
    }

    static /* synthetic */ void m(C2552p c2552p, TrackerEventKey trackerEventKey, Ka.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            trackerEventKey = null;
        }
        c2552p.l(trackerEventKey, lVar);
    }

    public static /* synthetic */ OneIDError o(C2552p c2552p, TrackerEventKey trackerEventKey, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c2552p.n(trackerEventKey, z10);
    }

    public final W3.c A() {
        W3.c cVar = this.oneIdStorage;
        if (cVar != null) {
            return cVar;
        }
        C4448t.w("oneIdStorage");
        return null;
    }

    public final W B() {
        W w10 = this.scalpBundleDownloader;
        if (w10 != null) {
            return w10;
        }
        C4448t.w("scalpBundleDownloader");
        return null;
    }

    public final Y C() {
        Y y10 = this.scalpController;
        if (y10 != null) {
            return y10;
        }
        C4448t.w("scalpController");
        return null;
    }

    public final c0 D() {
        c0 c0Var = this.session;
        if (c0Var != null) {
            return c0Var;
        }
        C4448t.w("session");
        return null;
    }

    public final Z E() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final void F(InterfaceC2556u<TokenCallbackData> callback, OptionalConfigs optionalConfigs, boolean serverUpdate) {
        Token token$OneID_release;
        OptionalConfigs optionalConfigsF;
        C4448t.f(callback, "callback");
        X3.a aVarW = w();
        String TAG = f25966x;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarW, TAG, "getToken // serverUpdate = " + serverUpdate, null, 4, null);
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        TrackerEventKey trackerEventKeyB = a4.n.a.b(H(), null, p005a4.c.f14667o, E().get(), null, (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF, 9, null);
        p005a4.k kVarH = H().h(trackerEventKeyB);
        if (kVarH != null) {
            p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
            String str = String.format("serverUpdate(%b)", Arrays.copyOf(new Object[]{Boolean.valueOf(serverUpdate)}, 1));
            C4448t.e(str, "format(format, *args)");
            kVarH.a(null, null, str);
        }
        if (!D().g()) {
            X3.a aVarW2 = w();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarW2, TAG, "getToken failed - Not logged in", null, 4, null);
            a4.n.a.a(H(), trackerEventKeyB, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, serverUpdate, 16, null);
            callback.b(new TokenCallbackData(null, false, new OneIDError(OneIDError.NOT_LOGGED_IN, null, null, 6, null)));
            return;
        }
        if (!serverUpdate) {
            Guest guest = s().get();
            if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
                Long accessExp = token$OneID_release.getAccessExp();
                long jLongValue = ((accessExp != null ? accessExp.longValue() : 0L) - System.currentTimeMillis()) / 1000;
                Long accessTokenTTL = token$OneID_release.getAccessTokenTTL();
                if (jLongValue >= (accessTokenTTL != null ? accessTokenTTL.longValue() * 0.1d : jLongValue + 1.0d) || jLongValue > 600) {
                    X3.a aVarW3 = w();
                    C4448t.e(TAG, "TAG");
                    X3.a.C0149a.a(aVarW3, TAG, "getToken complete with local token", null, 4, null);
                    a4.n.a.a(H(), trackerEventKeyB, false, null, null, null, false, 62, null);
                    callback.a(new TokenCallbackData(token$OneID_release.exposedCopy$OneID_release(), true, null, 4, null));
                    return;
                }
            }
            X3.a aVarW4 = w();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarW4, TAG, "getToken going to server", null, 4, null);
        }
        this.sessionOwner.e().add(new i(new WeakReference(callback), r18, serverUpdate));
        c0 c0VarD = D();
        p005a4.k kVarH2 = H().h(trackerEventKeyB);
        c0VarD.h(0L, kVarH2 != null ? kVarH2.c() : null, "source(getToken)");
    }

    public final p005a4.n H() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }

    public final boolean I() {
        boolean zG = D().g();
        a4.n.a.d(H(), null, false, p005a4.c.f14659k, E().get(), null, null, null, null, false, 499, null);
        return zG;
    }

    public final void M(Context activityContext, String loginValue, InterfaceC2556u<GuestCallbackData> callback, OptionalConfigs optionalConfigs) throws JSONException {
        OptionalConfigs optionalConfigsF;
        C4448t.f(activityContext, "activityContext");
        C4448t.f(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        p005a4.n nVarH = H();
        p005a4.c cVar = p005a4.c.f14681v;
        String str = E().get();
        p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
        String str2 = String.format("loginvalueprovided(%s)", Arrays.copyOf(new Object[]{(loginValue == null || loginValue.length() == 0) ? "false" : "true"}, 1));
        C4448t.e(str2, "format(format, *args)");
        OptionalConfigs optionalConfigs4 = optionalConfigs3;
        TrackerEventKey trackerEventKeyB = a4.n.a.b(nVarH, null, cVar, str, str2, optionalConfigs4, 1, null);
        c0 c0VarD = D();
        p005a4.k kVarH = H().h(trackerEventKeyB);
        JSONObject jSONObjectPut = null;
        c0VarD.f(optionalConfigs4, kVarH != null ? kVarH.c() : null);
        com.disney.id.android.lightbox.k.b bVar = com.disney.id.android.lightbox.k.b.IDENTITYFLOW;
        bVar.j(null);
        if (loginValue != null && loginValue.length() > 0) {
            jSONObjectPut = new JSONObject().put("loginValue", loginValue);
        }
        O(activityContext, bVar, optionalConfigs4, trackerEventKeyB, callback, EnumC2534c.LOGIN, jSONObjectPut);
    }

    public final void Q(JSONObject params, String conversationId) {
        C4448t.f(params, "params");
        TrackerEventKey trackerEventKeyB = a4.n.a.b(H(), conversationId, p005a4.c.f14656i0, E().get(), null, null, 24, null);
        com.disney.id.android.lightbox.k.b bVar = com.disney.id.android.lightbox.k.b.PPU;
        bVar.j(params);
        l(trackerEventKeyB, new j(bVar, trackerEventKeyB));
    }

    public final void R(Context activityContext, InterfaceC2556u<UpdateProfileCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        C4448t.f(activityContext, "activityContext");
        C4448t.f(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = optionalConfigs;
        if (optionalConfigs2 != null && (optionalConfigsF = optionalConfigs2.f(optionalConfigs3)) != null) {
            optionalConfigs3 = optionalConfigsF;
        }
        TrackerEventKey trackerEventKeyB = a4.n.a.b(H(), null, p005a4.c.f14687y, E().get(), null, optionalConfigs3, 9, null);
        if (D().g()) {
            P(this, activityContext, com.disney.id.android.lightbox.k.b.UPDATE_PROFILE, optionalConfigs3, trackerEventKeyB, callback, EnumC2534c.PROFILE, null, 64, null);
            return;
        }
        X3.a aVarW = w();
        String TAG = f25966x;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.b(aVarW, TAG, "Trying to launch profile when user is not logged in", null, 4, null);
        a4.n.a.a(H(), trackerEventKeyB, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, false, 48, null);
        boolean z10 = false;
        callback.b(new UpdateProfileCallbackData(z10, new OneIDError(OneIDError.NOT_LOGGED_IN, "Trying to launch profile when user is not logged in", null, 4, null), null, null, null, 28, null));
    }

    public final void T(OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        TrackerEventKey trackerEventKeyB = a4.n.a.b(H(), null, p005a4.c.f14627C, E().get(), null, optionalConfigs3, 9, null);
        c0 c0VarD = D();
        p005a4.k kVarH = H().h(trackerEventKeyB);
        c0VarD.f(optionalConfigs3, kVarH != null ? kVarH.c() : null);
        a4.n.a.a(H(), trackerEventKeyB, false, null, null, null, false, 62, null);
    }

    public final <T> T X(WeakReference<T> weakRef, TrackerEventKey trackerEventKey, boolean disableThrottling) {
        C4448t.f(weakRef, "weakRef");
        C4448t.f(trackerEventKey, "trackerEventKey");
        T t10 = weakRef.get();
        if (t10 == null) {
            X3.a aVarW = w();
            String TAG = f25966x;
            C4448t.e(TAG, "TAG");
            aVarW.b(TAG, "Callback missing", new Throwable());
            H().g(trackerEventKey, false, "WEAK_REFERENCE_MISSING", "FAILURE_BY_DESIGN", "missing(Callback)", disableThrottling);
        }
        return t10;
    }

    public final void Y(E e10) {
        a4.n.a.d(H(), null, false, p005a4.c.f14635G, E().get(), null, null, null, null, false, 499, null);
        this.delegate = e10;
    }

    public final void Z(com.disney.id.android.lightbox.k kVar) {
        this.oneIDWebView = kVar;
    }

    public final void a0(boolean delay) {
        p030c2.b bVarA = new c2.b.a().b(p030c2.m.CONNECTED).a();
        C4448t.e(bVarA, "Builder()\n            .s…TED)\n            .build()");
        TimeUnit timeUnit = TimeUnit.MINUTES;
        c2.q.a aVarE = new c2.q.a(PeriodicSCALPBundlerWorker.class, 15L, timeUnit).e(bVarA);
        C4448t.e(aVarE, "PeriodicWorkRequestBuild…tConstraints(constraints)");
        c2.q.a aVar = aVarE;
        if (delay) {
            aVar.f(15L, timeUnit);
        }
        p030c2.q qVarB = aVar.b();
        C4448t.e(qVarB, "requestBuilder.build()");
        m(this, null, new l(qVarB), 1, null);
    }

    public final OneIDError n(TrackerEventKey trackerEventKey, boolean disableThrottling) {
        X3.a aVarW = w();
        String TAG = f25966x;
        C4448t.e(TAG, "TAG");
        aVarW.e(TAG, "Guest Handler not populated with Guest object", new Throwable());
        if (trackerEventKey != null) {
            H().g(trackerEventKey, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(guest)", disableThrottling);
        }
        return new OneIDError(OneIDError.GUEST_MISSING, "Guest Handler not populated with Guest object", null, 4, null);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final E getDelegate() {
        return this.delegate;
    }

    public final S3.a q() {
        S3.a aVar = this.bundler;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("bundler");
        return null;
    }

    public final InterfaceC2539h r() {
        InterfaceC2539h interfaceC2539h = this.connectivity;
        if (interfaceC2539h != null) {
            return interfaceC2539h;
        }
        C4448t.w("connectivity");
        return null;
    }

    public final InterfaceC2542k s() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }

    public final InterfaceC2543l t() {
        InterfaceC2543l interfaceC2543l = this.headlessListenerHolder;
        if (interfaceC2543l != null) {
            return interfaceC2543l;
        }
        C4448t.w("headlessListenerHolder");
        return null;
    }

    public final InterfaceC2549m u() {
        InterfaceC2549m interfaceC2549m = this.initializationCallbackHolder;
        if (interfaceC2549m != null) {
            return interfaceC2549m;
        }
        C4448t.w("initializationCallbackHolder");
        return null;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final OptionalConfigs getInternalDefaultOptions() {
        return this.internalDefaultOptions;
    }

    public final X3.a w() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final InterfaceC2550n x() {
        InterfaceC2550n interfaceC2550n = this.migrationHandler;
        if (interfaceC2550n != null) {
            return interfaceC2550n;
        }
        C4448t.w("migrationHandler");
        return null;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final com.disney.id.android.lightbox.k getOneIDWebView() {
        return this.oneIDWebView;
    }

    public final com.disney.id.android.lightbox.r z() {
        com.disney.id.android.lightbox.r rVar = this.oneIDWebViewFactory;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("oneIDWebViewFactory");
        return null;
    }
}
