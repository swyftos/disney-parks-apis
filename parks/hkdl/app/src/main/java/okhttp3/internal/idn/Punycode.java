package okhttp3.internal.idn;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.e;
import okio.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010&R\u0018\u0010/\u001a\u00020\u0006*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lokhttp3/internal/idn/Punycode;", "", "<init>", "()V", "", "string", "", "pos", "limit", "Lokio/e;", "result", "", "encodeLabel", "(Ljava/lang/String;IILokio/e;)Z", "decodeLabel", "delta", "numpoints", "first", "adapt", "(IIZ)I", "requiresEncode", "(Ljava/lang/String;II)Z", "", "codePoints", "(Ljava/lang/String;II)Ljava/util/List;", "encode", "(Ljava/lang/String;)Ljava/lang/String;", "decode", "PREFIX_STRING", "Ljava/lang/String;", "getPREFIX_STRING", "()Ljava/lang/String;", "Lokio/g;", "PREFIX", "Lokio/g;", "getPREFIX", "()Lokio/g;", "BASE", "I", "TMIN", "TMAX", "SKEW", "DAMP", "INITIAL_BIAS", "INITIAL_N", "getPunycodeDigit", "(I)I", "punycodeDigit", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPunycode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Punycode.kt\nokhttp3/internal/idn/Punycode\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,329:1\n2393#2,14:330\n*S KotlinDebug\n*F\n+ 1 Punycode.kt\nokhttp3/internal/idn/Punycode\n*L\n108#1:330,14\n*E\n"})
public final class Punycode {
    private static final int BASE = 36;
    private static final int DAMP = 700;
    private static final int INITIAL_BIAS = 72;
    private static final int INITIAL_N = 128;
    private static final int SKEW = 38;
    private static final int TMAX = 26;
    private static final int TMIN = 1;
    public static final Punycode INSTANCE = new Punycode();
    private static final String PREFIX_STRING = "xn--";
    private static final g PREFIX = g.INSTANCE.d("xn--");

    private Punycode() {
    }

