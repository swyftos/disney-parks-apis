package t30;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a1\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0007\u001a1\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\r\u001a)\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a)\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0003\u001aC\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0003\u001a-\u0010\u001d\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a?\u0010!\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b!\u0010\"\u001a?\u0010$\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%\u001a?\u0010'\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b'\u0010(\u001a?\u0010*\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020)2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b*\u0010+\u001a%\u0010.\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/\u001a%\u00100\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/\u001a%\u00101\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b1\u0010/\u001a%\u00102\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b2\u0010/\u001a-\u00105\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106\u001a-\u00108\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u0001¢\u0006\u0004\b8\u00109\u001aG\u0010=\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u00012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>\u001aG\u0010?\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u00012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b?\u0010@\u001a/\u0010A\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\bA\u0010B\u001a-\u0010D\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020#¢\u0006\u0004\bD\u0010E\u001a5\u0010H\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010F\u001a\u0002032\u0006\u0010\u001b\u001a\u00020G¢\u0006\u0004\bH\u0010I\u001a-\u0010J\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bJ\u0010K\u001a%\u0010L\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001b\u001a\u00020&¢\u0006\u0004\bL\u0010M\u001a-\u0010N\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020&¢\u0006\u0004\bN\u0010O\u001a-\u0010P\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bP\u0010K\u001a-\u0010Q\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010C\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020)¢\u0006\u0004\bQ\u0010R\u001a-\u0010T\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010S\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,¢\u0006\u0004\bT\u0010U\u001a-\u0010X\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010V\u001a\u00020\u00182\u0006\u0010W\u001a\u00020#¢\u0006\u0004\bX\u0010Y\u001a7\u0010_\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010[\u001a\u00020Z2\u0006\u0010]\u001a\u00020\\2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b_\u0010`\u001a;\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010a*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010[\u001a\u00020Z2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bb\u0010c\u001a-\u0010f\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010W\u001a\u00020d2\u0006\u0010e\u001a\u000203¢\u0006\u0004\bf\u0010g\u001a1\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010a*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010e\u001a\u000203¢\u0006\u0004\bh\u0010i\u001a7\u0010k\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010V\u001a\u00020\u00182\u0006\u0010]\u001a\u00020j2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bk\u0010l\u001a7\u0010n\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010V\u001a\u00020\u00182\u0006\u0010]\u001a\u00020m2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bn\u0010o\u001a3\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bp\u0010\u0007¨\u0006q"}, d2 = {"", "", "h", "(Ljava/util/Map;)Ljava/util/Map;", "g", "paymentType", "l", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "paymentMethod", "q", "", "paymentTypeNumber", "r", "(Ljava/util/Map;I)Ljava/util/Map;", "numberOfCards", "s", "p", "o", "alertMessage", "alertType", "errorCode", "m", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "n", "Ln30/c;", "paymentsAnalyticsEvent", "Lcom/disney/wdpro/paymentsui/fragments/k$b;", "onPaymentReadyListener", "", "t", "(Ljava/util/Map;Ln30/c;Lcom/disney/wdpro/paymentsui/fragments/k$b;)V", "errorAlertMessage", "cardAmount", "J", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/k$b;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/b$a;", "I", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/b$a;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/p$b;", "L", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/p$b;Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/m$b;", "K", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/m$b;Ljava/lang/String;ILjava/lang/String;)V", "Ls30/a;", "aService", "x", "(Ljava/util/Map;Ls30/a;)V", "w", "y", "H", "", "on", "v", "(Ljava/util/Map;Ls30/a;Z)V", "issuerName", "G", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/k$b;Ljava/lang/String;)V", "errCode", "Lqm/j;", "analyticsHelper", "z", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqm/j;)V", "A", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ls30/a;)V", "u", "(Ljava/util/Map;Ljava/lang/String;Ls30/a;)V", "amountOfCards", "C", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/b$a;)V", "anyExpired", "Lcom/disney/wdpro/paymentsui/fragments/u$b;", "M", "(Ljava/util/Map;IZLcom/disney/wdpro/paymentsui/fragments/u$b;)V", "N", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/k$b;)V", "B", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/p$b;)V", "F", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/p$b;)V", "D", "E", "(Ljava/util/Map;ILcom/disney/wdpro/paymentsui/fragments/m$b;)V", "trackAction", "a", "(Ljava/util/Map;Ln30/c;Ls30/a;)V", "event", "onPaymentAddEditCreditNavigationListener", "b", "(Ljava/util/Map;Ln30/c;Lcom/disney/wdpro/paymentsui/fragments/b$a;)V", "Lv30/c;", "viewModel", "Lcom/disney/wdpro/paymentsui/fragments/n$a;", "onPaymentDetailsNavigationListener", "message", "c", "(Ljava/util/Map;Lv30/c;Lcom/disney/wdpro/paymentsui/fragments/n$a;Ljava/lang/String;)V", "", "i", "(Ljava/util/Map;Lv30/c;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/fragments/d$b;", "saveToProfileSelected", "f", "(Ljava/util/Map;Lcom/disney/wdpro/paymentsui/fragments/d$b;Z)V", "k", "(Ljava/util/Map;Z)Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/fragments/e$a;", "d", "(Ljava/util/Map;Ln30/c;Lcom/disney/wdpro/paymentsui/fragments/e$a;Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/fragments/g$a;", "e", "(Ljava/util/Map;Ln30/c;Lcom/disney/wdpro/paymentsui/fragments/g$a;Ljava/lang/String;)V", "j", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentsAnalyticsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentsAnalyticsExtensions.kt\ncom/disney/wdpro/paymentsui/utils/PaymentsAnalyticsExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"})
public final class g0 {
    public static final void A(Map<String, String> map, String str, String str2, String str3, String str4, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "alertType");
        Intrinsics.checkNotNullParameter(str4, "errCode");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.b(n30.c.InvalidInput, m(q(o(g(map)), str), str2, str3, str4));
    }

    public static final void B(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.p.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(n30.c.apmViewReady, p(map));
    }

    public static final void C(Map<String, String> map, int i, com.disney.wdpro.paymentsui.fragments.b.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentReadyListener");
        map.clear();
        aVar.a(n30.c.Purchase, r(map, i));
    }

    public static final void D(Map<String, String> map, int i, com.disney.wdpro.paymentsui.fragments.k.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(n30.c.Purchase, r(map, i));
    }

    public static final void E(Map<String, String> map, int i, com.disney.wdpro.paymentsui.fragments.m.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(n30.c.Purchase, r(map, i));
    }

    public static final void F(Map<String, String> map, int i, com.disney.wdpro.paymentsui.fragments.p.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(n30.c.Purchase, r(map, i));
    }

    public static final void G(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.k.b bVar, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str, "issuerName");
        bVar.a(n30.c.CardLimitReached, q(g(map), str));
    }

    public static final void H(Map<String, String> map, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.b(n30.c.Failed_Scan, MapsKt.emptyMap());
    }

    public static final void I(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.b.a aVar, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        aVar.a(n30.c.PaymentUnsuccessful, m(r(map, i), str, "Payment", str2));
    }

    public static final void J(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.k.b bVar, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        bVar.a(n30.c.PaymentUnsuccessful, m(r(map, i), str, "Payment", str2));
    }

    public static final void K(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.m.b bVar, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        bVar.a(n30.c.PaymentUnsuccessful, m(r(map, i), str, "Payment", str2));
    }

    public static final void L(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.p.b bVar, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        Intrinsics.checkNotNullParameter(str2, "errorCode");
        map.clear();
        bVar.a(n30.c.PaymentUnsuccessful, m(r(map, i), str, "Payment", str2));
    }

    public static final void M(Map<String, String> map, int i, boolean z, com.disney.wdpro.paymentsui.fragments.u.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(z ? n30.c.CheckoutPaymentWalletLandingExpired : n30.c.CheckoutPaymentWalletLanding, s(map, i));
    }

    public static final void N(Map<String, String> map, int i, com.disney.wdpro.paymentsui.fragments.k.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(n30.c.initialCardsLoaded, s(map, i));
    }

    public static final void a(Map<String, String> map, n30.c cVar, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "trackAction");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.b(cVar, g(map));
    }

    public static final void b(Map<String, String> map, n30.c cVar, com.disney.wdpro.paymentsui.fragments.b.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "event");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentAddEditCreditNavigationListener");
        map.clear();
        aVar.a(cVar, h(map));
    }

    public static final void c(Map<String, String> map, v30.c cVar, com.disney.wdpro.paymentsui.fragments.n.a aVar, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentDetailsNavigationListener");
        map.clear();
        aVar.a(n30.c.CheckoutPaymentReviewPaymentDetailsLanding, i(map, cVar, str));
    }

    public static final void d(Map<String, String> map, n30.c cVar, com.disney.wdpro.paymentsui.fragments.e.a aVar, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "event");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentDetailsNavigationListener");
        map.clear();
        aVar.a(n30.c.CheckoutPaymentReviewPaymentDetailsLanding, j(map, str));
    }

    public static final void e(Map<String, String> map, n30.c cVar, com.disney.wdpro.paymentsui.fragments.g.a aVar, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "event");
        Intrinsics.checkNotNullParameter(aVar, "onPaymentDetailsNavigationListener");
        map.clear();
        aVar.a(n30.c.CheckoutPaymentReviewPaymentDetailsLanding, j(map, str));
    }

    public static final void f(Map<String, String> map, com.disney.wdpro.paymentsui.fragments.d.b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentAddEditCreditNavigationListener");
        map.clear();
        bVar.a(n30.c.SaveAddedCard, k(map, z));
    }

    public static final Map<String, String> g(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "GiftRewardCard");
        return map;
    }

    public static final Map<String, String> h(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "ModifyCardPayment");
        return map;
    }

    public static final Map<String, String> i(Map<String, String> map, v30.c cVar, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "viewModel");
        map.clear();
        map.put("number.tenders", String.valueOf(cVar.r0().size()));
        map.put("types.tenders.cc", j.g(cVar.r0(), g30.a.CREDIT_CARD));
        map.put("types.tenders.gc", j.g(cVar.r0(), g30.a.GIFT_CARD));
        map.put("types.tenders.rc", j.g(cVar.r0(), g30.a.REWARDS_CARD));
        if (str == null) {
            str = "";
        }
        map.put("prompt.message", str);
        return map;
    }

    public static final Map<String, String> j(Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        if (str == null) {
            str = "";
        }
        map.put("prompt.message", str);
        return map;
    }

    public static final Map<String, String> k(Map<String, String> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("saveToProfileSelected", String.valueOf(z));
        return map;
    }

    public static final Map<String, String> l(Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentType");
        map.clear();
        map.put("c.payment.method", str);
        return map;
    }

    public static final Map<String, String> m(Map<String, String> map, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str2, "alertType");
        Intrinsics.checkNotNullParameter(str3, "errorCode");
        if (str != null) {
            map.put("alert.message", str);
        }
        map.put("alert.type", str2);
        map.put("error.code", str3);
        return map;
    }

    public static final Map<String, String> n(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        map.put("search.results", "true");
        return map;
    }

    public static final Map<String, String> o(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("alert.title", "InvalidGiftRewardCardInput");
        return map;
    }

    public static final Map<String, String> p(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("apmTypesIncludedInView", "OneClick");
        return map;
    }

    public static final Map<String, String> q(Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        map.put("paymentmethod", str);
        return map;
    }

    public static final Map<String, String> r(Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("payment.type", i > 1 ? "Multiple" : "Regular");
        return map;
    }

    public static final Map<String, String> s(Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("walletCardCount", String.valueOf(i));
        return map;
    }

    public static final void t(Map<String, String> map, n30.c cVar, com.disney.wdpro.paymentsui.fragments.k.b bVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "paymentsAnalyticsEvent");
        Intrinsics.checkNotNullParameter(bVar, "onPaymentReadyListener");
        map.clear();
        bVar.a(cVar, map);
    }

    public static final void u(Map<String, String> map, String str, s30.a aVar) {
        Map<String, String> mapQ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        if (str == null || (mapQ = q(g(map), str)) == null) {
            return;
        }
        aVar.b(n30.c.AddPayment_Save, mapQ);
    }

    public static final void v(Map<String, String> map, s30.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        if (z) {
            aVar.b(n30.c.Flashlight_On, MapsKt.emptyMap());
        } else {
            aVar.b(n30.c.Flashlight_Off, MapsKt.emptyMap());
        }
    }

    public static final void w(Map<String, String> map, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.d(n30.c.SCAN_CARD);
    }

    public static final void x(Map<String, String> map, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.b(n30.c.Scan, n(map));
    }

    public static final void y(Map<String, String> map, s30.a aVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aService");
        aVar.b(n30.c.Exit_Scanner, MapsKt.emptyMap());
    }

    public static final void z(Map<String, String> map, String str, String str2, String str3, String str4, qm.j jVar) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "paymentMethod");
        Intrinsics.checkNotNullParameter(str3, "alertType");
        Intrinsics.checkNotNullParameter(str4, "errCode");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        jVar.b("InvalidInput", m(q(o(g(map)), str), str2, str3, str4));
    }
}
