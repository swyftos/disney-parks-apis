package rrdmyaixwdidvtq;

import android.util.Base64;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0007"}, d2 = {"base64Encode", "", "", "iso88591Encode", "md5", "sha256", "toHex", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0452 {

    /* JADX INFO: renamed from: Э042D042D042D042D042DЭ, reason: contains not printable characters */
    public static int f1846042D042D042D042D042D = 71;

    /* JADX INFO: renamed from: Э042D042DЭЭЭ042D, reason: contains not printable characters */
    public static int f1847042D042D042D = 0;

    /* JADX INFO: renamed from: Э042DЭЭЭЭ042D, reason: contains not printable characters */
    public static int f1848042D042D = 2;

    /* JADX INFO: renamed from: ЭЭЭЭЭЭ042D, reason: contains not printable characters */
    public static int f1849042D = 1;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕϕϕϕ$ϕϕΰϕϕϕϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0453 extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: о043Eо043E043E043Eо, reason: contains not printable characters */
        public static final C0453 f1850043E043E043E043E;

        static {
            C0453 c0453 = new C0453();
            int iM3790042D042D042D = (m3790042D042D042D() + m3789042D042D042D042D()) * m3790042D042D042D();
            int iM3792042D042D = m3792042D042D();
            int iM3790042D042D042D2 = ((m3790042D042D042D() + m3789042D042D042D042D()) * m3790042D042D042D()) % m3792042D042D();
            m3791042D042D042D();
            int i = iM3790042D042D042D % iM3792042D042D;
            m3791042D042D042D();
            f1850043E043E043E043E = c0453;
        }

        public C0453() {
            super(1);
        }

        /* JADX INFO: renamed from: Э042D042D042DЭЭ042D, reason: contains not printable characters */
        public static int m3789042D042D042D042D() {
            return 1;
        }

        /* JADX INFO: renamed from: Э042DЭ042DЭЭ042D, reason: contains not printable characters */
        public static int m3790042D042D042D() {
            return 15;
        }

        /* JADX INFO: renamed from: ЭЭ042D042DЭЭ042D, reason: contains not printable characters */
        public static int m3791042D042D042D() {
            return 0;
        }

        /* JADX INFO: renamed from: ЭЭЭЭ042DЭ042D, reason: contains not printable characters */
        public static int m3792042D042D() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3790042D042D042D = ((m3790042D042D042D() + m3789042D042D042D042D()) * m3790042D042D042D()) % m3792042D042D();
            int iM3790042D042D042D2 = ((m3790042D042D042D() + m3789042D042D042D042D()) * m3790042D042D042D()) % m3792042D042D();
            m3791042D042D042D();
            m3791042D042D042D();
            return m3793043B043B043B043B043B(((Number) obj).byteValue());
        }

        /* JADX INFO: renamed from: л043B043B043Bл043B043B, reason: contains not printable characters */
        public final CharSequence m3793043B043B043B043B043B(byte b) {
            String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
            int iM3790042D042D042D = ((m3790042D042D042D() + m3789042D042D042D042D()) * m3790042D042D042D()) % m3792042D042D();
            m3791042D042D042D();
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            return StringsKt.padStart(string, 2, '0');
        }
    }

    /* JADX INFO: renamed from: ЭЭ042DЭЭЭ042D, reason: contains not printable characters */
    public static int m3784042D042D() {
        return 7;
    }

    /* JADX INFO: renamed from: ЭЭЭ042DЭЭ042D, reason: contains not printable characters */
    public static int m3785042D042D() {
        return 2;
    }

    /* JADX INFO: renamed from: л043B043Bл043B043B043B, reason: contains not printable characters */
    public static final byte[] m3786043B043B043B043B043B(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = f1846042D042D042D042D042D;
        if (((f1849042D + i) * i) % f1848042D042D != f1847042D042D042D) {
            f1846042D042D042D042D042D = 98;
            f1847042D042D042D = 54;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\").digest(this)");
        int i2 = f1846042D042D042D042D042D;
        if ((i2 * (f1849042D + i2)) % m3785042D042D() != 0) {
            f1846042D042D042D042D042D = m3784042D042D();
            f1847042D042D042D = m3784042D042D();
        }
        return bArrDigest;
    }

    /* JADX INFO: renamed from: ллл043B043B043B043B, reason: contains not printable characters */
    public static final String m3787043B043B043B043B(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = f1846042D042D042D042D042D;
        if ((i * (f1849042D + i)) % f1848042D042D != 0) {
            f1846042D042D042D042D042D = m3784042D042D();
            f1849042D = 98;
        }
        String strJoinToString$default = ArraysKt.joinToString$default(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, C0453.f1850043E043E043E043E, 30, (Object) null);
        int i2 = f1846042D042D042D042D042D;
        if ((i2 * (f1849042D + i2)) % f1848042D042D != 0) {
            f1846042D042D042D042D042D = 38;
            f1849042D = 87;
        }
        return strJoinToString$default;
    }

    /* JADX INFO: renamed from: лллл043B043B043B, reason: contains not printable characters */
    public static final String m3788043B043B043B(byte[] bArr) {
        int i = f1846042D042D042D042D042D;
        if ((i * (f1849042D + i)) % f1848042D042D != 0) {
            f1846042D042D042D042D042D = 16;
            int iM3784042D042D = m3784042D042D();
            f1849042D = iM3784042D042D;
            int i2 = f1846042D042D042D042D042D;
            if (((iM3784042D042D + i2) * i2) % f1848042D042D != f1847042D042D042D) {
                f1846042D042D042D042D042D = m3784042D042D();
                f1847042D042D042D = m3784042D042D();
            }
        }
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(this, Base64.NO_WRAP)");
        return strEncodeToString;
    }
}
