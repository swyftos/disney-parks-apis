package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiConfiguration;
import com.assaabloy.mobilekeys.api.ble.profile.CommunicationProfileVersion;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδδδδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0227 {

    /* JADX INFO: renamed from: њ045A045A045Aњ045Aњ, reason: contains not printable characters */
    private static final byte[] f785045A045A045A045A = {0, 0, 0};

    /* JADX INFO: renamed from: њ045A045Aњ045A045Aњ, reason: contains not printable characters */
    private static final byte f786045A045A045A045A = 64;

    /* JADX INFO: renamed from: њ045Aњ045A045A045Aњ, reason: contains not printable characters */
    private static final byte f787045A045A045A045A = 16;

    /* JADX INFO: renamed from: њ045Aњ045Aњ045Aњ, reason: contains not printable characters */
    public static final byte f788045A045A045A = 0;

    /* JADX INFO: renamed from: њ045Aњњ045A045Aњ, reason: contains not printable characters */
    private static final byte f789045A045A045A = 15;

    /* JADX INFO: renamed from: њњ045A045A045A045Aњ, reason: contains not printable characters */
    private static final int f790045A045A045A045A = 1;

    /* JADX INFO: renamed from: њњ045A045Aњ045Aњ, reason: contains not printable characters */
    private static final byte f791045A045A045A = 64;

    /* JADX INFO: renamed from: њњ045Aњ045A045Aњ, reason: contains not printable characters */
    private static final int f792045A045A045A = 4;

    /* JADX INFO: renamed from: њњњ045A045A045Aњ, reason: contains not printable characters */
    private static final byte f793045A045A045A = -128;

    /* JADX INFO: renamed from: њњњ045Aњ045Aњ, reason: contains not printable characters */
    public static final short f794045A045A = 302;

    /* JADX INFO: renamed from: њњњњ045A045Aњ, reason: contains not printable characters */
    private static final byte f795045A045A = -16;

    /* JADX INFO: renamed from: њ045A045A045A045A045Aњ, reason: contains not printable characters */
    private final boolean f796045A045A045A045A045A;

    /* JADX INFO: renamed from: њ045A045Aњњњ045A, reason: contains not printable characters */
    private final String f797045A045A045A;

    /* JADX INFO: renamed from: њ045Aњ045Aњњ045A, reason: contains not printable characters */
    private RssiConfiguration f798045A045A045A;

    /* JADX INFO: renamed from: њ045Aњњњњ045A, reason: contains not printable characters */
    private final boolean f799045A045A;

    /* JADX INFO: renamed from: њњ045A045Aњњ045A, reason: contains not printable characters */
    private final byte f800045A045A045A;

    /* JADX INFO: renamed from: њњ045Aњњњ045A, reason: contains not printable characters */
    private final byte[] f801045A045A;

    /* JADX INFO: renamed from: њњњ045Aњњ045A, reason: contains not printable characters */
    private Set<OpeningType> f802045A045A;

    /* JADX INFO: renamed from: њњњњњњ045A, reason: contains not printable characters */
    private final boolean f803045A;

    public C0227(byte b, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, byte[] bArr, String str, Set<OpeningType> set) {
        this.f800045A045A045A = b;
        this.f796045A045A045A045A045A = z;
        this.f803045A = z2;
        this.f799045A045A = z3;
        this.f801045A045A = bArr;
        this.f797045A045A045A = str;
        this.f802045A045A = set;
        this.f798045A045A045A = new RssiConfiguration(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: Й0419041904190419ЙЙ, reason: contains not printable characters */
    private static UUID m10690419041904190419(String str, Integer num) {
        UUID uuidFromString = UUID.fromString(GeneratedOutlineSupport.outline1(str).append(HexUtils.toHex(f785045A045A045A045A)).toString());
        return new UUID(uuidFromString.getMostSignificantBits(), uuidFromString.getLeastSignificantBits() | ((long) num.intValue()));
    }

    /* JADX INFO: renamed from: Й041904190419ЙЙЙ, reason: contains not printable characters */
    public static byte[] m1070041904190419(Set<OpeningType> set, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i7 = z ? 21 : 20;
        byte bSupportedBitMask = !z2 ? (byte) (-128) : (byte) 0;
        if (z3) {
            bSupportedBitMask = (byte) (bSupportedBitMask | 64);
        }
        if (z4) {
            bSupportedBitMask = (byte) (bSupportedBitMask | 16);
            i7 += 6;
        }
        Iterator<OpeningType> it = set.iterator();
        while (it.hasNext()) {
            bSupportedBitMask = (byte) (bSupportedBitMask | it.next().supportedBitMask());
        }
        byteArrayOutputStream.write(i7);
        byteArrayOutputStream.write(bSupportedBitMask);
        byteArrayOutputStream.write(i);
        byteArrayOutputStream.write(i2);
        byteArrayOutputStream.write(i3);
        if (z) {
            byteArrayOutputStream.write(i4);
        }
        if (z4) {
            for (byte b : m107704190419(i5)) {
                byteArrayOutputStream.write(b);
            }
            byteArrayOutputStream.write((i6 >> 8) & 255);
            byteArrayOutputStream.write(i6 & 255);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: Й04190419ЙЙ0419Й, reason: contains not printable characters */
    private static C0227 m1071041904190419(ByteBuffer byteBuffer, byte b, byte[] bArr) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(OpeningType.class);
        byte b2 = byteBuffer.get();
        boolean z = (b2 & 64) != 0;
        boolean z2 = (b2 & (-128)) == 0;
        for (OpeningType openingType : OpeningType.values()) {
            if ((openingType.supportedBitMask() & b2) != 0) {
                enumSetNoneOf.add(openingType);
            }
        }
        return new C0227(b, byteBuffer.get(), byteBuffer.hasRemaining() ? byteBuffer.get() : (byte) 0, byteBuffer.hasRemaining() ? byteBuffer.get() : (byte) 0, byteBuffer.hasRemaining() ? byteBuffer.get() : C0159.f5770439, z2, z, false, bArr, null, enumSetNoneOf);
    }

    /* JADX INFO: renamed from: Й0419Й0419Й0419Й, reason: contains not printable characters */
    public static UUID m1072041904190419(String str, int i) {
        return m10690419041904190419(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: Й0419Й0419ЙЙЙ, reason: contains not printable characters */
    public static UUID m107304190419(String str, int i) {
        return m10690419041904190419(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: Й0419ЙЙ0419ЙЙ, reason: contains not printable characters */
    public static UUID m107404190419(String str, int i) {
        return m10690419041904190419(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ЙЙ04190419Й0419Й, reason: contains not printable characters */
    private static String m1075041904190419(short s) {
        return String.valueOf(s & 65535);
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙЙ, reason: contains not printable characters */
    public static byte[] m107604190419(Set<OpeningType> set, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<OpeningType> it = set.iterator();
        byte bSupportedBitMask = 0;
        while (it.hasNext()) {
            bSupportedBitMask = (byte) (bSupportedBitMask | it.next().supportedBitMask());
        }
        byteArrayOutputStream.write(18);
        byteArrayOutputStream.write(bSupportedBitMask);
        byteArrayOutputStream.write(i);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: ЙЙ0419Й0419ЙЙ, reason: contains not printable characters */
    private static byte[] m107704190419(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    /* JADX INFO: renamed from: ЙЙ0419ЙЙ0419Й, reason: contains not printable characters */
    public static C0227 m107804190419(ByteBuffer byteBuffer, Short sh, C0227 c0227) {
        try {
            if (sh.shortValue() == 302) {
                byte b = byteBuffer.get();
                byte b2 = (byte) ((b & (-16)) >>> 4);
                if (b2 == 1) {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    int iMin = Math.min(byteBufferSlice.limit(), (int) ((byte) (b & 15)));
                    byteBufferSlice.limit(iMin);
                    byteBuffer.position(byteBuffer.position() + iMin);
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    return m1071041904190419(byteBufferSlice, b2, bArr);
                }
            }
        } catch (Exception unused) {
        }
        return c0227;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙЙ, reason: contains not printable characters */
    private static String m10790419(byte b) {
        return String.valueOf(b & 255);
    }

    /* JADX INFO: renamed from: ЙЙЙЙ0419ЙЙ, reason: contains not printable characters */
    private static String m10800419(ByteBuffer byteBuffer) {
        try {
            byte b = byteBuffer.get();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            byte b4 = byteBuffer.get();
            short s = byteBuffer.getShort();
            return String.format(C0441.m1557040F040F040F040F("hc\r\u0006kqoL]e\u0017\u0019RM", (char) (C0418.m1516046D046D046D() ^ 1672317482), (char) (C0420.m1522046D046D() ^ 831682848), (char) (C0418.m1516046D046D046D() ^ 1672317489)), m10790419(b4), m10790419(b3), m10790419(b2), m10790419(b), m1075041904190419(s));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Й041904190419Й0419Й, reason: contains not printable characters */
    public Set<OpeningType> m10810419041904190419() {
        return Collections.unmodifiableSet(this.f802045A045A);
    }

    /* JADX INFO: renamed from: Й04190419Й0419ЙЙ, reason: contains not printable characters */
    public boolean m1082041904190419() {
        return this.f803045A;
    }

    /* JADX INFO: renamed from: Й0419Й04190419ЙЙ, reason: contains not printable characters */
    public boolean m1083041904190419() {
        return this.f796045A045A045A045A045A;
    }

    /* JADX INFO: renamed from: Й0419ЙЙ04190419Й, reason: contains not printable characters */
    public byte m1084041904190419() {
        return this.f800045A045A045A;
    }

    /* JADX INFO: renamed from: Й0419ЙЙЙ0419Й, reason: contains not printable characters */
    public byte[] m108504190419() {
        return this.f801045A045A;
    }

    /* JADX INFO: renamed from: ЙЙ041904190419ЙЙ, reason: contains not printable characters */
    public boolean m1086041904190419(OpeningType openingType) {
        return this.f802045A045A.contains(openingType);
    }

    /* JADX INFO: renamed from: ЙЙЙ04190419ЙЙ, reason: contains not printable characters */
    public boolean m108704190419() {
        return this.f799045A045A;
    }

    /* JADX INFO: renamed from: ЙЙЙ0419Й0419Й, reason: contains not printable characters */
    public RssiConfiguration m108804190419() {
        return this.f798045A045A045A;
    }

    /* JADX INFO: renamed from: ЙЙЙЙ04190419Й, reason: contains not printable characters */
    public CommunicationProfileVersion m108904190419() {
        byte b = this.f800045A045A045A;
        if (b == 1) {
            return CommunicationProfileVersion.V1;
        }
        return b == 0 ? CommunicationProfileVersion.V0 : CommunicationProfileVersion.V1NA;
    }

    /* JADX INFO: renamed from: ЙЙЙЙЙ0419Й, reason: contains not printable characters */
    public String m10900419() {
        return this.f797045A045A045A;
    }
}
