package jp.tokyodisneyresort.portalapp.utils;

import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/o;", "", "<init>", "()V", "T", "Lp7/a;", "Lw8/i;", "data", "Lza/G;", "a", "(Lp7/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "area", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1293o {
    public static final C1293o a = new C1293o();

    private C1293o() {
    }

    public final <T> void a(p7.a<T, p066w8.i> data) {
        C1346t.f(data, "data");
        com.google.firebase.crashlytics.a aVarA = com.google.firebase.crashlytics.a.a();
        String str = String.format("action: %s, state = %s", Arrays.copyOf(new Object[]{data.a, data.b.getClass().getSimpleName()}, 2));
        C1346t.e(str, "format(...)");
        aVarA.c(str);
    }

    public final void b(EntryRequestFacilityV2 entryRequestFacility, EntryRequestFacilityStage stage, EntryRequestAreaInfo area) {
        C1346t.f(entryRequestFacility, "entryRequestFacility");
        C1346t.f(stage, "stage");
        C1346t.f(area, "area");
        String str = String.format("EntryRequestTarget: showId = %s, stageId = %s, areaId = %s", Arrays.copyOf(new Object[]{Long.valueOf(entryRequestFacility.mn()), stage.in(), area.getId()}, 3));
        C1346t.e(str, "format(...)");
        com.google.firebase.crashlytics.a.a().d(new IllegalStateException(str));
    }
}
