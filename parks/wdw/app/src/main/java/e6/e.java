package e6;

import androidx.preference.Preference;
import com.google.common.collect.y0;
import h6.q0;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class e implements z {
    protected final d0.c b = new d0.c();

    protected e() {
    }

    private int l() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void m(int i) {
        o(-1, -9223372036854775807L, i, false);
    }

    private void n(int i) {
        o(getCurrentMediaItemIndex(), -9223372036854775807L, i, true);
    }

    private void p(long j, int i) {
        o(getCurrentMediaItemIndex(), j, i, false);
    }

    private void q(int i, int i2) {
        o(i, -9223372036854775807L, i2, false);
    }

    private void r(int i) {
        int iJ = j();
        if (iJ == -1) {
            m(i);
        } else if (iJ == getCurrentMediaItemIndex()) {
            n(i);
        } else {
            q(iJ, i);
        }
    }

    private void s(long j, int i) {
        long currentPosition = getCurrentPosition() + j;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        p(Math.max(currentPosition, 0L), i);
    }

    private void t(int i) {
        int iK = k();
        if (iK == -1) {
            m(i);
        } else if (iK == getCurrentMediaItemIndex()) {
            n(i);
        } else {
            q(iK, i);
        }
    }

    @Override // e6.z
    public final void c(r rVar) {
        u(y0.y(rVar));
    }

    @Override // e6.z
    public final void clearMediaItems() {
        removeMediaItems(0, Preference.DEFAULT_ORDER);
    }

    @Override // e6.z
    public final int getBufferedPercentage() {
        if (!isCommandAvailable(16)) {
            return 0;
        }
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return q0.o(q0.e1(bufferedPosition, duration), 0, 100);
    }

    @Override // e6.z
    public final long getContentDuration() {
        d0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -9223372036854775807L;
        }
        return currentTimeline.n(getCurrentMediaItemIndex(), this.b).d();
    }

    @Override // e6.z
    public final r getCurrentMediaItem() {
        d0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return null;
        }
        return currentTimeline.n(getCurrentMediaItemIndex(), this.b).c;
    }

    @Override // e6.z
    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // e6.z
    public final boolean hasNextMediaItem() {
        return j() != -1;
    }

    @Override // e6.z
    public final boolean hasPreviousMediaItem() {
        return k() != -1;
    }

    @Override // e6.z
    public final boolean isCommandAvailable(int i) {
        return getAvailableCommands().b(i);
    }

    @Override // e6.z
    public final boolean isCurrentMediaItemDynamic() {
        d0 currentTimeline = getCurrentTimeline();
        return !currentTimeline.q() && currentTimeline.n(getCurrentMediaItemIndex(), this.b).i;
    }

    @Override // e6.z
    public final boolean isCurrentMediaItemLive() {
        d0 currentTimeline = getCurrentTimeline();
        return !currentTimeline.q() && currentTimeline.n(getCurrentMediaItemIndex(), this.b).f();
    }

    @Override // e6.z
    public final boolean isCurrentMediaItemSeekable() {
        d0 currentTimeline = getCurrentTimeline();
        return !currentTimeline.q() && currentTimeline.n(getCurrentMediaItemIndex(), this.b).h;
    }

    @Override // e6.z
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    public final int j() {
        d0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.e(getCurrentMediaItemIndex(), l(), getShuffleModeEnabled());
    }

    public final int k() {
        d0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.l(getCurrentMediaItemIndex(), l(), getShuffleModeEnabled());
    }

    protected abstract void o(int i, long j, int i2, boolean z);

    @Override // e6.z
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // e6.z
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // e6.z
    public final void seekBack() {
        s(-getSeekBackIncrement(), 11);
    }

    @Override // e6.z
    public final void seekForward() {
        s(getSeekForwardIncrement(), 12);
    }

    @Override // e6.z
    public final void seekTo(long j) {
        p(j, 5);
    }

    @Override // e6.z
    public final void seekToDefaultPosition() {
        q(getCurrentMediaItemIndex(), 4);
    }

    @Override // e6.z
    public final void seekToNext() {
        if (getCurrentTimeline().q() || isPlayingAd()) {
            m(9);
            return;
        }
        if (hasNextMediaItem()) {
            r(9);
        } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
            q(getCurrentMediaItemIndex(), 9);
        } else {
            m(9);
        }
    }

    @Override // e6.z
    public final void seekToPrevious() {
        if (getCurrentTimeline().q() || isPlayingAd()) {
            m(7);
            return;
        }
        boolean zHasPreviousMediaItem = hasPreviousMediaItem();
        if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
            if (zHasPreviousMediaItem) {
                t(7);
                return;
            } else {
                m(7);
                return;
            }
        }
        if (!zHasPreviousMediaItem || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
            p(0L, 7);
        } else {
            t(7);
        }
    }

    public final void u(List<r> list) {
        setMediaItems(list, true);
    }

    @Override // e6.z
    public final void seekTo(int i, long j) {
        o(i, j, 10, false);
    }
}
