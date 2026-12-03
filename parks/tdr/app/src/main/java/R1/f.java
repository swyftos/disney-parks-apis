package R1;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f3837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f3838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<d> f3839d;

    /* JADX INFO: compiled from: TableInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f3843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f3845f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f3846g;

        public a(String str, String str2, boolean z4, int i5, String str3, int i6) {
            this.f3840a = str;
            this.f3841b = str2;
            this.f3843d = z4;
            this.f3844e = i5;
            this.f3842c = a(str2);
            this.f3845f = str3;
            this.f3846g = i6;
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
                if (this.f3844e != aVar.f3844e || !this.f3840a.equals(aVar.f3840a) || this.f3843d != aVar.f3843d) {
                    return false;
                }
                if (this.f3846g == 1 && aVar.f3846g == 2 && (str3 = this.f3845f) != null && !str3.equals(aVar.f3845f)) {
                    return false;
                }
                if (this.f3846g == 2 && aVar.f3846g == 1 && (str2 = aVar.f3845f) != null && !str2.equals(this.f3845f)) {
                    return false;
                }
                int i5 = this.f3846g;
                if ((i5 == 0 || i5 != aVar.f3846g || ((str = this.f3845f) == null ? aVar.f3845f == null : str.equals(aVar.f3845f))) && this.f3842c == aVar.f3842c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f3840a.hashCode() * 31) + this.f3842c) * 31) + (this.f3843d ? 1231 : 1237)) * 31) + this.f3844e;
        }

        public String toString() {
            return "Column{name='" + this.f3840a + "', type='" + this.f3841b + "', affinity='" + this.f3842c + "', notNull=" + this.f3843d + ", primaryKeyPosition=" + this.f3844e + ", defaultValue='" + this.f3845f + "'}";
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f3850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f3851e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f3847a = str;
            this.f3848b = str2;
            this.f3849c = str3;
            this.f3850d = Collections.unmodifiableList(list);
            this.f3851e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f3847a.equals(bVar.f3847a) && this.f3848b.equals(bVar.f3848b) && this.f3849c.equals(bVar.f3849c) && this.f3850d.equals(bVar.f3850d)) {
                return this.f3851e.equals(bVar.f3851e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f3847a.hashCode() * 31) + this.f3848b.hashCode()) * 31) + this.f3849c.hashCode()) * 31) + this.f3850d.hashCode()) * 31) + this.f3851e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f3847a + "', onDelete='" + this.f3848b + "', onUpdate='" + this.f3849c + "', columnNames=" + this.f3850d + ", referenceColumnNames=" + this.f3851e + '}';
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f3852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f3853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f3854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f3855d;

        c(int i5, int i6, String str, String str2) {
            this.f3852a = i5;
            this.f3853b = i6;
            this.f3854c = str;
            this.f3855d = str2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i5 = this.f3852a - cVar.f3852a;
            return i5 == 0 ? this.f3853b - cVar.f3853b : i5;
        }
    }

    /* JADX INFO: compiled from: TableInfo.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f3858c;

        public d(String str, boolean z4, List<String> list) {
            this.f3856a = str;
            this.f3857b = z4;
            this.f3858c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f3857b == dVar.f3857b && this.f3858c.equals(dVar.f3858c)) {
                return this.f3856a.startsWith("index_") ? dVar.f3856a.startsWith("index_") : this.f3856a.equals(dVar.f3856a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f3856a.startsWith("index_") ? -1184239155 : this.f3856a.hashCode()) * 31) + (this.f3857b ? 1 : 0)) * 31) + this.f3858c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f3856a + "', unique=" + this.f3857b + ", columns=" + this.f3858c + '}';
        }
    }

    public f(String str, Map<String, a> map, Set<b> set, Set<d> set2) {
        this.f3836a = str;
        this.f3837b = Collections.unmodifiableMap(map);
        this.f3838c = Collections.unmodifiableSet(set);
        this.f3839d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static f a(T1.b bVar, String str) {
        return new f(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map<String, a> b(T1.b bVar, String str) {
        Cursor cursorZ0 = bVar.z0("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorZ0.getColumnCount() > 0) {
                int columnIndex = cursorZ0.getColumnIndex("name");
                int columnIndex2 = cursorZ0.getColumnIndex("type");
                int columnIndex3 = cursorZ0.getColumnIndex("notnull");
                int columnIndex4 = cursorZ0.getColumnIndex("pk");
                int columnIndex5 = cursorZ0.getColumnIndex("dflt_value");
                while (cursorZ0.moveToNext()) {
                    String string = cursorZ0.getString(columnIndex);
                    map.put(string, new a(string, cursorZ0.getString(columnIndex2), cursorZ0.getInt(columnIndex3) != 0, cursorZ0.getInt(columnIndex4), cursorZ0.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorZ0.close();
        }
    }

    private static List<c> c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < count; i5++) {
            cursor.moveToPosition(i5);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set<b> d(T1.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorZ0 = bVar.z0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorZ0.getColumnIndex("id");
            int columnIndex2 = cursorZ0.getColumnIndex("seq");
            int columnIndex3 = cursorZ0.getColumnIndex("table");
            int columnIndex4 = cursorZ0.getColumnIndex("on_delete");
            int columnIndex5 = cursorZ0.getColumnIndex("on_update");
            List<c> listC = c(cursorZ0);
            int count = cursorZ0.getCount();
            for (int i5 = 0; i5 < count; i5++) {
                cursorZ0.moveToPosition(i5);
                if (cursorZ0.getInt(columnIndex2) == 0) {
                    int i6 = cursorZ0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listC) {
                        if (cVar.f3852a == i6) {
                            arrayList.add(cVar.f3854c);
                            arrayList2.add(cVar.f3855d);
                        }
                    }
                    hashSet.add(new b(cursorZ0.getString(columnIndex3), cursorZ0.getString(columnIndex4), cursorZ0.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorZ0.close();
        }
    }

    private static d e(T1.b bVar, String str, boolean z4) {
        Cursor cursorZ0 = bVar.z0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorZ0.getColumnIndex("seqno");
            int columnIndex2 = cursorZ0.getColumnIndex("cid");
            int columnIndex3 = cursorZ0.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorZ0.moveToNext()) {
                    if (cursorZ0.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorZ0.getInt(columnIndex)), cursorZ0.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z4, arrayList);
            }
            return null;
        } finally {
            cursorZ0.close();
        }
    }

    private static Set<d> f(T1.b bVar, String str) {
        Cursor cursorZ0 = bVar.z0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorZ0.getColumnIndex("name");
            int columnIndex2 = cursorZ0.getColumnIndex("origin");
            int columnIndex3 = cursorZ0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorZ0.moveToNext()) {
                    if ("c".equals(cursorZ0.getString(columnIndex2))) {
                        String string = cursorZ0.getString(columnIndex);
                        boolean z4 = true;
                        if (cursorZ0.getInt(columnIndex3) != 1) {
                            z4 = false;
                        }
                        d dVarE = e(bVar, string, z4);
                        if (dVarE == null) {
                            cursorZ0.close();
                            return null;
                        }
                        hashSet.add(dVarE);
                    }
                }
                cursorZ0.close();
                return hashSet;
            }
            cursorZ0.close();
            return null;
        } catch (Throwable th) {
            cursorZ0.close();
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
        String str = this.f3836a;
        if (str == null ? fVar.f3836a != null : !str.equals(fVar.f3836a)) {
            return false;
        }
        Map<String, a> map = this.f3837b;
        if (map == null ? fVar.f3837b != null : !map.equals(fVar.f3837b)) {
            return false;
        }
        Set<b> set2 = this.f3838c;
        if (set2 == null ? fVar.f3838c != null : !set2.equals(fVar.f3838c)) {
            return false;
        }
        Set<d> set3 = this.f3839d;
        if (set3 == null || (set = fVar.f3839d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f3836a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f3837b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f3838c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f3836a + "', columns=" + this.f3837b + ", foreignKeys=" + this.f3838c + ", indices=" + this.f3839d + '}';
    }
}
