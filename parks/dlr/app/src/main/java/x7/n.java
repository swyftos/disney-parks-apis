package x7;

import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.google.common.base.s;
import com.google.common.collect.v0;
import e6.t;
import h6.q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n extends i {
    public final String b;

    @Deprecated
    public final String c;
    public final v0<String> d;

    public n(String str, String str2, List<String> list) {
        super(str);
        s.d(!list.isEmpty());
        this.b = str2;
        v0<String> v0VarR = v0.r(list);
        this.d = v0VarR;
        this.c = (String) v0VarR.get(0);
    }

    private static List<Integer> b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // e6.u.a
    public void a(t.b bVar) {
        String str = this.a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b = SeosApduFactory.INS_CORE_ADMINISTRATION;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b = 22;
                }
                break;
        }
        try {
            switch (b) {
                case 0:
                case 10:
                    bVar.Q((CharSequence) this.d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.V((CharSequence) this.d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.d.get(0);
                    bVar.i0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).h0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.R((CharSequence) this.d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.P((CharSequence) this.d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.W((CharSequence) this.d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrS1 = q0.s1((String) this.d.get(0), "/");
                    bVar.t0(Integer.valueOf(Integer.parseInt(strArrS1[0]))).s0(strArrS1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrS1[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.q0((CharSequence) this.d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.u0((CharSequence) this.d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.j0(Integer.valueOf(Integer.parseInt((String) this.d.get(0))));
                    break;
                case 12:
                    Integer numR = com.google.common.primitives.g.r((String) this.d.get(0));
                    if (numR != null) {
                        String strA = j.a(numR.intValue());
                        if (strA != null) {
                            bVar.d0(strA);
                        }
                    } else {
                        bVar.d0((CharSequence) this.d.get(0));
                    }
                    break;
                case 14:
                    List<Integer> listB = b((String) this.d.get(0));
                    int size = listB.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.h0(listB.get(2));
                            }
                        }
                        bVar.i0(listB.get(1));
                    }
                    bVar.j0(listB.get(0));
                    break;
                case 15:
                    List<Integer> listB2 = b((String) this.d.get(0));
                    int size2 = listB2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.k0(listB2.get(2));
                            }
                        }
                        bVar.l0(listB2.get(1));
                    }
                    bVar.m0(listB2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (Objects.equals(this.a, nVar.a) && Objects.equals(this.b, nVar.b) && this.d.equals(nVar.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.a.hashCode()) * 31;
        String str = this.b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    @Override // x7.i
    public String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.d;
    }
}
