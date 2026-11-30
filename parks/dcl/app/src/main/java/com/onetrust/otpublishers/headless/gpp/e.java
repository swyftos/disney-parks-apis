package com.onetrust.otpublishers.headless.gpp;

import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.bcpg.ArmoredOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public Map<String, Object> a;
    public String[] b;
    public List<Integer> c;

    public e(List<Integer> list) {
        this.c = list;
        a();
    }

    public static String a(Map<String, Object> map, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (map.containsKey(str)) {
                sb.append((String) map.get(str));
            } else {
                OTLogger.a(6, "GPPHeader", "encodeToBitString: field not found " + str);
            }
        }
        return sb.toString();
    }

    public final void a() {
        HashMap map = new HashMap();
        this.a = map;
        map.put("Id", f.a(3, 6));
        this.a.put(ArmoredOutputStream.VERSION_HDR, f.a(1, 6));
        Map<String, Object> map2 = this.a;
        List<Integer> list = this.c;
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            int i2 = i;
            while (i2 < list.size() - 1) {
                int i3 = i2 + 1;
                if (list.get(i2).intValue() + 1 != list.get(i3).intValue()) {
                    break;
                } else {
                    i2 = i3;
                }
            }
            int i4 = i2 + 1;
            arrayList.add(list.subList(i, i4));
            i = i4;
        }
        String strA = f.a(arrayList.size(), 12);
        int iIntValue = 0;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (((List) arrayList.get(i5)).size() == 1) {
                int iIntValue2 = ((Integer) ((List) arrayList.get(i5)).get(0)).intValue() - iIntValue;
                iIntValue = ((Integer) ((List) arrayList.get(i5)).get(0)).intValue();
                strA = strA + "0" + u.a(iIntValue2);
            } else {
                int iIntValue3 = ((Integer) ((List) arrayList.get(i5)).get(0)).intValue() - iIntValue;
                int iIntValue4 = ((Integer) ((List) arrayList.get(i5)).get(((List) arrayList.get(i5)).size() - 1)).intValue() - ((Integer) ((List) arrayList.get(i5)).get(0)).intValue();
                iIntValue = ((Integer) ((List) arrayList.get(i5)).get(((List) arrayList.get(i5)).size() - 1)).intValue();
                strA = strA + "1" + u.a(iIntValue3) + u.a(iIntValue4);
            }
        }
        map2.put("SectionIds", strA);
        this.b = new String[]{"Id", ArmoredOutputStream.VERSION_HDR, "SectionIds"};
    }
}
