package p311xa;

import Ea.a;
import Ea.b;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReservationExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lxa/H0;", "", "", "stringRes", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum H0 {
    FIRST(R$string.label_performance_times_1),
    SECOND(R$string.label_performance_times_2),
    THIRD(R$string.label_performance_times_3),
    FOURTH(R$string.label_performance_times_4),
    FIFTH(R$string.label_performance_times_5),
    SIXTH(R$string.label_performance_times_6),
    SEVENTH(R$string.label_performance_times_7),
    EIGHTH(R$string.label_performance_times_8),
    NINTH(R$string.label_performance_times_9),
    TENTH(R$string.label_performance_times_10);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int stringRes;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ a f60564n = b.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: xa.H0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReservationExt.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lxa/H0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "count", "", "a", "(Landroid/content/Context;I)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001f  */
        /* JADX WARN: Code duplicated, block: B:13:0x0028 A[RETURN] */
        public final String a(Context context, int count) {
            C4448t.f(context, "context");
            for (H0 h10 : H0.values()) {
                if (h10.ordinal() == count - 1) {
                    if (h10 != null) {
                        return context.getString(h10.getStringRes());
                    }
                    return null;
                }
            }
            h10 = null;
            if (h10 != null) {
                return context.getString(h10.getStringRes());
            }
            return null;
        }

        private Companion() {
        }
    }

    H0(int i10) {
        this.stringRes = i10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStringRes() {
        return this.stringRes;
    }
}
