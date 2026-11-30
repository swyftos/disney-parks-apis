package com.disney.wdpro.facilityui.fragments.parkhours;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.model.parkhours.ParkHoursSchedule;
import com.disney.wdpro.facilityui.viewmodels.i2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/parkhours/n;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/facilityui/viewmodels/i2;", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/parkhours/g;", "schedule", "", "U", "(Lcom/disney/wdpro/facilityui/model/parkhours/g;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "S", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/facilityui/viewmodels/i2;", "scheduleType", "Ljava/lang/String;", "Landroid/widget/TextView;", "contentTextView", "Landroid/widget/TextView;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkHoursScheduleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkHoursScheduleFragment.kt\ncom/disney/wdpro/facilityui/fragments/parkhours/ParkHoursScheduleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class n extends com.disney.wdpro.commons.viewmodels.b<i2> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String SCHEDULE_TYPE = "schedule_type";
    private TextView contentTextView;
    private String scheduleType;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.parkhours.n$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/parkhours/n$a;", "", "<init>", "()V", "", "scheduleType", "Lcom/disney/wdpro/facilityui/fragments/parkhours/n;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/facilityui/fragments/parkhours/n;", "SCHEDULE_TYPE", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n a(@NotNull String scheduleType) {
            Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
            n nVar = new n();
            Bundle bundle = new Bundle();
            bundle.putString(n.SCHEDULE_TYPE, scheduleType);
            nVar.setArguments(bundle);
            return nVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/parkhours/n$b;", "", "", "title", "", "j", "(Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void j(@NotNull String title);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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
    public static final Unit T(n nVar, ParkHoursSchedule parkHoursSchedule) {
        if (parkHoursSchedule != null) {
            nVar.U(parkHoursSchedule);
        }
        return Unit.INSTANCE;
    }

    private final void U(ParkHoursSchedule schedule) {
        b activity = getActivity();
        TextView textView = null;
        b bVar = activity instanceof b ? activity : null;
        if (bVar != null) {
            String title = schedule.getTitle();
            if (title == null) {
                title = "";
            }
            bVar.j(title);
        }
        TextView textView2 = this.contentTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTextView");
        } else {
            textView = textView2;
        }
        textView.setText(Html.fromHtml(schedule.getContent(), 0));
    }

    @NotNull
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public i2 getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (i2) v1.f(requireActivity(), factory).a(i2.class);
    }

    @Nullable
    public String getAnalyticsPageName() {
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(l2.fragment_park_hours_schedule, container, false);
        View viewFindViewById = viewInflate.findViewById(j2.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.contentTextView = (TextView) viewFindViewById;
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString(SCHEDULE_TYPE) : null;
        if (string == null) {
            string = "";
        }
        this.scheduleType = string;
        i2 i2Var = (i2) getViewModel();
        String str2 = this.scheduleType;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduleType");
        } else {
            str = str2;
        }
        i2Var.t(str).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.m
            public final Object invoke(Object obj) {
                return n.T(this.a, (ParkHoursSchedule) obj);
            }
        }));
    }
}
