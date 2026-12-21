package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGuideTabLayout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.OnlineCheckInUnlockTutorialView;
import p311xa.N;

/* JADX INFO: renamed from: t7.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentSmartKeyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5063s6 extends AbstractC5054r6 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final ViewDataBinding.i f54057N = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final SparseIntArray f54058O;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f54059M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54058O = sparseIntArray;
        sparseIntArray.put(R$id.online_check_in_video, 5);
        sparseIntArray.put(R$id.toolbar_online_check_in_assign, 6);
        sparseIntArray.put(R$id.layout_room, 7);
        sparseIntArray.put(R$id.room_number, 8);
        sparseIntArray.put(R$id.text_guests_name, 9);
        sparseIntArray.put(R$id.text_period, 10);
        sparseIntArray.put(R$id.text_title, 11);
        sparseIntArray.put(R$id.unlock_button, 12);
        sparseIntArray.put(R$id.button_minimum_attendant, 13);
        sparseIntArray.put(R$id.view_unlock_tutorial, 14);
        sparseIntArray.put(R$id.view_unlock_tap, 15);
    }

    public C5063s6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 16, f54057N, f54058O));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54059M;
            this.f54059M = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54022w, true);
            N.g(this.f54024y, true);
            N.h(this.f54010A, true);
            N.g(this.f54015F, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54059M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54059M = 1L;
        }
        y();
    }

    private C5063s6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (Button) objArr[13], (Button) objArr[3], (ConstraintLayout) objArr[0], (OnlineCheckInGuideTabLayout) objArr[4], (LinearLayout) objArr[7], (OnlineCheckInVideoView) objArr[5], (OnlineCheckInRoomNumberView) objArr[8], (TextView) objArr[9], (TextView) objArr[1], (TextView) objArr[10], (TextView) objArr[11], (OnlineCheckInGroupToolbar) objArr[6], (Button) objArr[12], (View) objArr[15], (OnlineCheckInUnlockTutorialView) objArr[14]);
        this.f54059M = -1L;
        this.f54022w.setTag(null);
        this.f54024y.setTag(null);
        this.f54025z.setTag(null);
        this.f54010A.setTag(null);
        this.f54015F.setTag(null);
        B(view);
        r();
    }
}
