package zo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.n;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u000eR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lzo/f;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "observeLiveData", "", "shouldDisplay", "Landroid/view/View;", "view", "q0", "(ZLandroid/view/View;)V", "", "p0", "()Ljava/lang/String;", "w0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "getAnalyticsPageName", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/adapters/a;", "fastPassAvailabilityListAdapter", "Lcom/disney/wdpro/facilityui/adapters/a;", "o0", "()Lcom/disney/wdpro/facilityui/adapters/a;", "setFastPassAvailabilityListAdapter", "(Lcom/disney/wdpro/facilityui/adapters/a;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/facilityui/viewmodels/n;", "fastPassAvailabilityViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/n;", "Lro/g;", "binding", "Lro/g;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FORMAT_DATE = "MMMM dd";
    private static final int MARGIN_LINE_DIVIDER = 16;

    @Nullable
    private ro.g binding;

    @Inject
    public com.disney.wdpro.facilityui.adapters.a fastPassAvailabilityListAdapter;
    private n fastPassAvailabilityViewModel;

    @Inject
    public l glueTextUtil;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: zo.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lzo/f$a;", "", "<init>", "()V", "Lzo/f;", "a", "()Lzo/f;", "", "MARGIN_LINE_DIVIDER", "I", "", "FORMAT_DATE", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a() {
            return new f();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    private final void observeLiveData() {
        n nVar = this.fastPassAvailabilityViewModel;
        n nVar2 = null;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
            nVar = null;
        }
        manage(nVar.z()).observe(this, new b(new Function1() { // from class: zo.a
            public final Object invoke(Object obj) {
                return f.r0(this.a, (com.disney.wdpro.facilityui.event.g) obj);
            }
        }));
        n nVar3 = this.fastPassAvailabilityViewModel;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
            nVar3 = null;
        }
        manage(nVar3.A()).observe(this, new b(new Function1() { // from class: zo.b
            public final Object invoke(Object obj) {
                return f.s0(this.a, (i) obj);
            }
        }));
        n nVar4 = this.fastPassAvailabilityViewModel;
        if (nVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
            nVar4 = null;
        }
        manage(nVar4.y()).observe(this, new b(new Function1() { // from class: zo.c
            public final Object invoke(Object obj) {
                return f.t0(this.a, (List) obj);
            }
        }));
        final ro.g gVar = this.binding;
        if (gVar != null) {
            n nVar5 = this.fastPassAvailabilityViewModel;
            if (nVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
                nVar5 = null;
            }
            manage(nVar5.x()).observe(this, new b(new Function1() { // from class: zo.d
                public final Object invoke(Object obj) {
                    return f.u0(this.a, gVar, (Boolean) obj);
                }
            }));
            n nVar6 = this.fastPassAvailabilityViewModel;
            if (nVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
                nVar6 = null;
            }
            manage(nVar6.w()).observe(this, new b(new Function1() { // from class: zo.e
                public final Object invoke(Object obj) {
                    return f.v0(this.a, gVar, (Boolean) obj);
                }
            }));
        }
        n nVar7 = this.fastPassAvailabilityViewModel;
        if (nVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
        } else {
            nVar2 = nVar7;
        }
        nVar2.F();
    }

    private final String p0() {
        new SimpleDateFormat(FORMAT_DATE, Locale.getDefault());
        Context context = getContext();
        if (context == null) {
            return "";
        }
        l glueTextUtil = getGlueTextUtil();
        String string = context.getString(o2.cb_fastpass_availability_date_formatted);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return glueTextUtil.c(string);
    }

    private final void q0(boolean shouldDisplay, View view) {
        view.setVisibility(shouldDisplay ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(f fVar, com.disney.wdpro.facilityui.event.g gVar) {
        fVar.o0().q0(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(f fVar, i iVar) {
        fVar.o0().r0(iVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(f fVar, List list) {
        fVar.o0().m0(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(f fVar, ro.g gVar, Boolean bool) {
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        RelativeLayout relativeLayout = gVar.listContainer.finderListLoader;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "finderListLoader");
        fVar.q0(zAreEqual, relativeLayout);
        boolean zAreEqual2 = Intrinsics.areEqual(bool, Boolean.FALSE);
        RecyclerView recyclerView = gVar.listContainer.finderListView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "finderListView");
        fVar.q0(zAreEqual2, recyclerView);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(f fVar, ro.g gVar, Boolean bool) {
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        LinearLayout linearLayout = gVar.listContainer.noResultsView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "noResultsView");
        fVar.q0(zAreEqual, linearLayout);
        Boolean bool2 = Boolean.FALSE;
        boolean zAreEqual2 = Intrinsics.areEqual(bool, bool2);
        RecyclerView recyclerView = gVar.listContainer.finderListView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "finderListView");
        fVar.q0(zAreEqual2, recyclerView);
        boolean zAreEqual3 = Intrinsics.areEqual(bool, bool2);
        TextView textView = gVar.fastPassAvailabilityDateFormated;
        Intrinsics.checkNotNullExpressionValue(textView, "fastPassAvailabilityDateFormated");
        fVar.q0(zAreEqual3, textView);
        return Unit.INSTANCE;
    }

    private final void w0(View view) {
        TextView textView = (TextView) view.findViewById(k2.view_no_results_title);
        TextView textView2 = (TextView) view.findViewById(k2.view_no_results_subtitle);
        Context context = getContext();
        if (context != null) {
            l glueTextUtil = getGlueTextUtil();
            String string = context.getString(o2.cb_fastpass_availability_error_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(glueTextUtil.c(string));
            l glueTextUtil2 = getGlueTextUtil();
            String string2 = context.getString(o2.cb_fastpass_availability_error_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView2.setText(glueTextUtil2.c(string2));
        }
        textView.setText("");
        textView2.setText("");
    }

    @NotNull
    public String getAnalyticsPageName() {
        String string;
        Context context = getContext();
        return (context == null || (string = context.getString(o2.fastpass_availability_analytics_page_name)) == null) ? "" : string;
    }

    @NotNull
    public final l getGlueTextUtil() {
        l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.adapters.a o0() {
        com.disney.wdpro.facilityui.adapters.a aVar = this.fastPassAvailabilityListAdapter;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityListAdapter");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.fastPassAvailabilityViewModel = (n) v1.f(requireActivity(), getViewModelFactory()).a(n.class);
        observeLiveData();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ConstraintLayout constraintLayoutB;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ro.g gVarC = ro.g.c(inflater, container, false);
        this.binding = gVarC;
        return (gVarC == null || (constraintLayoutB = gVarC.getRoot()) == null) ? inflater.inflate(m2.fragment_fast_pass_availability, container, false) : constraintLayoutB;
    }

    public void onPause() {
        n nVar = this.fastPassAvailabilityViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
            nVar = null;
        }
        nVar.pause();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        n nVar = this.fastPassAvailabilityViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassAvailabilityViewModel");
            nVar = null;
        }
        nVar.resume();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ro.d dVar;
        RecyclerView recyclerView;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        ro.g gVar = this.binding;
        if (gVar != null && (textView = gVar.fastPassAvailabilityTitle) != null) {
            l glueTextUtil = getGlueTextUtil();
            String string = getString(o2.fastpass_availability_title_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(glueTextUtil.c(string));
        }
        ro.g gVar2 = this.binding;
        if (gVar2 != null && (dVar = gVar2.listContainer) != null && (recyclerView = dVar.finderListView) != null) {
            recyclerView.addItemDecoration(new com.disney.wdpro.support.widget.i(getContext(), 16, 16, true));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        ro.g gVar3 = this.binding;
        if (gVar3 != null) {
            ro.d dVar2 = gVar3.listContainer;
            dVar2.finderListView.setLayoutManager(linearLayoutManager);
            dVar2.finderListView.setItemAnimator(new mf0.c());
            dVar2.finderListView.setHasFixedSize(true);
            dVar2.finderListView.setAdapter(o0());
            gVar3.fastPassAvailabilityDateFormated.setText(p0());
        }
        w0(view);
    }
}
