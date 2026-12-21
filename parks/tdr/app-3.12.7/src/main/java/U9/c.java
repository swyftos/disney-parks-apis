package U9;

import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: PhotoCardType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"LU9/c;", "", "", "titleRes", "imageRes", "<init>", "(Ljava/lang/String;III)V", "a", "I", "g", "()I", "b", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum c {
    PHOTO_KEY(R$string.label_photo_list_empty_key, R$drawable.img_myphoto_blank_1),
    PHOTO_MAP(R$string.label_photo_list_empty_map, R$drawable.img_myphoto_blank_2);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f11800f = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int titleRes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int imageRes;

    c(int i10, int i11) {
        this.titleRes = i10;
        this.imageRes = i11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTitleRes() {
        return this.titleRes;
    }
}
