package O8;

import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: FacilitySelectScreenText.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rj\u0002\b\u0015j\u0002\b\u0012¨\u0006\u0016"}, d2 = {"LO8/m;", "", "", "screenTitle", "selectedFacilityTitle", "availableFacilityTitle", "otherAvailableFacilityTitle", "unavailableFacilityTitle", "<init>", "(Ljava/lang/String;IIIIII)V", "a", "I", "i", "()I", "b", "j", "c", "d", "g", "e", "k", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum m {
    SHOW(R.string.label_premier_access_show_select_title, R.string.label_premier_access_selected_show, R.string.label_premier_access_available_show, R.string.label_premier_access_other_available_show, R.string.label_premier_access_unavailable_show),
    OTHER_FACILITY(R.string.label_fastpass_select_attraction_title, R.string.label_fastpass_selected_attraction, R.string.label_fastpass_available_attraction, R.string.label_fastpass_other_available_attraction, R.string.label_fastpass_unavailable_attraction);

    private static final /* synthetic */ Ea.a i = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int screenTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int selectedFacilityTitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int availableFacilityTitle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int otherAvailableFacilityTitle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int unavailableFacilityTitle;

    m(int i2, int i3, int i4, int i5, int i6) {
        this.screenTitle = i2;
        this.selectedFacilityTitle = i3;
        this.availableFacilityTitle = i4;
        this.otherAvailableFacilityTitle = i5;
        this.unavailableFacilityTitle = i6;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getAvailableFacilityTitle() {
        return this.availableFacilityTitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getOtherAvailableFacilityTitle() {
        return this.otherAvailableFacilityTitle;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getScreenTitle() {
        return this.screenTitle;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getSelectedFacilityTitle() {
        return this.selectedFacilityTitle;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getUnavailableFacilityTitle() {
        return this.unavailableFacilityTitle;
    }
}
