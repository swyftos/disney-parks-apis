package com.threatmetrix.TrustDefender;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ddgggg {

    /* JADX INFO: renamed from: b041204120412ВВВ, reason: contains not printable characters */
    public static int f1195b041204120412 = 20;

    /* JADX INFO: renamed from: b0412ВВ0412ВВ, reason: contains not printable characters */
    public static int f1196b04120412 = 1;

    /* JADX INFO: renamed from: bВ0412В0412ВВ, reason: contains not printable characters */
    public static int f1197b04120412 = 2;

    /* JADX INFO: renamed from: bВВВ0412ВВ, reason: contains not printable characters */
    public static int f1198b0412;

    /* JADX INFO: renamed from: b0412В0412ВВВ, reason: contains not printable characters */
    public List<String> f1199b04120412;

    /* JADX INFO: renamed from: bВ04120412ВВВ, reason: contains not printable characters */
    public List<String> f1200b04120412;
    public String m_userAgent;

    public ddgggg(List<String> list, List<String> list2) {
        this.f1199b04120412 = null;
        this.f1200b04120412 = null;
        this.f1199b04120412 = m6087b044B044B044B(list);
        this.f1200b04120412 = m6087b044B044B044B(list2);
    }

    /* JADX INFO: renamed from: b044B044Bыы044Bыы, reason: contains not printable characters */
    public static int m6086b044B044B044B() {
        return 69;
    }

    /* JADX INFO: renamed from: b044Bы044Bы044Bыы, reason: contains not printable characters */
    private static List<String> m6087b044B044B044B(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toLowerCase(Locale.US));
            int i = f1195b041204120412;
            int i2 = f1196b04120412;
            int i3 = f1197b04120412;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f1198b0412;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f1195b041204120412 = m6086b044B044B044B();
                    f1198b0412 = 49;
                }
                f1195b041204120412 = 65;
                f1198b0412 = 11;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: bыы044Bы044Bыы, reason: contains not printable characters */
    public String m6088b044B044B() {
        String str = this.m_userAgent;
        int i = f1195b041204120412;
        if (((f1196b04120412 + i) * i) % f1197b04120412 != f1198b0412) {
            f1195b041204120412 = 84;
            f1198b0412 = m6086b044B044B044B();
            int i2 = f1195b041204120412;
            if ((i2 * (f1196b04120412 + i2)) % f1197b04120412 != 0) {
                f1195b041204120412 = 80;
                f1198b0412 = m6086b044B044B044B();
            }
        }
        return str;
    }

    public abstract void finit();

    public abstract ddgdgg getURLConnection(kkxxkk kkxxkkVar);

    public abstract void init(int i, boolean z, boolean z2);
}
