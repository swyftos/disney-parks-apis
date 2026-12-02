package com.disney.id.android;

import V3.C0717d;
import V3.InterfaceC0716c;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.disney.id.android.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ^2\u00020\u0001:\u0006T\\dlt|B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJa\u0010\u001b\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010$\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J;\u0010-\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020#H\u0000¢\u0006\u0004\b2\u00103J7\u00107\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00106\u001a\u00020#H\u0000¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00106\u001a\u00020#H\u0000¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020#¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010>\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b?\u0010@J\u001b\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u000f\u0010AJ3\u0010D\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020B0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010C\u001a\u00020#H\u0007¢\u0006\u0004\bD\u0010EJ1\u0010G\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020F0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bG\u0010HJ=\u0010J\u001a\u00020\n2\u0006\u0010)\u001a\u00020\t2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+0\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bJ\u0010.R\"\u0010R\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020s8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010\u0082\u0001\u001a\u00020{8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u008a\u0001\u001a\u00030\u0083\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R)\u0010©\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\f\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010±\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R)\u0010¸\u0001\u001a\u00030²\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b:\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010À\u0001\u001a\u00030¹\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R*\u0010È\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R1\u0010Ð\u0001\u001a\u00030É\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b¥\u0001\u0010Ê\u0001\u0012\u0005\bÏ\u0001\u00100\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R)\u0010×\u0001\u001a\u00030Ñ\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\bN\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010Ú\u0001\u001a\u00070Ø\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010Ù\u0001R8\u0010á\u0001\u001a\u0005\u0018\u00010Û\u00012\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u00018G@FX\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ý\u0001\u001a\u0006\bÂ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010æ\u0001\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÄ\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0005\bå\u0001\u0010AR\u001c\u0010é\u0001\u001a\u00070ç\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010è\u0001¨\u0006ê\u0001"}, d2 = {"Lcom/disney/id/android/p;", "", "LV3/c;", "oneidComponent", "<init>", "(LV3/c;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lkotlin/Function1;", "Landroid/content/Context;", "Lza/G;", "block", "l", "(Lcom/disney/id/android/tracker/TrackerEventKey;LKa/l;)V", "Lcom/disney/id/android/v;", "T", "context", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lcom/disney/id/android/OptionalConfigs;", "mergedOptionalConfigs", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "Lorg/json/JSONObject;", "params", "O", "(Landroid/content/Context;Lcom/disney/id/android/lightbox/k$b;Lcom/disney/id/android/OptionalConfigs;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;Lorg/json/JSONObject;)V", "Lcom/disney/id/android/Guest;", "guest", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "", "emailVerificationErrorCode", "", "J", "(Lcom/disney/id/android/Guest;Lcom/disney/id/android/NewslettersResult;Ljava/lang/String;Lcom/disney/id/android/c;)Z", "refreshToken", "W", "(Ljava/lang/String;)V", "activityContext", "guestEmail", "Lcom/disney/id/android/GuestCallbackData;", "optionalConfigs", "K", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;)V", "V", "()V", "delay", "a0", "(Z)V", "Ljava/lang/ref/WeakReference;", "weakRef", "disableThrottling", "X", "(Ljava/lang/ref/WeakReference;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Ljava/lang/Object;", "Lcom/disney/id/android/OneIDError;", "n", "(Lcom/disney/id/android/tracker/TrackerEventKey;Z)Lcom/disney/id/android/OneIDError;", "I", "()Z", "conversationId", "Q", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "(Lcom/disney/id/android/OptionalConfigs;)V", "Lcom/disney/id/android/TokenCallbackData;", "serverUpdate", "F", "(Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/UpdateProfileCallbackData;", "R", "(Landroid/content/Context;Lcom/disney/id/android/u;Lcom/disney/id/android/OptionalConfigs;)V", "loginValue", "M", "Lcom/disney/id/android/h;", "a", "Lcom/disney/id/android/h;", "r", "()Lcom/disney/id/android/h;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/h;)V", "connectivity", "Lcom/disney/id/android/f;", "b", "Lcom/disney/id/android/f;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "LY3/a;", "c", "LY3/a;", "w", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lcom/disney/id/android/Z;", "d", "Lcom/disney/id/android/Z;", "E", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/k;", "e", "Lcom/disney/id/android/k;", "s", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Lcom/disney/id/android/n;", "f", "Lcom/disney/id/android/n;", "x", "()Lcom/disney/id/android/n;", "setMigrationHandler$OneID_release", "(Lcom/disney/id/android/n;)V", "migrationHandler", "Lb4/n;", "g", "Lb4/n;", "H", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/c0;", "h", "Lcom/disney/id/android/c0;", "D", "()Lcom/disney/id/android/c0;", "setSession$OneID_release", "(Lcom/disney/id/android/c0;)V", "session", "Lcom/disney/id/android/Y;", "i", "Lcom/disney/id/android/Y;", "C", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Lcom/disney/id/android/lightbox/k;", "j", "Lcom/disney/id/android/lightbox/k;", "y", "()Lcom/disney/id/android/lightbox/k;", "Z", "(Lcom/disney/id/android/lightbox/k;)V", "oneIDWebView", "Lcom/disney/id/android/lightbox/r;", "k", "Lcom/disney/id/android/lightbox/r;", "z", "()Lcom/disney/id/android/lightbox/r;", "setOneIDWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/r;)V", "oneIDWebViewFactory", "LT3/a;", "LT3/a;", "q", "()LT3/a;", "setBundler$OneID_release", "(LT3/a;)V", "bundler", "Lcom/disney/id/android/services/GCService;", "m", "Lcom/disney/id/android/services/GCService;", "getGcService$OneID_release", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "gcService", "LX3/d;", "LX3/d;", "getStorage$OneID_release", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "LX3/c;", "o", "LX3/c;", "A", "()LX3/c;", "setOneIdStorage$OneID_release", "(LX3/c;)V", "oneIdStorage", "Lcom/disney/id/android/m;", "p", "Lcom/disney/id/android/m;", "u", "()Lcom/disney/id/android/m;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/m;)V", "initializationCallbackHolder", "Lcom/disney/id/android/l;", "Lcom/disney/id/android/l;", "t", "()Lcom/disney/id/android/l;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/l;)V", "getHeadlessListenerHolder$OneID_release$annotations", "headlessListenerHolder", "Lcom/disney/id/android/W;", "Lcom/disney/id/android/W;", "B", "()Lcom/disney/id/android/W;", "setScalpBundleDownloader$OneID_release", "(Lcom/disney/id/android/W;)V", "scalpBundleDownloader", "Lcom/disney/id/android/p$e;", "Lcom/disney/id/android/p$e;", "sessionOwner", "Lcom/disney/id/android/E;", "value", "Lcom/disney/id/android/E;", "()Lcom/disney/id/android/E;", "Y", "(Lcom/disney/id/android/E;)V", "delegate", "Lcom/disney/id/android/OptionalConfigs;", "v", "()Lcom/disney/id/android/OptionalConfigs;", "setInternalDefaultOptions$OneID_release", "internalDefaultOptions", "Lcom/disney/id/android/p$f;", "Lcom/disney/id/android/p$f;", "webViewOwner", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C1136p {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Context f16489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static C1136p f16490z;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1123h connectivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1121f configHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1126k guestHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1134n migrationHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public c0 session;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y scalpController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private com.disney.id.android.lightbox.k oneIDWebView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public com.disney.id.android.lightbox.r oneIDWebViewFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Xa.a bundler;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public GCService gcService;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.c oneIdStorage;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1133m initializationCallbackHolder;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1127l headlessListenerHolder;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @o7.a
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
    private static final String f16488x = C1136p.class.getSimpleName();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final za.k<C1142w> f16486A = za.l.a(a.f16513a);

    /* JADX INFO: renamed from: com.disney.id.android.p$a */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/disney/id/android/w;", "a", "()Lcom/disney/id/android/w;"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class a extends kotlin.jvm.internal.v implements Ka.a<C1142w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16513a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1142w invoke() {
            return new C1142w();
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001c\u0010\"\u001a\n !*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010#¨\u0006."}, d2 = {"Lcom/disney/id/android/p$b;", "", "<init>", "()V", "Lcom/disney/id/android/d;", "config", "", "country", "Lcom/disney/id/android/E;", "delegate", "Landroid/content/Context;", "context", "externalRefreshToken", "Lcom/disney/id/android/Q;", "stateCallback", "Lza/G;", "e", "(Lcom/disney/id/android/d;Ljava/lang/String;Lcom/disney/id/android/E;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Q;)V", "Lcom/disney/id/android/f;", "c", "()Lcom/disney/id/android/f;", "a", "()Landroid/content/Context;", "refreshToken", "d", "(Lcom/disney/id/android/d;Lcom/disney/id/android/E;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Q;)V", "Lcom/disney/id/android/p;", "g", "()Lcom/disney/id/android/p;", "configHandler$delegate", "Lza/k;", "b", "configHandler", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "UIVERSION_KEY", "UNID", "UNID_DEPRECATED_REASON", "UNID_DEPRECATED_VALUE", "UNID_REASON", "appContext", "Landroid/content/Context;", "instance", "Lcom/disney/id/android/p;", "version", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.disney.id.android.p$b$a */
        /* JADX INFO: compiled from: OneID.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$4$1", f = "OneID.kt", l = {419, 432}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.J, Ca.e<? super za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f16514j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f16515k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f16516l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f16517m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f16518n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f16519o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f16520p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C1136p f16521q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f16522r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Context f16523s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ String f16524t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ E f16525u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.K f16526v;

            /* JADX INFO: renamed from: com.disney.id.android.p$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OneID.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/id/android/p$b$a$a", "Lcom/disney/id/android/u;", "Lcom/disney/id/android/GuestCallbackData;", Guest.DATA, "Lza/G;", "d", "(Lcom/disney/id/android/GuestCallbackData;)V", "c", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
            public static final class C0161a implements InterfaceC1140u<GuestCallbackData> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1136p f16527a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ TrackerEventKey f16528b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ E f16529c;

                C0161a(C1136p c1136p, TrackerEventKey trackerEventKey, E e5) {
                    this.f16527a = c1136p;
                    this.f16528b = trackerEventKey;
                    this.f16529c = e5;
                }

                @Override // com.disney.id.android.InterfaceC1140u
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void b(GuestCallbackData data) {
                    kotlin.jvm.internal.t.f(data, Guest.DATA);
                    InterfaceC1133m interfaceC1133mU = this.f16527a.u();
                    P p5 = P.Ready;
                    interfaceC1133mU.e(p5);
                    this.f16529c.a();
                    Y3.a aVarW = this.f16527a.w();
                    String str = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str, "TAG");
                    Y3.a.C0062a.b(aVarW, str, "Launching lightbox failed : " + data.getError(), null, 4, null);
                    b4.n.a.a(this.f16527a.H(), this.f16528b, false, null, null, "oneidstate(" + p5 + ")", false, 44, null);
                    this.f16527a.u().f(null);
                }

                @Override // com.disney.id.android.InterfaceC1140u
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void a(GuestCallbackData data) {
                    Token token$OneID_release;
                    kotlin.jvm.internal.t.f(data, Guest.DATA);
                    InterfaceC1133m interfaceC1133mU = this.f16527a.u();
                    P p5 = P.Ready;
                    interfaceC1133mU.e(p5);
                    b4.n.a.a(this.f16527a.H(), this.f16528b, false, null, null, "oneidstate(" + p5 + ")", false, 44, null);
                    String refreshToken = null;
                    this.f16527a.u().f(null);
                    Guest guest = data.getGuest();
                    if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
                        refreshToken = token$OneID_release.getRefreshToken();
                    }
                    if (refreshToken != null) {
                        this.f16529c.c();
                    } else {
                        this.f16529c.a();
                        refreshToken = "refresh token not found";
                    }
                    Y3.a aVarW = this.f16527a.w();
                    String str = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str, "TAG");
                    Y3.a.C0062a.c(aVarW, str, "Refresh token: " + refreshToken, null, 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1136p c1136p, TrackerEventKey trackerEventKey, Context context, String str, E e5, kotlin.jvm.internal.K k5, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f16521q = c1136p;
                this.f16522r = trackerEventKey;
                this.f16523s = context;
                this.f16524t = str;
                this.f16525u = e5;
                this.f16526v = k5;
            }

            public final Ca.e<za.G> create(Object obj, Ca.e<?> eVar) {
                return new a(this.f16521q, this.f16522r, this.f16523s, this.f16524t, this.f16525u, this.f16526v, eVar);
            }

            public final Object invoke(Xa.J j5, Ca.e<? super za.G> eVar) {
                return create(j5, eVar).invokeSuspend(za.G.a);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
            /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
            /* JADX WARN: Code duplicated, block: B:30:0x0123  */
            /* JADX WARN: Instruction removed from duplicated block: B:29:0x00eb, please report this as an issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            public final Object invokeSuspend(Object obj) {
                ConfigData configData;
                TrackerEventKey trackerEventKey;
                Context context;
                E e5;
                Object objC;
                C1136p c1136p;
                String str;
                TrackerEventKey trackerEventKey2;
                kotlin.jvm.internal.K k5;
                Object objA;
                Object objF = Da.b.f();
                int i5 = this.f16520p;
                try {
                    if (i5 == 0) {
                        za.s.b(obj);
                        TrackerEventKey trackerEventKeyC = b4.n.a.c(this.f16521q.H(), this.f16522r.getId(), b4.c.f13453r0, this.f16521q.E().get(), "from(expiredsession)", null, 16, null);
                        W wB = this.f16521q.B();
                        this.f16514j = trackerEventKeyC;
                        this.f16520p = 1;
                        objA = wB.a(trackerEventKeyC, this);
                        i5 = trackerEventKeyC;
                        if (objA == objF) {
                        }
                        return objF;
                    }
                    if (i5 == 1) {
                        TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.f16514j;
                        za.s.b(obj);
                        objA = obj;
                        i5 = trackerEventKey3;
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k5 = (kotlin.jvm.internal.K) this.f16519o;
                        TrackerEventKey trackerEventKey4 = (TrackerEventKey) this.f16518n;
                        E e6 = (E) this.f16517m;
                        str = (String) this.f16516l;
                        Context context2 = (Context) this.f16515k;
                        C1136p c1136p2 = (C1136p) this.f16514j;
                        za.s.b(obj);
                        e5 = e6;
                        context = context2;
                        c1136p = c1136p2;
                        trackerEventKey2 = trackerEventKey4;
                        objC = obj;
                    }
                    if (((Boolean) objC).booleanValue()) {
                        k5.a = false;
                        Y3.a aVarW = c1136p.w();
                        String str2 = C1136p.f16488x;
                        kotlin.jvm.internal.t.e(str2, "TAG");
                        Y3.a.C0062a.b(aVarW, str2, "Bundler refresh failed", null, 4, null);
                    } else if (c1136p.C().b()) {
                        Context context3 = context;
                        C0161a c0161a = new C0161a(c1136p, trackerEventKey2, e5);
                        Context applicationContext = context3.getApplicationContext();
                        kotlin.jvm.internal.t.e(applicationContext, "context.applicationContext");
                        C1136p.L(c1136p, applicationContext, str, c0161a, null, 8, null);
                    } else {
                        InterfaceC1133m interfaceC1133mU = c1136p.u();
                        P p5 = P.Ready;
                        interfaceC1133mU.e(p5);
                        e5.a();
                        b4.n.a.a(c1136p.H(), trackerEventKey2, false, null, null, "oneidstate(" + p5 + ")", false, 44, null);
                        c1136p.u().f(null);
                    }
                    return za.G.a;
                    configData = (ConfigData) objA;
                    trackerEventKey = i5;
                } catch (Throwable unused) {
                    Y3.a aVarW2 = this.f16521q.w();
                    String str3 = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str3, "TAG");
                    Y3.a.C0062a.b(aVarW2, str3, "SCALP refresh failed", null, 4, null);
                    configData = null;
                    trackerEventKey = i5;
                }
                if (configData != null) {
                    C1136p c1136p3 = this.f16521q;
                    context = this.f16523s;
                    String str4 = this.f16524t;
                    e5 = this.f16525u;
                    TrackerEventKey trackerEventKey5 = this.f16522r;
                    kotlin.jvm.internal.K k6 = this.f16526v;
                    W wB2 = c1136p3.B();
                    this.f16514j = c1136p3;
                    this.f16515k = context;
                    this.f16516l = str4;
                    this.f16517m = e5;
                    this.f16518n = trackerEventKey5;
                    this.f16519o = k6;
                    this.f16520p = 2;
                    objC = wB2.c(trackerEventKey, configData, this);
                    if (objC != objF) {
                        c1136p = c1136p3;
                        str = str4;
                        trackerEventKey2 = trackerEventKey5;
                        k5 = k6;
                        if (((Boolean) objC).booleanValue()) {
                            k5.a = false;
                            Y3.a aVarW3 = c1136p.w();
                            String str5 = C1136p.f16488x;
                            kotlin.jvm.internal.t.e(str5, "TAG");
                            Y3.a.C0062a.b(aVarW3, str5, "Bundler refresh failed", null, 4, null);
                        } else if (c1136p.C().b()) {
                            Context context4 = context;
                            C0161a c0161a2 = new C0161a(c1136p, trackerEventKey2, e5);
                            Context applicationContext2 = context4.getApplicationContext();
                            kotlin.jvm.internal.t.e(applicationContext2, "context.applicationContext");
                            C1136p.L(c1136p, applicationContext2, str, c0161a2, null, 8, null);
                        } else {
                            InterfaceC1133m interfaceC1133mU2 = c1136p.u();
                            P p6 = P.Ready;
                            interfaceC1133mU2.e(p6);
                            e5.a();
                            b4.n.a.a(c1136p.H(), trackerEventKey2, false, null, null, "oneidstate(" + p6 + ")", false, 44, null);
                            c1136p.u().f(null);
                        }
                    }
                    return objF;
                }
                return za.G.a;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OneID.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$5", f = "OneID.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class C0162b extends kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.J, Ca.e<? super za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16530j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ C1136p f16531k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f16532l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f16533m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.K f16534n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0162b(C1136p c1136p, TrackerEventKey trackerEventKey, TrackerEventKey trackerEventKey2, kotlin.jvm.internal.K k5, Ca.e<? super C0162b> eVar) {
                super(2, eVar);
                this.f16531k = c1136p;
                this.f16532l = trackerEventKey;
                this.f16533m = trackerEventKey2;
                this.f16534n = k5;
            }

            public final Ca.e<za.G> create(Object obj, Ca.e<?> eVar) {
                return new C0162b(this.f16531k, this.f16532l, this.f16533m, this.f16534n, eVar);
            }

            public final Object invoke(Xa.J j5, Ca.e<? super za.G> eVar) {
                return create(j5, eVar).invokeSuspend(za.G.a);
            }

            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f16530j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.s.b(obj);
                Xa.a.C0048a.a(this.f16531k.q(), this.f16532l.getId(), this.f16531k.C().a(), this.f16531k.C().i(), null, 8, null);
                if (this.f16531k.q().c()) {
                    b4.k kVarH = this.f16531k.H().h(this.f16533m);
                    if (kVarH != null) {
                        b4.k.b(kVarH, null, null, "bundle(cached)", 3, null);
                    }
                    this.f16534n.a = W.a.a(this.f16531k.B(), this.f16532l, false, false, 6, null);
                } else {
                    b4.n.a.a(this.f16531k.H(), this.f16532l, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "missing(bundle)", false, 32, null);
                    this.f16534n.a = false;
                }
                this.f16531k.a0(this.f16534n.a);
                return za.G.a;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$b$c */
        /* JADX INFO: compiled from: OneID.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.OneID$Companion$initialize$1$6", f = "OneID.kt", l = {579, 593}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
        static final class c extends kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.J, Ca.e<? super za.G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f16535j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f16536k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ C1136p f16537l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f16538m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.K f16539n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C1136p c1136p, TrackerEventKey trackerEventKey, kotlin.jvm.internal.K k5, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f16537l = c1136p;
                this.f16538m = trackerEventKey;
                this.f16539n = k5;
            }

            public final Ca.e<za.G> create(Object obj, Ca.e<?> eVar) {
                return new c(this.f16537l, this.f16538m, this.f16539n, eVar);
            }

            public final Object invoke(Xa.J j5, Ca.e<? super za.G> eVar) {
                return create(j5, eVar).invokeSuspend(za.G.a);
            }

            public final Object invokeSuspend(Object obj) {
                ConfigData configData;
                kotlin.jvm.internal.K k5;
                boolean zBooleanValue;
                kotlin.jvm.internal.K k6;
                Object objF = Da.b.f();
                int i5 = this.f16536k;
                try {
                    if (i5 == 0) {
                        za.s.b(obj);
                        W wB = this.f16537l.B();
                        TrackerEventKey trackerEventKey = this.f16538m;
                        this.f16536k = 1;
                        obj = wB.a(trackerEventKey, this);
                        if (obj == objF) {
                        }
                        return objF;
                    }
                    if (i5 == 1) {
                        za.s.b(obj);
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k6 = (kotlin.jvm.internal.K) this.f16535j;
                        za.s.b(obj);
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    k5 = k6;
                    k5.a = zBooleanValue;
                    this.f16537l.a0(this.f16539n.a);
                    return za.G.a;
                    configData = (ConfigData) obj;
                } catch (Throwable th) {
                    Y3.a aVarW = this.f16537l.w();
                    String str = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str, "TAG");
                    aVarW.c(str, "SCALP refresh failed", th);
                    configData = null;
                }
                k5 = this.f16539n;
                if (configData != null) {
                    W wB2 = this.f16537l.B();
                    TrackerEventKey trackerEventKey2 = this.f16538m;
                    this.f16535j = k5;
                    this.f16536k = 2;
                    obj = wB2.c(trackerEventKey2, configData, this);
                    if (obj != objF) {
                        k6 = k5;
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        k5 = k6;
                    }
                    return objF;
                }
                zBooleanValue = false;
                k5.a = zBooleanValue;
                this.f16537l.a0(this.f16539n.a);
                return za.G.a;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        private final InterfaceC1121f b() {
            return (InterfaceC1121f) C1136p.f16486A.getValue();
        }

        private final void e(C1119d config, String country, E delegate, Context context, String externalRefreshToken, Q stateCallback) throws NotInitialized, PackageManager.NameNotFoundException {
            Profile profile;
            Token token$OneID_release;
            C1136p.f16489y = context.getApplicationContext();
            b().a(config);
            if (config.e().compareTo(d.DEBUG) >= 0 && c.PROD != config.getEnvironment()) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            C0717d.b();
            C1136p.f16490z = new C1136p(C0717d.a());
            C1136p c1136p = C1136p.f16490z;
            if (c1136p != null) {
                TrackerEventKey trackerEventKeyB = b4.n.a.b(c1136p.H(), null, b4.c.f13426Y, c1136p.E().get(), null, null, 25, null);
                c1136p.w().f(config.e());
                com.disney.id.android.lightbox.k kVarC = com.disney.id.android.lightbox.r.c(c1136p.z(), null, 1, null);
                if (kVarC == null) {
                    Y3.a aVarW = c1136p.w();
                    String str = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str, "TAG");
                    Y3.a.C0062a.b(aVarW, str, "Unable to get webView", null, 4, null);
                    kVarC = null;
                }
                c1136p.Z(kVarC);
                b4.n nVarH = c1136p.H();
                com.disney.id.android.lightbox.k oneIDWebView = c1136p.getOneIDWebView();
                nVarH.b(oneIDWebView != null ? oneIDWebView.getUserAgent() : null);
                c1136p.Y(delegate);
                c1136p.u().a(stateCallback);
                c1136p.u().e(P.Initializing);
                c1136p.u().f(trackerEventKeyB);
                c1136p.D().d(c1136p.sessionOwner);
                if (externalRefreshToken == null || externalRefreshToken.length() == 0) {
                    c1136p.D().a();
                    c1136p.V();
                } else {
                    c1136p.W(externalRefreshToken);
                }
                c1136p.C().k(country);
                String strA = X3.c.a.a(c1136p.A(), "uiVersion", null, 2, null);
                if (strA != null) {
                    c1136p.C().h(strA);
                }
                if (c1136p.C().getForceVersion() == null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    kotlin.jvm.internal.t.e(applicationInfo, "context.packageManager.g…                        )");
                    Y yC = c1136p.C();
                    Bundle bundle = applicationInfo.metaData;
                    yC.h(bundle != null ? bundle.getString("forceUIVersion") : null);
                }
                String strE = c1136p.C().getForceVersion();
                if (strE != null) {
                    Y3.a aVarW2 = c1136p.w();
                    String str2 = C1136p.f16488x;
                    kotlin.jvm.internal.t.e(str2, "TAG");
                    Y3.a.C0062a.b(aVarW2, str2, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
                    if (!kotlin.jvm.internal.t.a(strE, "v2") && !kotlin.jvm.internal.t.a(strE, "v4")) {
                        b4.n.a.a(c1136p.H(), trackerEventKeyB, false, OneIDError.INVALID_VALUE, null, "oneidstate(" + P.PermanentFailure + ")", false, 40, null);
                        c1136p.u().f(null);
                        throw new NotInitialized("forceUIVersion is an invalid value. Can only be \"v2\" or \"v4\"");
                    }
                }
                c1136p.H().d(c1136p.C().getForceVersion());
                com.disney.id.android.lightbox.k oneIDWebView2 = c1136p.getOneIDWebView();
                if (oneIDWebView2 != null) {
                    oneIDWebView2.setOwner(c1136p.webViewOwner);
                }
                Y3.a aVarW3 = c1136p.w();
                String str3 = C1136p.f16488x;
                kotlin.jvm.internal.t.e(str3, "TAG");
                Y3.a.C0062a.c(aVarW3, str3, "OneID SDK version: 4.10.3 231032019", null, 4, null);
                kotlin.jvm.internal.K k5 = new kotlin.jvm.internal.K();
                Guest guest = c1136p.s().get();
                if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && token$OneID_release.getRefreshToken() != null && c1136p.D().e()) {
                    c1136p.u().b(P.Renewing);
                    Profile profile2 = guest.getProfile();
                    String email = profile2 != null ? profile2.getEmail() : null;
                    c0.a.a(c1136p.D(), null, null, 3, null);
                    k5.a = true;
                    Xa.g.d(Xa.K.a(Xa.a0.c()), (Ca.i) null, (Xa.L) null, new a(c1136p, trackerEventKeyB, context, email, delegate, k5, null), 3, (Object) null);
                }
                kotlin.jvm.internal.K k6 = new kotlin.jvm.internal.K();
                k6.a = true;
                String ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
                String strD = c1136p.C().d(ageBand, c1136p.C().getForceVersion());
                if (strD != null) {
                    TrackerEventKey trackerEventKeyC = b4.n.a.c(c1136p.H(), trackerEventKeyB.getId(), b4.c.f13451q0, c1136p.E().get(), null, null, 24, null);
                    c1136p.C().j(strD, ageBand);
                    Xa.g.d(Xa.K.a(Xa.a0.c()), (Ca.i) null, (Xa.L) null, new C0162b(c1136p, trackerEventKeyC, trackerEventKeyB, k6, null), 3, (Object) null);
                } else if (k5.a) {
                    c1136p.a0(k6.a);
                } else {
                    Xa.g.d(Xa.K.a(Xa.a0.c()), (Ca.i) null, (Xa.L) null, new c(c1136p, trackerEventKeyB, k6, null), 3, (Object) null);
                }
                Y3.a aVarW4 = c1136p.w();
                String str4 = C1136p.f16488x;
                kotlin.jvm.internal.t.e(str4, "TAG");
                Y3.a.C0062a.c(aVarW4, str4, "OneID initialization COMPLETE, config/bundle retrieval may still be in progress, Guest login status is: " + (c1136p.D().g() ? "LOGGED-IN" : "NOT logged-in."), null, 4, null);
            }
        }

        public static /* synthetic */ void f(Companion companion, C1119d c1119d, E e5, Context context, String str, Q q5, int i5, Object obj) throws NotInitialized, PackageManager.NameNotFoundException {
            if ((i5 & 8) != 0) {
                str = null;
            }
            if ((i5 & 16) != 0) {
                q5 = null;
            }
            companion.d(c1119d, e5, context, str, q5);
        }

        public final Context a() throws NotInitialized {
            Context context = C1136p.f16489y;
            if (context != null) {
                return context;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Context");
        }

        public final InterfaceC1121f c() throws NotInitialized {
            if (b().b()) {
                return b();
            }
            throw new NotInitialized("OneID has not been initialized yet. No Config");
        }

        public final void d(C1119d config, E delegate, Context context, String refreshToken, Q stateCallback) throws NotInitialized, PackageManager.NameNotFoundException {
            kotlin.jvm.internal.t.f(config, "config");
            kotlin.jvm.internal.t.f(delegate, "delegate");
            kotlin.jvm.internal.t.f(context, "context");
            e(config, null, delegate, context, refreshToken, stateCallback);
        }

        public final C1136p g() throws NotInitialized {
            C1136p c1136p = C1136p.f16490z;
            if (c1136p != null) {
                return c1136p;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Instance");
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$c */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/p$c;", "", "", "env", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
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
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/p$d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getValue", "()I", "b", "c", "d", "e", "f", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum d {
        ERROR(0),
        WARN(1),
        INFO(2),
        DEBUG(3),
        TRACE(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int value;

        d(int i5) {
            this.value = i5;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$e */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/p$e;", "Lcom/disney/id/android/c0$b;", "<init>", "(Lcom/disney/id/android/p;)V", "Lorg/json/JSONObject;", "ppuData", "", "conversationId", "Lza/G;", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "", "", "ppus", "a", "(Ljava/util/List;)V", "Lcom/disney/id/android/OneIDError;", "error", "d", "(Lcom/disney/id/android/OneIDError;)V", "b", "()V", "", "Lcom/disney/id/android/p$g;", "Ljava/util/List;", "e", "()Ljava/util/List;", "setCallbackList", "callbackList", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    private final class e implements c0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private List<g> callbackList;

        public e() {
            List<g> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.t.e(listSynchronizedList, "synchronizedList(ArrayLi…<RefreshTokenCallback>())");
            this.callbackList = listSynchronizedList;
        }

        @Override // com.disney.id.android.c0.b
        public void a(List<Object> ppus) {
            kotlin.jvm.internal.t.f(ppus, "ppus");
            C1136p.this.t().a();
        }

        @Override // com.disney.id.android.c0.b
        public void b() {
            E delegate = C1136p.this.getDelegate();
            if (delegate != null) {
                delegate.a();
            }
        }

        @Override // com.disney.id.android.c0.b
        public void c(JSONObject ppuData, String conversationId) {
            if (ppuData != null) {
                C1136p.this.Q(ppuData, conversationId);
            }
            List<g> list = this.callbackList;
            C1136p c1136p = C1136p.this;
            synchronized (list) {
                try {
                    if (this.callbackList.isEmpty()) {
                        E delegate = c1136p.getDelegate();
                        if (delegate != null) {
                            delegate.c();
                            za.G g5 = za.G.a;
                        }
                    } else {
                        for (g gVar : this.callbackList) {
                            gVar.a();
                            this.callbackList.remove(gVar);
                        }
                        za.G g6 = za.G.a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.disney.id.android.c0.b
        public void d(OneIDError error) {
            List<g> list = this.callbackList;
            C1136p c1136p = C1136p.this;
            synchronized (list) {
                try {
                    if (this.callbackList.isEmpty()) {
                        E delegate = c1136p.getDelegate();
                        if (delegate != null) {
                            delegate.b();
                            za.G g5 = za.G.a;
                        }
                    } else {
                        for (g gVar : this.callbackList) {
                            gVar.b(error);
                            this.callbackList.remove(gVar);
                        }
                        za.G g6 = za.G.a;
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
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u0010\u0012\u0002\b\u0003\u0018\u00010\u0015R\u00060\u0000R\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/p$f;", "Lcom/disney/id/android/lightbox/k$d;", "<init>", "(Lcom/disney/id/android/p;)V", "Lcom/disney/id/android/v;", "T", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "Lza/G;", "a", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;)V", "b", "()V", "Lcom/disney/id/android/LightboxData;", "lightboxData", "c", "(Lcom/disney/id/android/LightboxData;)V", "Lcom/disney/id/android/p$f$a;", "Lcom/disney/id/android/p;", "Lcom/disney/id/android/p$f$a;", "pageLaunchData", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class f implements com.disney.id.android.lightbox.k.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private a<?> pageLaunchData;

        /* JADX INFO: renamed from: com.disney.id.android.p$f$a */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/p$f$a;", "Lcom/disney/id/android/v;", "T", "", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lcom/disney/id/android/u;", "callback", "Lcom/disney/id/android/c;", "callbackType", "<init>", "(Lcom/disney/id/android/p$f;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/u;Lcom/disney/id/android/c;)V", "a", "Lcom/disney/id/android/tracker/TrackerEventKey;", "c", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "b", "Lcom/disney/id/android/u;", "()Lcom/disney/id/android/u;", "Lcom/disney/id/android/c;", "()Lcom/disney/id/android/c;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        private final class a<T extends C1141v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final TrackerEventKey trackerEventKey;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final InterfaceC1140u<T> callback;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final EnumC1118c callbackType;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f16561d;

            public a(f fVar, TrackerEventKey trackerEventKey, InterfaceC1140u<T> interfaceC1140u, EnumC1118c enumC1118c) {
                kotlin.jvm.internal.t.f(trackerEventKey, "trackerEventKey");
                kotlin.jvm.internal.t.f(enumC1118c, "callbackType");
                this.f16561d = fVar;
                this.trackerEventKey = trackerEventKey;
                this.callback = interfaceC1140u;
                this.callbackType = enumC1118c;
            }

            public final InterfaceC1140u<T> a() {
                return this.callback;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final EnumC1118c getCallbackType() {
                return this.callbackType;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final TrackerEventKey getTrackerEventKey() {
                return this.trackerEventKey;
            }
        }

        /* JADX INFO: renamed from: com.disney.id.android.p$f$b */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16562a;

            static {
                int[] iArr = new int[EnumC1118c.values().length];
                try {
                    iArr[EnumC1118c.PROFILE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1118c.LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1118c.PPU.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC1118c.REGISTER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC1118c.EXPIRED_SESSION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC1118c.EMAIL_VERIFICATION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC1118c.NEWSLETTERS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f16562a = iArr;
            }
        }

        public f() {
        }

        public final <T extends C1141v> void a(TrackerEventKey trackerEventKey, InterfaceC1140u<T> callback, EnumC1118c callbackType) {
            kotlin.jvm.internal.t.f(trackerEventKey, "trackerEventKey");
            kotlin.jvm.internal.t.f(callbackType, "callbackType");
            this.pageLaunchData = new a<>(this, trackerEventKey, callback, callbackType);
        }

        @Override // com.disney.id.android.lightbox.k.d
        public void b() {
            TrackerEventKey trackerEventKey;
            b4.k kVarH;
            c0 c0VarD = C1136p.this.D();
            OptionalConfigs internalDefaultOptions = C1136p.this.getInternalDefaultOptions();
            a<?> aVar = this.pageLaunchData;
            String strC = null;
            if (aVar != null && (trackerEventKey = aVar.getTrackerEventKey()) != null && (kVarH = C1136p.this.H().h(trackerEventKey)) != null) {
                strC = kVarH.c();
            }
            c0VarD.f(internalDefaultOptions, strC);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.id.android.lightbox.k.d
        public void c(LightboxData lightboxData) throws NoWhenBranchMatchedException {
            InterfaceC1140u interfaceC1140u;
            TrackerEventKey trackerEventKey;
            b4.k kVarH;
            TrackerEventKey trackerEventKey2;
            kotlin.jvm.internal.t.f(lightboxData, "lightboxData");
            if (lightboxData.getCancelled()) {
                OneIDError oneIDError = lightboxData.getDidLogout() ? new OneIDError(OneIDError.USER_LOGGED_OUT, null, null, 6, null) : new OneIDError(OneIDError.USER_CANCELLED, null, null, 6, null);
                a<?> aVar = this.pageLaunchData;
                if (aVar != null && (trackerEventKey2 = aVar.getTrackerEventKey()) != null) {
                    C1136p c1136p = C1136p.this;
                    if (lightboxData.getDidLogout()) {
                        b4.n.a.a(c1136p.H(), trackerEventKey2, false, null, null, "guest(loggedOut)", false, 44, null);
                    } else {
                        b4.n.a.a(c1136p.H(), trackerEventKey2, false, null, null, "guest(cancelled)", false, 44, null);
                    }
                }
                a<?> aVar2 = this.pageLaunchData;
                if (aVar2 != null) {
                    switch (b.f16562a[aVar2.getCallbackType().ordinal()]) {
                        case 1:
                            InterfaceC1140u interfaceC1140uA = aVar2.a();
                            interfaceC1140u = interfaceC1140uA != null ? interfaceC1140uA : null;
                            if (interfaceC1140u != null) {
                                interfaceC1140u.b(new UpdateProfileCallbackData(false, oneIDError, null, null, Boolean.valueOf(lightboxData.getDidReauth()), 8, null));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            InterfaceC1140u interfaceC1140uA2 = aVar2.a();
                            interfaceC1140u = interfaceC1140uA2 != null ? interfaceC1140uA2 : null;
                            if (interfaceC1140u != null) {
                                interfaceC1140u.b(new GuestCallbackData(false, oneIDError, null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1140u interfaceC1140uA3 = aVar2.a();
                            interfaceC1140u = interfaceC1140uA3 != null ? interfaceC1140uA3 : null;
                            if (interfaceC1140u != null) {
                                interfaceC1140u.b(new EmailVerificationCallbackData(false, oneIDError));
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            }
            C1136p.this.D().a();
            Guest guest = C1136p.this.s().get();
            C1136p c1136p2 = C1136p.this;
            NewslettersResult newslettersResult = lightboxData.getNewslettersResult();
            String emailVerificationErrorCode = lightboxData.getEmailVerificationErrorCode();
            a<?> aVar3 = this.pageLaunchData;
            boolean zJ = c1136p2.J(guest, newslettersResult, emailVerificationErrorCode, aVar3 != null ? aVar3.getCallbackType() : null);
            a<?> aVar4 = this.pageLaunchData;
            if (aVar4 != null && (trackerEventKey = aVar4.getTrackerEventKey()) != null) {
                b4.n nVarH = C1136p.this.H();
                if (!zJ && (kVarH = nVarH.h(trackerEventKey)) != null) {
                    kVarH.a(null, null, "guest(invalid)");
                }
                b4.n.a.a(nVarH, trackerEventKey, false, null, null, null, false, 62, null);
            }
            if (zJ) {
                a<?> aVar5 = this.pageLaunchData;
                if (aVar5 != null) {
                    switch (b.f16562a[aVar5.getCallbackType().ordinal()]) {
                        case 1:
                            InterfaceC1140u interfaceC1140uA4 = aVar5.a();
                            interfaceC1140u = interfaceC1140uA4 != null ? interfaceC1140uA4 : null;
                            if (interfaceC1140u != null) {
                                interfaceC1140u.a(new UpdateProfileCallbackData(true, null, guest, lightboxData.getUpdateProfileDelta(), Boolean.valueOf(lightboxData.getDidReauth())));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            InterfaceC1140u interfaceC1140uA5 = aVar5.a();
                            interfaceC1140u = interfaceC1140uA5 != null ? interfaceC1140uA5 : null;
                            if (interfaceC1140u != null) {
                                interfaceC1140u.a(new GuestCallbackData(true, null, guest, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1140u interfaceC1140uA6 = aVar5.a();
                            if (interfaceC1140uA6 == null) {
                                interfaceC1140uA6 = null;
                            }
                            if (interfaceC1140uA6 != null) {
                                interfaceC1140uA6.a(new EmailVerificationCallbackData(true, null));
                                return;
                            }
                            return;
                        case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1140u interfaceC1140uA7 = aVar5.a();
                            if (interfaceC1140uA7 == null) {
                                interfaceC1140uA7 = null;
                            }
                            if (interfaceC1140uA7 != null) {
                                interfaceC1140uA7.a(new NewslettersCallbackData(true, null, lightboxData.getNewslettersResult()));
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
                C1136p c1136p3 = C1136p.this;
                switch (b.f16562a[aVar6.getCallbackType().ordinal()]) {
                    case 1:
                        InterfaceC1140u interfaceC1140uA8 = aVar6.a();
                        if (interfaceC1140uA8 == null) {
                            interfaceC1140uA8 = null;
                        }
                        if (interfaceC1140uA8 != null) {
                            a<?> aVar7 = this.pageLaunchData;
                            interfaceC1140uA8.b(new UpdateProfileCallbackData(false, C1136p.o(c1136p3, aVar7 != null ? aVar7.getTrackerEventKey() : null, false, 2, null), null, null, Boolean.valueOf(lightboxData.getDidReauth()), 8, null));
                            return;
                        }
                        return;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        InterfaceC1140u interfaceC1140uA9 = aVar6.a();
                        if (interfaceC1140uA9 == null) {
                            interfaceC1140uA9 = null;
                        }
                        if (interfaceC1140uA9 != null) {
                            a<?> aVar8 = this.pageLaunchData;
                            interfaceC1140uA9.b(new GuestCallbackData(false, C1136p.o(c1136p3, aVar8 != null ? aVar8.getTrackerEventKey() : null, false, 2, null), null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                            return;
                        }
                        return;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        Y3.a aVarW = c1136p3.w();
                        String str = C1136p.f16488x;
                        kotlin.jvm.internal.t.e(str, "TAG");
                        aVarW.e(str, "Email Verification Error", new Throwable());
                        String emailVerificationErrorCode2 = lightboxData.getEmailVerificationErrorCode();
                        b4.n.a.a(c1136p3.H(), aVar6.getTrackerEventKey(), false, "EMAIL_VERIFY_ERROR", "FAILURE_BY_DESIGN", "errorcode(" + emailVerificationErrorCode2 + ")", false, 32, null);
                        OneIDError oneIDError2 = new OneIDError(OneIDError.EMAIL_VERIFICATION_FAILURE, String.valueOf(emailVerificationErrorCode2), null, 4, null);
                        InterfaceC1140u interfaceC1140uA10 = aVar6.a();
                        interfaceC1140u = interfaceC1140uA10 != null ? interfaceC1140uA10 : null;
                        if (interfaceC1140u != null) {
                            interfaceC1140u.b(new EmailVerificationCallbackData(false, oneIDError2));
                            return;
                        }
                        return;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        Y3.a aVarW2 = c1136p3.w();
                        String str2 = C1136p.f16488x;
                        kotlin.jvm.internal.t.e(str2, "TAG");
                        aVarW2.e(str2, "The client config does not contain the provided promotion id", new Throwable());
                        b4.n.a.a(c1136p3.H(), aVar6.getTrackerEventKey(), false, OneIDError.INVALID_PROMOTION_ID, "FAILURE_BY_DESIGN", "mismatch(promotionid)", false, 32, null);
                        OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_PROMOTION_ID, "The client config does not contain the provided promotion id", null, 4, null);
                        InterfaceC1140u interfaceC1140uA11 = aVar6.a();
                        if (interfaceC1140uA11 == null) {
                            interfaceC1140uA11 = null;
                        }
                        if (interfaceC1140uA11 != null) {
                            interfaceC1140uA11.b(new NewslettersCallbackData(false, oneIDError3, null));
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
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/p$g;", "", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface g {
        void a();

        void b(OneIDError error);
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$h */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16563a;

        static {
            int[] iArr = new int[EnumC1118c.values().length];
            try {
                iArr[EnumC1118c.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1118c.PPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1118c.REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1118c.EXPIRED_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1118c.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1118c.NEWSLETTERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1118c.EMAIL_VERIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f16563a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$i */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$i", "Lcom/disney/id/android/p$g;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class i implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WeakReference<InterfaceC1140u<TokenCallbackData>> f16565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16567d;

        i(WeakReference<InterfaceC1140u<TokenCallbackData>> weakReference, TrackerEventKey trackerEventKey, boolean z4) {
            this.f16565b = weakReference;
            this.f16566c = trackerEventKey;
            this.f16567d = z4;
        }

        @Override // com.disney.id.android.C1136p.g
        public void a() {
            InterfaceC1140u interfaceC1140u = (InterfaceC1140u) C1136p.this.X(this.f16565b, this.f16566c, this.f16567d);
            if (interfaceC1140u != null) {
                Guest guest = C1136p.this.s().get();
                if (guest == null) {
                    interfaceC1140u.b(new TokenCallbackData(null, false, C1136p.o(C1136p.this, this.f16566c, false, 2, null)));
                    return;
                }
                b4.n.a.a(C1136p.this.H(), this.f16566c, false, null, null, null, this.f16567d, 30, null);
                Token token$OneID_release = guest.getToken$OneID_release();
                interfaceC1140u.a(new TokenCallbackData(token$OneID_release != null ? token$OneID_release.exposedCopy$OneID_release() : null, true, null, 4, null));
            }
        }

        @Override // com.disney.id.android.C1136p.g
        public void b(OneIDError error) {
            b4.k kVarH;
            Throwable throwable;
            InterfaceC1140u interfaceC1140u = (InterfaceC1140u) C1136p.this.X(this.f16565b, this.f16566c, this.f16567d);
            if (interfaceC1140u != null) {
                Y3.a aVarW = C1136p.this.w();
                String str = C1136p.f16488x;
                kotlin.jvm.internal.t.e(str, "TAG");
                Y3.a.C0062a.a(aVarW, str, "getToken failed; invoking callback", null, 4, null);
                if (kotlin.jvm.internal.t.a((error == null || (throwable = error.getThrowable()) == null) ? null : throwable.getLocalizedMessage(), "timeout") && (kVarH = C1136p.this.H().h(this.f16566c)) != null) {
                    kVarH.a(null, OneIDError.TIMED_OUT, null);
                }
                b4.n.a.a(C1136p.this.H(), this.f16566c, false, null, null, null, this.f16567d, 30, null);
                interfaceC1140u.b(new TokenCallbackData(null, false, error));
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$j */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "it", "Lza/G;", "a", "(Landroid/content/Context;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class j extends kotlin.jvm.internal.v implements Ka.l<Context, za.G> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.disney.id.android.lightbox.k.b f16569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16570c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(com.disney.id.android.lightbox.k.b bVar, TrackerEventKey trackerEventKey) {
            super(1);
            this.f16569b = bVar;
            this.f16570c = trackerEventKey;
        }

        public final void a(Context context) {
            kotlin.jvm.internal.t.f(context, "it");
            C1136p c1136p = C1136p.this;
            C1136p.P(c1136p, context, this.f16569b, c1136p.getInternalDefaultOptions(), this.f16570c, null, EnumC1118c.PPU, null, 64, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Context) obj);
            return za.G.a;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$k */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$k", "Lcom/disney/id/android/p$g;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class k implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16572b;

        /* JADX INFO: renamed from: com.disney.id.android.p$k$a */
        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/p$k$a", "Lcom/disney/id/android/c0$c;", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        public static final class a implements c0.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1136p f16573a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TrackerEventKey f16574b;

            a(C1136p c1136p, TrackerEventKey trackerEventKey) {
                this.f16573a = c1136p;
                this.f16574b = trackerEventKey;
            }

            @Override // com.disney.id.android.c0.c
            public void a() {
                Y3.a aVarW = this.f16573a.w();
                String str = C1136p.f16488x;
                kotlin.jvm.internal.t.e(str, "TAG");
                Y3.a.C0062a.a(aVarW, str, "getGuest completed successfully", null, 4, null);
                this.f16573a.s().d();
                E delegate = this.f16573a.getDelegate();
                if (delegate != null) {
                    delegate.c();
                }
                b4.n.a.a(this.f16573a.H(), this.f16574b, false, null, null, null, false, 62, null);
            }

            @Override // com.disney.id.android.c0.c
            public void b(OneIDError error) {
                kotlin.jvm.internal.t.f(error, "error");
                Y3.a aVarW = this.f16573a.w();
                String str = C1136p.f16488x;
                kotlin.jvm.internal.t.e(str, "TAG");
                Y3.a.C0062a.a(aVarW, str, "getGuest failed", null, 4, null);
                this.f16573a.s().d();
                E delegate = this.f16573a.getDelegate();
                if (delegate != null) {
                    delegate.b();
                }
                b4.k kVarH = this.f16573a.H().h(this.f16574b);
                if (kVarH != null) {
                    kVarH.a(error.getCode(), "SERVICE_INTERACTION_ERROR", null);
                }
                b4.n.a.a(this.f16573a.H(), this.f16574b, false, null, null, null, false, 62, null);
            }
        }

        k(TrackerEventKey trackerEventKey) {
            this.f16572b = trackerEventKey;
        }

        @Override // com.disney.id.android.C1136p.g
        public void a() {
            q6.m mVarH;
            q6.k kVarY;
            String strJ;
            a aVar = new a(C1136p.this, this.f16572b);
            q6.k kVarE = C1136p.this.s().getTransientToken();
            if (kVarE != null && (mVarH = kVarE.h()) != null && (kVarY = mVarH.y("swid")) != null && (strJ = kVarY.j()) != null) {
                C1136p c1136p = C1136p.this;
                TrackerEventKey trackerEventKey = this.f16572b;
                c1136p.E().b(strJ);
                c0 c0VarD = c1136p.D();
                b4.k kVarH = c1136p.H().h(trackerEventKey);
                c0VarD.c(aVar, null, kVarH != null ? kVarH.c() : null);
                return;
            }
            C1136p c1136p2 = C1136p.this;
            TrackerEventKey trackerEventKey2 = this.f16572b;
            Y3.a aVarW = c1136p2.w();
            String str = C1136p.f16488x;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarW, str, "Unable to extract swid from refreshToken callback", null, 4, null);
            c1136p2.s().d();
            E delegate = c1136p2.getDelegate();
            if (delegate != null) {
                delegate.b();
            }
            b4.k kVarH2 = c1136p2.H().h(trackerEventKey2);
            if (kVarH2 != null) {
                kVarH2.a(null, OneIDError.UNKNOWN, null);
            }
            b4.n.a.a(c1136p2.H(), trackerEventKey2, false, null, null, null, false, 62, null);
        }

        @Override // com.disney.id.android.C1136p.g
        public void b(OneIDError error) {
            Y3.a aVarW = C1136p.this.w();
            String str = C1136p.f16488x;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.d(aVarW, str, "refreshToken with externalToken failed", null, 4, null);
            C1136p.this.s().d();
            E delegate = C1136p.this.getDelegate();
            if (delegate != null) {
                delegate.b();
            }
            b4.k kVarH = C1136p.this.H().h(this.f16572b);
            if (kVarH != null) {
                kVarH.a(error != null ? error.getCode() : null, "SERVICE_INTERACTION_ERROR", null);
            }
            b4.n.a.a(C1136p.this.H(), this.f16572b, false, null, null, null, false, 62, null);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.p$l */
    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "it", "Lza/G;", "a", "(Landroid/content/Context;)V"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class l extends kotlin.jvm.internal.v implements Ka.l<Context, za.G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p019d2.q f16575a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(p019d2.q qVar) {
            super(1);
            this.f16575a = qVar;
        }

        public final void a(Context context) {
            kotlin.jvm.internal.t.f(context, "it");
            p019d2.v.g(context).d("com.oneid.scalpPeriodicWorker", p019d2.d.REPLACE, this.f16575a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Context) obj);
            return za.G.a;
        }
    }

    public C1136p(InterfaceC0716c interfaceC0716c) {
        kotlin.jvm.internal.t.f(interfaceC0716c, "oneidComponent");
        interfaceC0716c.p(this);
        this.sessionOwner = new e();
        this.webViewOwner = new f();
    }

    public static /* synthetic */ void G(C1136p c1136p, InterfaceC1140u interfaceC1140u, OptionalConfigs optionalConfigs, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            optionalConfigs = null;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        c1136p.F(interfaceC1140u, optionalConfigs, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean J(Guest guest, NewslettersResult newslettersResult, String emailVerificationErrorCode, EnumC1118c callbackType) {
        if (EnumC1118c.PROFILE == callbackType || EnumC1118c.LOGIN == callbackType || EnumC1118c.PPU == callbackType || (EnumC1118c.REGISTER == callbackType && guest != null)) {
            return true;
        }
        if (EnumC1118c.NEWSLETTERS != callbackType || newslettersResult == null) {
            return (EnumC1118c.EMAIL_VERIFICATION == callbackType && emailVerificationErrorCode == null) || EnumC1118c.EXPIRED_SESSION == callbackType;
        }
        return true;
    }

    private final void K(Context activityContext, String guestEmail, InterfaceC1140u<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        O(activityContext, com.disney.id.android.lightbox.k.b.EXPIRED_SESSION, optionalConfigs3, b4.n.a.b(H(), null, b4.c.f13427Z, E().get(), null, optionalConfigs3, 9, null), callback, EnumC1118c.EXPIRED_SESSION, new JSONObject().put("email", guestEmail));
    }

    static /* synthetic */ void L(C1136p c1136p, Context context, String str, InterfaceC1140u interfaceC1140u, OptionalConfigs optionalConfigs, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            optionalConfigs = null;
        }
        c1136p.K(context, str, interfaceC1140u, optionalConfigs);
    }

    public static /* synthetic */ void N(C1136p c1136p, Context context, String str, InterfaceC1140u interfaceC1140u, OptionalConfigs optionalConfigs, int i5, Object obj) throws JSONException {
        if ((i5 & 2) != 0) {
            str = null;
        }
        if ((i5 & 8) != 0) {
            optionalConfigs = null;
        }
        c1136p.M(context, str, interfaceC1140u, optionalConfigs);
    }

    private final <T extends C1141v> void O(Context context, com.disney.id.android.lightbox.k.b page, OptionalConfigs mergedOptionalConfigs, TrackerEventKey trackerEventKey, InterfaceC1140u<T> callback, EnumC1118c callbackType, JSONObject params) {
        if (!r().b()) {
            Y3.a aVarW = w();
            String str = f16488x;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.d(aVarW, str, "No connectivity when attempting to launch OneID UI", null, 4, null);
            b4.n.a.a(H(), trackerEventKey, false, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, false, 48, null);
            OneIDError oneIDError = new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null);
            switch (h.f16563a[callbackType.ordinal()]) {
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
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (callback != null) {
                        callback.b(new NewslettersCallbackData(false, oneIDError, null, 4, null));
                        return;
                    }
                    return;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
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
            b4.k kVarH = H().h(trackerEventKey);
            com.disney.id.android.lightbox.k kVarB = rVarZ.b(kVarH != null ? kVarH.c() : null);
            if (kVarB == null) {
                Y3.a aVarW2 = w();
                String str2 = f16488x;
                kotlin.jvm.internal.t.e(str2, "TAG");
                Y3.a.C0062a.b(aVarW2, str2, "Unable to get webView", null, 4, null);
                kVarB = null;
            }
            this.oneIDWebView = kVarB;
            if (kVarB == null) {
                OneIDError oneIDError2 = new OneIDError(OneIDError.INVALID_STATE, "Webview not available", null, 4, null);
                switch (h.f16563a[callbackType.ordinal()]) {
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
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (callback != null) {
                            callback.b(new NewslettersCallbackData(false, oneIDError2, null, 4, null));
                            return;
                        }
                        return;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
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
                    Y3.a aVarW3 = w();
                    String str3 = f16488x;
                    kotlin.jvm.internal.t.e(str3, "TAG");
                    Y3.a.C0062a.d(aVarW3, str3, "LightboxActivity already in use. Ensure the launch of email verification post-login is done outside of any callbacks.", null, 4, null);
                    b4.n.a.a(H(), trackerEventKey, false, "LIGHTBOX_ALREADY_IN_USE", "FAILURE_BY_DESIGN", null, false, 48, null);
                    OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_STATE, "LightboxActivity already in use. Ensure the launch of email verification post-login is done outside of any callbacks.", null, 4, null);
                    switch (h.f16563a[callbackType.ordinal()]) {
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
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (callback != null) {
                                callback.b(new NewslettersCallbackData(false, oneIDError3, null, 4, null));
                            }
                            break;
                        case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (callback != null) {
                                callback.b(new EmailVerificationCallbackData(false, oneIDError3));
                            }
                            break;
                    }
                    return;
                }
                aVar.c(true);
                za.G g5 = za.G.a;
                this.webViewOwner.a(trackerEventKey, callback, callbackType);
                if (params != null) {
                    page.j(params);
                }
                page.k(mergedOptionalConfigs);
                Intent intent = new Intent(context, (Class<?>) LightboxActivity.class);
                intent.putExtra("page", page);
                OptionalConfigs optionalConfigsG = page.getOptionalConfigs();
                if (optionalConfigsG != null) {
                    intent.putExtra("optionalConfigs", optionalConfigsG.g().toString());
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
                    String strA = new c4.a().a(intent.getFlags());
                    Y3.a aVarW4 = w();
                    String str4 = f16488x;
                    kotlin.jvm.internal.t.e(str4, "TAG");
                    Y3.a.C0062a.a(aVarW4, str4, "added activity flags " + strA, null, 4, null);
                    b4.k kVarH2 = H().h(trackerEventKey);
                    if (kVarH2 != null) {
                        b4.k.b(kVarH2, null, null, "overrideActivityFlags(" + overrideActivityFlagValue + "), flagNames(" + strA + ")", 3, null);
                    }
                } else {
                    intent.addFlags(268435456);
                    Y3.a aVarW5 = w();
                    String str5 = f16488x;
                    kotlin.jvm.internal.t.e(str5, "TAG");
                    Y3.a.C0062a.a(aVarW5, str5, "activity flag new task", null, 4, null);
                }
                context.startActivity(intent);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* synthetic */ void P(C1136p c1136p, Context context, com.disney.id.android.lightbox.k.b bVar, OptionalConfigs optionalConfigs, TrackerEventKey trackerEventKey, InterfaceC1140u interfaceC1140u, EnumC1118c enumC1118c, JSONObject jSONObject, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            optionalConfigs = null;
        }
        if ((i5 & 64) != 0) {
            jSONObject = null;
        }
        c1136p.O(context, bVar, optionalConfigs, trackerEventKey, interfaceC1140u, enumC1118c, jSONObject);
    }

    public static /* synthetic */ void S(C1136p c1136p, Context context, InterfaceC1140u interfaceC1140u, OptionalConfigs optionalConfigs, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            optionalConfigs = null;
        }
        c1136p.R(context, interfaceC1140u, optionalConfigs);
    }

    public static /* synthetic */ void U(C1136p c1136p, OptionalConfigs optionalConfigs, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            optionalConfigs = null;
        }
        c1136p.T(optionalConfigs);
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
        TrackerEventKey trackerEventKeyB = b4.n.a.b(H(), null, b4.c.f13447o0, E().get(), null, null, 25, null);
        b4.k kVarH = H().h(trackerEventKeyB);
        String strC = kVarH != null ? kVarH.c() : null;
        s().f(refreshToken);
        c0.a.a(D(), null, strC, 1, null);
        this.sessionOwner.e().add(new k(trackerEventKeyB));
        D().h(0L, strC, "source(reloadGuest)");
    }

    private final void l(TrackerEventKey trackerEventKey, Ka.l<? super Context, za.G> block) {
        Context context = f16489y;
        if (context != null) {
            block.invoke(context);
            return;
        }
        Y3.a aVarW = w();
        String str = f16488x;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.e(aVarW, str, "No appContext", null, 4, null);
        if (trackerEventKey != null) {
            b4.n.a.a(H(), trackerEventKey, true, null, "CLIENT_FAILURE", "missing(appContext)", false, 36, null);
        }
    }

    static /* synthetic */ void m(C1136p c1136p, TrackerEventKey trackerEventKey, Ka.l lVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            trackerEventKey = null;
        }
        c1136p.l(trackerEventKey, lVar);
    }

    public static /* synthetic */ OneIDError o(C1136p c1136p, TrackerEventKey trackerEventKey, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return c1136p.n(trackerEventKey, z4);
    }

    public final X3.c A() {
        X3.c cVar = this.oneIdStorage;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.t.w("oneIdStorage");
        return null;
    }

    public final W B() {
        W w4 = this.scalpBundleDownloader;
        if (w4 != null) {
            return w4;
        }
        kotlin.jvm.internal.t.w("scalpBundleDownloader");
        return null;
    }

    public final Y C() {
        Y y4 = this.scalpController;
        if (y4 != null) {
            return y4;
        }
        kotlin.jvm.internal.t.w("scalpController");
        return null;
    }

    public final c0 D() {
        c0 c0Var = this.session;
        if (c0Var != null) {
            return c0Var;
        }
        kotlin.jvm.internal.t.w("session");
        return null;
    }

    public final Z E() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final void F(InterfaceC1140u<TokenCallbackData> callback, OptionalConfigs optionalConfigs, boolean serverUpdate) {
        Token token$OneID_release;
        OptionalConfigs optionalConfigsF;
        kotlin.jvm.internal.t.f(callback, "callback");
        Y3.a aVarW = w();
        String str = f16488x;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarW, str, "getToken // serverUpdate = " + serverUpdate, null, 4, null);
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        TrackerEventKey trackerEventKeyB = b4.n.a.b(H(), null, b4.c.f13446o, E().get(), null, (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF, 9, null);
        b4.k kVarH = H().h(trackerEventKeyB);
        if (kVarH != null) {
            kotlin.jvm.internal.U u4 = kotlin.jvm.internal.U.a;
            String str2 = String.format("serverUpdate(%b)", Arrays.copyOf(new Object[]{Boolean.valueOf(serverUpdate)}, 1));
            kotlin.jvm.internal.t.e(str2, "format(format, *args)");
            kVarH.a(null, null, str2);
        }
        if (!D().g()) {
            Y3.a aVarW2 = w();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarW2, str, "getToken failed - Not logged in", null, 4, null);
            b4.n.a.a(H(), trackerEventKeyB, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, serverUpdate, 16, null);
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
                    Y3.a aVarW3 = w();
                    kotlin.jvm.internal.t.e(str, "TAG");
                    Y3.a.C0062a.a(aVarW3, str, "getToken complete with local token", null, 4, null);
                    b4.n.a.a(H(), trackerEventKeyB, false, null, null, null, false, 62, null);
                    callback.a(new TokenCallbackData(token$OneID_release.exposedCopy$OneID_release(), true, null, 4, null));
                    return;
                }
            }
            Y3.a aVarW4 = w();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(aVarW4, str, "getToken going to server", null, 4, null);
        }
        this.sessionOwner.e().add(new i(new WeakReference(callback), r18, serverUpdate));
        c0 c0VarD = D();
        b4.k kVarH2 = H().h(trackerEventKeyB);
        c0VarD.h(0L, kVarH2 != null ? kVarH2.c() : null, "source(getToken)");
    }

    public final b4.n H() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    public final boolean I() {
        boolean zG = D().g();
        b4.n.a.d(H(), null, false, b4.c.f13438k, E().get(), null, null, null, null, false, 499, null);
        return zG;
    }

    public final void M(Context activityContext, String loginValue, InterfaceC1140u<GuestCallbackData> callback, OptionalConfigs optionalConfigs) throws JSONException {
        OptionalConfigs optionalConfigsF;
        kotlin.jvm.internal.t.f(activityContext, "activityContext");
        kotlin.jvm.internal.t.f(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        b4.n nVarH = H();
        b4.c cVar = b4.c.f13460v;
        String str = E().get();
        kotlin.jvm.internal.U u4 = kotlin.jvm.internal.U.a;
        String str2 = String.format("loginvalueprovided(%s)", Arrays.copyOf(new Object[]{(loginValue == null || loginValue.length() == 0) ? "false" : "true"}, 1));
        kotlin.jvm.internal.t.e(str2, "format(format, *args)");
        OptionalConfigs optionalConfigs4 = optionalConfigs3;
        TrackerEventKey trackerEventKeyB = b4.n.a.b(nVarH, null, cVar, str, str2, optionalConfigs4, 1, null);
        c0 c0VarD = D();
        b4.k kVarH = H().h(trackerEventKeyB);
        JSONObject jSONObjectPut = null;
        c0VarD.f(optionalConfigs4, kVarH != null ? kVarH.c() : null);
        com.disney.id.android.lightbox.k.b bVar = com.disney.id.android.lightbox.k.b.IDENTITYFLOW;
        bVar.j(null);
        if (loginValue != null && loginValue.length() > 0) {
            jSONObjectPut = new JSONObject().put("loginValue", loginValue);
        }
        O(activityContext, bVar, optionalConfigs4, trackerEventKeyB, callback, EnumC1118c.LOGIN, jSONObjectPut);
    }

    public final void Q(JSONObject params, String conversationId) {
        kotlin.jvm.internal.t.f(params, "params");
        TrackerEventKey trackerEventKeyB = b4.n.a.b(H(), conversationId, b4.c.f13435i0, E().get(), null, null, 24, null);
        com.disney.id.android.lightbox.k.b bVar = com.disney.id.android.lightbox.k.b.PPU;
        bVar.j(params);
        l(trackerEventKeyB, new j(bVar, trackerEventKeyB));
    }

    public final void R(Context activityContext, InterfaceC1140u<UpdateProfileCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        kotlin.jvm.internal.t.f(activityContext, "activityContext");
        kotlin.jvm.internal.t.f(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = optionalConfigs;
        if (optionalConfigs2 != null && (optionalConfigsF = optionalConfigs2.f(optionalConfigs3)) != null) {
            optionalConfigs3 = optionalConfigsF;
        }
        TrackerEventKey trackerEventKeyB = b4.n.a.b(H(), null, b4.c.f13466y, E().get(), null, optionalConfigs3, 9, null);
        if (D().g()) {
            P(this, activityContext, com.disney.id.android.lightbox.k.b.UPDATE_PROFILE, optionalConfigs3, trackerEventKeyB, callback, EnumC1118c.PROFILE, null, 64, null);
            return;
        }
        Y3.a aVarW = w();
        String str = f16488x;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.b(aVarW, str, "Trying to launch profile when user is not logged in", null, 4, null);
        b4.n.a.a(H(), trackerEventKeyB, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, false, 48, null);
        boolean z4 = false;
        callback.b(new UpdateProfileCallbackData(z4, new OneIDError(OneIDError.NOT_LOGGED_IN, "Trying to launch profile when user is not logged in", null, 4, null), null, null, null, 28, null));
    }

    public final void T(OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsF;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsF = optionalConfigs2.f(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsF;
        TrackerEventKey trackerEventKeyB = b4.n.a.b(H(), null, b4.c.f13406C, E().get(), null, optionalConfigs3, 9, null);
        c0 c0VarD = D();
        b4.k kVarH = H().h(trackerEventKeyB);
        c0VarD.f(optionalConfigs3, kVarH != null ? kVarH.c() : null);
        b4.n.a.a(H(), trackerEventKeyB, false, null, null, null, false, 62, null);
    }

    public final <T> T X(WeakReference<T> weakRef, TrackerEventKey trackerEventKey, boolean disableThrottling) {
        kotlin.jvm.internal.t.f(weakRef, "weakRef");
        kotlin.jvm.internal.t.f(trackerEventKey, "trackerEventKey");
        T t5 = weakRef.get();
        if (t5 == null) {
            Y3.a aVarW = w();
            String str = f16488x;
            kotlin.jvm.internal.t.e(str, "TAG");
            aVarW.b(str, "Callback missing", new Throwable());
            H().g(trackerEventKey, false, "WEAK_REFERENCE_MISSING", "FAILURE_BY_DESIGN", "missing(Callback)", disableThrottling);
        }
        return t5;
    }

    public final void Y(E e5) {
        b4.n.a.d(H(), null, false, b4.c.f13414G, E().get(), null, null, null, null, false, 499, null);
        this.delegate = e5;
    }

    public final void Z(com.disney.id.android.lightbox.k kVar) {
        this.oneIDWebView = kVar;
    }

    public final void a0(boolean delay) {
        p019d2.b bVarA = new d2.b.a().b(p019d2.m.CONNECTED).a();
        kotlin.jvm.internal.t.e(bVarA, "Builder()\n            .s…TED)\n            .build()");
        TimeUnit timeUnit = TimeUnit.MINUTES;
        d2.q.a aVarE = new d2.q.a(PeriodicSCALPBundlerWorker.class, 15L, timeUnit).e(bVarA);
        kotlin.jvm.internal.t.e(aVarE, "PeriodicWorkRequestBuild…tConstraints(constraints)");
        d2.q.a aVar = aVarE;
        if (delay) {
            aVar.f(15L, timeUnit);
        }
        p019d2.q qVarB = aVar.b();
        kotlin.jvm.internal.t.e(qVarB, "requestBuilder.build()");
        m(this, null, new l(qVarB), 1, null);
    }

    public final OneIDError n(TrackerEventKey trackerEventKey, boolean disableThrottling) {
        Y3.a aVarW = w();
        String str = f16488x;
        kotlin.jvm.internal.t.e(str, "TAG");
        aVarW.e(str, "Guest Handler not populated with Guest object", new Throwable());
        if (trackerEventKey != null) {
            H().g(trackerEventKey, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(guest)", disableThrottling);
        }
        return new OneIDError(OneIDError.GUEST_MISSING, "Guest Handler not populated with Guest object", null, 4, null);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final E getDelegate() {
        return this.delegate;
    }

    public final Xa.a q() {
        Xa.a aVar = this.bundler;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("bundler");
        return null;
    }

    public final InterfaceC1123h r() {
        InterfaceC1123h interfaceC1123h = this.connectivity;
        if (interfaceC1123h != null) {
            return interfaceC1123h;
        }
        kotlin.jvm.internal.t.w("connectivity");
        return null;
    }

    public final InterfaceC1126k s() {
        InterfaceC1126k interfaceC1126k = this.guestHandler;
        if (interfaceC1126k != null) {
            return interfaceC1126k;
        }
        kotlin.jvm.internal.t.w("guestHandler");
        return null;
    }

    public final InterfaceC1127l t() {
        InterfaceC1127l interfaceC1127l = this.headlessListenerHolder;
        if (interfaceC1127l != null) {
            return interfaceC1127l;
        }
        kotlin.jvm.internal.t.w("headlessListenerHolder");
        return null;
    }

    public final InterfaceC1133m u() {
        InterfaceC1133m interfaceC1133m = this.initializationCallbackHolder;
        if (interfaceC1133m != null) {
            return interfaceC1133m;
        }
        kotlin.jvm.internal.t.w("initializationCallbackHolder");
        return null;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final OptionalConfigs getInternalDefaultOptions() {
        return this.internalDefaultOptions;
    }

    public final Y3.a w() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final InterfaceC1134n x() {
        InterfaceC1134n interfaceC1134n = this.migrationHandler;
        if (interfaceC1134n != null) {
            return interfaceC1134n;
        }
        kotlin.jvm.internal.t.w("migrationHandler");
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
        kotlin.jvm.internal.t.w("oneIDWebViewFactory");
        return null;
    }
}
