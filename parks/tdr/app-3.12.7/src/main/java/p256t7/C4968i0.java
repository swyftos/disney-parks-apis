package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.FacilitySuspensionsView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.OperatingHoursView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.TicketSalesView;
import p311xa.N;

/* JADX INFO: renamed from: t7.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityParkInformationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4968i0 extends AbstractC4959h0 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53487F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53488G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53489E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53488G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.calendar_list, 3);
        sparseIntArray.put(R$id.park_select_view, 4);
        sparseIntArray.put(R$id.operating_hours_view, 5);
        sparseIntArray.put(R$id.ticket_sales_view, 6);
        sparseIntArray.put(R$id.facility_suspensions_view, 7);
    }

    public C4968i0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53487F, f53488G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53489E;
            this.f53489E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53452z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53489E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53489E = 1L;
        }
        y();
    }

    private C4968i0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CalendarListView) objArr[3], (LinearLayout) objArr[0], (FacilitySuspensionsView) objArr[7], (NestedScrollView) objArr[1], (OperatingHoursView) objArr[5], (LocationTabLayoutView) objArr[4], (TicketSalesView) objArr[6], (OlcToolbar) objArr[2]);
        this.f53489E = -1L;
        this.f53450x.setTag(null);
        this.f53452z.setTag(null);
        B(view);
        r();
    }
}
