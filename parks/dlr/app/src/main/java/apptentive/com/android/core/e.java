package apptentive.com.android.core;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/core/e;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/core/o;", "", "tag", "<init>", "(Ljava/lang/String;)V", "a", "()Lapptentive/com/android/core/o;", "Lapptentive/com/android/core/d;", "Lkotlin/Lazy;", "b", "()Lapptentive/com/android/core/d;", "logger", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e implements s<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy logger;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lapptentive/com/android/core/d;", "f", "()Lapptentive/com/android/core/d;"}, k = 3, mv = {1, 7, 1})
    static final class a extends Lambda implements Function0<d> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f7986l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f7986l = str;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            return new d(this.f7986l);
        }
    }

    public e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "tag");
        this.logger = LazyKt.lazy(new a(str));
    }

    private final d b() {
        return (d) this.logger.getValue();
    }

    @Override // apptentive.com.android.core.s
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public o get() {
        return b();
    }
}
