package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FoodOrderListEmpty' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012j\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/disney/hkdlcore/models/ui/EmptyStatus;", C4Constants.LogDomain.DEFAULT, "drawableID", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "content", "action", "displayModel", "Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;", "action2", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;Ljava/lang/String;)V", "getDrawableID", "()I", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getContent", "setContent", "getAction", "setAction", "getDisplayModel", "()Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;", "setDisplayModel", "(Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;)V", "getAction2", "setAction2", "VoucherEmpty", "FoodOrderListEmpty", "CheckoutEmpty", "MyPurchaseEmpty", "OrderHistoryListEmpty", "OnePlatformEmpty", "OnePlatformStoreClose", "RoleBenefitError", "SystemError", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EmptyStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EmptyStatus[] $VALUES;
    public static final EmptyStatus CheckoutEmpty;
    public static final EmptyStatus FoodOrderListEmpty;
    public static final EmptyStatus MyPurchaseEmpty;
    public static final EmptyStatus OnePlatformEmpty;
    public static final EmptyStatus OnePlatformStoreClose;
    public static final EmptyStatus OrderHistoryListEmpty;
    public static final EmptyStatus RoleBenefitError;
    public static final EmptyStatus SystemError;
    public static final EmptyStatus VoucherEmpty = new EmptyStatus("VoucherEmpty", 0, R.drawable.inside_out_sad_left, "page_detail.label.no_available_voucher.text", "page_detail.text.no_available_voucher.text", null, null, null, 48, null);
    private String action;
    private String action2;
    private String content;
    private EmptyStatusDisplayModel displayModel;
    private final int drawableID;
    private String title;

    private static final /* synthetic */ EmptyStatus[] $values() {
        return new EmptyStatus[]{VoucherEmpty, FoodOrderListEmpty, CheckoutEmpty, MyPurchaseEmpty, OrderHistoryListEmpty, OnePlatformEmpty, OnePlatformStoreClose, RoleBenefitError, SystemError};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        FoodOrderListEmpty = new EmptyStatus("FoodOrderListEmpty", 1, R.drawable.inside_out_sad, "my_exp.title.empty.text", "my_exp.description.empty.text", "my_exp.cta.empty.text", objArr, null, 48, null);
        CheckoutEmpty = new EmptyStatus("CheckoutEmpty", 2, R.drawable.inside_out_sad, "basket_status.title.empty.text", "basket.status.text.empty.text", "emptybasket.label.shopnow.text", 0 == true ? 1 : 0, null, 48, null);
        MyPurchaseEmpty = new EmptyStatus("MyPurchaseEmpty", 3, R.drawable.inside_out_sad_left, "my_purchases_available_empty_title", "my_purchases_available_empty_description", "my_purchases_available_empty_shop_now", 0 == true ? 1 : 0, null, 48, null);
        OrderHistoryListEmpty = new EmptyStatus("OrderHistoryListEmpty", 4, R.drawable.inside_out_sad_left, "page_detail.title.no_records.text", "page_detail.text.no_records.text", 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 56, null);
        OnePlatformEmpty = new EmptyStatus("OnePlatformEmpty", 5, R.drawable.inside_out_sad_left, "page_detail.title.unavailable.text", "page_detail.paragraph.unavailable.text", 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 56, null);
        OnePlatformStoreClose = new EmptyStatus("OnePlatformStoreClose", 6, R.drawable.inside_out_sad_left, "product_list.product_unavailable.title.text", "product_list.product_unavailable.description.text", 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 56, null);
        RoleBenefitError = new EmptyStatus("RoleBenefitError", 7, R.drawable.inside_out_sad_left, "general_error.title.backend.text", "general_error.paragraph.backend.text", "btn.system_error.btn.text", 0 == true ? 1 : 0, null, 48, null);
        SystemError = new EmptyStatus("SystemError", 8, R.drawable.inside_out_wondering, "general_error.title.backend.text", "general_error.paragraph.backend.text", "btn.system_error.btn.text", null, null);
        EmptyStatus[] emptyStatusArr$values = $values();
        $VALUES = emptyStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(emptyStatusArr$values);
    }

    private EmptyStatus(String str, int i, int i2, String str2, String str3, String str4, EmptyStatusDisplayModel emptyStatusDisplayModel, String str5) {
        super(str, i);
        this.drawableID = i2;
        this.title = str2;
        this.content = str3;
        this.action = str4;
        this.displayModel = emptyStatusDisplayModel;
        this.action2 = str5;
    }

    public static EnumEntries<EmptyStatus> getEntries() {
        return $ENTRIES;
    }

    public static EmptyStatus valueOf(String str) {
        return (EmptyStatus) Enum.valueOf(EmptyStatus.class, str);
    }

    public static EmptyStatus[] values() {
        return (EmptyStatus[]) $VALUES.clone();
    }

    public final String getAction() {
        return this.action;
    }

    public final String getAction2() {
        return this.action2;
    }

    public final String getContent() {
        return this.content;
    }

    public final EmptyStatusDisplayModel getDisplayModel() {
        return this.displayModel;
    }

    public final int getDrawableID() {
        return this.drawableID;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setAction2(String str) {
        this.action2 = str;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setDisplayModel(EmptyStatusDisplayModel emptyStatusDisplayModel) {
        this.displayModel = emptyStatusDisplayModel;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    /* synthetic */ EmptyStatus(String str, int i, int i2, String str2, String str3, String str4, EmptyStatusDisplayModel emptyStatusDisplayModel, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, str2, str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? null : emptyStatusDisplayModel, (i3 & 32) != 0 ? null : str5);
    }
}
