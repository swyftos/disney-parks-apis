package rrdmyaixwdidvtq;

import android.util.Base64;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0015\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u000e\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\u0002H\u0000\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\rH\u0000¨\u0006\u000e"}, d2 = {"base64Decode", "", "", "base64Encode", "filePathToMd5Hex", "iso88591Decode", "md5", "sha256", "stripIsoControlChars", "toSha256Encoded", "toSha256Hex", "xorWithPattern", "pattern", "", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExt.kt\ncom/inmobile/sse/ext/StringExtKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,58:1\n429#2:59\n502#2,5:60\n980#2:65\n1011#2,4:66\n6#3,10:70\n*S KotlinDebug\n*F\n+ 1 StringExt.kt\ncom/inmobile/sse/ext/StringExtKt\n*L\n10#1:59\n10#1:60,5\n41#1:65\n41#1:66,4\n51#1:70,10\n*E\n"})
public final class C0709 {

    /* JADX INFO: renamed from: Ѭ046C046C046C046CѬѬ, reason: contains not printable characters */
    public static int f4607046C046C046C046C = 2;

    /* JADX INFO: renamed from: Ѭ046CѬ046C046CѬѬ, reason: contains not printable characters */
    public static int f4608046C046C046C = 39;

    /* JADX INFO: renamed from: Ѭ046CѬѬѬ046CѬ, reason: contains not printable characters */
    public static int f4609046C046C = 0;

    /* JADX INFO: renamed from: ѬѬ046C046C046CѬѬ, reason: contains not printable characters */
    public static int f4610046C046C046C = 1;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰϕϕ$ϕΰΰϕΰϕϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0710 extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: о043Eоооо043E, reason: contains not printable characters */
        public static final C0710 f4611043E043E = new C0710();

        static {
            int iM11271046C046C046C = ((m11271046C046C046C() + m11270046C046C046C046C()) * m11271046C046C046C()) % m11273046C046C();
            m11272046C046C046C();
        }

        public C0710() {
            super(1);
        }

        /* JADX INFO: renamed from: Ѭ046C046C046CѬ046CѬ, reason: contains not printable characters */
        public static int m11270046C046C046C046C() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѭ046CѬ046CѬ046CѬ, reason: contains not printable characters */
        public static int m11271046C046C046C() {
            return 46;
        }

        /* JADX INFO: renamed from: ѬѬ046C046CѬ046CѬ, reason: contains not printable characters */
        public static int m11272046C046C046C() {
            return 0;
        }

        /* JADX INFO: renamed from: ѬѬѬѬ046C046CѬ, reason: contains not printable characters */
        public static int m11273046C046C() {
            return 2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            int iIntValue = num.intValue();
            if (((m11271046C046C046C() + m11270046C046C046C046C()) * m11271046C046C046C()) % m11273046C046C() != m11272046C046C046C()) {
                int iM11271046C046C046C = ((m11271046C046C046C() + m11270046C046C046C046C()) * m11271046C046C046C()) % m11273046C046C();
                m11272046C046C046C();
            }
            return m11274047F047F047F(iIntValue);
        }

