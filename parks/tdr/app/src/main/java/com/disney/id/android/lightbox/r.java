package com.disney.id.android.lightbox;

import V3.C0717d;
import android.content.Context;
import android.os.Looper;
import com.disney.id.android.Z;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneIDWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0019\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/id/android/lightbox/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "conversationId", "Lcom/disney/id/android/lightbox/k;", "b", "(Ljava/lang/String;)Lcom/disney/id/android/lightbox/k;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/id/android/lightbox/k;", "webView", "LY3/a;", "c", "LY3/a;", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lb4/n;", "d", "Lb4/n;", "e", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "f", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f16465g = r.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile k webView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    public r(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        this.context = context;
        C0717d.a().j(this);
    }

    public static /* synthetic */ k c(r rVar, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = null;
        }
        return rVar.b(str);
    }

    public final Y3.a a() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final k b(String conversationId) {
        k kVar;
        k pVar;
        k kVar2 = this.webView;
        if (kVar2 != null) {
            return kVar2;
        }
        synchronized (this) {
            kVar = null;
            if (kotlin.jvm.internal.t.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                try {
                    pVar = this.webView;
                    if (pVar == null) {
                        pVar = new p(this.context);
                        this.webView = pVar;
                    }
                } catch (Exception e5) {
                    String message = e5.getMessage();
                    Y3.a aVarA = a();
                    String str = f16465g;
                    kotlin.jvm.internal.t.e(str, "TAG");
                    aVarA.c(str, "Webview instantiation failed, will retry // " + message, e5);
                    Thread.sleep(1000L);
                    try {
                        pVar = this.webView;
                        if (pVar == null) {
                            pVar = new p(this.context);
                            this.webView = pVar;
                        }
                        b4.n.a.d(e(), conversationId, false, b4.c.f13457t0, d().get(), null, null, "retry(success),firsttry(" + message + ")", null, false, 178, null);
                    } catch (Exception e6) {
                        String message2 = e6.getMessage();
                        Y3.a aVarA2 = a();
                        String str2 = f16465g;
                        kotlin.jvm.internal.t.e(str2, "TAG");
                        aVarA2.c(str2, "Webview instantiation failed on retry // " + message2, e6);
                        b4.n.a.d(e(), conversationId, false, b4.c.f13457t0, d().get(), null, null, "retry(failure),firsttry(" + message + "),secondtry(" + message2 + ")", null, false, 178, null);
                    }
                }
                kVar = pVar;
            } else {
                b4.n.a.d(e(), conversationId, false, b4.c.f13457t0, d().get(), null, null, "onuithread(false)", null, false, 178, null);
            }
        }
        return kVar;
    }

    public final Z d() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n e() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }
}
