package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDebugSettingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4994l extends AbstractC4985k {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final ViewDataBinding.i f53643x0 = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final SparseIntArray f53644y0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final NestedScrollView f53645v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f53646w0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53644y0 = sparseIntArray;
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

    public C4994l(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 52, f53643x0, f53644y0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53646w0;
            this.f53646w0 = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53645v0, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53646w0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53646w0 = 1L;
        }
        y();
    }

    private C4994l(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[41], (Spinner) objArr[49], (TextView) objArr[48], (Spinner) objArr[47], (TextView) objArr[46], (ConstraintLayout) objArr[0], (Button) objArr[45], (TextView) objArr[44], (TextView) objArr[43], (TextView) objArr[3], (Guideline) objArr[51], (Guideline) objArr[50], (RadioButton) objArr[15], (RadioButton) objArr[13], (RadioButton) objArr[14], (RadioGroup) objArr[12], (TextView) objArr[11], (RadioButton) objArr[7], (RadioButton) objArr[6], (RadioButton) objArr[9], (RadioButton) objArr[10], (RadioGroup) objArr[5], (RadioButton) objArr[8], (TextView) objArr[4], (RadioButton) objArr[24], (RadioButton) objArr[23], (RadioGroup) objArr[22], (TextView) objArr[21], (RadioButton) objArr[25], (RadioButton) objArr[38], (RadioButton) objArr[37], (RadioGroup) objArr[36], (TextView) objArr[35], (RadioButton) objArr[34], (RadioButton) objArr[33], (RadioGroup) objArr[32], (TextView) objArr[31], (TextView) objArr[42], (RadioButton) objArr[20], (RadioButton) objArr[18], (RadioButton) objArr[19], (RadioGroup) objArr[17], (TextView) objArr[16], (TextView) objArr[39], (OlcToolbar) objArr[2], (RadioButton) objArr[30], (RadioButton) objArr[28], (RadioGroup) objArr[27], (RadioButton) objArr[29], (TextView) objArr[26], (TextView) objArr[40]);
        this.f53646w0 = -1L;
        this.f53559B.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f53645v0 = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