    private final int adapt(int delta, int numpoints, boolean first) {
        int i = first ? delta / DAMP : delta / 2;
        int i2 = i + (i / numpoints);
        int i3 = 0;
        while (i2 > 455) {
            i2 /= 35;
            i3 += 36;
        }
        return i3 + ((i2 * 36) / (i2 + SKEW));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [char] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    private final List<Integer> codePoints(String str, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            int iCharAt = str.charAt(i);
            if (CharsKt.isSurrogate(iCharAt)) {
                int i3 = i + 1;
                char cCharAt = i3 < i2 ? str.charAt(i3) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = 65536 + (((iCharAt & 1023) << 10) | (cCharAt & 1023));
                    i = i3;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean decodeLabel(String string, int pos, int limit, e result) {
        int i;
        int i2;
        int i3;
        int i4 = 1;
        if (!StringsKt.regionMatches(string, pos, PREFIX_STRING, 0, 4, true)) {
            result.z(string, pos, limit);
            return true;
        }
        int i5 = pos + 4;
        ArrayList arrayList = new ArrayList();
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) string, '-', limit, false, 4, (Object) null);
        char c = '0';
        char c2 = AbstractJsonLexerKt.BEGIN_LIST;
        char c3 = AbstractJsonLexerKt.BEGIN_OBJ;
        boolean z = false;
        if (iLastIndexOf$default >= i5) {
            while (i5 < iLastIndexOf$default) {
                int i6 = i5 + 1;
                char cCharAt = string.charAt(i5);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i5 = i6;
            }
            i5++;
        }
        int i7 = 128;
        int iAdapt = INITIAL_BIAS;
        int i8 = 0;
        while (i5 < limit) {
            int i9 = i4;
            boolean z2 = z;
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(36, IntCompanionObject.MAX_VALUE), 36);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                i = i8;
                int i10 = i9;
                while (i5 != limit) {
                    int i11 = i5 + 1;
                    char cCharAt2 = string.charAt(i5);
                    if ('a' <= cCharAt2 && cCharAt2 < c3) {
                        i2 = cCharAt2 - 'a';
                    } else if ('A' <= cCharAt2 && cCharAt2 < c2) {
                        i2 = cCharAt2 - 'A';
                    } else {
                        if (c > cCharAt2 || cCharAt2 >= ':') {
                            return z2;
                        }
                        i2 = cCharAt2 - 22;
                    }
                    int i12 = i10;
                    int i13 = i2 * i12;
                    int i14 = i;
                    if (i14 > IntCompanionObject.MAX_VALUE - i13) {
                        return z2;
                    }
                    i = i14 + i13;
                    if (first <= iAdapt) {
                        i3 = i9;
                    } else {
                        i3 = first >= iAdapt + 26 ? 26 : first - iAdapt;
                    }
                    if (i2 >= i3) {
                        int i15 = 36 - i3;
                        if (i12 > IntCompanionObject.MAX_VALUE / i15) {
                            return z2;
                        }
                        i10 = i12 * i15;
                        if (first != last) {
                            first += step;
                            i5 = i11;
                            c = '0';
                            c2 = AbstractJsonLexerKt.BEGIN_LIST;
                            c3 = AbstractJsonLexerKt.BEGIN_OBJ;
                        }
                    }
                    i5 = i11;
                }
                return z2;
            }
            i = i8;
            iAdapt = adapt(i - i8, arrayList.size() + 1, i8 == 0 ? i9 : z2);
            int size = i / (arrayList.size() + 1);
            if (i7 > IntCompanionObject.MAX_VALUE - size) {
                return z2;
            }
            i7 += size;
            int size2 = i % (arrayList.size() + 1);
            if (i7 > 1114111) {
                return z2;
            }
            arrayList.add(size2, Integer.valueOf(i7));
            i8 = size2 + 1;
            z = z2;
            i4 = i9;
            c = '0';
            c2 = AbstractJsonLexerKt.BEGIN_LIST;
            c3 = AbstractJsonLexerKt.BEGIN_OBJ;
        }
        boolean z3 = i4;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            result.H0(((Number) it.next()).intValue());
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean encodeLabel(String string, int pos, int limit, e result) {
        int i;
        int i2;
        int i3;
        int i4 = 1;
        if (!requiresEncode(string, pos, limit)) {
            result.z(string, pos, limit);
            return true;
        }
        result.s0(PREFIX);
        List<Integer> listCodePoints = codePoints(string, pos, limit);
        Iterator<Integer> it = listCodePoints.iterator();
        int i5 = 0;
        while (true) {
            i = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = it.next().intValue();
            if (iIntValue < 128) {
                result.writeByte(iIntValue);
                i5++;
            }
        }
        if (i5 > 0) {
            result.writeByte(45);
        }
        int iAdapt = INITIAL_BIAS;
        int i6 = 0;
        int i7 = i5;
        while (i7 < listCodePoints.size()) {
            Iterator<T> it2 = listCodePoints.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i8 = (iIntValue4 - i) * (i7 + 1);
            if (i6 > IntCompanionObject.MAX_VALUE - i8) {
                return false;
            }
            int i9 = i6 + i8;
            Iterator<Integer> it3 = listCodePoints.iterator();
            while (it3.hasNext()) {
                int iIntValue5 = it3.next().intValue();
                if (iIntValue5 < iIntValue4) {
                    if (i9 == Integer.MAX_VALUE) {
                        return false;
                    }
                    i9++;
                } else if (iIntValue5 == iIntValue4) {
                    IntProgression intProgressionStep = RangesKt.step(RangesKt.until(36, IntCompanionObject.MAX_VALUE), 36);
                    int first = intProgressionStep.getFirst();
                    int last = intProgressionStep.getLast();
                    int step = intProgressionStep.getStep();
                    if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                        i3 = i9;
                        while (true) {
                            if (first <= iAdapt) {
                                i2 = i4;
                            } else {
                                i2 = i4;
                                i4 = first >= iAdapt + 26 ? 26 : first - iAdapt;
                            }
                            if (i3 < i4) {
                                break;
                            }
                            int i10 = i3 - i4;
                            int i11 = 36 - i4;
                            result.writeByte(getPunycodeDigit(i4 + (i10 % i11)));
                            i3 = i10 / i11;
                            if (first == last) {
                                break;
                            }
                            first += step;
                            i4 = i2;
                        }
                    } else {
                        i2 = i4;
                        i3 = i9;
                    }
                    result.writeByte(getPunycodeDigit(i3));
                    int i12 = i7 + 1;
                    iAdapt = adapt(i9, i12, i7 == i5 ? i2 : false);
                    i7 = i12;
                    i9 = 0;
                    i4 = i2;
                }
            }
            i6 = i9 + 1;
            i = iIntValue4 + 1;
        }
        return i4;
    }

    private final int getPunycodeDigit(int i) {
        if (i < 26) {
            return i + 97;
        }
        if (i < 36) {
            return i + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i).toString());
    }

    private final boolean requiresEncode(String str, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) >= 128) {
                return true;
            }
            i++;
        }
        return false;
    }

    public final String decode(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int length = string.length();
        e eVar = new e();
        int i = 0;
        while (i < length) {
            String str = string;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, JwtParser.SEPARATOR_CHAR, i, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            if (!decodeLabel(str, i, iIndexOf$default, eVar)) {
                return null;
            }
            if (iIndexOf$default >= length) {
                break;
            }
            eVar.writeByte(46);
            i = iIndexOf$default + 1;
            string = str;
        }
        return eVar.o0();
    }

    public final String encode(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int length = string.length();
        e eVar = new e();
        int i = 0;
        while (i < length) {
            String str = string;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, JwtParser.SEPARATOR_CHAR, i, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            if (!encodeLabel(str, i, iIndexOf$default, eVar)) {
                return null;
            }
            if (iIndexOf$default >= length) {
                break;
            }
            eVar.writeByte(46);
            i = iIndexOf$default + 1;
            string = str;
        }
        return eVar.o0();
    }

    public final g getPREFIX() {
        return PREFIX;
    }

    public final String getPREFIX_STRING() {
        return PREFIX_STRING;
    }
}
