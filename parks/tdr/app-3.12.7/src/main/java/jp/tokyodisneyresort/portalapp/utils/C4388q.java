package jp.tokyodisneyresort.portalapp.utils;

import com.disney.id.android.Guest;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/q;", "", "<init>", "()V", "T", "Ll7/a;", "Lv8/j;", Guest.DATA, "Lza/G;", "a", "(Ll7/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "area", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4388q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4388q f46950a = new C4388q();

    private C4388q() {
    }

    public final <T> void a(p153l7.a<T, p283v8.j> data) {
        C4448t.f(data, "data");
        com.google.firebase.crashlytics.a aVarA = com.google.firebase.crashlytics.a.a();
        String str = String.format("action: %s, state = %s", Arrays.copyOf(new Object[]{data.f47454a, data.f47455b.getClass().getSimpleName()}, 2));
        C4448t.e(str, "format(...)");
        aVarA.c(str);
    }

    public final void b(EntryRequestFacilityV2 entryRequestFacility, EntryRequestFacilityStage stage, EntryRequestAreaInfo area) {
        C4448t.f(entryRequestFacility, "entryRequestFacility");
        C4448t.f(stage, "stage");
        C4448t.f(area, "area");
        String str = String.format("EntryRequestTarget: showId = %s, stageId = %s, areaId = %s", Arrays.copyOf(new Object[]{Long.valueOf(entryRequestFacility.Sn()), stage.On(), area.getId()}, 3));
        C4448t.e(str, "format(...)");
        com.google.firebase.crashlytics.a.a().d(new IllegalStateException(str));
    }
}
