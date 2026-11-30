package p000;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collections;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰααΰα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0159 {

    /* JADX INFO: renamed from: й043904390439ййй, reason: contains not printable characters */
    private static final byte f569043904390439 = 8;

    /* JADX INFO: renamed from: й04390439й0439йй, reason: contains not printable characters */
    private static final byte f570043904390439 = -65;

    /* JADX INFO: renamed from: й0439й0439ййй, reason: contains not printable characters */
    private static final byte f57304390439 = 7;

    /* JADX INFO: renamed from: й0439йй0439йй, reason: contains not printable characters */
    private static final byte f57404390439 = 10;

    /* JADX INFO: renamed from: йй04390439ййй, reason: contains not printable characters */
    private static final byte f57504390439 = -1;

    /* JADX INFO: renamed from: йй0439й0439йй, reason: contains not printable characters */
    private static final byte f57604390439 = -40;

    /* JADX INFO: renamed from: йй0439йййй, reason: contains not printable characters */
    public static final byte f5770439 = -75;

    /* JADX INFO: renamed from: ййй04390439йй, reason: contains not printable characters */
    private static final byte f57804390439 = -50;

    /* JADX INFO: renamed from: йййй0439йй, reason: contains not printable characters */
    private static final byte f5800439 = 9;

    /* JADX INFO: renamed from: йй043904390439йй, reason: contains not printable characters */
    public final SparseArray<C0227> f581043904390439;

    /* JADX INFO: renamed from: й04390439йййй, reason: contains not printable characters */
    public static final UUID f57104390439 = UUID.fromString(C0441.m1559040F040F040F("65\u007f\u0006{\u007f{.t}z'{oupCA\u000b?\u0010\f=\u0006\n\u000b\u0006\t5\b3\u0004!P# ", (char) (C0418.m1516046D046D046D() ^ 1672317563), (char) (C0419.m1520046D046D046D() ^ 402053594)));

    /* JADX INFO: renamed from: ййй0439ййй, reason: contains not printable characters */
    private static final Logger f5790439 = LoggerFactory.getLogger((Class<?>) C0159.class);

    /* JADX INFO: renamed from: й0439й04390439йй, reason: contains not printable characters */
    public static final C0227 f572043904390439 = new C0227((byte) -1, -40, -65, -50, -75, false, false, false, new byte[0], null, Collections.emptySet());

    public C0159(SparseArray<byte[]> sparseArray) {
        SparseArray<C0227> sparseArray2 = new SparseArray<>();
        this.f581043904390439 = sparseArray2;
        sparseArray2.append(302, f572043904390439);
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(sparseArray.valueAt(i));
            this.f581043904390439.append(iKeyAt, C0227.m107804190419(byteBufferWrap, Short.valueOf(Short.reverseBytes(byteBufferWrap.getShort())), f572043904390439));
        }
    }

    /* JADX INFO: renamed from: КК041A041AКК041A, reason: contains not printable characters */
    private static UUID m842041A041A041A(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong());
    }

    /* JADX INFO: renamed from: КК041AККК041A, reason: contains not printable characters */
    public static UUID m843041A041A(byte[] bArr) {
        UUID uuidM842041A041A041A = f57104390439;
        try {
            C0134 c0134 = new C0134(bArr);
            while (true) {
                C0169 object = c0134.readObject();
                if (object == null) {
                    break;
                }
                if (object.m877041A041A041A() == 7 && object.m878041A041A041A().length == 16) {
                    uuidM842041A041A041A = m842041A041A041A(object.m878041A041A041A());
                }
            }
        } catch (Exception unused) {
        }
        return uuidM842041A041A041A;
    }

    /* JADX INFO: renamed from: ККК041AКК041A, reason: contains not printable characters */
    public static String m844041A041A(byte[] bArr) {
        return new String(bArr);
    }

    /* JADX INFO: renamed from: К041A041AККК041A, reason: contains not printable characters */
    public C0148 m845041A041A041A(byte[] bArr) {
        UUID uuidM842041A041A041A = f57104390439;
        C0227 c0227M846041A041A041A = f572043904390439;
        String strM844041A041A = "";
        Integer numValueOf = null;
        try {
            C0134 c0134 = new C0134(bArr);
            while (true) {
                C0169 object = c0134.readObject();
                if (object == null) {
                    return new C0148(uuidM842041A041A041A, c0227M846041A041A041A, strM844041A041A, numValueOf);
                }
                byte bM877041A041A041A = object.m877041A041A041A();
                if (bM877041A041A041A != -1) {
                    switch (bM877041A041A041A) {
                        case 7:
                            if (object.m878041A041A041A().length == 16) {
                                uuidM842041A041A041A = m842041A041A041A(object.m878041A041A041A());
                            }
                            break;
                        case 8:
                        case 9:
                            strM844041A041A = m844041A041A(object.m878041A041A041A());
                            break;
                        case 10:
                            numValueOf = Integer.valueOf(object.m878041A041A041A()[0]);
                            break;
                    }
                } else {
                    c0227M846041A041A041A = m846041A041A041A(object.m878041A041A041A());
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: К041AК041AКК041A, reason: contains not printable characters */
    public C0227 m846041A041A041A(byte[] bArr) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            Short shValueOf = Short.valueOf(Short.reverseBytes(byteBufferWrap.getShort()));
            return C0227.m107804190419(byteBufferWrap, shValueOf, this.f581043904390439.get(shValueOf.shortValue(), f572043904390439));
        } catch (RuntimeException unused) {
            return f572043904390439;
        }
    }
}
