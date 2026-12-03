package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import D8.LocationState;
import I8.q0;
import Ka.l;
import Ka.q;
import L8.C0366g;
import O7.N;
import Pa.e;
import Pa.f;
import U7.C1940p;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.C1178i;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.g;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1726e3;
import p079za.G;
import x7.h0;

/* JADX INFO: compiled from: ParkInformationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity;", "LI8/q0;", "Lk9/g;", "<init>", "()V", "Ljava/util/Date;", "targetDate", "Lza/G;", "R4", "(Ljava/util/Date;)V", "Q4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/h0;", "F", "Lx7/h0;", "binding", "Lw8/d;", "G", "Lw8/d;", "S4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "U4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;)V", "sharedStore", "Lx8/e3;", "I", "Lx8/e3;", "T4", "()Lx8/e3;", "setSharedActionCreator", "(Lx8/e3;)V", "sharedActionCreator", "", "J", "Ljava/lang/Object;", "selectedDayTag", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ParkInformationActivity extends q0 implements g {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private h0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public ParkInfoScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public C1726e3 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private Object selectedDayTag;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ParkInformationActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements TabLayout.d {
        public b() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            d.c(ParkInformationActivity.this.S4(), new ActionCreate[]{ParkInformationActivity.this.T4().m(N.values()[tab.g()])}, null, null, 6, null);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    private final void Q4() {
        h0 h0Var;
        Object next;
        Date date = (Date) U4().O().e();
        if (date == null) {
            date = new Date();
        }
        N n = (N) U4().N().e();
        if (n == null) {
            n = N.b;
        }
        List listK = (List) U4().L().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        Iterator it = listK.iterator();
        do {
            h0Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ParkOperationCalendar) next).K6() != n);
        ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) next;
        boolean z = true;
        boolean z2 = parkOperationCalendar == null;
        boolean z3 = parkOperationCalendar != null && parkOperationCalendar.an();
        boolean z4 = parkOperationCalendar != null && parkOperationCalendar.hn();
        boolean zL = C1940p.l(date, C1294p.b());
        if (!z3 && !z2 && (!z4 || zL)) {
            h0 h0Var2 = this.binding;
            if (h0Var2 == null) {
                C1346t.w("binding");
                h0Var2 = null;
            }
            TicketSalesView ticketSalesView = h0Var2.C;
            C1346t.e(ticketSalesView, "ticketSalesView");
            ticketSalesView.setVisibility(zL && U4().M().e() != null ? 0 : 8);
            h0 h0Var3 = this.binding;
            if (h0Var3 == null) {
                C1346t.w("binding");
                h0Var3 = null;
            }
            OperatingHoursView operatingHoursView = h0Var3.A;
            C1346t.e(operatingHoursView, "operatingHoursView");
            operatingHoursView.setVisibility(0);
            h0 h0Var4 = this.binding;
            if (h0Var4 == null) {
                C1346t.w("binding");
            } else {
                h0Var = h0Var4;
            }
            FacilitySuspensionsView facilitySuspensionsView = h0Var.y;
            C1346t.e(facilitySuspensionsView, "facilitySuspensionsView");
            facilitySuspensionsView.setVisibility(U4().J().e() != null ? 0 : 8);
            return;
        }
        h0 h0Var5 = this.binding;
        if (h0Var5 == null) {
            C1346t.w("binding");
            h0Var5 = null;
        }
        OperatingHoursView operatingHoursView2 = h0Var5.A;
        C1346t.e(operatingHoursView2, "operatingHoursView");
        if (!z3 && !z4) {
            z = false;
        }
        operatingHoursView2.setVisibility(z ? 0 : 8);
        h0 h0Var6 = this.binding;
        if (h0Var6 == null) {
            C1346t.w("binding");
            h0Var6 = null;
        }
        TicketSalesView ticketSalesView2 = h0Var6.C;
        C1346t.e(ticketSalesView2, "ticketSalesView");
        ticketSalesView2.setVisibility(8);
        h0 h0Var7 = this.binding;
        if (h0Var7 == null) {
            C1346t.w("binding");
            h0Var7 = null;
        }
        FacilitySuspensionsView facilitySuspensionsView2 = h0Var7.y;
        C1346t.e(facilitySuspensionsView2, "facilitySuspensionsView");
        facilitySuspensionsView2.setVisibility(8);
        if (z4) {
            h0 h0Var8 = this.binding;
            if (h0Var8 == null) {
                C1346t.w("binding");
            } else {
                h0Var = h0Var8;
            }
            FacilitySuspensionsView facilitySuspensionsView3 = h0Var.y;
            C1346t.e(facilitySuspensionsView3, "facilitySuspensionsView");
            facilitySuspensionsView3.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R4(Date targetDate) {
        String strM = C1940p.m(targetDate, this);
        h0 h0Var = this.binding;
        h0 h0Var2 = null;
        if (h0Var == null) {
            C1346t.w("binding");
            h0Var = null;
        }
        C0366g c0366g = (C0366g) h0Var.w.findViewWithTag(strM);
        if (c0366g != null) {
            c0366g.d();
        }
        h0 h0Var3 = this.binding;
        if (h0Var3 == null) {
            C1346t.w("binding");
        } else {
            h0Var2 = h0Var3;
        }
        C0366g c0366g2 = (C0366g) h0Var2.w.findViewWithTag(this.selectedDayTag);
        if (c0366g2 != null) {
            c0366g2.d();
        }
        this.selectedDayTag = strM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(ParkInformationActivity parkInformationActivity, List parkCalendars) {
        C1346t.f(parkCalendars, "parkCalendars");
        N n = (N) parkInformationActivity.U4().N().e();
        if (n != null) {
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            h0Var.A.a(n, parkCalendars);
        }
        parkInformationActivity.Q4();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(ParkInformationActivity parkInformationActivity, ParkConditionResponseV3 parkCondition) {
        C1346t.f(parkCondition, "parkCondition");
        N n = (N) parkInformationActivity.U4().N().e();
        if (n != null) {
            List<? extends TicketSaleCondition> listC1 = C1321q.c1(parkCondition.bn());
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            h0Var.C.a(n, listC1);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(ParkInformationActivity parkInformationActivity, FacilitySuspensionResponse facilitySuspensionResponse) {
        N n = (N) parkInformationActivity.U4().N().e();
        if (n != null) {
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            h0Var.y.o(n, facilitySuspensionResponse);
        }
        parkInformationActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Y4(ParkInformationActivity parkInformationActivity, List holidayDateList) {
        C1346t.f(holidayDateList, "holidayDateList");
        Iterator it = holidayDateList.iterator();
        while (it.hasNext()) {
            String strM = C1940p.m((Date) it.next(), parkInformationActivity);
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            C0366g c0366g = (C0366g) h0Var.w.findViewWithTag(strM);
            if (c0366g != null) {
                c0366g.setHoliday(true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Z4(ParkInformationActivity parkInformationActivity, Object obj) throws ParseException {
        if (obj != null) {
            parkInformationActivity.x4(parkInformationActivity);
            String string = parkInformationActivity.getString(R.string.label_date_separated_by_hyphen);
            C1346t.e(string, "getString(...)");
            d.c(parkInformationActivity.S4(), new ActionCreate[]{parkInformationActivity.T4().n(M.b((String) obj, string))}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G a5(final ParkInformationActivity parkInformationActivity, final B8.b actionsError) {
        C1346t.f(actionsError, "actionsError");
        parkInformationActivity.o();
        Date date = (Date) parkInformationActivity.U4().O().e();
        if (date == null) {
            date = new Date();
        }
        Date dateJ = C1940p.j(date);
        parkInformationActivity.R4(dateJ);
        d.c(parkInformationActivity.S4(), new ActionCreate[]{parkInformationActivity.T4().f(dateJ)}, null, null, 6, null);
        Ka.a aVar = new Ka.a() { // from class: O9.C
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.b5(this.a, actionsError);
            }
        };
        Throwable error = actionsError.getError();
        Ka.a aVar2 = new Ka.a() { // from class: O9.D
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.c5();
            }
        };
        L l = L.DIALOG;
        String string = parkInformationActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(parkInformationActivity, error, aVar2, aVar, l, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(ParkInformationActivity parkInformationActivity, B8.b bVar) {
        d dVarS4 = parkInformationActivity.S4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarS4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(ParkInformationActivity parkInformationActivity) {
        d.c(parkInformationActivity.S4(), new ActionCreate[]{parkInformationActivity.T4().j(), parkInformationActivity.T4().g(), parkInformationActivity.T4().n(new Date()), parkInformationActivity.T4().i()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(final CalendarListView calendarListView, final ParkInformationActivity parkInformationActivity, int i, int i2, final int i3) {
        e eVarK = f.k(0, 6);
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((p032kotlin.collections.K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            calendar.set(2, iA + i2);
            calendar.set(1, i);
            arrayList.add(calendar.getTime());
        }
        final List listC1 = C1321q.c1(arrayList);
        final C1178i c1178iB = C1178i.INSTANCE.b(new l() { // from class: O9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.f5(i3, listC1, calendarListView, (C1178i.a) obj);
            }
        });
        c1178iB.d0(new l() { // from class: O9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.g5(listC1, c1178iB, parkInformationActivity, ((Integer) obj).intValue());
            }
        });
        X8.a.a.b(new ShowDialogEvent(c1178iB, "DateSelectBottomSheetDialogFragment"));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(int i, List list, CalendarListView calendarListView, C1178i.a build) {
        C1346t.f(build, "$this$build");
        build.b(Integer.valueOf(i));
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Date date = (Date) it.next();
            C1346t.c(date);
            String string = calendarListView.getContext().getString(R.string.label_date_select_menu_month_format);
            C1346t.e(string, "getString(...)");
            arrayList.add(M.a(date, string));
        }
        build.c(arrayList);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(List list, C1178i c1178i, ParkInformationActivity parkInformationActivity, int i) {
        Date date = (Date) C1321q.o0(list, i);
        if (date != null) {
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            h0Var.w.m(date);
        }
        c1178i.w();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G h5(ParkInformationActivity parkInformationActivity, List useDateList) {
        C1346t.f(useDateList, "useDateList");
        Iterator it = useDateList.iterator();
        while (it.hasNext()) {
            String strM = C1940p.m((Date) it.next(), parkInformationActivity);
            h0 h0Var = parkInformationActivity.binding;
            if (h0Var == null) {
                C1346t.w("binding");
                h0Var = null;
            }
            C0366g c0366g = (C0366g) h0Var.w.findViewWithTag(strM);
            if (c0366g != null) {
                c0366g.setUsedDay(true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(ParkInformationActivity parkInformationActivity, Date selectedDate) {
        C1346t.f(selectedDate, "selectedDate");
        Date dateJ = C1940p.j(selectedDate);
        parkInformationActivity.R4(dateJ);
        d.c(parkInformationActivity.S4(), new ActionCreate[]{parkInformationActivity.T4().l(), parkInformationActivity.T4().k(), parkInformationActivity.T4().h(dateJ), parkInformationActivity.T4().f(dateJ)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(ParkInformationActivity parkInformationActivity, N parkType) {
        C1346t.f(parkType, "parkType");
        h0 h0Var = parkInformationActivity.binding;
        h0 h0Var2 = null;
        if (h0Var == null) {
            C1346t.w("binding");
            h0Var = null;
        }
        h0Var.C.setParkType(parkType);
        h0 h0Var3 = parkInformationActivity.binding;
        if (h0Var3 == null) {
            C1346t.w("binding");
            h0Var3 = null;
        }
        h0Var3.A.setParkType(parkType);
        h0 h0Var4 = parkInformationActivity.binding;
        if (h0Var4 == null) {
            C1346t.w("binding");
            h0Var4 = null;
        }
        h0Var4.y.m(parkType);
        h0 h0Var5 = parkInformationActivity.binding;
        if (h0Var5 == null) {
            C1346t.w("binding");
        } else {
            h0Var2 = h0Var5;
        }
        TabLayout.g gVarX = h0Var2.B.x(parkType.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        parkInformationActivity.Q4();
        return G.a;
    }

    public final d S4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1726e3 T4() {
        C1726e3 c1726e3 = this.sharedActionCreator;
        if (c1726e3 != null) {
            return c1726e3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final ParkInfoScreenStore U4() {
        ParkInfoScreenStore parkInfoScreenStore = this.sharedStore;
        if (parkInfoScreenStore != null) {
            return parkInfoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        h0 h0Var = this.binding;
        if (h0Var == null) {
            C1346t.w("binding");
            h0Var = null;
        }
        return h0Var.x;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_park_information);
        x4(this);
        h0 h0Var = this.binding;
        h0 h0Var2 = null;
        if (h0Var == null) {
            C1346t.w("binding");
            h0Var = null;
        }
        OlcToolbar toolbar = h0Var.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        h0 h0Var3 = this.binding;
        if (h0Var3 == null) {
            C1346t.w("binding");
            h0Var3 = null;
        }
        h0Var3.w.setOnClickDayListener(new l() { // from class: O9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.Z4(this.a, obj);
            }
        });
        N parkType = ((LocationState) Y2().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = N.b;
        } else {
            if (parkType == N.d) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = N.b;
            }
        }
        d.c(S4(), new ActionCreate[]{T4().m(parkType)}, null, null, 6, null);
        h0 h0Var4 = this.binding;
        if (h0Var4 == null) {
            C1346t.w("binding");
            h0Var4 = null;
        }
        LocationTabLayoutView parkSelectView = h0Var4.B;
        C1346t.e(parkSelectView, "parkSelectView");
        parkSelectView.d(new b());
        C1960z0.z(U4().P(), this, new l() { // from class: O9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.h5(this.a, (List) obj);
            }
        });
        C1960z0.z(U4().O(), this, new l() { // from class: O9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.i5(this.a, (Date) obj);
            }
        });
        C1960z0.z(U4().N(), this, new l() { // from class: O9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.j5(this.a, (O7.N) obj);
            }
        });
        C1960z0.z(U4().L(), this, new l() { // from class: O9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.V4(this.a, (List) obj);
            }
        });
        C1960z0.z(U4().M(), this, new l() { // from class: O9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.W4(this.a, (ParkConditionResponseV3) obj);
            }
        });
        C1960z0.z(U4().J(), this, new l() { // from class: O9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.X4(this.a, (FacilitySuspensionResponse) obj);
            }
        });
        C1960z0.z(U4().K(), this, new l() { // from class: O9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.Y4(this.a, (List) obj);
            }
        });
        C1960z0.z(U4().a(), this, new l() { // from class: O9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.a5(this.a, (B8.b) obj);
            }
        });
        h0 h0Var5 = this.binding;
        if (h0Var5 == null) {
            C1346t.w("binding");
        } else {
            h0Var2 = h0Var5;
        }
        final CalendarListView calendarListView = h0Var2.w;
        calendarListView.setOnFirstMonthInstantiatedListener(new Ka.a() { // from class: O9.z
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.d5(this.a);
            }
        });
        calendarListView.setOnClickCalendarHeaderListener(new q() { // from class: O9.E
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ParkInformationActivity.e5(calendarListView, this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        X2().w1("ParkInformation");
        w7.d.a.k(this, w7.b.g);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
