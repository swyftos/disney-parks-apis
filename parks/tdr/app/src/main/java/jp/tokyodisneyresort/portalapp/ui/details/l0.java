package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1944r;
import U7.C1952v;
import U7.P0;
import U7.d1;
import U7.q1;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.graphics.drawable.Drawable;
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
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.r1;

/* JADX INFO: compiled from: EntertainmentDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/l0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operating", "", "showPremierAccessStatus", "", "premierAccessStatusText", "showEntryRequestStatus", "Landroid/view/View;", "S", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;ZLjava/lang/String;Z)Landroid/view/View;", "operatingTime", "T", "(Ljava/lang/String;)Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "allNightDayOperationTimeLayoutDate", "showLineCutStatusMessage", "operatingStatus", "operatingMessageColor", "premierAccessStatus", "R", "(Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Z)Landroid/view/View;", "LP7/a;", "facilityInfo", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/r1;", "z", "Lx7/r1;", "binding", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "getEntertainment", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "entertainment", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "B", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l0 extends AbstractC1127u {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Entertainment entertainment;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private r1 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ l0 b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0099a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0099a(View view, a aVar) {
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

        public a(View view, l0 l0Var) {
            this.a = view;
            this.b = l0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new C0099a(this.a, this)));
            this.b.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ l0 b;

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

        public b(View view, l0 l0Var) {
            this.a = view;
            this.b = l0Var;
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
        final /* synthetic */ l0 b;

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

        public c(View view, l0 l0Var) {
            this.a = view;
            this.b = l0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getPremierAccessClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ l0 b;
        final /* synthetic */ O7.y0 c;

        public d(boolean z, l0 l0Var, O7.y0 y0Var) {
            this.a = z;
            this.b = l0Var;
            this.c = y0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.a) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1009));
                return;
            }
            l0 l0Var = this.b;
            Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
            Context context = l0Var.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(l0Var, Tvc2WebViewActivity.Companion.b(companion, context, this.c, null, this.b.getEntertainment().en(), 4, null), 1000);
        }
    }

    public /* synthetic */ l0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View R(AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate, String showLineCutStatusMessage, String operatingStatus, boolean showPremierAccessStatus, int operatingMessageColor, String premierAccessStatus, boolean showEntryRequestStatus) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_all_night_day_operation, (ViewGroup) this, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView");
        AllNightDayOperationTimeLayoutView allNightDayOperationTimeLayoutView = (AllNightDayOperationTimeLayoutView) viewInflate;
        allNightDayOperationTimeLayoutView.setOperationData(allNightDayOperationTimeLayoutDate);
        TextView textView = allNightDayOperationTimeLayoutView.getBinding().C;
        C1346t.c(textView);
        d1.j(textView, showLineCutStatusMessage);
        d1.d(textView, R.color.b4);
        TextView textView2 = allNightDayOperationTimeLayoutView.getBinding().A;
        C1346t.c(textView2);
        d1.j(textView2, operatingStatus);
        d1.d(textView2, operatingMessageColor);
        TextView textView3 = allNightDayOperationTimeLayoutView.getBinding().B;
        textView3.setText(premierAccessStatus);
        textView3.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
        int i = R.dimen.size_4_dp;
        Context context = textView3.getContext();
        C1346t.e(context, "getContext(...)");
        textView3.setCompoundDrawablePadding(P0.c(i, context));
        C1346t.c(textView3);
        textView3.setVisibility(showPremierAccessStatus ? 0 : 8);
        TextView textView4 = allNightDayOperationTimeLayoutView.getBinding().y;
        textView4.setText(textView4.getContext().getString(R.string.label_fantasy_springs_play_entry_request));
        textView4.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
        int i2 = R.dimen.size_4_dp;
        Context context2 = textView4.getContext();
        C1346t.e(context2, "getContext(...)");
        textView4.setCompoundDrawablePadding(P0.c(i2, context2));
        C1346t.c(textView4);
        textView4.setVisibility(showEntryRequestStatus ? 0 : 8);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View S(EntertainmentOperatingV7 operating, boolean showPremierAccessStatus, String premierAccessStatusText, boolean showEntryRequestStatus) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateIn = operating.in();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateIn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, C1944r.e(operating, context), operating.jn(), C1944r.A(operating, null, 1, null) ? R.color.b4 : R.color.g3);
        Context context2 = operationTimeLayoutView.getContext();
        C1346t.e(context2, "getContext(...)");
        if (C1944r.e(operating, context2).length() == 0) {
            operationTimeLayoutView.c();
        }
        String strGn = operating.gn();
        TextView textView = (TextView) viewInflate.findViewById(R.id.show_line_cut_status_text);
        C1346t.c(textView);
        d1.j(textView, strGn);
        d1.d(textView, R.color.b4);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.guide_label_text);
        C1346t.c(textView2);
        d1.j(textView2, C1944r.q(operating));
        d1.d(textView2, R.color.b4);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.text_premier_access);
        textView3.setText(premierAccessStatusText);
        textView3.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
        CharSequence text = textView3.getText();
        C1346t.e(text, "getText(...)");
        if (text.length() > 0) {
            int i = R.dimen.size_4_dp;
            Context context3 = textView3.getContext();
            C1346t.e(context3, "getContext(...)");
            textView3.setCompoundDrawablePadding(P0.c(i, context3));
        }
        C1346t.c(textView3);
        textView3.setVisibility(showPremierAccessStatus ? 0 : 8);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.text_entry_request);
        textView4.setText(textView4.getContext().getString(R.string.label_fantasy_springs_play_entry_request));
        textView4.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
        CharSequence text2 = textView4.getText();
        C1346t.e(text2, "getText(...)");
        if (text2.length() > 0) {
            int i2 = R.dimen.size_4_dp;
            Context context4 = textView4.getContext();
            C1346t.e(context4, "getContext(...)");
            textView4.setCompoundDrawablePadding(P0.c(i2, context4));
        }
        C1346t.c(textView4);
        textView4.setVisibility(showEntryRequestStatus ? 0 : 8);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View T(String operatingTime) {
        TextView textView = new TextView(getContext());
        d1.c(textView, R.style.S2B4);
        textView.setGravity(17);
        textView.setText(operatingTime);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    public final Entertainment getEntertainment() {
        Entertainment entertainment = this.entertainment;
        if (entertainment != null) {
            return entertainment;
        }
        C1346t.w("entertainment");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    public final void setEntertainment(Entertainment entertainment) {
        C1346t.f(entertainment, "<set-?>");
        this.entertainment = entertainment;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        boolean z;
        boolean z2;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        Entertainment entertainment = (Entertainment) facilityInfo;
        setEntertainment(entertainment);
        boolean zM = C1952v.m(getEntertainment(), openState);
        Entertainment entertainment2 = getEntertainment();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strS = C1944r.s(entertainment2, context, zM);
        Button buttonEntryRequest = this.binding.x;
        C1346t.e(buttonEntryRequest, "buttonEntryRequest");
        buttonEntryRequest.setVisibility(getEntertainment().dn() ? 0 : 8);
        Button buttonReservation = this.binding.A;
        C1346t.e(buttonReservation, "buttonReservation");
        buttonReservation.setVisibility(C1944r.b(getEntertainment()) ? 0 : 8);
        Button buttonMap = this.binding.y;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(getEntertainment()) ? 0 : 8);
        Button buttonMap2 = this.binding.y;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new a(buttonMap2, this));
        Button buttonPremierAccess = this.binding.z;
        C1346t.e(buttonPremierAccess, "buttonPremierAccess");
        buttonPremierAccess.setVisibility(getEntertainment().ln() ? 0 : 8);
        LinearLayout menuButtonContainer = this.binding.F;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.F;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(U7.r1.a(menuButtonContainer2) ? 0 : 8);
        Button buttonEntryRequest2 = this.binding.x;
        C1346t.e(buttonEntryRequest2, "buttonEntryRequest");
        buttonEntryRequest2.setOnClickListener(new b(buttonEntryRequest2, this));
        Button buttonPremierAccess2 = this.binding.z;
        C1346t.e(buttonPremierAccess2, "buttonPremierAccess");
        buttonPremierAccess2.setOnClickListener(new c(buttonPremierAccess2, this));
        O7.y0 y0VarU = C1944r.u(getEntertainment());
        if (y0VarU != null) {
            Button buttonReservation2 = this.binding.A;
            C1346t.e(buttonReservation2, "buttonReservation");
            buttonReservation2.setOnClickListener(new d(isLoggedIn, this, y0VarU));
        }
        TextView textView = this.binding.L;
        textView.setText(textView.getContext().getString(R.string.label_fantasy_springs_play_entry_request));
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_er_orange, 0, 0, 0);
        int i = R.dimen.size_4_dp;
        Context context2 = textView.getContext();
        C1346t.e(context2, "getContext(...)");
        textView.setCompoundDrawablePadding(P0.c(i, context2));
        C1346t.c(textView);
        textView.setVisibility(C1944r.C(getEntertainment(), zM) ? 0 : 8);
        TextView textView2 = this.binding.O;
        textView2.setText(textView2.getContext().getString(R.string.label_premier_access_status));
        textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_dpa_orange, 0, 0, 0);
        int i2 = R.dimen.size_4_dp;
        Context context3 = textView2.getContext();
        C1346t.e(context3, "getContext(...)");
        textView2.setCompoundDrawablePadding(P0.c(i2, context3));
        C1346t.c(textView2);
        textView2.setVisibility(C1944r.B(getEntertainment(), zM) ? 0 : 8);
        Integer numB4 = getEntertainment().B4();
        if (numB4 != null) {
            int iIntValue = numB4.intValue();
            LinearLayout linearLayout = this.binding.C;
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            linearLayout.addView(new L8.F(context4, R.string.label_premier_access_performance_time, getContext().getString(R.string.label_show_performance_time_format, String.valueOf(iIntValue))));
        }
        LinearLayout linearLayout2 = this.binding.C;
        Context context5 = getContext();
        C1346t.e(context5, "getContext(...)");
        int i3 = R.string.label_details_type;
        EntertainmentType entertainmentTypeCn = getEntertainment().cn();
        linearLayout2.addView(new L8.F(context5, i3, entertainmentTypeCn != null ? entertainmentTypeCn.getName() : null));
        Entertainment entertainment3 = getEntertainment();
        LinearLayout explanationItem = this.binding.C;
        C1346t.e(explanationItem, "explanationItem");
        s(entertainment3, explanationItem);
        Entertainment entertainment4 = getEntertainment();
        LinearLayout explanationItem2 = this.binding.C;
        C1346t.e(explanationItem2, "explanationItem");
        r(entertainment4, explanationItem2);
        Entertainment entertainment5 = getEntertainment();
        TextView notesText = this.binding.G;
        C1346t.e(notesText, "notesText");
        O(entertainment5, notesText);
        TextView textAdvanceReservation = this.binding.J;
        C1346t.e(textAdvanceReservation, "textAdvanceReservation");
        textAdvanceReservation.setVisibility(getEntertainment().mn() ? 0 : 8);
        TextView textFacilityStatus = this.binding.M;
        C1346t.e(textFacilityStatus, "textFacilityStatus");
        d1.j(textFacilityStatus, C1944r.c(getEntertainment(), zM));
        if (C1944r.v(getEntertainment())) {
            if (zM && C1944r.k(getEntertainment())) {
                boolean zA = openState.a(getEntertainment().K6());
                List<EntertainmentOperatingV7> listR = C1944r.r(getEntertainment());
                if (listR != null && listR.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator<T> it = listR.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((EntertainmentOperatingV7) it.next()).fn() != null) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (listR != null && listR.isEmpty()) {
                    z2 = false;
                    break;
                }
                Iterator<T> it2 = listR.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    }
                    EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) it2.next();
                    if (entertainmentOperatingV7.bn() != O7.L.c && entertainmentOperatingV7.bn() != null) {
                        z2 = true;
                        break;
                    }
                }
                Drawable drawableE = (zA || z || z2) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp);
                TextView textAllNightDay = this.binding.K;
                C1346t.e(textAllNightDay, "textAllNightDay");
                textAllNightDay.setVisibility(zA ? 0 : 8);
                LinearLayout layoutPerformingTime = this.binding.E;
                C1346t.e(layoutPerformingTime, "layoutPerformingTime");
                layoutPerformingTime.setVisibility(0);
                this.binding.E.setDividerDrawable(drawableE);
                if (zA) {
                    for (EntertainmentOperatingV7 entertainmentOperatingV8 : C1944r.r(getEntertainment())) {
                        LinearLayout linearLayout3 = this.binding.E;
                        Date dateIn = entertainmentOperatingV8.in();
                        Date dateZm = entertainmentOperatingV8.Zm();
                        boolean zJn = entertainmentOperatingV8.jn();
                        C1346t.c(entertainmentOperatingV8);
                        linearLayout3.addView(R(new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(dateIn, dateZm, zJn, C1944r.A(entertainmentOperatingV8, null, 1, null) ? R.color.b4 : R.color.g3), entertainmentOperatingV8.gn(), C1944r.q(entertainmentOperatingV8), getEntertainment().ln(), R.color.b4, strS, entertainmentOperatingV8.an()));
                    }
                } else {
                    for (EntertainmentOperatingV7 entertainmentOperatingV9 : C1944r.r(getEntertainment())) {
                        LinearLayout linearLayout4 = this.binding.E;
                        C1346t.c(entertainmentOperatingV9);
                        linearLayout4.addView(S(entertainmentOperatingV9, getEntertainment().ln(), strS, entertainmentOperatingV9.an()));
                    }
                }
            } else if (!zM && C1944r.l(getEntertainment())) {
                LinearLayout layoutPerformingTime2 = this.binding.E;
                C1346t.e(layoutPerformingTime2, "layoutPerformingTime");
                layoutPerformingTime2.setVisibility(0);
                Entertainment entertainment6 = getEntertainment();
                Context context6 = getContext();
                C1346t.e(context6, "getContext(...)");
                String strH = C1944r.h(entertainment6, context6);
                if (!Ua.s.i0(strH)) {
                    this.binding.E.addView(T(strH));
                }
            }
        }
        LinearLayout operatingLayout = this.binding.H;
        C1346t.e(operatingLayout, "operatingLayout");
        LinearLayout operatingLayout2 = this.binding.H;
        C1346t.e(operatingLayout2, "operatingLayout");
        operatingLayout.setVisibility(U7.r1.a(operatingLayout2) ? 0 : 8);
        LinearLayout overviewLayout = this.binding.I;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.I;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(U7.r1.a(overviewLayout2) ? 0 : 8);
        getGaTracker().Y("Facility_Detail_ShowParade_", entertainment.Zm());
        w7.d dVar = w7.d.a;
        Context context7 = getContext();
        C1346t.e(context7, "getContext(...)");
        dVar.l(context7, w7.b.y, entertainment.a4());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.categoryType = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_entertainment_detail, this, true);
    }
}
