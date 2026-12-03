package G7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetEntryRequestFacilitiesResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LG7/d;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0169d extends W<EntryRequestFacilityV2> {
    public /* bridge */ int C(EntryRequestFacilityV2 entryRequestFacilityV2) {
        return super.indexOf(entryRequestFacilityV2);
    }

    public /* bridge */ int D(EntryRequestFacilityV2 entryRequestFacilityV2) {
        return super.lastIndexOf(entryRequestFacilityV2);
    }

    public /* bridge */ boolean E(EntryRequestFacilityV2 entryRequestFacilityV2) {
        return super.remove(entryRequestFacilityV2);
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestFacilityV2) {
            return y((EntryRequestFacilityV2) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestFacilityV2) {
            return C((EntryRequestFacilityV2) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestFacilityV2) {
            return D((EntryRequestFacilityV2) obj);
        }
        return -1;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestFacilityV2) {
            return E((EntryRequestFacilityV2) obj);
        }
        return false;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return z();
    }

    public /* bridge */ boolean y(EntryRequestFacilityV2 entryRequestFacilityV2) {
        return super.contains(entryRequestFacilityV2);
    }

    public /* bridge */ int z() {
        return super.size();
    }
}
