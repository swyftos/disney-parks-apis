package apptentive.com.android.feedback.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamSearcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/utils/StreamSearcher;", "", "pattern", "", "([B)V", "borders", "", "preProcess", "", "search", "", "stream", "Ljava/io/InputStream;", "setPattern", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StreamSearcher {
    public static final int MAX_PATTERN_LENGTH = 1024;
    private int[] borders;
    private byte[] pattern;

    public StreamSearcher(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "pattern");
        this.pattern = bArr;
        this.borders = new int[bArr.length + 1];
        setPattern(bArr);
    }

    private final void setPattern(byte[] pattern) {
        byte[] bArrCopyOf = Arrays.copyOf(pattern, pattern.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(pattern, pattern.size)");
        this.pattern = bArrCopyOf;
        this.borders = new int[pattern.length + 1];
        preProcess();
    }

    public final long search(InputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        long j = 0;
        int i = 0;
        do {
            int i2 = stream.read();
            if (i2 == -1) {
                return -1L;
            }
            j++;
            while (i >= 0 && ((byte) i2) != this.pattern[i]) {
                i = this.borders[i];
            }
            i++;
        } while (i != this.pattern.length);
        return j;
    }

    private final void preProcess() {
        int i = 0;
        int i2 = -1;
        this.borders[0] = -1;
        while (i < this.pattern.length) {
            while (i2 >= 0) {
                byte[] bArr = this.pattern;
                if (bArr[i] == bArr[i2]) {
                    break;
                } else {
                    i2 = this.borders[i2];
                }
            }
            i++;
            i2++;
            this.borders[i] = i2;
        }
    }
}
