package com.assaabloy.seos.access;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class ScriptParameters {
    private final int counter;
    private final Diversifier diversifier;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final HashAlgorithm hashAlgorithm;
    private final SymmetricKeyPair kekKeyPair;
    private final PrivacyKeyset privacyKeyset;
    private final boolean requireSecureMessaging;
    private final boolean secureMessagingDisabled;
    private final Select select;
    private final boolean selectApplet;
    private final SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;
    private final boolean useTestVectors;

    public static class Builder {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static char[] e;
        private int counter;
        private Diversifier diversifier;
        private EncryptionAlgorithm encryptionAlgorithm;
        private HashAlgorithm hashAlgorithm;
        private SymmetricKeyPair kekKeyPair;
        private PrivacyKeyset privacyKeyset;
        private Boolean requireSecureMessaging;
        private Select select;
        private SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;
        private boolean useTestVectors = false;
        private boolean selectApplet = true;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, byte r6, byte r7) {
            /*
                int r7 = r7 * 4
                int r7 = 4 - r7
                int r6 = r6 + 117
                int r5 = r5 * 4
                int r0 = r5 + 1
                byte[] r1 = com.assaabloy.seos.access.ScriptParameters.Builder.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L14
                r3 = r5
                r4 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L22:
                r3 = r1[r7]
            L24:
                int r3 = -r3
                int r6 = r6 + r3
                int r7 = r7 + 1
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.ScriptParameters.Builder.$$e(byte, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            b = 1;
            e = new char[]{31666, 31605, 31613, 31612, 31605, 31610, 31615, 31615, 31626, 31627, 31612, 31607, 31608, 31615, 31612, 31604, 31621, 31628, 31615, 31689, 31643, 31638, 31639, 31646, 31643, 31635, 31652, 31659, 31616, 31658, 31654, 31642, 31643, 31646, 31646, 31637, 31644, 31680, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31678, 31617, 31648, 31689, 31652, 31635, 31643, 31646, 31711, 31641, 31617, 31641, 31643, 31618, 31619, 31644, 31673, 31675, 31642, 31643, 31638, 31634, 31641, 31619, 31649, 31675, 31646, 31643, 31635, 31636, 31673, 31677, 31640, 31641, 31616, 31643, 31640, 31677, 31649, 31622, 31622, 31649, 31648, 31643, 31636, 31634, 31641, 31619, 31679, 31597, 31596, 31589, 31451, 31455, 31454, 31448, 31454, 31424, 31449, 31449, 31451, 31449, 31424, 31434, 31428, 31457, 31460, 31455, 31424, 31431, 31426, 31455, 31460, 31464, 31437, 31437, 31464, 31456, 31424, 31431, 31432, 31462, 31720, 31675, 31560, 31533, 31533, 31560, 31556, 31551, 31522, 31527, 31520, 31551, 31556, 31552, 31547, 31546, 31522, 31525, 31554, 31560, 31530, 31520, 31545, 31549, 31522, 31521, 31554, 31560, 31530, 31520, 31545, 31549, 31522, 31521, 31546, 31550, 31525};
        }

        private static void c(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
            int i;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i10 = iArr[3];
            char[] cArr = e;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i11 = 0;
                while (i11 < length) {
                    $11 = ($10 + 99) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                        Object objE = e.e(150973853);
                        if (objE == null) {
                            int iRgb = (-16775282) - Color.rgb(i2, i2, i2);
                            int maximumFlingVelocity = 20 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            char cResolveSizeAndState = (char) View.resolveSizeAndState(i2, i2, i2);
                            byte b2 = (byte) i2;
                            byte b3 = (byte) (b2 + 3);
                            objE = e.a(iRgb, maximumFlingVelocity, cResolveSizeAndState, -1365535612, false, $$e(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        bArr = bArr;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            byte[] bArr2 = bArr;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr, i3, cArr3, 0, i4);
            if (bArr2 != null) {
                char[] cArr4 = new char[i4];
                sVar.e = 0;
                char c = 0;
                while (true) {
                    int i12 = sVar.e;
                    if (i12 >= i4) {
                        break;
                    }
                    $10 = ($11 + 51) % 128;
                    if (bArr2[i12] == 1) {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c)};
                        Object objE2 = e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 + 1);
                            objE2 = e.a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1658, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20, (char) ('0' - AndroidCharacter.getMirror('0')), 1956421081, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c)};
                        Object objE3 = e.e(511204739);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE3 = e.a(1621 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), -1206098790, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                        $11 = ($10 + 15) % 128;
                    }
                    c = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = e.a(422 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 55 - (Process.myPid() >> 22), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                cArr3 = cArr4;
            }
            if (i10 > 0) {
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                int i13 = i4 - i10;
                System.arraycopy(cArr5, 0, cArr3, i13, i10);
                System.arraycopy(cArr5, i10, cArr3, 0, i13);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i4];
                sVar.e = i;
                while (true) {
                    int i14 = sVar.e;
                    if (i14 >= i4) {
                        break;
                    }
                    int i15 = $11;
                    $10 = (i15 + 79) % 128;
                    cArr6[i14] = cArr3[(i4 - i14) - 1];
                    sVar.e = i14 + 1;
                    $10 = (i15 + 55) % 128;
                }
                cArr3 = cArr6;
            }
            if (i5 > 0) {
                sVar.e = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i4) {
                        break;
                    }
                    $10 = ($11 + 81) % 128;
                    cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                    sVar.e = i16 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(int r34, int r35) {
            /*
                Method dump skipped, instruction units count: 2021
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.ScriptParameters.Builder.d(int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r7, int r8, short r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 * 2
                int r7 = 3 - r7
                int r9 = r9 * 2
                int r9 = 99 - r9
                byte[] r0 = com.assaabloy.seos.access.ScriptParameters.Builder.$$a
                int r8 = r8 * 2
                int r8 = r8 + 1
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L18
                r9 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L31
            L18:
                r3 = r2
            L19:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                int r7 = r7 + 1
                if (r4 != r8) goto L2a
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L2a:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L31:
                int r7 = -r7
                int r7 = r7 + r0
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.ScriptParameters.Builder.f(byte, int, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{87, -73, -5, -25};
            $$b = 128;
        }

        static void init$1() {
            $$c = new byte[]{24, -42, 58, -116};
            $$d = 42;
        }

        public ScriptParameters build() {
            boolean z;
            Boolean bool = this.requireSecureMessaging;
            boolean z2 = false;
            if (bool != null) {
                b = (a + 73) % 128;
                z = true;
            } else {
                z = false;
            }
            if (bool == null) {
                if (this.symmetricAuthenticationKeyset != null) {
                    int i = (b + 47) % 128;
                    a = i;
                    b = (i + 9) % 128;
                    z2 = true;
                }
                this.requireSecureMessaging = Boolean.valueOf(z2);
            } else if (bool.booleanValue() && this.symmetricAuthenticationKeyset == null) {
                throw new IllegalArgumentException("Secure messaging requires an authentication credential");
            }
            return new ScriptParameters(this.selectApplet, this.diversifier, this.encryptionAlgorithm, this.hashAlgorithm, z, this.requireSecureMessaging.booleanValue(), this.useTestVectors, this.select, this.privacyKeyset, this.symmetricAuthenticationKeyset, this.counter, this.kekKeyPair);
        }

        public Builder disableSecureMessaging() {
            int i = a;
            this.requireSecureMessaging = Boolean.FALSE;
            int i2 = i + 33;
            b = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return this;
        }

        public Builder enableTestVectors() {
            int i = b + 57;
            int i2 = i % 128;
            a = i2;
            this.useTestVectors = i % 2 == 0;
            b = (i2 + 75) % 128;
            return this;
        }

        public Builder excludeSelectAppletCommand() {
            int i = b + 17;
            int i2 = i % 128;
            a = i2;
            int i3 = i % 2;
            this.selectApplet = false;
            int i4 = i2 + 39;
            b = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 78 / 0;
            }
            return this;
        }

        public Builder setAuthenticationKeyset(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, int i) {
            int i2 = a;
            int i3 = i2 + 97;
            b = i3 % 128;
            if (i3 % 2 == 0) {
                this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
                this.counter = i;
                throw null;
            }
            this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
            this.counter = i;
            b = (i2 + 109) % 128;
            return this;
        }

        public Builder setCardAlgorithms(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm) {
            int i = b;
            this.encryptionAlgorithm = encryptionAlgorithm;
            this.hashAlgorithm = hashAlgorithm;
            int i2 = i + 77;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 90 / 0;
            }
            return this;
        }

        public Builder setDiversifier(Diversifier diversifier) {
            int i = b;
            this.diversifier = diversifier;
            int i2 = i + 11;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 41 / 0;
            }
            return this;
        }

        public Builder setPrivacyKeyset(PrivacyKeyset privacyKeyset) {
            int i = a;
            int i2 = i + 91;
            b = i2 % 128;
            if (i2 % 2 == 0) {
                this.privacyKeyset = privacyKeyset;
                int i3 = 37 / 0;
            } else {
                this.privacyKeyset = privacyKeyset;
            }
            int i4 = i + 91;
            b = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            throw null;
        }

        public Builder setSelection(Select select) {
            int i = a;
            this.select = select;
            int i2 = i + 89;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        public Builder setStaticKeyEncryptionKey(SymmetricKey symmetricKey, SymmetricKey symmetricKey2) {
            this.kekKeyPair = new SymmetricKeyPair(symmetricKey, symmetricKey2);
            b = (a + 11) % 128;
            return this;
        }
    }

    ScriptParameters(boolean z, Diversifier diversifier, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, boolean z2, boolean z3, boolean z4, Select select, PrivacyKeyset privacyKeyset, SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, int i, SymmetricKeyPair symmetricKeyPair) {
        if (privacyKeyset == null) {
            throw new IllegalArgumentException("Privacy credential is required");
        }
        if (select == null) {
            throw new IllegalArgumentException("Select is required");
        }
        if (select.type() == Select.Type.EMPTY) {
            throw new IllegalArgumentException("Select EMPTY not supported for offline scripts");
        }
        this.diversifier = diversifier;
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.hashAlgorithm = hashAlgorithm;
        this.secureMessagingDisabled = z2;
        this.requireSecureMessaging = z3;
        this.useTestVectors = z4;
        this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
        this.counter = i;
        this.privacyKeyset = privacyKeyset;
        this.select = select;
        this.selectApplet = z;
        this.kekKeyPair = symmetricKeyPair;
    }

    int getCounter() {
        return this.counter;
    }

    PrivacyKeyset getPrivacyKeyset() {
        return this.privacyKeyset;
    }

    Select getSelect() {
        return this.select;
    }

    SymmetricAuthenticationKeyset getSymmetricAuthenticationKeyset() {
        return this.symmetricAuthenticationKeyset;
    }

    boolean isRequireSecureMessaging() {
        return this.requireSecureMessaging;
    }

    boolean isSecureMessagingDisabled() {
        return this.secureMessagingDisabled;
    }

    boolean isSelectApplet() {
        return this.selectApplet;
    }

    boolean isUseTestVectors() {
        return this.useTestVectors;
    }

    public SymmetricKeyPair kekKeyPair() {
        return this.kekKeyPair;
    }

    SelectionResult selectionResult() {
        if (this.diversifier == null) {
            throw new IllegalStateException("Diversifier is required");
        }
        EncryptionAlgorithm encryptionAlgorithm = this.encryptionAlgorithm;
        if (encryptionAlgorithm == null) {
            throw new IllegalStateException("Encryption algorithm is required");
        }
        HashAlgorithm hashAlgorithm = this.hashAlgorithm;
        if (hashAlgorithm != null) {
            return new SelectionResult(encryptionAlgorithm, hashAlgorithm, this.select.adfOid(), this.diversifier);
        }
        throw new IllegalStateException("Hash algorithm is required");
    }
}
