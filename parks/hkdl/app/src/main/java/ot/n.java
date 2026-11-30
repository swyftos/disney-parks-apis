package ot;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import cu.ParkHoursSchedule;
import iu.i2;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lot/n;", "Lcp/b;", "Liu/i2;", "<init>", "()V", "Lcu/g;", "schedule", "", "w2", "(Lcu/g;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "u2", "(Landroidx/lifecycle/u1$c;)Liu/i2;", "scheduleType", "Ljava/lang/String;", "Landroid/widget/TextView;", "contentTextView", "Landroid/widget/TextView;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkHoursScheduleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkHoursScheduleFragment.kt\ncom/disney/wdpro/facilityui/fragments/parkhours/ParkHoursScheduleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class n extends cp.b<i2> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TextView contentTextView;
    private String scheduleType;

    /* JADX INFO: renamed from: ot.n$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lot/n$a;", "", "<init>", "()V", "", "scheduleType", "Lot/n;", "a", "(Ljava/lang/String;)Lot/n;", "SCHEDULE_TYPE", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n a(String scheduleType) {
            Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
            n nVar = new n();
            Bundle bundle = new Bundle();
            bundle.putString("schedule_type", scheduleType);
            nVar.setArguments(bundle);
            return nVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lot/n$b;", "", "", "title", "", "o0", "(Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void o0(String title);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v2(n nVar, ParkHoursSchedule parkHoursSchedule) {
        if (parkHoursSchedule != null) {
            nVar.w2(parkHoursSchedule);
        }
        return Unit.INSTANCE;
    }

    private final void w2(ParkHoursSchedule schedule) {
        b activity = getActivity();
        TextView textView = null;
        b bVar = activity instanceof b ? activity : null;
        if (bVar != null) {
            String title = schedule.getTitle();
            if (title == null) {
                title = "";
            }
            bVar.o0(title);
        }
        TextView textView2 = this.contentTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTextView");
        } else {
            textView = textView2;
        }
        textView.setText(Html.fromHtml(schedule.getContent(), 0));
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(l2.fragment_park_hours_schedule, container, false);
        View viewFindViewById = viewInflate.findViewById(j2.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.contentTextView = (TextView) viewFindViewById;
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString("schedule_type") : null;
        if (string == null) {
            string = "";
        }
        this.scheduleType = string;
        i2 i2VarQ2 = q2();
        String str2 = this.scheduleType;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduleType");
        } else {
            str = str2;
        }
        i2VarQ2.G(str).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: ot.m
            public final Object invoke(Object obj) {
                return n.v2(this.a, (ParkHoursSchedule) obj);
            }
        }));
    }

    @Override // cp.b
    /* JADX INFO: renamed from: u2, reason: merged with bridge method [inline-methods] */
    public i2 p2(u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (i2) v1.d(requireActivity(), factory).a(i2.class);
    }
}
