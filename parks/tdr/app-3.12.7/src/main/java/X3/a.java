package X3;

import com.disney.id.android.C2552p;
import p144kotlin.Metadata;
import p314y0.e;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\n\u0010\tJ+\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u000b\u0010\tJ+\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\f\u0010\tJ+\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\r\u0010\tR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LX3/a;", "", "", "logTag", "message", "", "throwable", "Lza/G;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "b", "d", "a", "e", "Lcom/disney/id/android/p$d;", "getLogLevel", "()Lcom/disney/id/android/p$d;", "f", "(Lcom/disney/id/android/p$d;)V", "logLevel", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: X3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class C0149a {
        public static /* synthetic */ void a(a aVar, String str, String str2, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
            }
            if ((i10 & 4) != 0) {
                th = null;
            }
            aVar.a(str, str2, th);
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i10 & 4) != 0) {
                th = null;
            }
            aVar.c(str, str2, th);
        }

        public static /* synthetic */ void c(a aVar, String str, String str2, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
            }
            if ((i10 & 4) != 0) {
                th = null;
            }
            aVar.d(str, str2, th);
        }

        public static /* synthetic */ void d(a aVar, String str, String str2, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
            }
            if ((i10 & 4) != 0) {
                th = null;
            }
            aVar.b(str, str2, th);
        }

        public static /* synthetic */ void e(a aVar, String str, String str2, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: wtf");
            }
            if ((i10 & 4) != 0) {
                th = null;
            }
            aVar.e(str, str2, th);
        }
    }

    void a(String logTag, String message, Throwable throwable);

    void b(String logTag, String message, Throwable throwable);

    void c(String logTag, String message, Throwable throwable);

    void d(String logTag, String message, Throwable throwable);

    void e(String logTag, String message, Throwable throwable);

    void f(C2552p.d dVar);

    C2552p.d getLogLevel();
}
