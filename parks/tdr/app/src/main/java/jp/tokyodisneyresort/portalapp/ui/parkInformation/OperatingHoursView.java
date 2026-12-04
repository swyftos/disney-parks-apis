package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import O7.N;
import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.f;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.l2;

/* JADX INFO: compiled from: OperatingHoursView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/OperatingHoursView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LO7/N;", "parkType", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "parkCalendars", "Lza/G;", "a", "(LO7/N;Ljava/util/List;)V", "Ljava/util/List;", "Lx7/l2;", "b", "Lx7/l2;", "binding", "value", "c", "LO7/N;", "getParkType", "()LO7/N;", "setParkType", "(LO7/N;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OperatingHoursView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private List<? extends ParkOperationCalendar> parkCalendars;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l2 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private N parkType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperatingHoursView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.parkCalendars = C1321q.k();
        l2 l2VarE = f.e(LayoutInflater.from(context), R.layout.custom_operating_hours, this, true);
        C1346t.e(l2VarE, "inflate(...)");
        this.binding = l2VarE;
        this.parkType = N.b;
        setOrientation(1);
    }

    public final void a(N parkType, List<? extends ParkOperationCalendar> parkCalendars) {
        String string;
        Object next;
        C1346t.f(parkType, "parkType");
        C1346t.f(parkCalendars, "parkCalendars");
        this.parkCalendars = parkCalendars;
        Iterator<T> it = parkCalendars.iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ParkOperationCalendar) next).K6() != parkType);
        ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) next;
        if (parkOperationCalendar != null) {
            if (parkOperationCalendar.an() || parkOperationCalendar.hn()) {
                if (parkOperationCalendar.hn()) {
                    string = getContext().getString(R.string.label_park_undecided_message);
                } else if (parkOperationCalendar.an()) {
                    string = getContext().getString(R.string.label_park_closed_day_message);
                }
                TextView textParkOperation = this.binding.x;
                C1346t.e(textParkOperation, "textParkOperation");
                d1.j(textParkOperation, string);
                TextView textOperatingHours = this.binding.w;
                C1346t.e(textOperatingHours, "textOperatingHours");
                textOperatingHours.setVisibility(8);
                TextView textSpOperatingHours = this.binding.y;
                C1346t.e(textSpOperatingHours, "textSpOperatingHours");
                textSpOperatingHours.setVisibility(8);
                TextView textSpWord = this.binding.z;
                C1346t.e(textSpWord, "textSpWord");
                textSpWord.setVisibility(parkOperationCalendar.hn() ? 0 : 8);
                return;
            }
            TextView textParkOperation2 = this.binding.x;
            C1346t.e(textParkOperation2, "textParkOperation");
            textParkOperation2.setVisibility(8);
            TextView textOperatingHours2 = this.binding.w;
            C1346t.e(textOperatingHours2, "textOperatingHours");
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            d1.j(textOperatingHours2, U7.N.g(parkOperationCalendar, context));
            TextView textSpOperatingHours2 = this.binding.y;
            C1346t.e(textSpOperatingHours2, "textSpOperatingHours");
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            d1.j(textSpOperatingHours2, U7.N.j(parkOperationCalendar, context2));
            TextView textSpWord2 = this.binding.z;
            C1346t.e(textSpWord2, "textSpWord");
            d1.j(textSpWord2, parkOperationCalendar.gn());
        }
    }

    public final N getParkType() {
        return this.parkType;
    }

    public final void setParkType(N value) {
        C1346t.f(value, "value");
        if (this.parkType == value) {
            return;
        }
        this.parkType = value;
        a(value, this.parkCalendars);
    }
}
