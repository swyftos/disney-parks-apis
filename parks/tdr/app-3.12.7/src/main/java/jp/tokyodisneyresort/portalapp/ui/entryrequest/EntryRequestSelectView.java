package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import L7.EnumC1451l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5049r1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestSelectView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestSelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "LL7/l;", "facilityType", "Lza/G;", "J", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;LL7/l;)V", "Lt7/r1;", "y", "Lt7/r1;", "binding", "Lkotlin/Function1;", "z", "LKa/l;", "getOnClick", "()LKa/l;", "setOnClick", "(LKa/l;)V", "onClick", "Lkotlin/Function0;", "A", "LKa/a;", "getOnClickSelectTime", "()LKa/a;", "setOnClickSelectTime", "(LKa/a;)V", "onClickSelectTime", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestSelectView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickSelectTime;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5049r1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super EntryRequestFacilityV2, G> onClick;

    /* JADX INFO: compiled from: EntryRequestSelectView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43917a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43917a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestSelectView f43919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EntryRequestFacilityV2 f43920c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43921a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f43922b;

            public a(View view, b bVar) {
                this.f43921a = view;
                this.f43922b = bVar;
            }

            public final void a(Long l10) {
                this.f43921a.setOnClickListener(this.f43922b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, EntryRequestSelectView entryRequestSelectView, EntryRequestFacilityV2 entryRequestFacilityV2) {
            this.f43918a = view;
            this.f43919b = entryRequestSelectView;
            this.f43920c = entryRequestFacilityV2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43918a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43918a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43918a, this)));
            this.f43919b.getOnClick().invoke(this.f43920c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestSelectView f43924b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43925a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f43926b;

            public a(View view, c cVar) {
                this.f43925a = view;
                this.f43926b = cVar;
            }

            public final void a(Long l10) {
                this.f43925a.setOnClickListener(this.f43926b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, EntryRequestSelectView entryRequestSelectView) {
            this.f43923a = view;
            this.f43924b = entryRequestSelectView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43923a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43923a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43923a, this)));
            this.f43924b.getOnClickSelectTime().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EntryRequestSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L() {
        return G.f62060a;
    }

    public final void J(EntryRequestFacilityV2 entryRequestFacility, EnumC1451l facilityType) {
        C4448t.f(entryRequestFacility, "entryRequestFacility");
        FacilityIconView facilityIconView = this.binding.f53972x;
        Entertainment entertainmentLn = entryRequestFacility.Ln();
        String strHh = entertainmentLn != null ? entertainmentLn.Hh() : null;
        Entertainment entertainmentLn2 = entryRequestFacility.Ln();
        facilityIconView.K(strHh, entertainmentLn2 != null ? entertainmentLn2.getParkType() : null, R$drawable.icon_showparade_02);
        this.binding.f53974z.setText(entryRequestFacility.Tn());
        String str = getContext().getString(R$string.label_show_performance_time) + getContext().getString(R$string.label_show_performance_time_format, entryRequestFacility.Pn());
        if ((facilityType == null ? -1 : a.f43917a[facilityType.ordinal()]) == 1) {
            TextView showPerformanceTimeText = this.binding.f53973y;
            C4448t.e(showPerformanceTimeText, "showPerformanceTimeText");
            showPerformanceTimeText.setVisibility(0);
            this.binding.f53973y.setText(str);
        } else {
            TextView showPerformanceTimeText2 = this.binding.f53973y;
            C4448t.e(showPerformanceTimeText2, "showPerformanceTimeText");
            showPerformanceTimeText2.setVisibility(8);
        }
        setOnClickListener(new b(this, this, entryRequestFacility));
        this.binding.f53971w.setEnabled(!entryRequestFacility.Nn());
        this.binding.f53971w.setText(getResources().getString(entryRequestFacility.Nn() ? R$string.label_entry_request_entry_unavailable : R$string.label_entry_request_entry_select_time));
        TextView entrySelectTimeOrUnavailableText = this.binding.f53971w;
        C4448t.e(entrySelectTimeOrUnavailableText, "entrySelectTimeOrUnavailableText");
        entrySelectTimeOrUnavailableText.setOnClickListener(new c(entrySelectTimeOrUnavailableText, this));
    }

    public final l<EntryRequestFacilityV2, G> getOnClick() {
        return this.onClick;
    }

    public final Ka.a<G> getOnClickSelectTime() {
        return this.onClickSelectTime;
    }

    public final void setOnClick(l<? super EntryRequestFacilityV2, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClick = lVar;
    }

    public final void setOnClickSelectTime(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickSelectTime = aVar;
    }

    public /* synthetic */ EntryRequestSelectView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestSelectView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC5049r1 abstractC5049r1D = AbstractC5049r1.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC5049r1D, "inflate(...)");
        this.binding = abstractC5049r1D;
        this.onClick = new l() { // from class: V8.A0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectView.K((EntryRequestFacilityV2) obj);
            }
        };
        this.onClickSelectTime = new Ka.a() { // from class: V8.B0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestSelectView.L();
            }
        };
    }
}
