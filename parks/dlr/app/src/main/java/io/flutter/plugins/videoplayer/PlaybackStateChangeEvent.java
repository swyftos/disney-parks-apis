package io.flutter.plugins.videoplayer;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lio/flutter/plugins/videoplayer/PlaybackStateChangeEvent;", "Lio/flutter/plugins/videoplayer/PlatformVideoEvent;", "state", "Lio/flutter/plugins/videoplayer/PlatformPlaybackState;", "<init>", "(Lio/flutter/plugins/videoplayer/PlatformPlaybackState;)V", "getState", "()Lio/flutter/plugins/videoplayer/PlatformPlaybackState;", "toList", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "component1", "copy", "toString", Utils.Str.EMPTY_STRING, "Companion", "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class PlaybackStateChangeEvent extends PlatformVideoEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformPlaybackState state;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/videoplayer/PlaybackStateChangeEvent$Companion;", Utils.Str.EMPTY_STRING, "<init>", "()V", "fromList", "Lio/flutter/plugins/videoplayer/PlaybackStateChangeEvent;", "pigeonVar_list", Utils.Str.EMPTY_STRING, "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaybackStateChangeEvent fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.PlatformPlaybackState");
            return new PlaybackStateChangeEvent((PlatformPlaybackState) obj);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackStateChangeEvent(@NotNull PlatformPlaybackState state) {
        super(null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    public static /* synthetic */ PlaybackStateChangeEvent copy$default(PlaybackStateChangeEvent playbackStateChangeEvent, PlatformPlaybackState platformPlaybackState, int i, Object obj) {
        if ((i & 1) != 0) {
            platformPlaybackState = playbackStateChangeEvent.state;
        }
        return playbackStateChangeEvent.copy(platformPlaybackState);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformPlaybackState getState() {
        return this.state;
    }

    @NotNull
    public final PlaybackStateChangeEvent copy(@NotNull PlatformPlaybackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new PlaybackStateChangeEvent(state);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof PlaybackStateChangeEvent)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(toList(), ((PlaybackStateChangeEvent) other).toList());
    }

    @NotNull
    public final PlatformPlaybackState getState() {
        return this.state;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(this.state);
    }

    @NotNull
    public String toString() {
        return "PlaybackStateChangeEvent(state=" + this.state + ")";
    }
}
