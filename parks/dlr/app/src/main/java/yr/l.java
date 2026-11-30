package yr;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00104\u001a\u0004\u0018\u0001038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R'\u0010?\u001a\u0012\u0012\u0004\u0012\u00020>\u0012\u0006\u0012\u0004\u0018\u00010>\u0018\u00010=8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010I\u001a\u0004\u0018\u00010H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lyr/l;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "Lyr/m;", "guestSelectionContent", "Lyr/m;", "d", "()Lyr/m;", "Lyr/s;", "manageScreenContent", "Lyr/s;", "g", "()Lyr/s;", "Lyr/j;", "assignToGuest", "Lyr/j;", "b", "()Lyr/j;", "Lyr/i;", "admission", "Lyr/i;", "a", "()Lyr/i;", "Lyr/a;", "scanTab", "Lyr/a;", "m", "()Lyr/a;", "Lyr/d0;", "productTypes", "Lyr/d0;", "l", "()Lyr/d0;", "Lyr/t;", "magicbandPlusUpdate", "Lyr/t;", "f", "()Lyr/t;", "Lyr/w;", "photoPassPopup", "Lyr/w;", "j", "()Lyr/w;", "Lyr/v;", "pairingMagicBandPlus", "Lyr/v;", "i", "()Lyr/v;", "Lyr/y;", "productMenu", "Lyr/y;", "k", "()Lyr/y;", "Lyr/a0;", "themeSelection", "Lyr/a0;", "n", "()Lyr/a0;", StringUtils.EMPTY, StringUtils.EMPTY, "externalDeeplink", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lyr/o;", "pairingComplete", "Lyr/o;", "h", "()Lyr/o;", "Lyr/p;", "magicBandList", "Lyr/p;", "e", "()Lyr/p;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final i admission;

    @Nullable
    private final j assignToGuest;

    @Nullable
    private final Map<String, String> externalDeeplink;

    @Nullable
    private final m guestSelectionContent;

    @Nullable
    private final p magicBandList;

    @Nullable
    private final HawkeyeRawMbpUpdateContent magicbandPlusUpdate;

    @Nullable
    private final s manageScreenContent;

    @Nullable
    private final HawkeyeRawLinkingConfirmationScreenContent pairingComplete;

    @Nullable
    private final v pairingMagicBandPlus;

    @Nullable
    private final HawkeyeRawPhotoPassPopupContent photoPassPopup;

    @Nullable
    private final HawkeyeRawProductMenuContent productMenu;

    @Nullable
    private final HawkeyeTabBarProductTypesContent productTypes;

    @Nullable
    private final a scanTab;

    @Nullable
    private final HawkeyeRawThemeSelectionContent themeSelection;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final i getAdmission() {
        return this.admission;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final j getAssignToGuest() {
        return this.assignToGuest;
    }

    @Nullable
    public final Map<String, String> c() {
        return this.externalDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final m getGuestSelectionContent() {
        return this.guestSelectionContent;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final p getMagicBandList() {
        return this.magicBandList;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HawkeyeRawMbpUpdateContent getMagicbandPlusUpdate() {
        return this.magicbandPlusUpdate;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final s getManageScreenContent() {
        return this.manageScreenContent;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyeRawLinkingConfirmationScreenContent getPairingComplete() {
        return this.pairingComplete;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final v getPairingMagicBandPlus() {
        return this.pairingMagicBandPlus;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        MagicAccessDocumentValidation.ValidationResult validationResultIsValid;
        m mVar = this.guestSelectionContent;
        return (mVar == null || (validationResultIsValid = mVar.isValid()) == null) ? new MagicAccessDocumentValidation.ValidationResult.Failed("guestSelectionContent") : validationResultIsValid;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final HawkeyeRawPhotoPassPopupContent getPhotoPassPopup() {
        return this.photoPassPopup;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyeRawProductMenuContent getProductMenu() {
        return this.productMenu;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final HawkeyeTabBarProductTypesContent getProductTypes() {
        return this.productTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final a getScanTab() {
        return this.scanTab;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final HawkeyeRawThemeSelectionContent getThemeSelection() {
        return this.themeSelection;
    }
}
