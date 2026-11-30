package e7;

import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class t implements r {
    private final r a;

    public t(r rVar) {
        this.a = rVar;
    }

    @Override // e7.r
    public boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // e7.r
    public boolean b(int i, long j) {
        return this.a.b(i, j);
    }

    @Override // e7.r
    public boolean c(long j, c7.f fVar, List<? extends c7.n> list) {
        return this.a.c(j, fVar, list);
    }

    @Override // e7.r
    public void d(long j, long j2, long j3, List<? extends c7.n> list, c7.o[] oVarArr) {
        this.a.d(j, j2, j3, list, oVarArr);
    }

    @Override // e7.r
    public void disable() {
        this.a.disable();
    }

    @Override // e7.r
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

    @Override // e7.r
    public int evaluateQueueSize(long j, List<? extends c7.n> list) {
        return this.a.evaluateQueueSize(j, list);
    }

    public r f() {
        return this.a;
    }

    @Override // e7.v
    public int getIndexInTrackGroup(int i) {
        return this.a.getIndexInTrackGroup(i);
    }

    @Override // e7.r
    public int getSelectedIndex() {
        return this.a.getSelectedIndex();
    }

    @Override // e7.r
    public int getSelectedIndexInTrackGroup() {
        return this.a.getSelectedIndexInTrackGroup();
    }

    @Override // e7.r
    public Object getSelectionData() {
        return this.a.getSelectionData();
    }

    @Override // e7.r
    public int getSelectionReason() {
        return this.a.getSelectionReason();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // e7.v
    public int indexOf(int i) {
        return this.a.indexOf(i);
    }

    @Override // e7.v
    public int length() {
        return this.a.length();
    }

    @Override // e7.r
    public void onDiscontinuity() {
        this.a.onDiscontinuity();
    }

    @Override // e7.r
    public void onPlayWhenReadyChanged(boolean z) {
        this.a.onPlayWhenReadyChanged(z);
    }

    @Override // e7.r
    public void onPlaybackSpeed(float f) {
        this.a.onPlaybackSpeed(f);
    }

    @Override // e7.r
    public void onRebuffer() {
        this.a.onRebuffer();
    }
}
