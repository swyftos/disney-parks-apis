package com.assaabloy.seos.c.d;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.domain.Parsable;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.SymmetricKeysetObject;
import com.assaabloy.seos.access.util.SeosException;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class d extends SymmetricKeysetObject<AuthenticationKeysetFlags> implements l<d> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static long h;
    private static int k;
    private static char m;
    private static int o;
    private final byte[] a;
    private final EncryptionAlgorithm b;
    private final byte[] c;
    private final com.assaabloy.seos.c.c.i d;
    private final byte[] e;
    private final com.assaabloy.seos.c.j.r<byte[]> g;
    private final com.assaabloy.seos.c.c.a i;
    private final com.assaabloy.seos.c.j.r<byte[]> j;

    public static class e implements Parsable<d> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static int d;
        private static int j;
        private final com.assaabloy.seos.c.j.r<SymmetricKeyPair> b;
        private final com.assaabloy.seos.c.c.a c;
        private final com.assaabloy.seos.c.c.i e;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, int r7, short r8) {
            /*
                int r7 = r7 * 2
                int r7 = 4 - r7
                int r6 = r6 * 4
                int r6 = r6 + 1
                byte[] r0 = com.assaabloy.seos.c.d.d.e.$$a
                int r8 = r8 + 107
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r8
                r5 = r2
                r8 = r6
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r3 = r0[r7]
            L25:
                int r8 = r8 + r3
                int r7 = r7 + 1
                r3 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.d.e.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            j = 1;
            a = 8490843301633638109L;
        }

        public e(com.assaabloy.seos.c.j.r<SymmetricKeyPair> rVar, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
            this.b = rVar;
            this.c = aVar;
            this.e = iVar;
        }

        private d c(SeosTag seosTag, byte[] bArr) throws Throwable {
            ArrayList arrayList;
            d = (j + 17) % 128;
            com.assaabloy.seos.c.j.k.e eVar = (com.assaabloy.seos.c.j.k.e) com.assaabloy.seos.c.j.k.b(1734524959, new Object[]{seosTag, bArr, new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.s
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return AuthenticationKeysetFlags.fromKeysetData((byte[]) obj);
                }
            }}, (int) Thread.currentThread().getId(), new Random().nextInt(701935838), (int) Thread.currentThread().getId(), -1734524959, new Random().nextInt(1700542202));
            int i = ((AuthenticationKeysetFlags) eVar.a).isStaticKekRequired() ? 4 : 2;
            if (eVar.d.length != eVar.b.keySize() * i) {
                Object[] objArr = new Object[1];
                f("筪笣▔ჺ◍뿘Ⓢ\uebcaᎎ❗豒ጃꨑ仃ᗗ몛䊖\uf64f絒≒", ViewConfiguration.getScrollBarFadeDuration() >> 16, objArr);
                throw x.a(((String) objArr[0]).intern());
            }
            if (!this.b.b()) {
                int iKeySize = eVar.b.keySize();
                ArrayList arrayList2 = new ArrayList(Arrays.asList(null, null, null, null));
                int i2 = 4 - i;
                int i3 = 0;
                while (i2 < 4) {
                    int i4 = d + 1;
                    j = i4 % 128;
                    if (i4 % 2 == 0) {
                        arrayList2.set(i2, Arrays.copyOfRange(eVar.d, i3, i3 % iKeySize));
                        i2 += 32;
                        i3 += iKeySize;
                    } else {
                        int i5 = i3 + iKeySize;
                        arrayList2.set(i2, Arrays.copyOfRange(eVar.d, i3, i5));
                        i2++;
                        i3 = i5;
                    }
                }
                arrayList = arrayList2;
            } else {
                if (!eVar.e(this.b.c().macKey())) {
                    int i10 = j + 61;
                    d = i10 % 128;
                    if (i10 % 2 != 0) {
                        Object[] objArr2 = new Object[1];
                        f("⌅⍌䙄ẓ껶\udc08⪴惿䯿䒜舺须\uf261ⵖᮄ㇍\u1adc閽獯ꥮ腊穴죗\ude3b⧨\ue2c5\u205f瞈假䭹릓\uef05\uf8de㏪ᄊҌ来額晲방达", (-1) << (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr2);
                        throw x.d(((String) objArr2[0]).intern());
                    }
                    Object[] objArr3 = new Object[1];
                    f("⌅⍌䙄ẓ껶\udc08⪴惿䯿䒜舺须\uf261ⵖᮄ㇍\u1adc閽獯ꥮ腊穴죗\ude3b⧨\ue2c5\u205f瞈假䭹릓\uef05\uf8de㏪ᄊҌ来額晲방达", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, objArr3);
                    throw x.d(((String) objArr3[0]).intern());
                }
                SymmetricKey symmetricKeyEncryptionKey = this.b.c().encryptionKey();
                byte[] bArr2 = eVar.d;
                com.assaabloy.seos.c.c.a aVar = this.c;
                Objects.requireNonNull(aVar);
                arrayList = new ArrayList(com.assaabloy.seos.c.j.p.b(symmetricKeyEncryptionKey.unprotect(bArr2, new t(aVar)), new u()));
                if (arrayList.size() != 2 && arrayList.size() != 4) {
                    j = (d + 57) % 128;
                    Object[] objArr4 = new Object[1];
                    f("쎲쏿䍰\uf8b2\uf463\ud933첚㩣ꭕ䆨搓싨\u12c6⡢ﶍ歰禎郪锊\uf3fc懦罓", TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr4);
                    throw x.a(((String) objArr4[0]).intern());
                }
                if (arrayList.size() == 2) {
                    d = (j + 57) % 128;
                    arrayList.add(0, null);
                    arrayList.add(0, null);
                }
            }
            return new d(eVar.c, (AuthenticationKeysetFlags) eVar.a, eVar.b, (byte[]) arrayList.get(2), (byte[]) arrayList.get(3), com.assaabloy.seos.c.j.r.e((byte[]) arrayList.get(0)), com.assaabloy.seos.c.j.r.e((byte[]) arrayList.get(1)), eVar.e, this.c, this.e);
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                int i2 = $11 + 13;
                $10 = i2 % 128;
                if (i2 % 2 != 0) {
                    charArray = str.toCharArray();
                    int i3 = 88 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(a ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $10 = ($11 + 83) % 128;
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(a)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int doubleTapTimeout = 1982 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int i10 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte b = (byte) 0;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 + 1));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i10, longPressTimeout, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - (ViewConfiguration.getTouchSlop() >> 8), 21 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (56878 - (ViewConfiguration.getWindowTouchSlop() >> 8)), 1600006126, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
            $$b = ApduCommand.APDU_DATA_MAX_LENGTH;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            if (KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.AUTHENTICATION_KEY) {
                int i = d + 107;
                j = i % 128;
                return i % 2 != 0;
            }
            int i2 = d + 103;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return false;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) throws Throwable {
            int i = j + 41;
            d = i % 128;
            int i2 = i % 2;
            d dVarC = c(seosTag, bArr);
            if (i2 != 0) {
                int i3 = 68 / 0;
            }
            int i4 = j + 27;
            d = i4 % 128;
            if (i4 % 2 == 0) {
                return dVarC;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r0 = com.assaabloy.seos.c.d.d.$$a
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r8 = r8 + 112
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r6
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r7 = r7 + 1
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.d.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        k = 1;
        h = -6525982123239185404L;
        f = 739601799;
        m = (char) 28039;
    }

    public d(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, EncryptionAlgorithm encryptionAlgorithm, byte[] bArr, byte[] bArr2, com.assaabloy.seos.c.j.r<byte[]> rVar, com.assaabloy.seos.c.j.r<byte[]> rVar2, byte[] bArr3, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) throws Throwable {
        super(keyNumber, authenticationKeysetFlags);
        writtenTo(null, null, encryptionAlgorithm, HashAlgorithm.SHA_256, 0);
        this.b = encryptionAlgorithm;
        this.e = bArr;
        this.a = bArr2;
        if (rVar.b() != rVar2.b()) {
            Object[] objArr = new Object[1];
            l(1093972940 - View.getDefaultSize(0, 0), "ঃ\ue9d2⹊᳓", "\uf7efꧯ镽綬嵧롤쒟枷叡復諒皸ℿ알팥풗⃘\udae8驊穥\u1a8bවᦢµ\ue094\uea58㴟\ued8d狩䮄칔䚬⺸괾찑쪚\udaca䗤ཬ蟽⡮⽱➇\uf3fa\udd35ᳬ븠﨎旊梶\ue950洛㪰㼽ᄫ࠼퓱労䫢싸凡烩助ၶ瓪", (char) (KeyEvent.normalizeMetaState(0) + 9383), "첏㒳ꝁꈤ", objArr);
            throw new SeosException(((String) objArr[0]).intern());
        }
        if (authenticationKeysetFlags.isStaticKekRequired() && !rVar.b()) {
            Object[] objArr2 = new Object[1];
            l(ViewConfiguration.getJumpTapTimeout() >> 16, "ঃ\ue9d2⹊᳓", "ꔖ뙅䍗톊㴳퇼躂碯Ⱝ抇ෂ２箳䳬籂溿靮煜긷ᶬ䟕傔姳뱞좚⌘薩䊢蝭뛿貔㬒묉\uf5f4跄ꊐ嗞㚩卑藺酢꽻뮫맆㴲䑿䋄ፘ䀵頲\uf797栋呿\uf461刅\ued58ⅆ\ue383븬忀갪豨䤠䔟퀭쑴斧謁\uecd9瞎ⷱ抶\udfdc\uf8adΈ껣հ渧⢊鎜쥮һ\uded9幸", (char) (34184 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "\uab1b蝅蠁쾅", objArr2);
            throw new SeosException(((String) objArr2[0]).intern());
        }
        this.j = rVar;
        this.g = rVar2;
        this.c = bArr3;
        this.i = aVar;
        this.d = iVar;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        d dVar = (d) objArr[0];
        k = (o + 69) % 128;
        SymmetricKey symmetricKeyE = com.assaabloy.seos.c.j.t.e(dVar.i, dVar.d, dVar.b, dVar.a);
        int i = o + 53;
        k = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
        return symmetricKeyE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object e(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = ~i;
        int i12 = ~i2;
        int i13 = ~i3;
        int i14 = (~(i12 | i13)) | i11;
        int i15 = ~(i2 | i);
        int i16 = i3 | i15;
        int i17 = (~(i3 | i)) | (~(i11 | i12 | i13)) | i15 | (~(i2 | i3));
        int i18 = i2 + i + i4 + (1272450877 * i5) + ((-51365948) * i10);
        int i19 = i18 * i18;
        int i20 = ((-261444822) * i2) + 922746880 + ((-1437248296) * i) + ((-1175803474) * i14) + (i16 * 587901737) + (587901737 * i17) + ((-849346560) * i4) + ((-1881145344) * i5) + ((-578813952) * i10) + ((-124846080) * i19);
        int i21 = (i2 * 1187242746) + 1002376400 + (i * 1187242392) + (i14 * (-354)) + (i16 * 177) + (i17 * 177) + (i4 * 1187242569) + (i5 * (-1484311963)) + (i10 * 1141305060) + (i19 * 516358144);
        int i22 = i20 + (i21 * i21 * (-861863936));
        if (i22 == 1) {
            return c(objArr);
        }
        if (i22 != 2) {
            return a(objArr);
        }
        d dVar = (d) objArr[0];
        ArrayList arrayList = new ArrayList();
        if (((AuthenticationKeysetFlags) dVar.getKeyFlags()).isStaticKekRequired()) {
            k = (o + 25) % 128;
            arrayList.add(dVar.j.c());
            arrayList.add(dVar.g.c());
        }
        arrayList.add(dVar.e);
        arrayList.add(dVar.a);
        k = (o + 15) % 128;
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int f() {
        int i = k + 103;
        o = i % 128;
        int i2 = i % 2;
        AuthenticationKeysetFlags authenticationKeysetFlags = (AuthenticationKeysetFlags) getKeyFlags();
        if (i2 != 0) {
            authenticationKeysetFlags.isPseudoRandomMode();
            throw null;
        }
        if (authenticationKeysetFlags.isPseudoRandomMode()) {
            return 3;
        }
        int i3 = o + 3;
        k = i3 % 128;
        if (i3 % 2 != 0) {
            return 1;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{78, 118, -102, 0};
        $$b = 33;
    }

    private static void l(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str3 != null) {
            $11 = ($10 + 43) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i2 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        int i3 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 121) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i2, i2) + 840, KeyEvent.normalizeMetaState(i2) + 16, (char) (59308 - ExpandableListView.getPackedPositionType(0L)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int iArgb = 1199 - Color.argb(i2, i2, i2, i2);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                    char cResolveSize = (char) View.resolveSize(i2, i2);
                    byte b = $$a[3];
                    byte b2 = b;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, edgeSlop, cResolveSize, 1884845281, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i2] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int iNormalizeMetaState = 2138 - KeyEvent.normalizeMetaState(i2);
                    int i5 = (CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1)) + 20;
                    char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                    byte b3 = $$a[3];
                    byte b4 = b3;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, i5, windowTouchSlop, -668933860, false, $$c(b3, b4, b4), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr2[iIntValue2] * 32718;
                Object[] objArr5 = new Object[i3];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i2] = Integer.valueOf(i10);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int i11 = i2;
                    int i12 = (TypedValue.complexToFraction(i11, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i11, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2040;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11) + 20;
                    char c2 = (char) (ExpandableListView.getPackedPositionForGroup(i11) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == 0L ? 0 : -1));
                    byte b5 = $$a[3];
                    byte b10 = b5;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i12, iIndexOf, c2, 1325999519, false, $$c(b5, b10, (byte) (b10 | 9)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr2[iIntValue2] = c3;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c3 ^ charArray2[i13])) ^ (h ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) f) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) m) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i3 = 2;
                i2 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr4);
        int i14 = $10 + 15;
        $11 = i14 % 128;
        if (i14 % 2 != 0) {
            objArr[0] = str4;
        } else {
            int i15 = 71 / 0;
            objArr[0] = str4;
        }
    }

    public final SymmetricKey d() {
        int i = o + 33;
        k = i % 128;
        if (i % 2 != 0) {
            return com.assaabloy.seos.c.j.t.e(this.i, this.d, this.b, this.j.c());
        }
        int i2 = 35 / 0;
        return com.assaabloy.seos.c.j.t.e(this.i, this.d, this.b, this.j.c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int g() {
        int i;
        int i2 = o + 53;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            byte[] bArrEncodeRaw = ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw();
            i = bArrEncodeRaw[bArrEncodeRaw.length / f()] & 29;
        } else {
            byte[] bArrEncodeRaw2 = ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw();
            i = bArrEncodeRaw2[bArrEncodeRaw2.length - f()] & 15;
        }
        int i3 = o + 65;
        k = i3 % 128;
        if (i3 % 2 != 0) {
            return i;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.l
    public final List<byte[]> i() {
        return (List) e(-1315192530, 1315192532, (int) Runtime.getRuntime().freeMemory(), Thread.activeCount(), new Random().nextInt(), new Object[]{this}, (int) SystemClock.uptimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d j() {
        AuthenticationKeysetFlags authenticationKeysetFlags = (AuthenticationKeysetFlags) getKeyFlags();
        byte[] bArrEncodeRaw = authenticationKeysetFlags.encodeRaw();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrEncodeRaw);
        byteBufferWrap.position(bArrEncodeRaw.length - 2);
        byteBufferWrap.putShort((short) (authenticationKeysetFlags.pseudoRandomSeed() + 1));
        d dVar = new d(getKeyNumber(), AuthenticationKeysetFlags.fromKeysetData(byteBufferWrap.array()), this.b, this.e, this.a, this.j, this.g, this.c, this.i, this.d);
        o = (k + 59) % 128;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    public final List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        ArrayList arrayList = new ArrayList();
        if (((AuthenticationKeysetFlags) getKeyFlags()).isStaticKekRequired()) {
            o = (k + 41) % 128;
            arrayList.add(d());
            arrayList.add(a());
            k = (o + 111) % 128;
        }
        arrayList.add(e());
        arrayList.add((SymmetricKey) e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{this}, (int) SystemClock.elapsedRealtime()));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject, com.assaabloy.seos.access.domain.KeysetObject, com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final byte[] seosData() {
        int i = k + 113;
        o = i % 128;
        if (i % 2 != 0) {
            int priority = Thread.currentThread().getPriority();
            Object[] objArr = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime()), ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw()};
            int i2 = (int) Runtime.getRuntime().totalMemory();
            ((AuthenticationKeysetFlags) getKeyFlags()).isStaticKekRequired();
            throw null;
        }
        int priority2 = Thread.currentThread().getPriority();
        Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime()), ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw()};
        int i3 = (int) Runtime.getRuntime().totalMemory();
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr2, 254970047, -254970034, i3, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory());
        if (((AuthenticationKeysetFlags) getKeyFlags()).isStaticKekRequired()) {
            Object[] objArr3 = {dVar, this.j.c()};
            int i4 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr4 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr3, 254970047, -254970034, i4, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.g.c()};
            int i5 = (int) Runtime.getRuntime().totalMemory();
            o = (k + 3) % 128;
        }
        Object[] objArr5 = {dVar, this.e};
        int i10 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr6 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr5, 254970047, -254970034, i10, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.a};
        int i11 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr7 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr6, 254970047, -254970034, i11, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.c};
        int i12 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr8 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr7, 254970047, -254970034, i12, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr8, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] b(com.assaabloy.seos.c.c.j jVar, byte[] bArr) {
        k = (o + 119) % 128;
        byte[] bArrA = jVar.a(this.b, bArr);
        int i = k + 33;
        o = i % 128;
        if (i % 2 == 0) {
            return bArrA;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d d(final com.assaabloy.seos.c.c.j jVar) {
        KeyNumber keyNumber = getKeyNumber();
        AuthenticationKeysetFlags authenticationKeysetFlags = (AuthenticationKeysetFlags) getKeyFlags();
        EncryptionAlgorithm encryptionAlgorithm = this.b;
        d dVar = new d(keyNumber, authenticationKeysetFlags, encryptionAlgorithm, jVar.a(encryptionAlgorithm, this.e), jVar.a(this.b, this.a), this.j.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.q
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return this.a.c(jVar, (byte[]) obj);
            }
        }), this.g.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.r
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return this.a.b(jVar, (byte[]) obj);
            }
        }), this.c, this.i, this.d);
        int i = k + 111;
        o = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
        return dVar;
    }

    @Override // com.assaabloy.seos.c.d.l
    public final /* synthetic */ SymmetricKeysetObject a(com.assaabloy.seos.c.c.j jVar) {
        o = (k + 59) % 128;
        d dVarD = d(jVar);
        int i = k + 99;
        o = i % 128;
        if (i % 2 != 0) {
            int i2 = 88 / 0;
        }
        return dVarD;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0039 A[DONT_INVERT, PHI: r0 r1 r2 r3
  0x0039: PHI (r0v6 byte[]) = (r0v5 byte[]), (r0v12 byte[]) binds: [B:8:0x0037, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r1v3 int) = (r1v2 int), (r1v8 int) binds: [B:8:0x0037, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r2v2 byte) = (r2v1 byte), (r2v6 byte) binds: [B:8:0x0037, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r3v1 int) = (r3v0 int), (r3v4 int) binds: [B:8:0x0037, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final d c(boolean z) {
        byte[] bArrEncodeRaw;
        int length;
        byte b;
        int i;
        int i2;
        int i3 = o + 11;
        k = i3 % 128;
        if (i3 % 2 == 0) {
            bArrEncodeRaw = ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw();
            length = bArrEncodeRaw.length - f();
            b = bArrEncodeRaw[length];
            i = b & 26;
            if (i == 0) {
                if (z) {
                    return this;
                }
            }
        } else {
            bArrEncodeRaw = ((AuthenticationKeysetFlags) getKeyFlags()).encodeRaw();
            length = bArrEncodeRaw.length - f();
            b = bArrEncodeRaw[length];
            i = b & 15;
            if (i == 0) {
                if (z) {
                    return this;
                }
            }
        }
        if (i == 15) {
            o = (k + 75) % 128;
            if (!z) {
                return this;
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrEncodeRaw);
        byteBufferWrap.position(length);
        int i4 = b & 240;
        if (z) {
            o = (k + 7) % 128;
            i2 = 0;
        } else {
            i2 = i + 1;
        }
        byteBufferWrap.put((byte) (i2 | i4));
        return new d(getKeyNumber(), AuthenticationKeysetFlags.fromKeysetData(byteBufferWrap.array()), this.b, this.e, this.a, this.j, this.g, this.c, this.i, this.d);
    }

    public final SymmetricKey a() {
        o = (k + 117) % 128;
        SymmetricKey symmetricKeyE = com.assaabloy.seos.c.j.t.e(this.i, this.d, this.b, this.g.c());
        int i = k + 111;
        o = i % 128;
        if (i % 2 == 0) {
            return symmetricKeyE;
        }
        throw null;
    }

    public final byte[] b() {
        return (byte[]) e(-1250550532, 1250550532, new Random().nextInt(829207779), (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(), new Object[]{this}, (int) Runtime.getRuntime().totalMemory());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        d dVar = (d) objArr[0];
        o = (k + 1) % 128;
        byte[] bArr = (byte[]) dVar.c.clone();
        int i = k + 99;
        o = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
        return bArr;
    }

    public final SymmetricKey e() {
        k = (o + 13) % 128;
        SymmetricKey symmetricKeyE = com.assaabloy.seos.c.j.t.e(this.i, this.d, this.b, this.e);
        o = (k + 21) % 128;
        return symmetricKeyE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] c(com.assaabloy.seos.c.c.j jVar, byte[] bArr) {
        o = (k + 49) % 128;
        byte[] bArrA = jVar.a(this.b, bArr);
        int i = k + 33;
        o = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
        return bArrA;
    }

    public final SymmetricKey c() {
        return (SymmetricKey) e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{this}, (int) SystemClock.elapsedRealtime());
    }
}
