package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import H8.p0;
import K8.C0976g;
import Ka.l;
import Ka.q;
import L7.N;
import Pa.e;
import Pa.f;
import X8.ShowDialogEvent;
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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.C4269i;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.r;
import p128j9.g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4959h0;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.E3;
import p311xa.A0;
import p311xa.C5737p;
import p337za.G;

/* JADX INFO: compiled from: ParkInformationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity;", "LH8/p0;", "Lj9/g;", "<init>", "()V", "Ljava/util/Date;", "targetDate", "Lza/G;", "P4", "(Ljava/util/Date;)V", "O4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/h0;", "E", "Lt7/h0;", "binding", "Lv8/d;", "F", "Lv8/d;", "Q4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "S4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;)V", "sharedStore", "Lw8/E3;", "H", "Lw8/E3;", "R4", "()Lw8/E3;", "setSharedActionCreator", "(Lw8/E3;)V", "sharedActionCreator", "", "I", "Ljava/lang/Object;", "selectedDayTag", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParkInformationActivity extends p0 implements g {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4959h0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ParkInfoScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public E3 sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private Object selectedDayTag;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ParkInformationActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements TabLayout.d {
        public b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            d.c(ParkInformationActivity.this.Q4(), new ActionCreate[]{ParkInformationActivity.this.R4().m(N.values()[tab.g()])}, null, null, 6, null);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    private final void O4() {
        AbstractC4959h0 abstractC4959h0;
        Object next;
        Date dateE = S4().O().e();
        if (dateE == null) {
            dateE = new Date();
        }
        N nE = S4().N().e();
        if (nE == null) {
            nE = N.TDL;
        }
        List<ParkOperationCalendar> listE = S4().L().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        Iterator<T> it = listE.iterator();
        do {
            abstractC4959h0 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ParkOperationCalendar) next).K6() != nE);
        ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) next;
        boolean z10 = true;
        boolean z11 = parkOperationCalendar == null;
        boolean z12 = parkOperationCalendar != null && parkOperationCalendar.Gn();
        boolean z13 = parkOperationCalendar != null && parkOperationCalendar.Nn();
        boolean zL = C5737p.l(dateE, r.b());
        if (!z12 && !z11 && (!z13 || zL)) {
            AbstractC4959h0 abstractC4959h1 = this.binding;
            if (abstractC4959h1 == null) {
                C4448t.w("binding");
                abstractC4959h1 = null;
            }
            TicketSalesView ticketSalesView = abstractC4959h1.f53447C;
            C4448t.e(ticketSalesView, "ticketSalesView");
            ticketSalesView.setVisibility(zL && S4().M().e() != null ? 0 : 8);
            AbstractC4959h0 abstractC4959h2 = this.binding;
            if (abstractC4959h2 == null) {
                C4448t.w("binding");
                abstractC4959h2 = null;
            }
            OperatingHoursView operatingHoursView = abstractC4959h2.f53445A;
            C4448t.e(operatingHoursView, "operatingHoursView");
            operatingHoursView.setVisibility(0);
            AbstractC4959h0 abstractC4959h3 = this.binding;
            if (abstractC4959h3 == null) {
                C4448t.w("binding");
            } else {
                abstractC4959h0 = abstractC4959h3;
            }
            FacilitySuspensionsView facilitySuspensionsView = abstractC4959h0.f53451y;
            C4448t.e(facilitySuspensionsView, "facilitySuspensionsView");
            facilitySuspensionsView.setVisibility(S4().J().e() != null ? 0 : 8);
            return;
        }
        AbstractC4959h0 abstractC4959h4 = this.binding;
        if (abstractC4959h4 == null) {
            C4448t.w("binding");
            abstractC4959h4 = null;
        }
        OperatingHoursView operatingHoursView2 = abstractC4959h4.f53445A;
        C4448t.e(operatingHoursView2, "operatingHoursView");
        if (!z12 && !z13) {
            z10 = false;
        }
        operatingHoursView2.setVisibility(z10 ? 0 : 8);
        AbstractC4959h0 abstractC4959h5 = this.binding;
        if (abstractC4959h5 == null) {
            C4448t.w("binding");
            abstractC4959h5 = null;
        }
        TicketSalesView ticketSalesView2 = abstractC4959h5.f53447C;
        C4448t.e(ticketSalesView2, "ticketSalesView");
        ticketSalesView2.setVisibility(8);
        AbstractC4959h0 abstractC4959h6 = this.binding;
        if (abstractC4959h6 == null) {
            C4448t.w("binding");
            abstractC4959h6 = null;
        }
        FacilitySuspensionsView facilitySuspensionsView2 = abstractC4959h6.f53451y;
        C4448t.e(facilitySuspensionsView2, "facilitySuspensionsView");
        facilitySuspensionsView2.setVisibility(8);
        if (z13) {
            AbstractC4959h0 abstractC4959h7 = this.binding;
            if (abstractC4959h7 == null) {
                C4448t.w("binding");
            } else {
                abstractC4959h0 = abstractC4959h7;
            }
            FacilitySuspensionsView facilitySuspensionsView3 = abstractC4959h0.f53451y;
            C4448t.e(facilitySuspensionsView3, "facilitySuspensionsView");
            facilitySuspensionsView3.setVisibility(0);
        }
    }

    private final void P4(Date targetDate) {
        String strM = C5737p.m(targetDate, this);
        AbstractC4959h0 abstractC4959h0 = this.binding;
        AbstractC4959h0 abstractC4959h1 = null;
        if (abstractC4959h0 == null) {
            C4448t.w("binding");
            abstractC4959h0 = null;
        }
        C0976g c0976g = (C0976g) abstractC4959h0.f53449w.findViewWithTag(strM);
        if (c0976g != null) {
            c0976g.d();
        }
        AbstractC4959h0 abstractC4959h2 = this.binding;
        if (abstractC4959h2 == null) {
            C4448t.w("binding");
        } else {
            abstractC4959h1 = abstractC4959h2;
        }
        C0976g c0976g2 = (C0976g) abstractC4959h1.f53449w.findViewWithTag(this.selectedDayTag);
        if (c0976g2 != null) {
            c0976g2.d();
        }
        this.selectedDayTag = strM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(ParkInformationActivity parkInformationActivity, List parkCalendars) {
        C4448t.f(parkCalendars, "parkCalendars");
        N nE = parkInformationActivity.S4().N().e();
        if (nE != null) {
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            abstractC4959h0.f53445A.a(nE, parkCalendars);
        }
        parkInformationActivity.O4();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(ParkInformationActivity parkInformationActivity, ParkConditionResponseV3 parkCondition) {
        C4448t.f(parkCondition, "parkCondition");
        N nE = parkInformationActivity.S4().N().e();
        if (nE != null) {
            List<? extends TicketSaleCondition> listC1 = C4423q.c1(parkCondition.Hn());
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            abstractC4959h0.f53447C.a(nE, listC1);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(ParkInformationActivity parkInformationActivity, FacilitySuspensionResponse facilitySuspensionResponse) {
        N nE = parkInformationActivity.S4().N().e();
        if (nE != null) {
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            abstractC4959h0.f53451y.o(nE, facilitySuspensionResponse);
        }
        parkInformationActivity.q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(ParkInformationActivity parkInformationActivity, List holidayDateList) {
        C4448t.f(holidayDateList, "holidayDateList");
        Iterator it = holidayDateList.iterator();
        while (it.hasNext()) {
            String strM = C5737p.m((Date) it.next(), parkInformationActivity);
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            C0976g c0976g = (C0976g) abstractC4959h0.f53449w.findViewWithTag(strM);
            if (c0976g != null) {
                c0976g.setHoliday(true);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(ParkInformationActivity parkInformationActivity, Object obj) throws ParseException {
        if (obj != null) {
            parkInformationActivity.v4(parkInformationActivity);
            String string = parkInformationActivity.getString(R$string.label_date_separated_by_hyphen);
            C4448t.e(string, "getString(...)");
            d.c(parkInformationActivity.Q4(), new ActionCreate[]{parkInformationActivity.R4().n(O.b((String) obj, string))}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(final ParkInformationActivity parkInformationActivity, final A8.b actionsError) {
        C4448t.f(actionsError, "actionsError");
        parkInformationActivity.q();
        Date dateE = parkInformationActivity.S4().O().e();
        if (dateE == null) {
            dateE = new Date();
        }
        Date dateJ = C5737p.j(dateE);
        parkInformationActivity.P4(dateJ);
        d.c(parkInformationActivity.Q4(), new ActionCreate[]{parkInformationActivity.R4().f(dateJ)}, null, null, 6, null);
        Ka.a aVar = new Ka.a() { // from class: N9.C
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.Z4(this.f9311a, actionsError);
            }
        };
        Throwable error = actionsError.getError();
        Ka.a aVar2 = new Ka.a() { // from class: N9.D
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.a5();
            }
        };
        jp.tokyodisneyresort.portalapp.utils.N n10 = jp.tokyodisneyresort.portalapp.utils.N.DIALOG;
        String string = parkInformationActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(parkInformationActivity, error, aVar2, aVar, n10, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(ParkInformationActivity parkInformationActivity, A8.b bVar) {
        d dVarQ4 = parkInformationActivity.Q4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarQ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(ParkInformationActivity parkInformationActivity) {
        d.c(parkInformationActivity.Q4(), new ActionCreate[]{parkInformationActivity.R4().j(), parkInformationActivity.R4().g(), parkInformationActivity.R4().n(new Date()), parkInformationActivity.R4().i()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(final CalendarListView calendarListView, final ParkInformationActivity parkInformationActivity, int i10, int i11, final int i12) {
        e eVarK = f.k(0, 6);
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            calendar.set(2, iA + i11);
            calendar.set(1, i10);
            arrayList.add(calendar.getTime());
        }
        final List listC1 = C4423q.c1(arrayList);
        final C4269i c4269iB = C4269i.INSTANCE.b(new l() { // from class: N9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.d5(i12, listC1, calendarListView, (C4269i.a) obj);
            }
        });
        c4269iB.d0(new l() { // from class: N9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.e5(listC1, c4269iB, parkInformationActivity, ((Integer) obj).intValue());
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(c4269iB, "DateSelectBottomSheetDialogFragment"));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(int i10, List list, CalendarListView calendarListView, C4269i.a build) {
        C4448t.f(build, "$this$build");
        build.b(Integer.valueOf(i10));
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Date date = (Date) it.next();
            C4448t.c(date);
            String string = calendarListView.getContext().getString(R$string.label_date_select_menu_month_format);
            C4448t.e(string, "getString(...)");
            arrayList.add(O.a(date, string));
        }
        build.c(arrayList);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(List list, C4269i c4269i, ParkInformationActivity parkInformationActivity, int i10) {
        Date date = (Date) C4423q.o0(list, i10);
        if (date != null) {
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            abstractC4959h0.f53449w.m(date);
        }
        c4269i.w();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(ParkInformationActivity parkInformationActivity, List useDateList) {
        C4448t.f(useDateList, "useDateList");
        Iterator it = useDateList.iterator();
        while (it.hasNext()) {
            String strM = C5737p.m((Date) it.next(), parkInformationActivity);
            AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
            if (abstractC4959h0 == null) {
                C4448t.w("binding");
                abstractC4959h0 = null;
            }
            C0976g c0976g = (C0976g) abstractC4959h0.f53449w.findViewWithTag(strM);
            if (c0976g != null) {
                c0976g.setUsedDay(true);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(ParkInformationActivity parkInformationActivity, Date selectedDate) {
        C4448t.f(selectedDate, "selectedDate");
        Date dateJ = C5737p.j(selectedDate);
        parkInformationActivity.P4(dateJ);
        d.c(parkInformationActivity.Q4(), new ActionCreate[]{parkInformationActivity.R4().l(), parkInformationActivity.R4().k(), parkInformationActivity.R4().h(dateJ), parkInformationActivity.R4().f(dateJ)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(ParkInformationActivity parkInformationActivity, N parkType) {
        C4448t.f(parkType, "parkType");
        AbstractC4959h0 abstractC4959h0 = parkInformationActivity.binding;
        AbstractC4959h0 abstractC4959h1 = null;
        if (abstractC4959h0 == null) {
            C4448t.w("binding");
            abstractC4959h0 = null;
        }
        abstractC4959h0.f53447C.setParkType(parkType);
        AbstractC4959h0 abstractC4959h2 = parkInformationActivity.binding;
        if (abstractC4959h2 == null) {
            C4448t.w("binding");
            abstractC4959h2 = null;
        }
        abstractC4959h2.f53445A.setParkType(parkType);
        AbstractC4959h0 abstractC4959h3 = parkInformationActivity.binding;
        if (abstractC4959h3 == null) {
            C4448t.w("binding");
            abstractC4959h3 = null;
        }
        abstractC4959h3.f53451y.m(parkType);
        AbstractC4959h0 abstractC4959h4 = parkInformationActivity.binding;
        if (abstractC4959h4 == null) {
            C4448t.w("binding");
        } else {
            abstractC4959h1 = abstractC4959h4;
        }
        TabLayout.g gVarX = abstractC4959h1.f53446B.x(parkType.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        parkInformationActivity.O4();
        return G.f62060a;
    }

    public final d Q4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final E3 R4() {
        E3 e10 = this.sharedActionCreator;
        if (e10 != null) {
            return e10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final ParkInfoScreenStore S4() {
        ParkInfoScreenStore parkInfoScreenStore = this.sharedStore;
        if (parkInfoScreenStore != null) {
            return parkInfoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4959h0 abstractC4959h0 = this.binding;
        if (abstractC4959h0 == null) {
            C4448t.w("binding");
            abstractC4959h0 = null;
        }
        return abstractC4959h0.f53450x;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC4959h0) androidx.databinding.f.g(this, R$layout.activity_park_information);
        v4(this);
        AbstractC4959h0 abstractC4959h0 = this.binding;
        if (abstractC4959h0 == null) {
            C4448t.w("binding");
            abstractC4959h0 = null;
        }
        OlcToolbar toolbar = abstractC4959h0.f53448D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        AbstractC4959h0 abstractC4959h1 = this.binding;
        if (abstractC4959h1 == null) {
            C4448t.w("binding");
            abstractC4959h1 = null;
        }
        abstractC4959h1.f53449w.setOnClickDayListener(new l() { // from class: N9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.X4(this.f9338a, obj);
            }
        });
        N parkType = X2().getStore().b().getParkType();
        if (parkType == null) {
            parkType = N.TDL;
        } else {
            if (parkType == N.TDR) {
                parkType = null;
            }
            if (parkType == null) {
                parkType = N.TDL;
            }
        }
        d.c(Q4(), new ActionCreate[]{R4().m(parkType)}, null, null, 6, null);
        AbstractC4959h0 abstractC4959h2 = this.binding;
        if (abstractC4959h2 == null) {
            C4448t.w("binding");
            abstractC4959h2 = null;
        }
        LocationTabLayoutView parkSelectView = abstractC4959h2.f53446B;
        C4448t.e(parkSelectView, "parkSelectView");
        parkSelectView.d(new b());
        A0.z(S4().P(), this, new l() { // from class: N9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.f5(this.f9315a, (List) obj);
            }
        });
        A0.z(S4().O(), this, new l() { // from class: N9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.g5(this.f9316a, (Date) obj);
            }
        });
        A0.z(S4().N(), this, new l() { // from class: N9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.h5(this.f9317a, (L7.N) obj);
            }
        });
        A0.z(S4().L(), this, new l() { // from class: N9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.T4(this.f9318a, (List) obj);
            }
        });
        A0.z(S4().M(), this, new l() { // from class: N9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.U4(this.f9319a, (ParkConditionResponseV3) obj);
            }
        });
        A0.z(S4().J(), this, new l() { // from class: N9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.V4(this.f9320a, (FacilitySuspensionResponse) obj);
            }
        });
        A0.z(S4().K(), this, new l() { // from class: N9.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.W4(this.f9321a, (List) obj);
            }
        });
        A0.z(S4().a(), this, new l() { // from class: N9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ParkInformationActivity.Y4(this.f9322a, (A8.b) obj);
            }
        });
        AbstractC4959h0 abstractC4959h3 = this.binding;
        if (abstractC4959h3 == null) {
            C4448t.w("binding");
            abstractC4959h3 = null;
        }
        final CalendarListView calendarListView = abstractC4959h3.f53449w;
        calendarListView.setOnFirstMonthInstantiatedListener(new Ka.a() { // from class: N9.z
            @Override // Ka.a
            public final Object invoke() {
                return ParkInformationActivity.b5(this.f9339a);
            }
        });
        calendarListView.setOnClickCalendarHeaderListener(new q() { // from class: N9.E
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ParkInformationActivity.c5(calendarListView, this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        U.x1(W2(), "ParkInformation", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.PARK_TIME);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
