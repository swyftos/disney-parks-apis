package jp.tokyodisneyresort.portalapp.ui.license;

import I8.q0;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.aboutlibraries.ui.LibsSupportFragment;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.license.LicenseActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.k;
import w7.b;
import w7.d;

/* JADX INFO: compiled from: LicenseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/license/LicenseActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "F", "Lza/k;", "C4", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "G", "D4", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LicenseActivity extends q0 {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k container = C1287j.d(this, R.id.container);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k toolbar = C1287j.d(this, R.id.toolbar);

    private final ConstraintLayout C4() {
        return (ConstraintLayout) this.container.getValue();
    }

    private final OlcToolbar D4() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean E4(LicenseActivity licenseActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        licenseActivity.finish();
        return true;
    }

    @Override // I8.q0
    public View V2() {
        return C4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_license);
        D4().x(R.menu.toolbar_close_button_right);
        D4().setOnMenuItemClickListener(new Toolbar.h() { // from class: m9.a
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return LicenseActivity.E4(this.a, menuItem);
            }
        });
        LibsSupportFragment libsSupportFragment = new LibsSupportFragment();
        libsSupportFragment.setArguments(getIntent().getExtras());
        getSupportFragmentManager().r().p(R.id.frame_container, libsSupportFragment).i();
        X2().w1("License");
        d.a.k(this, b.G0);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
