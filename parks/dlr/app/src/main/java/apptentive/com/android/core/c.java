package apptentive.com.android.core;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lapptentive/com/android/core/c;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/core/m;", "<init>", "()V", "a", "()Lapptentive/com/android/core/m;", "Lkotlin/Lazy;", "b", "factory", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c implements s<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy factory = LazyKt.lazy(a.f7981l);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lapptentive/com/android/core/b;", "f", "()Lapptentive/com/android/core/b;"}, k = 3, mv = {1, 7, 1})
    static final class a extends Lambda implements Function0<b> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f7981l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b();
        }
    }

    private final m b() {
        return (m) this.factory.getValue();
    }

    @Override // apptentive.com.android.core.s
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m get() {
        return b();
    }
}
