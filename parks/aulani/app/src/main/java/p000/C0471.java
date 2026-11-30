package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψψψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0471 {

    /* JADX INFO: renamed from: СССССС0421, reason: contains not printable characters */
    public ArrayList f22100421 = new ArrayList();

    /* JADX INFO: renamed from: С0421СССС0421, reason: contains not printable characters */
    public ArrayList f220904210421 = new ArrayList();

    /* JADX INFO: renamed from: И04180418ИИ0418И, reason: contains not printable characters */
    private void m1819041804180418(Object obj, byte b) {
        ArrayList arrayList;
        if (b == 1) {
            arrayList = this.f220904210421;
        } else {
            if (b != 2) {
                C0396.m1434040F040F((short) 1);
                return;
            }
            arrayList = this.f22100421;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: И0418ИИИ0418И, reason: contains not printable characters */
    private boolean m182004180418(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj.getClass() == short[].class) {
                short[] sArr = (short[]) arrayList.get(i);
                for (int i2 = 0; i2 < sArr.length; i2++) {
                    sArr[i2] = 0;
                }
            } else if (obj.getClass() == byte[].class) {
                byte[] bArr = (byte[]) arrayList.get(i);
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    bArr[i3] = 0;
                }
            } else if (obj.getClass() == boolean[].class) {
                boolean[] zArr = (boolean[]) arrayList.get(i);
                for (int i4 = 0; i4 < zArr.length; i4++) {
                    zArr[i4] = false;
                }
            } else if (obj.getClass() == Object.class) {
                Object[] objArr = (Object[]) arrayList.get(i);
                for (int i5 = 0; i5 < objArr.length; i5++) {
                    objArr[i5] = null;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: И0418041804180418ИИ, reason: contains not printable characters */
    public Object[] m18210418041804180418(short s, byte b) {
        Object[] objArr = new Object[s];
        m1819041804180418(objArr, b);
        return objArr;
    }

    /* JADX INFO: renamed from: И0418И04180418ИИ, reason: contains not printable characters */
    public boolean[] m1822041804180418(short s, byte b) {
        boolean[] zArr = new boolean[s];
        m1819041804180418(zArr, b);
        return zArr;
    }

    /* JADX INFO: renamed from: ИИ041804180418ИИ, reason: contains not printable characters */
    public byte[] m1823041804180418(short s, byte b) {
        byte[] bArr = new byte[s];
        m1819041804180418(bArr, b);
        return bArr;
    }

    /* JADX INFO: renamed from: ИИ0418ИИ0418И, reason: contains not printable characters */
    public void m182404180418(byte b) {
        ArrayList arrayList;
        if (b == 1) {
            arrayList = this.f220904210421;
        } else {
            if (b != 2) {
                C0396.m1434040F040F((short) 1);
                return;
            }
            arrayList = this.f22100421;
        }
        m182004180418(arrayList);
    }

    /* JADX INFO: renamed from: ИИИ04180418ИИ, reason: contains not printable characters */
    public byte m182504180418(Object obj) {
        if (this.f22100421.contains(obj)) {
            return (byte) 2;
        }
        return this.f220904210421.contains(obj) ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: ИИИИИ0418И, reason: contains not printable characters */
    public short[] m18260418(short s, byte b) {
        short[] sArr = new short[s];
        m1819041804180418(sArr, b);
        return sArr;
    }
}
