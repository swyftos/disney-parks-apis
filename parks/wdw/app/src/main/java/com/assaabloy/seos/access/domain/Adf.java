package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes13.dex */
public final class Adf {
    private static final SeosTag AMR_TAG = new SeosTag(97);
    private static final int AMR_TL_SIZE = 4;
    private static final int DF_TO_1F_FILTER = 49152;
    private final Diversifier diversifier;
    private SymmetricKeyPair kekKeyPair;
    private final Oid oid;
    private final Set<WritableSeosObject> seosObjects;

    public static class SeosTagAmrComparator implements Serializable, Comparator<WritableSeosObject> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 0;
        private static char a = 0;
        private static char b = 0;
        private static char c = 0;
        private static char d = 0;
        private static int e = 0;
        private static int f = 0;
        private static final long serialVersionUID = 1;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, short r7, int r8) {
            /*
                int r7 = r7 * 3
                int r7 = r7 + 114
                int r8 = r8 + 4
                byte[] r0 = com.assaabloy.seos.access.domain.Adf.SeosTagAmrComparator.$$c
                int r6 = r6 * 3
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r8 = r8 + 1
                int r4 = r3 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r3 = r0[r8]
                r5 = r8
                r8 = r7
                r7 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r7 = -r7
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Adf.SeosTagAmrComparator.$$e(byte, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            e = 0;
            f = 1;
            d = (char) 42798;
            c = (char) 57212;
            a = (char) 26359;
            b = (char) 57685;
        }

        private SeosTagAmrComparator() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r30, int r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 2114
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Adf.SeosTagAmrComparator.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void g(String str, int i, Object[] objArr) throws Throwable {
            int i2 = $11 + 47;
            $10 = i2 % 128;
            int i3 = 2;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            k kVar = new k();
            char[] cArr = new char[charArray.length];
            kVar.c = 0;
            char[] cArr2 = new char[2];
            while (true) {
                int i4 = kVar.c;
                if (i4 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i);
                    return;
                }
                cArr2[0] = charArray[i4];
                char c2 = 1;
                cArr2[1] = charArray[i4 + 1];
                int i5 = 58224;
                int i10 = 0;
                while (i10 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[0];
                    char c5 = c2;
                    int i11 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i12 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(b);
                        objArr2[i3] = Integer.valueOf(i12);
                        objArr2[c5] = Integer.valueOf(i11);
                        objArr2[0] = Integer.valueOf(c3);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) 0;
                            byte b3 = b2;
                            objE = e.a((-16775215) - Color.rgb(0, 0, 0), 19 - View.resolveSize(0, 0), (char) (36921 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), -1173732311, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[0];
                        k kVar2 = kVar;
                        int i13 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                        int i14 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c);
                        objArr3[i3] = Integer.valueOf(i14);
                        objArr3[c5] = Integer.valueOf(i13);
                        objArr3[0] = Integer.valueOf(c10);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = e.a(AndroidCharacter.getMirror('0') + 1953, 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 36921), -1173732311, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i5 -= 40503;
                        i10++;
                        $10 = ($11 + 51) % 128;
                        c2 = c5;
                        kVar = kVar2;
                        i3 = i3;
                        obj = null;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i15 = i3;
                k kVar3 = kVar;
                char c11 = c2;
                int i16 = kVar3.c;
                cArr[i16] = cArr2[0];
                cArr[i16 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i15];
                objArr4[c11] = kVar3;
                objArr4[0] = kVar3;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a(874 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 16, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                kVar = kVar3;
                i3 = i15;
                obj = null;
            }
        }

        private static void h(short s, byte b2, int i, Object[] objArr) {
            byte[] bArr = $$a;
            int i2 = 100 - s;
            int i3 = i + 4;
            int i4 = b2 * 4;
            byte[] bArr2 = new byte[1 - i4];
            int i5 = 0 - i4;
            int i10 = -1;
            if (bArr == null) {
                i2 += -i3;
                i3 = i3;
                bArr = bArr;
                i10 = -1;
            }
            while (true) {
                int i11 = i10 + 1;
                int i12 = i3 + 1;
                bArr2[i11] = (byte) i2;
                if (i11 == i5) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                byte[] bArr3 = bArr;
                i2 += -bArr[i12];
                i3 = i12;
                bArr = bArr3;
                i10 = i11;
            }
        }

        static void init$0() {
            $$a = new byte[]{70, 124, 70, 66};
            $$b = 42;
        }

        static void init$1() {
            $$c = new byte[]{51, -105, -29, -17};
            $$d = 8;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(WritableSeosObject writableSeosObject, WritableSeosObject writableSeosObject2) {
            f = (e + 65) % 128;
            int iCompare2 = compare2(writableSeosObject, writableSeosObject2);
            e = (f + 115) % 128;
            return iCompare2;
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(WritableSeosObject writableSeosObject, WritableSeosObject writableSeosObject2) {
            int i = f + 77;
            e = i % 128;
            if (i % 2 != 0) {
                writableSeosObject.amrObjectPriority().priority();
                writableSeosObject2.amrObjectPriority().priority();
                throw null;
            }
            if (writableSeosObject.amrObjectPriority().priority() == writableSeosObject2.amrObjectPriority().priority()) {
                return Integer.valueOf(writableSeosObject.seosTag().tagNumber()).compareTo(Integer.valueOf(writableSeosObject2.seosTag().tagNumber()));
            }
            int iCompareTo = Integer.valueOf(writableSeosObject.amrObjectPriority().priority()).compareTo(Integer.valueOf(writableSeosObject2.amrObjectPriority().priority()));
            e = (f + 75) % 128;
            return iCompareTo;
        }
    }

    Adf(Oid oid, Diversifier diversifier, Collection<WritableSeosObject> collection, AccessListObject accessListObject, AccessListObject accessListObject2) {
        TreeSet treeSet = new TreeSet(new SeosTagAmrComparator());
        this.seosObjects = treeSet;
        DataValidator.notNull(oid, "oid");
        DataValidator.notNull(diversifier, "diversifier");
        DataValidator.notNull(accessListObject, "Get Permissions");
        DataValidator.notNull(accessListObject2, "Put Permissions");
        this.oid = oid;
        this.diversifier = diversifier;
        treeSet.add(oid);
        treeSet.add(diversifier);
        treeSet.addAll(collection);
        treeSet.add(accessListObject);
        treeSet.add(accessListObject2);
    }

    public static Adf copyWithOid(Adf adf, Oid oid) {
        return new Adf(adf, oid);
    }

    private boolean isKekProtected() {
        return this.kekKeyPair != null;
    }

    public final Diversifier getDiversifier() {
        return this.diversifier;
    }

    public final Oid getOid() {
        return this.oid;
    }

    public final Set<WritableSeosObject> getSeosObjects() {
        return Collections.unmodifiableSet(this.seosObjects);
    }

    public final void protectWith(SymmetricKeyPair symmetricKeyPair) {
        DataValidator.notNull(symmetricKeyPair, "kekKeyPair");
        this.kekKeyPair = symmetricKeyPair;
    }

    public final AdfDto serialize(KeyProtectionWrapProvider keyProtectionWrapProvider, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm) {
        return AdfDto.serialize(this, keyProtectionWrapProvider, this.oid, this.diversifier, encryptionAlgorithm, hashAlgorithm);
    }

    public final byte[] toApplicationManagementRequestData(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, int i) throws IOException {
        EncryptionAlgorithm encryptionAlgorithm2;
        HashAlgorithm hashAlgorithm2;
        SeosOutputStream seosOutputStream = new SeosOutputStream();
        for (WritableSeosObject writableSeosObject : this.seosObjects) {
            if (writableSeosObject instanceof AdfAware) {
                encryptionAlgorithm2 = encryptionAlgorithm;
                hashAlgorithm2 = hashAlgorithm;
                ((AdfAware) writableSeosObject).writtenTo(this.oid, this.diversifier, encryptionAlgorithm2, hashAlgorithm2, seosOutputStream.size() + 4 + i);
            } else {
                encryptionAlgorithm2 = encryptionAlgorithm;
                hashAlgorithm2 = hashAlgorithm;
            }
            if (isKekProtected() && (writableSeosObject instanceof KeysetObject)) {
                ((KeysetObject) writableSeosObject).protectWithKek(this.kekKeyPair);
            }
            seosOutputStream.writeSeosObject(writableSeosObject);
            encryptionAlgorithm = encryptionAlgorithm2;
            hashAlgorithm = hashAlgorithm2;
        }
        byte[] byteArray = seosOutputStream.toByteArray();
        return new FluentOutputStream().write(AMR_TAG.toBytes()).writeLength(byteArray.length, 2).write(byteArray).toByteArray();
    }

    public static final class Builder {
        private Diversifier diversifier;
        private final AccessListObject.Builder getPermissionsBuilder;
        private Oid oid;
        private final AccessListObject.Builder putPermissionsBuilder;
        private final Map<Integer, WritableSeosObject> seosObjectMap;

        private Builder(Oid oid, Diversifier diversifier, Map<Integer, WritableSeosObject> map, AccessListObject.Builder builder, AccessListObject.Builder builder2) {
            HashMap map2 = new HashMap();
            this.seosObjectMap = map2;
            AccessListObject.Builder builder3 = new AccessListObject.Builder(AccessListObject.AccessType.GET);
            this.getPermissionsBuilder = builder3;
            AccessListObject.Builder builder4 = new AccessListObject.Builder(AccessListObject.AccessType.PUT);
            this.putPermissionsBuilder = builder4;
            this.oid = oid;
            this.diversifier = diversifier;
            map2.putAll(map);
            builder3.addAccessRules(builder.accessRules());
            builder4.addAccessRules(builder2.accessRules());
        }

        private void addSeosObject(WritableSeosObject writableSeosObject, List<? extends Permission> list, List<? extends Permission> list2) {
            int iTagNumber = writableSeosObject.seosTag().tagNumber();
            verifyNoDuplicateObjects(iTagNumber);
            this.seosObjectMap.put(Integer.valueOf(iTagNumber), writableSeosObject);
            this.getPermissionsBuilder.addAccessRule(new AccessRule(writableSeosObject.seosTag(), list));
            this.putPermissionsBuilder.addAccessRule(new AccessRule(writableSeosObject.seosTag(), list2));
        }

        private void verifyNoDuplicateObjects(int i) {
            if (this.seosObjectMap.containsKey(Integer.valueOf(i))) {
                StringBuilder sb = new StringBuilder("Tag number ");
                sb.append(i);
                sb.append(" already exists in this ADF");
                throw new IllegalArgumentException(sb.toString());
            }
        }

        public final Adf build() {
            return new Adf(this.oid, this.diversifier, this.seosObjectMap.values(), this.getPermissionsBuilder.build(), this.putPermissionsBuilder.build());
        }

        public final Builder copy() {
            return new Builder(this.oid, this.diversifier, this.seosObjectMap, this.getPermissionsBuilder, this.putPermissionsBuilder);
        }

        public final Builder withAdditionalAccessRights(SeosTag seosTag, List<? extends Permission> list, List<? extends Permission> list2) {
            this.getPermissionsBuilder.addAccessRule(new AccessRule(seosTag, list));
            this.putPermissionsBuilder.addAccessRule(new AccessRule(seosTag, list2));
            return this;
        }

        public final Builder withAdfManagementPermissions(List<Permission> list) {
            return withAdditionalAccessRights(SeosConstants.ADD_REMOVE_ADF_PERMISSION_TAG, Collections.EMPTY_LIST, list);
        }

        public final Builder withCoreAdministrationPermissions(List<? extends Permission> list) {
            return withAdditionalAccessRights(SeosConstants.INS_CORE_ADMINISTRATION_PERMISSION_TAG, Collections.EMPTY_LIST, list);
        }

        public final Builder withDiversifier(Diversifier diversifier) {
            this.diversifier = diversifier;
            return this;
        }

        public final Builder withOid(Oid oid) {
            this.oid = oid;
            return this;
        }

        public final Builder withSeosObject(WritableSeosObject writableSeosObject, List<? extends Permission> list, List<? extends Permission> list2) {
            addSeosObject(writableSeosObject, list, list2);
            return this;
        }

        public final Builder withSeosObjects(List<? extends WritableSeosObject> list, List<Permission> list2, List<Permission> list3) {
            Iterator<? extends WritableSeosObject> it = list.iterator();
            while (it.hasNext()) {
                withSeosObject(it.next(), list2, list3);
            }
            return this;
        }

        public final Builder withTerminalAkeAccessRights(KeyNumber keyNumber, List<? extends Permission> list) {
            this.putPermissionsBuilder.addAccessRule(new AccessRule(new SeosTag(keyNumber.seosTag().tagClearConstructed() - Adf.DF_TO_1F_FILTER), list));
            return this;
        }

        public Builder() {
            this.seosObjectMap = new HashMap();
            this.getPermissionsBuilder = new AccessListObject.Builder(AccessListObject.AccessType.GET);
            this.putPermissionsBuilder = new AccessListObject.Builder(AccessListObject.AccessType.PUT);
        }
    }

    Adf(Adf adf, Oid oid) {
        TreeSet treeSet = new TreeSet(new SeosTagAmrComparator());
        this.seosObjects = treeSet;
        DataValidator.notNull(adf, "other");
        DataValidator.notNull(oid, "oid");
        this.oid = oid;
        this.diversifier = adf.diversifier;
        this.kekKeyPair = adf.kekKeyPair;
        treeSet.addAll(adf.seosObjects);
    }

    public Adf(AdfDto adfDto, KeyProtectionUnwrapProvider keyProtectionUnwrapProvider) {
        TreeSet treeSet = new TreeSet(new SeosTagAmrComparator());
        this.seosObjects = treeSet;
        Map<Integer, WritableSeosObject> mapDeserialize = adfDto.deserialize(keyProtectionUnwrapProvider);
        SeosTag seosTag = Oid.ENABLED_OID_TAG;
        DataValidator.containsKey(mapDeserialize, Integer.valueOf(seosTag.tag()), "ADF", "OID");
        SeosTag seosTag2 = Diversifier.DIVERSIFIER_TAG;
        DataValidator.containsKey(mapDeserialize, Integer.valueOf(seosTag2.tag()), "ADF", "Diversifier");
        this.oid = (Oid) mapDeserialize.get(Integer.valueOf(seosTag.tag()));
        this.diversifier = (Diversifier) mapDeserialize.get(Integer.valueOf(seosTag2.tag()));
        treeSet.addAll(mapDeserialize.values());
    }
}
