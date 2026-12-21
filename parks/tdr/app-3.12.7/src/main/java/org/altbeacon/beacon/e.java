package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Region.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e implements Parcelable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final List<Gb.c> f49729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f49730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f49731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f49728d = Pattern.compile("^[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}$");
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
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(String str, Gb.c cVar, Gb.c cVar2, Gb.c cVar3) {
        ArrayList arrayList = new ArrayList(3);
        this.f49729a = arrayList;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        this.f49731c = str;
        this.f49730b = null;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    private void h(String str) throws IllegalArgumentException {
        if (str == null || f49728d.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("Invalid mac address: '" + str + "' Must be 6 hex bytes separated by colons.");
    }

    @Deprecated
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f49731c, this.f49729a, this.f49730b);
    }

    public Gb.c b(int i10) {
        if (this.f49729a.size() > i10) {
            return this.f49729a.get(i10);
        }
        return null;
    }

    public List<Gb.c> c() {
        return new ArrayList(this.f49729a);
    }

    public String d() {
        return this.f49731c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e(e eVar) {
        if (eVar.f49729a.size() != this.f49729a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < eVar.f49729a.size(); i10++) {
            if (eVar.b(i10) == null && b(i10) != null) {
                return false;
            }
            if (eVar.b(i10) != null && b(i10) == null) {
                return false;
            }
            if ((eVar.b(i10) != null || b(i10) != null) && !eVar.b(i10).equals(b(i10))) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return ((e) obj).f49731c.equals(this.f49731c);
        }
        return false;
    }

    public boolean f(c cVar) {
        int size = this.f49729a.size();
        while (true) {
            size--;
            if (size < 0) {
                String str = this.f49730b;
                return str == null || str.equalsIgnoreCase(cVar.f49714g);
            }
            Gb.c cVar2 = this.f49729a.get(size);
            Gb.c cVarQ = size < cVar.f49708a.size() ? cVar.q(size) : null;
            if ((cVarQ == null && cVar2 != null) || (cVarQ != null && cVar2 != null && !cVar2.equals(cVarQ))) {
                return false;
            }
        }
    }

    public int hashCode() {
        return this.f49731c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Gb.c> it = this.f49729a.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            Gb.c next = it.next();
            if (i10 > 1) {
                sb2.append(" ");
            }
            sb2.append("id");
            sb2.append(i10);
            sb2.append(": ");
            sb2.append(next == null ? "null" : next.toString());
            i10++;
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f49731c);
        parcel.writeString(this.f49730b);
        parcel.writeInt(this.f49729a.size());
        for (Gb.c cVar : this.f49729a) {
            if (cVar != null) {
                parcel.writeString(cVar.toString());
            } else {
                parcel.writeString(null);
            }
        }
    }

    public e(String str, List<Gb.c> list, String str2) {
        h(str2);
        this.f49729a = new ArrayList(list);
        this.f49731c = str;
        this.f49730b = str2;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    protected e(Parcel parcel) {
        this.f49731c = parcel.readString();
        this.f49730b = parcel.readString();
        int i10 = parcel.readInt();
        this.f49729a = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            String string = parcel.readString();
            if (string == null) {
                this.f49729a.add(null);
            } else {
                this.f49729a.add(Gb.c.j(string));
            }
        }
    }
}
