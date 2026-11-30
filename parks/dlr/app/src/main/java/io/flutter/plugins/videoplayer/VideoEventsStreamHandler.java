package io.flutter.plugins.videoplayer;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\r"}, d2 = {"Lio/flutter/plugins/videoplayer/VideoEventsStreamHandler;", "Lio/flutter/plugins/videoplayer/MessagesPigeonEventChannelWrapper;", "Lio/flutter/plugins/videoplayer/PlatformVideoEvent;", "<init>", "()V", "onListen", Utils.Str.EMPTY_STRING, "p0", Utils.Str.EMPTY_STRING, "sink", "Lio/flutter/plugins/videoplayer/PigeonEventSink;", "onCancel", "Companion", "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public abstract class VideoEventsStreamHandler implements MessagesPigeonEventChannelWrapper<PlatformVideoEvent> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lio/flutter/plugins/videoplayer/VideoEventsStreamHandler$Companion;", Utils.Str.EMPTY_STRING, "<init>", "()V", "register", Utils.Str.EMPTY_STRING, "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "streamHandler", "Lio/flutter/plugins/videoplayer/VideoEventsStreamHandler;", "instanceName", Utils.Str.EMPTY_STRING, "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void register$default(Companion companion, BinaryMessenger binaryMessenger, VideoEventsStreamHandler videoEventsStreamHandler, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = Utils.Str.EMPTY_STRING;
            }
            companion.register(binaryMessenger, videoEventsStreamHandler, str);
        }

        public final void register(@NotNull BinaryMessenger messenger, @NotNull VideoEventsStreamHandler streamHandler, @NotNull String instanceName) {
            Intrinsics.checkNotNullParameter(messenger, "messenger");
            Intrinsics.checkNotNullParameter(streamHandler, "streamHandler");
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            String str = "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents";
            if (instanceName.length() > 0) {
                str = "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents." + instanceName;
            }
            new EventChannel(messenger, str, MessagesKt.getMessagesPigeonMethodCodec()).setStreamHandler(new MessagesPigeonStreamHandler(streamHandler));
        }

        private Companion() {
        }
    }

    @Override // io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
    public void onCancel(@Nullable Object p0) {
    }

    @Override // io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
    public void onListen(@Nullable Object p0, @NotNull PigeonEventSink<PlatformVideoEvent> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
    }
}
