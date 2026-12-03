package F1;

import N0.C0574a;
import android.text.TextUtils;

/* JADX INFO: compiled from: SsaDialogueFormat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f882e;

    private a(int i5, int i6, int i7, int i8, int i9) {
        this.f878a = i5;
        this.f879b = i6;
        this.f880c = i7;
        this.f881d = i8;
        this.f882e = i9;
    }

    public static a a(String str) {
        C0574a.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            String strE = u5.b.e(strArrSplit[i9].trim());
            strE.getClass();
            switch (strE) {
                case "end":
                    i6 = i9;
                    break;
                case "text":
                    i8 = i9;
                    break;
                case "start":
                    i5 = i9;
                    break;
                case "style":
                    i7 = i9;
                    break;
            }
        }
        if (i5 == -1 || i6 == -1 || i8 == -1) {
            return null;
        }
        return new a(i5, i6, i7, i8, strArrSplit.length);
    }
}
