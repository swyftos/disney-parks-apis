package rrdmyaixwdidvtq;

import android.util.Base64;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0007"}, d2 = {"base64Encode", "", "", "iso88591Encode", "md5", "sha256", "toHex", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class C0685 {

    /* JADX INFO: renamed from: Э042D042D042D042D042DЭ, reason: contains not printable characters */
    public static int f4509042D042D042D042D042D = 71;

    /* JADX INFO: renamed from: Э042D042DЭЭЭ042D, reason: contains not printable characters */
    public static int f4510042D042D042D = 0;

    /* JADX INFO: renamed from: Э042DЭЭЭЭ042D, reason: contains not printable characters */
    public static int f4511042D042D = 2;

    /* JADX INFO: renamed from: ЭЭЭЭЭЭ042D, reason: contains not printable characters */
    public static int f4512042D = 1;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕϕϕϕ$ϕϕΰϕϕϕϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0686 extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: о043Eо043E043E043Eо, reason: contains not printable characters */
        public static final C0686 f4513043E043E043E043E;

        static {
            C0686 c0686 = new C0686();
            int iM11120042D042D042D = (m11120042D042D042D() + m11119042D042D042D042D()) * m11120042D042D042D();
            int iM11122042D042D = m11122042D042D();
            int iM11120042D042D042D2 = ((m11120042D042D042D() + m11119042D042D042D042D()) * m11120042D042D042D()) % m11122042D042D();
            m11121042D042D042D();
            int i = iM11120042D042D042D % iM11122042D042D;
            m11121042D042D042D();
            f4513043E043E043E043E = c0686;
        }

        public C0686() {
            super(1);
        }

        /* JADX INFO: renamed from: Э042D042D042DЭЭ042D, reason: contains not printable characters */
        public static int m11119042D042D042D042D() {
            return 1;
        }

        /* JADX INFO: renamed from: Э042DЭ042DЭЭ042D, reason: contains not printable characters */
        public static int m11120042D042D042D() {
            return 15;
        }

        /* JADX INFO: renamed from: ЭЭ042D042DЭЭ042D, reason: contains not printable characters */
        public static int m11121042D042D042D() {
            return 0;
        }

        /* JADX INFO: renamed from: ЭЭЭЭ042DЭ042D, reason: contains not printable characters */
        public static int m11122042D042D() {
            return 2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
            int iM11120042D042D042D = ((m11120042D042D042D() + m11119042D042D042D042D()) * m11120042D042D042D()) % m11122042D042D();
            int iM11120042D042D042D2 = ((m11120042D042D042D() + m11119042D042D042D042D()) * m11120042D042D042D()) % m11122042D042D();
            m11121042D042D042D();
            m11121042D042D042D();
            return m11123043B043B043B043B043B(b.byteValue());
        }

        /* JADX INFO: renamed from: л043B043B043Bл043B043B, reason: contains not printable characters */
        public final CharSequence m11123043B043B043B043B043B(byte b) {
            String string = Integer.toString(b & UByte.MAX_VALUE, CharsKt.checkRadix(16));
            int iM11120042D042D042D = ((m11120042D042D042D() + m11119042D042D042D042D()) * m11120042D042D042D()) % m11122042D042D();
            m11121042D042D042D();
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            return StringsKt.padStart(string, 2, '0');
        }
    }

    /* JADX INFO: renamed from: ЭЭ042DЭЭЭ042D, reason: contains not printable characters */
    public static int m11114042D042D() {
        return 7;
    }

    /* JADX INFO: renamed from: ЭЭЭ042DЭЭ042D, reason: contains not printable characters */
    public static int m11115042D042D() {
        return 2;
    }

    /* JADX INFO: renamed from: л043B043Bл043B043B043B, reason: contains not printable characters */
    public static final byte[] m11116043B043B043B043B043B(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = f4509042D042D042D042D042D;
        if (((f4512042D + i) * i) % f4511042D042D != f4510042D042D042D) {
            f4509042D042D042D042D042D = 98;
            f4510042D042D042D = 54;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\").digest(this)");
        int i2 = f4509042D042D042D042D042D;
        if ((i2 * (f4512042D + i2)) % m11115042D042D() != 0) {
            f4509042D042D042D042D042D = m11114042D042D();
            f4510042D042D042D = m11114042D042D();
        }
        return bArrDigest;
    }

    /* JADX INFO: renamed from: ллл043B043B043B043B, reason: contains not printable characters */
    public static final String m11117043B043B043B043B(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = f4509042D042D042D042D042D;
        if ((i * (f4512042D + i)) % f4511042D042D != 0) {
            f4509042D042D042D042D042D = m11114042D042D();
            f4512042D = 98;
        }
        String strJoinToString$default = ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) C0686.f4513043E043E043E043E, 30, (Object) null);
        int i2 = f4509042D042D042D042D042D;
        if ((i2 * (f4512042D + i2)) % f4511042D042D != 0) {
            f4509042D042D042D042D042D = 38;
            f4512042D = 87;
        }
        return strJoinToString$default;
    }

    /* JADX INFO: renamed from: лллл043B043B043B, reason: contains not printable characters */
    public static final String m11118043B043B043B(byte[] bArr) {
        int i = f4509042D042D042D042D042D;
        if ((i * (f4512042D + i)) % f4511042D042D != 0) {
            f4509042D042D042D042D042D = 16;
            int iM11114042D042D = m11114042D042D();
            f4512042D = iM11114042D042D;
            int i2 = f4509042D042D042D042D042D;
            if (((iM11114042D042D + i2) * i2) % f4511042D042D != f4510042D042D042D) {
                f4509042D042D042D042D042D = m11114042D042D();
                f4510042D042D042D = m11114042D042D();
            }
        }
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(this, Base64.NO_WRAP)");
        return strEncodeToString;
    }
}
