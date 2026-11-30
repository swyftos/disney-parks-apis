package j2;

import apptentive.com.android.feedback.Apptentive;
import ie.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import qe.b;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\u0007\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR;\u0010\u0014\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00028\u00000\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Lfe/p;", "T", "", "a", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "property", "Lie/e;", "b", "Lie/e;", "()Lie/e;", "keyPath", "Lkotlin/Function1;", "Lqe/b;", "Lkotlin/ParameterName;", "name", "frameInfo", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "callback", "lottie-compose_release"}, k = 1, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class p<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final T property;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final e keyPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Function1<b<T>, T> callback;

    @NotNull
    public final Function1<b<T>, T> a() {
        return this.callback;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getKeyPath() {
        return this.keyPath;
    }

    public final T c() {
        return this.property;
    }
}
