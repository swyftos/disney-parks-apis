package N8;

import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: FacilitySelectScreenText.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rj\u0002\b\u0015j\u0002\b\u0012¨\u0006\u0016"}, d2 = {"LN8/m;", "", "", "screenTitle", "selectedFacilityTitle", "availableFacilityTitle", "otherAvailableFacilityTitle", "unavailableFacilityTitle", "<init>", "(Ljava/lang/String;IIIIII)V", "a", "I", "i", "()I", "b", "j", "c", "d", "g", "e", "k", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum m {
    SHOW(R$string.label_premier_access_show_select_title, R$string.label_premier_access_selected_show, R$string.label_premier_access_available_show, R$string.label_premier_access_other_available_show, R$string.label_premier_access_unavailable_show),
    OTHER_FACILITY(R$string.label_fastpass_select_attraction_title, R$string.label_fastpass_selected_attraction, R$string.label_fastpass_available_attraction, R$string.label_fastpass_other_available_attraction, R$string.label_fastpass_unavailable_attraction);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f9299i = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int screenTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int selectedFacilityTitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int availableFacilityTitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int otherAvailableFacilityTitle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int unavailableFacilityTitle;

    m(int i10, int i11, int i12, int i13, int i14) {
        this.screenTitle = i10;
        this.selectedFacilityTitle = i11;
        this.availableFacilityTitle = i12;
        this.otherAvailableFacilityTitle = i13;
        this.unavailableFacilityTitle = i14;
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
