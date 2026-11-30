package e7;

import b7.d0;
import e6.e0;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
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
                h6.t.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.a = e0Var;
            this.b = iArr;
            this.c = i;
        }
    }

    public interface b {
        r[] a(a[] aVarArr, f7.d dVar, d0.b bVar, e6.d0 d0Var);
    }

    boolean a(int i, long j);

    boolean b(int i, long j);

    default boolean c(long j, c7.f fVar, List<? extends c7.n> list) {
        return false;
    }

    void d(long j, long j2, long j3, List<? extends c7.n> list, c7.o[] oVarArr);

    void disable();

    void enable();

    int evaluateQueueSize(long j, List<? extends c7.n> list);

    androidx.media3.common.a getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z) {
    }

    void onPlaybackSpeed(float f);

    default void onRebuffer() {
    }
}
