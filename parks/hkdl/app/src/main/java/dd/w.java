package dd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class w {
    private static final d a = new d("{{", "}}");

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u.values().length];
            a = iArr;
            try {
                iArr[u.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u.TAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static List<r> a(String str) {
        return b(str, a);
    }

    static List<r> b(String str, d dVar) {
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            if (dVar == null) {
                dVar = a;
            }
            int length = str.length();
            int i = 0;
            n nVar = new n(0, u.START);
            while (i < length) {
                int i2 = a.a[nVar.b.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3 && str.substring(i).startsWith(dVar.a())) {
                            arrayList.add(new t(str.substring(nVar.a + dVar.b(), i)));
                            nVar.b = u.START;
                            iIndexOf = str.indexOf(dVar.a(), i);
                            i = iIndexOf + 1;
                        }
                    } else if (str.substring(i).startsWith(dVar.c())) {
                        int i3 = nVar.a;
                        if (i3 != i) {
                            arrayList.add(new s(str.substring(i3, i)));
                        }
                        nVar.a(i, u.TAG);
                        iIndexOf = str.indexOf(dVar.c(), i);
                        i = iIndexOf + 1;
                    }
                } else if (str.substring(i).startsWith(dVar.c())) {
                    nVar.a(i, u.TAG);
                    iIndexOf = str.indexOf(dVar.c(), i);
                    i = iIndexOf + 1;
                } else {
                    nVar.a(i, u.TEXT);
                }
                i++;
            }
            int i4 = a.a[nVar.b.ordinal()];
            if (i4 == 2) {
                arrayList.add(new s(str.substring(nVar.a, i)));
            } else if (i4 == 3) {
                return new ArrayList();
            }
        }
        return arrayList;
    }
}
