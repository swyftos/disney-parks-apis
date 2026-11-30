package qk;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lqk/j;", "Lqk/c;", "Lqk/h;", "<init>", "()V", "a", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class j implements c<LifecycleEventData> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: qk.j$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lqk/j$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "Lqk/j;", "streamHandler", C4Constants.LogDomain.DEFAULT, "instanceName", C4Constants.LogDomain.DEFAULT, "a", "(Lio/flutter/plugin/common/BinaryMessenger;Lqk/j;Ljava/lang/String;)V", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, BinaryMessenger binaryMessenger, j jVar, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            companion.a(binaryMessenger, jVar, str);
        }

        public final void a(@NotNull BinaryMessenger messenger, @NotNull j streamHandler, @NotNull String instanceName) {
            Intrinsics.checkNotNullParameter(messenger, "messenger");
            Intrinsics.checkNotNullParameter(streamHandler, "streamHandler");
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            String str = "dev.flutter.pigeon.dpep_lifecycle.ViewLifecycleEventApi.streamLifecycleEvents";
            if (instanceName.length() > 0) {
                str = "dev.flutter.pigeon.dpep_lifecycle.ViewLifecycleEventApi.streamLifecycleEvents." + instanceName;
            }
            new EventChannel(messenger, str, f.a()).setStreamHandler(new d(streamHandler));
        }

        private Companion() {
        }
    }
}
