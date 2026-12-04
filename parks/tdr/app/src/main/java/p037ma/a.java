package p037ma;

import Ua.p;
import Ua.s;
import com.densowave.qrdecodelib.QRDecoder;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.v;

/* JADX INFO: compiled from: QRCodeDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0002\u0015\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u000f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lma/a;", "", "<init>", "()V", "", "licenseData", "Lma/b;", "c", "(Ljava/lang/String;)Lma/b;", "", "yuvBytes", "", "previewWidth", "previewHeight", "Lza/v;", "a", "([BII)Lza/v;", "Lcom/densowave/qrdecodelib/QRDecoder;", "Lcom/densowave/qrdecodelib/QRDecoder;", "qrDecoder", "", "b", "[I", "parameters", "()Lma/b;", "licenseStatusCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final QRDecoder qrDecoder = new QRDecoder();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int[] parameters = new int[5];

    /* JADX INFO: compiled from: QRCodeDecoder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lma/a$b;", "", "", "codeMark", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private enum b {
        QR("Q0"),
        QR_GS1("Q1"),
        QR_COMBINE_EDIT_NONE("S0"),
        QR_COMBINE_EDIT_NONE_GS1("S1"),
        MICRO_QR("Q2"),
        SQRC("Q3"),
        FQR("Q5");

        private static final /* synthetic */ Ea.a j = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String codeMark;

        b(String str) {
            this.codeMark = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCodeMark() {
            return this.codeMark;
        }
    }

    public final v<Integer, Integer, String> a(byte[] yuvBytes, int previewWidth, int previewHeight) {
        C1346t.f(yuvBytes, "yuvBytes");
        if (this.qrDecoder.DCD_YUVDecodeSymbol(yuvBytes, previewHeight, previewWidth, this.parameters) != 0 || this.qrDecoder.DCD_GetCodeNum() <= 0) {
            return null;
        }
        byte[] bArr = new byte[2];
        this.qrDecoder.DCD_GetCodeMark(bArr, 0);
        Charset UTF_8 = StandardCharsets.UTF_8;
        C1346t.e(UTF_8, "UTF_8");
        String str = new String(bArr, UTF_8);
        if ((C1346t.a(str, b.SQRC.getCodeMark()) || C1346t.a(str, b.QR.getCodeMark()) || C1346t.a(str, b.QR_GS1.getCodeMark()) || C1346t.a(str, b.FQR.getCodeMark()) || C1346t.a(str, b.MICRO_QR.getCodeMark()) || C1346t.a(str, b.QR_COMBINE_EDIT_NONE.getCodeMark()) || C1346t.a(str, b.QR_COMBINE_EDIT_NONE_GS1.getCodeMark())) && this.qrDecoder.DCD_GetOutlineCode(0) != 0) {
            this.qrDecoder.DCD_GetCodeOutline(new int[8], 0);
        }
        try {
            if (this.qrDecoder.DCD_GetCellDataCode(0) != 0) {
                byte[] bArr2 = new byte[this.qrDecoder.DCD_GetCellDataLen(0)];
                this.qrDecoder.DCD_GetCellData(bArr2, 0);
                C1346t.e(UTF_8, "UTF_8");
                List listI0 = s.I0(new String(bArr2, UTF_8), new String[]{","}, false, 0, 6, null);
                return new v<>(s.p((String) listI0.get(1)), s.p((String) listI0.get(2)), (String) listI0.get(3));
            }
            int iDCD_GetDecodedLen = this.qrDecoder.DCD_GetDecodedLen(0);
            if (iDCD_GetDecodedLen <= 0) {
                return new v<>(null, null, "");
            }
            byte[] bArr3 = new byte[iDCD_GetDecodedLen];
            this.qrDecoder.DCD_GetDecodedData(bArr3, 0);
            C1346t.e(UTF_8, "UTF_8");
            return new v<>(null, null, new String(bArr3, UTF_8));
        } catch (IOException unused) {
            return new v<>(null, null, "");
        }
    }

    public final p037ma.b b() {
        int iDCD_GetExpirationDateInfo = this.qrDecoder.DCD_GetExpirationDateInfo();
        if (iDCD_GetExpirationDateInfo != 1) {
            return iDCD_GetExpirationDateInfo != 2 ? p037ma.b.QR_LICENSE_OK : p037ma.b.QR_LICENSE_WARNING;
        }
        return p037ma.b.QR_LICENSE_EXPIRED;
    }

    public final p037ma.b c(String licenseData) {
        String strSubstring;
        C1346t.f(licenseData, "licenseData");
        int iG0 = s.g0(licenseData, "-START--------------------------", 0, false, 6, null) + 32;
        int iG1 = s.g0(licenseData, "----------------------------END-", 0, false, 6, null);
        if (iG0 == -1 || iG1 == -1) {
            strSubstring = licenseData;
        } else {
            strSubstring = licenseData.substring(iG0, iG1);
            C1346t.e(strSubstring, "substring(...)");
        }
        String strK = new p("\\r\\n").k(strSubstring, "");
        return this.qrDecoder.DCD_SetLicenseData(strK.length() <= 8192 ? strK : "") == 0 ? b() : p037ma.b.QR_LICENSE_ANALYZE_FAILED;
    }
}
