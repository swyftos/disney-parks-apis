package com.disney.id.android.lightbox;

import U3.C1869d;
import android.content.Context;
import android.os.Looper;
import com.disney.id.android.Z;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0019\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/id/android/lightbox/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "conversationId", "Lcom/disney/id/android/lightbox/k;", "b", "(Ljava/lang/String;)Lcom/disney/id/android/lightbox/k;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/id/android/lightbox/k;", "webView", "LX3/a;", "c", "LX3/a;", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "La4/n;", "d", "La4/n;", "e", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "f", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25943g = r.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile k webView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    public r(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        C1869d.a().f(this);
    }

    public static /* synthetic */ k c(r rVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return rVar.b(str);
    }

    public final X3.a a() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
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
            if (C4448t.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                try {
                    pVar = this.webView;
                    if (pVar == null) {
                        pVar = new p(this.context);
                        this.webView = pVar;
                    }
                } catch (Exception e10) {
                    String message = e10.getMessage();
                    X3.a aVarA = a();
                    String TAG = f25943g;
                    C4448t.e(TAG, "TAG");
                    aVarA.c(TAG, "Webview instantiation failed, will retry // " + message, e10);
                    Thread.sleep(1000L);
                    try {
                        pVar = this.webView;
                        if (pVar == null) {
                            pVar = new p(this.context);
                            this.webView = pVar;
                        }
                        a4.n.a.d(e(), conversationId, false, p005a4.c.f14678t0, d().get(), null, null, "retry(success),firsttry(" + message + ")", null, false, 178, null);
                    } catch (Exception e11) {
                        String message2 = e11.getMessage();
                        X3.a aVarA2 = a();
                        String TAG2 = f25943g;
                        C4448t.e(TAG2, "TAG");
                        aVarA2.c(TAG2, "Webview instantiation failed on retry // " + message2, e11);
                        a4.n.a.d(e(), conversationId, false, p005a4.c.f14678t0, d().get(), null, null, "retry(failure),firsttry(" + message + "),secondtry(" + message2 + ")", null, false, 178, null);
                    }
                }
                kVar = pVar;
            } else {
                a4.n.a.d(e(), conversationId, false, p005a4.c.f14678t0, d().get(), null, null, "onuithread(false)", null, false, 178, null);
            }
        }
        return kVar;
    }

    public final Z d() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final p005a4.n e() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
