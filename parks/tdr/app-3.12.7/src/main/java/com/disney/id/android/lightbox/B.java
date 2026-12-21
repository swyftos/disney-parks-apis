package com.disney.id.android.lightbox;

import com.disney.id.android.NewslettersResult;
import java.util.Map;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: WebViewBridge.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0015R\u0014\u0010!\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0015R$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010)\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/id/android/lightbox/B;", "", "Lza/G;", "i", "()V", "Lcom/disney/id/android/lightbox/k$b;", "page", "La4/k;", "event", "b", "(Lcom/disney/id/android/lightbox/k$b;La4/k;)V", "g", "", "f", "(Ljava/lang/String;)V", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "e", "(Lcom/disney/id/android/NewslettersResult;)V", "", "m", "()Z", "successful", "n", "accountCreated", "c", "accountDeleted", "a", "()Ljava/lang/String;", "useVersion", "h", "didReauth", "k", "didLogout", "", "l", "()Ljava/util/Map;", "updateProfileDelta", "j", "()Lcom/disney/id/android/NewslettersResult;", "d", "emailVerificationErrorCode", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface B {
    String a();

    void b(k.b page, p005a4.k event);

    boolean c();

    String d();

    void e(NewslettersResult newslettersResult);

    void f(String event);

    void g();

    boolean h();

    void i();

    NewslettersResult j();

    boolean k();

    Map<String, Object> l();

    boolean m();

    boolean n();
}
