package com.disney.id.android.lightbox;

import V3.C0717d;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.NewslettersResult;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.Y;
import com.disney.id.android.Z;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.U;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebToNativeBridgeBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 C2\u00020\u0001:\u0001=B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ7\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b!\u0010\fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\"\u0010\fJ\u0015\u0010#\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u000eJ\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\u000eJ\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u0010\u000eJ\u001f\u00105\u001a\u00020\n2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b7\u0010\fJ\u0017\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b9\u0010\fJ\u001d\u0010;\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b¢\u0006\u0004\b;\u0010.J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010F\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010 R2\u0010N\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\\\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\fR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010^R\"\u0010f\u001a\u00020`8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010m\u001a\u00020g8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\r\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010t\u001a\u00020n8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010{\u001a\u00020u8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR%\u0010\u0082\u0001\u001a\u00020|8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0004\b#\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010\u0089\u0001\u001a\u00030\u0083\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\u000f\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R)\u0010\u0090\u0001\u001a\u00030\u008a\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b$\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R+\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b2\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R+\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b9\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010¤\u0001\u001a\u00030\u009f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u0013\u0010¦\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010DR\u0013\u0010§\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b \u0001\u0010DR\u0013\u0010©\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010DR\u0013\u0010«\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010D¨\u0006¬\u0001"}, d2 = {"Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "", "Lcom/disney/id/android/lightbox/k;", "webView", "Lcom/disney/id/android/lightbox/f;", "javascriptExecutor", "<init>", "(Lcom/disney/id/android/lightbox/k;Lcom/disney/id/android/lightbox/f;)V", "", "conversationId", "Lza/G;", "W", "(Ljava/lang/String;)V", "i", "()V", "m", "event", "g", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lb4/k;", "eventIdNameConversationId", "eventIdNameTransactionId", "useVersion", "V", "(Lcom/disney/id/android/lightbox/k$b;Lb4/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "j", "jsonBody", "u", "", "show", "T", "(Z)V", "v", "R", "l", "n", "showCloseButton", "stopCloseEvent", "P", "(ZZ)V", "O", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "url", "options", "K", "(Ljava/lang/String;Ljava/lang/String;)V", "J", "I", "N", "o", Guest.DATA, "deleted", "a0", "(Ljava/lang/String;Z)V", "M", "status", "p", "stateKeyToUse", "h", "k", "a", "Lcom/disney/id/android/lightbox/k;", "b", "Lcom/disney/id/android/lightbox/f;", "c", "Z", "r", "()Z", "setAccountDeleted", "accountDeleted", "", "d", "Ljava/util/Map;", "H", "()Ljava/util/Map;", "setUpdateProfileDelta", "(Ljava/util/Map;)V", "updateProfileDelta", "Lcom/disney/id/android/NewslettersResult;", "e", "Lcom/disney/id/android/NewslettersResult;", "B", "()Lcom/disney/id/android/NewslettersResult;", "S", "(Lcom/disney/id/android/NewslettersResult;)V", "newslettersResult", "f", "Ljava/lang/String;", "y", "()Ljava/lang/String;", "setEmailVerificationErrorCode", "emailVerificationErrorCode", "", "Ljava/util/List;", "currentLightboxEvents", "LY3/a;", "LY3/a;", "A", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Landroid/content/Context;", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "appContext", "Lb4/n;", "Lb4/n;", "G", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "LX3/d;", "LX3/d;", "D", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "F", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/b;", "Lcom/disney/id/android/b;", "t", "()Lcom/disney/id/android/b;", "setBiometrics$OneID_release", "(Lcom/disney/id/android/b;)V", "biometrics", "Lcom/disney/id/android/Y;", "Lcom/disney/id/android/Y;", "C", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "Landroid/os/Handler;", "Landroid/os/Handler;", "getTimeoutHandler$OneID_release", "()Landroid/os/Handler;", "setTimeoutHandler$OneID_release", "(Landroid/os/Handler;)V", "timeoutHandler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getTimeoutRunnable$OneID_release", "()Ljava/lang/Runnable;", "setTimeoutRunnable$OneID_release", "(Ljava/lang/Runnable;)V", "timeoutRunnable", "Lq6/e;", "q", "Lq6/e;", "z", "()Lq6/e;", "gson", "E", "successful", "accountCreated", "x", "didReauth", "w", "didLogout", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class WebToNativeBridgeBase {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f16382s = WebToNativeBridgeBase.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k webView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f javascriptExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean accountDeleted;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Map<String, ? extends Object> updateProfileDelta;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NewslettersResult newslettersResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String emailVerificationErrorCode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<String> currentLightboxEvents;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Context appContext;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1117b biometrics;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y scalpController;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Handler timeoutHandler;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Runnable timeoutRunnable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final q6.e gson;

    public WebToNativeBridgeBase(k kVar, f fVar) {
        kotlin.jvm.internal.t.f(kVar, "webView");
        kotlin.jvm.internal.t.f(fVar, "javascriptExecutor");
        this.webView = kVar;
        this.javascriptExecutor = fVar;
        this.currentLightboxEvents = new ArrayList();
        C0717d.a().i(this);
        this.timeoutHandler = new Handler(Looper.getMainLooper());
        this.gson = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(WebToNativeBridgeBase webToNativeBridgeBase, String str) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        kotlin.jvm.internal.t.f(str, "$url");
        k.c holder = webToNativeBridgeBase.webView.getHolder();
        if (holder != null) {
            holder.a0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(WebToNativeBridgeBase webToNativeBridgeBase, boolean z4, boolean z5) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        k.c holder = webToNativeBridgeBase.webView.getHolder();
        if (holder != null) {
            holder.m0(z4, z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(boolean z4, WebToNativeBridgeBase webToNativeBridgeBase) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        if (z4) {
            k.c holder = webToNativeBridgeBase.webView.getHolder();
            if (holder != null) {
                holder.M();
                return;
            }
            return;
        }
        k.c holder2 = webToNativeBridgeBase.webView.getHolder();
        if (holder2 != null) {
            holder2.Y();
        }
    }

    private final void W(final String conversationId) {
        Runnable runnable = new Runnable() { // from class: com.disney.id.android.lightbox.x
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.X(this.f16478a, conversationId);
            }
        };
        this.timeoutRunnable = runnable;
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.postDelayed(runnable, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(final WebToNativeBridgeBase webToNativeBridgeBase, String str) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        b4.n.a.d(webToNativeBridgeBase.G(), str, false, b4.c.f13459u0, webToNativeBridgeBase.F().get(), null, null, null, null, false, 178, null);
        k.c holder = webToNativeBridgeBase.webView.getHolder();
        LightboxActivity lightboxActivity = holder instanceof LightboxActivity ? (LightboxActivity) holder : null;
        if (lightboxActivity != null) {
            new AlertDialog.Builder(lightboxActivity).setMessage(webToNativeBridgeBase.C().f("ERROR_TIMEOUT")).setPositiveButton(webToNativeBridgeBase.C().f("DIALOG_OK"), new DialogInterface.OnClickListener() { // from class: com.disney.id.android.lightbox.y
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    WebToNativeBridgeBase.Y(this.f16480a, dialogInterface, i5);
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.id.android.lightbox.z
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WebToNativeBridgeBase.Z(this.f16481a, dialogInterface);
                }
            }).create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(WebToNativeBridgeBase webToNativeBridgeBase, DialogInterface dialogInterface, int i5) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        webToNativeBridgeBase.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(WebToNativeBridgeBase webToNativeBridgeBase, DialogInterface dialogInterface) {
        kotlin.jvm.internal.t.f(webToNativeBridgeBase, "this$0");
        webToNativeBridgeBase.n();
    }

    public static /* synthetic */ void b0(WebToNativeBridgeBase webToNativeBridgeBase, String str, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        webToNativeBridgeBase.a0(str, z4);
    }

    public final Y3.a A() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final NewslettersResult getNewslettersResult() {
        return this.newslettersResult;
    }

    public final Y C() {
        Y y4 = this.scalpController;
        if (y4 != null) {
            return y4;
        }
        kotlin.jvm.internal.t.w("scalpController");
        return null;
    }

    public final X3.d D() {
        X3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.t.w("storage");
        return null;
    }

    public final boolean E() {
        return this.currentLightboxEvents.contains("email-verification") || this.currentLightboxEvents.contains("login-success") || this.currentLightboxEvents.contains("register-success") || this.currentLightboxEvents.contains("update-profile-success") || this.currentLightboxEvents.contains("reauth-success") || this.currentLightboxEvents.contains("marketing-opt-in-success");
    }

    public final Z F() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n G() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    public final Map<String, Object> H() {
        return this.updateProfileDelta;
    }

    public final void I() {
        this.currentLightboxEvents.add("login-success");
        Y3.a aVarA = A();
        String strA = p.INSTANCE.a();
        kotlin.jvm.internal.t.e(strA, "OneIDWebView.TAG");
        Y3.a.C0062a.a(aVarA, strA, "JS <- Web // loginSuccess", null, 4, null);
    }

    public final void J() {
        this.currentLightboxEvents.add("logout");
        k.d owner = this.webView.getOwner();
        if (owner != null) {
            owner.b();
        }
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // logout", null, 4, null);
    }

    public final void K(final String url, String options) {
        kotlin.jvm.internal.t.f(url, "url");
        kotlin.jvm.internal.t.f(options, "options");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // openUrl // url // " + url + " // options // " + options, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.v
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.L(this.f16474a, url);
            }
        });
    }

    public final void M(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.currentLightboxEvents.add("marketing-opt-in-success");
        this.newslettersResult = new NewslettersResult((List) this.gson.i(jsonBody, new TypeToken<List<? extends String>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$optInSuccess$data$1
        }.getType()));
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // optInSuccess // " + jsonBody, null, 4, null);
    }

    public final void N() {
        this.currentLightboxEvents.add("reauth-success");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // reauthSuccess", null, 4, null);
    }

    public final void O(String jsonBody, String eventIdNameConversationId, String eventIdNameTransactionId) {
        Map<String, ? extends Object> map;
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        kotlin.jvm.internal.t.f(eventIdNameConversationId, "eventIdNameConversationId");
        kotlin.jvm.internal.t.f(eventIdNameTransactionId, "eventIdNameTransactionId");
        String strH = Ua.s.H(Ua.s.H(jsonBody, eventIdNameTransactionId, "transaction_id", false, 4, (Object) null), eventIdNameConversationId, "conversation_id", false, 4, (Object) null);
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // sendLogs // " + strH, null, 4, null);
        try {
            map = (Map) this.gson.i(strH, new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$sendLogs$logJSON$1
            }.getType());
        } catch (JsonSyntaxException e5) {
            Y3.a aVarA2 = A();
            String str2 = f16382s;
            kotlin.jvm.internal.t.e(str2, "TAG");
            aVarA2.e(str2, "Web sent invalid JSON for sendLogs // " + strH, e5);
            map = null;
        }
        if (map != null) {
            k();
            G().i(map);
        }
    }

    public final void P(final boolean showCloseButton, final boolean stopCloseEvent) {
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // setCloseBehavior // showClose // " + showCloseButton + " // stopClose // " + stopCloseEvent, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.u
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.Q(this.f16471a, showCloseButton, stopCloseEvent);
            }
        });
    }

    public final void R(String jsonBody) {
        String strValueOf;
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // setData // " + jsonBody, null, 4, null);
        BridgeMessage bridgeMessage = (BridgeMessage) this.gson.h(jsonBody, BridgeMessage.class);
        Map<String, Object> data$OneID_release = bridgeMessage.getData$OneID_release();
        if (data$OneID_release != null) {
            for (Map.Entry<String, Object> entry : data$OneID_release.entrySet()) {
                if (entry.getValue() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.gson.q(entry.getValue()));
                        if (Ua.s.y(entry.getKey(), ".guest", false, 2, (Object) null)) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("token");
                            if (jSONObjectOptJSONObject != null) {
                                kotlin.jvm.internal.t.e(jSONObjectOptJSONObject, "optJSONObject(\"token\")");
                                if (!jSONObjectOptJSONObject.has("created")) {
                                    String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZ", Locale.US).format(new Date());
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("token");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        jSONObjectOptJSONObject2.put("created", str2);
                                    }
                                }
                            } else {
                                Y3.a aVarA2 = A();
                                String str3 = f16382s;
                                kotlin.jvm.internal.t.e(str3, "TAG");
                                Y3.a.C0062a.e(aVarA2, str3, "Lightbox provided us a guest that did not have a token", null, 4, null);
                            }
                        }
                        strValueOf = jSONObject.toString();
                    } catch (JSONException unused) {
                        String string = entry.getValue().toString();
                        if (kotlin.jvm.internal.t.a(entry.getKey(), "password")) {
                            k.c holder = this.webView.getHolder();
                            kotlin.jvm.internal.t.d(holder, "null cannot be cast to non-null type com.disney.id.android.lightbox.LightboxActivity");
                            LightboxActivity lightboxActivity = (LightboxActivity) holder;
                            if (t().b(lightboxActivity)) {
                                string = t().a(lightboxActivity, string);
                                if (string == null || string.length() == 0) {
                                    Y3.a aVarA3 = A();
                                    String str4 = f16382s;
                                    kotlin.jvm.internal.t.e(str4, "TAG");
                                    Y3.a.C0062a.c(aVarA3, str4, "Biometrics did not result in authentication", null, 4, null);
                                }
                            } else {
                                Y3.a aVarA4 = A();
                                String str5 = f16382s;
                                kotlin.jvm.internal.t.e(str5, "TAG");
                                Y3.a.C0062a.b(aVarA4, str5, "Unable to encrypt and store password.  Biometrics support not available.", null, 4, null);
                            }
                        } else if (kotlin.jvm.internal.t.a(entry.getKey(), "touchOptOut") || kotlin.jvm.internal.t.a(entry.getKey(), "biometricsOptOut")) {
                            b4.n nVarG = G();
                            b4.c cVar = b4.c.f13441l0;
                            String str6 = F().get();
                            U u4 = U.a;
                            String str7 = String.format("optout(%s)", Arrays.copyOf(new Object[]{entry.getValue().toString()}, 1));
                            kotlin.jvm.internal.t.e(str7, "format(format, *args)");
                            b4.n.a.d(nVarG, null, false, cVar, str6, null, null, str7, null, false, 435, null);
                        }
                        strValueOf = String.valueOf(string);
                    }
                    kotlin.jvm.internal.t.e(strValueOf, "try {\n                  …tring()\n                }");
                    D().a(entry.getKey(), strValueOf);
                } else {
                    Y3.a aVarA5 = A();
                    String str8 = f16382s;
                    kotlin.jvm.internal.t.e(str8, "TAG");
                    Y3.a.C0062a.d(aVarA5, str8, "Lightbox sent us a null value for " + ((Object) entry.getKey()) + ".  Dropping.", null, 4, null);
                }
            }
        }
        kotlin.jvm.internal.t.e(bridgeMessage, "bridgeMessage");
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, 2, null);
    }

    public final void S(NewslettersResult newslettersResult) {
        this.newslettersResult = newslettersResult;
    }

    public final void T(final boolean show) {
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // showLoader // " + show, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.w
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.U(show, this);
            }
        });
    }

    public final void V(k.b page, b4.k event, String eventIdNameConversationId, String eventIdNameTransactionId, String useVersion) throws JSONException {
        kotlin.jvm.internal.t.f(page, "page");
        kotlin.jvm.internal.t.f(eventIdNameConversationId, "eventIdNameConversationId");
        kotlin.jvm.internal.t.f(eventIdNameTransactionId, "eventIdNameTransactionId");
        kotlin.jvm.internal.t.f(useVersion, "useVersion");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS -> Web // showPage // " + page.getPageName(), null, 4, null);
        k();
        if (page.l()) {
            W(event != null ? event.c() : null);
        }
        JSONObject inputData = page.getInputData();
        if (inputData == null) {
            inputData = new JSONObject();
        }
        OptionalConfigs optionalConfigs = page.getOptionalConfigs();
        inputData.put("optionalConfigs", optionalConfigs != null ? optionalConfigs.g() : null);
        if (event != null) {
            inputData.put(eventIdNameConversationId, event.c());
            inputData.put(eventIdNameTransactionId, event.m());
        }
        String string = inputData.toString();
        kotlin.jvm.internal.t.e(string, "dataJSON.toString()");
        this.javascriptExecutor.a("didNativeToWeb.showPage('" + page.getPageName() + "', " + string + ")");
        if (!kotlin.jvm.internal.t.a(useVersion, "v2") || event == null) {
            return;
        }
        event.v();
    }

    public final void a0(String data, boolean deleted) {
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        this.currentLightboxEvents.add("update-profile-success");
        this.updateProfileDelta = (Map) this.gson.i(data, new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$updateSuccess$1
        }.getType());
        this.accountDeleted = deleted;
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // updateSuccess // " + data, null, 4, null);
    }

    public final void g(String event) {
        kotlin.jvm.internal.t.f(event, "event");
        this.currentLightboxEvents.add(event);
    }

    public final void h(String jsonBody, String stateKeyToUse) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        kotlin.jvm.internal.t.f(stateKeyToUse, "stateKeyToUse");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // biometricCheck // " + jsonBody, null, 4, null);
        BridgeMessage bridgeMessage = (BridgeMessage) this.gson.h(jsonBody, BridgeMessage.class);
        Map<String, Object> data$OneID_release = bridgeMessage.getData$OneID_release();
        Object obj = data$OneID_release != null ? data$OneID_release.get("conversationId") : null;
        k.c holder = this.webView.getHolder();
        kotlin.jvm.internal.t.d(holder, "null cannot be cast to non-null type com.disney.id.android.lightbox.LightboxActivity");
        String strC = t().c((LightboxActivity) holder, stateKeyToUse, (String) obj);
        if (!kotlin.jvm.internal.t.a(stateKeyToUse, "touchid_state")) {
            bridgeMessage.executeCallback(this.javascriptExecutor, strC);
            return;
        }
        bridgeMessage.executeCallback(this.javascriptExecutor, "'" + strC + "'");
    }

    public final void i() {
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS -> Web // notifyBridgeInjected", null, 4, null);
        this.javascriptExecutor.a("document.dispatchEvent(new CustomEvent('didMobileBridgeInjected'));");
    }

    public final void j() {
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // bridgeReady()", null, 4, null);
        this.webView.setLightboxReady(true);
        this.webView.e();
    }

    public final void k() {
        Handler handler;
        Runnable runnable = this.timeoutRunnable;
        if (runnable == null || (handler = this.timeoutHandler) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public final void l(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // clearData // " + jsonBody, null, 4, null);
        BridgeMessage bridgeMessage = (BridgeMessage) this.gson.h(jsonBody, BridgeMessage.class);
        List<String> keys$OneID_release = bridgeMessage.getKeys$OneID_release();
        if (keys$OneID_release != null) {
            Iterator<T> it = keys$OneID_release.iterator();
            while (it.hasNext()) {
                D().a((String) it.next(), null);
            }
        }
        kotlin.jvm.internal.t.e(bridgeMessage, "bridgeMessage");
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, 2, null);
    }

    public final void m() {
        this.currentLightboxEvents.clear();
    }

    public final void n() {
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // close", null, 4, null);
        k.c holder = this.webView.getHolder();
        if (holder != null) {
            holder.d();
        }
        this.webView.d();
    }

    public final void o() {
        this.currentLightboxEvents.add("register-success");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // createSuccess", null, 4, null);
    }

    public final void p(String status) {
        this.currentLightboxEvents.add("email-verification");
        this.emailVerificationErrorCode = (String) this.gson.i(status, new TypeToken<String>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$emailVerificationComplete$1
        }.getType());
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // emailVerificationComplete // " + status, null, 4, null);
    }

    public final boolean q() {
        return this.currentLightboxEvents.contains("register-success");
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getAccountDeleted() {
        return this.accountDeleted;
    }

    public final Context s() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.t.w("appContext");
        return null;
    }

    public final InterfaceC1117b t() {
        InterfaceC1117b interfaceC1117b = this.biometrics;
        if (interfaceC1117b != null) {
            return interfaceC1117b;
        }
        kotlin.jvm.internal.t.w("biometrics");
        return null;
    }

    public final void u(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // getConfig // " + jsonBody, null, 4, null);
        ((BridgeMessage) this.gson.h(jsonBody, BridgeMessage.class)).executeCallback(this.javascriptExecutor, this.gson.q(new LightboxConfig(s())));
    }

    public final void v(String jsonBody) {
        Object jSONObject;
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        Y3.a aVarA = A();
        String str = f16382s;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarA, str, "JS <- Web // getData // " + jsonBody, null, 4, null);
        BridgeMessage bridgeMessage = (BridgeMessage) this.gson.h(jsonBody, BridgeMessage.class);
        List<String> keys$OneID_release = bridgeMessage.getKeys$OneID_release();
        ArrayList arrayList = new ArrayList();
        if (keys$OneID_release != null) {
            for (String str2 : keys$OneID_release) {
                String str3 = D().get(str2);
                if (str3 != null) {
                    try {
                        jSONObject = new JSONObject(str3);
                    } catch (JSONException unused) {
                        jSONObject = "\"" + str3 + "\"";
                    }
                    arrayList.add("\"" + str2 + "\":" + jSONObject);
                }
            }
        }
        bridgeMessage.executeCallback(this.javascriptExecutor, kotlin.collections.q.v0(arrayList, ",", "{", "}", 0, (CharSequence) null, (Ka.l) null, 56, (Object) null));
    }

    public final boolean w() {
        return this.currentLightboxEvents.contains("logout");
    }

    public final boolean x() {
        return this.currentLightboxEvents.contains("reauth-success");
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getEmailVerificationErrorCode() {
        return this.emailVerificationErrorCode;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final q6.e getGson() {
        return this.gson;
    }
}
