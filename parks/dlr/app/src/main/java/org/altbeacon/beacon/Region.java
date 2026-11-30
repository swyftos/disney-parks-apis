package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import pn0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Region implements Parcelable, Serializable {
    protected final List<e> a;
    protected final String b;
    protected final String c;
    private static final Pattern d = Pattern.compile("^[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}$");
    public static final Parcelable.Creator<Region> CREATOR = new a();

    class a implements Parcelable.Creator<Region> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Region createFromParcel(Parcel parcel) {
            return new Region(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Region[] newArray(int i) {
            return new Region[i];
        }
    }

    public Region(String str, List<e> list) {
        this(str, list, null);
    }

    private void h(String str) throws IllegalArgumentException {
        if (str == null || d.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("Invalid mac address: '" + str + "' Must be 6 hex bytes separated by colons.");
    }

    @Deprecated
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Region clone() {
        return new Region(this.c, this.a, this.b);
    }

    public e b() {
        return c(0);
    }

    public e c(int i) {
        if (this.a.size() > i) {
            return this.a.get(i);
        }
        return null;
    }

    public List<e> d() {
        return new ArrayList(this.a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Region) {
            return ((Region) obj).c.equals(this.c);
        }
        return false;
    }

    public boolean f(Region region) {
        if (region.a.size() != this.a.size()) {
            return false;
        }
        for (int i = 0; i < region.a.size(); i++) {
            if (region.c(i) == null && c(i) != null) {
                return false;
            }
            if (region.c(i) != null && c(i) == null) {
                return false;
            }
            if ((region.c(i) != null || c(i) != null) && !region.c(i).equals(c(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean g(Beacon beacon) {
        int size = this.a.size();
        while (true) {
            size--;
            if (size < 0) {
                String str = this.b;
                return str == null || str.equalsIgnoreCase(beacon.g);
            }
            e eVar = this.a.get(size);
            e eVarL = size < beacon.a.size() ? beacon.l(size) : null;
            if ((eVarL == null && eVar != null) || (eVarL != null && eVar != null && !eVar.equals(eVarL))) {
                return false;
            }
        }
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<e> it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            e next = it.next();
            if (i > 1) {
                sb.append(" ");
            }
            sb.append("id");
            sb.append(i);
            sb.append(": ");
            sb.append(next == null ? CommonNewRelicUtils.NULL_STRING : next.toString());
            i++;
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.b);
        parcel.writeInt(this.a.size());
        for (e eVar : this.a) {
            if (eVar != null) {
                parcel.writeString(eVar.toString());
            } else {
                parcel.writeString(null);
            }
        }
    }

    public Region(String str, List<e> list, String str2) {
        h(str2);
        this.a = new ArrayList(list);
        this.c = str;
        this.b = str2;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    protected Region(Parcel parcel) {
        this.c = parcel.readString();
        this.b = parcel.readString();
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string == null) {
                this.a.add(null);
            } else {
                this.a.add(e.h(string));
            }
        }
    }
}
