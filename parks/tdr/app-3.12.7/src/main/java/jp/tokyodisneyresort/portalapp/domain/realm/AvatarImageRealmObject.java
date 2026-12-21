package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.H4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: AvatarImageRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/AvatarImageRealmObject;", "Lio/realm/c0;", "", "image", "<init>", "([B)V", "a", "[B", "Fn", "()[B", "Gn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AvatarImageRealmObject extends AbstractC3465c0 implements H4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private byte[] image;

    /* JADX WARN: Multi-variable type inference failed */
    public AvatarImageRealmObject() {
        this(null, 1, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public byte[] Fn() {
        return getImage();
    }

    public void Gn(byte[] bArr) {
        hh(bArr);
    }

    /* JADX INFO: renamed from: J5, reason: from getter */
    public byte[] getImage() {
        return this.image;
    }

    public void hh(byte[] bArr) {
        this.image = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AvatarImageRealmObject(byte[] bArr, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : bArr);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvatarImageRealmObject(byte[] bArr) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        hh(bArr);
    }
}
