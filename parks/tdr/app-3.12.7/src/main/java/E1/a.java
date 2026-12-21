package E1;

import M0.C1466a;
import android.text.TextUtils;

/* JADX INFO: compiled from: SsaDialogueFormat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1786e;

    private a(int i10, int i11, int i12, int i13, int i14) {
        this.f1782a = i10;
        this.f1783b = i11;
        this.f1784c = i12;
        this.f1785d = i13;
        this.f1786e = i14;
    }

    public static a a(String str) {
        C1466a.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String strE = p254t5.b.e(strArrSplit[i14].trim());
            strE.getClass();
            switch (strE) {
                case "end":
                    i11 = i14;
                    break;
                case "text":
                    i13 = i14;
                    break;
                case "start":
                    i10 = i14;
                    break;
                case "style":
                    i12 = i14;
                    break;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new a(i10, i11, i12, i13, strArrSplit.length);
    }
}
