package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1939o0;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import U7.r1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.P1;

/* JADX INFO: compiled from: GreetingDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/o0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSnapPhoto", "(Landroid/content/Context;Z)V", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "operating", "Landroid/view/View;", "V", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;)Landroid/view/View;", "", "guideTime", "W", "(Ljava/lang/String;)Landroid/view/View;", "LP7/a;", "facilityInfo", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/P1;", "z", "Lx7/P1;", "binding", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "B", "Z", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "C", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class o0 extends AbstractC1127u {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Greeting greeting;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isSnapPhoto;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private P1 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ o0 b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0100a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0100a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public a(View view, o0 o0Var) {
            this.a = view;
            this.b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new C0100a(this.a, this)));
            this.b.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ o0 b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public b(View view, o0 o0Var) {
            this.a = view;
            this.b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getEntryRequestClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ o0 b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public c(View view, o0 o0Var) {
            this.a = view;
            this.b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getPremierAccessClickListener().invoke(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.categoryType = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.h;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_greeting_detail, this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View T(o0 o0Var, GreetingOperatingV5 it) {
        C1346t.f(it, "it");
        return AbstractC1127u.x(o0Var, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(it.fn(), it.Zm(), it.gn(), U7.I.w(it) ? R.color.b4 : R.color.g3), it.bn(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View U(o0 o0Var, GreetingOperatingV5 it) {
        C1346t.f(it, "it");
        return o0Var.V(it);
    }

    private final View V(GreetingOperatingV5 operating) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateFn = operating.fn();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateFn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, U7.I.d(operating, context), operating.gn(), U7.I.w(operating) ? R.color.b4 : R.color.g3);
        View viewFindViewById = viewInflate.findViewById(R.id.guide_label_text);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.j((TextView) viewFindViewById, operating.bn());
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View W(String guideTime) {
        TextView textView = new TextView(getContext());
        d1.c(textView, R.style.S2B4);
        textView.setGravity(17);
        textView.setText(guideTime);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        P7.a aVar;
        Greeting greeting;
        boolean z;
        LinearLayout linearLayout;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        P7.a aVar2 = (Greeting) facilityInfo;
        this.greeting = aVar2;
        Greeting greeting2 = null;
        if (aVar2 == null) {
            C1346t.w("greeting");
            aVar = null;
        } else {
            aVar = aVar2;
        }
        boolean zM = C1952v.m(aVar, openState);
        Button buttonMap = this.binding.y;
        C1346t.e(buttonMap, "buttonMap");
        P7.c cVar = this.greeting;
        if (cVar == null) {
            C1346t.w("greeting");
            cVar = null;
        }
        buttonMap.setVisibility(C1908E0.b(cVar) ? 0 : 8);
        Button buttonMap2 = this.binding.y;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new a(buttonMap2, this));
        LinearLayout menuButtonContainer = this.binding.E;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.E;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        Greeting greeting3 = this.greeting;
        if (greeting3 == null) {
            C1346t.w("greeting");
            greeting3 = null;
        }
        List<String> listB = U7.I.b(greeting3);
        if (listB.isEmpty()) {
            listB = null;
        }
        if (listB != null) {
            LinearLayout linearLayout2 = this.binding.B;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            linearLayout2.addView(new L8.F(context, R.string.label_details_greeting_character, listB));
        }
        P7.a aVar3 = this.greeting;
        if (aVar3 == null) {
            C1346t.w("greeting");
            aVar3 = null;
        }
        LinearLayout explanationItem = this.binding.B;
        C1346t.e(explanationItem, "explanationItem");
        s(aVar3, explanationItem);
        P7.a aVar4 = this.greeting;
        if (aVar4 == null) {
            C1346t.w("greeting");
            aVar4 = null;
        }
        LinearLayout explanationItem2 = this.binding.B;
        C1346t.e(explanationItem2, "explanationItem");
        r(aVar4, explanationItem2);
        P7.a aVar5 = this.greeting;
        if (aVar5 == null) {
            C1346t.w("greeting");
            aVar5 = null;
        }
        TextView notesText = this.binding.F;
        C1346t.e(notesText, "notesText");
        O(aVar5, notesText);
        Greeting greeting4 = this.greeting;
        if (greeting4 == null) {
            C1346t.w("greeting");
            greeting = null;
        } else {
            greeting = greeting4;
        }
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        String strL = U7.I.l(greeting, context2, zM, null, 4, null);
        TextView textOperatingStatus = this.binding.L;
        C1346t.e(textOperatingStatus, "textOperatingStatus");
        d1.j(textOperatingStatus, strL);
        TextView standByTime = this.binding.H;
        C1346t.e(standByTime, "standByTime");
        Greeting greeting5 = this.greeting;
        if (greeting5 == null) {
            C1346t.w("greeting");
            greeting5 = null;
        }
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        d1.j(standByTime, U7.I.g(greeting5, context3, zM, null, 4, null));
        if (zM) {
            Greeting greeting6 = this.greeting;
            if (greeting6 == null) {
                C1346t.w("greeting");
                greeting6 = null;
            }
            boolean zA = openState.a(greeting6.K6());
            TextView textAllNightDay = this.binding.K;
            C1346t.e(textAllNightDay, "textAllNightDay");
            textAllNightDay.setVisibility(zA ? 0 : 8);
            Greeting greeting7 = this.greeting;
            if (greeting7 == null) {
                C1346t.w("greeting");
                greeting7 = null;
            }
            List<GreetingOperatingV5> listQ = U7.I.q(greeting7);
            if (listQ != null && listQ.isEmpty()) {
                z = false;
                break;
            }
            Iterator<T> it = listQ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((GreetingOperatingV5) it.next()).an() != O7.L.c) {
                    z = true;
                    break;
                }
            }
            this.binding.D.setDividerDrawable((zA || z) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp));
            if (zA) {
                LinearLayout layoutGuideTime = this.binding.D;
                C1346t.e(layoutGuideTime, "layoutGuideTime");
                linearLayout = (LinearLayout) C1939o0.A(listQ, layoutGuideTime, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.m0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return o0.T(this.a, (GreetingOperatingV5) obj);
                    }
                });
            } else {
                LinearLayout layoutGuideTime2 = this.binding.D;
                C1346t.e(layoutGuideTime2, "layoutGuideTime");
                linearLayout = (LinearLayout) C1939o0.A(listQ, layoutGuideTime2, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.n0
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return o0.U(this.a, (GreetingOperatingV5) obj);
                    }
                });
            }
            C1346t.c(linearLayout);
        } else {
            Greeting greeting8 = this.greeting;
            if (greeting8 == null) {
                C1346t.w("greeting");
                greeting8 = null;
            }
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            String strE = U7.I.e(greeting8, context4);
            if (!Ua.s.i0(strE)) {
                this.binding.D.addView(W(strE));
            }
        }
        LinearLayout layoutGuideTime3 = this.binding.D;
        C1346t.e(layoutGuideTime3, "layoutGuideTime");
        LinearLayout layoutGuideTime4 = this.binding.D;
        C1346t.e(layoutGuideTime4, "layoutGuideTime");
        layoutGuideTime3.setVisibility(r1.a(layoutGuideTime4) ? 0 : 8);
        if (this.isSnapPhoto) {
            TextView textView = this.binding.N;
            C1346t.c(textView);
            Greeting greeting9 = this.greeting;
            if (greeting9 == null) {
                C1346t.w("greeting");
            } else {
                greeting2 = greeting9;
            }
            Context context5 = textView.getContext();
            C1346t.e(context5, "getContext(...)");
            d1.j(textView, U7.I.r(greeting2, context5, zM));
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            int i = R.dimen.size_4_dp;
            Context context6 = textView.getContext();
            C1346t.e(context6, "getContext(...)");
            textView.setCompoundDrawablePadding(P0.c(i, context6));
        } else {
            TextView textView2 = this.binding.N;
            Greeting greeting10 = this.greeting;
            if (greeting10 == null) {
                C1346t.w("greeting");
                greeting10 = null;
            }
            Context context7 = textView2.getContext();
            C1346t.e(context7, "getContext(...)");
            textView2.setText(U7.I.s(greeting10, context7, zM));
            textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
            CharSequence text = textView2.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                int i2 = R.dimen.size_4_dp;
                Context context8 = textView2.getContext();
                C1346t.e(context8, "getContext(...)");
                textView2.setCompoundDrawablePadding(P0.c(i2, context8));
            }
            C1346t.c(textView2);
            Greeting greeting11 = this.greeting;
            if (greeting11 == null) {
                C1346t.w("greeting");
                greeting11 = null;
            }
            textView2.setVisibility(greeting11.cn() ? 0 : 8);
            Button buttonEntryRequest = this.binding.x;
            C1346t.e(buttonEntryRequest, "buttonEntryRequest");
            Greeting greeting12 = this.greeting;
            if (greeting12 == null) {
                C1346t.w("greeting");
                greeting12 = null;
            }
            buttonEntryRequest.setVisibility(greeting12.cn() ? 0 : 8);
            Button buttonEntryRequest2 = this.binding.x;
            C1346t.e(buttonEntryRequest2, "buttonEntryRequest");
            buttonEntryRequest2.setOnClickListener(new b(buttonEntryRequest2, this));
            Button buttonPremierAccess = this.binding.z;
            C1346t.e(buttonPremierAccess, "buttonPremierAccess");
            Greeting greeting13 = this.greeting;
            if (greeting13 == null) {
                C1346t.w("greeting");
            } else {
                greeting2 = greeting13;
            }
            buttonPremierAccess.setVisibility(greeting2.hn() ? 0 : 8);
            Button buttonPremierAccess2 = this.binding.z;
            C1346t.e(buttonPremierAccess2, "buttonPremierAccess");
            buttonPremierAccess2.setOnClickListener(new c(buttonPremierAccess2, this));
        }
        LinearLayout statusLayout = this.binding.J;
        C1346t.e(statusLayout, "statusLayout");
        LinearLayout statusLayout2 = this.binding.J;
        C1346t.e(statusLayout2, "statusLayout");
        statusLayout.setVisibility(r1.a(statusLayout2) ? 0 : 8);
        LinearLayout standByTimeLayout = this.binding.I;
        C1346t.e(standByTimeLayout, "standByTimeLayout");
        LinearLayout standByTimeLayout2 = this.binding.I;
        C1346t.e(standByTimeLayout2, "standByTimeLayout");
        standByTimeLayout.setVisibility(r1.a(standByTimeLayout2) ? 0 : 8);
        LinearLayout overviewLayout = this.binding.G;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.G;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        getGaTracker().Y("Facility_Detail_CharacterGreeting_", aVar2.Zm());
        w7.d dVar = w7.d.a;
        Context context9 = getContext();
        C1346t.e(context9, "getContext(...)");
        dVar.l(context9, w7.b.z, aVar2.a4());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o0(Context context, boolean z) {
        this(context, null, 0);
        C1346t.f(context, "context");
        this.isSnapPhoto = z;
    }
}
