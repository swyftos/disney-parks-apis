package jp.tokyodisneyresort.portalapp.ui.main.my;

import L7.EnumC1437e;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 q2\u00020\u0001:\u0002*\u0017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010!\u001a\u00020\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00101\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u00100R\u001b\u0010\u0014\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b5\u00100R\u001b\u00108\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u00100R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b?\u0010,R\u001b\u0010C\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010%\u001a\u0004\bB\u0010,R\u001b\u0010F\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010%\u001a\u0004\bE\u00100R4\u0010N\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010V\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010]\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R.\u0010e\u001a\u0004\u0018\u00010^2\b\u0010O\u001a\u0004\u0018\u00010^8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR*\u0010\u000b\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\u000eR$\u0010k\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010i\"\u0004\bl\u0010\u000eR$\u0010m\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010i\"\u0004\bn\u0010\u000eR$\u0010o\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010i\"\u0004\bp\u0010\u000e¨\u0006r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/z4;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "needWait", "Lza/G;", "setClickListener", "(Z)V", "", "imageUrl", "setTicketImage", "(Ljava/lang/String;)V", "Ljava/util/Date;", "useDate", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "c", "(Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "ticketNickname", "setTicketNickname", "setTicketNo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Lkotlin/Function1;", "Landroid/animation/Animator;", "onStart", "onEnd", "e", "(LKa/l;LKa/l;)V", "Landroidx/cardview/widget/CardView;", "a", "Lza/k;", "getTicketCardView", "()Landroidx/cardview/widget/CardView;", "ticketCardView", "Landroid/widget/ImageView;", "b", "getTicketImage", "()Landroid/widget/ImageView;", "ticketImage", "Landroid/widget/TextView;", "getNickname", "()Landroid/widget/TextView;", "nickname", "d", "getAgeDiv", "ageDiv", "getUseDate", "f", "getTicketName", "ticketName", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "g", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "h", "getTdsLogo", "tdsLogo", "i", "getTdlLogo", "tdlLogo", "j", "getTicketNo", "ticketNo", "Lkotlin/Function2;", "k", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "setOnClickTicketListener", "(LKa/p;)V", "onClickTicketListener", "value", "l", "I", "getTicketPosition", "()I", "setTicketPosition", "(I)V", "ticketPosition", "m", "Ljava/util/Date;", "getTicketUseDate", "()Ljava/util/Date;", "setTicketUseDate", "(Ljava/util/Date;)V", "ticketUseDate", "Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "n", "Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;)V", "ticket", "o", "Z", "getNeedWait", "()Z", "setNeedWait", "isShowCheckbox", "setShowCheckbox", "isChecked", "setChecked", "isErrorCheckBox", "setErrorCheckBox", "p", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z4 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ticketCardView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ticketImage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p337za.k nickname;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ageDiv;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p337za.k useDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ticketName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p337za.k checkBox;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p337za.k tdsLogo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p337za.k tdlLogo;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ticketNo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p337za.G> onClickTicketListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int ticketPosition;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Date ticketUseDate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private TicketViewData ticket;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean needWait;

    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/z4$a", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            String strFn;
            TicketGroupTicketV3 ticketGroupTicket;
            z4.this.getViewTreeObserver().removeOnPreDrawListener(this);
            W8.a aVar = W8.a.f12775a;
            TicketViewData ticket = z4.this.getTicket();
            if (ticket == null || (ticketGroupTicket = ticket.getTicketGroupTicket()) == null || (strFn = ticketGroupTicket.Fn()) == null) {
                strFn = "";
            }
            aVar.b(new TicketViewGenerateEvent(strFn));
            return true;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.z4$c, reason: from toString */
    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TicketViewData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final TicketGroupTicketV3 ticketGroupTicket;

        public TicketViewData(TicketGroupTicketV3 ticketGroupTicketV3) {
            this.ticketGroupTicket = ticketGroupTicketV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupTicketV3 getTicketGroupTicket() {
            return this.ticketGroupTicket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketViewData) && C4448t.a(this.ticketGroupTicket, ((TicketViewData) other).ticketGroupTicket);
        }

        public int hashCode() {
            TicketGroupTicketV3 ticketGroupTicketV3 = this.ticketGroupTicket;
            if (ticketGroupTicketV3 == null) {
                return 0;
            }
            return ticketGroupTicketV3.hashCode();
        }

        public String toString() {
            return "TicketViewData(ticketGroupTicket=" + this.ticketGroupTicket + ")";
        }
    }

    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45293b;

        static {
            int[] iArr = new int[L7.N.values().length];
            try {
                iArr[L7.N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L7.N.TDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45292a = iArr;
            int[] iArr2 = new int[EnumC1437e.values().length];
            try {
                iArr2[EnumC1437e.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC1437e.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1437e.TWO_PARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1437e.CROSSOVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f45293b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            z4.this.getOnClickTicketListener().invoke(z4.this.getTicketUseDate(), Integer.valueOf(z4.this.getTicketPosition()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z4 f45296b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f45298b;

            public a(View view, f fVar) {
                this.f45297a = view;
                this.f45298b = fVar;
            }

            public final void a(Long l10) {
                this.f45297a.setOnClickListener(this.f45298b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public f(View view, z4 z4Var) {
            this.f45295a = view;
            this.f45296b = z4Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45295a.setOnClickListener(null);
            Tb.c.y(p311xa.s1.o(this.f45295a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45295a, this)));
            this.f45296b.getOnClickTicketListener().invoke(this.f45296b.getTicketUseDate(), Integer.valueOf(this.f45296b.getTicketPosition()));
        }
    }

    public /* synthetic */ z4(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b(Date date, int i10) {
        C4448t.f(date, "<unused var>");
        return p337za.G.f62060a;
    }

    private final void c(Date useDate, TicketInfoV7 ticketInfo) {
        if (ticketInfo != null) {
            if (!p311xa.g1.A(ticketInfo)) {
                EnumC1437e enumC1437eC = p311xa.g1.c(ticketInfo, useDate);
                if (enumC1437eC != null) {
                    int i10 = d.f45293b[enumC1437eC.ordinal()];
                    if (i10 == 1) {
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                    if (i10 == 2) {
                        getTdsLogo().setVisibility(0);
                        return;
                    } else {
                        if (i10 != 3 && i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        getTdsLogo().setVisibility(0);
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                }
                return;
            }
            io.realm.W<SpecifiedUseDate> wWn = ticketInfo.Wn();
            ArrayList arrayList = new ArrayList();
            for (SpecifiedUseDate specifiedUseDate : wWn) {
                if (C4448t.a(specifiedUseDate.Gn(), useDate)) {
                    arrayList.add(specifiedUseDate);
                }
            }
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SpecifiedUseDate) it.next()).K6());
            }
            L7.N n10 = (L7.N) C4423q.n0(arrayList2);
            int i11 = n10 == null ? -1 : d.f45292a[n10.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                getTdlLogo().setVisibility(n10 == L7.N.TDL ? 0 : 8);
                getTdsLogo().setVisibility(n10 == L7.N.TDS ? 0 : 8);
            } else {
                getTdlLogo().setVisibility(p311xa.g1.F(ticketInfo) ? 0 : 8);
                getTdsLogo().setVisibility(p311xa.g1.G(ticketInfo) ? 0 : 8);
            }
        }
    }

    static /* synthetic */ void d(z4 z4Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        z4Var.setClickListener(z10);
    }

    private final TextView getAgeDiv() {
        return (TextView) this.ageDiv.getValue();
    }

    private final OlcCheckBox getCheckBox() {
        return (OlcCheckBox) this.checkBox.getValue();
    }

    private final TextView getNickname() {
        return (TextView) this.nickname.getValue();
    }

    private final ImageView getTdlLogo() {
        return (ImageView) this.tdlLogo.getValue();
    }

    private final ImageView getTdsLogo() {
        return (ImageView) this.tdsLogo.getValue();
    }

    private final CardView getTicketCardView() {
        return (CardView) this.ticketCardView.getValue();
    }

    private final ImageView getTicketImage() {
        return (ImageView) this.ticketImage.getValue();
    }

    private final TextView getTicketName() {
        return (TextView) this.ticketName.getValue();
    }

    private final TextView getTicketNo() {
        return (TextView) this.ticketNo.getValue();
    }

    private final TextView getUseDate() {
        return (TextView) this.useDate.getValue();
    }

    private final void setClickListener(boolean needWait) {
        if (needWait) {
            setOnClickListener(new f(this, this));
        } else {
            setOnClickListener(new e());
        }
    }

    private final void setTicketImage(String imageUrl) {
        ImageView ticketImage = getTicketImage();
        int i10 = R$drawable.image_ticket_noimage;
        M3.i iVarK0 = new M3.i().k0(R$drawable.image_ticket_noimage);
        C4448t.e(iVarK0, "placeholder(...)");
        p311xa.K.j(ticketImage, imageUrl, i10, iVarK0);
    }

    private final void setTicketNickname(String ticketNickname) {
        if (ticketNickname != null) {
            getNickname().setText(ticketNickname);
            TextView nickname = getNickname();
            int i10 = R$color.f37726b4;
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            nickname.setTextColor(p311xa.R0.a(i10, context));
            return;
        }
        getNickname().setText(getContext().getString(R$string.label_ticket_default_nickname));
        TextView nickname2 = getNickname();
        int i11 = R$color.f37728g2;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        nickname2.setTextColor(p311xa.R0.a(i11, context2));
    }

    private final void setTicketNo(TicketInfoV7 ticketInfo) {
        getTicketNo().setText(p311xa.g1.f(ticketInfo));
        if (p311xa.g1.h(ticketInfo)) {
            getTicketNo().setCompoundDrawablesWithIntrinsicBounds(0, 0, R$drawable.icon_ticket_star_01, 0);
        }
    }

    public final void e(Ka.l<? super Animator, p337za.G> onStart, Ka.l<? super Animator, p337za.G> onEnd) {
        C4448t.f(onStart, "onStart");
        C4448t.f(onEnd, "onEnd");
        setVisibility(0);
        r4.INSTANCE.a(this, onStart, onEnd);
    }

    public final boolean getNeedWait() {
        return this.needWait;
    }

    public final Ka.p<Date, Integer, p337za.G> getOnClickTicketListener() {
        return this.onClickTicketListener;
    }

    public final TicketViewData getTicket() {
        return this.ticket;
    }

    public final int getTicketPosition() {
        return this.ticketPosition;
    }

    public final Date getTicketUseDate() {
        return this.ticketUseDate;
    }

    public final void setChecked(boolean z10) {
        getCheckBox().setChecked(z10);
    }

    public final void setErrorCheckBox(boolean z10) {
        getCheckBox().setError(z10);
    }

    public final void setNeedWait(boolean z10) {
        this.needWait = z10;
        setClickListener(z10);
    }

    public final void setOnClickTicketListener(Ka.p<? super Date, ? super Integer, p337za.G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onClickTicketListener = pVar;
    }

    public final void setShowCheckbox(boolean z10) {
        getCheckBox().setVisibility(z10 ? 0 : 8);
    }

    public final void setTicket(TicketViewData ticketViewData) {
        TicketGroupTicketV3 ticketGroupTicket;
        TicketInfoV7 ticketInfoV7Hn;
        if (C4448t.a(this.ticket, ticketViewData)) {
            return;
        }
        this.ticket = ticketViewData;
        if (ticketViewData == null || (ticketGroupTicket = ticketViewData.getTicketGroupTicket()) == null || (ticketInfoV7Hn = ticketGroupTicket.Hn()) == null) {
            return;
        }
        setTicketNickname(ticketInfoV7Hn.ej());
        setTicketNo(ticketInfoV7Hn);
        getAgeDiv().setText(ticketInfoV7Hn.xk());
        getTicketName().setText(ticketInfoV7Hn.De());
        setTicketImage(ticketInfoV7Hn.On());
        c(this.ticketUseDate, ticketInfoV7Hn);
        getTicketCardView().setTag(getContext().getString(R$string.tag_ticket_card_view, ticketInfoV7Hn.Ln()));
        getTicketCardView().setTransitionName(getContext().getString(R$string.label_ticket_transition_name, ticketInfoV7Hn.Ln()));
        setTag(getContext().getString(R$string.tag_ticket_view, ticketInfoV7Hn.Ln()));
    }

    public final void setTicketPosition(int i10) {
        if (this.ticketPosition == i10) {
            return;
        }
        this.ticketPosition = i10;
        d(this, false, 1, null);
    }

    public final void setTicketUseDate(Date value) {
        TicketGroupTicketV3 ticketGroupTicket;
        C4448t.f(value, "value");
        if (C4448t.a(this.ticketUseDate, value)) {
            return;
        }
        this.ticketUseDate = value;
        TextView useDate = getUseDate();
        String string = getContext().getString(R$string.label_date_format_1);
        C4448t.e(string, "getString(...)");
        useDate.setText(jp.tokyodisneyresort.portalapp.utils.O.a(value, string));
        TicketViewData ticketViewData = this.ticket;
        c(value, (ticketViewData == null || (ticketGroupTicket = ticketViewData.getTicketGroupTicket()) == null) ? null : ticketGroupTicket.Hn());
        d(this, false, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.ticketCardView = C4382l.e(this, R$id.ticket_card_view);
        this.ticketImage = C4382l.e(this, R$id.image_ticket_character);
        this.nickname = C4382l.e(this, R$id.text_nickname);
        this.ageDiv = C4382l.e(this, R$id.text_age_div);
        this.useDate = C4382l.e(this, R$id.text_use_date);
        this.ticketName = C4382l.e(this, R$id.text_ticket_name);
        this.checkBox = C4382l.e(this, R$id.check_box);
        this.tdsLogo = C4382l.e(this, R$id.image_tds_logo);
        this.tdlLogo = C4382l.e(this, R$id.image_tdl_logo);
        this.ticketNo = C4382l.e(this, R$id.text_ticket_no);
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return z4.b((Date) obj, ((Integer) obj2).intValue());
            }
        };
        this.ticketUseDate = new Date();
        View.inflate(context, R$layout.custom_ticket, this);
        getTicketCardView().setClipToOutline(false);
        setCameraDistance(getResources().getDisplayMetrics().density * 8000);
        getViewTreeObserver().addOnPreDrawListener(new a());
    }
}
