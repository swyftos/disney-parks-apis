package p182nb;

import Ua.s;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CommentLexers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnb/I;", "Lnb/G;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "k", "()B", "", "f", "()Z", "", "expected", "Lza/G;", "m", "(C)V", "F", "", "J", "()I", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I extends G {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(String source) {
        super(source);
        C4448t.f(source, "source");
    }

    @Override // p182nb.JsonReader
    public byte F() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ;
        return C4716b.a(strC.charAt(iJ));
    }

    @Override // p182nb.G, p182nb.JsonReader
    public int J() {
        int i10;
        int iF0 = this.currentPosition;
        if (iF0 == -1) {
            return iF0;
        }
        String strC = C();
        while (iF0 < strC.length()) {
            char cCharAt = strC.charAt(iF0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iF0 + 1) >= strC.length()) {
                    break;
                }
                char cCharAt2 = strC.charAt(i10);
                if (cCharAt2 == '*') {
                    int iG0 = s.g0(strC, "*/", iF0 + 2, false, 4, null);
                    if (iG0 == -1) {
                        this.currentPosition = strC.length();
                        JsonReader.z(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iF0 = iG0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iF0 = s.f0(strC, '\n', iF0 + 2, false, 4, null);
                    if (iF0 == -1) {
                        iF0 = strC.length();
                    }
                }
            }
            iF0++;
        }
        this.currentPosition = iF0;
        return iF0;
    }

    @Override // p182nb.G, p182nb.JsonReader
    public boolean f() {
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            return false;
        }
        return D(C().charAt(iJ));
    }

    @Override // p182nb.G, p182nb.JsonReader
    public byte k() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ + 1;
        return C4716b.a(strC.charAt(iJ));
    }

    @Override // p182nb.G, p182nb.JsonReader
    public void m(char expected) {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            this.currentPosition = -1;
            P(expected);
        }
        char cCharAt = strC.charAt(iJ);
        this.currentPosition = iJ + 1;
        if (cCharAt == expected) {
            return;
        }
        P(expected);
    }
}
