package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import L7.N;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4979j2;
import p311xa.G0;
import p311xa.f1;

/* JADX INFO: compiled from: OperatingHoursView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/OperatingHoursView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LL7/N;", "parkType", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "parkCalendars", "Lza/G;", "a", "(LL7/N;Ljava/util/List;)V", "Ljava/util/List;", "Lt7/j2;", "b", "Lt7/j2;", "binding", "value", "c", "LL7/N;", "getParkType", "()LL7/N;", "setParkType", "(LL7/N;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperatingHoursView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<? extends ParkOperationCalendar> parkCalendars;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4979j2 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private N parkType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperatingHoursView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.parkCalendars = C4423q.k();
        ViewDataBinding viewDataBindingE = f.e(LayoutInflater.from(context), R$layout.custom_operating_hours, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (AbstractC4979j2) viewDataBindingE;
        this.parkType = N.TDL;
        setOrientation(1);
    }

    public final void a(N parkType, List<? extends ParkOperationCalendar> parkCalendars) {
        String string;
        Object next;
        C4448t.f(parkType, "parkType");
        C4448t.f(parkCalendars, "parkCalendars");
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
            if (!parkOperationCalendar.Gn() && !parkOperationCalendar.Nn()) {
                TextView textParkOperation = this.binding.f53533x;
                C4448t.e(textParkOperation, "textParkOperation");
                textParkOperation.setVisibility(8);
                TextView textOperatingHours = this.binding.f53532w;
                C4448t.e(textOperatingHours, "textOperatingHours");
                Context context = getContext();
                C4448t.e(context, "getContext(...)");
                f1.j(textOperatingHours, G0.g(parkOperationCalendar, context));
                TextView textSpWord = this.binding.f53534y;
                C4448t.e(textSpWord, "textSpWord");
                f1.j(textSpWord, parkOperationCalendar.Mn());
                return;
            }
            if (parkOperationCalendar.Nn()) {
                string = getContext().getString(R$string.label_park_undecided_message);
            } else if (parkOperationCalendar.Gn()) {
                string = getContext().getString(R$string.label_park_closed_day_message);
            }
            TextView textParkOperation2 = this.binding.f53533x;
            C4448t.e(textParkOperation2, "textParkOperation");
            f1.j(textParkOperation2, string);
            TextView textOperatingHours2 = this.binding.f53532w;
            C4448t.e(textOperatingHours2, "textOperatingHours");
            textOperatingHours2.setVisibility(8);
            TextView textSpWord2 = this.binding.f53534y;
            C4448t.e(textSpWord2, "textSpWord");
            textSpWord2.setVisibility(parkOperationCalendar.Nn() ? 0 : 8);
        }
    }

    public final N getParkType() {
        return this.parkType;
    }

    public final void setParkType(N value) {
        C4448t.f(value, "value");
        if (this.parkType == value) {
            return;
        }
        this.parkType = value;
        a(value, this.parkCalendars);
    }
}
