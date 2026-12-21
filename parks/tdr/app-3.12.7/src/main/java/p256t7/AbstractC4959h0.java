package p256t7;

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

/* JADX INFO: renamed from: t7.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityParkInformationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4959h0 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OperatingHoursView f53445A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LocationTabLayoutView f53446B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TicketSalesView f53447C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f53448D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CalendarListView f53449w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FacilitySuspensionsView f53451y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final NestedScrollView f53452z;

    protected AbstractC4959h0(Object obj, View view, int i10, CalendarListView calendarListView, LinearLayout linearLayout, FacilitySuspensionsView facilitySuspensionsView, NestedScrollView nestedScrollView, OperatingHoursView operatingHoursView, LocationTabLayoutView locationTabLayoutView, TicketSalesView ticketSalesView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53449w = calendarListView;
        this.f53450x = linearLayout;
        this.f53451y = facilitySuspensionsView;
        this.f53452z = nestedScrollView;
        this.f53445A = operatingHoursView;
        this.f53446B = locationTabLayoutView;
        this.f53447C = ticketSalesView;
        this.f53448D = olcToolbar;
    }
}
