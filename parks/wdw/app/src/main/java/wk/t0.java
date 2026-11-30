package wk;

import com.couchbase.lite.internal.core.C4Constants;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lwk/t0;", "Lwl0/t;", "Lcom/snap/camerakit/h;", C4Constants.LogDomain.DEFAULT, "userDisplayName", "Ljava/util/Date;", "userBirthDate", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "processor", "Ljava/io/Closeable;", "d", "(Lcom/snap/camerakit/h;)Ljava/io/Closeable;", "a", "Ljava/lang/String;", "b", "Ljava/util/Date;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class t0 implements wl0.t<com.snap.camerakit.h> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String userDisplayName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Date userBirthDate;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"wk/t0$a", "Lcom/snap/camerakit/h$a;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/h$a$b;", "onUserAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements com.snap.camerakit.h.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c() {
        }

        public Closeable a(Consumer<com.snap.camerakit.h.a.b> onUserAvailable) {
            Intrinsics.checkNotNullParameter(onUserAvailable, "onUserAvailable");
            onUserAvailable.accept(new com.snap.camerakit.h.a.b(t0.this.userDisplayName, t0.this.userBirthDate, (com.snap.camerakit.h.a.a) null, 4, (DefaultConstructorMarker) null));
            return new Closeable() { // from class: wk.s0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    t0.a.c();
                }
            };
        }
    }

    public t0(@Nullable String str, @Nullable Date date) {
        this.userDisplayName = str;
        this.userBirthDate = date;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Closeable c(@NotNull com.snap.camerakit.h processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        return processor.connectInput(new a());
    }
}
