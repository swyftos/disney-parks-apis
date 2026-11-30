package uw;

import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalActivity;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import pw.ActiveFeaturesParams;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Luw/a;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "params", "", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "f", "(Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;", "d0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "e", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "u", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;)V", "Lpw/a;", "g", "(Lpw/a;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    void d(@NotNull HawkeyeOtaUpdateScreenConfig params);

    void d0(@NotNull HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams params);

    void e(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams params);

    void f(@NotNull HawkeyePairingFlowActivity.HawkeyePairingData params);

    void g(@NotNull ActiveFeaturesParams params);

    void u(@NotNull HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams params);
}
