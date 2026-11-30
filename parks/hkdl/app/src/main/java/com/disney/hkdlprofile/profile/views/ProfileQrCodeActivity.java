package com.disney.hkdlprofile.profile.views;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.navigation.fragment.NavHostFragment;
import bp.k;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.common.HKDLBaseActivity;
import com.disney.hkdlprofile.databinding.ActivityProfileQrCodeBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/hkdlprofile/profile/views/ProfileQrCodeActivity;", "Lcom/disney/hkdlprofile/common/HKDLBaseActivity;", "<init>", "()V", "binding", "Lcom/disney/hkdlprofile/databinding/ActivityProfileQrCodeBinding;", "getToolbar", "Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileQrCodeActivity extends HKDLBaseActivity {
    private ActivityProfileQrCodeBinding binding;

    @Override // com.disney.hkdlprofile.common.HKDLBaseActivity
    public HKDLToolbar getToolbar() {
        ActivityProfileQrCodeBinding activityProfileQrCodeBinding = this.binding;
        if (activityProfileQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileQrCodeBinding = null;
        }
        return activityProfileQrCodeBinding.toolbar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityProfileQrCodeBinding activityProfileQrCodeBindingInflate = ActivityProfileQrCodeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityProfileQrCodeBindingInflate, "inflate(...)");
        this.binding = activityProfileQrCodeBindingInflate;
        NavHostFragment navHostFragmentN0 = getSupportFragmentManager().n0(R.id.nav_host_fragment);
        NavHostFragment navHostFragment = navHostFragmentN0 instanceof NavHostFragment ? navHostFragmentN0 : null;
        if (navHostFragment != null) {
            androidx.navigation.fragment.c.a(navHostFragment).c0(R.navigation.nav_profile);
        }
        ActivityProfileQrCodeBinding activityProfileQrCodeBinding = this.binding;
        if (activityProfileQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileQrCodeBinding = null;
        }
        setContentView(activityProfileQrCodeBinding.getRoot());
        EdgeToEdge.d(this, (y0) null, (y0) null, 3, (Object) null);
        k.e(this, false, 1, null);
    }
}
