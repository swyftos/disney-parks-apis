package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityUserSettingsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O0 extends N0 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final ViewDataBinding.i f52592c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final SparseIntArray f52593d0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final NestedScrollView f52594a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f52595b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52593d0 = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.login_button, 3);
        sparseIntArray.put(R$id.user_info_layout, 4);
        sparseIntArray.put(R$id.avatar_icon, 5);
        sparseIntArray.put(R$id.avatar_change_text, 6);
        sparseIntArray.put(R$id.user_name_text, 7);
        sparseIntArray.put(R$id.user_info_header_text, 8);
        sparseIntArray.put(R$id.user_info_text, 9);
        sparseIntArray.put(R$id.purchase_history_text, 10);
        sparseIntArray.put(R$id.configuration_header_text, 11);
        sparseIntArray.put(R$id.notification_text, 12);
        sparseIntArray.put(R$id.support_header_text, 13);
        sparseIntArray.put(R$id.news_layout, 14);
        sparseIntArray.put(R$id.news_text, 15);
        sparseIntArray.put(R$id.news_badges_text, 16);
        sparseIntArray.put(R$id.braze_news_text, 17);
        sparseIntArray.put(R$id.usage_application_text, 18);
        sparseIntArray.put(R$id.join_group_text, 19);
        sparseIntArray.put(R$id.faq_text, 20);
        sparseIntArray.put(R$id.contact_text, 21);
        sparseIntArray.put(R$id.other_header_text, 22);
        sparseIntArray.put(R$id.privacy_policy_text, 23);
        sparseIntArray.put(R$id.terms_of_use_text, 24);
        sparseIntArray.put(R$id.agreement_text, 25);
        sparseIntArray.put(R$id.commercial_text, 26);
        sparseIntArray.put(R$id.theme_park_terms_of_use_text, 27);
        sparseIntArray.put(R$id.other_info_text, 28);
        sparseIntArray.put(R$id.logout_border, 29);
        sparseIntArray.put(R$id.logout_text, 30);
    }

    public O0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 31, f52592c0, f52593d0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52595b0;
            this.f52595b0 = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52594a0, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52595b0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52595b0 = 1L;
        }
        y();
    }

    private O0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[25], (TextView) objArr[6], (AvatarIconView) objArr[5], (TextView) objArr[17], (TextView) objArr[26], (TextView) objArr[11], (TextView) objArr[21], (ConstraintLayout) objArr[0], (TextView) objArr[20], (TextView) objArr[19], (Button) objArr[3], (View) objArr[29], (TextView) objArr[30], (TextView) objArr[16], (ConstraintLayout) objArr[14], (TextView) objArr[15], (TextView) objArr[12], (TextView) objArr[22], (TextView) objArr[28], (TextView) objArr[23], (TextView) objArr[10], (TextView) objArr[13], (TextView) objArr[24], (TextView) objArr[27], (OlcToolbar) objArr[2], (TextView) objArr[18], (TextView) objArr[8], (ConstraintLayout) objArr[4], (TextView) objArr[9], (TextView) objArr[7]);
        this.f52595b0 = -1L;
        this.f52446D.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f52594a0 = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
