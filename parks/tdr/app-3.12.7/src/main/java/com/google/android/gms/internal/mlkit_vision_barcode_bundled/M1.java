package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M1 implements InterfaceC2846b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I1 f27815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC2911o2 f27816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Q0 f27818d;

    private M1(AbstractC2911o2 abstractC2911o2, Q0 q10, I1 i10) {
        this.f27816b = abstractC2911o2;
        this.f27817c = i10 instanceof AbstractC2845b1;
        this.f27818d = q10;
        this.f27815a = i10;
    }

    static M1 j(AbstractC2911o2 abstractC2911o2, Q0 q10, I1 i10) {
        return new M1(abstractC2911o2, q10, i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final int a(Object obj) {
        int iHashCode = ((AbstractC2860e1) obj).zzc.hashCode();
        return this.f27817c ? (iHashCode * 53) + ((AbstractC2845b1) obj).zzb.f27847a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void b(Object obj) {
        this.f27816b.a(obj);
        this.f27818d.a(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final int c(Object obj) {
        int iB = ((AbstractC2860e1) obj).zzc.b();
        return this.f27817c ? iB + ((AbstractC2845b1) obj).zzb.b() : iB;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void d(Object obj, Object obj2) {
        C2856d2.u(this.f27816b, obj, obj2);
        if (this.f27817c) {
            C2856d2.t(this.f27818d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final Object e() {
        I1 i10 = this.f27815a;
        return i10 instanceof AbstractC2860e1 ? ((AbstractC2860e1) i10).r() : i10.d().k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final boolean f(Object obj, Object obj2) {
        if (!((AbstractC2860e1) obj).zzc.equals(((AbstractC2860e1) obj2).zzc)) {
            return false;
        }
        if (this.f27817c) {
            return ((AbstractC2845b1) obj).zzb.equals(((AbstractC2845b1) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final boolean g(Object obj) {
        return ((AbstractC2845b1) obj).zzb.k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void h(Object obj, E2 e10) throws IOException {
        Iterator itF = ((AbstractC2845b1) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            T0 t10 = (T0) entry.getKey();
            if (t10.e() != D2.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            t10.h();
            t10.f();
            if (entry instanceof C2915p1) {
                e10.E(t10.zza(), ((C2915p1) entry).a().b());
            } else {
                e10.E(t10.zza(), entry.getValue());
            }
        }
        ((AbstractC2860e1) obj).zzc.k(e10);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[EDGE_INSN: B:61:0x00b8->B:33:0x00b8 BREAK  A[LOOP:1: B:17:0x0064->B:64:0x0064], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2846b2
    public final void i(Object obj, byte[] bArr, int i10, int i11, C2923r0 c2923r0) throws IOException {
        int iJ;
        AbstractC2860e1 abstractC2860e1 = (AbstractC2860e1) obj;
        C2916p2 c2916p2F = abstractC2860e1.zzc;
        if (c2916p2F == C2916p2.c()) {
            c2916p2F = C2916p2.f();
            abstractC2860e1.zzc = c2916p2F;
        }
        C2916p2 c2916p2 = c2916p2F;
        U0 u0J = ((AbstractC2845b1) obj).J();
        C2855d1 c2855d1B = null;
        while (i10 < i11) {
            int iJ2 = C2928s0.j(bArr, i10, c2923r0);
            int i12 = c2923r0.f28696a;
            if (i12 == 11) {
                int i13 = i11;
                C2923r0 c2923r1 = c2923r0;
                int i14 = 0;
                D0 d10 = null;
                while (true) {
                    if (iJ2 >= i13) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = C2928s0.j(bArr, iJ2, c2923r1);
                    int i15 = c2923r1.f28696a;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 == 2) {
                        if (i17 != 0) {
                            if (i15 != 12) {
                                break;
                                break;
                            }
                            iJ2 = C2928s0.p(i15, bArr, iJ, i13, c2923r1);
                        } else {
                            iJ2 = C2928s0.j(bArr, iJ, c2923r1);
                            i14 = c2923r1.f28696a;
                            c2855d1B = c2923r1.f28699d.b(this.f27815a, i14);
                        }
                    } else {
                        if (i16 == 3) {
                            if (c2855d1B != null) {
                                iJ2 = C2928s0.e(Q1.a().b(c2855d1B.f28599a.getClass()), bArr, iJ, i13, c2923r1);
                                u0J.i(c2855d1B.f28600b, c2923r1.f28698c);
                            } else if (i17 == 2) {
                                iJ2 = C2928s0.a(bArr, iJ, c2923r1);
                                d10 = (D0) c2923r1.f28698c;
                            }
                        }
                        if (i15 != 12) {
                            break;
                        } else {
                            iJ2 = C2928s0.p(i15, bArr, iJ, i13, c2923r1);
                        }
                    }
                }
                if (d10 != null) {
                    c2916p2.j((i14 << 3) | 2, d10);
                }
                i10 = iJ;
                i11 = i13;
                c2923r0 = c2923r1;
            } else if ((i12 & 7) == 2) {
                c2855d1B = c2923r0.f28699d.b(this.f27815a, i12 >>> 3);
                if (c2855d1B != null) {
                    i10 = C2928s0.e(Q1.a().b(c2855d1B.f28599a.getClass()), bArr, iJ2, i11, c2923r0);
                    u0J.i(c2855d1B.f28600b, c2923r0.f28698c);
                } else {
                    i10 = C2928s0.i(i12, bArr, iJ2, i11, c2916p2, c2923r0);
                }
            } else {
                i10 = C2928s0.p(i12, bArr, iJ2, i11, c2923r0);
            }
        }
        if (i10 != i11) {
            throw new zzer("Failed to parse the message.");
        }
    }
}
