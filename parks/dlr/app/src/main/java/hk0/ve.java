package hk0;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ve {
    public final boolean a;

    public ve() {
        this(0);
    }

    public final bg a(int i, int i2, int i3, int i4) throws to {
        try {
            if (!this.a) {
                return new x2(i, i2, i3, i4);
            }
            AtomicLong atomicLong = np.c;
            yk audioRecordWrapper = aj.a;
            Intrinsics.checkNotNullExpressionValue(audioRecordWrapper, "getInstance()");
            Intrinsics.checkNotNullParameter(audioRecordWrapper, "audioRecordWrapper");
            np npVar = new np(audioRecordWrapper, np.c.incrementAndGet());
            audioRecordWrapper.b(i, i2, i3, i4);
            return npVar;
        } catch (Exception e) {
            throw new to("Failed to create AudioRecorder", e, rn.AUDIO_RECORDER);
        }
    }

    public /* synthetic */ ve(int i) {
        this(false);
    }

    public ve(boolean z) {
        this.a = z;
    }
}
