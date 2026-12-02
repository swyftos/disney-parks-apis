package jp.tokyodisneyresort.portalapp.ui.common.map;

import U7.C1919d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.di.modules.U2;
import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrTileProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/G;", "Lcom/google/android/gms/maps/model/q;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "x", "y", "zoom", "Lcom/google/android/gms/maps/model/n;", "a", "(III)Lcom/google/android/gms/maps/model/n;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "setMapImageService", "(Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;)V", "mapImageService", "", "", "Landroid/graphics/Bitmap;", "c", "Ljava/util/Map;", "cloudTileBitmap", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G implements com.google.android.gms.maps.model.q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public MapImageService mapImageService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<String, Bitmap> cloudTileBitmap;

    public G(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        a8.e[] eVarArrValues = a8.e.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(eVarArrValues.length), 16));
        for (a8.e eVar : eVarArrValues) {
            p079za.q qVarA = p079za.w.a(eVar.k(), BitmapFactory.decodeResource(this.context.getResources(), eVar.b()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        this.cloudTileBitmap = linkedHashMap;
        y7.a.a.a(this.context).r(this);
    }

    public com.google.android.gms.maps.model.n a(int x, int y, int zoom) {
        v7.f fVar = v7.f.a;
        a8.e eVarA = fVar.a();
        String url = b().requestMapImage(fVar.s(), x, y, zoom, eVarA.k()).request().getUrl().getUrl();
        D3.k kVarC = new D3.k.a().b("Cookie", fVar.V()).b("User-Agent", B7.a.a.m(this.context)).c();
        C1346t.e(kVarC, "build(...)");
        Bitmap bitmap = this.cloudTileBitmap.get(eVarA.k());
        C1346t.d(bitmap, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap2 = bitmap;
        try {
            bitmap2 = (Bitmap) U2.a(this.context).G().i1(eVarA.b()).j1(eVarA.b()).m1(new D3.h(url, kVarC)).Z0().get();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new com.google.android.gms.maps.model.n(256, 256, C1919d.a(bitmap2, Bitmap.CompressFormat.JPEG, 100));
    }

    public final MapImageService b() {
        MapImageService mapImageService = this.mapImageService;
        if (mapImageService != null) {
            return mapImageService;
        }
        C1346t.w("mapImageService");
        return null;
    }
}
