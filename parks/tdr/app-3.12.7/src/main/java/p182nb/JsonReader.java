package p182nb;

import Ua.s;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.JsonDecodingException;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: nb.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: AbstractJsonLexer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b+\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u000fH&¢\u0006\u0004\b%\u0010\u0011J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0011J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020*H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001f¢\u0006\u0004\b-\u0010\u0003J\u0015\u0010/\u001a\u00020&2\u0006\u0010.\u001a\u00020&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020*H&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020*H\u0004¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020&H\u0016¢\u0006\u0004\b4\u0010(J\u0017\u00106\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H&¢\u0006\u0004\b8\u00109J!\u0010<\u001a\u0004\u0018\u00010\n2\u0006\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u000fH&¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0004\u0018\u00010\n2\u0006\u0010;\u001a\u00020\u000f¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u001f¢\u0006\u0004\b@\u0010\u0003J\u001f\u0010B\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\fJ\u000f\u0010C\u001a\u00020\nH&¢\u0006\u0004\bC\u0010\u000eJ\r\u0010D\u001a\u00020\n¢\u0006\u0004\bD\u0010\u000eJ'\u0010E\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0005¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\n¢\u0006\u0004\bG\u0010\u000eJ\r\u0010H\u001a\u00020\n¢\u0006\u0004\bH\u0010\u000eJ\u001f\u0010K\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0004H\u0014¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020\u000f¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010\u000eJ\u0015\u0010R\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\n¢\u0006\u0004\bR\u0010SJ)\u0010W\u001a\u00020V2\u0006\u0010T\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010U\u001a\u00020\n¢\u0006\u0004\bW\u0010XJ\r\u0010Z\u001a\u00020Y¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020Y¢\u0006\u0004\b\\\u0010[J\r\u0010]\u001a\u00020\u000f¢\u0006\u0004\b]\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b^\u0010NR\u0014\u0010a\u001a\u00020_8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010bR&\u0010k\u001a\u00060dj\u0002`e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0014\u0010\u0016\u001a\u00020\u00158$X¤\u0004¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006n"}, d2 = {"Lnb/a;", "", "<init>", "()V", "", "lastPosition", "current", "c", "(II)I", "currentPosition", "", "u", "(II)Ljava/lang/String;", "L", "()Ljava/lang/String;", "", "Q", "()Z", "startPosition", "b", "(I)I", "", "source", "startPos", "d", "(Ljava/lang/CharSequence;I)I", "B", "start", "g", "(I)Z", "literalSuffix", "Lza/G;", "i", "(Ljava/lang/String;I)V", "w", "position", "H", "f", "", "k", "()B", "M", "", "D", "(C)Z", "x", "expected", "l", "(B)B", "m", "(C)V", "P", "F", "doConsume", "N", "(Z)Z", "J", "()I", "keyToMatch", "isLenient", "E", "(Ljava/lang/String;Z)Ljava/lang/String;", "G", "(Z)Ljava/lang/String;", "v", "endPos", "K", "j", "q", "r", "(Ljava/lang/CharSequence;II)Ljava/lang/String;", "t", "s", "fromIndex", "toIndex", "e", "(II)V", "allowLenientStrings", "I", "(Z)V", "toString", "key", "A", "(Ljava/lang/String;)V", "message", "hint", "", "y", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/Void;", "", "n", "()J", "p", "h", "a", "Lnb/u;", "Lnb/u;", "path", "Ljava/lang/String;", "peekedString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "getEscapedString", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "escapedString", "C", "()Ljava/lang/CharSequence;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class JsonReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public int currentPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String peekedString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final u path = new u();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private StringBuilder escapedString = new StringBuilder();

    private final int B(CharSequence source, int currentPosition) {
        char cCharAt = source.charAt(currentPosition);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        z(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final String L() {
        String str = this.peekedString;
        C4448t.c(str);
        this.peekedString = null;
        return str;
    }

    public static /* synthetic */ boolean O(JsonReader jsonReader, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return jsonReader.N(z10);
    }

    private final boolean Q() {
        return C().charAt(this.currentPosition - 1) != '\"';
    }

    private final int b(int startPosition) {
        int iH = H(startPosition);
        if (iH == -1) {
            z(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i10 = iH + 1;
        char cCharAt = C().charAt(iH);
        if (cCharAt == 'u') {
            return d(C(), i10);
        }
        char cB = C4716b.b(cCharAt);
        if (cB != 0) {
            this.escapedString.append(cB);
            return i10;
        }
        z(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final int c(int lastPosition, int current) {
        e(lastPosition, current);
        return b(current + 1);
    }

    private final int d(CharSequence source, int startPos) {
        int i10 = startPos + 4;
        if (i10 < source.length()) {
            this.escapedString.append((char) ((B(source, startPos) << 12) + (B(source, startPos + 1) << 8) + (B(source, startPos + 2) << 4) + B(source, startPos + 3)));
            return i10;
        }
        this.currentPosition = startPos;
        w();
        if (this.currentPosition + 4 < source.length()) {
            return d(source, this.currentPosition);
        }
        z(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean g(int start) {
        int iH = H(start);
        if (iH >= C().length() || iH == -1) {
            z(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i10 = iH + 1;
        int iCharAt = C().charAt(iH) | ' ';
        if (iCharAt == 102) {
            i("alse", i10);
            return false;
        }
        if (iCharAt == 116) {
            i("rue", i10);
            return true;
        }
        z(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final void i(String literalSuffix, int current) {
        if (C().length() - current < literalSuffix.length()) {
            z(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = literalSuffix.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (literalSuffix.charAt(i10) != (C().charAt(current + i10) | ' ')) {
                z(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.currentPosition = current + literalSuffix.length();
    }

    private static final double o(long j10, boolean z10) {
        if (!z10) {
            return Math.pow(10.0d, -j10);
        }
        if (z10) {
            return Math.pow(10.0d, j10);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String u(int lastPosition, int currentPosition) {
        e(lastPosition, currentPosition);
        String string = this.escapedString.toString();
        C4448t.e(string, "toString(...)");
        this.escapedString.setLength(0);
        return string;
    }

    public static /* synthetic */ Void z(JsonReader jsonReader, String str, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i11 & 2) != 0) {
            i10 = jsonReader.currentPosition;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return jsonReader.y(str, i10, str2);
    }

    public final void A(String key) {
        C4448t.f(key, "key");
        int iM0 = s.m0(K(0, this.currentPosition), key, 0, false, 6, null);
        throw new JsonDecodingException("Encountered an unknown key '" + key + "' at offset " + iM0 + " at path: " + this.path.a() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) r.h(C(), iM0)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract CharSequence C();

    protected final boolean D(char c10) {
        return (c10 == ',' || c10 == ':' || c10 == ']' || c10 == '}') ? false : true;
    }

    public abstract String E(String keyToMatch, boolean isLenient);

    public byte F() {
        CharSequence charSequenceC = C();
        int i10 = this.currentPosition;
        while (true) {
            int iH = H(i10);
            if (iH == -1) {
                this.currentPosition = iH;
                return (byte) 10;
            }
            char cCharAt = charSequenceC.charAt(iH);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.currentPosition = iH;
                return C4716b.a(cCharAt);
            }
            i10 = iH + 1;
        }
    }

    public final String G(boolean isLenient) {
        String strQ;
        byte bF = F();
        if (isLenient) {
            if (bF != 1 && bF != 0) {
                return null;
            }
            strQ = s();
        } else {
            if (bF != 1) {
                return null;
            }
            strQ = q();
        }
        this.peekedString = strQ;
        return strQ;
    }

    public abstract int H(int position);

    public final void I(boolean allowLenientStrings) {
        ArrayList arrayList = new ArrayList();
        byte bF = F();
        if (bF != 8 && bF != 6) {
            s();
            return;
        }
        while (true) {
            byte bF2 = this.F();
            if (bF2 != 1) {
                if (bF2 == 8 || bF2 == 6) {
                    arrayList.add(Byte.valueOf(bF2));
                } else if (bF2 == 9) {
                    if (((Number) C4423q.x0(arrayList)).byteValue() != 8) {
                        throw r.e(this.currentPosition, "found ] instead of } at path: " + this.path, this.C());
                    }
                    C4423q.J(arrayList);
                } else if (bF2 == 7) {
                    if (((Number) C4423q.x0(arrayList)).byteValue() != 6) {
                        throw r.e(this.currentPosition, "found } instead of ] at path: " + this.path, this.C());
                    }
                    C4423q.J(arrayList);
                } else if (bF2 == 10) {
                    z(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                this.k();
                if (arrayList.size() == 0) {
                    return;
                } else {
                    this = this;
                }
            } else if (allowLenientStrings) {
                this.s();
            } else {
                this.j();
            }
        }
    }

    public abstract int J();

    public String K(int startPos, int endPos) {
        return C().subSequence(startPos, endPos).toString();
    }

    public final boolean M() {
        int iJ = J();
        CharSequence charSequenceC = C();
        if (iJ >= charSequenceC.length() || iJ == -1 || charSequenceC.charAt(iJ) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    public final boolean N(boolean doConsume) {
        int iH = H(J());
        int length = C().length() - iH;
        if (length < 4 || iH == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != C().charAt(iH + i10)) {
                return false;
            }
        }
        if (length > 4 && C4716b.a(C().charAt(iH + 4)) == 0) {
            return false;
        }
        if (!doConsume) {
            return true;
        }
        this.currentPosition = iH + 4;
        return true;
    }

    protected final void P(char expected) {
        int i10 = this.currentPosition;
        if (i10 > 0 && expected == '\"') {
            try {
                this.currentPosition = i10 - 1;
                String strS = s();
                this.currentPosition = i10;
                if (C4448t.a(strS, "null")) {
                    y("Expected string literal but 'null' literal was found", this.currentPosition - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th) {
                this.currentPosition = i10;
                throw th;
            }
        }
        String strC = C4716b.c(C4716b.a(expected));
        int i11 = this.currentPosition;
        int i12 = i11 - 1;
        z(this, "Expected " + strC + ", but had '" + ((i11 == C().length() || i12 < 0) ? "EOF" : String.valueOf(C().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new KotlinNothingValueException();
    }

    protected void e(int fromIndex, int toIndex) {
        this.escapedString.append(C(), fromIndex, toIndex);
    }

    public abstract boolean f();

    public final boolean h() {
        boolean z10;
        int iJ = J();
        if (iJ == C().length()) {
            z(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (C().charAt(iJ) == '\"') {
            iJ++;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zG = g(iJ);
        if (!z10) {
            return zG;
        }
        if (this.currentPosition == C().length()) {
            z(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (C().charAt(this.currentPosition) == '\"') {
            this.currentPosition++;
            return zG;
        }
        z(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String j();

    public abstract byte k();

    public final byte l(byte expected) {
        byte bK = k();
        if (bK == expected) {
            return bK;
        }
        String strC = C4716b.c(expected);
        int i10 = this.currentPosition;
        int i11 = i10 - 1;
        z(this, "Expected " + strC + ", but had '" + ((i10 == C().length() || i11 < 0) ? "EOF" : String.valueOf(C().charAt(i11))) + "' instead", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public abstract void m(char expected);

    public final long n() {
        boolean z10;
        boolean z11;
        int iH = H(J());
        if (iH >= C().length() || iH == -1) {
            z(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (C().charAt(iH) == '\"') {
            iH++;
            if (iH == C().length()) {
                z(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iH;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        loop0: while (true) {
            z11 = false;
            while (true) {
                if (i10 == C().length()) {
                    break loop0;
                }
                char cCharAt = C().charAt(i10);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z12) {
                    if (i10 == iH) {
                        z(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    i10++;
                    z12 = true;
                } else if (cCharAt != '-' || !z12) {
                    if (cCharAt != '+' || !z12) {
                        if (cCharAt != '-') {
                            if (C4716b.a(cCharAt) != 0) {
                                break loop0;
                            }
                            i10++;
                            int i11 = cCharAt - '0';
                            if (i11 < 0 || i11 >= 10) {
                                z(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            if (z12) {
                                j11 = (j11 * ((long) 10)) + ((long) i11);
                            } else {
                                j10 = (j10 * ((long) 10)) - ((long) i11);
                                if (j10 > 0) {
                                    z(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new KotlinNothingValueException();
                                }
                            }
                        } else {
                            if (i10 != iH) {
                                z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            i10++;
                            z13 = true;
                        }
                    } else {
                        if (i10 == iH) {
                            z(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                        i10++;
                    }
                }
                z11 = true;
            }
            if (i10 == iH) {
                z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i10++;
        }
        boolean z14 = i10 != iH;
        if (iH == i10 || (z13 && iH == i10 - 1)) {
            z(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (!z14) {
                z(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (C().charAt(i10) != '\"') {
                z(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i10++;
        }
        this.currentPosition = i10;
        if (z12) {
            double dO = j10 * o(j11, z11);
            if (dO > 9.223372036854776E18d || dO < -9.223372036854776E18d) {
                z(this, "Numeric value overflow", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (Math.floor(dO) != dO) {
                z(this, "Can't convert " + dO + " to Long", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j10 = (long) dO;
        }
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        z(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final long p() {
        long jN = n();
        if (k() == 10) {
            return jN;
        }
        C4716b.c((byte) 10);
        int i10 = this.currentPosition;
        int i11 = i10 - 1;
        z(this, "Expected input to contain a single valid number, but got '" + ((i10 == C().length() || i11 < 0) ? "EOF" : String.valueOf(C().charAt(i11))) + "' after it", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String q() {
        return this.peekedString != null ? L() : j();
    }

    protected final String r(CharSequence source, int startPosition, int current) {
        JsonReader jsonReader;
        C4448t.f(source, "source");
        char cCharAt = source.charAt(current);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iH = this.H(this.c(startPosition, current));
                if (iH == -1) {
                    z(this, "Unexpected EOF", iH, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                jsonReader = this;
                z10 = true;
                startPosition = iH;
                current = startPosition;
            } else {
                jsonReader = this;
                current++;
                if (current >= source.length()) {
                    jsonReader.e(startPosition, current);
                    int iH2 = jsonReader.H(current);
                    if (iH2 == -1) {
                        z(jsonReader, "Unexpected EOF", iH2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    startPosition = iH2;
                    current = startPosition;
                    z10 = true;
                } else {
                    continue;
                }
            }
            JsonReader jsonReader2 = jsonReader;
            cCharAt = source.charAt(current);
            this = jsonReader2;
        }
        JsonReader jsonReader3 = this;
        String strK = !z10 ? jsonReader3.K(startPosition, current) : jsonReader3.u(startPosition, current);
        jsonReader3.currentPosition = current + 1;
        return strK;
    }

    public final String s() {
        if (this.peekedString != null) {
            return L();
        }
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            z(this, "EOF", iJ, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bA = C4716b.a(C().charAt(iJ));
        if (bA == 1) {
            return q();
        }
        if (bA != 0) {
            z(this, "Expected beginning of the string, but got " + C().charAt(iJ), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z10 = false;
        while (C4716b.a(C().charAt(iJ)) == 0) {
            iJ++;
            if (iJ >= C().length()) {
                e(this.currentPosition, iJ);
                int iH = H(iJ);
                if (iH == -1) {
                    this.currentPosition = iJ;
                    return u(0, 0);
                }
                iJ = iH;
                z10 = true;
            }
        }
        String strK = !z10 ? K(this.currentPosition, iJ) : u(this.currentPosition, iJ);
        this.currentPosition = iJ;
        return strK;
    }

    public final String t() {
        String strS = s();
        if (!C4448t.a(strS, "null") || !Q()) {
            return strS;
        }
        z(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.currentPosition + ')';
    }

    public final void v() {
        this.peekedString = null;
    }

    public final void x() {
        if (k() == 10) {
            return;
        }
        z(this, "Expected EOF after parsing, but had " + C().charAt(this.currentPosition - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final Void y(String message, int position, String hint) {
        String str;
        C4448t.f(message, "message");
        C4448t.f(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw r.e(position, message + " at path: " + this.path.a() + str, C());
    }

    public void w() {
    }
}
