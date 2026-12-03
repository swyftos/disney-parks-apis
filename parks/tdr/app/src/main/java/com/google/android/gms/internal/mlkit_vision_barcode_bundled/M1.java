package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M1 implements InterfaceC1057b2 {
    private final I1 a;
    private final AbstractC1122o2 b;
    private final boolean c;
    private final Q0 d;

    private M1(AbstractC1122o2 abstractC1122o2, Q0 q0, I1 i1) {
        this.b = abstractC1122o2;
        this.c = i1 instanceof AbstractC1056b1;
        this.d = q0;
        this.a = i1;
    }

    static M1 j(AbstractC1122o2 abstractC1122o2, Q0 q0, I1 i1) {
        return new M1(abstractC1122o2, q0, i1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final int a(Object obj) {
        int iHashCode = ((AbstractC1071e1) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((AbstractC1056b1) obj).zzb.a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void b(Object obj) {
        this.b.a(obj);
        this.d.a(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final int c(Object obj) {
        int iB = ((AbstractC1071e1) obj).zzc.b();
        return this.c ? iB + ((AbstractC1056b1) obj).zzb.b() : iB;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void d(Object obj, Object obj2) {
        C1067d2.u(this.b, obj, obj2);
        if (this.c) {
            C1067d2.t(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final Object e() {
        I1 i1 = this.a;
        return i1 instanceof AbstractC1071e1 ? ((AbstractC1071e1) i1).r() : i1.d().k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final boolean f(Object obj, Object obj2) {
        if (!((AbstractC1071e1) obj).zzc.equals(((AbstractC1071e1) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((AbstractC1056b1) obj).zzb.equals(((AbstractC1056b1) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final boolean g(Object obj) {
        return ((AbstractC1056b1) obj).zzb.k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void h(Object obj, E2 e2) throws IOException {
        Iterator itF = ((AbstractC1056b1) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            T0 t0 = (T0) entry.getKey();
            if (t0.e() != D2.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            t0.h();
            t0.f();
            if (entry instanceof C1126p1) {
                e2.E(t0.zza(), ((C1126p1) entry).a().b());
            } else {
                e2.E(t0.zza(), entry.getValue());
            }
        }
        ((AbstractC1071e1) obj).zzc.k(e2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[EDGE_INSN: B:61:0x00b8->B:33:0x00b8 BREAK  A[LOOP:1: B:17:0x0064->B:64:0x0064], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1057b2
    public final void i(Object obj, byte[] bArr, int i, int i2, C1134r0 c1134r0) throws IOException {
        int iJ;
        AbstractC1071e1 abstractC1071e1 = (AbstractC1071e1) obj;
        C1127p2 c1127p2F = abstractC1071e1.zzc;
        if (c1127p2F == C1127p2.c()) {
            c1127p2F = C1127p2.f();
            abstractC1071e1.zzc = c1127p2F;
        }
        C1127p2 c1127p2 = c1127p2F;
        U0 u0J = ((AbstractC1056b1) obj).J();
        C1066d1 c1066d1B = null;
        while (i < i2) {
            int iJ2 = C1139s0.j(bArr, i, c1134r0);
            int i3 = c1134r0.a;
            if (i3 == 11) {
                int i4 = i2;
                C1134r0 c1134r1 = c1134r0;
                int i9 = 0;
                D0 d0 = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = C1139s0.j(bArr, iJ2, c1134r1);
                    int i10 = c1134r1.a;
                    int i11 = i10 >>> 3;
                    int i12 = i10 & 7;
                    if (i11 == 2) {
                        if (i12 != 0) {
                            if (i10 != 12) {
                                break;
                                break;
                            }
                            iJ2 = C1139s0.p(i10, bArr, iJ, i4, c1134r1);
                        } else {
                            iJ2 = C1139s0.j(bArr, iJ, c1134r1);
                            i9 = c1134r1.a;
                            c1066d1B = c1134r1.d.b(this.a, i9);
                        }
                    } else {
                        if (i11 == 3) {
                            if (c1066d1B != null) {
                                iJ2 = C1139s0.e(Q1.a().b(c1066d1B.a.getClass()), bArr, iJ, i4, c1134r1);
                                u0J.i(c1066d1B.b, c1134r1.c);
                            } else if (i12 == 2) {
                                iJ2 = C1139s0.a(bArr, iJ, c1134r1);
                                d0 = (D0) c1134r1.c;
                            }
                        }
                        if (i10 != 12) {
                            break;
                        } else {
                            iJ2 = C1139s0.p(i10, bArr, iJ, i4, c1134r1);
                        }
                    }
                }
                if (d0 != null) {
                    c1127p2.j((i9 << 3) | 2, d0);
                }
                i = iJ;
                i2 = i4;
                c1134r0 = c1134r1;
            } else if ((i3 & 7) == 2) {
                c1066d1B = c1134r0.d.b(this.a, i3 >>> 3);
                if (c1066d1B != null) {
                    i = C1139s0.e(Q1.a().b(c1066d1B.a.getClass()), bArr, iJ2, i2, c1134r0);
                    u0J.i(c1066d1B.b, c1134r0.c);
                } else {
                    i = C1139s0.i(i3, bArr, iJ2, i2, c1127p2, c1134r0);
                }
            } else {
                i = C1139s0.p(i3, bArr, iJ2, i2, c1134r0);
            }
        }
        if (i != i2) {
            throw new zzer("Failed to parse the message.");
        }
    }
}
