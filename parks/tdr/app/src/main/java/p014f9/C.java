package p014f9;

import Ka.l;
import Ka.p;
import O3.i;
import O7.j0;
import Tb.h;
import U7.C1939o0;
import U7.C1959z;
import U7.J;
import U7.c1;
import U7.d1;
import U7.o;
import U7.q;
import U7.q1;
import Ua.s;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.load.engine.GlideException;
import h8.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;
import x7.J1;

/* JADX INFO: compiled from: FastPassInfoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001-\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR4\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00140 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lf9/C;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LU7/c;", "fastPassInfo", "", "L", "(LU7/c;)Ljava/lang/String;", "M", "LP7/b;", "fastPassEntitlementBase", "", "isInPark", "Lza/G;", "O", "(LU7/c;LP7/b;Z)V", "onDetachedFromWindow", "()V", "K", "Landroidx/cardview/widget/CardView;", "y", "Lza/k;", "getInfoContainer", "()Landroidx/cardview/widget/CardView;", "infoContainer", "Lkotlin/Function2;", "Ljava/util/Date;", "z", "LKa/p;", "getOnClickMultiAssignListener", "()LKa/p;", "setOnClickMultiAssignListener", "(LKa/p;)V", "onClickMultiAssignListener", "Lx7/J1;", "A", "Lx7/J1;", "binding", "f9/C$c", "B", "Lf9/C$c;", "requestListener", "LTb/h;", "C", "LTb/h;", "timerSubscription", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final J1 binding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final c requestListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k infoContainer;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private p<? super String, ? super Date, G> onClickMultiAssignListener;

    /* JADX INFO: compiled from: FastPassInfoView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.p.values().length];
            try {
                iArr[O7.p.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.p.k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.p.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.p.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.p.l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[O7.p.n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[O7.p.o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[O7.p.p.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[O7.p.q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[O7.p.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[O7.p.s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[O7.p.g.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[O7.p.i.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[O7.p.h.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[O7.p.d.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[O7.p.e.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[O7.p.f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[O7.p.j.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C b;
        final /* synthetic */ P7.b c;
        final /* synthetic */ FastPassNonStandardEntitlementV3 d;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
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
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, C c, P7.b bVar, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3) {
            this.a = view;
            this.b = c;
            this.c = bVar;
            this.d = fastPassNonStandardEntitlementV3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickMultiAssignListener().invoke(this.c.eh(), this.d.cn());
        }
    }

    /* JADX INFO: compiled from: FastPassInfoView.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"f9/C$c", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements N3.h<Drawable> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            ImageView fastPassOverlayImage = C.this.binding.C;
            C1346t.e(fastPassOverlayImage, "fastPassOverlayImage");
            fastPassOverlayImage.setVisibility(0);
            return false;
        }

        public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            ImageView fastPassOverlayImage = C.this.binding.C;
            C1346t.e(fastPassOverlayImage, "fastPassOverlayImage");
            fastPassOverlayImage.setVisibility(8);
            return false;
        }
    }

    public /* synthetic */ C(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String L(U7.c fastPassInfo) {
        if (fastPassInfo instanceof q) {
            P7.a aVarA = ((q) fastPassInfo).a();
            if (aVarA != null) {
                return aVarA.getName();
            }
            return null;
        }
        if (fastPassInfo instanceof f) {
            return ((f) fastPassInfo).b().getName();
        }
        if (!(fastPassInfo instanceof o)) {
            if (fastPassInfo instanceof i8.c) {
                return ((i8.c) fastPassInfo).a().getName();
            }
            throw new IllegalArgumentException("Unknown class");
        }
        o oVar = (o) fastPassInfo;
        O7.p pVarB = oVar.b();
        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
                return getContext().getString(R.string.label_fast_pass_non_standard);
            case 7:
            case 8:
            case 11:
            default:
                return null;
            case 9:
            case 10:
                return getContext().getString(R.string.label_fast_pass_non_standard_refund);
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                P7.a aVar = (P7.a) C1321q.n0(oVar.a());
                if (aVar != null) {
                    return aVar.getName();
                }
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String M(U7.c fastPassInfo) {
        if (fastPassInfo instanceof q) {
            Context context = getContext();
            int i = R.string.label_fastpass_time_format;
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            String strH = C1959z.h(fastPassInfo, context2);
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            String string = context.getString(i, strH, C1959z.c(fastPassInfo, context3));
            C1346t.c(string);
            return string;
        }
        if (fastPassInfo instanceof f) {
            Context context4 = getContext();
            int i2 = R.string.label_fastpass_time_format;
            Context context5 = getContext();
            C1346t.e(context5, "getContext(...)");
            String strH2 = C1959z.h(fastPassInfo, context5);
            Context context6 = getContext();
            C1346t.e(context6, "getContext(...)");
            String string2 = context4.getString(i2, strH2, C1959z.c(fastPassInfo, context6));
            C1346t.c(string2);
            return string2;
        }
        if (!(fastPassInfo instanceof o)) {
            if (!(fastPassInfo instanceof i8.c)) {
                throw new IllegalArgumentException("Unknown class");
            }
            Context context7 = getContext();
            int i3 = R.string.label_fastpass_time_format;
            Context context8 = getContext();
            C1346t.e(context8, "getContext(...)");
            String strH3 = C1959z.h(fastPassInfo, context8);
            Context context9 = getContext();
            C1346t.e(context9, "getContext(...)");
            String string3 = context7.getString(i3, strH3, C1959z.c(fastPassInfo, context9));
            C1346t.c(string3);
            return string3;
        }
        o oVar = (o) fastPassInfo;
        O7.p pVarB = oVar.b();
        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
            case 12:
            case 13:
            case 14:
                Context context10 = getContext();
                int i4 = R.string.label_fastpass_time_format_das_lrt;
                Context context11 = getContext();
                C1346t.e(context11, "getContext(...)");
                String string4 = context10.getString(i4, C1959z.h(fastPassInfo, context11));
                C1346t.e(string4, "getString(...)");
                return string4;
            case 15:
            case 16:
            case 17:
            case 18:
                Context context12 = getContext();
                int i5 = R.string.label_fastpass_time_format;
                Context context13 = getContext();
                C1346t.e(context13, "getContext(...)");
                String strH4 = C1959z.h(fastPassInfo, context13);
                Context context14 = getContext();
                C1346t.e(context14, "getContext(...)");
                String string5 = context12.getString(i5, strH4, C1959z.c(fastPassInfo, context14));
                C1346t.e(string5, "getString(...)");
                return string5;
            default:
                Context context15 = getContext();
                C1346t.e(context15, "getContext(...)");
                String strF = C1959z.f(oVar, context15);
                return strF == null ? "" : strF;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(String str, Date date) {
        C1346t.f(str, "<unused var>");
        C1346t.f(date, "<unused var>");
        return G.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    private final void O(U7.c fastPassInfo, final P7.b fastPassEntitlementBase, boolean isInPark) {
        int i;
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = fastPassEntitlementBase instanceof FastPassNonStandardEntitlementV3 ? (FastPassNonStandardEntitlementV3) fastPassEntitlementBase : null;
        if (fastPassInfo.vl()) {
            if (fastPassNonStandardEntitlementV3 != null ? C1346t.a(fastPassNonStandardEntitlementV3.Zm(), Boolean.TRUE) : false) {
                i = R.drawable.qr_empty_multipass_assigned;
            } else {
                i = R.drawable.qr_02;
            }
        } else {
            i = R.drawable.qr_02;
        }
        this.binding.J.setImageResource(i);
        Date dateK = C1959z.k(fastPassInfo, fastPassEntitlementBase, isInPark);
        if (dateK == null) {
            return;
        }
        long time = dateK.getTime() - new Date().getTime();
        if (time <= 0) {
            ImageView qrImage = this.binding.J;
            C1346t.e(qrImage, "qrImage");
            J.e(qrImage, fastPassEntitlementBase.H9(), null, 2, null);
        } else {
            Tb.c<R> cVarF = Tb.c.y(time, TimeUnit.MILLISECONDS).f(new C0());
            final l lVar = new l() { // from class: f9.A
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C.Q(this.a, fastPassEntitlementBase, (Long) obj);
                }
            };
            this.timerSubscription = cVarF.v(new Xb.b() { // from class: f9.B
                @Override // Xb.b
                public final void a(Object obj) {
                    C.P(lVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(C c2, P7.b bVar, Long l) {
        ImageView qrImage = c2.binding.J;
        C1346t.e(qrImage, "qrImage");
        J.e(qrImage, bVar.H9(), null, 2, null);
        return G.a;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void K(U7.c fastPassInfo, P7.b fastPassEntitlementBase, boolean isInPark) {
        List<String> listC;
        C1346t.f(fastPassInfo, "fastPassInfo");
        C1346t.f(fastPassEntitlementBase, "fastPassEntitlementBase");
        N3.i iVarK0 = new N3.i().k0(R.drawable.background_no_image);
        C1346t.e(iVarK0, "placeholder(...)");
        N3.i iVar = iVarK0;
        if (fastPassInfo instanceof q) {
            ImageView fastPassBackImage = this.binding.B;
            C1346t.e(fastPassBackImage, "fastPassBackImage");
            J.i(fastPassBackImage, ((q) fastPassInfo).b(), R.drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        } else if (fastPassInfo instanceof f) {
            ImageView fastPassBackImage2 = this.binding.B;
            C1346t.e(fastPassBackImage2, "fastPassBackImage");
            J.i(fastPassBackImage2, ((f) fastPassInfo).c(), R.drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        } else if (fastPassInfo instanceof o) {
            o oVar = (o) fastPassInfo;
            O7.p pVarB = oVar.b();
            switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    this.binding.B.setImageResource(R.drawable.img_ticket_priority_today);
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                case 3:
                    this.binding.B.setImageResource(R.drawable.img_ticket_dpa_priority_today);
                    break;
                case 4:
                    this.binding.B.setImageResource(R.drawable.img_ticket_priority_after);
                    break;
                case 5:
                case 6:
                    this.binding.B.setImageResource(R.drawable.img_ticket_dpa_priority_after);
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    this.binding.B.setImageResource(R.drawable.img_ticket_dpa_priority_todays_refund);
                    break;
                case 12:
                    this.binding.B.setImageResource(R.drawable.rds);
                    break;
                case 13:
                    this.binding.B.setImageResource(R.drawable.das);
                    break;
                case 14:
                    this.binding.B.setImageResource(R.drawable.lrt);
                    break;
                case 15:
                case 16:
                case 17:
                case 18:
                    ImageView fastPassBackImage3 = this.binding.B;
                    C1346t.e(fastPassBackImage3, "fastPassBackImage");
                    J.i(fastPassBackImage3, oVar.c(), R.drawable.background_no_image, this.requestListener, iVar, false, 16, null);
                    break;
            }
        } else if (fastPassInfo instanceof i8.c) {
            ImageView fastPassBackImage4 = this.binding.B;
            C1346t.e(fastPassBackImage4, "fastPassBackImage");
            J.i(fastPassBackImage4, ((i8.c) fastPassInfo).b(), R.drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        }
        LottieAnimationView premierAccessIconImage = this.binding.I;
        C1346t.e(premierAccessIconImage, "premierAccessIconImage");
        premierAccessIconImage.setVisibility(fastPassInfo.Rl() != null ? 0 : 8);
        Integer numRl = fastPassInfo.Rl();
        if (numRl != null) {
            this.binding.I.setAnimation(numRl.intValue());
            this.binding.I.setRepeatCount(-1);
            this.binding.I.r();
        }
        O(fastPassInfo, fastPassEntitlementBase, isInPark);
        this.binding.H.setText((fastPassEntitlementBase.Gi() == null || C1346t.a(fastPassEntitlementBase.Gi(), "")) ? getContext().getText(R.string.label_fast_pass_info_nickname) : fastPassEntitlementBase.Gi());
        TextView serviceName = this.binding.K;
        C1346t.e(serviceName, "serviceName");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(serviceName, C1959z.p(fastPassInfo, context));
        this.binding.z.setText(L(fastPassInfo));
        this.binding.M.setText(M(fastPassInfo));
        TextView useDateOrTimeTitle = this.binding.N;
        C1346t.e(useDateOrTimeTitle, "useDateOrTimeTitle");
        useDateOrTimeTitle.setVisibility(fastPassInfo.a6() == O7.l.c ? 0 : 8);
        boolean z = fastPassInfo instanceof f;
        if (z) {
            List listPe = ((f) fastPassInfo).Pe();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPe) {
                if (C1346t.a(((PremierAccessEntitlementV2) obj).eh(), fastPassEntitlementBase.eh())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strBn = ((PremierAccessEntitlementV2) it.next()).bn();
                if (strBn != null) {
                    arrayList2.add(strBn);
                }
            }
            listC = C1939o0.C(arrayList2);
        } else {
            listC = null;
        }
        f fVar = z ? (f) fastPassInfo : null;
        TextView viewAreaLabel = this.binding.O;
        C1346t.e(viewAreaLabel, "viewAreaLabel");
        d1.j(viewAreaLabel, fVar != null ? fVar.j() : null);
        if (fastPassInfo.ff() == j0.b && listC != null) {
            TextView viewSeatLabel = this.binding.Q;
            C1346t.e(viewSeatLabel, "viewSeatLabel");
            viewSeatLabel.setVisibility(0);
            this.binding.Q.setText(listC.size() >= 2 ? getContext().getString(R.string.label_fast_pass_info_seat_format, C1321q.l0(listC), C1321q.x0(listC)) : ((String) C1321q.l0(listC)).toString());
        }
        TextView viewAreaLabel2 = this.binding.O;
        C1346t.e(viewAreaLabel2, "viewAreaLabel");
        if (viewAreaLabel2.getVisibility() == 0) {
            TextView viewAreaTitle = this.binding.P;
            C1346t.e(viewAreaTitle, "viewAreaTitle");
            viewAreaTitle.setVisibility(0);
        } else {
            TextView viewSeatLabel2 = this.binding.Q;
            C1346t.e(viewSeatLabel2, "viewSeatLabel");
            if (viewSeatLabel2.getVisibility() == 0) {
                TextView viewAreaTitle2 = this.binding.P;
                C1346t.e(viewAreaTitle2, "viewAreaTitle");
                viewAreaTitle2.setVisibility(0);
            } else {
                TextView viewAreaTitle3 = this.binding.P;
                C1346t.e(viewAreaTitle3, "viewAreaTitle");
                viewAreaTitle3.setVisibility(8);
                this.binding.D.setGuidelinePercent(1.0f);
            }
        }
        TextView viewAreaLabel3 = this.binding.O;
        C1346t.e(viewAreaLabel3, "viewAreaLabel");
        if (viewAreaLabel3.getVisibility() == 8) {
            TextView viewSeatLabel3 = this.binding.Q;
            C1346t.e(viewSeatLabel3, "viewSeatLabel");
            if (viewSeatLabel3.getVisibility() == 8) {
                d dVar = new d();
                dVar.g(this.binding.w);
                dVar.i(this.binding.M.getId(), 4, this.binding.w.getId(), 4);
                TextView useDateOrTimeRange = this.binding.M;
                C1346t.e(useDateOrTimeRange, "useDateOrTimeRange");
                q1.q(useDateOrTimeRange, 0, 0, 0, 0);
                dVar.i(this.binding.N.getId(), 4, this.binding.M.getId(), 3);
                TextView useDateOrTimeTitle2 = this.binding.N;
                C1346t.e(useDateOrTimeTitle2, "useDateOrTimeTitle");
                q1.q(useDateOrTimeTitle2, 0, 0, 0, 4);
                dVar.c(this.binding.w);
            }
        }
        List<String> listN = C1321q.n(fastPassEntitlementBase.Xj(), fastPassEntitlementBase.oe());
        ArrayList arrayList3 = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList3.add(str);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (!s.i0((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        String string = getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string, "getString(...)");
        String strV0 = C1321q.v0(arrayList4, string, null, null, 0, null, null, 62, null);
        TextView ageAndTicketType = this.binding.x;
        C1346t.e(ageAndTicketType, "ageAndTicketType");
        d1.j(ageAndTicketType, strV0);
        this.binding.L.setText(c1.f(fastPassEntitlementBase.eh()));
        if (!fastPassInfo.vl()) {
            ConstraintLayout multiAssignContainer = this.binding.G;
            C1346t.e(multiAssignContainer, "multiAssignContainer");
            multiAssignContainer.setVisibility(8);
            return;
        }
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) fastPassEntitlementBase;
        ConstraintLayout multiAssignContainer2 = this.binding.G;
        C1346t.e(multiAssignContainer2, "multiAssignContainer");
        multiAssignContainer2.setVisibility(fastPassNonStandardEntitlementV3.getOwner() ? 0 : 8);
        ConstraintLayout multiAssignContainer3 = this.binding.G;
        C1346t.e(multiAssignContainer3, "multiAssignContainer");
        multiAssignContainer3.setOnClickListener(new b(multiAssignContainer3, this, fastPassEntitlementBase, fastPassNonStandardEntitlementV3));
    }

    public final CardView getInfoContainer() {
        return (CardView) this.infoContainer.getValue();
    }

    public final p<String, Date, G> getOnClickMultiAssignListener() {
        return this.onClickMultiAssignListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        h hVar = this.timerSubscription;
        if (hVar != null) {
            if (hVar.b()) {
                hVar = null;
            }
            if (hVar != null) {
                hVar.d();
            }
        }
        this.timerSubscription = null;
    }

    public final void setOnClickMultiAssignListener(p<? super String, ? super Date, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickMultiAssignListener = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.infoContainer = C1287j.e(this, R.id.container);
        this.onClickMultiAssignListener = new p() { // from class: f9.z
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C.N((String) obj, (Date) obj2);
            }
        };
        J1 j1D = J1.D(LayoutInflater.from(context), this, true);
        C1346t.e(j1D, "inflate(...)");
        this.binding = j1D;
        this.requestListener = new c();
    }
}
