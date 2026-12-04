package L8;

import O7.B0;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;

/* JADX INFO: compiled from: TakeOverType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B=\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0018j\u0002\b\u0012j\u0002\b\u0019j\u0002\b\rj\u0002\b\u0016j\u0002\b\u0010j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"LL8/o0;", "", "", "headerImageRes", "titleTextRes", "descriptionTextRes", "actionTextRes", "LO7/B0;", "spotlightIdentifier", "<init>", "(Ljava/lang/String;IIIIILO7/B0;)V", "a", "I", "i", "()I", "b", "k", "c", "g", "d", "e", "LO7/B0;", "j", "()LO7/B0;", "f", "h", "l", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum o0 {
    DISNEY_MOBILE_ORDER(R.drawable.img_photo_takeover_dpa, R.string.label_takeover_mobile_order_title, R.string.label_takeover_mobile_order_message, R.string.label_takeover_action_text, B0.f),
    PREMIER_ACCESS(R.drawable.img_photo_takeover_dpa, R.string.label_takeover_premier_access_title, R.string.label_takeover_premier_access_message, R.string.label_takeover_action_text, B0.c),
    ENTRY_REQUEST(R.drawable.img_photo_takeover_entry, R.string.label_takeover_entry_request_title, R.string.label_takeover_entry_request_message, R.string.label_takeover_action_text, null, 16, null),
    EXPERIENCE_SHARE(R.drawable.img_photo_card_takeover_party, R.string.label_takeover_experience_share_title, R.string.label_takeover_experience_share_message, R.string.label_takeover_action_text, B0.b),
    PRIORITY_PASS(R.drawable.img_photo_takeover_dpa, R.string.label_priority_pass, R.string.label_priority_pass_ticketing, R.string.label_takeover_action_text, B0.e),
    PALPALOOZA(0, R.string.label_palpalooza_take_over_dialog_title, R.string.label_palpalooza_take_over_dialog_message, R.string.label_palpalooza_take_over_dialog_button, B0.h),
    TDS25(R.drawable.img_tds25_takeover, R.string.label_tds25_take_over_dialog_title, R.string.label_tds25_take_over_dialog_message, R.string.label_tds25_take_over_dialog_button, B0.i);

    private static final /* synthetic */ Ea.a n = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int headerImageRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int titleTextRes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int descriptionTextRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int actionTextRes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final B0 spotlightIdentifier;

    o0(int i, int i2, int i3, int i4, B0 b0) {
        this.headerImageRes = i;
        this.titleTextRes = i2;
        this.descriptionTextRes = i3;
        this.actionTextRes = i4;
        this.spotlightIdentifier = b0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getActionTextRes() {
        return this.actionTextRes;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getDescriptionTextRes() {
        return this.descriptionTextRes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getHeaderImageRes() {
        return this.headerImageRes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final B0 getSpotlightIdentifier() {
        return this.spotlightIdentifier;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getTitleTextRes() {
        return this.titleTextRes;
    }

    /* synthetic */ o0(int i, int i2, int i3, int i4, B0 b0, int i5, C1338k c1338k) {
        this(i, i2, i3, i4, (i5 & 16) != 0 ? null : b0);
    }
}
