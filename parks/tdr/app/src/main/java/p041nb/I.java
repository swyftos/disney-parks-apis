package p041nb;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: CommentLexers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnb/I;", "Lnb/G;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "k", "()B", "", "f", "()Z", "", "expected", "Lza/G;", "m", "(C)V", "F", "", "J", "()I", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I extends G {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(String source) {
        super(source);
        C1346t.f(source, "source");
    }

    @Override // p041nb.JsonReader
    public byte F() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ;
        return C1445b.a(strC.charAt(iJ));
    }

    @Override // p041nb.G, p041nb.JsonReader
    public int J() {
        int i;
        int iF0 = this.currentPosition;
        if (iF0 == -1) {
            return iF0;
        }
        String strC = C();
        while (iF0 < strC.length()) {
            char cCharAt = strC.charAt(iF0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i = iF0 + 1) >= strC.length()) {
                    break;
                }
                char cCharAt2 = strC.charAt(i);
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

    @Override // p041nb.G, p041nb.JsonReader
    public boolean f() {
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            return false;
        }
        return D(C().charAt(iJ));
    }

    @Override // p041nb.G, p041nb.JsonReader
    public byte k() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ + 1;
        return C1445b.a(strC.charAt(iJ));
    }

    @Override // p041nb.G, p041nb.JsonReader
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
