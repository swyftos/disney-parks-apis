package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDebugSettingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2052l extends AbstractC2043k {
    private static final ViewDataBinding.i x0 = null;
    private static final SparseIntArray y0;
    private final NestedScrollView v0;
    private long w0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y0 = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.environment_text, 3);
        sparseIntArray.put(R$id.location_text, 4);
        sparseIntArray.put(R$id.location_radio_group, 5);
        sparseIntArray.put(R$id.location_normal, 6);
        sparseIntArray.put(R$id.location_land, 7);
        sparseIntArray.put(R$id.location_sea, 8);
        sparseIntArray.put(R$id.location_out_park, 9);
        sparseIntArray.put(R$id.location_out_range, 10);
        sparseIntArray.put(R$id.land_text, 11);
        sparseIntArray.put(R$id.land_radio_group, 12);
        sparseIntArray.put(R$id.land_normal, 13);
        sparseIntArray.put(R$id.land_open, 14);
        sparseIntArray.put(R$id.land_close, 15);
        sparseIntArray.put(R$id.sea_text, 16);
        sparseIntArray.put(R$id.sea_radio_group, 17);
        sparseIntArray.put(R$id.sea_normal, 18);
        sparseIntArray.put(R$id.sea_open, 19);
        sparseIntArray.put(R$id.sea_close, 20);
        sparseIntArray.put(R$id.maintenance_text, 21);
        sparseIntArray.put(R$id.maintenance_radio_group, 22);
        sparseIntArray.put(R$id.maintenance_normal, 23);
        sparseIntArray.put(R$id.maintenance_entry_request_disable, 24);
        sparseIntArray.put(R$id.maintenance_tvc_disable, 25);
        sparseIntArray.put(R$id.tps_text, 26);
        sparseIntArray.put(R$id.tps_radio_group, 27);
        sparseIntArray.put(R$id.tps_normal, 28);
        sparseIntArray.put(R$id.tps_show, 29);
        sparseIntArray.put(R$id.tps_hide, 30);
        sparseIntArray.put(R$id.photo_disability_text, 31);
        sparseIntArray.put(R$id.photo_disability_radio_group, 32);
        sparseIntArray.put(R$id.photo_disability_enable, 33);
        sparseIntArray.put(R$id.photo_disability_disable, 34);
        sparseIntArray.put(R$id.photo_confirm_disability_text, 35);
        sparseIntArray.put(R$id.photo_confirm_disability_radio_group, 36);
        sparseIntArray.put(R$id.photo_confirm_disability_enable, 37);
        sparseIntArray.put(R$id.photo_confirm_disability_disable, 38);
        sparseIntArray.put(R$id.swid_text, 39);
        sparseIntArray.put(R$id.user_swid, 40);
        sparseIntArray.put(R$id.ble_id_text, 41);
        sparseIntArray.put(R$id.radio_node_ble_id, 42);
        sparseIntArray.put(R$id.device_token_text, 43);
        sparseIntArray.put(R$id.device_token, 44);
        sparseIntArray.put(R$id.data_utilization_button, 45);
        sparseIntArray.put(R$id.braze_notification_text, 46);
        sparseIntArray.put(R$id.braze_notification_action_type_spinner, 47);
        sparseIntArray.put(R$id.braze_deeplink_text, 48);
        sparseIntArray.put(R$id.braze_deeplink_action_type_spinner, 49);
        sparseIntArray.put(R$id.guideline_start, 50);
        sparseIntArray.put(R$id.guideline_end, 51);
    }

    public C2052l(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 52, x0, y0));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.w0;
            this.w0 = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.v0, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.w0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.w0 = 1L;
        }
        y();
    }

    private C2052l(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[41], (Spinner) objArr[49], (TextView) objArr[48], (Spinner) objArr[47], (TextView) objArr[46], (ConstraintLayout) objArr[0], (Button) objArr[45], (TextView) objArr[44], (TextView) objArr[43], (TextView) objArr[3], (Guideline) objArr[51], (Guideline) objArr[50], (RadioButton) objArr[15], (RadioButton) objArr[13], (RadioButton) objArr[14], (RadioGroup) objArr[12], (TextView) objArr[11], (RadioButton) objArr[7], (RadioButton) objArr[6], (RadioButton) objArr[9], (RadioButton) objArr[10], (RadioGroup) objArr[5], (RadioButton) objArr[8], (TextView) objArr[4], (RadioButton) objArr[24], (RadioButton) objArr[23], (RadioGroup) objArr[22], (TextView) objArr[21], (RadioButton) objArr[25], (RadioButton) objArr[38], (RadioButton) objArr[37], (RadioGroup) objArr[36], (TextView) objArr[35], (RadioButton) objArr[34], (RadioButton) objArr[33], (RadioGroup) objArr[32], (TextView) objArr[31], (TextView) objArr[42], (RadioButton) objArr[20], (RadioButton) objArr[18], (RadioButton) objArr[19], (RadioGroup) objArr[17], (TextView) objArr[16], (TextView) objArr[39], (OlcToolbar) objArr[2], (RadioButton) objArr[30], (RadioButton) objArr[28], (RadioGroup) objArr[27], (RadioButton) objArr[29], (TextView) objArr[26], (TextView) objArr[40]);
        this.w0 = -1L;
        this.B.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.v0 = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