        /* JADX INFO: renamed from: ѿ047Fѿ047F047Fѿѿ, reason: contains not printable characters */
        public final CharSequence m11274047F047F047F(int i) {
            return String.valueOf((char) i);
        }
    }

    /* JADX INFO: renamed from: Ѭ046C046CѬѬ046CѬ, reason: contains not printable characters */
    public static int m11259046C046C046C() {
        return 0;
    }

    /* JADX INFO: renamed from: ѬѬ046CѬѬ046CѬ, reason: contains not printable characters */
    public static int m11260046C046C() {
        return 2;
    }

    /* JADX INFO: renamed from: ѬѬѬ046CѬ046CѬ, reason: contains not printable characters */
    public static int m11261046C046C() {
        return 1;
    }

    /* JADX INFO: renamed from: ѬѬѬѬѬ046CѬ, reason: contains not printable characters */
    public static int m11262046C() {
        return 61;
    }

    /* JADX INFO: renamed from: ѿ047F047F047F047Fѿѿ, reason: contains not printable characters */
    public static final String m11263047F047F047F047F(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = f4608046C046C046C;
        if (((f4610046C046C046C + i) * i) % f4607046C046C046C046C != f4609046C046C) {
            f4608046C046C046C = 28;
            f4609046C046C = m11262046C();
        }
        Charset charset = Charsets.UTF_8;
        int i2 = f4608046C046C046C;
        if ((i2 * (f4610046C046C046C + i2)) % f4607046C046C046C046C != 0) {
            f4608046C046C046C = 40;
            f4609046C046C = 48;
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(toByteArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* JADX INFO: renamed from: ѿ047F047F047Fѿ047Fѿ, reason: contains not printable characters */
    public static final String m11264047F047F047F047F(String str, int[] pattern) {
        if (((f4608046C046C046C + m11261046C046C()) * f4608046C046C046C) % f4607046C046C046C046C != f4609046C046C) {
            f4608046C046C046C = 56;
            f4609046C046C = 67;
        }
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(str.length());
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            int i4 = f4608046C046C046C;
            if ((i4 * (f4610046C046C046C + i4)) % f4607046C046C046C046C != 0) {
                f4608046C046C046C = m11262046C();
                f4609046C046C = m11262046C();
            }
            arrayList.add(Integer.valueOf(pattern[i2 % pattern.length] | cCharAt));
            i++;
            i2 = i3;
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, C0710.f4611043E043E, 31, null);
    }

    /* JADX INFO: renamed from: ѿ047F047Fѿѿ047Fѿ, reason: contains not printable characters */
    public static final byte[] m11265047F047F047F(String str) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = Charsets.UTF_8;
        if (((f4608046C046C046C + m11261046C046C()) * f4608046C046C046C) % m11260046C046C() != m11259046C046C046C()) {
            f4608046C046C046C = m11262046C();
            f4609046C046C = 17;
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\").d…yteArray(Charsets.UTF_8))");
        return bArrDigest;
    }

    /* JADX INFO: renamed from: ѿ047Fѿ047Fѿ047Fѿ, reason: contains not printable characters */
    public static final String m11266047F047F047F(String str) {
        int iM11262046C = m11262046C();
        int i = f4610046C046C046C;
        if ((iM11262046C * (iM11262046C + i)) % f4607046C046C046C046C != 0) {
            f4608046C046C046C = 63;
            f4609046C046C = 78;
            if ((63 * (i + 63)) % m11260046C046C() != 0) {
                f4608046C046C046C = 4;
                f4609046C046C = 3;
            }
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        return C0685.m11118043B043B043B(m11265047F047F047F(str));
    }

    /* JADX INFO: renamed from: ѿѿ047F047F047Fѿѿ, reason: contains not printable characters */
    public static final byte[] m11267047F047F047F(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = f4608046C046C046C;
        if (((f4610046C046C046C + i) * i) % f4607046C046C046C046C != m11259046C046C046C()) {
            f4608046C046C046C = m11262046C();
            f4609046C046C = m11262046C();
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(this, Base64.NO_WRAP)");
        int i2 = f4608046C046C046C;
        if ((i2 * (f4610046C046C046C + i2)) % f4607046C046C046C046C != 0) {
            f4608046C046C046C = m11262046C();
            f4609046C046C = m11262046C();
        }
        return bArrDecode;
    }

    /* JADX INFO: renamed from: ѿѿ047F047Fѿ047Fѿ, reason: contains not printable characters */
    public static final String m11268047F047F047F(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            str = "null";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        int i = f4608046C046C046C;
        if (((f4610046C046C046C + i) * i) % f4607046C046C046C046C != f4609046C046C) {
            f4608046C046C046C = m11262046C();
            f4609046C046C = m11262046C();
        }
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int i2 = f4608046C046C046C;
        if (((f4610046C046C046C + i2) * i2) % f4607046C046C046C046C != f4609046C046C) {
            f4608046C046C046C = 5;
            f4609046C046C = m11262046C();
        }
        byte[] result = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return C0685.m11117043B043B043B043B(result);
    }

    /* JADX INFO: renamed from: ѿѿѿ047Fѿ047Fѿ, reason: contains not printable characters */
    public static final String m11269047F047F(String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        int i = f4608046C046C046C;
        if ((i * (f4610046C046C046C + i)) % f4607046C046C046C046C != 0) {
            f4608046C046C046C = 71;
            f4610046C046C046C = m11262046C();
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = f4608046C046C046C;
            if (((f4610046C046C046C + i3) * i3) % f4607046C046C046C046C != f4609046C046C) {
                f4608046C046C046C = 3;
                f4609046C046C = 3;
            }
            char cCharAt = str.charAt(i2);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
        return string;
    }
}
