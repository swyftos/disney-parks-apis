package com.disney.id.android.lightbox;

import android.content.Context;
import com.disney.id.android.Guest;
import com.disney.id.android.LightboxData;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.tracker.TrackerEventKey;
import org.json.JSONObject;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: LightboxWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b`\u0018\u00002\u00020\u0001:\u0003\u0013\r\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010 \u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010&\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010+\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010.\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u0006/"}, d2 = {"Lcom/disney/id/android/lightbox/k;", "", "", "version", "Lza/G;", "f", "(Ljava/lang/String;)V", "Landroid/content/Context;", "appContext", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "", "forceLoadBundle", "c", "(Landroid/content/Context;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Z", "Lcom/disney/id/android/lightbox/k$b;", "page", "La4/k;", "event", "b", "(Lcom/disney/id/android/lightbox/k$b;La4/k;)V", "d", "()V", "e", "getUserAgent", "()Ljava/lang/String;", "userAgent", "Lcom/disney/id/android/lightbox/k$c;", "getHolder", "()Lcom/disney/id/android/lightbox/k$c;", "setHolder", "(Lcom/disney/id/android/lightbox/k$c;)V", "holder", "Lcom/disney/id/android/lightbox/k$d;", "getOwner", "()Lcom/disney/id/android/lightbox/k$d;", "setOwner", "(Lcom/disney/id/android/lightbox/k$d;)V", "owner", "getBundleLoaded", "()Z", "setBundleLoaded", "(Z)V", "bundleLoaded", "getLightboxReady", "setLightboxReady", "lightboxReady", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface k {

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ boolean a(k kVar, Context context, TrackerEventKey trackerEventKey, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBundle");
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return kVar.c(context, trackerEventKey, z10);
        }

        public static /* synthetic */ void b(k kVar, b bVar, p005a4.k kVar2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPage");
            }
            if ((i10 & 2) != 0) {
                kVar2 = null;
            }
            kVar.b(bVar, kVar2);
        }
    }

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018\"\u0004\b\u0019\u0010\u001aj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u0010j\u0002\b\u001fj\u0002\b\u000bj\u0002\b\u0019j\u0002\b\u0012j\u0002\b\u0007j\u0002\b ¨\u0006!"}, d2 = {"Lcom/disney/id/android/lightbox/k$b;", "", "", "pageName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "l", "()Z", "a", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Lcom/disney/id/android/OptionalConfigs;", "b", "Lcom/disney/id/android/OptionalConfigs;", "g", "()Lcom/disney/id/android/OptionalConfigs;", "k", "(Lcom/disney/id/android/OptionalConfigs;)V", "optionalConfigs", "Lorg/json/JSONObject;", "c", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "j", "(Lorg/json/JSONObject;)V", "inputData", "d", "e", "f", "h", "m", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum b {
        EMAIL_VERIFICATION("emailVerification"),
        EXPIRED_SESSION("expiredSession"),
        IDENTITYFLOW("identityFlow"),
        LOGIN("login"),
        NEWSLETTERS("newsletters"),
        PPU("ppu"),
        READY("ready"),
        REAUTH("reauth"),
        REGISTER("registration"),
        UPDATE_PROFILE(Guest.PROFILE);


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String pageName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private OptionalConfigs optionalConfigs;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private JSONObject inputData;

        b(String str) {
            this.pageName = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final JSONObject getInputData() {
            return this.inputData;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final OptionalConfigs getOptionalConfigs() {
            return this.optionalConfigs;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public final void j(JSONObject jSONObject) {
            this.inputData = jSONObject;
        }

        public final void k(OptionalConfigs optionalConfigs) {
            this.optionalConfigs = optionalConfigs;
        }

        public final boolean l() {
            return this != READY;
        }
    }

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/lightbox/k$c;", "", "Lza/G;", "K", "()V", "Y", "", "showBack", "preventBack", "n0", "(ZZ)V", "", "url", "b0", "(Ljava/lang/String;)V", "d", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface c {
        void K();

        void Y();

        void b0(String url);

        void d();

        void n0(boolean showBack, boolean preventBack);
    }

    /* JADX INFO: compiled from: LightboxWebView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/lightbox/k$d;", "", "Lcom/disney/id/android/LightboxData;", "lightboxData", "Lza/G;", "c", "(Lcom/disney/id/android/LightboxData;)V", "b", "()V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface d {
        void b();

        void c(LightboxData lightboxData);
    }

    void b(b page, p005a4.k event);

    boolean c(Context appContext, TrackerEventKey conversationEventKey, boolean forceLoadBundle);

    void d();

    void e();

    void f(String version);

    boolean getBundleLoaded();

    c getHolder();

    boolean getLightboxReady();

    d getOwner();

    String getUserAgent();

    void setHolder(c cVar);

    void setLightboxReady(boolean z10);

    void setOwner(d dVar);
}
