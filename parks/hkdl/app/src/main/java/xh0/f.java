package xh0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p001yi0.h;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007JK\u0010\u0011\u001a\u00020\u000f2:\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0017\u0012\u00150\fj\u0002`\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\bH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lxh0/f;", "", "", "organizationId", "developerName", "Lxh0/c;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lxh0/c;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "Lxh0/a;", "c", "()Lxh0/a;", "authorizationStore", "Lxh0/e;", "b", "()Lxh0/e;", "deviceRegistrationStore", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: xh0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxh0/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lxh0/f;", "a", "(Landroid/content/Context;)Lxh0/f;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public final f a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new h(context);
        }
    }

    void a(Function2<? super String, ? super Exception, Unit> block);

    /* JADX INFO: renamed from: b */
    e getDeviceRegistrationStore();

    /* JADX INFO: renamed from: c */
    a getAuthorizationStore();

    c d(String organizationId, String developerName);
}
