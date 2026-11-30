package dl;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ldl/i;", C4Constants.LogDomain.DEFAULT, "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", C4Constants.LogDomain.DEFAULT, "messageChannelSuffix", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "a", "Lio/flutter/plugin/common/BinaryMessenger;", "b", "Ljava/lang/String;", "c", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class i {
    public static final int d = 8;

    @NotNull
    private static final Lazy<f> e = LazyKt.lazy(new Function0() { // from class: dl.h
        public final Object invoke() {
            return i.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BinaryMessenger binaryMessenger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String messageChannelSuffix;

    public i(@NotNull BinaryMessenger binaryMessenger, @NotNull String str) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(str, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f b() {
        return new f();
    }

    public /* synthetic */ i(BinaryMessenger binaryMessenger, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(binaryMessenger, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str);
    }
}
