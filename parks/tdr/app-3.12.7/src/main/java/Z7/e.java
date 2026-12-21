package Z7;

import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p270u8.n;

/* JADX INFO: compiled from: DayNightEnum.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017j\u0002\b\u0019j\u0002\b\u001e¨\u0006\u001f"}, d2 = {"LZ7/e;", "", "", "value", "", "cloudTileResource", "Lu8/n;", "zoomVideo", "selectAreaVideo", "selectLandVideo", "selectSeaVideo", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILu8/n;Lu8/n;Lu8/n;Lu8/n;)V", "a", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "b", "I", "()I", "c", "Lu8/n;", "l", "()Lu8/n;", "d", "g", "e", "i", "f", "j", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum e {
    DAY("daytime", R$drawable.tile_cloud, n.CLOUD_ZOOM, n.SELECT_AREA, n.SELECT_LAND, n.SELECT_SEA),
    NIGHT("nighttime", R$drawable.tile_cloud_nighttime, n.CLOUD_ZOOM_NIGHT, n.SELECT_AREA_NIGHT, n.SELECT_LAND_NIGHT, n.SELECT_SEA_NIGHT);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f14139j = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int cloudTileResource;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n zoomVideo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final n selectAreaVideo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n selectLandVideo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final n selectSeaVideo;

    e(String str, int i10, n nVar, n nVar2, n nVar3, n nVar4) {
        this.value = str;
        this.cloudTileResource = i10;
        this.zoomVideo = nVar;
        this.selectAreaVideo = nVar2;
        this.selectLandVideo = nVar3;
        this.selectSeaVideo = nVar4;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCloudTileResource() {
        return this.cloudTileResource;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final n getSelectAreaVideo() {
        return this.selectAreaVideo;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final n getSelectLandVideo() {
        return this.selectLandVideo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final n getSelectSeaVideo() {
        return this.selectSeaVideo;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final n getZoomVideo() {
        return this.zoomVideo;
    }
}
