package D7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: D7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvatarResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LD7/b;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0773b extends W<Avatar> {
    public /* bridge */ int B() {
        return super.size();
    }

    public /* bridge */ int C(Avatar avatar) {
        return super.indexOf(avatar);
    }

    public /* bridge */ int D(Avatar avatar) {
        return super.lastIndexOf(avatar);
    }

    public /* bridge */ boolean H(Avatar avatar) {
        return super.remove(avatar);
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof Avatar) {
            return y((Avatar) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof Avatar) {
            return C((Avatar) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof Avatar) {
            return D((Avatar) obj);
        }
        return -1;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof Avatar) {
            return H((Avatar) obj);
        }
        return false;
    }

    @Override // io.realm.W, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return B();
    }

    public /* bridge */ boolean y(Avatar avatar) {
        return super.contains(avatar);
    }
}
