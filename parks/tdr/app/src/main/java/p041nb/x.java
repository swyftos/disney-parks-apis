package p041nb;

import Pa.f;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: JsonToStringWriter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006'"}, d2 = {"Lnb/x;", "Lnb/o;", "<init>", "()V", "", "firstEscapedChar", "currentSize", "", "string", "Lza/G;", "e", "(IILjava/lang/String;)V", "expected", "f", "(I)V", "oldSize", "additional", "g", "(II)I", "", "value", "c", "(J)V", "", "char", "a", "(C)V", "text", "d", "(Ljava/lang/String;)V", "b", "h", "toString", "()Ljava/lang/String;", "", "[C", "array", "I", "size", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class x implements o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private char[] array = C1448e.c.d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int size;

    private final void e(int firstEscapedChar, int currentSize, String string) {
        byte b;
        int length = string.length();
        while (firstEscapedChar < length) {
            int iG = g(currentSize, 2);
            char cCharAt = string.charAt(firstEscapedChar);
            if (cCharAt >= J.a().length || (b = J.a()[cCharAt]) == 0) {
                int i = iG + 1;
                this.array[iG] = cCharAt;
                currentSize = i;
            } else if (b == 1) {
                String str = J.b()[cCharAt];
                C1346t.c(str);
                int iG2 = g(iG, str.length());
                str.getChars(0, str.length(), this.array, iG2);
                currentSize = iG2 + str.length();
                this.size = currentSize;
            } else {
                char[] cArr = this.array;
                cArr[iG] = '\\';
                cArr[iG + 1] = (char) b;
                currentSize = iG + 2;
                this.size = currentSize;
            }
            firstEscapedChar++;
        }
        int iG3 = g(currentSize, 1);
        this.array[iG3] = '\"';
        this.size = iG3 + 1;
    }

    private final void f(int expected) {
        g(this.size, expected);
    }

    private final int g(int oldSize, int additional) {
        int i = additional + oldSize;
        char[] cArr = this.array;
        if (cArr.length <= i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, f.c(i, oldSize * 2));
            C1346t.e(cArrCopyOf, "copyOf(...)");
            this.array = cArrCopyOf;
        }
        return oldSize;
    }

    @Override // p041nb.o
    public void a(char c) {
        f(1);
        char[] cArr = this.array;
        int i = this.size;
        this.size = i + 1;
        cArr[i] = c;
    }

    @Override // p041nb.o
    public void b(String text) {
        C1346t.f(text, "text");
        f(text.length() + 2);
        char[] cArr = this.array;
        int i = this.size;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < J.a().length && J.a()[c] != 0) {
                e(i4 - i2, i4, text);
                return;
            }
        }
        cArr[i3] = '\"';
        this.size = i3 + 1;
    }

    @Override // p041nb.o
    public void c(long value) {
        d(String.valueOf(value));
    }

    @Override // p041nb.o
    public void d(String text) {
        C1346t.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        f(length);
        text.getChars(0, text.length(), this.array, this.size);
        this.size += length;
    }

    public void h() {
        C1448e.c.c(this.array);
    }

    public String toString() {
        return new String(this.array, 0, this.size);
    }
}
