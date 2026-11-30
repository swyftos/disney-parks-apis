package androidx.media3.exoplayer.trackselection;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class t implements r {
    private final r a;

    public t(r rVar) {
        this.a = rVar;
    }

    public r a() {
        return this.a;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void disable() {
        this.a.disable();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void enable() {
        this.a.enable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.a.equals(((t) obj).a);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int evaluateQueueSize(long j, List<? extends a7.n> list) {
        return this.a.evaluateQueueSize(j, list);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public boolean excludeTrack(int i, long j) {
        return this.a.excludeTrack(i, j);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int getIndexInTrackGroup(int i) {
        return this.a.getIndexInTrackGroup(i);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectedIndex() {
        return this.a.getSelectedIndex();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectedIndexInTrackGroup() {
        return this.a.getSelectedIndexInTrackGroup();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public Object getSelectionData() {
        return this.a.getSelectionData();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectionReason() {
        return this.a.getSelectionReason();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int indexOf(int i) {
        return this.a.indexOf(i);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public boolean isTrackExcluded(int i, long j) {
        return this.a.isTrackExcluded(i, j);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int length() {
        return this.a.length();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onDiscontinuity() {
        this.a.onDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onPlayWhenReadyChanged(boolean z) {
        this.a.onPlayWhenReadyChanged(z);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onPlaybackSpeed(float f) {
        this.a.onPlaybackSpeed(f);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void onRebuffer() {
        this.a.onRebuffer();
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public boolean shouldCancelChunkLoad(long j, a7.f fVar, List<? extends a7.n> list) {
        return this.a.shouldCancelChunkLoad(j, fVar, list);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends a7.n> list, a7.o[] oVarArr) {
        this.a.updateSelectedTrack(j, j2, j3, list, oVarArr);
    }
}
