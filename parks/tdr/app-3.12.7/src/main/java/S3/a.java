package S3;

import com.disney.id.android.bundler.BundlerCallbackData;
import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;
import p314y0.e;

/* JADX INFO: compiled from: Bundler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0015\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LS3/a;", "", "", "c", "()Z", "", "b", "()Ljava/lang/String;", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "LS3/b;", "Lcom/disney/id/android/bundler/BundlerCallbackData;", "callback", "Lza/G;", "d", "(Lcom/disney/id/android/tracker/TrackerEventKey;LS3/b;)V", "conversationId", "useVersion", "baseBundlerURL", "LS3/a$b;", "listener", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LS3/a$b;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: S3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Bundler.kt */
    @Metadata(k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class C0118a {
        public static /* synthetic */ void a(a aVar, String str, String str2, String str3, b bVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
            }
            if ((i10 & 8) != 0) {
                bVar = null;
            }
            aVar.a(str, str2, str3, bVar);
        }
    }

    /* JADX INFO: compiled from: Bundler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LS3/a$b;", "", "", "new", "Lza/G;", "a", "(Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface b {
        void a(boolean z10);

        void b(TrackerEventKey transactionEventKey);
    }

    void a(String conversationId, String useVersion, String baseBundlerURL, b listener);

    String b();

    boolean c();

    void d(TrackerEventKey conversationEventKey, S3.b<BundlerCallbackData> callback);
}
