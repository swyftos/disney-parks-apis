package jp.tokyodisneyresort.portalapp.ui.main.map;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: OlcMapMarkerPriority.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/m;", "", "", "zIndex", "<init>", "(Ljava/lang/String;IF)V", "a", "F", "b", "()F", "c", "d", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum m {
    FACILITY(3.0f),
    RESTROOM(1.0f),
    HOTEL(2.0f),
    STATION(2.0f);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f44712g = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float zIndex;

    m(float f10) {
        this.zIndex = f10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }
}
