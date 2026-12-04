package G7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetEntryRequestTicketStatusResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LG7/e;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0170e extends W<EntryRequestTicketStatusInfo> {
    public /* bridge */ int C(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        return super.indexOf(entryRequestTicketStatusInfo);
    }

    public /* bridge */ int D(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        return super.lastIndexOf(entryRequestTicketStatusInfo);
    }

    public /* bridge */ boolean E(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        return super.remove(entryRequestTicketStatusInfo);
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestTicketStatusInfo) {
            return y((EntryRequestTicketStatusInfo) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestTicketStatusInfo) {
            return C((EntryRequestTicketStatusInfo) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestTicketStatusInfo) {
            return D((EntryRequestTicketStatusInfo) obj);
        }
        return -1;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof EntryRequestTicketStatusInfo) {
            return E((EntryRequestTicketStatusInfo) obj);
        }
        return false;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return z();
    }

    public /* bridge */ boolean y(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        return super.contains(entryRequestTicketStatusInfo);
    }

    public /* bridge */ int z() {
        return super.size();
    }
}
