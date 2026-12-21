package p063e9;

import Ka.l;
import Ka.p;
import L7.EnumC1448j0;
import L7.EnumC1451l;
import L7.EnumC1456p;
import N3.i;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import Tb.h;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p088g8.f;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.H1;
import p311xa.A;
import p311xa.C5738p0;
import p311xa.K;
import p311xa.e1;
import p311xa.f1;
import p311xa.s1;
import p314y0.e;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: FastPassInfoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001-\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR4\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00140 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Le9/C;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LR7/c;", "fastPassInfo", "", "M", "(LR7/c;)Ljava/lang/String;", "N", "LM7/b;", "fastPassEntitlementBase", "", "isInPark", "Lza/G;", "P", "(LR7/c;LM7/b;Z)V", "onDetachedFromWindow", "()V", "L", "Landroidx/cardview/widget/CardView;", "y", "Lza/k;", "getInfoContainer", "()Landroidx/cardview/widget/CardView;", "infoContainer", "Lkotlin/Function2;", "Ljava/util/Date;", "z", "LKa/p;", "getOnClickMultiAssignListener", "()LKa/p;", "setOnClickMultiAssignListener", "(LKa/p;)V", "onClickMultiAssignListener", "Lt7/H1;", "A", "Lt7/H1;", "binding", "e9/C$c", "B", "Le9/C$c;", "requestListener", "LTb/h;", "C", "LTb/h;", "timerSubscription", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final H1 binding;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final c requestListener;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final k infoContainer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private p<? super String, ? super Date, G> onClickMultiAssignListener;

    /* JADX INFO: compiled from: FastPassInfoView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33114a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.TODAY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.REFUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.REFUND_DECIDED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f33114a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f33115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C f33116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ M7.b f33117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FastPassNonStandardEntitlementV3 f33118d;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f33119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f33120b;

            public a(View view, b bVar) {
                this.f33119a = view;
                this.f33120b = bVar;
            }

            public final void a(Long l10) {
                this.f33119a.setOnClickListener(this.f33120b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, C c10, M7.b bVar, FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3) {
            this.f33115a = view;
            this.f33116b = c10;
            this.f33117c = bVar;
            this.f33118d = fastPassNonStandardEntitlementV3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f33115a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f33115a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f33115a, this)));
            this.f33116b.getOnClickMultiAssignListener().invoke(((FastPassNonStandardEntitlementV3) this.f33117c).getTicketNo(), this.f33118d.In());
        }
    }

    /* JADX INFO: compiled from: FastPassInfoView.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"e9/C$c", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements M3.h<Drawable> {
        c() {
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            ImageView fastPassOverlayImage = C.this.binding.f52134C;
            C4448t.e(fastPassOverlayImage, "fastPassOverlayImage");
            fastPassOverlayImage.setVisibility(0);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            ImageView fastPassOverlayImage = C.this.binding.f52134C;
            C4448t.e(fastPassOverlayImage, "fastPassOverlayImage");
            fastPassOverlayImage.setVisibility(8);
            return false;
        }
    }

    public /* synthetic */ C(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final String M(R7.c fastPassInfo) {
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            M7.a facility = ((FastPassStandardInfoV2) fastPassInfo).getFacility();
            if (facility != null) {
                return facility.getName();
            }
            return null;
        }
        if (fastPassInfo instanceof f) {
            return ((f) fastPassInfo).getFacility().getName();
        }
        if (!(fastPassInfo instanceof FastPassNonStandardInfoV2)) {
            if (fastPassInfo instanceof p101h8.c) {
                return ((p101h8.c) fastPassInfo).getFacility().getName();
            }
            throw new IllegalArgumentException("Unknown class");
        }
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) fastPassInfo;
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f33114a[fastPassNonStandardType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return getContext().getString(R$string.label_fast_pass_non_standard);
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            default:
                return null;
            case 9:
            case 10:
                return getContext().getString(R$string.label_fast_pass_non_standard_refund);
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                M7.a aVar = (M7.a) C4423q.n0(fastPassNonStandardInfoV2.a());
                if (aVar != null) {
                    return aVar.getName();
                }
                return null;
        }
    }

    private final String N(R7.c fastPassInfo) {
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            Context context = getContext();
            int i10 = R$string.label_fastpass_time_format;
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            String strH = A.h(fastPassInfo, context2);
            Context context3 = getContext();
            C4448t.e(context3, "getContext(...)");
            String string = context.getString(i10, strH, A.c(fastPassInfo, context3));
            C4448t.c(string);
            return string;
        }
        if (fastPassInfo instanceof f) {
            Context context4 = getContext();
            int i11 = R$string.label_fastpass_time_format;
            Context context5 = getContext();
            C4448t.e(context5, "getContext(...)");
            String strH2 = A.h(fastPassInfo, context5);
            Context context6 = getContext();
            C4448t.e(context6, "getContext(...)");
            String string2 = context4.getString(i11, strH2, A.c(fastPassInfo, context6));
            C4448t.c(string2);
            return string2;
        }
        if (!(fastPassInfo instanceof FastPassNonStandardInfoV2)) {
            if (!(fastPassInfo instanceof p101h8.c)) {
                throw new IllegalArgumentException("Unknown class");
            }
            Context context7 = getContext();
            int i12 = R$string.label_fastpass_time_format;
            Context context8 = getContext();
            C4448t.e(context8, "getContext(...)");
            String strH3 = A.h(fastPassInfo, context8);
            Context context9 = getContext();
            C4448t.e(context9, "getContext(...)");
            String string3 = context7.getString(i12, strH3, A.c(fastPassInfo, context9));
            C4448t.c(string3);
            return string3;
        }
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) fastPassInfo;
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f33114a[fastPassNonStandardType.ordinal()]) {
            case 12:
            case 13:
            case 14:
                Context context10 = getContext();
                int i13 = R$string.label_fastpass_time_format_das_lrt;
                Context context11 = getContext();
                C4448t.e(context11, "getContext(...)");
                String string4 = context10.getString(i13, A.h(fastPassInfo, context11));
                C4448t.e(string4, "getString(...)");
                return string4;
            case 15:
            case 16:
            case 17:
            case 18:
                Context context12 = getContext();
                int i14 = R$string.label_fastpass_time_format;
                Context context13 = getContext();
                C4448t.e(context13, "getContext(...)");
                String strH4 = A.h(fastPassInfo, context13);
                Context context14 = getContext();
                C4448t.e(context14, "getContext(...)");
                String string5 = context12.getString(i14, strH4, A.c(fastPassInfo, context14));
                C4448t.e(string5, "getString(...)");
                return string5;
            default:
                Context context15 = getContext();
                C4448t.e(context15, "getContext(...)");
                String strF = A.f(fastPassNonStandardInfoV2, context15);
                return strF == null ? "" : strF;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(String str, Date date) {
        C4448t.f(str, "<unused var>");
        C4448t.f(date, "<unused var>");
        return G.f62060a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    private final void P(R7.c fastPassInfo, final M7.b fastPassEntitlementBase, boolean isInPark) {
        int i10;
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = fastPassEntitlementBase instanceof FastPassNonStandardEntitlementV3 ? (FastPassNonStandardEntitlementV3) fastPassEntitlementBase : null;
        if (fastPassInfo.getCanMultiAssign()) {
            if (fastPassNonStandardEntitlementV3 != null ? C4448t.a(fastPassNonStandardEntitlementV3.Fn(), Boolean.TRUE) : false) {
                i10 = R$drawable.qr_empty_multipass_assigned;
            } else {
                i10 = R$drawable.qr_02;
            }
        } else {
            i10 = R$drawable.qr_02;
        }
        this.binding.f52141J.setImageResource(i10);
        Date dateK = A.k(fastPassInfo, fastPassEntitlementBase, isInPark);
        if (dateK == null) {
            return;
        }
        long time = dateK.getTime() - new Date().getTime();
        if (time <= 0) {
            ImageView qrImage = this.binding.f52141J;
            C4448t.e(qrImage, "qrImage");
            K.e(qrImage, fastPassEntitlementBase.getQrCode(), null, 2, null);
        } else {
            Tb.c<R> cVarF = Tb.c.y(time, TimeUnit.MILLISECONDS).f(new E0());
            final l lVar = new l() { // from class: e9.A
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C.R(this.f33106a, fastPassEntitlementBase, (Long) obj);
                }
            };
            this.timerSubscription = cVarF.v(new Xb.b() { // from class: e9.B
                @Override // Xb.b
                public final void a(Object obj) {
                    C.Q(lVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(C c10, M7.b bVar, Long l10) {
        ImageView qrImage = c10.binding.f52141J;
        C4448t.e(qrImage, "qrImage");
        K.e(qrImage, bVar.getQrCode(), null, 2, null);
        return G.f62060a;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0291  */
    public final void L(R7.c fastPassInfo, M7.b fastPassEntitlementBase, boolean isInPark) {
        List<String> listC;
        C4448t.f(fastPassInfo, "fastPassInfo");
        C4448t.f(fastPassEntitlementBase, "fastPassEntitlementBase");
        M3.i iVarK0 = new M3.i().k0(R$drawable.background_no_image);
        C4448t.e(iVarK0, "placeholder(...)");
        M3.i iVar = iVarK0;
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            ImageView fastPassBackImage = this.binding.f52133B;
            C4448t.e(fastPassBackImage, "fastPassBackImage");
            K.i(fastPassBackImage, ((FastPassStandardInfoV2) fastPassInfo).getImageUrl(), R$drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        } else if (fastPassInfo instanceof f) {
            ImageView fastPassBackImage2 = this.binding.f52133B;
            C4448t.e(fastPassBackImage2, "fastPassBackImage");
            K.i(fastPassBackImage2, ((f) fastPassInfo).getImageUrl(), R$drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        } else if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) fastPassInfo;
            EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
            switch (fastPassNonStandardType == null ? -1 : a.f33114a[fastPassNonStandardType.ordinal()]) {
                case 1:
                    this.binding.f52133B.setImageResource(R$drawable.img_ticket_priority_today);
                    break;
                case 2:
                case 3:
                    this.binding.f52133B.setImageResource(R$drawable.img_ticket_dpa_priority_today);
                    break;
                case 4:
                    this.binding.f52133B.setImageResource(R$drawable.img_ticket_priority_after);
                    break;
                case 5:
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    this.binding.f52133B.setImageResource(R$drawable.img_ticket_dpa_priority_after);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                case e.BYTES_FIELD_NUMBER /* 8 */:
                case 9:
                case 10:
                case 11:
                    this.binding.f52133B.setImageResource(R$drawable.img_ticket_dpa_priority_todays_refund);
                    break;
                case 12:
                    this.binding.f52133B.setImageResource(R$drawable.rds);
                    break;
                case 13:
                    this.binding.f52133B.setImageResource(R$drawable.das);
                    break;
                case 14:
                    this.binding.f52133B.setImageResource(R$drawable.lrt);
                    break;
                case 15:
                case 16:
                case 17:
                case 18:
                    ImageView fastPassBackImage3 = this.binding.f52133B;
                    C4448t.e(fastPassBackImage3, "fastPassBackImage");
                    K.i(fastPassBackImage3, fastPassNonStandardInfoV2.getImageUrl(), R$drawable.background_no_image, this.requestListener, iVar, false, 16, null);
                    break;
            }
        } else if (fastPassInfo instanceof p101h8.c) {
            ImageView fastPassBackImage4 = this.binding.f52133B;
            C4448t.e(fastPassBackImage4, "fastPassBackImage");
            K.i(fastPassBackImage4, ((p101h8.c) fastPassInfo).getImageUrl(), R$drawable.background_no_image, this.requestListener, iVar, false, 16, null);
        }
        LottieAnimationView premierAccessIconImage = this.binding.f52140I;
        C4448t.e(premierAccessIconImage, "premierAccessIconImage");
        premierAccessIconImage.setVisibility(fastPassInfo.getTicketIconImageRes() != null ? 0 : 8);
        Integer ticketIconImageRes = fastPassInfo.getTicketIconImageRes();
        if (ticketIconImageRes != null) {
            this.binding.f52140I.setAnimation(ticketIconImageRes.intValue());
            this.binding.f52140I.setRepeatCount(-1);
            this.binding.f52140I.r();
        }
        P(fastPassInfo, fastPassEntitlementBase, isInPark);
        this.binding.f52139H.setText((fastPassEntitlementBase.getNickname() == null || C4448t.a(fastPassEntitlementBase.getNickname(), "")) ? getContext().getText(R$string.label_fast_pass_info_nickname) : fastPassEntitlementBase.getNickname());
        TextView serviceName = this.binding.f52142K;
        C4448t.e(serviceName, "serviceName");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        f1.j(serviceName, A.p(fastPassInfo, context));
        this.binding.f52152z.setText(M(fastPassInfo));
        this.binding.f52144M.setText(N(fastPassInfo));
        TextView useDateOrTimeTitle = this.binding.f52145N;
        C4448t.e(useDateOrTimeTitle, "useDateOrTimeTitle");
        useDateOrTimeTitle.setVisibility(fastPassInfo.getFacilityCategory() == EnumC1451l.ENTERTAINMENT ? 0 : 8);
        boolean z10 = fastPassInfo instanceof f;
        if (z10) {
            List<PremierAccessEntitlementV2> listFf = ((f) fastPassInfo).ff();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFf) {
                if (C4448t.a(((PremierAccessEntitlementV2) obj).getTicketNo(), fastPassEntitlementBase.getTicketNo())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strHn = ((PremierAccessEntitlementV2) it.next()).Hn();
                if (strHn != null) {
                    arrayList2.add(strHn);
                }
            }
            listC = C5738p0.C(arrayList2);
        } else {
            listC = null;
        }
        f fVar = z10 ? (f) fastPassInfo : null;
        TextView viewAreaLabel = this.binding.f52146O;
        C4448t.e(viewAreaLabel, "viewAreaLabel");
        f1.j(viewAreaLabel, fVar != null ? fVar.getPremierAccessAreaName() : null);
        if (fastPassInfo.getSeatType() == EnumC1448j0.SEAT && listC != null) {
            TextView viewSeatLabel = this.binding.f52148Q;
            C4448t.e(viewSeatLabel, "viewSeatLabel");
            viewSeatLabel.setVisibility(0);
            this.binding.f52148Q.setText(listC.size() >= 2 ? getContext().getString(R$string.label_fast_pass_info_seat_format, C4423q.l0(listC), C4423q.x0(listC)) : ((String) C4423q.l0(listC)).toString());
        }
        TextView viewAreaLabel2 = this.binding.f52146O;
        C4448t.e(viewAreaLabel2, "viewAreaLabel");
        if (viewAreaLabel2.getVisibility() == 0) {
            TextView viewAreaTitle = this.binding.f52147P;
            C4448t.e(viewAreaTitle, "viewAreaTitle");
            viewAreaTitle.setVisibility(0);
        } else {
            TextView viewSeatLabel2 = this.binding.f52148Q;
            C4448t.e(viewSeatLabel2, "viewSeatLabel");
            if (viewSeatLabel2.getVisibility() == 0) {
                TextView viewAreaTitle2 = this.binding.f52147P;
                C4448t.e(viewAreaTitle2, "viewAreaTitle");
                viewAreaTitle2.setVisibility(0);
            } else {
                TextView viewAreaTitle3 = this.binding.f52147P;
                C4448t.e(viewAreaTitle3, "viewAreaTitle");
                viewAreaTitle3.setVisibility(8);
                this.binding.f52135D.setGuidelinePercent(1.0f);
            }
        }
        TextView viewAreaLabel3 = this.binding.f52146O;
        C4448t.e(viewAreaLabel3, "viewAreaLabel");
        if (viewAreaLabel3.getVisibility() == 8) {
            TextView viewSeatLabel3 = this.binding.f52148Q;
            C4448t.e(viewSeatLabel3, "viewSeatLabel");
            if (viewSeatLabel3.getVisibility() == 8) {
                d dVar = new d();
                dVar.g(this.binding.f52149w);
                dVar.i(this.binding.f52144M.getId(), 4, this.binding.f52149w.getId(), 4);
                TextView useDateOrTimeRange = this.binding.f52144M;
                C4448t.e(useDateOrTimeRange, "useDateOrTimeRange");
                s1.q(useDateOrTimeRange, 0, 0, 0, 0);
                dVar.i(this.binding.f52145N.getId(), 4, this.binding.f52144M.getId(), 3);
                TextView useDateOrTimeTitle2 = this.binding.f52145N;
                C4448t.e(useDateOrTimeTitle2, "useDateOrTimeTitle");
                s1.q(useDateOrTimeTitle2, 0, 0, 0, 4);
                dVar.c(this.binding.f52149w);
            }
        }
        List<String> listN = C4423q.n(fastPassEntitlementBase.getAgeDivName(), fastPassEntitlementBase.getTicketName());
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
        String string = getContext().getString(R$string.label_fast_pass_age_and_ticket_separator);
        C4448t.e(string, "getString(...)");
        String strV0 = C4423q.v0(arrayList4, string, null, null, 0, null, null, 62, null);
        TextView ageAndTicketType = this.binding.f52150x;
        C4448t.e(ageAndTicketType, "ageAndTicketType");
        f1.j(ageAndTicketType, strV0);
        this.binding.f52143L.setText(e1.f(fastPassEntitlementBase.getTicketNo()));
        if (!fastPassInfo.getCanMultiAssign()) {
            ConstraintLayout multiAssignContainer = this.binding.f52138G;
            C4448t.e(multiAssignContainer, "multiAssignContainer");
            multiAssignContainer.setVisibility(8);
            return;
        }
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) fastPassEntitlementBase;
        ConstraintLayout multiAssignContainer2 = this.binding.f52138G;
        C4448t.e(multiAssignContainer2, "multiAssignContainer");
        multiAssignContainer2.setVisibility(fastPassNonStandardEntitlementV3.getOwner() ? 0 : 8);
        ConstraintLayout multiAssignContainer3 = this.binding.f52138G;
        C4448t.e(multiAssignContainer3, "multiAssignContainer");
        multiAssignContainer3.setOnClickListener(new b(multiAssignContainer3, this, fastPassEntitlementBase, fastPassNonStandardEntitlementV3));
    }

    public final CardView getInfoContainer() {
        return (CardView) this.infoContainer.getValue();
    }

    public final p<String, Date, G> getOnClickMultiAssignListener() {
        return this.onClickMultiAssignListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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
        C4448t.f(pVar, "<set-?>");
        this.onClickMultiAssignListener = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.infoContainer = C4382l.e(this, R$id.container);
        this.onClickMultiAssignListener = new p() { // from class: e9.z
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C.O((String) obj, (Date) obj2);
            }
        };
        H1 h1D = H1.D(LayoutInflater.from(context), this, true);
        C4448t.e(h1D, "inflate(...)");
        this.binding = h1D;
        this.requestListener = new c();
    }
}
