package p041nb;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Lnb/G;", "Lnb/a;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "position", "H", "(I)I", "", "k", "()B", "", "f", "()Z", "J", "()I", "", "expected", "Lza/G;", "m", "(C)V", "j", "()Ljava/lang/String;", "keyToMatch", "isLenient", "E", "(Ljava/lang/String;Z)Ljava/lang/String;", "e", "Ljava/lang/String;", "R", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class G extends JsonReader {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String source;

    public G(String source) {
        C1346t.f(source, "source");
        this.source = source;
    }

    @Override // p041nb.JsonReader
    public String E(String keyToMatch, boolean isLenient) {
        C1346t.f(keyToMatch, "keyToMatch");
        int i = this.currentPosition;
        try {
            if (k() == 6 && C1346t.a(G(isLenient), keyToMatch)) {
                v();
                if (k() == 5) {
                    return G(isLenient);
                }
            }
            return null;
        } finally {
            this.currentPosition = i;
            v();
        }
    }

    @Override // p041nb.JsonReader
    public int H(int position) {
        if (position < C().length()) {
            return position;
        }
        return -1;
    }

    @Override // p041nb.JsonReader
    public int J() {
        char cCharAt;
        int i = this.currentPosition;
        if (i == -1) {
            return i;
        }
        String strC = C();
        while (i < strC.length() && ((cCharAt = strC.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.currentPosition = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p041nb.JsonReader
    /* JADX INFO: renamed from: R, reason: from getter and merged with bridge method [inline-methods] */
    public String C() {
        return this.source;
    }

    @Override // p041nb.JsonReader
    public boolean f() {
        int i = this.currentPosition;
        if (i == -1) {
            return false;
        }
        String strC = C();
        while (i < strC.length()) {
            char cCharAt = strC.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i;
                return D(cCharAt);
            }
            i++;
        }
        this.currentPosition = i;
        return false;
    }

    @Override // p041nb.JsonReader
    public String j() {
        m('\"');
        int i = this.currentPosition;
        int iF0 = s.f0(C(), '\"', i, false, 4, null);
        if (iF0 != -1) {
            for (int i2 = i; i2 < iF0; i2++) {
                if (C().charAt(i2) == '\\') {
                    return r(C(), this.currentPosition, i2);
                }
            }
            this.currentPosition = iF0 + 1;
            String strSubstring = C().substring(i, iF0);
            C1346t.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        s();
        String strC = C1445b.c((byte) 1);
        int i3 = this.currentPosition;
        JsonReader.z(this, "Expected " + strC + ", but had '" + ((i3 == C().length() || i3 < 0) ? "EOF" : String.valueOf(C().charAt(i3))) + "' instead", i3, null, 4, null);
        throw new KotlinNothingValueException();
    }

    @Override // p041nb.JsonReader
    public byte k() {
        String strC = C();
        int i = this.currentPosition;
        while (i != -1 && i < strC.length()) {
            int i2 = i + 1;
            char cCharAt = strC.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i2;
                return C1445b.a(cCharAt);
            }
            i = i2;
        }
        this.currentPosition = strC.length();
        return (byte) 10;
    }

    @Override // p041nb.JsonReader
    public void m(char expected) {
        if (this.currentPosition == -1) {
            P(expected);
        }
        String strC = C();
        int i = this.currentPosition;
        while (i < strC.length()) {
            int i2 = i + 1;
            char cCharAt = strC.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i2;
                if (cCharAt == expected) {
                    return;
                } else {
                    P(expected);
                }
            }
            i = i2;
        }
        this.currentPosition = -1;
        P(expected);
    }
}
