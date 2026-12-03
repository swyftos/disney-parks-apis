package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Region.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e implements Parcelable, Serializable {
    protected final List<Gb.c> a;
    protected final String b;
    protected final String c;
    private static final Pattern d = Pattern.compile("^[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}$");
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: compiled from: Region.java */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    }

    public e(String str, Gb.c cVar, Gb.c cVar2, Gb.c cVar3) {
        ArrayList arrayList = new ArrayList(3);
        this.a = arrayList;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        this.c = str;
        this.b = null;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    private void h(String str) throws IllegalArgumentException {
        if (str == null || d.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("Invalid mac address: '" + str + "' Must be 6 hex bytes separated by colons.");
    }

    @Deprecated
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.c, this.a, this.b);
    }

    public Gb.c b(int i) {
        if (this.a.size() > i) {
            return this.a.get(i);
        }
        return null;
    }

    public List<Gb.c> c() {
        return new ArrayList(this.a);
    }

    public String d() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e(e eVar) {
        if (eVar.a.size() != this.a.size()) {
            return false;
        }
        for (int i = 0; i < eVar.a.size(); i++) {
            if (eVar.b(i) == null && b(i) != null) {
                return false;
            }
            if (eVar.b(i) != null && b(i) == null) {
                return false;
            }
            if ((eVar.b(i) != null || b(i) != null) && !eVar.b(i).equals(b(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return ((e) obj).c.equals(this.c);
        }
        return false;
    }

    public boolean f(c cVar) {
        int size = this.a.size();
        while (true) {
            size--;
            if (size < 0) {
                String str = this.b;
                return str == null || str.equalsIgnoreCase(cVar.g);
            }
            Gb.c cVar2 = this.a.get(size);
            Gb.c cVarQ = size < cVar.a.size() ? cVar.q(size) : null;
            if ((cVarQ == null && cVar2 != null) || (cVarQ != null && cVar2 != null && !cVar2.equals(cVarQ))) {
                return false;
            }
        }
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Gb.c> it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            Gb.c next = it.next();
            if (i > 1) {
                sb2.append(" ");
            }
            sb2.append("id");
            sb2.append(i);
            sb2.append(": ");
            sb2.append(next == null ? "null" : next.toString());
            i++;
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.b);
        parcel.writeInt(this.a.size());
        for (Gb.c cVar : this.a) {
            if (cVar != null) {
                parcel.writeString(cVar.toString());
            } else {
                parcel.writeString(null);
            }
        }
    }

    public e(String str, List<Gb.c> list, String str2) {
        h(str2);
        this.a = new ArrayList(list);
        this.c = str;
        this.b = str2;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    protected e(Parcel parcel) {
        this.c = parcel.readString();
        this.b = parcel.readString();
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string == null) {
                this.a.add(null);
            } else {
                this.a.add(Gb.c.j(string));
            }
        }
    }
}
