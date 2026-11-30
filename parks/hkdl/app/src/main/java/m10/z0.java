package m10;

import android.content.Context;
import android.content.DialogInterface;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w00.o6;
import w00.p6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000fR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lm10/z0;", "", "", "", "Lm10/q0;", "Lkotlin/jvm/JvmSuppressWildcards;", "sequences", "Lm10/a1;", "startupMessagesUtil", "<init>", "(Ljava/util/Map;Lm10/a1;)V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)V", "sequence", "", "title", "message", "b", "(Landroid/content/Context;Lm10/q0;Ljava/lang/String;Ljava/lang/String;)V", "e", "Ljava/util/Map;", "Lm10/a1;", "Ljava/util/concurrent/atomic/AtomicLong;", "atomicSequence", "Ljava/util/concurrent/atomic/AtomicLong;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class z0 {
    private final AtomicLong atomicSequence;
    private final Map<Long, q0> sequences;
    private final a1 startupMessagesUtil;

    @Inject
    public z0(Map<Long, q0> map, a1 a1Var) {
        Intrinsics.checkNotNullParameter(map, "sequences");
        Intrinsics.checkNotNullParameter(a1Var, "startupMessagesUtil");
        this.sequences = map;
        this.startupMessagesUtil = a1Var;
        this.atomicSequence = new AtomicLong(0L);
    }

    private final void b(final Context context, final q0 sequence, String title, String message) {
        new com.disney.wdpro.support.dialog.h.a(context, p6.PermissionDeniedDialogStyle).k(title).f(message).j(context.getString(o6.dialog_button_ok), new DialogInterface.OnClickListener() { // from class: m10.y0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                z0.c(this.a, sequence, context, dialogInterface, i);
            }
        }).e(false).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(z0 z0Var, q0 q0Var, Context context, DialogInterface dialogInterface, int i) {
        z0Var.atomicSequence.incrementAndGet();
        q0Var.d(context);
        z0Var.e(context);
    }

    private final void d(Context context) {
        q0 q0Var = this.sequences.get(Long.valueOf(this.atomicSequence.get()));
        if (q0Var == null) {
            this.atomicSequence.set(0L);
            this.startupMessagesUtil.b();
        } else if (q0Var.b()) {
            b(context, q0Var, q0Var.a(context), q0Var.c(context));
        } else if (this.atomicSequence.incrementAndGet() == this.sequences.size()) {
            this.startupMessagesUtil.b();
        }
    }

    public final void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.startupMessagesUtil.a()) {
            d(context);
        }
    }
}
