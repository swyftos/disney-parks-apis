package com.assaabloy.seos.c.b;

import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.InterfacePermission;
import com.assaabloy.seos.access.domain.KeyPermission;
import com.assaabloy.seos.access.domain.Permission;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int d;
    private static int e;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.b.d$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        private static int b = 1;
        static final /* synthetic */ int[] d;
        private static int e;

        static {
            int[] iArr = new int[AccessListObject.AccessType.values().length];
            d = iArr;
            try {
                iArr[AccessListObject.AccessType.GET.ordinal()] = 1;
                e = (b + 55) % 128;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[AccessListObject.AccessType.PUT.ordinal()] = 2;
                int i = e;
                int i2 = ((i | 25) << 1) - (i ^ 25);
                b = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 83 / 0;
                }
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, int r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r0 = r8 + 1
            int r7 = r7 * 57
            int r7 = 122 - r7
            byte[] r1 = com.assaabloy.seos.c.b.d.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L18
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2e
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r6 = r6 + r1
            int r7 = r7 + 1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.d.$$c(byte, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        d = 1;
        a = 8380916101965500821L;
    }

    public static boolean b(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, SeosTag seosTag, AccessListObject.AccessType accessType) throws Throwable {
        AccessListObject permissions;
        InterfacePermission interfacePermission;
        e = (d + 109) % 128;
        boolean zB = gVar.b(aVar);
        boolean zQ = gVar.q();
        int i = AnonymousClass4.d[accessType.ordinal()];
        if (i == 1) {
            permissions = aVar.getPermissions();
        } else {
            if (i != 2) {
                Object[] objArr = new Object[1];
                c("☂䉠\ueeedଥ랴큜粐餛։긳쪶眫鍙㿕堆쓺慳跦㘟劜７\u1bf9萺₺䳈\ue948ᖂ븿\udae2䝮\ue382ోꢧ픐熞鶟ٛꋛ켾毃鑝ォ嵛", 25717 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr);
                throw com.assaabloy.seos.c.j.x.b(((String) objArr[0]).intern());
            }
            permissions = aVar.putPermissions();
        }
        List<? extends Permission> permissionsForTag = permissions.getPermissionsForTag(seosTag);
        if (gVar.c() == com.assaabloy.seos.c.n.d) {
            d = (e + 43) % 128;
            interfacePermission = InterfacePermission.ALWAYS_ACCESS_CONTACTLESS;
            d = (e + 5) % 128;
        } else {
            interfacePermission = InterfacePermission.ALWAYS_ACCESS_CONTACT;
        }
        return e(aVar, gVar.p(), zB, zQ, gVar.c(), permissionsForTag, gVar.g().d().c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.c0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return ((com.assaabloy.seos.c.e) obj).d();
            }
        })) | b(permissionsForTag, interfacePermission);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0147  */
    /* JADX WARN: Code duplicated, block: B:36:0x0148  */
    private static void c(String str, int i, Object[] objArr) throws Throwable {
        Throwable cause;
        int i2;
        int i3 = $11 + 125;
        $10 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i2 = -1500649909;
                    byte b = (byte) 0;
                    byte b2 = b;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) (ViewConfiguration.getTapTimeout() >> 16), 699471353, false, $$c(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (a ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 976, 19 - Gravity.getAbsoluteGravity(0, 0), (char) (8783 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), 15327058, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[length];
        jVar.d = 0;
        $11 = ($10 + 79) % 128;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i5] = (char) jArr[i5];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 0;
                byte b10 = (byte) (b5 + 1);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1024 - AndroidCharacter.getMirror('0'), 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (8784 - (ViewConfiguration.getPressedStateDuration() >> 16)), 15327058, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.c.d.a aVar2, final boolean z, final boolean z2, com.assaabloy.seos.c.n nVar, List<? extends Permission> list, com.assaabloy.seos.c.j.r<KeyPermission> rVar) {
        com.assaabloy.seos.c.d.a aVar3;
        e = (d + 93) % 128;
        for (Permission permission : list) {
            if (permission instanceof KeyPermission) {
                final KeyPermission keyPermission = (KeyPermission) permission;
                if (keyPermission.isOptional()) {
                    e = (d + 101) % 128;
                    if (keyPermission.isGlobalKey()) {
                        aVar3 = aVar2;
                    } else {
                        d = (e + 25) % 128;
                        aVar3 = aVar;
                    }
                    com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.d> rVarAuthenticationKey = aVar3.authenticationKey(keyPermission.keyNumber());
                    if (rVarAuthenticationKey.b() && ((AuthenticationKeysetFlags) rVarAuthenticationKey.c().getKeyFlags()).isOptional() && ((((AuthenticationKeysetFlags) rVarAuthenticationKey.c().getKeyFlags()).isContactEnabled() && nVar == com.assaabloy.seos.c.n.b) || (((AuthenticationKeysetFlags) rVarAuthenticationKey.c().getKeyFlags()).isContactlessEnabled() && nVar == com.assaabloy.seos.c.n.d))) {
                        return true;
                    }
                }
                if (((Boolean) rVar.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.d0
                    @Override // com.assaabloy.seos.c.j.n
                    public final Object apply(Object obj) {
                        return d.b(z2, keyPermission, z, (KeyPermission) obj);
                    }
                }).c(Boolean.FALSE)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    static void init$0() {
        $$a = new byte[]{93, 52, 28, 114};
        $$b = 20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    public static /* synthetic */ Boolean b(boolean z, KeyPermission keyPermission, boolean z2, KeyPermission keyPermission2) {
        boolean z3;
        Boolean boolValueOf;
        int i;
        e = (d + 25) % 128;
        boolean z4 = true;
        boolean z10 = z || keyPermission2.isGlobalKey();
        if (keyPermission.isGlobalKey() || z2) {
            z3 = true;
        } else {
            e = (d + 63) % 128;
            z3 = false;
        }
        if (z10 == z3) {
            e = (d + 109) % 128;
            if (keyPermission2.keyNumber() != keyPermission.keyNumber()) {
            }
            boolValueOf = Boolean.valueOf(z4);
            i = d + 109;
            e = i % 128;
            if (i % 2 == 0) {
                return boolValueOf;
            }
            throw null;
        }
        e = (d + 7) % 128;
        z4 = false;
        boolValueOf = Boolean.valueOf(z4);
        i = d + 109;
        e = i % 128;
        if (i % 2 == 0) {
            return boolValueOf;
        }
        throw null;
    }

    private static boolean b(List<? extends Permission> list, InterfacePermission interfacePermission) {
        d = (e + 103) % 128;
        for (Permission permission : list) {
            d = (e + 121) % 128;
            if (permission instanceof InterfacePermission) {
                int i = d + 1;
                e = i % 128;
                if (i % 2 == 0) {
                    InterfacePermission interfacePermission2 = (InterfacePermission) permission;
                    if (interfacePermission2.dataReferenceQualifier() == interfacePermission.dataReferenceQualifier() || interfacePermission2.dataReferenceQualifier() == InterfacePermission.ALWAYS_ACCESS.dataReferenceQualifier()) {
                        return true;
                    }
                } else {
                    ((InterfacePermission) permission).dataReferenceQualifier();
                    interfacePermission.dataReferenceQualifier();
                    throw null;
                }
            }
        }
        return false;
    }
}
