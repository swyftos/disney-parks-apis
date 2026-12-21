package jp.tokyodisneyresort.portalapp.ui.main;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.s1;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: ModeSwitchView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 52\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00100\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R(\u00104\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/ModeSwitchView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "value", "y", "I", "getMode", "()I", "setMode", "(I)V", "mode", "", "z", "Z", "isValidFilter", "()Z", "setValidFilter", "(Z)V", "Landroid/widget/ImageButton;", "A", "Lza/k;", "getLeftButton", "()Landroid/widget/ImageButton;", "leftButton", "B", "getFilterButton", "filterButton", "Lkotlin/Function0;", "C", "LKa/a;", "getOnClickMapIconListener", "()LKa/a;", "setOnClickMapIconListener", "(LKa/a;)V", "onClickMapIconListener", "D", "getOnClickListIconListener", "setOnClickListIconListener", "onClickListIconListener", "E", "getOnClickFilterListener", "setOnClickFilterListener", "onClickFilterListener", "F", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModeSwitchView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final k leftButton;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final k filterButton;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickMapIconListener;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickListIconListener;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickFilterListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int mode;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isValidFilter;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ModeSwitchView f44367b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44368a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f44369b;

            public a(View view, b bVar) {
                this.f44368a = view;
                this.f44369b = bVar;
            }

            public final void a(Long l10) {
                this.f44368a.setOnClickListener(this.f44369b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, ModeSwitchView modeSwitchView) {
            this.f44366a = view;
            this.f44367b = modeSwitchView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44366a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44366a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44366a, this)));
            int mode = this.f44367b.getMode();
            if (mode == 0) {
                this.f44367b.getOnClickMapIconListener().invoke();
            } else {
                if (mode != 1) {
                    return;
                }
                this.f44367b.getOnClickListIconListener().invoke();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModeSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(ModeSwitchView modeSwitchView, View view) {
        modeSwitchView.onClickFilterListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.f62060a;
    }

    private final ImageButton getFilterButton() {
        return (ImageButton) this.filterButton.getValue();
    }

    private final ImageButton getLeftButton() {
        return (ImageButton) this.leftButton.getValue();
    }

    public final int getMode() {
        return this.mode;
    }

    public final Ka.a<G> getOnClickFilterListener() {
        return this.onClickFilterListener;
    }

    public final Ka.a<G> getOnClickListIconListener() {
        return this.onClickListIconListener;
    }

    public final Ka.a<G> getOnClickMapIconListener() {
        return this.onClickMapIconListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageButton leftButton = getLeftButton();
        leftButton.setOnClickListener(new b(leftButton, this));
        getFilterButton().setOnClickListener(new View.OnClickListener() { // from class: n9.P1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModeSwitchView.L(this.f48956a, view);
            }
        });
    }

    public final void setMode(int i10) {
        if (this.mode == i10) {
            return;
        }
        this.mode = i10;
        getLeftButton().setImageResource(i10 == 0 ? R$drawable.icon_map_01 : R$drawable.icon_list_01);
    }

    public final void setOnClickFilterListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickFilterListener = aVar;
    }

    public final void setOnClickListIconListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickListIconListener = aVar;
    }

    public final void setOnClickMapIconListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickMapIconListener = aVar;
    }

    public final void setValidFilter(boolean z10) {
        if (this.isValidFilter == z10) {
            return;
        }
        this.isValidFilter = z10;
        getFilterButton().setBackgroundResource(z10 ? R$drawable.background_mode_switch_right_valid : R$drawable.background_mode_switch_right);
    }

    public /* synthetic */ ModeSwitchView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModeSwitchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.mode = 1;
        this.leftButton = C4382l.e(this, R$id.button_left);
        this.filterButton = C4382l.e(this, R$id.button_filter);
        this.onClickMapIconListener = new Ka.a() { // from class: n9.Q1
            @Override // Ka.a
            public final Object invoke() {
                return ModeSwitchView.O();
            }
        };
        this.onClickListIconListener = new Ka.a() { // from class: n9.R1
            @Override // Ka.a
            public final Object invoke() {
                return ModeSwitchView.N();
            }
        };
        this.onClickFilterListener = new Ka.a() { // from class: n9.S1
            @Override // Ka.a
            public final Object invoke() {
                return ModeSwitchView.M();
            }
        };
        View.inflate(context, R$layout.custom_mode_switch, this);
    }
}
