package p073x7;

import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.FacilitySuspensionsView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.OperatingHoursView;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.TicketSalesView;

/* JADX INFO: renamed from: x7.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityParkInformationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2017h0 extends ViewDataBinding {
    public final OperatingHoursView A;
    public final LocationTabLayoutView B;
    public final TicketSalesView C;
    public final OlcToolbar D;
    public final CalendarListView w;
    public final LinearLayout x;
    public final FacilitySuspensionsView y;
    public final NestedScrollView z;

    protected AbstractC2017h0(Object obj, View view, int i, CalendarListView calendarListView, LinearLayout linearLayout, FacilitySuspensionsView facilitySuspensionsView, NestedScrollView nestedScrollView, OperatingHoursView operatingHoursView, LocationTabLayoutView locationTabLayoutView, TicketSalesView ticketSalesView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = calendarListView;
        this.x = linearLayout;
        this.y = facilitySuspensionsView;
        this.z = nestedScrollView;
        this.A = operatingHoursView;
        this.B = locationTabLayoutView;
        this.C = ticketSalesView;
        this.D = olcToolbar;
    }
}
