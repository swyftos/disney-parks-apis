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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lio/flutter/plugins/videoplayer/PlaybackState;", Utils.Str.EMPTY_STRING, "playPosition", Utils.Str.EMPTY_STRING, "bufferPosition", "<init>", "(JJ)V", "getPlayPosition", "()J", "getBufferPosition", "toList", Utils.Str.EMPTY_STRING, "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "component1", "component2", "copy", "toString", Utils.Str.EMPTY_STRING, "Companion", "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class PlaybackState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final long bufferPosition;
    private final long playPosition;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/videoplayer/PlaybackState$Companion;", Utils.Str.EMPTY_STRING, "<init>", "()V", "fromList", "Lio/flutter/plugins/videoplayer/PlaybackState;", "pigeonVar_list", Utils.Str.EMPTY_STRING, "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaybackState fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
            return new PlaybackState(jLongValue, ((Long) obj2).longValue());
        }

        private Companion() {
        }
    }

    public PlaybackState(long j, long j2) {
        this.playPosition = j;
        this.bufferPosition = j2;
    }

    public static /* synthetic */ PlaybackState copy$default(PlaybackState playbackState, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = playbackState.playPosition;
        }
        if ((i & 2) != 0) {
            j2 = playbackState.bufferPosition;
        }
        return playbackState.copy(j, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPlayPosition() {
        return this.playPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBufferPosition() {
        return this.bufferPosition;
    }

    @NotNull
    public final PlaybackState copy(long playPosition, long bufferPosition) {
        return new PlaybackState(playPosition, bufferPosition);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof PlaybackState)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(toList(), ((PlaybackState) other).toList());
    }

    public final long getBufferPosition() {
        return this.bufferPosition;
    }

    public final long getPlayPosition() {
        return this.playPosition;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(this.playPosition), Long.valueOf(this.bufferPosition)});
    }

    @NotNull
    public String toString() {
        return "PlaybackState(playPosition=" + this.playPosition + ", bufferPosition=" + this.bufferPosition + ")";
    }
}
