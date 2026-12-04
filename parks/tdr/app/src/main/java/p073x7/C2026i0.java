package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityParkInformationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2026i0 extends AbstractC2017h0 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.calendar_list, 3);
        sparseIntArray.put(R$id.park_select_view, 4);
        sparseIntArray.put(R$id.operating_hours_view, 5);
        sparseIntArray.put(R$id.ticket_sales_view, 6);
        sparseIntArray.put(R$id.facility_suspensions_view, 7);
    }

    public C2026i0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.z, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private C2026i0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CalendarListView) objArr[3], (LinearLayout) objArr[0], (FacilitySuspensionsView) objArr[7], (NestedScrollView) objArr[1], (OperatingHoursView) objArr[5], (LocationTabLayoutView) objArr[4], (TicketSalesView) objArr[6], (OlcToolbar) objArr[2]);
        this.E = -1L;
        this.x.setTag(null);
        this.z.setTag(null);
        B(view);
        r();
    }
}
