package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import android.content.Context;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "", "Lw7/b;", "q", "()Lw7/b;", "attractionScreenName", "h", "shopScreenName", "m", "restaurantScreenName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static void a(d dVar, Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
            w7.b bVarQ;
            C1346t.f(context, "context");
            int i = bVar == null ? -1 : b.a[bVar.ordinal()];
            if (i == 1) {
                bVarQ = dVar.q();
            } else if (i != 2) {
                bVarQ = i != 3 ? null : dVar.m();
            } else {
                bVarQ = dVar.h();
            }
            if (bVarQ != null) {
                w7.d.a.k(context, bVarQ);
            }
        }
    }

    /* JADX INFO: compiled from: StandbyPassScreenBrazeLogCustomTracker.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    w7.b h();

    w7.b m();

    w7.b q();
}
