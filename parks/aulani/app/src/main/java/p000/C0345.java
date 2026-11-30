package p000;

import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import org.mozilla.javascript.tools.debugger.Dim;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐϐκκϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0345 {

    /* JADX INFO: renamed from: ѹ04790479ѹѹ04790479, reason: contains not printable characters */
    private final byte f10930479047904790479;

    /* JADX INFO: renamed from: ѹѹ0479ѹѹ04790479, reason: contains not printable characters */
    private final OpeningStatus f1094047904790479;

    /* JADX INFO: renamed from: ѹѹѹ0479ѹ04790479, reason: contains not printable characters */
    private final byte[] f1095047904790479;

    public C0345(byte b) {
        this.f10930479047904790479 = b;
        this.f1095047904790479 = null;
        this.f1094047904790479 = m1294045B(b);
    }

    public C0345(byte[] bArr) {
        byte bM1295045B045B = m1295045B045B(bArr);
        this.f10930479047904790479 = bM1295045B045B;
        this.f1095047904790479 = m1293045B045B(bArr);
        this.f1094047904790479 = m1294045B(bM1295045B045B);
    }

    /* JADX INFO: renamed from: ћ045Bћ045Bћћћ, reason: contains not printable characters */
    private byte[] m1293045B045B(byte[] bArr) {
        int i = 0;
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 1) {
            return bArr2;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length - 1];
        int i2 = 1;
        while (i2 < length) {
            bArr3[i] = bArr[i2];
            i2++;
            i++;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: ћ045Bћћћћћ, reason: contains not printable characters */
    private OpeningStatus m1294045B(byte b) {
        switch (b) {
            case 1:
                return OpeningStatus.SUCCESS;
            case 2:
                return OpeningStatus.REJECTED;
            case 3:
                return OpeningStatus.READER_ANTI_PASSBACK;
            case Dim.BREAK /* 4 */:
                return OpeningStatus.TIMED_OUT;
            case Dim.EXIT /* 5 */:
                return OpeningStatus.TIMED_OUT;
            case 6:
                return OpeningStatus.TIMED_OUT;
            case 7:
                return OpeningStatus.READER_FAILURE;
            default:
                return OpeningStatus.READER_FAILURE;
        }
    }

    /* JADX INFO: renamed from: ћћ045B045Bћћћ, reason: contains not printable characters */
    private byte m1295045B045B(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return (byte) -1;
        }
        return bArr[0];
    }

    /* JADX INFO: renamed from: НН041D041D041D041D041D, reason: contains not printable characters */
    public OpeningStatus m1296041D041D041D041D041D() {
        return this.f1094047904790479;
    }

    /* JADX INFO: renamed from: ћ045B045Bћћћћ, reason: contains not printable characters */
    public byte m1297045B045B() {
        return this.f10930479047904790479;
    }

    /* JADX INFO: renamed from: ћћ045Bћћћћ, reason: contains not printable characters */
    public byte[] m1298045B() {
        return this.f1095047904790479;
    }

    /* JADX INFO: renamed from: ћћћ045Bћћћ, reason: contains not printable characters */
    public boolean m1299045B() {
        byte b = this.f10930479047904790479;
        return b <= 6 && b >= 4;
    }
}
