package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.B4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: AvatarImageRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/AvatarImageRealmObject;", "Lio/realm/c0;", "", "image", "<init>", "([B)V", "a", "[B", "Zm", "()[B", "an", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AvatarImageRealmObject extends AbstractC1490c0 implements B4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private byte[] image;

    /* JADX WARN: Multi-variable type inference failed */
    public AvatarImageRealmObject() {
        this(null, 1, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: J5, reason: from getter */
    public byte[] getImage() {
        return this.image;
    }

    public void Og(byte[] bArr) {
        this.image = bArr;
    }

    public byte[] Zm() {
        return getImage();
    }

    public void an(byte[] bArr) {
        Og(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AvatarImageRealmObject(byte[] bArr, int i, k kVar) {
        this((i & 1) != 0 ? null : bArr);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvatarImageRealmObject(byte[] bArr) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Og(bArr);
    }
}
