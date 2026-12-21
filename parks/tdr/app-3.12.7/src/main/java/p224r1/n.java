package p224r1;

import J0.w;
import M0.C1466a;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;
import p306x5.f;
import p314y0.e;

/* JADX INFO: compiled from: TextInformationFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f50985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC5173t<String> f50986d;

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
        public n[] newArray(int i10) {
            return new n[i10];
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // J0.x.b
    public void H(w.b bVar) {
        String str = this.f50972a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    bVar.O(this.f50986d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.T(this.f50986d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = this.f50986d.get(0);
                    bVar.g0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).f0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.P(this.f50986d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.N(this.f50986d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.U(this.f50986d.get(0));
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                case 21:
                    String[] strArrA1 = G.a1(this.f50986d.get(0), "/");
                    bVar.q0(Integer.valueOf(Integer.parseInt(strArrA1[0]))).p0(strArrA1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrA1[1])) : null);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                case 17:
                    bVar.n0(this.f50986d.get(0));
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                case 16:
                    bVar.r0(this.f50986d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.h0(Integer.valueOf(Integer.parseInt(this.f50986d.get(0))));
                    break;
                case 12:
                    Integer numN = f.n(this.f50986d.get(0));
                    if (numN != null) {
                        String strA = j.a(numN.intValue());
                        if (strA != null) {
                            bVar.b0(strA);
                        }
                    } else {
                        bVar.b0(this.f50986d.get(0));
                    }
                    break;
                case 14:
                    List<Integer> listA = a(this.f50986d.get(0));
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
                    List<Integer> listA2 = a(this.f50986d.get(0));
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (G.c(this.f50972a, nVar.f50972a) && G.c(this.f50984b, nVar.f50984b) && this.f50986d.equals(nVar.f50986d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f50972a.hashCode()) * 31;
        String str = this.f50984b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f50986d.hashCode();
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": description=" + this.f50984b + ": values=" + this.f50986d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50972a);
        parcel.writeString(this.f50984b);
        parcel.writeStringArray((String[]) this.f50986d.toArray(new String[0]));
    }

    public n(String str, String str2, List<String> list) {
        super(str);
        C1466a.a(!list.isEmpty());
        this.f50984b = str2;
        AbstractC5173t<String> abstractC5173tV = AbstractC5173t.v(list);
        this.f50986d = abstractC5173tV;
        this.f50985c = abstractC5173tV.get(0);
    }

    private n(Parcel parcel) {
        this((String) C1466a.e(parcel.readString()), parcel.readString(), AbstractC5173t.w((String[]) C1466a.e(parcel.createStringArray())));
    }
}
