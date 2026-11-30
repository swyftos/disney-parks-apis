package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάράάρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0009 {

    /* JADX INFO: renamed from: Ш042804280428ШШШ, reason: contains not printable characters */
    public final boolean f63042804280428;

    /* JADX INFO: renamed from: Ш04280428ШШШШ, reason: contains not printable characters */
    public final long f6404280428;

    /* JADX INFO: renamed from: Ш0428Ш0428ШШШ, reason: contains not printable characters */
    public final boolean f6504280428;

    /* JADX INFO: renamed from: Ш0428ШШ0428ШШ, reason: contains not printable characters */
    public final String f6604280428;

    /* JADX INFO: renamed from: Ш0428ШШШШШ, reason: contains not printable characters */
    public final long f670428;

    /* JADX INFO: renamed from: ШШ04280428ШШШ, reason: contains not printable characters */
    public final boolean f6804280428;

    /* JADX INFO: renamed from: ШШ0428Ш0428ШШ, reason: contains not printable characters */
    public final String f6904280428;

    /* JADX INFO: renamed from: ШШ0428ШШШШ, reason: contains not printable characters */
    public final long f700428;

    /* JADX INFO: renamed from: ШШШ0428ШШШ, reason: contains not printable characters */
    public final long f710428;

    /* JADX INFO: renamed from: ШШШШ0428ШШ, reason: contains not printable characters */
    public final boolean f720428;

    public C0009(String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList(str.split(C0441.m1557040F040F040F040F("C", (char) (C0419.m1520046D046D046D() ^ 402053376), (char) (C0420.m1522046D046D() ^ 831682876), (char) (C0418.m1516046D046D046D() ^ 1672317490)))));
        arrayList.removeAll(Collections.singleton(""));
        String[] strArrSplit = ((String) arrayList.get(0)).split(C0441.m1559040F040F040F("k", (char) (C0421.m1523046D046D046D046D() ^ (-2116079803)), (char) (C0420.m1522046D046D() ^ 831682824)));
        this.f670428 = Long.decode(C0441.m1559040F040F040F("\u0006M", (char) (C0418.m1516046D046D046D() ^ 1672317597), (char) (C0420.m1522046D046D() ^ 831682823)) + strArrSplit[0]).longValue();
        this.f700428 = Long.decode(C0441.m1559040F040F040F("\u0007N", (char) (C0418.m1516046D046D046D() ^ 1672317536), (char) (C0420.m1522046D046D() ^ 831682819)) + strArrSplit[1]).longValue();
        String str2 = (String) arrayList.get(1);
        this.f6504280428 = str2.charAt(0) == 'r';
        this.f6804280428 = str2.charAt(1) == 'w';
        this.f63042804280428 = str2.charAt(2) == 'x';
        this.f720428 = str2.charAt(3) != 'p';
        this.f6404280428 = Long.decode(C0441.m1557040F040F040F040F("=\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0420.m1522046D046D() ^ 831682820)) + ((String) arrayList.get(2))).longValue();
        this.f6604280428 = (String) arrayList.get(3);
        this.f710428 = Long.parseLong((String) arrayList.get(4));
        StringBuilder sb = new StringBuilder((String) arrayList.get(5));
        if (arrayList.size() > 6) {
            for (int i = 6; i < arrayList.size(); i++) {
                sb.append(C0441.m1559040F040F040F("F", (char) (C0420.m1522046D046D() ^ 831682981), (char) (C0420.m1522046D046D() ^ 831682817))).append((String) arrayList.get(i));
            }
        }
        this.f6904280428 = sb.toString();
    }
}
