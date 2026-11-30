package hk0;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x2 implements bg {
    public final Lazy a;

    public x2(int i, int i2, int i3, int i4) {
        this.a = LazyKt.lazy(new z1(i, i2, i3, i4));
    }

    @Override // hk0.bg
    public final int a(byte[] buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return h().read(buffer, 0, i);
    }

    @Override // hk0.bg
    public final int b(byte[] buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return h().read(buffer, 0, i, 1);
    }

    @Override // hk0.bg
    public final int c() {
        return h().getRecordingState();
    }

    @Override // hk0.bg
    public final int d() {
        return h().getState();
    }

    @Override // hk0.bg
    public final void e() throws y3 {
        yh.a.d("SingleAudioRecord#startRecording");
        try {
            h().startRecording();
            Unit unit = Unit.INSTANCE;
        } catch (IllegalStateException e) {
            throw new y3(e);
        }
    }

    @Override // hk0.bg
    public final boolean f() {
        return cf.a;
    }

    @Override // hk0.bg
    public final int g() {
        return h().getAudioSessionId();
    }

    public final AudioRecord h() {
        return (AudioRecord) this.a.getValue();
    }

    @Override // hk0.bg
    public final void a() {
        yh.a.d("SingleAudioRecord#release");
        h().release();
        Unit unit = Unit.INSTANCE;
    }

    @Override // hk0.bg
    public final void b() {
        yh.a.d("SingleAudioRecord#stop");
        h().stop();
        Unit unit = Unit.INSTANCE;
    }

    @Override // hk0.bg
    public final int c(ByteBuffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return h().read(buffer, i);
    }

    @Override // hk0.bg
    public final int d(ByteBuffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return h().read(buffer, i, 1);
    }

    @Override // hk0.bg
    public final int e(AudioTimestamp audioTimestamp) {
        Intrinsics.checkNotNullParameter(audioTimestamp, "audioTimestamp");
        if (cf.c) {
            return h().getTimestamp(audioTimestamp, 1);
        }
        return -3;
    }
}
