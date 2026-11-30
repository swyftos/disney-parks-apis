package jl;

import android.graphics.drawable.Drawable;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderDiscount;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.labelcontent.LabelContentListDisplayModel;
import com.disney.hkdluilib.view.noticebar.NoticeBarDisplayModel;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\bG\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u001e\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u000f\u0012\u0006\u0010%\u001a\u00020\u001e\u0012\b\u0010&\u001a\u0004\u0018\u00010 \u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u001e\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u000f\u0012\b\u0010)\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010*\u001a\u0004\u0018\u00010\u001e\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000f\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u00020/2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u00105R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b?\u00105R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u00105R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010<\u001a\u0004\bI\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u00107R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u0010<\u001a\u0004\bN\u00105R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010<\u001a\u0004\bP\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010<\u001a\u0004\bR\u00105R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\bL\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\bV\u00105R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bT\u0010W\u001a\u0004\bH\u0010XR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bJ\u0010[R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\b\\\u00105R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b]\u0010<\u001a\u0004\b^\u00105R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u0010<\u001a\u0004\b_\u00105R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010<\u001a\u0004\b]\u00105R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b^\u0010`\u001a\u0004\b;\u0010aR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bV\u0010`\u001a\u0004\bb\u0010aR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bF\u0010c\u001a\u0004\bd\u0010eR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010<\u001a\u0004\bj\u00105R/\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u000f8\u0006¢\u0006\f\n\u0004\bk\u0010S\u001a\u0004\bk\u0010UR\u0017\u0010%\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bj\u0010c\u001a\u0004\bD\u0010eR\u0019\u0010&\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bd\u0010g\u001a\u0004\b>\u0010iR\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010<\u001a\u0004\bB\u00105R/\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u000f8\u0006¢\u0006\f\n\u0004\bl\u0010S\u001a\u0004\b@\u0010UR\u0019\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bm\u0010c\u001a\u0004\bQ\u0010eR\u0019\u0010*\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bn\u0010c\u001a\u0004\bO\u0010eR\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000f8\u0006¢\u0006\f\n\u0004\bo\u0010S\u001a\u0004\bM\u0010UR\u0017\u0010.\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bp\u0010n\u001a\u0004\bY\u0010qR\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bl\u0010tR\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bu\u0010<\u001a\u0004\bf\u00105¨\u0006v"}, d2 = {"Ljl/f;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "salesChannel", WebPaymentActivity.INTENT_KEY_ORDER_ID, "orderCode", "galaxyOrderId", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "status", "price", C4Constants.LogDomain.DEFAULT, "itemCount", "firstName", "lastName", "email", C4Constants.LogDomain.DEFAULT, "Ljl/h;", "orderItems", "referenceNo", "Ljava/util/Date;", "createdDatetime", "Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "disclaimerDisplayModel", "qrCodeUrl", "qrCodeValidTill", "qrCodePanelTitle", "qrCodePanelSubtitle", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "amountCalColumnDisplayModel", "userInfoColumnDisplayModel", C4Constants.LogDomain.DEFAULT, "tncTitle", "Landroid/graphics/drawable/Drawable;", "tncIcon", "tncPageTitle", "Lkotlin/Triple;", "tncList", "cancelPolicyTitle", "cancelPolicyIcon", "cancelPolicyPageTitle", "cancelPolicyList", "importantNoteTitle", "importantNoteContent", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", "discounts", C4Constants.LogDomain.DEFAULT, "originalPrice", C4Constants.LogDomain.DEFAULT, "isMobileOrder", "storeCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Date;Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;DZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSalesChannel", "b", "l", "c", "getOrderCode", "d", "getGalaxyOrderId", "e", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "u", "()Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "f", "o", "g", "I", "k", "h", "getFirstName", "i", "getLastName", "j", "getEmail", "Ljava/util/List;", "m", "()Ljava/util/List;", "t", "Ljava/util/Date;", "()Ljava/util/Date;", "n", "Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "()Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "r", "p", "s", "q", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "()Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "A", "Ljava/lang/CharSequence;", "z", "()Ljava/lang/CharSequence;", "v", "Landroid/graphics/drawable/Drawable;", "w", "()Landroid/graphics/drawable/Drawable;", "y", "x", "B", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "D", "E", "F", "()D", "G", "Z", "()Z", "H", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderDetailModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final String cancelPolicyPageTitle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final List<Triple<String, String, String>> cancelPolicyList;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final CharSequence importantNoteTitle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private final CharSequence importantNoteContent;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderDiscount> discounts;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private final double originalPrice;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    private final boolean isMobileOrder;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    private final String storeCode;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String salesChannel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String orderCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String galaxyOrderId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final OrderStatus status;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String price;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int itemCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String firstName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String lastName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String email;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final List<OrderProduct> orderItems;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final String referenceNo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final Date createdDatetime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final NoticeBarDisplayModel disclaimerDisplayModel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final String qrCodeUrl;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final String qrCodeValidTill;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String qrCodePanelTitle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final String qrCodePanelSubtitle;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final LabelContentListDisplayModel amountCalColumnDisplayModel;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final LabelContentListDisplayModel userInfoColumnDisplayModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private final CharSequence tncTitle;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private final Drawable tncIcon;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private final String tncPageTitle;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private final List<Triple<String, String, String>> tncList;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private final CharSequence cancelPolicyTitle;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    private final Drawable cancelPolicyIcon;

    public OrderDetailModel(String str, String str2, String str3, String str4, OrderStatus orderStatus, String str5, int i, String str6, String str7, String str8, List<OrderProduct> list, String str9, Date date, NoticeBarDisplayModel noticeBarDisplayModel, String str10, String str11, String str12, String str13, LabelContentListDisplayModel labelContentListDisplayModel, LabelContentListDisplayModel labelContentListDisplayModel2, CharSequence charSequence, Drawable drawable, String str14, List<Triple<String, String, String>> list2, CharSequence charSequence2, Drawable drawable2, String str15, List<Triple<String, String, String>> list3, CharSequence charSequence3, CharSequence charSequence4, List<FulfillmentOrderDiscount> list4, double d, boolean z, String str16) {
        Intrinsics.checkNotNullParameter(str, "salesChannel");
        Intrinsics.checkNotNullParameter(str2, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(orderStatus, "status");
        Intrinsics.checkNotNullParameter(str5, "price");
        Intrinsics.checkNotNullParameter(str6, "firstName");
        Intrinsics.checkNotNullParameter(str7, "lastName");
        Intrinsics.checkNotNullParameter(list, "orderItems");
        Intrinsics.checkNotNullParameter(str9, "referenceNo");
        Intrinsics.checkNotNullParameter(date, "createdDatetime");
        Intrinsics.checkNotNullParameter(labelContentListDisplayModel, "amountCalColumnDisplayModel");
        Intrinsics.checkNotNullParameter(labelContentListDisplayModel2, "userInfoColumnDisplayModel");
        Intrinsics.checkNotNullParameter(charSequence, "tncTitle");
        Intrinsics.checkNotNullParameter(str14, "tncPageTitle");
        Intrinsics.checkNotNullParameter(list2, "tncList");
        Intrinsics.checkNotNullParameter(charSequence2, "cancelPolicyTitle");
        Intrinsics.checkNotNullParameter(str15, "cancelPolicyPageTitle");
        Intrinsics.checkNotNullParameter(list3, "cancelPolicyList");
        Intrinsics.checkNotNullParameter(list4, "discounts");
        this.salesChannel = str;
        this.orderId = str2;
        this.orderCode = str3;
        this.galaxyOrderId = str4;
        this.status = orderStatus;
        this.price = str5;
        this.itemCount = i;
        this.firstName = str6;
        this.lastName = str7;
        this.email = str8;
        this.orderItems = list;
        this.referenceNo = str9;
        this.createdDatetime = date;
        this.disclaimerDisplayModel = noticeBarDisplayModel;
        this.qrCodeUrl = str10;
        this.qrCodeValidTill = str11;
        this.qrCodePanelTitle = str12;
        this.qrCodePanelSubtitle = str13;
        this.amountCalColumnDisplayModel = labelContentListDisplayModel;
        this.userInfoColumnDisplayModel = labelContentListDisplayModel2;
        this.tncTitle = charSequence;
        this.tncIcon = drawable;
        this.tncPageTitle = str14;
        this.tncList = list2;
        this.cancelPolicyTitle = charSequence2;
        this.cancelPolicyIcon = drawable2;
        this.cancelPolicyPageTitle = str15;
        this.cancelPolicyList = list3;
        this.importantNoteTitle = charSequence3;
        this.importantNoteContent = charSequence4;
        this.discounts = list4;
        this.originalPrice = d;
        this.isMobileOrder = z;
        this.storeCode = str16;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final LabelContentListDisplayModel getUserInfoColumnDisplayModel() {
        return this.userInfoColumnDisplayModel;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsMobileOrder() {
        return this.isMobileOrder;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LabelContentListDisplayModel getAmountCalColumnDisplayModel() {
        return this.amountCalColumnDisplayModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Drawable getCancelPolicyIcon() {
        return this.cancelPolicyIcon;
    }

    public final List<Triple<String, String, String>> c() {
        return this.cancelPolicyList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCancelPolicyPageTitle() {
        return this.cancelPolicyPageTitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CharSequence getCancelPolicyTitle() {
        return this.cancelPolicyTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailModel)) {
            return false;
        }
        OrderDetailModel orderDetailModel = (OrderDetailModel) other;
        return Intrinsics.areEqual(this.salesChannel, orderDetailModel.salesChannel) && Intrinsics.areEqual(this.orderId, orderDetailModel.orderId) && Intrinsics.areEqual(this.orderCode, orderDetailModel.orderCode) && Intrinsics.areEqual(this.galaxyOrderId, orderDetailModel.galaxyOrderId) && this.status == orderDetailModel.status && Intrinsics.areEqual(this.price, orderDetailModel.price) && this.itemCount == orderDetailModel.itemCount && Intrinsics.areEqual(this.firstName, orderDetailModel.firstName) && Intrinsics.areEqual(this.lastName, orderDetailModel.lastName) && Intrinsics.areEqual(this.email, orderDetailModel.email) && Intrinsics.areEqual(this.orderItems, orderDetailModel.orderItems) && Intrinsics.areEqual(this.referenceNo, orderDetailModel.referenceNo) && Intrinsics.areEqual(this.createdDatetime, orderDetailModel.createdDatetime) && Intrinsics.areEqual(this.disclaimerDisplayModel, orderDetailModel.disclaimerDisplayModel) && Intrinsics.areEqual(this.qrCodeUrl, orderDetailModel.qrCodeUrl) && Intrinsics.areEqual(this.qrCodeValidTill, orderDetailModel.qrCodeValidTill) && Intrinsics.areEqual(this.qrCodePanelTitle, orderDetailModel.qrCodePanelTitle) && Intrinsics.areEqual(this.qrCodePanelSubtitle, orderDetailModel.qrCodePanelSubtitle) && Intrinsics.areEqual(this.amountCalColumnDisplayModel, orderDetailModel.amountCalColumnDisplayModel) && Intrinsics.areEqual(this.userInfoColumnDisplayModel, orderDetailModel.userInfoColumnDisplayModel) && Intrinsics.areEqual(this.tncTitle, orderDetailModel.tncTitle) && Intrinsics.areEqual(this.tncIcon, orderDetailModel.tncIcon) && Intrinsics.areEqual(this.tncPageTitle, orderDetailModel.tncPageTitle) && Intrinsics.areEqual(this.tncList, orderDetailModel.tncList) && Intrinsics.areEqual(this.cancelPolicyTitle, orderDetailModel.cancelPolicyTitle) && Intrinsics.areEqual(this.cancelPolicyIcon, orderDetailModel.cancelPolicyIcon) && Intrinsics.areEqual(this.cancelPolicyPageTitle, orderDetailModel.cancelPolicyPageTitle) && Intrinsics.areEqual(this.cancelPolicyList, orderDetailModel.cancelPolicyList) && Intrinsics.areEqual(this.importantNoteTitle, orderDetailModel.importantNoteTitle) && Intrinsics.areEqual(this.importantNoteContent, orderDetailModel.importantNoteContent) && Intrinsics.areEqual(this.discounts, orderDetailModel.discounts) && Double.compare(this.originalPrice, orderDetailModel.originalPrice) == 0 && this.isMobileOrder == orderDetailModel.isMobileOrder && Intrinsics.areEqual(this.storeCode, orderDetailModel.storeCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final NoticeBarDisplayModel getDisclaimerDisplayModel() {
        return this.disclaimerDisplayModel;
    }

    public final List<FulfillmentOrderDiscount> h() {
        return this.discounts;
    }

    public int hashCode() {
        int iHashCode = ((this.salesChannel.hashCode() * 31) + this.orderId.hashCode()) * 31;
        String str = this.orderCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.galaxyOrderId;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.status.hashCode()) * 31) + this.price.hashCode()) * 31) + Integer.hashCode(this.itemCount)) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31;
        String str3 = this.email;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.orderItems.hashCode()) * 31) + this.referenceNo.hashCode()) * 31) + this.createdDatetime.hashCode()) * 31;
        NoticeBarDisplayModel noticeBarDisplayModel = this.disclaimerDisplayModel;
        int iHashCode5 = (iHashCode4 + (noticeBarDisplayModel == null ? 0 : noticeBarDisplayModel.hashCode())) * 31;
        String str4 = this.qrCodeUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.qrCodeValidTill;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.qrCodePanelTitle;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.qrCodePanelSubtitle;
        int iHashCode9 = (((((((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.amountCalColumnDisplayModel.hashCode()) * 31) + this.userInfoColumnDisplayModel.hashCode()) * 31) + this.tncTitle.hashCode()) * 31;
        Drawable drawable = this.tncIcon;
        int iHashCode10 = (((((((iHashCode9 + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.tncPageTitle.hashCode()) * 31) + this.tncList.hashCode()) * 31) + this.cancelPolicyTitle.hashCode()) * 31;
        Drawable drawable2 = this.cancelPolicyIcon;
        int iHashCode11 = (((((iHashCode10 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31) + this.cancelPolicyPageTitle.hashCode()) * 31) + this.cancelPolicyList.hashCode()) * 31;
        CharSequence charSequence = this.importantNoteTitle;
        int iHashCode12 = (iHashCode11 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.importantNoteContent;
        int iHashCode13 = (((((((iHashCode12 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + this.discounts.hashCode()) * 31) + Double.hashCode(this.originalPrice)) * 31) + Boolean.hashCode(this.isMobileOrder)) * 31;
        String str8 = this.storeCode;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final CharSequence getImportantNoteContent() {
        return this.importantNoteContent;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final CharSequence getImportantNoteTitle() {
        return this.importantNoteTitle;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final List<OrderProduct> m() {
        return this.orderItems;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getQrCodePanelSubtitle() {
        return this.qrCodePanelSubtitle;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getQrCodePanelTitle() {
        return this.qrCodePanelTitle;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getQrCodeUrl() {
        return this.qrCodeUrl;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getQrCodeValidTill() {
        return this.qrCodeValidTill;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getReferenceNo() {
        return this.referenceNo;
    }

    public String toString() {
        String str = this.salesChannel;
        String str2 = this.orderId;
        String str3 = this.orderCode;
        String str4 = this.galaxyOrderId;
        OrderStatus orderStatus = this.status;
        String str5 = this.price;
        int i = this.itemCount;
        String str6 = this.firstName;
        String str7 = this.lastName;
        String str8 = this.email;
        List<OrderProduct> list = this.orderItems;
        String str9 = this.referenceNo;
        Date date = this.createdDatetime;
        NoticeBarDisplayModel noticeBarDisplayModel = this.disclaimerDisplayModel;
        String str10 = this.qrCodeUrl;
        String str11 = this.qrCodeValidTill;
        String str12 = this.qrCodePanelTitle;
        String str13 = this.qrCodePanelSubtitle;
        LabelContentListDisplayModel labelContentListDisplayModel = this.amountCalColumnDisplayModel;
        LabelContentListDisplayModel labelContentListDisplayModel2 = this.userInfoColumnDisplayModel;
        CharSequence charSequence = this.tncTitle;
        Drawable drawable = this.tncIcon;
        String str14 = this.tncPageTitle;
        List<Triple<String, String, String>> list2 = this.tncList;
        CharSequence charSequence2 = this.cancelPolicyTitle;
        Drawable drawable2 = this.cancelPolicyIcon;
        String str15 = this.cancelPolicyPageTitle;
        List<Triple<String, String, String>> list3 = this.cancelPolicyList;
        CharSequence charSequence3 = this.importantNoteTitle;
        CharSequence charSequence4 = this.importantNoteContent;
        return "OrderDetailModel(salesChannel=" + str + ", orderId=" + str2 + ", orderCode=" + str3 + ", galaxyOrderId=" + str4 + ", status=" + orderStatus + ", price=" + str5 + ", itemCount=" + i + ", firstName=" + str6 + ", lastName=" + str7 + ", email=" + str8 + ", orderItems=" + list + ", referenceNo=" + str9 + ", createdDatetime=" + date + ", disclaimerDisplayModel=" + noticeBarDisplayModel + ", qrCodeUrl=" + str10 + ", qrCodeValidTill=" + str11 + ", qrCodePanelTitle=" + str12 + ", qrCodePanelSubtitle=" + str13 + ", amountCalColumnDisplayModel=" + labelContentListDisplayModel + ", userInfoColumnDisplayModel=" + labelContentListDisplayModel2 + ", tncTitle=" + ((Object) charSequence) + ", tncIcon=" + drawable + ", tncPageTitle=" + str14 + ", tncList=" + list2 + ", cancelPolicyTitle=" + ((Object) charSequence2) + ", cancelPolicyIcon=" + drawable2 + ", cancelPolicyPageTitle=" + str15 + ", cancelPolicyList=" + list3 + ", importantNoteTitle=" + ((Object) charSequence3) + ", importantNoteContent=" + ((Object) charSequence4) + ", discounts=" + this.discounts + ", originalPrice=" + this.originalPrice + ", isMobileOrder=" + this.isMobileOrder + ", storeCode=" + this.storeCode + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getStoreCode() {
        return this.storeCode;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Drawable getTncIcon() {
        return this.tncIcon;
    }

    public final List<Triple<String, String, String>> x() {
        return this.tncList;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getTncPageTitle() {
        return this.tncPageTitle;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final CharSequence getTncTitle() {
        return this.tncTitle;
    }
}
