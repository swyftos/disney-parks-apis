package com.disney.wdpro.beaconservices.model;

import com.disney.wdpro.dine.util.DineConstants;
import com.google.common.base.l;
import fp0.e;
import java.util.ArrayList;
import java.util.UUID;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: classes34.dex */
public class RegionBuilder {
    private e major;
    private e minor;
    private String uniqueId;
    private final UUID uuid;

    public RegionBuilder(String str, int i, int i2) throws IllegalArgumentException, NullPointerException {
        this.uuid = UUID.fromString(str);
        if (i > 0) {
            this.major = e.d(i);
        }
        if (i2 > 0) {
            this.minor = e.d(i2);
        }
    }

    private String getUniqueId() {
        if (this.uniqueId == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.uuid.toString());
            e eVar = this.major;
            if (eVar != null) {
                arrayList.add(eVar.toString());
            }
            e eVar2 = this.minor;
            if (eVar2 != null) {
                arrayList.add(eVar2.toString());
            }
            this.uniqueId = l.k(DineConstants.COLON_CHAR_STRING).f(arrayList);
        }
        return this.uniqueId;
    }

    public static RegionBuilder parse(String str) throws IllegalArgumentException, NullPointerException {
        String[] strArrSplit = str.split(DineConstants.COLON_CHAR_STRING);
        return new RegionBuilder(strArrSplit[0], strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 0, strArrSplit.length > 2 ? Integer.parseInt(strArrSplit[2]) : 0);
    }

    public Region build() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.f(this.uuid));
        e eVar = this.major;
        if (eVar != null) {
            arrayList.add(eVar);
        }
        e eVar2 = this.minor;
        if (eVar2 != null) {
            arrayList.add(eVar2);
        }
        return new Region(getUniqueId(), arrayList);
    }

    public String toString() {
        return getUniqueId();
    }

    public RegionBuilder(String str) throws IllegalArgumentException, NullPointerException {
        this(str, 0, 0);
    }
}
