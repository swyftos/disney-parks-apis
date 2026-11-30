package kl;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.navigation.n0;
import androidx.navigation.v2;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.textIconList.TextIconListFragment;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.labelcontent.LabelContentDisplayModel;
import com.disney.hkdluilib.view.labelcontent.LabelContentView;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.hkdluilib.view.textbutton.TextIconButton;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import dh.y;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import jl.OrderDetailModel;
import jl.OrderProduct;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mh.i;
import ug.m;
import wg.j;
import wg.q;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a%\u0010\n\u001a\u00020\t*\u00020\u00052\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0010\u001a\u00020\t*\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u0001*\u00020\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001aM\u0010\u001d\u001a\u00020\u0014*\u00020\u00142:\u0010\u001c\u001a\u001e\u0012\u001a\b\u0001\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u001b0\u0006\"\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010$\u001a\u00020\u0001*\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\u00020\u0001*\u00020&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010+\u001a\u00020\u0001*\u00020\u00002\u0006\u0010*\u001a\u00020\u001f¢\u0006\u0004\b+\u0010,\u001a\u0011\u0010-\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b-\u0010\u0003\u001a\u0015\u0010/\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0000¢\u0006\u0004\b/\u0010\u0003\u001a\u0011\u00100\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b0\u0010\u0003\u001aI\u0010>\u001a\u00020\t*\u0002012\u0006\u00103\u001a\u0002022\n\u00105\u001a\u0006\u0012\u0002\b\u0003042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?\u001a)\u0010D\u001a\u00020\t2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u00012\b\b\u0002\u0010C\u001a\u00020\"H\u0002¢\u0006\u0004\bD\u0010E¨\u0006F"}, d2 = {"Ljava/util/Date;", C4Constants.LogDomain.DEFAULT, "i", "(Ljava/util/Date;)Ljava/lang/String;", "j", "Landroid/view/ViewGroup;", C4Constants.LogDomain.DEFAULT, "Landroid/view/View;", "views", C4Constants.LogDomain.DEFAULT, "q", "(Landroid/view/ViewGroup;[Landroid/view/View;)V", "Lbl/a;", "const", C4Constants.LogDomain.DEFAULT, "map", "r", "(Landroid/view/View;Lbl/a;Ljava/util/Map;)V", "d", "(Lbl/a;Ljava/util/Map;)Ljava/lang/String;", "Landroid/text/SpannableString;", "text", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "spans", "p", "(Landroid/text/SpannableString;Ljava/lang/String;Ljava/util/List;)Landroid/text/SpannableString;", "Lkotlin/Pair;", "styles", "o", "(Landroid/text/SpannableString;[Lkotlin/Pair;)Landroid/text/SpannableString;", "Landroid/content/Context;", "Ljava/util/Locale;", "requestedLocale", C4Constants.LogDomain.DEFAULT, "resourceId", "k", "(Landroid/content/Context;Ljava/util/Locale;I)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "decimalPlace", "t", "(DLjava/lang/Integer;)Ljava/lang/String;", "context", "u", "(Ljava/util/Date;Landroid/content/Context;)Ljava/lang/String;", "v", MethodChannelParams.DATE, "h", "l", "Lgl/f;", "Ljl/f;", "order", "Landroidx/recyclerview/widget/RecyclerView$h;", "basketItemAdapter", "Lsl/a;", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, "isMobileOrder", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomain", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "e", "(Lgl/f;Ljl/f;Landroidx/recyclerview/widget/RecyclerView$h;Lsl/a;ZLcom/disney/hkdlcore/domain/entity/MaintenanceDomain;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;)V", "Landroid/widget/ImageView;", "qrCode", "url", "retryCount", "m", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nViewX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewX.kt\ncom/disney/hkdlfulfillment/extension/ViewXKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,462:1\n13805#2,2:463\n13805#2,2:470\n216#3,2:465\n1#4:467\n1869#5,2:468\n1869#5,2:492\n257#6,2:472\n257#6,2:474\n257#6,2:476\n257#6,2:478\n257#6,2:480\n257#6,2:482\n257#6,2:484\n257#6,2:486\n257#6,2:488\n257#6,2:490\n*S KotlinDebug\n*F\n+ 1 ViewX.kt\ncom/disney/hkdlfulfillment/extension/ViewXKt\n*L\n77#1:463,2\n112#1:470,2\n89#1:465,2\n100#1:468,2\n411#1:492,2\n265#1:472,2\n293#1:474,2\n294#1:476,2\n323#1:478,2\n324#1:480,2\n335#1:482,2\n336#1:484,2\n363#1:486,2\n404#1:488,2\n405#1:490,2\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OrderStatus.values().length];
            try {
                iArr[OrderStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderStatus.MANUAL_REFUND_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderStatus.ORDER_CANCEL_REQUESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderStatus.ORDER_MANUAL_CANCEL_REQUESTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrderStatus.REFUND_REQUESTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrderStatus.REFUND_MANUAL_REQUESTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrderStatus.CANCELLED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrderStatus.PAYMENT_FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrderStatus.PRODUCT_UNAVAILABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.PAYMENT_PARTIALLY_FAILED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J;\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"kl/g$b", "Lcom/bumptech/glide/request/f;", "Landroid/graphics/drawable/Drawable;", "Lwg/q;", "e", C4Constants.LogDomain.DEFAULT, "model", "Lmh/i;", "target", C4Constants.LogDomain.DEFAULT, "isFirstResource", "onLoadFailed", "(Lwg/q;Ljava/lang/Object;Lmh/i;Z)Z", "resource", "Lug/a;", "dataSource", "c", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lmh/i;Lug/a;Z)Z", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements com.bumptech.glide.request.f<Drawable> {
        final /* synthetic */ int a;
        final /* synthetic */ ImageView b;
        final /* synthetic */ String c;

        b(int i, ImageView imageView, String str) {
            this.a = i;
            this.b = imageView;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(ImageView imageView, String str, int i) {
            g.m(imageView, str, i - 1);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(Drawable resource, Object model, i<Drawable> target, ug.a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            return false;
        }

        public boolean onLoadFailed(q e, Object model, i<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            final int i = this.a;
            if (i <= 0) {
                return false;
            }
            final ImageView imageView = this.b;
            final String str = this.c;
            imageView.postDelayed(new Runnable() { // from class: kl.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.b(imageView, str, i);
                }
            }, 1000L);
            return false;
        }
    }

    public static final String d(bl.a aVar, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String value = aVar.getValue();
        if (map == null) {
            return value;
        }
        String strReplace$default = value;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:103:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:106:0x043c  */
    /* JADX WARN: Code duplicated, block: B:107:0x043e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0444  */
    /* JADX WARN: Code duplicated, block: B:113:0x0486  */
    /* JADX WARN: Code duplicated, block: B:115:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:119:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:127:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:131:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:135:0x0526 A[LOOP:0: B:133:0x0520->B:135:0x0526, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x056b A[LOOP:1: B:137:0x0565->B:139:0x056b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x030b  */
    /* JADX WARN: Code duplicated, block: B:57:0x030d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0317  */
    /* JADX WARN: Code duplicated, block: B:63:0x0326  */
    /* JADX WARN: Code duplicated, block: B:65:0x034c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0365  */
    /* JADX WARN: Code duplicated, block: B:80:0x0380  */
    /* JADX WARN: Code duplicated, block: B:81:0x0382  */
    /* JADX WARN: Code duplicated, block: B:84:0x038f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0391  */
    /* JADX WARN: Code duplicated, block: B:88:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:95:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:96:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x03e5  */
    public static final void e(gl.f fVar, final OrderDetailModel orderDetailModel, RecyclerView.h<?> hVar, sl.a aVar, boolean z, final MaintenanceDomain maintenanceDomain, final AnalyticsTracker analyticsTracker) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        Object obj;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        int i3;
        int i4;
        boolean z5;
        boolean zIsEmpty;
        int i5;
        int i6;
        boolean zIsEmpty2;
        int i7;
        boolean z6;
        int i8;
        Iterator<T> it;
        CharSequence text;
        String qrCodeUrl;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(orderDetailModel, "order");
        Intrinsics.checkNotNullParameter(hVar, "basketItemAdapter");
        Intrinsics.checkNotNullParameter(aVar, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        LinearLayout linearLayout = fVar.V;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "vlContainer");
        ViewKt.visible(linearLayout);
        LinearLayout linearLayout2 = fVar.w;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "orderStatusContainer");
        s(linearLayout2, bl.a.GENERAL_CON_ORDER_STATUS, null, 2, null);
        TextView textView = fVar.P;
        textView.setContentDescription(bl.a.GENERAL_CON_ORDER_STATUS_LBL_STATUS.getValue());
        textView.setImportantForAccessibility(1);
        TextView textView2 = fVar.N;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvNotification");
        s(textView2, bl.a.GENERAL_CON_ORDER_STATUS_LBL_STATUS_DESCR, null, 2, null);
        ImageView imageView = fVar.j;
        Intrinsics.checkNotNullExpressionValue(imageView, "imgStatus");
        s(imageView, bl.a.GENERAL_CON_ORDER_STATUS_IMG_STATUS, null, 2, null);
        LinearLayout linearLayout3 = fVar.B;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "qrCodeContainer");
        s(linearLayout3, bl.a.GENERAL_CON_REDEMPTION, null, 2, null);
        ImageView imageView2 = fVar.A;
        Intrinsics.checkNotNullExpressionValue(imageView2, "qrCode");
        s(imageView2, bl.a.GENERAL_CON_REDEMPTION_IMG_QR, null, 2, null);
        TextView textView3 = fVar.I;
        Intrinsics.checkNotNullExpressionValue(textView3, "qrCodeValidDateTime");
        bl.a aVar2 = bl.a.GENERAL_CON_REDEMPTION_LBL_VALID_TILL;
        s(textView3, aVar2, null, 2, null);
        TextView textView4 = fVar.I;
        Intrinsics.checkNotNullExpressionValue(textView4, "qrCodeValidDateTime");
        s(textView4, aVar2, null, 2, null);
        LinearLayout linearLayout4 = fVar.H;
        Intrinsics.checkNotNullExpressionValue(linearLayout4, "qrCodePanelTitleSubtitleContainer");
        s(linearLayout4, bl.a.GENERAL_CON_REDEMPTION_LBL_LOCATION, null, 2, null);
        LinearLayout linearLayout5 = fVar.x;
        Intrinsics.checkNotNullExpressionValue(linearLayout5, "orderSummaryContainer");
        s(linearLayout5, bl.a.GENERAL_CON_ORDER_SUMMARY, null, 2, null);
        LinearLayout linearLayout6 = fVar.y;
        Intrinsics.checkNotNullExpressionValue(linearLayout6, "orderSummaryTitleContainer");
        s(linearLayout6, bl.a.GENERAL_CON_ORDER_SUMMARY_LBL_SUMMARY, null, 2, null);
        TextView textView5 = fVar.O;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvOrderCount");
        s(textView5, bl.a.GENERAL_CON_ORDER_SUMMARY_LBL_ITEMS, null, 2, null);
        LinearLayout linearLayout7 = fVar.k;
        Intrinsics.checkNotNullExpressionValue(linearLayout7, "importantNoteContainer");
        s(linearLayout7, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES, null, 2, null);
        TextView textView6 = fVar.n;
        Intrinsics.checkNotNullExpressionValue(textView6, "importantNoteTitle");
        s(textView6, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_LBL_IMPORTANT_NOTES, null, 2, null);
        TextView textView7 = fVar.l;
        Intrinsics.checkNotNullExpressionValue(textView7, "importantNoteContent");
        s(textView7, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_LBL_IMPORTANT_NOTES_VALUE, null, 2, null);
        HKDLToolbar hKDLToolbar = fVar.L;
        Context context = fVar.L.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize(context, "page_header.title.order_detail.text"), false, null, 6, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(bl.a.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(bl.a.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView8 = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(bl.a.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView8.setImportantForAccessibility(1);
        Context context2 = fVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strLocalize = ViewKt.localize(context2, "page_detail.label.hkd.text");
        LabelContentView labelContentView = fVar.v;
        OrderProduct orderProduct = (OrderProduct) CollectionsKt.firstOrNull(orderDetailModel.m());
        String str3 = "page_detail.label.item_label.text";
        if (orderProduct == null || !orderProduct.getIsProjectRalph()) {
            int itemCount = orderDetailModel.getItemCount();
            Context context3 = fVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            str = str3;
            str2 = itemCount + " " + ViewKt.localize(context3, str3) + " | " + strLocalize + orderDetailModel.getPrice();
        } else {
            str = "page_detail.label.item_label.text";
            if (Intrinsics.areEqual(StringsKt.toDoubleOrNull(orderDetailModel.getPrice()), 0.0d)) {
                int itemCount2 = orderDetailModel.getItemCount();
                Context context4 = fVar.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                str2 = itemCount2 + " " + ViewKt.localize(context4, str);
            } else {
                str3 = str;
                int itemCount3 = orderDetailModel.getItemCount();
                Context context5 = fVar.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                str = str3;
                str2 = itemCount3 + " " + ViewKt.localize(context5, str3) + " | " + strLocalize + orderDetailModel.getPrice();
            }
        }
        String str4 = str2;
        int i9 = j70.c.hyperion_slate_900;
        int i10 = R.dimen.font_size_14;
        int i11 = R.font.inspiretwdc_heavy;
        labelContentView.bind(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_STATUS_LBL_DATE.getValue(), bl.a.GENERAL_CON_ORDER_STATUS_LBL_PRICE.getValue(), (Function0) null, v(orderDetailModel.getCreatedDatetime()), (Drawable) null, i10, i11, i9, 0.4f, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, str4, i10, i11, i9, 0, 277545, (DefaultConstructorMarker) null));
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Integer.valueOf(h4.h.d(labelContentView.getResources(), j70.c.hyperion_cool_gray_000, (Resources.Theme) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num = (Integer) obj2;
        if (num != null) {
            labelContentView.setBackgroundColor(num.intValue());
            Unit unit = Unit.INSTANCE;
        }
        int quantity = 0;
        switch (a.a[orderDetailModel.getStatus().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z2 = false;
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                z2 = true;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ImageView imageView3 = fVar.j;
        Intrinsics.checkNotNullExpressionValue(imageView3, "imgStatus");
        imageView3.setVisibility(z2 ? 0 : 8);
        OrderStatus status = orderDetailModel.getStatus();
        Context context6 = fVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        Drawable drawableC = dl.h.c(status, context6);
        if (drawableC != null) {
            fVar.j.setImageDrawable(drawableC);
        }
        TextView textView9 = fVar.P;
        OrderStatus status2 = orderDetailModel.getStatus();
        Context context7 = fVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        textView9.setText(dl.h.f(status2, context7));
        textView9.setTextColor(androidx.core.content.a.getColor(textView9.getContext(), dl.h.e(orderDetailModel.getStatus())));
        sl.a.C0160a c0160a = sl.a.C0160a.b;
        if (Intrinsics.areEqual(aVar, c0160a)) {
            if (orderDetailModel.getDisclaimerDisplayModel() != null && dl.h.d(orderDetailModel.getStatus())) {
                z3 = true;
            }
            NoticeBar noticeBar = fVar.t;
            Intrinsics.checkNotNullExpressionValue(noticeBar, "orderDisclaimer");
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            noticeBar.setVisibility(i);
            View view = fVar.u;
            Intrinsics.checkNotNullExpressionValue(view, "orderDisclaimerDivider");
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            if (orderDetailModel.getDisclaimerDisplayModel() != null) {
                fVar.t.bind(orderDetailModel.getDisclaimerDisplayModel());
            }
            if (Intrinsics.areEqual(aVar, c0160a)) {
                fVar.I.setText(orderDetailModel.getQrCodeValidTill());
                fVar.G.setText(orderDetailModel.getQrCodePanelTitle());
                fVar.F.setText(orderDetailModel.getQrCodePanelSubtitle());
                ImageView imageView4 = fVar.A;
                Intrinsics.checkNotNullExpressionValue(imageView4, "qrCode");
                qrCodeUrl = orderDetailModel.getQrCodeUrl();
                if (qrCodeUrl == null) {
                    qrCodeUrl = C4Constants.LogDomain.DEFAULT;
                }
                n(imageView4, qrCodeUrl, 0, 4, null);
                if (orderDetailModel.getQrCodeUrl() == null && orderDetailModel.getStatus() == OrderStatus.SUCCESS) {
                    z4 = true;
                }
                CardView cardView = fVar.E;
                Intrinsics.checkNotNullExpressionValue(cardView, "qrCodePanelContainer");
                if (z4) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                cardView.setVisibility(i3);
                View view2 = fVar.C;
                Intrinsics.checkNotNullExpressionValue(view2, "qrCodeDivider");
                if (z4) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                view2.setVisibility(i4);
                fVar.c.bind(orderDetailModel.getAmountCalColumnDisplayModel());
                fVar.U.bind(orderDetailModel.getUserInfoColumnDisplayModel());
                if (orderDetailModel.c().isEmpty() || !orderDetailModel.x().isEmpty()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zIsEmpty = orderDetailModel.c().isEmpty();
                View view3 = fVar.z;
                Intrinsics.checkNotNullExpressionValue(view3, "policyDivider");
                if (z5) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                view3.setVisibility(i5);
                TextIconButton textIconButton = fVar.f;
                Intrinsics.checkNotNullExpressionValue(textIconButton, "cancelPolicy");
                if (zIsEmpty) {
                    i6 = 8;
                } else {
                    i6 = 0;
                }
                textIconButton.setVisibility(i6);
                if (!zIsEmpty) {
                    final TextIconButton textIconButton2 = fVar.f;
                    textIconButton2.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_CANCEL_POLICY.getValue(), 0, orderDetailModel.getCancelPolicyTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getCancelPolicyIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                    textIconButton2.setOnClickListener(new View.OnClickListener() { // from class: kl.e
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view4) {
                            g.f(textIconButton2, orderDetailModel, maintenanceDomain, analyticsTracker, view4);
                        }
                    });
                }
                zIsEmpty2 = orderDetailModel.x().isEmpty();
                TextIconButton textIconButton3 = fVar.K;
                Intrinsics.checkNotNullExpressionValue(textIconButton3, "tnc");
                if (zIsEmpty2) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
                textIconButton3.setVisibility(i7);
                if (!zIsEmpty2) {
                    final TextIconButton textIconButton4 = fVar.K;
                    textIconButton4.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_TNC.getValue(), 0, orderDetailModel.getTncTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getTncIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                    textIconButton4.setOnClickListener(new View.OnClickListener() { // from class: kl.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view4) {
                            g.g(textIconButton4, orderDetailModel, maintenanceDomain, analyticsTracker, view4);
                        }
                    });
                }
                if (Intrinsics.areEqual(aVar, c0160a)) {
                    fVar.n.setText(orderDetailModel.getImportantNoteTitle());
                    fVar.l.setText(orderDetailModel.getImportantNoteContent());
                    text = fVar.n.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (!StringsKt.isBlank(text)) {
                        CharSequence text2 = fVar.l.getText();
                        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                        z6 = StringsKt.isBlank(text2) ? false : true;
                    }
                    View view4 = fVar.m;
                    Intrinsics.checkNotNullExpressionValue(view4, "importantNoteDivider");
                    if (z6) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    view4.setVisibility(i8);
                    LinearLayout linearLayout8 = fVar.k;
                    Intrinsics.checkNotNullExpressionValue(linearLayout8, "importantNoteContainer");
                    linearLayout8.setVisibility(z6 ? 0 : 8);
                    TextView textView10 = fVar.N;
                    OrderStatus status3 = orderDetailModel.getStatus();
                    Context context8 = fVar.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    Pair pair = TuplesKt.to(textView10, dl.h.b(status3, context8, orderDetailModel));
                    TextView textView11 = fVar.T;
                    Context context9 = textView11.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    Pair pair2 = TuplesKt.to(textView11, ViewKt.localize(context9, "order_summary.title.ordersummary.text"));
                    TextView textView12 = fVar.O;
                    it = orderDetailModel.m().iterator();
                    while (it.hasNext()) {
                        quantity += ((OrderProduct) it.next()).getQuantity();
                    }
                    Context context10 = fVar.O.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    for (Pair pair3 : CollectionsKt.listOf(new Pair[]{pair, pair2, TuplesKt.to(textView12, quantity + " " + ViewKt.localize(context10, str))})) {
                        Object objComponent1 = pair3.component1();
                        Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                        ((TextView) objComponent1).setText((CharSequence) pair3.component2());
                    }
                    fVar.J.setAdapter(hVar);
                }
                if (!Intrinsics.areEqual(aVar, sl.a.c.b) && !Intrinsics.areEqual(aVar, sl.a.b.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                View view5 = fVar.m;
                Intrinsics.checkNotNullExpressionValue(view5, "importantNoteDivider");
                if (z6) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                view5.setVisibility(i8);
                LinearLayout linearLayout9 = fVar.k;
                Intrinsics.checkNotNullExpressionValue(linearLayout9, "importantNoteContainer");
                linearLayout9.setVisibility(z6 ? 0 : 8);
                TextView textView13 = fVar.N;
                OrderStatus status4 = orderDetailModel.getStatus();
                Context context11 = fVar.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                Pair pair4 = TuplesKt.to(textView13, dl.h.b(status4, context11, orderDetailModel));
                TextView textView14 = fVar.T;
                Context context12 = textView14.getContext();
                Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                Pair pair5 = TuplesKt.to(textView14, ViewKt.localize(context12, "order_summary.title.ordersummary.text"));
                TextView textView15 = fVar.O;
                it = orderDetailModel.m().iterator();
                while (it.hasNext()) {
                    quantity += ((OrderProduct) it.next()).getQuantity();
                }
                Context context13 = fVar.O.getContext();
                Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                while (r0.hasNext()) {
                    Object objComponent2 = pair3.component1();
                    Intrinsics.checkNotNullExpressionValue(objComponent2, "component1(...)");
                    ((TextView) objComponent2).setText((CharSequence) pair3.component2());
                }
                fVar.J.setAdapter(hVar);
            }
            if (!Intrinsics.areEqual(aVar, sl.a.c.b) && !Intrinsics.areEqual(aVar, sl.a.b.b)) {
                throw new NoWhenBranchMatchedException();
            }
            z4 = false;
            CardView cardView2 = fVar.E;
            Intrinsics.checkNotNullExpressionValue(cardView2, "qrCodePanelContainer");
            if (z4) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            cardView2.setVisibility(i3);
            View view6 = fVar.C;
            Intrinsics.checkNotNullExpressionValue(view6, "qrCodeDivider");
            if (z4) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            view6.setVisibility(i4);
            fVar.c.bind(orderDetailModel.getAmountCalColumnDisplayModel());
            fVar.U.bind(orderDetailModel.getUserInfoColumnDisplayModel());
            if (orderDetailModel.c().isEmpty()) {
                z5 = true;
            } else {
                z5 = true;
            }
            zIsEmpty = orderDetailModel.c().isEmpty();
            View view7 = fVar.z;
            Intrinsics.checkNotNullExpressionValue(view7, "policyDivider");
            if (z5) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            view7.setVisibility(i5);
            TextIconButton textIconButton5 = fVar.f;
            Intrinsics.checkNotNullExpressionValue(textIconButton5, "cancelPolicy");
            if (zIsEmpty) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            textIconButton5.setVisibility(i6);
            if (!zIsEmpty) {
                final TextIconButton textIconButton6 = fVar.f;
                textIconButton6.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_CANCEL_POLICY.getValue(), 0, orderDetailModel.getCancelPolicyTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getCancelPolicyIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                textIconButton6.setOnClickListener(new View.OnClickListener() { // from class: kl.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view8) {
                        g.f(textIconButton6, orderDetailModel, maintenanceDomain, analyticsTracker, view8);
                    }
                });
            }
            zIsEmpty2 = orderDetailModel.x().isEmpty();
            TextIconButton textIconButton7 = fVar.K;
            Intrinsics.checkNotNullExpressionValue(textIconButton7, "tnc");
            if (zIsEmpty2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            textIconButton7.setVisibility(i7);
            if (!zIsEmpty2) {
                final TextIconButton textIconButton8 = fVar.K;
                textIconButton8.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_TNC.getValue(), 0, orderDetailModel.getTncTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getTncIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                textIconButton8.setOnClickListener(new View.OnClickListener() { // from class: kl.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view8) {
                        g.g(textIconButton8, orderDetailModel, maintenanceDomain, analyticsTracker, view8);
                    }
                });
            }
            if (Intrinsics.areEqual(aVar, c0160a)) {
                fVar.n.setText(orderDetailModel.getImportantNoteTitle());
                fVar.l.setText(orderDetailModel.getImportantNoteContent());
                text = fVar.n.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (!StringsKt.isBlank(text)) {
                    CharSequence text3 = fVar.l.getText();
                    Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                    if (StringsKt.isBlank(text3)) {
                    }
                }
                View view8 = fVar.m;
                Intrinsics.checkNotNullExpressionValue(view8, "importantNoteDivider");
                if (z6) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                view8.setVisibility(i8);
                LinearLayout linearLayout10 = fVar.k;
                Intrinsics.checkNotNullExpressionValue(linearLayout10, "importantNoteContainer");
                linearLayout10.setVisibility(z6 ? 0 : 8);
                TextView textView16 = fVar.N;
                OrderStatus status5 = orderDetailModel.getStatus();
                Context context14 = fVar.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
                Pair pair6 = TuplesKt.to(textView16, dl.h.b(status5, context14, orderDetailModel));
                TextView textView17 = fVar.T;
                Context context15 = textView17.getContext();
                Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                Pair pair7 = TuplesKt.to(textView17, ViewKt.localize(context15, "order_summary.title.ordersummary.text"));
                TextView textView18 = fVar.O;
                it = orderDetailModel.m().iterator();
                while (it.hasNext()) {
                    quantity += ((OrderProduct) it.next()).getQuantity();
                }
                Context context16 = fVar.O.getContext();
                Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
                while (r0.hasNext()) {
                    Object objComponent3 = pair3.component1();
                    Intrinsics.checkNotNullExpressionValue(objComponent3, "component1(...)");
                    ((TextView) objComponent3).setText((CharSequence) pair3.component2());
                }
                fVar.J.setAdapter(hVar);
            }
            if (!Intrinsics.areEqual(aVar, sl.a.c.b)) {
                throw new NoWhenBranchMatchedException();
            }
            View view9 = fVar.m;
            Intrinsics.checkNotNullExpressionValue(view9, "importantNoteDivider");
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            view9.setVisibility(i8);
            LinearLayout linearLayout11 = fVar.k;
            Intrinsics.checkNotNullExpressionValue(linearLayout11, "importantNoteContainer");
            linearLayout11.setVisibility(z6 ? 0 : 8);
            TextView textView19 = fVar.N;
            OrderStatus status6 = orderDetailModel.getStatus();
            Context context17 = fVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
            Pair pair8 = TuplesKt.to(textView19, dl.h.b(status6, context17, orderDetailModel));
            TextView textView110 = fVar.T;
            Context context18 = textView110.getContext();
            Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
            Pair pair9 = TuplesKt.to(textView110, ViewKt.localize(context18, "order_summary.title.ordersummary.text"));
            TextView textView111 = fVar.O;
            it = orderDetailModel.m().iterator();
            while (it.hasNext()) {
                quantity += ((OrderProduct) it.next()).getQuantity();
            }
            Context context19 = fVar.O.getContext();
            Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
            while (r0.hasNext()) {
                Object objComponent4 = pair3.component1();
                Intrinsics.checkNotNullExpressionValue(objComponent4, "component1(...)");
                ((TextView) objComponent4).setText((CharSequence) pair3.component2());
            }
            fVar.J.setAdapter(hVar);
        }
        if (!Intrinsics.areEqual(aVar, sl.a.c.b) && !Intrinsics.areEqual(aVar, sl.a.b.b)) {
            throw new NoWhenBranchMatchedException();
        }
        z3 = false;
        NoticeBar noticeBar2 = fVar.t;
        Intrinsics.checkNotNullExpressionValue(noticeBar2, "orderDisclaimer");
        if (z3) {
            i = 0;
        } else {
            i = 8;
        }
        noticeBar2.setVisibility(i);
        View view10 = fVar.u;
        Intrinsics.checkNotNullExpressionValue(view10, "orderDisclaimerDivider");
        if (z3) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view10.setVisibility(i2);
        if (orderDetailModel.getDisclaimerDisplayModel() != null) {
            fVar.t.bind(orderDetailModel.getDisclaimerDisplayModel());
        }
        if (Intrinsics.areEqual(aVar, c0160a)) {
            fVar.I.setText(orderDetailModel.getQrCodeValidTill());
            fVar.G.setText(orderDetailModel.getQrCodePanelTitle());
            fVar.F.setText(orderDetailModel.getQrCodePanelSubtitle());
            ImageView imageView5 = fVar.A;
            Intrinsics.checkNotNullExpressionValue(imageView5, "qrCode");
            qrCodeUrl = orderDetailModel.getQrCodeUrl();
            if (qrCodeUrl == null) {
                qrCodeUrl = C4Constants.LogDomain.DEFAULT;
            }
            n(imageView5, qrCodeUrl, 0, 4, null);
            if (orderDetailModel.getQrCodeUrl() == null) {
            }
            CardView cardView3 = fVar.E;
            Intrinsics.checkNotNullExpressionValue(cardView3, "qrCodePanelContainer");
            if (z4) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            cardView3.setVisibility(i3);
            View view11 = fVar.C;
            Intrinsics.checkNotNullExpressionValue(view11, "qrCodeDivider");
            if (z4) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            view11.setVisibility(i4);
            fVar.c.bind(orderDetailModel.getAmountCalColumnDisplayModel());
            fVar.U.bind(orderDetailModel.getUserInfoColumnDisplayModel());
            if (orderDetailModel.c().isEmpty()) {
                z5 = true;
            } else {
                z5 = true;
            }
            zIsEmpty = orderDetailModel.c().isEmpty();
            View view12 = fVar.z;
            Intrinsics.checkNotNullExpressionValue(view12, "policyDivider");
            if (z5) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            view12.setVisibility(i5);
            TextIconButton textIconButton9 = fVar.f;
            Intrinsics.checkNotNullExpressionValue(textIconButton9, "cancelPolicy");
            if (zIsEmpty) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            textIconButton9.setVisibility(i6);
            if (!zIsEmpty) {
                final TextIconButton textIconButton10 = fVar.f;
                textIconButton10.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_CANCEL_POLICY.getValue(), 0, orderDetailModel.getCancelPolicyTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getCancelPolicyIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                textIconButton10.setOnClickListener(new View.OnClickListener() { // from class: kl.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view13) {
                        g.f(textIconButton10, orderDetailModel, maintenanceDomain, analyticsTracker, view13);
                    }
                });
            }
            zIsEmpty2 = orderDetailModel.x().isEmpty();
            TextIconButton textIconButton11 = fVar.K;
            Intrinsics.checkNotNullExpressionValue(textIconButton11, "tnc");
            if (zIsEmpty2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            textIconButton11.setVisibility(i7);
            if (!zIsEmpty2) {
                final TextIconButton textIconButton12 = fVar.K;
                textIconButton12.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_TNC.getValue(), 0, orderDetailModel.getTncTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getTncIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
                textIconButton12.setOnClickListener(new View.OnClickListener() { // from class: kl.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view13) {
                        g.g(textIconButton12, orderDetailModel, maintenanceDomain, analyticsTracker, view13);
                    }
                });
            }
            if (Intrinsics.areEqual(aVar, c0160a)) {
                fVar.n.setText(orderDetailModel.getImportantNoteTitle());
                fVar.l.setText(orderDetailModel.getImportantNoteContent());
                text = fVar.n.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (!StringsKt.isBlank(text)) {
                    CharSequence text4 = fVar.l.getText();
                    Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                    if (StringsKt.isBlank(text4)) {
                    }
                }
                View view13 = fVar.m;
                Intrinsics.checkNotNullExpressionValue(view13, "importantNoteDivider");
                if (z6) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                view13.setVisibility(i8);
                LinearLayout linearLayout12 = fVar.k;
                Intrinsics.checkNotNullExpressionValue(linearLayout12, "importantNoteContainer");
                linearLayout12.setVisibility(z6 ? 0 : 8);
                TextView textView112 = fVar.N;
                OrderStatus status7 = orderDetailModel.getStatus();
                Context context110 = fVar.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context110, "getContext(...)");
                Pair pair10 = TuplesKt.to(textView112, dl.h.b(status7, context110, orderDetailModel));
                TextView textView113 = fVar.T;
                Context context111 = textView113.getContext();
                Intrinsics.checkNotNullExpressionValue(context111, "getContext(...)");
                Pair pair11 = TuplesKt.to(textView113, ViewKt.localize(context111, "order_summary.title.ordersummary.text"));
                TextView textView114 = fVar.O;
                it = orderDetailModel.m().iterator();
                while (it.hasNext()) {
                    quantity += ((OrderProduct) it.next()).getQuantity();
                }
                Context context112 = fVar.O.getContext();
                Intrinsics.checkNotNullExpressionValue(context112, "getContext(...)");
                while (r0.hasNext()) {
                    Object objComponent5 = pair3.component1();
                    Intrinsics.checkNotNullExpressionValue(objComponent5, "component1(...)");
                    ((TextView) objComponent5).setText((CharSequence) pair3.component2());
                }
                fVar.J.setAdapter(hVar);
            }
            if (!Intrinsics.areEqual(aVar, sl.a.c.b)) {
                throw new NoWhenBranchMatchedException();
            }
            View view14 = fVar.m;
            Intrinsics.checkNotNullExpressionValue(view14, "importantNoteDivider");
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            view14.setVisibility(i8);
            LinearLayout linearLayout13 = fVar.k;
            Intrinsics.checkNotNullExpressionValue(linearLayout13, "importantNoteContainer");
            linearLayout13.setVisibility(z6 ? 0 : 8);
            TextView textView115 = fVar.N;
            OrderStatus status8 = orderDetailModel.getStatus();
            Context context113 = fVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context113, "getContext(...)");
            Pair pair12 = TuplesKt.to(textView115, dl.h.b(status8, context113, orderDetailModel));
            TextView textView116 = fVar.T;
            Context context114 = textView116.getContext();
            Intrinsics.checkNotNullExpressionValue(context114, "getContext(...)");
            Pair pair13 = TuplesKt.to(textView116, ViewKt.localize(context114, "order_summary.title.ordersummary.text"));
            TextView textView117 = fVar.O;
            it = orderDetailModel.m().iterator();
            while (it.hasNext()) {
                quantity += ((OrderProduct) it.next()).getQuantity();
            }
            Context context115 = fVar.O.getContext();
            Intrinsics.checkNotNullExpressionValue(context115, "getContext(...)");
            while (r0.hasNext()) {
                Object objComponent6 = pair3.component1();
                Intrinsics.checkNotNullExpressionValue(objComponent6, "component1(...)");
                ((TextView) objComponent6).setText((CharSequence) pair3.component2());
            }
            fVar.J.setAdapter(hVar);
        }
        if (!Intrinsics.areEqual(aVar, sl.a.c.b)) {
            throw new NoWhenBranchMatchedException();
        }
        z4 = false;
        CardView cardView4 = fVar.E;
        Intrinsics.checkNotNullExpressionValue(cardView4, "qrCodePanelContainer");
        if (z4) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        cardView4.setVisibility(i3);
        View view15 = fVar.C;
        Intrinsics.checkNotNullExpressionValue(view15, "qrCodeDivider");
        if (z4) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        view15.setVisibility(i4);
        fVar.c.bind(orderDetailModel.getAmountCalColumnDisplayModel());
        fVar.U.bind(orderDetailModel.getUserInfoColumnDisplayModel());
        if (orderDetailModel.c().isEmpty()) {
            z5 = true;
        } else {
            z5 = true;
        }
        zIsEmpty = orderDetailModel.c().isEmpty();
        View view16 = fVar.z;
        Intrinsics.checkNotNullExpressionValue(view16, "policyDivider");
        if (z5) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        view16.setVisibility(i5);
        TextIconButton textIconButton13 = fVar.f;
        Intrinsics.checkNotNullExpressionValue(textIconButton13, "cancelPolicy");
        if (zIsEmpty) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textIconButton13.setVisibility(i6);
        if (!zIsEmpty) {
            final TextIconButton textIconButton14 = fVar.f;
            textIconButton14.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_CANCEL_POLICY.getValue(), 0, orderDetailModel.getCancelPolicyTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getCancelPolicyIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
            textIconButton14.setOnClickListener(new View.OnClickListener() { // from class: kl.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view17) {
                    g.f(textIconButton14, orderDetailModel, maintenanceDomain, analyticsTracker, view17);
                }
            });
        }
        zIsEmpty2 = orderDetailModel.x().isEmpty();
        TextIconButton textIconButton15 = fVar.K;
        Intrinsics.checkNotNullExpressionValue(textIconButton15, "tnc");
        if (zIsEmpty2) {
            i7 = 0;
        } else {
            i7 = 8;
        }
        textIconButton15.setVisibility(i7);
        if (!zIsEmpty2) {
            final TextIconButton textIconButton16 = fVar.K;
            textIconButton16.bind(new TextIconButtonDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_NOTES_BTN_TNC.getValue(), 0, orderDetailModel.getTncTitle(), (Drawable) null, 0, 0, 0, 0, 0, orderDetailModel.getTncIcon(), 0, 0, 0, 15349, (DefaultConstructorMarker) null));
            textIconButton16.setOnClickListener(new View.OnClickListener() { // from class: kl.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view17) {
                    g.g(textIconButton16, orderDetailModel, maintenanceDomain, analyticsTracker, view17);
                }
            });
        }
        if (Intrinsics.areEqual(aVar, c0160a)) {
            fVar.n.setText(orderDetailModel.getImportantNoteTitle());
            fVar.l.setText(orderDetailModel.getImportantNoteContent());
            text = fVar.n.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (!StringsKt.isBlank(text)) {
                CharSequence text5 = fVar.l.getText();
                Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                if (StringsKt.isBlank(text5)) {
                }
            }
            View view17 = fVar.m;
            Intrinsics.checkNotNullExpressionValue(view17, "importantNoteDivider");
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            view17.setVisibility(i8);
            LinearLayout linearLayout14 = fVar.k;
            Intrinsics.checkNotNullExpressionValue(linearLayout14, "importantNoteContainer");
            linearLayout14.setVisibility(z6 ? 0 : 8);
            TextView textView118 = fVar.N;
            OrderStatus status9 = orderDetailModel.getStatus();
            Context context116 = fVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context116, "getContext(...)");
            Pair pair14 = TuplesKt.to(textView118, dl.h.b(status9, context116, orderDetailModel));
            TextView textView119 = fVar.T;
            Context context117 = textView119.getContext();
            Intrinsics.checkNotNullExpressionValue(context117, "getContext(...)");
            Pair pair15 = TuplesKt.to(textView119, ViewKt.localize(context117, "order_summary.title.ordersummary.text"));
            TextView textView1110 = fVar.O;
            it = orderDetailModel.m().iterator();
            while (it.hasNext()) {
                quantity += ((OrderProduct) it.next()).getQuantity();
            }
            Context context118 = fVar.O.getContext();
            Intrinsics.checkNotNullExpressionValue(context118, "getContext(...)");
            while (r0.hasNext()) {
                Object objComponent7 = pair3.component1();
                Intrinsics.checkNotNullExpressionValue(objComponent7, "component1(...)");
                ((TextView) objComponent7).setText((CharSequence) pair3.component2());
            }
            fVar.J.setAdapter(hVar);
        }
        if (!Intrinsics.areEqual(aVar, sl.a.c.b)) {
            throw new NoWhenBranchMatchedException();
        }
        View view18 = fVar.m;
        Intrinsics.checkNotNullExpressionValue(view18, "importantNoteDivider");
        if (z6) {
            i8 = 0;
        } else {
            i8 = 8;
        }
        view18.setVisibility(i8);
        LinearLayout linearLayout15 = fVar.k;
        Intrinsics.checkNotNullExpressionValue(linearLayout15, "importantNoteContainer");
        linearLayout15.setVisibility(z6 ? 0 : 8);
        TextView textView1111 = fVar.N;
        OrderStatus status10 = orderDetailModel.getStatus();
        Context context119 = fVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context119, "getContext(...)");
        Pair pair16 = TuplesKt.to(textView1111, dl.h.b(status10, context119, orderDetailModel));
        TextView textView1112 = fVar.T;
        Context context1110 = textView1112.getContext();
        Intrinsics.checkNotNullExpressionValue(context1110, "getContext(...)");
        Pair pair17 = TuplesKt.to(textView1112, ViewKt.localize(context1110, "order_summary.title.ordersummary.text"));
        TextView textView1113 = fVar.O;
        it = orderDetailModel.m().iterator();
        while (it.hasNext()) {
            quantity += ((OrderProduct) it.next()).getQuantity();
        }
        Context context1111 = fVar.O.getContext();
        Intrinsics.checkNotNullExpressionValue(context1111, "getContext(...)");
        while (r0.hasNext()) {
            Object objComponent8 = pair3.component1();
            Intrinsics.checkNotNullExpressionValue(objComponent8, "component1(...)");
            ((TextView) objComponent8).setText((CharSequence) pair3.component2());
        }
        fVar.J.setAdapter(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(TextIconButton textIconButton, OrderDetailModel orderDetailModel, MaintenanceDomain maintenanceDomain, AnalyticsTracker analyticsTracker, View view) {
        Intrinsics.checkNotNull(textIconButton);
        n0 n0VarA = v2.a(textIconButton);
        com.disney.hkdlfulfillment.view.order.detail.c.b bVarB = com.disney.hkdlfulfillment.view.order.detail.c.b(TextIconListFragment.INSTANCE.getTitleContentArgValue(orderDetailModel.c()), orderDetailModel.getCancelPolicyPageTitle(), maintenanceDomain != null ? maintenanceDomain.getDomainName() : null);
        Intrinsics.checkNotNullExpressionValue(bVarB, "actionOrderHistoryDetail…TextIconListFragment(...)");
        n0VarA.M(bVarB);
        if (analyticsTracker != null) {
            analyticsTracker.trackAction(null, "cancellationPolicy");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TextIconButton textIconButton, OrderDetailModel orderDetailModel, MaintenanceDomain maintenanceDomain, AnalyticsTracker analyticsTracker, View view) {
        Intrinsics.checkNotNull(textIconButton);
        n0 n0VarA = v2.a(textIconButton);
        com.disney.hkdlfulfillment.view.order.detail.c.b bVarB = com.disney.hkdlfulfillment.view.order.detail.c.b(TextIconListFragment.INSTANCE.getTitleContentArgValue(orderDetailModel.x()), orderDetailModel.getTncPageTitle(), maintenanceDomain != null ? maintenanceDomain.getDomainName() : null);
        Intrinsics.checkNotNullExpressionValue(bVarB, "actionOrderHistoryDetail…TextIconListFragment(...)");
        n0VarA.M(bVarB);
        if (analyticsTracker != null) {
            analyticsTracker.trackAction(null, "termsandConditions");
        }
    }

    public static final String h(Date date) {
        Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
        String str = new SimpleDateFormat("yyyy/MM/dd", Resources.getSystem().getConfiguration().getLocales().get(0)).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String i(Date date) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (date == null) {
                throw new NullPointerException("null date time ");
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Hong_Kong"));
            obj = Result.constructor-impl(simpleDateFormat.format(date));
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            return str == null ? "-" : str;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public static final String j(Date date) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (date == null) {
                throw new NullPointerException("null date time ");
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd h:mm a", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Hong_Kong"));
            obj = Result.constructor-impl(simpleDateFormat.format(date));
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            return str == null ? "-" : str;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public static final String k(Context context, Locale locale, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getText(i).toString();
    }

    public static final String l(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        String str = new SimpleDateFormat("hh:mm a", Resources.getSystem().getConfiguration().getLocales().get(0)).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ImageView imageView, String str, int i) {
        com.bumptech.glide.b.t(imageView.getContext()).n(str).y0(new m[]{new dh.i(), new y(imageView.getContext().getResources().getDimensionPixelSize(j70.d.margin_xxlarge))}).e0(j70.c.white).g(j.a).r0(true).Q0(new b(i, imageView, str)).O0(imageView);
    }

    static /* synthetic */ void n(ImageView imageView, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 3;
        }
        m(imageView, str, i);
    }

    public static final SpannableString o(SpannableString spannableString, Pair<String, ? extends List<? extends Object>>... pairArr) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "styles");
        for (Pair<String, ? extends List<? extends Object>> pair : pairArr) {
            p(spannableString, (String) pair.getFirst(), (List) pair.getSecond());
        }
        return spannableString;
    }

    public static final SpannableString p(SpannableString spannableString, String str, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(list, "spans");
        if (str == null) {
            return spannableString;
        }
        int length = 0;
        while (true) {
            String string = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String str2 = str;
            int iIndexOf$default = StringsKt.indexOf$default(string, str2, length, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return spannableString;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                spannableString.setSpan(it.next(), iIndexOf$default, str2.length() + iIndexOf$default, 33);
            }
            length = iIndexOf$default + str2.length();
            str = str2;
        }
    }

    public static final void q(ViewGroup viewGroup, View... viewArr) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(viewArr, "views");
        viewGroup.removeAllViews();
        for (View view : viewArr) {
            viewGroup.addView(view);
        }
    }

    public static final void r(View view, bl.a aVar, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "const");
        view.setContentDescription(d(aVar, map));
    }

    public static /* synthetic */ void s(View view, bl.a aVar, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        r(view, aVar, map);
    }

    public static final String t(double d, Integer num) {
        String str = String.format("%." + num + "f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String u(Date date, Context context) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        String str = new SimpleDateFormat(k(context, locale, R.string.events_date_format), locale).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String v(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{h(date), l(date)}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
