package p091s1;

import K0.w;
import N0.C0574a;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p123z0.e;
import v5.t;
import y5.f;

/* JADX INFO: compiled from: TextInformationFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f19796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t<String> f19797d;

    /* JADX INFO: compiled from: TextInformationFrame.java */
    class a implements Parcelable.Creator<n> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return new n(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i5) {
            return new n[i5];
        }
    }

    /* synthetic */ n(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static List<Integer> a(String str) {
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (G.c(this.f19783a, nVar.f19783a) && G.c(this.f19795b, nVar.f19795b) && this.f19797d.equals(nVar.f19797d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f19783a.hashCode()) * 31;
        String str = this.f19795b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f19797d.hashCode();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // K0.x.b
    public void s(w.b bVar) {
        String str = this.f19783a;
        str.getClass();
        byte b5 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b5 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b5 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b5 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b5 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b5 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b5 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b5 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b5 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b5 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b5 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b5 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b5 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b5 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b5 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b5 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b5 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b5 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b5 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b5 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b5 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b5 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b5 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b5 = 22;
                }
                break;
        }
        try {
            switch (b5) {
                case 0:
                case 10:
                    bVar.O((CharSequence) this.f19797d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.T((CharSequence) this.f19797d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f19797d.get(0);
                    bVar.g0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).f0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.P((CharSequence) this.f19797d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.N((CharSequence) this.f19797d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.U((CharSequence) this.f19797d.get(0));
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                case 21:
                    String[] strArrA1 = G.a1((String) this.f19797d.get(0), "/");
                    bVar.q0(Integer.valueOf(Integer.parseInt(strArrA1[0]))).p0(strArrA1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrA1[1])) : null);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                case 17:
                    bVar.n0((CharSequence) this.f19797d.get(0));
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                case 16:
                    bVar.r0((CharSequence) this.f19797d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.h0(Integer.valueOf(Integer.parseInt((String) this.f19797d.get(0))));
                    break;
                case 12:
                    Integer numN = f.n((String) this.f19797d.get(0));
                    if (numN != null) {
                        String strA = j.a(numN.intValue());
                        if (strA != null) {
                            bVar.b0(strA);
                        }
                    } else {
                        bVar.b0((CharSequence) this.f19797d.get(0));
                    }
                    break;
                case 14:
                    List<Integer> listA = a((String) this.f19797d.get(0));
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.f0(listA.get(2));
                            }
                        }
                        bVar.g0(listA.get(1));
                    }
                    bVar.h0(listA.get(0));
                    break;
                case 15:
                    List<Integer> listA2 = a((String) this.f19797d.get(0));
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.i0(listA2.get(2));
                            }
                        }
                        bVar.j0(listA2.get(1));
                    }
                    bVar.k0(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": description=" + this.f19795b + ": values=" + this.f19797d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19783a);
        parcel.writeString(this.f19795b);
        parcel.writeStringArray((String[]) this.f19797d.toArray(new String[0]));
    }

    public n(String str, String str2, List<String> list) {
        super(str);
        C0574a.a(!list.isEmpty());
        this.f19795b = str2;
        t<String> tVarV = t.v(list);
        this.f19797d = tVarV;
        this.f19796c = (String) tVarV.get(0);
    }

    private n(Parcel parcel) {
        this((String) C0574a.e(parcel.readString()), parcel.readString(), t.w((String[]) C0574a.e(parcel.createStringArray())));
    }
}
