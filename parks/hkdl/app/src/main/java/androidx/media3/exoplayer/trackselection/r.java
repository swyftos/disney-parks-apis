package androidx.media3.exoplayer.trackselection;

import java.util.List;
import x5.e0;
import z6.d0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface r extends v {

    public static final class a {
        public final e0 a;
        public final int[] b;
        public final int c;

        public a(e0 e0Var, int... iArr) {
            this(e0Var, iArr, 0);
        }

        public a(e0 e0Var, int[] iArr, int i) {
            if (iArr.length == 0) {
                z5.v.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.a = e0Var;
            this.b = iArr;
            this.c = i;
        }
    }

    public interface b {
        r[] createTrackSelections(a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, d0.b bVar, x5.d0 d0Var);
    }

    void disable();

    void enable();

    int evaluateQueueSize(long j, List<? extends a7.n> list);

    boolean excludeTrack(int i, long j);

    androidx.media3.common.a getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    boolean isTrackExcluded(int i, long j);

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z) {
    }

    void onPlaybackSpeed(float f);

    default void onRebuffer() {
    }

    default boolean shouldCancelChunkLoad(long j, a7.f fVar, List<? extends a7.n> list) {
        return false;
    }

    void updateSelectedTrack(long j, long j2, long j3, List<? extends a7.n> list, a7.o[] oVarArr);
}
