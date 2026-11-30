package mq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lmq/a;", StringUtils.EMPTY, StringUtils.EMPTY, "event", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getEvent", "()Ljava/lang/String;", "Initialization", "AuthorizePayment", "GetOrderTotal", "SubmitOrder", "PaymentSheet", "SaveOrderLocally", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    Initialization("initialization"),
    AuthorizePayment("authorizePayment"),
    GetOrderTotal("getOrderTotal"),
    SubmitOrder("submitOrder"),
    PaymentSheet("paymentSheet"),
    SaveOrderLocally("saveOrderLocally");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String event;

    a(String str) {
        this.event = str;
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }
}
