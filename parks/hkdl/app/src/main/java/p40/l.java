package p40;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.recommender.core.fragments.DatePickerFragment;
import com.disney.wdpro.recommender.core.fragments.ParkSelectorFragment;
import com.disney.wdpro.recommender.core.fragments.TimeSliderFragment;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.util.ProfileUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import i50.DateParkEntitlement;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00032\u00020\u0003:\u0001kB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J%\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b5\u00104J!\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u00020-H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\fR\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001c\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001f0]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010_R\u0016\u0010`\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010bR\u0016\u0010c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0016\u0010i\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010d¨\u0006l"}, d2 = {"Lp40/l;", "Li40/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "Lu50/b;", "<init>", "()V", "", "M2", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "O2", "(Ljava/util/Date;)V", "selectParkDate", "", "dateChanged", "C2", "(Ljava/util/Date;Z)V", "", "selectedParkId", "selectedDate", "hasDateSwitched", "H2", "(Ljava/lang/String;Ljava/util/Date;Z)V", "", "Lx70/e;", "calendarList", "I2", "(Ljava/util/List;)Z", "K2", "targetedSelectionDate", "Li50/d;", "availableDateParkEntitlements", "J2", "(Ljava/util/Date;Ljava/util/List;)V", "E2", "(Ljava/util/Date;Ljava/util/List;)Ljava/lang/String;", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "b0", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/c;", "binding$delegate", "Ly40/d;", "F2", "()Lb50/c;", "binding", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "datePickerFragment", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "parkSelectorFragment", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "timeSliderFragment", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "G2", "()Ly40/a;", "setDateTimeUtils", "(Ly40/a;)V", "", "entitlementList", "Ljava/util/List;", "selectedParkDate", "Ljava/util/Date;", "Ljava/lang/String;", "calendarDateSet", "Z", "Lm40/c;", "currentEntryPoint", "Lm40/c;", "_getPreselectionDate", "_hasDateChanged", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateParkSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,584:1\n295#2,2:585\n295#2,2:587\n295#2,2:589\n295#2,2:591\n295#2:593\n296#2:595\n1869#2,2:596\n774#2:598\n865#2,2:599\n1056#2:601\n1878#2,3:602\n1761#2,3:605\n1#3:594\n*S KotlinDebug\n*F\n+ 1 DateParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment\n*L\n153#1:585,2\n156#1:587,2\n159#1:589,2\n286#1:591,2\n332#1:593\n332#1:595\n372#1:596,2\n553#1:598\n553#1:599,2\n407#1:601\n421#1:602,3\n482#1:605,3\n*E\n"})
public final class l extends i40.b implements ErrorBannerFragment.d, u50.b {
    private boolean _hasDateChanged;
    private boolean calendarDateSet;
    private m40.c currentEntryPoint;
    private DatePickerFragment datePickerFragment;

    @Inject
    public s9.a dateTimeUtils;
    private ParkSelectorFragment parkSelectorFragment;
    private Date selectedParkDate;
    private String selectedParkId;

    @Inject
    public com.disney.wdpro.commons.x time;
    private TimeSliderFragment timeSliderFragment;
    private z40.a viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(l.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private List<DateParkEntitlement> entitlementList = new ArrayList();
    private final List<x70.e> calendarList = new ArrayList();
    private boolean _getPreselectionDate = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.c> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.c.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.c invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.c.a(view);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DateParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n408#2:329\n409#2:331\n1#3:330\n*E\n"})
    public static final class d<T> implements Comparator {
        final /* synthetic */ SimpleDateFormat $formatter$inlined;
        final /* synthetic */ l this$0;

        public d(SimpleDateFormat simpleDateFormat, l lVar) {
            this.$formatter$inlined = simpleDateFormat;
            this.this$0 = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Date dateA;
            Date dateF;
            Date dateF2;
            String startDate = ((DateParkEntitlement) t).getStartDate();
            Date dateA2 = null;
            if (startDate == null || (dateF2 = s9.b.f(this.$formatter$inlined, startDate, null, 2, null)) == null) {
                dateA = null;
            } else {
                TimeZone timeZoneT = this.this$0.getTime().t();
                Intrinsics.checkNotNullExpressionValue(timeZoneT, "getTimeZone(...)");
                dateA = s9.b.a(dateF2, timeZoneT);
            }
            String startDate2 = ((DateParkEntitlement) t2).getStartDate();
            if (startDate2 != null && (dateF = s9.b.f(this.$formatter$inlined, startDate2, null, 2, null)) != null) {
                TimeZone timeZoneT2 = this.this$0.getTime().t();
                Intrinsics.checkNotNullExpressionValue(timeZoneT2, "getTimeZone(...)");
                dateA2 = s9.b.a(dateF, timeZoneT2);
            }
            return ComparisonsKt.compareValues(dateA, dateA2);
        }
    }

    private final void C2(Date selectParkDate, boolean dateChanged) {
        String strE2 = E2(selectParkDate, this.entitlementList);
        this.selectedParkId = strE2;
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null) {
            parkSelectorFragment.E2(selectParkDate, strE2);
        }
        this._hasDateChanged = dateChanged;
        H2(this.selectedParkId, selectParkDate, dateChanged);
    }

    static /* synthetic */ void D2(l lVar, Date date, boolean z, int i, Object obj) {
        if ((i & 1) != 0 && (date = lVar.selectedParkDate) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
            date = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        lVar.C2(date, z);
    }

    private final String E2(Date targetedSelectionDate, List<DateParkEntitlement> availableDateParkEntitlements) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = availableDateParkEntitlements.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DateParkEntitlement dateParkEntitlement = (DateParkEntitlement) next;
            String startDate = dateParkEntitlement.getStartDate();
            Date dateA = startDate != null ? k50.a.a(G2(), startDate, null, 2, null) : null;
            String endDate = dateParkEntitlement.getEndDate();
            Date dateA2 = endDate != null ? k50.a.a(G2(), endDate, null, 2, null) : null;
            if (dateParkEntitlement.getEntitlementType() == i50.f.TICKET) {
                if (targetedSelectionDate != null && dateA != null && dateA2 != null && targetedSelectionDate.compareTo(dateA) >= 0 && targetedSelectionDate.compareTo(dateA2) <= 0) {
                    arrayList.add(next);
                }
            } else if (targetedSelectionDate != null && dateA != null) {
                if (s9.b.c(G2().e(dateA), G2().e(targetedSelectionDate)) == 0) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.size() == 1) {
            return ((DateParkEntitlement) CollectionsKt.first(arrayList)).getParkId();
        }
        return null;
    }

    private final b50.c F2() {
        return (b50.c) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final void H2(String selectedParkId, Date selectedDate, boolean hasDateSwitched) {
        View view;
        if (selectedParkId != null && !StringsKt.isBlank(selectedParkId)) {
            if (selectedDate == null) {
                getTime().h().getTime();
            }
            v2();
            throw null;
        }
        TimeSliderFragment timeSliderFragment = this.timeSliderFragment;
        if (timeSliderFragment == null || (view = timeSliderFragment.getView()) == null) {
            return;
        }
        view.setVisibility(8);
    }

    private final boolean I2(List<? extends x70.e> calendarList) {
        for (x70.e eVar : calendarList) {
            Calendar calendarB = eVar.b();
            Calendar calendarA = eVar.a();
            s9.a aVarG2 = G2();
            Date date = this.selectedParkDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
                date = null;
            }
            Date dateE = aVarG2.e(date);
            s9.a aVarG3 = G2();
            Date time = calendarB.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            boolean zBefore = dateE.before(aVarG3.e(time));
            s9.a aVarG4 = G2();
            Date time2 = calendarA.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
            boolean zAfter = dateE.after(aVarG4.e(time2));
            if (!zBefore && !zAfter) {
                return true;
            }
        }
        return false;
    }

    private final void J2(Date targetedSelectionDate, List<DateParkEntitlement> availableDateParkEntitlements) {
        String strE2;
        androidx.lifecycle.r0<String> r0VarB1;
        androidx.lifecycle.r0<String> r0VarB2;
        z40.a aVar = this.viewModel;
        String str = (aVar == null || (r0VarB2 = aVar.B1()) == null) ? null : (String) r0VarB2.getValue();
        if (str == null || StringsKt.isBlank(str)) {
            strE2 = E2(targetedSelectionDate, availableDateParkEntitlements);
        } else {
            z40.a aVar2 = this.viewModel;
            strE2 = (aVar2 == null || (r0VarB1 = aVar2.B1()) == null) ? null : (String) r0VarB1.getValue();
        }
        this.selectedParkId = strE2;
        DatePickerFragment datePickerFragment = this.datePickerFragment;
        if (datePickerFragment != null) {
            datePickerFragment.E2(this.calendarList, targetedSelectionDate);
        }
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null && !parkSelectorFragment.E2(targetedSelectionDate, this.selectedParkId)) {
            D2(this, targetedSelectionDate, false, 2, null);
        }
        if (!this.calendarDateSet) {
            this.calendarDateSet = true;
        }
        H2(this.selectedParkId, targetedSelectionDate, this._hasDateChanged);
        if (this.selectedParkId == null || !I2(this.calendarList)) {
            return;
        }
        F2().continueButton.setEnabled(true);
    }

    private final void K2() {
        androidx.lifecycle.r0<List<DateParkEntitlement>> r0VarT;
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarT = aVar.T()) == null) {
            return;
        }
        r0VarT.observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p40.k
            public final Object invoke(Object obj) {
                return l.L2(this.a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r19v0, types: [p40.l] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object, java.util.Date] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r6v1, types: [y40.a] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Calendar] */
    public static final Unit L2(l lVar, List list) {
        Date dateA;
        ?? r7;
        boolean z;
        ?? r8;
        ?? A;
        ?? A2;
        SimpleDateFormat simpleDateFormat;
        String str;
        int i;
        String str2;
        ?? A3;
        ?? r6;
        ?? r2;
        Calendar calendarH;
        Date dateA2;
        Date dateF;
        Date dateF2;
        androidx.lifecycle.r0<Long> r0VarY1;
        Long l;
        DateParkEntitlement dateParkEntitlement;
        Date dateA3;
        Date dateF3;
        String strE0;
        if (list != null) {
            ((l) lVar).entitlementList = TypeIntrinsics.asMutableList(list);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(ProfileUtils.BIRTH_DATE_FORMAT, lVar.getTime().l());
            z40.a aVar = ((l) lVar).viewModel;
            String str3 = "selectedParkDate";
            int i2 = 2;
            String str4 = null;
            if (aVar == null || (strE0 = aVar.E0()) == null) {
                dateA = ((l) lVar).selectedParkDate;
                if (dateA == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
                    dateA = null;
                }
            } else {
                ((l) lVar)._getPreselectionDate = false;
                dateA = k50.a.a(lVar.G2(), strE0, null, 2, null);
                if (dateA == null) {
                    dateA = ((l) lVar).selectedParkDate;
                    if (dateA == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
                        dateA = null;
                    }
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (((l) lVar)._getPreselectionDate) {
                dateA = null;
            }
            objectRef.element = dateA;
            String str5 = "getTimeZone(...)";
            if (dateA == null && (dateParkEntitlement = (DateParkEntitlement) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(list, new d(simpleDateFormat2, lVar)))) != null) {
                String startDate = dateParkEntitlement.getStartDate();
                if (startDate == null || (dateF3 = s9.b.f(simpleDateFormat2, startDate, null, 2, null)) == null) {
                    dateA3 = null;
                } else {
                    TimeZone timeZoneT = lVar.getTime().t();
                    Intrinsics.checkNotNullExpressionValue(timeZoneT, "getTimeZone(...)");
                    dateA3 = s9.b.a(dateF3, timeZoneT);
                }
                objectRef.element = dateA3;
            }
            z40.a aVar2 = ((l) lVar).viewModel;
            if (aVar2 != null && (r0VarY1 = aVar2.y1()) != null && (l = (Long) r0VarY1.getValue()) != null) {
                Date dateI = lVar.getTime().i(l.longValue());
                Intrinsics.checkNotNullExpressionValue(dateI, "getDate(...)");
                ((l) lVar).selectedParkDate = dateI;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            ?? r12 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DateParkEntitlement dateParkEntitlement2 = (DateParkEntitlement) obj;
                String startDate2 = dateParkEntitlement2.getStartDate();
                if (startDate2 == null || (dateF2 = s9.b.f(simpleDateFormat2, startDate2, str4, i2, str4)) == null) {
                    A = str4;
                } else {
                    TimeZone timeZoneT2 = lVar.getTime().t();
                    Intrinsics.checkNotNullExpressionValue(timeZoneT2, str5);
                    A = s9.b.a(dateF2, timeZoneT2);
                }
                String endDate = dateParkEntitlement2.getEndDate();
                if (endDate == null || (dateF = s9.b.f(simpleDateFormat2, endDate, str4, i2, str4)) == null) {
                    A2 = str4;
                } else {
                    TimeZone timeZoneT3 = lVar.getTime().t();
                    Intrinsics.checkNotNullExpressionValue(timeZoneT3, str5);
                    A2 = s9.b.a(dateF, timeZoneT3);
                }
                ?? H = lVar.getTime().h();
                ?? H2 = lVar.getTime().h();
                r12 = r12;
                if (A != 0) {
                    if (i3 == 0) {
                        r12 = A;
                    }
                    H.setTime(A);
                    simpleDateFormat = simpleDateFormat2;
                    if (dateParkEntitlement2.getEntitlementType() == i50.f.PARK_PASS) {
                        arrayList.add(A);
                    } else {
                        if (dateParkEntitlement2.getEntitlementType() == i50.f.TICKET) {
                            String parkId = dateParkEntitlement2.getParkId();
                            boolean z2 = parkId == null || parkId.length() == 0;
                            boolean z3 = list.size() == 1 && Intrinsics.areEqual(dateParkEntitlement2.getStartDate(), dateParkEntitlement2.getEndDate());
                            if (!z2 || z3) {
                                String startDate3 = dateParkEntitlement2.getStartDate();
                                if (startDate3 != null) {
                                    str2 = null;
                                    i = 2;
                                    A3 = k50.a.a(lVar.G2(), startDate3, null, 2, null);
                                } else {
                                    str2 = null;
                                    i = 2;
                                    A3 = 0;
                                }
                                String endDate2 = dateParkEntitlement2.getEndDate();
                                str = str5;
                                if (endDate2 != null) {
                                    dateA2 = k50.a.a(lVar.G2(), endDate2, str2, i, str2);
                                } else {
                                    r6 = str2;
                                }
                                if (r6 != 0 && A3 != 0 && (!A3.after(r6))) {
                                    if (A3 != 0) {
                                        arrayList.add(A3);
                                    }
                                    if (A3 != 0) {
                                        calendarH = s9.b.h(A3);
                                    } else {
                                        r2 = str2;
                                    }
                                    if (r2 != 0) {
                                        r2 = calendarH;
                                        r2.add(5, 1);
                                    }
                                    if (r2 != 0) {
                                        r2.getTime();
                                    }
                                }
                            }
                        }
                        if (A2 == 0) {
                            if (dateParkEntitlement2.getEntitlementType() == i50.f.PARK_PASS) {
                                H2.setTime(H.getTime());
                            } else {
                                H2.setTime(A2);
                            }
                        }
                        ((l) lVar).calendarList.add(new x70.e(H, H2));
                        str4 = str2;
                        i2 = i;
                        i3 = i4;
                        simpleDateFormat2 = simpleDateFormat;
                        str3 = str3;
                        str5 = str;
                        r12 = r12;
                    }
                } else {
                    simpleDateFormat = simpleDateFormat2;
                }
                str3 = str3;
                str = str5;
                str2 = null;
                i = 2;
                if (A2 == 0) {
                    if (dateParkEntitlement2.getEntitlementType() == i50.f.PARK_PASS) {
                        H2.setTime(H.getTime());
                    } else {
                        H2.setTime(A2);
                    }
                }
                ((l) lVar).calendarList.add(new x70.e(H, H2));
                str4 = str2;
                i2 = i;
                i3 = i4;
                simpleDateFormat2 = simpleDateFormat;
                str3 = str3;
                str5 = str;
                r12 = r12;
            }
            String str6 = str3;
            String str7 = str4;
            if (objectRef.element == null || !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Date date = (Date) it.next();
                    ?? G2 = lVar.G2();
                    Date date2 = ((l) lVar).selectedParkDate;
                    if (date2 == null) {
                        r7 = date2;
                        Intrinsics.throwUninitializedPropertyAccessException(str6);
                        r7 = str7;
                    }
                    r7 = date2;
                    if (G2.c(date, r7) == 0) {
                        z = true;
                        break;
                    }
                }
                if (r12 != 0 && !z && !arrayList.isEmpty()) {
                    ((l) lVar).selectedParkDate = (Date) CollectionsKt.first(arrayList);
                }
            } else {
                Object obj2 = objectRef.element;
                Intrinsics.checkNotNull(obj2);
                ((l) lVar).selectedParkDate = (Date) obj2;
            }
            Date date3 = ((l) lVar).selectedParkDate;
            if (date3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str6);
                r8 = str7;
            } else {
                r8 = date3;
            }
            lVar.J2(r8, list);
        } else {
            Date dateO = lVar.getTime().o();
            Date dateO2 = lVar.getTime().o();
            Calendar calendarH2 = lVar.getTime().h();
            Calendar calendarH3 = lVar.getTime().h();
            calendarH2.setTime(dateO);
            calendarH3.setTime(dateO2);
            ((l) lVar).calendarList.add(new x70.e(calendarH2, calendarH3));
        }
        return Unit.INSTANCE;
    }

    private final void M2() {
        K2();
        F2().continueButton.setOnClickListener(new View.OnClickListener() { // from class: p40.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.N2(this.a, view);
            }
        });
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(l lVar, View view) {
        AdjustableTimeSlider adjustableTimeSliderB2;
        TimeSliderFragment timeSliderFragment = lVar.timeSliderFragment;
        Pair<Long, Long> currentTimeSelectionsInMills = (timeSliderFragment == null || (adjustableTimeSliderB2 = timeSliderFragment.B2()) == null) ? null : adjustableTimeSliderB2.getCurrentTimeSelectionsInMills();
        String str = lVar.selectedParkId;
        if (str == null) {
            lVar.v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        z40.a aVar = lVar.viewModel;
        if (aVar != null) {
            Date date = lVar.selectedParkDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
                date = null;
            }
            aVar.K1(date, str, currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getFirst() : null, currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getSecond() : null);
        }
        z40.a aVar2 = lVar.viewModel;
        if (aVar2 != null) {
            aVar2.u1();
        }
        Date date2 = lVar.selectedParkDate;
        if (date2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
            date2 = null;
        }
        lVar.O2(date2);
        lVar.v2();
        throw null;
    }

    private final void O2(Date date) {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        s9.b.b(getTime(), date);
        if (this.calendarDateSet) {
            m40.c cVar = m40.c.Onboarding_DayOf_NotOnboarded;
            if (this.currentEntryPoint == null) {
                z40.a aVar = this.viewModel;
                this.currentEntryPoint = (aVar == null || (r0VarL1 = aVar.l1()) == null) ? null : (m40.c) r0VarL1.getValue();
            }
            m40.c cVar2 = this.currentEntryPoint;
            if (cVar2 == null || cVar2 == cVar) {
                return;
            }
            u1 prePlanningFragment = getPrePlanningFragment();
            int currentPage = prePlanningFragment != null ? prePlanningFragment.getCurrentPage() - 1 : 0;
            this._getPreselectionDate = false;
            getParentFragmentManager().G1(this);
            u1 prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 == null || !prePlanningFragment2.p3(this, currentPage, cVar)) {
                return;
            }
            this.currentEntryPoint = cVar;
        }
    }

    public final s9.a G2() {
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @Override // u50.b
    public void b0(Date date) {
        Date date2;
        Intrinsics.checkNotNullParameter(date, APIConstants.UrlParams.DATE);
        this.selectedParkId = null;
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            date2 = date;
            z40.a.L1(aVar, date2, "", null, null, 12, null);
        } else {
            date2 = date;
        }
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null) {
            ParkSelectorFragment.D2(parkSelectorFragment, date2, null, 2, null);
        }
        com.disney.wdpro.commons.x time = getTime();
        Date date3 = this.selectedParkDate;
        if (date3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
            date3 = null;
        }
        if (!time.y(date3, date2)) {
            this.selectedParkDate = date2;
            D2(this, null, true, 1, null);
        }
        O2(date2);
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(b40.h.date_park_selector_fragment, container, false);
        v2();
        throw null;
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("getPreselectionDate", this._getPreselectionDate);
        Date date = this.selectedParkDate;
        if (date == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedParkDate");
            date = null;
        }
        outState.putSerializable("selectedParkDate", date);
        super/*com.disney.wdpro.commons.f*/.onSaveInstanceState(outState);
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null) {
            this._getPreselectionDate = savedInstanceState.getBoolean("getPreselectionDate", true);
            Serializable serializable = savedInstanceState.getSerializable("selectedParkDate");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Date");
            this.selectedParkDate = (Date) serializable;
        }
        M2();
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
