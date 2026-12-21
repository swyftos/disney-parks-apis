package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: SCALPController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b`\u0018\u00002\u00020\u0001:\u0002\u0012\u001bJ'\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H&¢\u0006\u0004\b\u001b\u0010\u001aR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/id/android/Y;", "", "", "ageBand", "forceVersion", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "version", "Lza/G;", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "conversationId", "Landroid/content/Context;", "context", "Lcom/disney/id/android/Y$a;", "listener", "g", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/Y$a;)V", "a", "()Ljava/lang/String;", "i", "textId", "f", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "()Z", "b", "getAssertedCountry", "k", "(Ljava/lang/String;)V", "assertedCountry", "e", "h", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface Y {

    /* JADX INFO: compiled from: SCALPController.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/id/android/Y$a;", "", "", "useVersion", "bundlerURL", "Lza/G;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "error", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;Ljava/lang/String;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface a {
        void a(String useVersion, String bundlerURL);

        void b(TrackerEventKey transactionEventKey, String error);
    }

    /* JADX INFO: compiled from: SCALPController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/Y$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum b {
        Downloaded,
        FailedToDownload
    }

    String a();

    boolean b();

    boolean c();

    String d(String ageBand, String forceVersion);

    String e();

    String f(String textId);

    void g(String conversationId, Context context, String ageBand, a listener);

    void h(String str);

    String i();

    void j(String version, String ageBand);

    void k(String str);
}
