package Q1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: TableInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f10050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f10051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<d> f10052d;

    /* JADX INFO: compiled from: TableInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10057e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f10058f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f10059g;

        public a(String str, String str2, boolean z10, int i10, String str3, int i11) {
            this.f10053a = str;
            this.f10054b = str2;
            this.f10056d = z10;
            this.f10057e = i10;
            this.f10055c = a(str2);
            this.f10058f = str3;
            this.f10059g = i11;
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f10057e != aVar.f10057e || !this.f10053a.equals(aVar.f10053a) || this.f10056d != aVar.f10056d) {
                    return false;
                }
                if (this.f10059g == 1 && aVar.f10059g == 2 && (str3 = this.f10058f) != null && !str3.equals(aVar.f10058f)) {
                    return false;
                }
                if (this.f10059g == 2 && aVar.f10059g == 1 && (str2 = aVar.f10058f) != null && !str2.equals(this.f10058f)) {
                    return false;
                }
                int i10 = this.f10059g;
                if ((i10 == 0 || i10 != aVar.f10059g || ((str = this.f10058f) == null ? aVar.f10058f == null : str.equals(aVar.f10058f))) && this.f10055c == aVar.f10055c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f10053a.hashCode() * 31) + this.f10055c) * 31) + (this.f10056d ? 1231 : 1237)) * 31) + this.f10057e;
        }

        public String toString() {
            return "Column{name='" + this.f10053a + "', type='" + this.f10054b + "', affinity='" + this.f10055c + "', notNull=" + this.f10056d + ", primaryKeyPosition=" + this.f10057e + ", defaultValue='" + this.f10058f + "'}";
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f10062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f10063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f10064e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f10060a = str;
            this.f10061b = str2;
            this.f10062c = str3;
            this.f10063d = Collections.unmodifiableList(list);
            this.f10064e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f10060a.equals(bVar.f10060a) && this.f10061b.equals(bVar.f10061b) && this.f10062c.equals(bVar.f10062c) && this.f10063d.equals(bVar.f10063d)) {
                return this.f10064e.equals(bVar.f10064e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f10060a.hashCode() * 31) + this.f10061b.hashCode()) * 31) + this.f10062c.hashCode()) * 31) + this.f10063d.hashCode()) * 31) + this.f10064e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f10060a + "', onDelete='" + this.f10061b + "', onUpdate='" + this.f10062c + "', columnNames=" + this.f10063d + ", referenceColumnNames=" + this.f10064e + '}';
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f10065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f10066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f10067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f10068d;

        c(int i10, int i11, String str, String str2) {
            this.f10065a = i10;
            this.f10066b = i11;
            this.f10067c = str;
            this.f10068d = str2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i10 = this.f10065a - cVar.f10065a;
            return i10 == 0 ? this.f10066b - cVar.f10066b : i10;
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f10071c;

        public d(String str, boolean z10, List<String> list) {
            this.f10069a = str;
            this.f10070b = z10;
            this.f10071c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f10070b == dVar.f10070b && this.f10071c.equals(dVar.f10071c)) {
                return this.f10069a.startsWith("index_") ? dVar.f10069a.startsWith("index_") : this.f10069a.equals(dVar.f10069a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f10069a.startsWith("index_") ? -1184239155 : this.f10069a.hashCode()) * 31) + (this.f10070b ? 1 : 0)) * 31) + this.f10071c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f10069a + "', unique=" + this.f10070b + ", columns=" + this.f10071c + '}';
        }
    }

    public f(String str, Map<String, a> map, Set<b> set, Set<d> set2) {
        this.f10049a = str;
        this.f10050b = Collections.unmodifiableMap(map);
        this.f10051c = Collections.unmodifiableSet(set);
        this.f10052d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static f a(S1.b bVar, String str) {
        return new f(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map<String, a> b(S1.b bVar, String str) {
        Cursor cursorD0 = bVar.D0("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorD0.getColumnCount() > 0) {
                int columnIndex = cursorD0.getColumnIndex("name");
                int columnIndex2 = cursorD0.getColumnIndex("type");
                int columnIndex3 = cursorD0.getColumnIndex("notnull");
                int columnIndex4 = cursorD0.getColumnIndex("pk");
                int columnIndex5 = cursorD0.getColumnIndex("dflt_value");
                while (cursorD0.moveToNext()) {
                    String string = cursorD0.getString(columnIndex);
                    map.put(string, new a(string, cursorD0.getString(columnIndex2), cursorD0.getInt(columnIndex3) != 0, cursorD0.getInt(columnIndex4), cursorD0.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorD0.close();
        }
    }

    private static List<c> c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < count; i10++) {
            cursor.moveToPosition(i10);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set<b> d(S1.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorD0 = bVar.D0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("id");
            int columnIndex2 = cursorD0.getColumnIndex("seq");
            int columnIndex3 = cursorD0.getColumnIndex("table");
            int columnIndex4 = cursorD0.getColumnIndex("on_delete");
            int columnIndex5 = cursorD0.getColumnIndex("on_update");
            List<c> listC = c(cursorD0);
            int count = cursorD0.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                cursorD0.moveToPosition(i10);
                if (cursorD0.getInt(columnIndex2) == 0) {
                    int i11 = cursorD0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listC) {
                        if (cVar.f10065a == i11) {
                            arrayList.add(cVar.f10067c);
                            arrayList2.add(cVar.f10068d);
                        }
                    }
                    hashSet.add(new b(cursorD0.getString(columnIndex3), cursorD0.getString(columnIndex4), cursorD0.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorD0.close();
        }
    }

    private static d e(S1.b bVar, String str, boolean z10) {
        Cursor cursorD0 = bVar.D0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("seqno");
            int columnIndex2 = cursorD0.getColumnIndex("cid");
            int columnIndex3 = cursorD0.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorD0.moveToNext()) {
                    if (cursorD0.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorD0.getInt(columnIndex)), cursorD0.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z10, arrayList);
            }
            return null;
        } finally {
            cursorD0.close();
        }
    }

    private static Set<d> f(S1.b bVar, String str) {
        Cursor cursorD0 = bVar.D0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("name");
            int columnIndex2 = cursorD0.getColumnIndex("origin");
            int columnIndex3 = cursorD0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorD0.moveToNext()) {
                    if ("c".equals(cursorD0.getString(columnIndex2))) {
                        String string = cursorD0.getString(columnIndex);
                        boolean z10 = true;
                        if (cursorD0.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        d dVarE = e(bVar, string, z10);
                        if (dVarE == null) {
                            cursorD0.close();
                            return null;
                        }
                        hashSet.add(dVarE);
                    }
                }
                cursorD0.close();
                return hashSet;
            }
            cursorD0.close();
            return null;
        } catch (Throwable th) {
            cursorD0.close();
            throw th;
        }
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f10049a;
        if (str == null ? fVar.f10049a != null : !str.equals(fVar.f10049a)) {
            return false;
        }
        Map<String, a> map = this.f10050b;
        if (map == null ? fVar.f10050b != null : !map.equals(fVar.f10050b)) {
            return false;
        }
        Set<b> set2 = this.f10051c;
        if (set2 == null ? fVar.f10051c != null : !set2.equals(fVar.f10051c)) {
            return false;
        }
        Set<d> set3 = this.f10052d;
        if (set3 == null || (set = fVar.f10052d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f10049a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f10050b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f10051c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f10049a + "', columns=" + this.f10050b + ", foreignKeys=" + this.f10051c + ", indices=" + this.f10052d + '}';
    }
}
