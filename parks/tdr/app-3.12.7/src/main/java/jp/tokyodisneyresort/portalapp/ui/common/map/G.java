package jp.tokyodisneyresort.portalapp.ui.common.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import jp.tokyodisneyresort.portalapp.di.modules.W2;
import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import p144kotlin.Metadata;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5713d;

/* JADX INFO: compiled from: TdrTileProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/G;", "Lcom/google/android/gms/maps/model/q;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "x", "y", "zoom", "Lcom/google/android/gms/maps/model/n;", "a", "(III)Lcom/google/android/gms/maps/model/n;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "setMapImageService", "(Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;)V", "mapImageService", "", "", "Landroid/graphics/Bitmap;", "c", "Ljava/util/Map;", "cloudTileBitmap", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G implements com.google.android.gms.maps.model.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public MapImageService mapImageService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Bitmap> cloudTileBitmap;

    public G(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        Z7.e[] eVarArrValues = Z7.e.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(eVarArrValues.length), 16));
        for (Z7.e eVar : eVarArrValues) {
            p337za.q qVarA = p337za.w.a(eVar.getValue(), BitmapFactory.decodeResource(this.context.getResources(), eVar.getCloudTileResource()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        this.cloudTileBitmap = linkedHashMap;
        p269u7.a.INSTANCE.a(this.context).r(this);
    }

    @Override // com.google.android.gms.maps.model.q
    public com.google.android.gms.maps.model.n a(int x10, int y10, int zoom) throws ExecutionException, InterruptedException {
        p230r7.g gVar = p230r7.g.f51057a;
        Z7.e eVarA = gVar.a();
        String url = b().requestMapImage(gVar.s(), x10, y10, zoom, eVarA.getValue()).request().getUrl().getUrl();
        C3.k kVarC = new C3.k.a().b("Cookie", gVar.V()).b("User-Agent", p308x7.a.f60394a.m(this.context)).c();
        C4448t.e(kVarC, "build(...)");
        Bitmap bitmap = this.cloudTileBitmap.get(eVarA.getValue());
        C4448t.d(bitmap, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap2 = bitmap;
        try {
            bitmap2 = W2.a(this.context).d().m(eVarA.getCloudTileResource()).n(eVarA.getCloudTileResource()).S0(new C3.h(url, kVarC)).Z0().get();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return new com.google.android.gms.maps.model.n(256, 256, C5713d.a(bitmap2, Bitmap.CompressFormat.JPEG, 100));
    }

    public final MapImageService b() {
        MapImageService mapImageService = this.mapImageService;
        if (mapImageService != null) {
            return mapImageService;
        }
        C4448t.w("mapImageService");
        return null;
    }
}
