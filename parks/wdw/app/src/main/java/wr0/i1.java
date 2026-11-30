package wr0;

import android.util.Base64;
import com.disney.wdpro.my_plans_ui.BuildConfig;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0015\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u000e\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\u0002H\u0000\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\rH\u0000¨\u0006\u000e"}, d2 = {"base64Decode", "", "", "base64Encode", "filePathToMd5Hex", "iso88591Decode", "md5", "sha256", "stripIsoControlChars", "toSha256Encoded", "toSha256Hex", "xorWithPattern", "pattern", "", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExt.kt\ncom/inmobile/sse/ext/StringExtKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,58:1\n429#2:59\n502#2,5:60\n980#2:65\n1011#2,4:66\n6#3,10:70\n*S KotlinDebug\n*F\n+ 1 StringExt.kt\ncom/inmobile/sse/ext/StringExtKt\n*L\n10#1:59\n10#1:60,5\n41#1:65\n41#1:66,4\n51#1:70,10\n*E\n"})
public final class i1 {
    public static int a = 39;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<Integer, CharSequence> {
        public static final a l = new a();

        static {
            int iG = ((g() + f()) * g()) % i();
            h();
        }

        public a() {
            super(1);
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 46;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            if (((g() + f()) * g()) % i() != h()) {
                int iG = ((g() + f()) * g()) % i();
                h();
            }
            return j(iIntValue);
        }

        @NotNull
        public final CharSequence j(int i) {
            return String.valueOf((char) i);
        }
    }

    public static int a() {
        return 0;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 1;
    }

    public static int d() {
        return 61;
    }

    @NotNull
    public static final String e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = a;
        if (((b + i) * i) % c != d) {
            a = 28;
            d = d();
        }
        Charset charset = Charsets.UTF_8;
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = 40;
            d = 48;
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(toByteArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    @Nullable
    public static final String f(@Nullable String str, @NotNull int[] iArr) {
        if (((a + c()) * a) % c != d) {
            a = 56;
            d = 67;
        }
        Intrinsics.checkNotNullParameter(iArr, "pattern");
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(str.length());
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            int i4 = a;
            if ((i4 * (b + i4)) % c != 0) {
                a = d();
                d = d();
            }
            arrayList.add(Integer.valueOf(iArr[i2 % iArr.length] | cCharAt));
            i++;
            i2 = i3;
        }
        return CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.l, 31, (Object) null);
    }

    @NotNull
    public static final byte[] g(@NotNull String str) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = Charsets.UTF_8;
        if (((a + c()) * a) % b() != a()) {
            a = d();
            d = 17;
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\").d…yteArray(Charsets.UTF_8))");
        return bArrDigest;
    }

    @NotNull
    public static final String h(@NotNull String str) {
        int iD = d();
        int i = b;
        if ((iD * (iD + i)) % c != 0) {
            a = 63;
            d = 78;
            if ((63 * (i + 63)) % b() != 0) {
                a = 4;
                d = 3;
            }
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        return f1.e(g(str));
    }

    @NotNull
    public static final byte[] i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = a;
        if (((b + i) * i) % c != a()) {
            a = d();
            d = d();
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(this, Base64.NO_WRAP)");
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = d();
            d = d();
        }
        return bArrDecode;
    }

    @NotNull
    public static final String j(@Nullable String str) throws NoSuchAlgorithmException {
        if (str == null) {
            str = BuildConfig.VERSION_NAME;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        int i = a;
        if (((b + i) * i) % c != d) {
            a = d();
            d = d();
        }
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int i2 = a;
        if (((b + i2) * i2) % c != d) {
            a = 5;
            d = d();
        }
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "result");
        return f1.d(bArrDigest);
    }

    @NotNull
    public static final String k(@NotNull String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        int i = a;
        if ((i * (b + i)) % c != 0) {
            a = 71;
            b = d();
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = a;
            if (((b + i3) * i3) % c != d) {
                a = 3;
                d = 3;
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
