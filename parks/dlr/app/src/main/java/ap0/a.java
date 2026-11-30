package ap0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\f\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lap0/a;", "", "<init>", "()V", "", "seq", "", "index", "codePointOffset", "d", "(Ljava/lang/CharSequence;II)I", "c", "(Ljava/lang/CharSequence;I)I", "char", "a", "(I)I", "", "high", "low", "e", "(CC)I", "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    private a() {
    }

    public final int a(int i) {
        return i >= 65536 ? 2 : 1;
    }

    public final int b(@NotNull CharSequence seq, int index) {
        int i;
        Intrinsics.checkNotNullParameter(seq, "seq");
        char cCharAt = seq.charAt(index);
        if (Character.isHighSurrogate(cCharAt) && (i = index + 1) < seq.length()) {
            char cCharAt2 = seq.charAt(i);
            if (Character.isLowSurrogate(cCharAt2)) {
                return e(cCharAt, cCharAt2);
            }
        }
        return cCharAt;
    }

    public final int c(@NotNull CharSequence seq, int index) {
        Intrinsics.checkNotNullParameter(seq, "seq");
        int i = index - 1;
        char cCharAt = seq.charAt(i);
        if (Character.isLowSurrogate(cCharAt) && i > 0) {
            char cCharAt2 = seq.charAt(index - 2);
            if (Character.isHighSurrogate(cCharAt2)) {
                return e(cCharAt2, cCharAt);
            }
        }
        return cCharAt;
    }

    public final int d(@NotNull CharSequence seq, int index, int codePointOffset) {
        Intrinsics.checkNotNullParameter(seq, "seq");
        int length = seq.length();
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException();
        }
        if (codePointOffset < 0) {
            while (index > 0 && codePointOffset < 0) {
                int i = index - 1;
                index = (Character.isLowSurrogate(seq.charAt(i)) && i > 0 && Character.isHighSurrogate(seq.charAt(index + (-2)))) ? index - 2 : i;
                codePointOffset++;
            }
            if (codePointOffset >= 0) {
                return index;
            }
            throw new IndexOutOfBoundsException();
        }
        int i2 = 0;
        while (index < length && i2 < codePointOffset) {
            int i3 = index + 1;
            index = (Character.isHighSurrogate(seq.charAt(index)) && i3 < length && Character.isLowSurrogate(seq.charAt(i3))) ? index + 2 : i3;
            i2++;
        }
        if (i2 >= codePointOffset) {
            return index;
        }
        throw new IndexOutOfBoundsException();
    }

    public final int e(char high, char low) {
        return ((high << '\n') + low) - 56613888;
    }
}
