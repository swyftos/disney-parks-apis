package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.park.r;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.AppConstant;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.CheckoutPreviewResponse;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.MinuteBlock;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.AddressData;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.WalletRefreshResponse;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.payments.models.enums.WalletEntryIdentifierTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ClientSettingsHelper;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper;
import com.disney.wdpro.paymentsui.utils.DpayErrorLogger;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustErrorKt;
import com.disney.wdpro.paymentsui.utils.Event;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelper;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 Ù\u00022\u00020\u00012\u00020\u0002:\u0002Ù\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J7\u0010*\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u001d2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\r2\u0006\u00102\u001a\u00020(H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\r2\u0006\u00102\u001a\u00020(H\u0002¢\u0006\u0004\b5\u00104J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020(H\u0002¢\u0006\u0004\b7\u00104J\u0019\u00109\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b9\u0010:J'\u0010?\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010@J'\u0010A\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;H\u0002¢\u0006\u0004\bA\u0010@J/\u0010C\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010B\u001a\u00020\u001dH\u0002¢\u0006\u0004\bC\u0010DJ/\u0010E\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010B\u001a\u00020\u001dH\u0002¢\u0006\u0004\bE\u0010DJ\u000f\u0010G\u001a\u00020\rH\u0000¢\u0006\u0004\bF\u0010\u0018J\u000f\u0010I\u001a\u00020\rH\u0000¢\u0006\u0004\bH\u0010\u0018J\u0015\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0J¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0J¢\u0006\u0004\bO\u0010MJ\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00130P¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00130P¢\u0006\u0004\bS\u0010RJ\r\u0010T\u001a\u00020\u001d¢\u0006\u0004\bT\u00101J\u0017\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020UH\u0007¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\r2\u0006\u0010V\u001a\u00020YH\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\r2\u0006\u0010V\u001a\u00020\\H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\r2\u0006\u0010V\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\r2\u0006\u0010V\u001a\u00020bH\u0007¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\r2\u0006\u0010V\u001a\u00020eH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\r2\u0006\u0010V\u001a\u00020hH\u0007¢\u0006\u0004\bi\u0010jJ'\u0010n\u001a\u00020\r2\u0006\u0010k\u001a\u00020&2\u0006\u0010l\u001a\u00020;2\u0006\u0010m\u001a\u00020&H\u0016¢\u0006\u0004\bn\u0010oJ'\u0010q\u001a\u00020\r2\u0006\u0010k\u001a\u00020&2\u0006\u0010l\u001a\u00020;2\u0006\u0010m\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020\rH\u0000¢\u0006\u0004\bs\u0010\u0018J\u0017\u0010t\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\bs\u0010\u000fJ5\u0010y\u001a\u00020\r2\u0006\u0010$\u001a\u00020&2\u0006\u0010u\u001a\u00020&2\u0006\u0010v\u001a\u00020&2\u0006\u0010w\u001a\u00020&2\u0006\u0010x\u001a\u00020&¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\r2\b\u0010{\u001a\u0004\u0018\u00010;¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b~\u0010\u001cJ\u0016\u0010\u007f\u001a\u00020\r2\u0006\u0010$\u001a\u00020&¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0018\u0010\u0082\u0001\u001a\u00020\r2\u0007\u0010\u0081\u0001\u001a\u00020(¢\u0006\u0005\b\u0082\u0001\u00104J\u000f\u0010\u0083\u0001\u001a\u00020\r¢\u0006\u0005\b\u0083\u0001\u0010\u0018J\u000f\u0010\u0084\u0001\u001a\u00020\r¢\u0006\u0005\b\u0084\u0001\u0010\u0018J\u000f\u0010\u0085\u0001\u001a\u00020\r¢\u0006\u0005\b\u0085\u0001\u0010\u0018J\u000f\u0010\u0086\u0001\u001a\u00020\r¢\u0006\u0005\b\u0086\u0001\u0010\u0018J\u000f\u0010\u0087\u0001\u001a\u00020\r¢\u0006\u0005\b\u0087\u0001\u0010\u0018J\u0018\u0010\u0088\u0001\u001a\u00020\r2\u0006\u0010$\u001a\u00020&¢\u0006\u0006\b\u0088\u0001\u0010\u0080\u0001J\u0018\u0010\u0089\u0001\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0018\u0010\u008b\u0001\u001a\u00020\r2\u0006\u0010$\u001a\u00020&¢\u0006\u0006\b\u008b\u0001\u0010\u0080\u0001J\u001a\u0010\u008d\u0001\u001a\u00020\r2\u0006\u0010$\u001a\u00020&H\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u0080\u0001J\u000f\u0010\u008e\u0001\u001a\u00020\r¢\u0006\u0005\b\u008e\u0001\u0010\u0018J\u000f\u0010\u008f\u0001\u001a\u00020\r¢\u0006\u0005\b\u008f\u0001\u0010\u0018J.\u0010\u0092\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00132\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u001d2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u001d¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u000f\u0010\u0094\u0001\u001a\u00020\u001d¢\u0006\u0005\b\u0094\u0001\u00101J\u000f\u0010\u0095\u0001\u001a\u00020\u001d¢\u0006\u0005\b\u0095\u0001\u00101J\u0017\u0010\u0096\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0005\b\u0096\u0001\u0010\u001cJ\u0018\u0010\u0098\u0001\u001a\u00020\u001d2\u0007\u0010\u0097\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u0098\u0001\u0010\u001fJ\u0018\u0010\u0099\u0001\u001a\u00020\u001d2\u0007\u0010\u0097\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u0099\u0001\u0010\u001fJ\u000f\u0010\u009a\u0001\u001a\u00020\u001d¢\u0006\u0005\b\u009a\u0001\u00101J\u001b\u0010\u009c\u0001\u001a\u00020\r2\t\b\u0002\u0010\u009b\u0001\u001a\u00020\u001d¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0017\u0010\u009e\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0005\b\u009e\u0001\u0010\u001cJ \u0010¡\u0001\u001a\u00020\r2\u000e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u009f\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J#\u0010£\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00132\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u001d¢\u0006\u0006\b£\u0001\u0010¤\u0001J#\u0010¦\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00132\t\b\u0002\u0010¥\u0001\u001a\u00020\u001d¢\u0006\u0006\b¦\u0001\u0010¤\u0001J\u0017\u0010§\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0005\b§\u0001\u0010\u001cJ\u0017\u0010¨\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0005\b¨\u0001\u0010\u001cJ#\u0010ª\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00132\t\b\u0002\u0010©\u0001\u001a\u00020\u001d¢\u0006\u0006\bª\u0001\u0010¤\u0001J\u0016\u0010¬\u0001\u001a\t\u0012\u0005\u0012\u00030«\u00010\u0010¢\u0006\u0005\b¬\u0001\u0010RJ#\u0010°\u0001\u001a\u00020\r2\u0006\u0010v\u001a\u00020&2\u0007\u0010\u00ad\u0001\u001a\u00020&H\u0000¢\u0006\u0006\b®\u0001\u0010¯\u0001J6\u0010¶\u0001\u001a\u00020\r2\f\b\u0002\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u0016\u0010µ\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030´\u00010³\u0001\"\u00030´\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001J>\u0010¹\u0001\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00132\f\b\u0002\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u0016\u0010¸\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030´\u00010³\u0001\"\u00030´\u0001¢\u0006\u0006\b¹\u0001\u0010º\u0001J&\u0010¾\u0001\u001a\u00020\r2\b\u0010¼\u0001\u001a\u00030»\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010»\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0010\u0010À\u0001\u001a\u00020&¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0010\u0010Â\u0001\u001a\u00020&¢\u0006\u0006\bÂ\u0001\u0010Á\u0001J\u0010\u0010Ã\u0001\u001a\u00020&¢\u0006\u0006\bÃ\u0001\u0010Á\u0001J\u0015\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0J¢\u0006\u0005\bÄ\u0001\u0010MJ\u0015\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020(0J¢\u0006\u0005\bÅ\u0001\u0010MJ\u0015\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020K0J¢\u0006\u0005\bÆ\u0001\u0010MJ\u0015\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020K0J¢\u0006\u0005\bÇ\u0001\u0010MJ\u001b\u0010Ë\u0001\u001a\u00020\r2\u0007\u0010È\u0001\u001a\u00020KH\u0000¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001b\u0010Ì\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100J¢\u0006\u0005\bÌ\u0001\u0010MJ\u0010\u0010Í\u0001\u001a\u00020(¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001d\u0010Ñ\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ð\u00010Ï\u00010J¢\u0006\u0005\bÑ\u0001\u0010MJ\u0015\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020K0J¢\u0006\u0005\bÒ\u0001\u0010MJ\u0015\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0J¢\u0006\u0005\bÓ\u0001\u0010MJ\u000f\u0010Ô\u0001\u001a\u00020\u001d¢\u0006\u0005\bÔ\u0001\u00101J\u0015\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020(0J¢\u0006\u0005\bÕ\u0001\u0010MJ\u0015\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0005\bÖ\u0001\u0010RJ\u0015\u0010×\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0005\b×\u0001\u0010RJ\u0015\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0005\bØ\u0001\u0010RJ\u0015\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0005\bÙ\u0001\u0010RJ\u000f\u0010Ú\u0001\u001a\u00020\u001d¢\u0006\u0005\bÚ\u0001\u00101J\u000f\u0010Û\u0001\u001a\u00020\u001d¢\u0006\u0005\bÛ\u0001\u00101J\u000f\u0010Ü\u0001\u001a\u00020\r¢\u0006\u0005\bÜ\u0001\u0010\u0018J\u000f\u0010Ý\u0001\u001a\u00020\u001d¢\u0006\u0005\bÝ\u0001\u00101J\u000f\u0010Þ\u0001\u001a\u00020\u001d¢\u0006\u0005\bÞ\u0001\u00101J\u0015\u0010ß\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u0010¢\u0006\u0005\bß\u0001\u0010RJ\u000f\u0010à\u0001\u001a\u00020\r¢\u0006\u0005\bà\u0001\u0010\u0018J\u0014\u0010ã\u0001\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0011\u0010å\u0001\u001a\u00030ä\u0001¢\u0006\u0006\bå\u0001\u0010æ\u0001J$\u0010é\u0001\u001a\u0004\u0018\u00010&2\u0007\u0010ç\u0001\u001a\u00020\u001d2\u0007\u0010è\u0001\u001a\u00020\u001d¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u0015\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130P¢\u0006\u0005\bë\u0001\u0010RJ\u0010\u0010ì\u0001\u001a\u00020&¢\u0006\u0006\bì\u0001\u0010Á\u0001J\u001a\u0010î\u0001\u001a\u00020\r2\b\u0010í\u0001\u001a\u00030»\u0001¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u000f\u0010ð\u0001\u001a\u00020\r¢\u0006\u0005\bð\u0001\u0010\u0018R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010ñ\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010ò\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010ó\u0001R(\u0010ô\u0001\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0005\bö\u0001\u00101\"\u0006\b÷\u0001\u0010\u009d\u0001R(\u0010ø\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bø\u0001\u0010õ\u0001\u001a\u0005\bù\u0001\u00101\"\u0006\bú\u0001\u0010\u009d\u0001R(\u0010û\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bû\u0001\u0010õ\u0001\u001a\u0005\bû\u0001\u00101\"\u0006\bü\u0001\u0010\u009d\u0001R(\u0010ý\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010Î\u0001\"\u0005\b\u0080\u0002\u00104R(\u0010\u0081\u0002\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0081\u0002\u0010õ\u0001\u001a\u0005\b\u0082\u0002\u00101\"\u0006\b\u0083\u0002\u0010\u009d\u0001R\u0019\u0010\u0084\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010þ\u0001R\u0019\u0010\u0085\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u0087\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0086\u0002R\u0019\u0010\u00ad\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0086\u0002R#\u0010\u0088\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R)\u0010\u008b\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R#\u0010\u008f\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0089\u0002R)\u0010\u0090\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u008c\u0002\u001a\u0006\b\u0091\u0002\u0010\u008e\u0002R\u001d\u0010\u0092\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0089\u0002R#\u0010\u0093\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u0093\u0002\u0010\u008c\u0002\u001a\u0006\b\u0094\u0002\u0010\u008e\u0002R$\u0010\u0095\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0089\u0002R*\u0010\u0096\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0Ï\u00010\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u0096\u0002\u0010\u008c\u0002\u001a\u0006\b\u0097\u0002\u0010\u008e\u0002R$\u0010\u0098\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0089\u0002R*\u0010\u0099\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0Ï\u00010\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010\u008c\u0002\u001a\u0006\b\u009a\u0002\u0010\u008e\u0002R$\u0010\u009b\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0089\u0002R*\u0010\u009c\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0Ï\u00010\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u009c\u0002\u0010\u008c\u0002\u001a\u0006\b\u009d\u0002\u0010\u008e\u0002R$\u0010\u009e\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001d0Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u0089\u0002R*\u0010\u009f\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001d0Ï\u00010\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010\u008c\u0002\u001a\u0006\b \u0002\u0010\u008e\u0002R$\u0010¡\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010\u0089\u0002R*\u0010¢\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0Ï\u00010\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010\u008c\u0002\u001a\u0006\b£\u0002\u0010\u008e\u0002R\u001d\u0010¤\u0002\u001a\b\u0012\u0004\u0012\u00020(0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0002\u0010\u0089\u0002R#\u0010¥\u0002\u001a\t\u0012\u0004\u0012\u00020(0\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010\u008c\u0002\u001a\u0006\b¦\u0002\u0010\u008e\u0002R$\u0010§\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030»\u00010\u00100J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010\u0089\u0002R*\u0010¨\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030»\u00010\u00100\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010\u008c\u0002\u001a\u0006\b©\u0002\u0010\u008e\u0002R\u0019\u0010ª\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010\u0086\u0002R\u001d\u0010«\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0002\u0010\u0089\u0002R\u001b\u0010¬\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R*\u0010®\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100J8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b®\u0002\u0010\u0089\u0002\u001a\u0005\b¯\u0002\u0010MR\u001d\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010\u0089\u0002R\u001f\u0010±\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010\u0089\u0002R\u001d\u0010²\u0002\u001a\b\u0012\u0004\u0012\u00020K0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010\u0089\u0002R\u001f\u0010³\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010\u0089\u0002R\u001d\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020(0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010\u0089\u0002R\u001d\u0010µ\u0002\u001a\b\u0012\u0004\u0012\u00020K0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010\u0089\u0002R\u001d\u0010¶\u0002\u001a\b\u0012\u0004\u0012\u00020K0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010\u0089\u0002R\u001d\u0010·\u0002\u001a\b\u0012\u0004\u0012\u00020(0J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0002\u0010\u0089\u0002R!\u0010¸\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0J8\u0006¢\u0006\u000f\n\u0006\b¸\u0002\u0010\u0089\u0002\u001a\u0005\b¸\u0002\u0010MR,\u0010º\u0002\u001a\u0005\u0018\u00010¹\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0002\u0010»\u0002\u001a\u0006\b¼\u0002\u0010½\u0002\"\u0006\b¾\u0002\u0010¿\u0002R%\u0010À\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ð\u00010Ï\u00010J8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0002\u0010\u0089\u0002R\u001c\u0010Á\u0002\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R\u001a\u0010Ã\u0002\u001a\u00030ä\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R\u001a\u0010Æ\u0002\u001a\u00030Å\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0002\u0010Ç\u0002R\u001d\u0010È\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130P8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u001f\u0010Ê\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010É\u0002R\u001f\u0010Ë\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010É\u0002R\u001f\u0010Ì\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0002\u0010É\u0002R\u0019\u0010Í\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010õ\u0001R\u0019\u0010Î\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010õ\u0001R\u0019\u0010Ï\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010õ\u0001R\u0019\u0010Ð\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010þ\u0001R\u0019\u0010Ñ\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010þ\u0001R\u0019\u0010Ò\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010õ\u0001R(\u0010Ó\u0002\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÓ\u0002\u0010õ\u0001\u001a\u0005\bÓ\u0002\u00101\"\u0006\bÔ\u0002\u0010\u009d\u0001R\u0019\u0010Õ\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0002\u0010õ\u0001R\u0019\u0010Ö\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010õ\u0001R\u0019\u0010×\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0002\u0010õ\u0001R\u0013\u0010Ø\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bØ\u0002\u00101¨\u0006Ú\u0002"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "env", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;Lcom/disney/wdpro/payments/models/PaymentsEnvironment;)V", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "", "loadSessionInProgress", "(Lcom/disney/wdpro/payments/models/Session;)V", "", "Lcom/disney/wdpro/payments/models/CardToken;", "cardsOnFile", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardsToKeep", "reloadActiveCardData", "(Ljava/util/List;Ljava/util/List;)V", "moveDisplayCardsToWallet", "()V", "removeRewardsCardFromWallet", "card", "updateCreditCardIfPresent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "validatePhone", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", r.DLR_ENTITY_TYPE_KEY, "getStoredValueCardsByType", "(Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;)Ljava/util/List;", "token", "isCardOnFile", "", "cardArtName", "", "creditLimit", "createDisplayCard", "(Lcom/disney/wdpro/payments/models/CardToken;ZLjava/lang/String;Ljava/lang/Double;)Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "display", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "convertDisplayToDetails", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "filterCreditCardsWithSvBackup", "()Z", "delta", "adjustRemainingNegativeDelta", "(D)V", "adjustRemainingDelta", "amount", "addFundsToCredit", "dialCode", "getCountryFromDialCode", "(Ljava/lang/String;)Ljava/lang/String;", "", "CcNum", "GcNum", "RcNum", "isSingleSvcDecline", "(III)Z", "isSingleCcDecline", "ccDecline", "isMultiSvcDecline", "(IIIZ)Z", "isMultiCcDecline", "clearOneClickError$dpay_ui_release", "clearOneClickError", "clearOneClickCardData$dpay_ui_release", "clearOneClickCardData", "Landroidx/lifecycle/r0;", "", "getOneClickError", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/payments/models/CheckoutPreviewResponse;", "getOneClickCardData", "", "getPayWithSvCards", "()Ljava/util/List;", "getPayWithCcCards", "orderTotalAdjusted", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "event", "onPreviewLoaded", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "onSessionLoaded", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "onPaymentDone", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "onCardsUpdated", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "onCardRemoved", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$WalletRefreshEvent;", "onWalletCardsRefreshed", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$WalletRefreshEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "onSessionExtended", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;)V", "tag", AppConstant.SEVERITY, "message", "sendDeviceErrorLogs", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;", "sendDeviceLogs", "(Ljava/lang/String;ILcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;)V", "activateSessionLiveData$dpay_ui_release", "activateSessionLiveData", "paymentClient", "authToken", "hmac", "hmacVersion", "loadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "minutes", "extendSessionTTL", "(Ljava/lang/Integer;)V", "unlockGiftCard", "updateAuthzToken", "(Ljava/lang/String;)V", "newPrice", "updatePrice", "removeCreditCards", "clearPayWithCreditCardsList", "deleteWalletCards", "removeAllRewardsCards", "removeStoredValueCards", "removeStoredValueCard", "isCardInWalletOrOrder", "(Ljava/lang/String;)Z", "processRemoveWalletCard", "removeWalletCard$dpay_ui_release", "removeWalletCard", "processRemoveRewardsCardFromWallet", "isReadyToPay", "addToPayCards", "prepend", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)V", "hasCreditCardSelected", "shouldNavigateToTheWalletFromAddStoredValueCard", "addWalletCreditCard", "displayCard", "isCardPresentInStoredValueCards", "isCardPresentInWallet", "isDrrcPresentInTheWallet", "runValidation", "coverRemainingBalanceWithCreditCard", "(Z)V", "addStoredValueCard", "Ljava/util/ArrayList;", "cards", "addAllStoredValueCard", "(Ljava/util/ArrayList;)V", "validateCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Z)V", "zeroAmountExcepted", "validateStoredValueCard", "invalidateCreditCard", "addToApprovedList", "overrideReadyToPay", "invalidateStoredValueCard", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "getCountryCodes", "clientId", "loadSessionPreview$dpay_ui_release", "(Ljava/lang/String;Ljava/lang/String;)V", "loadSessionPreview", "", "ttp", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParameters", "processCards", "(Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)V", "additionalParams", "updateWalletCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "originalAddress", "saveAddress", "(Lcom/disney/wdpro/payments/models/Address;Lcom/disney/wdpro/payments/models/Address;)V", "getClientId", "()Ljava/lang/String;", "getSessionToken", "getAuthzToken", "getReadyStatus", "getSessionTTL", "getSessionExtensionError", "getSessionError", "err", "setSessionError$dpay_ui_release", "(Ljava/lang/Throwable;)V", "setSessionError", "getDisplayStoredValue", "getOrderTotal", "()D", "Lcom/disney/wdpro/paymentsui/utils/Event;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "getProcessedCards", "getProcessError", "getSession", "isCvvRequired", "remainingAmountToPay", "getRewardsCards", "getGiftCards", "getCreditCards", "getStoredValueCards", "shouldDisplayWalletFromReviewAndPurchase", "shouldDisplayWalletFromPaymentDetails", "resumeListener", "isSessionLoaded", "isSessionUpdating", "basicCardDetails", "adjustRemainingBalance", "getSvTotalApplied$dpay_ui_release", "()Ljava/lang/Double;", "getSvTotalApplied", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "getCardCountLimit", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "is1405", "hasCreditDecline", "getPaymentErrorCode", "(ZZ)Ljava/lang/String;", "getPayWithCards", "getPaymentErrorCodeFromBackend", "newAddress", "updateAddress", "(Lcom/disney/wdpro/payments/models/Address;)V", "refreshWalletCardsList", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "showWallet", "Z", "getShowWallet$dpay_ui_release", "setShowWallet$dpay_ui_release", "calculating", "getCalculating", "setCalculating", "isRetry", "setRetry", "alertTimeInMs", "D", "getAlertTimeInMs", "setAlertTimeInMs", "displayExpiredCard", "getDisplayExpiredCard", "setDisplayExpiredCard", "sessionLength", "sessionToken", "Ljava/lang/String;", "authzToken", "_displayCreditCards", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "displayCreditCards", "Landroidx/lifecycle/m0;", "getDisplayCreditCards", "()Landroidx/lifecycle/m0;", "_walletCards", "walletCards", "getWalletCards", "_dvicCard", "dvicCard", "getDvicCard", "_onWalletUpdated", "onWalletUpdated", "getOnWalletUpdated", "_onWalletUpdateError", "onWalletUpdateError", "getOnWalletUpdateError", "_onRemoveWalletCardProcessed", "onRemoveWalletCardProcessed", "getOnRemoveWalletCardProcessed", "_compactReload", "compactReload", "getCompactReload", "_compactReloadError", "compactReloadError", "getCompactReloadError", "_orderTotalRemainingAmount", "orderTotalRemainingAmount", "getOrderTotalRemainingAmount", "_addressList", "addressList", "getAddressList", "errorCodeFromBackend", "activeSession", "tempSession", "Lcom/disney/wdpro/payments/models/Session;", "displayStoredValueCards", "getDisplayStoredValueCards$dpay_ui_release", "readyToPay", "oneClickCardData", "sessionError", "previewError", "sessionTTL", "sessionExtensionError", "processError", "remainingAmount", "isLoading", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "getDisplayStyle", "()Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "setDisplayStyle", "(Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;)V", "processedCards", "lastProcessedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "cardCount", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "contentCopyData", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "payWithCards", "Ljava/util/List;", "payWithCreditCards", "payWithStoredValueCards", "previouslyApprovedSvCards", "listening", "sessionLoaded", "sessionUpdateInProgress", "previousOrderAmount", "orderAmount", "isSessionRetry", "isOrderCompleted", "setOrderCompleted", "firstTimeWalletEdit", "firstTimePaymentSubmit", "cvvRequired", "isUserLoggedIn", "CardCount", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1446:1\n1#2:1447\n1869#3,2:1448\n774#3:1450\n865#3,2:1451\n1563#3:1453\n1634#3,3:1454\n774#3:1457\n865#3,2:1458\n774#3:1460\n865#3,2:1461\n1563#3:1463\n1634#3,3:1464\n1869#3,2:1467\n774#3:1469\n865#3,2:1470\n774#3:1472\n865#3,2:1473\n774#3:1475\n865#3,2:1476\n774#3:1478\n865#3,2:1479\n774#3:1481\n865#3,2:1482\n774#3:1484\n865#3,2:1485\n774#3:1487\n865#3,2:1488\n774#3:1490\n865#3,2:1491\n774#3:1493\n865#3,2:1494\n774#3:1496\n865#3,2:1497\n774#3:1499\n865#3,2:1500\n1761#3,3:1502\n1761#3,3:1505\n1761#3,3:1508\n1761#3,3:1511\n1563#3:1514\n1634#3,3:1515\n774#3:1518\n865#3,2:1519\n1869#3,2:1521\n1761#3,3:1523\n774#3:1526\n865#3,2:1527\n1563#3:1529\n1634#3,3:1530\n774#3:1533\n865#3,2:1534\n1563#3:1536\n1634#3,3:1537\n295#3,2:1540\n1563#3:1542\n1634#3,3:1543\n1563#3:1546\n1634#3,3:1547\n1761#3,3:1550\n1761#3,3:1553\n774#3:1556\n865#3,2:1557\n1869#3,2:1559\n1869#3,2:1561\n1869#3,2:1563\n1869#3,2:1565\n1869#3,2:1567\n774#3:1569\n865#3,2:1570\n1869#3,2:1572\n1056#3:1574\n1869#3,2:1575\n1869#3,2:1577\n*S KotlinDebug\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel\n*L\n250#1:1448,2\n421#1:1450\n421#1:1451,2\n424#1:1453\n424#1:1454,3\n437#1:1457\n437#1:1458,2\n454#1:1460\n454#1:1461,2\n455#1:1463\n455#1:1464,3\n545#1:1467,2\n565#1:1469\n565#1:1470,2\n566#1:1472\n566#1:1473,2\n586#1:1475\n586#1:1476,2\n592#1:1478\n592#1:1479,2\n620#1:1481\n620#1:1482,2\n628#1:1484\n628#1:1485,2\n638#1:1487\n638#1:1488,2\n663#1:1490\n663#1:1491,2\n666#1:1493\n666#1:1494,2\n669#1:1496\n669#1:1497,2\n682#1:1499\n682#1:1500,2\n738#1:1502,3\n751#1:1505,3\n757#1:1508,3\n763#1:1511,3\n876#1:1514\n876#1:1515,3\n904#1:1518\n904#1:1519,2\n905#1:1521,2\n909#1:1523,3\n934#1:1526\n934#1:1527,2\n936#1:1529\n936#1:1530,3\n1042#1:1533\n1042#1:1534,2\n1090#1:1536\n1090#1:1537,3\n1102#1:1540,2\n1106#1:1542\n1106#1:1543,3\n1108#1:1546\n1108#1:1547,3\n1131#1:1550,3\n1134#1:1553,3\n1150#1:1556\n1150#1:1557,2\n1150#1:1559,2\n1153#1:1561,2\n1165#1:1563,2\n1168#1:1565,2\n1191#1:1567,2\n1214#1:1569\n1214#1:1570,2\n1214#1:1572,2\n1250#1:1574\n1250#1:1575,2\n1302#1:1577,2\n*E\n"})
public final class PaymentViewModel extends r1 implements DpayErrorLogger {

    /* JADX INFO: renamed from: CardCount, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int credit;
    private static int gift;
    private static int rewards;
    private static int svTotal;
    private static int svTotalTypes;
    private static int total;

    @NotNull
    private final r0<List<Address>> _addressList;

    @NotNull
    private final r0<Event<Boolean>> _compactReload;

    @NotNull
    private final r0<Event<Throwable>> _compactReloadError;

    @NotNull
    private final r0<List<DisplayCard>> _displayCreditCards;

    @NotNull
    private final r0<DisplayCard> _dvicCard;

    @NotNull
    private final r0<Event<Unit>> _onRemoveWalletCardProcessed;

    @NotNull
    private final r0<Event<Throwable>> _onWalletUpdateError;

    @NotNull
    private final r0<Event<Unit>> _onWalletUpdated;

    @NotNull
    private final r0<Double> _orderTotalRemainingAmount;

    @NotNull
    private final r0<List<DisplayCard>> _walletCards;

    @NotNull
    private final r0<Session> activeSession;

    @NotNull
    private final m0<List<Address>> addressList;
    private double alertTimeInMs;

    @NotNull
    private String authzToken;

    @NotNull
    private final StickyEventBus bus;
    private boolean calculating;
    private Companion cardCount;

    @NotNull
    private String clientId;

    @NotNull
    private final m0<Event<Boolean>> compactReload;

    @NotNull
    private final m0<Event<Throwable>> compactReloadError;
    private ContentCopyData contentCopyData;
    private boolean cvvRequired;

    @NotNull
    private final m0<List<DisplayCard>> displayCreditCards;
    private boolean displayExpiredCard;

    @NotNull
    private final r0<List<DisplayCard>> displayStoredValueCards;

    @Nullable
    private PaymentDisplayType displayStyle;

    @NotNull
    private final m0<DisplayCard> dvicCard;

    @NotNull
    private final PaymentsEnvironment env;

    @NotNull
    private String errorCodeFromBackend;
    private boolean firstTimePaymentSubmit;
    private boolean firstTimeWalletEdit;

    @NotNull
    private final r0<Boolean> isLoading;
    private boolean isOrderCompleted;
    private boolean isRetry;
    private boolean isSessionRetry;

    @Nullable
    private ProcessedCards lastProcessedCards;
    private boolean listening;

    @NotNull
    private final m0<Event<Unit>> onRemoveWalletCardProcessed;

    @NotNull
    private final m0<Event<Throwable>> onWalletUpdateError;

    @NotNull
    private final m0<Event<Unit>> onWalletUpdated;

    @NotNull
    private final r0<CheckoutPreviewResponse> oneClickCardData;
    private double orderAmount;

    @NotNull
    private final m0<Double> orderTotalRemainingAmount;

    @NotNull
    private final List<DisplayCard> payWithCards;

    @NotNull
    private List<DisplayCard> payWithCreditCards;

    @NotNull
    private List<DisplayCard> payWithStoredValueCards;

    @NotNull
    private final PaymentsManager paymentsManager;

    @NotNull
    private final r0<Throwable> previewError;
    private double previousOrderAmount;

    @NotNull
    private List<DisplayCard> previouslyApprovedSvCards;

    @NotNull
    private final r0<Throwable> processError;

    @NotNull
    private final r0<Event<ProcessedCards>> processedCards;

    @NotNull
    private final r0<Boolean> readyToPay;

    @NotNull
    private final r0<Double> remainingAmount;

    @NotNull
    private final r0<Throwable> sessionError;

    @NotNull
    private final r0<Throwable> sessionExtensionError;
    private double sessionLength;
    private boolean sessionLoaded;

    @NotNull
    private final r0<Double> sessionTTL;

    @NotNull
    private String sessionToken;
    private boolean sessionUpdateInProgress;
    private boolean showWallet;

    @Nullable
    private Session tempSession;

    @NotNull
    private final m0<List<DisplayCard>> walletCards;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel$CardCount, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0019\u001a\u00020\u00002\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "", "<init>", "()V", "credit", "", "getCredit", "()I", "setCredit", "(I)V", "gift", "getGift", "setGift", "rewards", "getRewards", "setRewards", PaymentsConstants.SV_TOTAL, "getSvTotal", "setSvTotal", PaymentsConstants.SV_TOTAL_TYPES, "getSvTotalTypes", "setSvTotalTypes", PaymentsConstants.TOTAL, "getTotal", "setTotal", "createCount", "map", "", "", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1446:1\n1#2:1447\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Companion createCount(@NotNull Map<String, Double> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Double d = map.get(PaymentsConstants.CC);
            if (d != null) {
                PaymentViewModel.INSTANCE.setCredit(MathKt.roundToInt(d.doubleValue()));
            }
            Double d2 = map.get(PaymentsConstants.GC);
            if (d2 != null) {
                PaymentViewModel.INSTANCE.setGift(MathKt.roundToInt(d2.doubleValue()));
            }
            Double d3 = map.get("REWARDS_CARD");
            if (d3 != null) {
                PaymentViewModel.INSTANCE.setRewards(MathKt.roundToInt(d3.doubleValue()));
            }
            Double d4 = map.get(PaymentsConstants.SV_TOTAL);
            if (d4 != null) {
                PaymentViewModel.INSTANCE.setSvTotal(MathKt.roundToInt(d4.doubleValue()));
            }
            Double d5 = map.get(PaymentsConstants.SV_TOTAL_TYPES);
            if (d5 != null) {
                PaymentViewModel.INSTANCE.setSvTotalTypes(MathKt.roundToInt(d5.doubleValue()));
            }
            Double d6 = map.get(PaymentsConstants.TOTAL);
            if (d6 != null) {
                PaymentViewModel.INSTANCE.setTotal(MathKt.roundToInt(d6.doubleValue()));
            }
            return this;
        }

        public final int getCredit() {
            return PaymentViewModel.credit;
        }

        public final int getGift() {
            return PaymentViewModel.gift;
        }

        public final int getRewards() {
            return PaymentViewModel.rewards;
        }

        public final int getSvTotal() {
            return PaymentViewModel.svTotal;
        }

        public final int getSvTotalTypes() {
            return PaymentViewModel.svTotalTypes;
        }

        public final int getTotal() {
            return PaymentViewModel.total;
        }

        public final void setCredit(int i) {
            PaymentViewModel.credit = i;
        }

        public final void setGift(int i) {
            PaymentViewModel.gift = i;
        }

        public final void setRewards(int i) {
            PaymentViewModel.rewards = i;
        }

        public final void setSvTotal(int i) {
            PaymentViewModel.svTotal = i;
        }

        public final void setSvTotalTypes(int i) {
            PaymentViewModel.svTotalTypes = i;
        }

        public final void setTotal(int i) {
            PaymentViewModel.total = i;
        }

        private Companion() {
        }
    }

    @Inject
    public PaymentViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull PaymentsManager paymentsManager, @NotNull PaymentsEnvironment paymentsEnvironment) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        Intrinsics.checkNotNullParameter(paymentsEnvironment, "env");
        this.bus = stickyEventBus;
        this.paymentsManager = paymentsManager;
        this.env = paymentsEnvironment;
        this.alertTimeInMs = 1000.0d;
        this.sessionLength = 30.0d;
        this.sessionToken = "";
        this.authzToken = "";
        this.clientId = "";
        r0<List<DisplayCard>> r0Var = new r0<>();
        this._displayCreditCards = r0Var;
        this.displayCreditCards = r0Var;
        r0<List<DisplayCard>> r0Var2 = new r0<>();
        this._walletCards = r0Var2;
        this.walletCards = r0Var2;
        r0<DisplayCard> r0Var3 = new r0<>();
        this._dvicCard = r0Var3;
        this.dvicCard = r0Var3;
        r0<Event<Unit>> r0Var4 = new r0<>();
        this._onWalletUpdated = r0Var4;
        this.onWalletUpdated = r0Var4;
        r0<Event<Throwable>> r0Var5 = new r0<>();
        this._onWalletUpdateError = r0Var5;
        this.onWalletUpdateError = r0Var5;
        r0<Event<Unit>> r0Var6 = new r0<>();
        this._onRemoveWalletCardProcessed = r0Var6;
        this.onRemoveWalletCardProcessed = r0Var6;
        r0<Event<Boolean>> r0Var7 = new r0<>();
        this._compactReload = r0Var7;
        this.compactReload = r0Var7;
        r0<Event<Throwable>> r0Var8 = new r0<>();
        this._compactReloadError = r0Var8;
        this.compactReloadError = r0Var8;
        r0<Double> r0Var9 = new r0<>();
        this._orderTotalRemainingAmount = r0Var9;
        this.orderTotalRemainingAmount = r0Var9;
        r0<List<Address>> r0Var10 = new r0<>();
        this._addressList = r0Var10;
        this.addressList = r0Var10;
        this.errorCodeFromBackend = PaymentsAnalyticsEventKt.E500;
        this.activeSession = new r0<>();
        this.displayStoredValueCards = new r0<>();
        this.readyToPay = new r0<>();
        this.oneClickCardData = new r0<>();
        this.sessionError = new r0<>();
        this.previewError = new r0<>();
        this.sessionTTL = new r0<>();
        this.sessionExtensionError = new r0<>();
        this.processError = new r0<>();
        this.remainingAmount = new r0<>();
        r0<Boolean> r0Var11 = new r0<>();
        r0Var11.setValue(Boolean.FALSE);
        this.isLoading = r0Var11;
        this.processedCards = new r0<>();
        this.payWithCards = new ArrayList();
        this.payWithCreditCards = new ArrayList();
        this.payWithStoredValueCards = new ArrayList();
        this.previouslyApprovedSvCards = new ArrayList();
        this.firstTimeWalletEdit = true;
        this.firstTimePaymentSubmit = true;
        this.cvvRequired = true;
        stickyEventBus.register(this);
        this.listening = true;
    }

    public static /* synthetic */ void addCreditCard$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        paymentViewModel.addCreditCard(displayCard, z, z2);
    }

    private final void addFundsToCredit(double amount) {
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(this.payWithCreditCards);
        if (displayCard != null) {
            displayCard.getDetails().setAmount(Double.valueOf(amount));
        }
    }

    private final void adjustRemainingDelta(double delta) {
        Double dValueOf;
        DisplayCard displayCard;
        double dRound = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        if (!this.payWithStoredValueCards.isEmpty()) {
            List list = (List) this.displayCreditCards.getValue();
            if (list != null && (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list)) != null) {
                delta = DoubleExtensionsKt.round(delta + displayCard.getAppliedAmount(), 2);
                displayCard.setAppliedAmount(0.0d);
            }
            List<DisplayCard> list2 = this.payWithStoredValueCards;
            ArrayList<DisplayCard> arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!((DisplayCard) obj).getWasRemoved()) {
                    arrayList.add(obj);
                }
            }
            for (DisplayCard displayCard2 : arrayList) {
                double dRound2 = DoubleExtensionsKt.round(delta + displayCard2.getAppliedAmount(), 2);
                CardDetails details = displayCard2.getDetails();
                if (displayCard2.getAppliedAmount() > displayCard2.getBalance() || (displayCard2.getBalance() < dRound2 && displayCard2.getAppliedAmount() < dRound2)) {
                    displayCard2.setAppliedAmount(displayCard2.getBalance());
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else {
                    displayCard2.setAppliedAmount(dRound2);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                }
                details.setAmount(dValueOf);
                delta = dRound2 - displayCard2.getAppliedAmount();
                dRound += DoubleExtensionsKt.round(displayCard2.getAppliedAmount(), 2);
            }
        }
        r0<Double> r0Var = this.remainingAmount;
        double d = this.orderAmount;
        if (dRound != d) {
            if (dRound > d) {
                adjustRemainingNegativeDelta(DoubleExtensionsKt.round(dRound - d, 2));
            } else {
                dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(d - dRound, 2));
            }
        }
        r0Var.setValue(dValueOf2);
        coverRemainingBalanceWithCreditCard$default(this, false, 1, null);
    }

    private final void adjustRemainingNegativeDelta(double delta) {
        Double dValueOf;
        double d = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        double dRound = DoubleExtensionsKt.round(0.0d - delta, 2);
        List listEmptyList = (List) this.displayCreditCards.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!this.payWithStoredValueCards.isEmpty()) {
            List<DisplayCard> list = this.payWithStoredValueCards;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((DisplayCard) obj).getWasRemoved()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            double dRound2 = 0.0d;
            while (it.hasNext()) {
                dRound2 = DoubleExtensionsKt.round(dRound2 + ((DisplayCard) it.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard : CollectionsKt.asReversed(listEmptyList)) {
                double appliedAmount = displayCard.getAppliedAmount();
                if (dRound >= displayCard.getAppliedAmount()) {
                    displayCard.getDetails().setAmount(dValueOf2);
                    displayCard.setAppliedAmount(d);
                } else {
                    displayCard.getDetails().setAmount(Double.valueOf(DoubleExtensionsKt.round(displayCard.getAppliedAmount() - dRound, 2)));
                    displayCard.setAppliedAmount(DoubleExtensionsKt.round(displayCard.getAppliedAmount() - dRound, 2));
                }
                dRound = DoubleExtensionsKt.round(dRound - DoubleExtensionsKt.round(appliedAmount - displayCard.getAppliedAmount(), 2), 2);
                d = 0.0d;
            }
            Iterator it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                dRound2 = DoubleExtensionsKt.round(dRound2 + ((DisplayCard) it2.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard2 : CollectionsKt.asReversedMutable(this.payWithStoredValueCards)) {
                double dRound3 = DoubleExtensionsKt.round(displayCard2.getAppliedAmount() - dRound, 2);
                double appliedAmount2 = displayCard2.getAppliedAmount();
                CardDetails details = displayCard2.getDetails();
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dRound3))) {
                    displayCard2.setAppliedAmount(0.0d);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else if (displayCard2.getAppliedAmount() > displayCard2.getBalance() || (displayCard2.getBalance() < dRound3 && displayCard2.getAppliedAmount() < dRound3)) {
                    displayCard2.setAppliedAmount(displayCard2.getBalance());
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else {
                    displayCard2.setAppliedAmount(dRound3);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                }
                details.setAmount(dValueOf);
                dRound = DoubleExtensionsKt.round(DoubleExtensionsKt.round(dRound - appliedAmount2, 2) + displayCard2.getAppliedAmount(), 2);
            }
            double appliedAmount3 = 0.0d;
            Iterator<T> it3 = this.payWithStoredValueCards.iterator();
            while (it3.hasNext()) {
                appliedAmount3 += ((DisplayCard) it3.next()).getAppliedAmount();
            }
            d = appliedAmount3;
        }
        r0<Double> r0Var = this.remainingAmount;
        double d2 = this.orderAmount;
        if (d != d2 && d <= d2) {
            dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(d2 - d, 2));
        }
        r0Var.setValue(dValueOf2);
        coverRemainingBalanceWithCreditCard$default(this, false, 1, null);
    }

    private final BasicCardDetails convertDisplayToDetails(DisplayCard display) {
        String displayNumber = display.getDisplayNumber();
        Phone profilePhone = display.getDetails().getProfilePhone();
        Address billingAddress = display.getDetails().getBillingAddress();
        String exprDate = display.getDetails().getExprDate();
        CardTypeEnum type = display.getDetails().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        IssuerNameEnum issuer = display.getIssuer();
        double balance = display.getBalance();
        double appliedAmount = display.getAppliedAmount();
        String cardProductName = display.getDetails().getCardProductName();
        if (cardProductName == null) {
            IssuerNameEnum issuer2 = display.getIssuer();
            cardProductName = issuer2 != null ? issuer2.name() : null;
            if (cardProductName == null) {
                cardProductName = "";
            }
        }
        return new BasicCardDetails(displayNumber, "", profilePhone, billingAddress, exprDate, type, issuer, balance, appliedAmount, cardProductName, display.getDetails().isStoredCard());
    }

    public static /* synthetic */ void coverRemainingBalanceWithCreditCard$default(PaymentViewModel paymentViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        paymentViewModel.coverRemainingBalanceWithCreditCard(z);
    }

    private final DisplayCard createDisplayCard(CardToken token, boolean isCardOnFile, String cardArtName, Double creditLimit) {
        Address billingAddress;
        String addressLine2;
        String addressLine3;
        Guest user;
        Guest user2;
        Session session = (Session) this.activeSession.getValue();
        String countryCode = (session == null || (user2 = session.getUser()) == null) ? null : user2.getCountryCode();
        Session session2 = (Session) this.activeSession.getValue();
        Phone phone = new Phone(countryCode, (session2 == null || (user = session2.getUser()) == null) ? null : user.getPhone());
        Address billingAddress2 = token.getBillingAddress();
        if ((billingAddress2 != null && (addressLine3 = billingAddress2.getAddressLine2()) != null && addressLine3.length() == 0) || ((billingAddress = token.getBillingAddress()) != null && (addressLine2 = billingAddress.getAddressLine2()) != null && StringsKt.isBlank(addressLine2))) {
            token.getBillingAddress().setAddressLine2(null);
        }
        CardDetails.CardDetailsBuilder nickname = new CardDetails.CardDetailsBuilder().setCardToken(token.getToken()).setTokenVault(token.getTokenVault()).setExprDate(token.getExpiration()).setCardholderName(token.getCardholderName()).setCardProductName(token.getCardProductName()).setBillingAddress(token.getBillingAddress()).setIssuer(token.getIssuer()).setType(token.getType()).setFromChargeAccount(Intrinsics.areEqual(token.getSource(), PaymentViewModelKt.CHARGE_ACCOUNT)).setStoredCard(Intrinsics.areEqual(token.getSource(), PaymentViewModelKt.WALLET)).setProfilePhone(phone).setWalletDefault(token.isWalletDefault()).setRemovable(token.removable).setNickname(token.nickname);
        Boolean bool = token.balanceFailure;
        CardDetails cardDetailsBuild = nickname.setBalanceFailure(Boolean.valueOf(bool != null ? bool.booleanValue() : false)).build();
        String displayNumber = token.getDisplayNumber();
        Intrinsics.checkNotNullExpressionValue(displayNumber, "getDisplayNumber(...)");
        IssuerNameEnum issuer = token.getIssuer();
        Intrinsics.checkNotNull(cardDetailsBuild);
        boolean zIsDisneyVisa = token.isDisneyVisa();
        String countryFromDialCode = getCountryFromDialCode(phone.getCountryCode());
        Double remainingBalance = token.getRemainingBalance();
        return new DisplayCard(displayNumber, issuer, cardDetailsBuild, zIsDisneyVisa, isCardOnFile, false, countryFromDialCode, cardArtName, remainingBalance != null ? remainingBalance.doubleValue() : 0.0d, 0.0d, 0L, creditLimit, false, false, false, false, 0.0d, false, false, false, false, 2094624, null);
    }

    static /* synthetic */ DisplayCard createDisplayCard$default(PaymentViewModel paymentViewModel, CardToken cardToken, boolean z, String str, Double d, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            d = null;
        }
        return paymentViewModel.createDisplayCard(cardToken, z, str, d);
    }

    private final boolean filterCreditCardsWithSvBackup() {
        List<DisplayCard> list = this.payWithStoredValueCards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.GC) {
                    return !DoubleExtensionsKt.isNotPositive((Double) this.remainingAmount.getValue()) || CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired();
                }
            }
        }
        List<DisplayCard> list2 = this.payWithStoredValueCards;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.SV) {
                    if (!DoubleExtensionsKt.isNotPositive((Double) this.remainingAmount.getValue()) || CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                        break;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private final String getCountryFromDialCode(String dialCode) {
        String iso2;
        Content content;
        AddressData addressData;
        List<Country> countries;
        Session session = (Session) this.activeSession.getValue();
        Country country = null;
        Object obj = null;
        country = null;
        country = null;
        country = null;
        if (session != null && (content = session.getContent()) != null && (addressData = content.getAddressData()) != null && (countries = addressData.getCountries()) != null) {
            for (Object obj2 : countries) {
                if (Intrinsics.areEqual(((Country) obj2).getPhonePrefix(), dialCode)) {
                    obj = obj2;
                    break;
                }
            }
            country = (Country) obj;
        }
        if (country != null && (iso2 = country.getIso2()) != null) {
            return iso2;
        }
        String country2 = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country2, "getCountry(...)");
        return country2;
    }

    private final List<DisplayCard> getStoredValueCardsByType(CardTypeEnum type) {
        List list = (List) this.displayStoredValueCards.getValue();
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getDetails().getType() == type) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void invalidateStoredValueCard$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentViewModel.invalidateStoredValueCard(displayCard, z);
    }

    private final boolean isMultiCcDecline(int CcNum, int GcNum, int RcNum, boolean ccDecline) {
        if (CcNum != 0) {
            return (GcNum > 1 || RcNum > 1) && ccDecline;
        }
        return false;
    }

    private final boolean isMultiSvcDecline(int CcNum, int GcNum, int RcNum, boolean ccDecline) {
        if (CcNum != 0) {
            return (GcNum > 1 || RcNum > 1) && !ccDecline;
        }
        return false;
    }

    private final boolean isSingleCcDecline(int CcNum, int GcNum, int RcNum) {
        return CcNum != 0 && GcNum == 0 && RcNum == 0;
    }

    private final boolean isSingleSvcDecline(int CcNum, int GcNum, int RcNum) {
        if (CcNum == 0) {
            return GcNum > 1 || RcNum > 1;
        }
        return false;
    }

    private final void loadSessionInProgress(Session session) {
        try {
            CardValidator cardValidator = CardValidator.INSTANCE;
            FinancialSettingsHelper financialSettingsHelper = cardValidator.getFinancialSettingsHelper();
            Map<String, ? extends Object> financialSettings = session.getFinancialSettings();
            Intrinsics.checkNotNullExpressionValue(financialSettings, "getFinancialSettings(...)");
            financialSettingsHelper.setFinancialSettings(financialSettings);
            this.cardCount = INSTANCE.createCount(new HashMap(PaymentViewModelKt.cardCountLimitsFromFinancialSettings(session.getFinancialSettings())));
            ClientSettingsHelper clientSettingsHelper = cardValidator.getClientSettingsHelper();
            Map<String, ? extends Object> clientSettings = session.getClientSettings();
            Intrinsics.checkNotNullExpressionValue(clientSettings, "getClientSettings(...)");
            clientSettingsHelper.setClientSettings(clientSettings);
            Content content = session.getContent();
            cardValidator.setValidatorRules(content != null ? content.getRules() : null);
            if (!cardValidator.getWalletMergeFlowCompleted()) {
                cardValidator.setShouldShowWalletMerge(session.getUser().doesHaveUnconsentedWalletCards());
            }
            String walletJwt = session.getWalletJwt();
            if (walletJwt != null) {
                cardValidator.setWalletJwt(walletJwt);
            }
            cardValidator.setContentCopy(session);
            Companion companion = this.cardCount;
            if (companion == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardCount");
                companion = null;
            }
            cardValidator.setCardCountLimits(companion);
            cardValidator.setContentAddressList(session);
            cardValidator.setContentGlobals(session);
            Double fullAmount = session.getProduct().getFullAmount();
            Intrinsics.checkNotNullExpressionValue(fullAmount, "getFullAmount(...)");
            cardValidator.setOrderTotal(fullAmount.doubleValue());
            Double fullAmount2 = session.getProduct().getFullAmount();
            Intrinsics.checkNotNullExpressionValue(fullAmount2, "getFullAmount(...)");
            this.orderAmount = fullAmount2.doubleValue();
            Double fullAmount3 = session.getProduct().getFullAmount();
            Intrinsics.checkNotNullExpressionValue(fullAmount3, "getFullAmount(...)");
            this.previousOrderAmount = fullAmount3.doubleValue();
            Object obj = session.getClientSettings().get("ALERT_BEFORE_SESS_EXP_MS");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                this.alertTimeInMs = Double.parseDouble(str);
                r0<Double> r0Var = this.sessionTTL;
                Object obj2 = session.getFinancialSettings().get("paymentSessionTTL");
                Double dValueOf = obj2 instanceof Double ? (Double) obj2 : null;
                if (dValueOf == null) {
                    dValueOf = Double.valueOf(this.sessionLength);
                }
                r0Var.setValue(dValueOf);
            }
            activateSessionLiveData$dpay_ui_release(session);
        } catch (ClassCastException e) {
            this.sessionError.setValue(e);
        }
    }

    private final void moveDisplayCardsToWallet() {
        List list = (List) this.displayCreditCards.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                addWalletCreditCard((DisplayCard) it.next());
            }
        }
    }

    public static /* synthetic */ void processCards$default(PaymentViewModel paymentViewModel, Long l, FraudParameter[] fraudParameterArr, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        paymentViewModel.processCards(l, fraudParameterArr);
    }

    private final void reloadActiveCardData(List<? extends CardToken> cardsOnFile, List<DisplayCard> cardsToKeep) {
        List<? extends CardToken> list = cardsOnFile;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CardToken cardToken = (CardToken) obj;
            if (cardToken.getType() != CardTypeEnum.DVIC && cardToken.walletEntryIdType != WalletEntryIdentifierTypeEnum.INSTANT_CARD_APPLICATION) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            CardToken cardToken2 = (CardToken) it.next();
            String source = cardToken2.getSource();
            if (source == null || source.length() == 0) {
                z = true;
            }
            PaymentViewModel paymentViewModel = this;
            arrayList2.add(createDisplayCard$default(paymentViewModel, cardToken2, !z, null, null, 12, null));
            this = paymentViewModel;
        }
        PaymentViewModel paymentViewModel2 = this;
        List mutableList = CollectionsKt.toMutableList(arrayList2);
        mutableList.addAll(cardsToKeep);
        if (paymentViewModel2.displayStyle == PaymentDisplayType.SHOP_DISNEY) {
            paymentViewModel2._walletCards.setValue(mutableList);
        }
        r0<List<DisplayCard>> r0Var = paymentViewModel2._displayCreditCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : mutableList) {
            DisplayCard displayCard = (DisplayCard) obj2;
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD && (!CardHelperKt.isExpired(displayCard) || paymentViewModel2.displayExpiredCard)) {
                arrayList3.add(obj2);
            }
        }
        r0Var.setValue(CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull(arrayList3)));
        List list2 = (List) paymentViewModel2._displayCreditCards.getValue();
        if (list2 != null && !list2.isEmpty() && !CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired()) {
            validateCreditCard$default(paymentViewModel2, (DisplayCard) list2.get(0), false, 2, null);
        }
        if (paymentViewModel2.displayStyle != PaymentDisplayType.SHOP_DISNEY) {
            paymentViewModel2._walletCards.setValue(mutableList);
        }
        r0<DisplayCard> r0Var2 = paymentViewModel2._dvicCard;
        ArrayList<CardToken> arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            if (((CardToken) obj3).getType() == CardTypeEnum.DVIC) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (CardToken cardToken3 : arrayList4) {
            arrayList5.add(paymentViewModel2.createDisplayCard(cardToken3, true, cardToken3.getCardArtName(), cardToken3.getCreditLimit()));
        }
        r0Var2.setValue(CollectionsKt.firstOrNull(CollectionsKt.toMutableList(arrayList5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void reloadActiveCardData$default(PaymentViewModel paymentViewModel, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        paymentViewModel.reloadActiveCardData(list, list2);
    }

    private final void removeRewardsCardFromWallet() {
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.paymentsui.viewmodel.g
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PaymentViewModel.removeRewardsCardFromWallet$lambda$0((DisplayCard) obj));
            }
        };
        List list = (List) this._walletCards.getValue();
        if (list != null) {
            r0<List<DisplayCard>> r0Var = this._walletCards;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            r0Var.postValue(CollectionsKt.toMutableList(arrayList));
        }
        List list2 = (List) this.displayStoredValueCards.getValue();
        if (list2 != null) {
            r0<List<DisplayCard>> r0Var2 = this.displayStoredValueCards;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((Boolean) function1.invoke(obj2)).booleanValue()) {
                    arrayList2.add(obj2);
                }
            }
            r0Var2.postValue(arrayList2);
        }
        List<DisplayCard> list3 = this.payWithStoredValueCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            if (((Boolean) function1.invoke(obj3)).booleanValue()) {
                arrayList3.add(obj3);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList(arrayList3);
        isReadyToPay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeRewardsCardFromWallet$lambda$0(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        return displayCard.getDetails().getType() != CardTypeEnum.REWARDS_CARD;
    }

    private final void updateCreditCardIfPresent(DisplayCard card) {
        List list = (List) this._displayCreditCards.getValue();
        if (list != null) {
            for (Object obj : list) {
                if (Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), card.getDetails().getCardToken())) {
                    List mutableList = CollectionsKt.toMutableList(list);
                    TypeIntrinsics.asMutableCollection(mutableList).remove((DisplayCard) obj);
                    mutableList.add(card);
                    CardHelperKt.addUniqueCardToList(card, this.payWithCreditCards, true);
                    this._displayCreditCards.setValue(CollectionsKt.toList(mutableList));
                }
            }
            obj = null;
            List mutableList2 = CollectionsKt.toMutableList(list);
            TypeIntrinsics.asMutableCollection(mutableList2).remove((DisplayCard) obj);
            mutableList2.add(card);
            CardHelperKt.addUniqueCardToList(card, this.payWithCreditCards, true);
            this._displayCreditCards.setValue(CollectionsKt.toList(mutableList2));
        }
    }

    public static /* synthetic */ void updateWalletCard$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, Long l, FraudParameter[] fraudParameterArr, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        paymentViewModel.updateWalletCard(displayCard, l, fraudParameterArr);
    }

    public static /* synthetic */ void validateCreditCard$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentViewModel.validateCreditCard(displayCard, z);
    }

    private final boolean validatePhone(DisplayCard card) {
        CardValidator cardValidator = CardValidator.INSTANCE;
        boolean z = true;
        if (!cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired()) {
            return true;
        }
        Phone profilePhone = card.getDetails().getProfilePhone();
        if (!Intrinsics.areEqual(card.getPhoneCountry(), Locale.US.getCountry()) && !Intrinsics.areEqual(card.getPhoneCountry(), Locale.CANADA.getCountry())) {
            z = false;
        }
        return cardValidator.validatePhone(profilePhone.getPhoneNumber(), z);
    }

    public static /* synthetic */ void validateStoredValueCard$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentViewModel.validateStoredValueCard(displayCard, z);
    }

    public final void activateSessionLiveData$dpay_ui_release() {
        Session session = this.tempSession;
        if (session != null) {
            activateSessionLiveData$dpay_ui_release(session);
        }
    }

    public final void addAllStoredValueCard(@NotNull ArrayList<DisplayCard> cards) {
        List arrayList;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Iterator<DisplayCard> it = cards.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DisplayCard next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            DisplayCard displayCard = next;
            List list = (List) this.displayStoredValueCards.getValue();
            if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                arrayList = new ArrayList();
            }
            CardHelperKt.addUniqueCardToList$default(displayCard, arrayList, false, 4, null);
            this.displayStoredValueCards.setValue(CollectionsKt.toList(arrayList));
            CardHelperKt.addUniqueCardToList$default(displayCard, this.payWithStoredValueCards, false, 4, null);
        }
        isReadyToPay();
    }

    public final void addCreditCard(@NotNull DisplayCard card, boolean addToPayCards, boolean prepend) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this._displayCreditCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        CardHelperKt.addUniqueCardToList(card, arrayList, prepend);
        this._displayCreditCards.setValue(CollectionsKt.toList(arrayList));
        if (addToPayCards) {
            validateCreditCard(card, prepend);
        }
        isReadyToPay();
    }

    public final void addStoredValueCard(@NotNull DisplayCard card) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this.displayStoredValueCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        CardHelperKt.addUniqueCardToList$default(card, arrayList, false, 4, null);
        this.displayStoredValueCards.setValue(CollectionsKt.toList(arrayList));
        CardHelperKt.addUniqueCardToList$default(card, this.payWithStoredValueCards, false, 4, null);
        isReadyToPay();
    }

    public final void addToApprovedList(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        CardHelperKt.addUniqueCardToList$default(card, this.previouslyApprovedSvCards, false, 4, null);
    }

    public final void addWalletCreditCard(@NotNull DisplayCard card) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this._walletCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        CardHelperKt.addUniqueCardToList(card, arrayList, true);
        this._walletCards.setValue(CollectionsKt.toList(arrayList));
    }

    public final void adjustRemainingBalance() {
        double dRound;
        Double dValueOf;
        double appliedAmount;
        CardDetails details;
        Double dValueOf2 = Double.valueOf(0.0d);
        if (this.payWithStoredValueCards.isEmpty()) {
            dRound = 0.0d;
        } else {
            dRound = 0.0d;
            for (DisplayCard displayCard : CollectionsKt.sortedWith(this.payWithStoredValueCards, new Comparator() { // from class: com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel$adjustRemainingBalance$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(!((DisplayCard) t).getTouched()), Boolean.valueOf(!((DisplayCard) t2).getTouched()));
                }
            })) {
                List list = (List) this.displayStoredValueCards.getValue();
                DisplayCard displayCard2 = null;
                Object obj = null;
                if (list != null) {
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((DisplayCard) obj2).getDetails().getCardToken(), displayCard.getDetails().getCardToken())) {
                            obj = obj2;
                            break;
                        }
                    }
                    displayCard2 = (DisplayCard) obj;
                }
                double dRound2 = DoubleExtensionsKt.round(this.orderAmount - dRound, 2);
                CardDetails details2 = displayCard.getDetails();
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dRound2))) {
                    displayCard.setAppliedAmount(0.0d);
                    displayCard.setApplyAmount(false);
                    this.payWithStoredValueCards.remove(displayCard);
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                } else if (!displayCard.getApplyAmount() || (!DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount())) && displayCard.getTouched())) {
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                } else {
                    if (displayCard.getBalance() >= dRound2) {
                        displayCard.setAppliedAmount(dRound2);
                        appliedAmount = displayCard.getAppliedAmount();
                    } else {
                        displayCard.setAppliedAmount(displayCard.getBalance());
                        appliedAmount = displayCard.getAppliedAmount();
                    }
                    dValueOf = Double.valueOf(appliedAmount);
                }
                details2.setAmount(dValueOf);
                if (displayCard2 != null && (details = displayCard2.getDetails()) != null) {
                    details.setAmount(Double.valueOf(displayCard.getAppliedAmount()));
                }
                if (displayCard2 != null) {
                    displayCard2.setAppliedAmount(displayCard.getAppliedAmount());
                }
                dRound += DoubleExtensionsKt.round(displayCard.getAppliedAmount(), 2);
            }
        }
        r0<Double> r0Var = this.remainingAmount;
        double d = this.orderAmount;
        if (dRound == d) {
            addFundsToCredit(0.0d);
        } else if (dRound > d) {
            adjustRemainingNegativeDelta(DoubleExtensionsKt.round(dRound - d, 2));
            addFundsToCredit(0.0d);
        } else {
            addFundsToCredit(DoubleExtensionsKt.round(d - dRound, 2));
            dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(this.orderAmount - dRound, 2));
        }
        r0Var.setValue(dValueOf2);
    }

    @NotNull
    public final List<BasicCardDetails> basicCardDetails() {
        Object next;
        List listEmptyList = CollectionsKt.emptyList();
        List<DisplayCard> list = this.payWithCreditCards;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DisplayCard displayCard : list) {
            String displayNumber = displayCard.getDisplayNumber();
            String cardholderName = displayCard.getDetails().getCardholderName();
            Phone profilePhone = displayCard.getDetails().getProfilePhone();
            Address billingAddress = displayCard.getDetails().getBillingAddress();
            String exprDate = displayCard.getDetails().getExprDate();
            CardTypeEnum type = displayCard.getDetails().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            IssuerNameEnum issuer = displayCard.getIssuer();
            Double d = (Double) this.remainingAmount.getValue();
            double dDoubleValue = d != null ? d.doubleValue() : displayCard.getAppliedAmount();
            String cardProductName = displayCard.getDetails().getCardProductName();
            if (cardProductName == null) {
                cardProductName = "";
            }
            arrayList.add(new BasicCardDetails(displayNumber, cardholderName, profilePhone, billingAddress, exprDate, type, issuer, 0.0d, dDoubleValue, cardProductName, displayCard.getDetails().isStoredCard(), 128, null));
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!filterCreditCardsWithSvBackup());
        BasicCardDetails basicCardDetails = (BasicCardDetails) next;
        if (basicCardDetails != null) {
            listEmptyList = CollectionsKt.listOf(basicCardDetails);
        }
        List list2 = listEmptyList;
        List<DisplayCard> list3 = this.previouslyApprovedSvCards;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(convertDisplayToDetails((DisplayCard) it2.next()));
        }
        List listPlus = CollectionsKt.plus(list2, arrayList2);
        List<DisplayCard> list4 = this.payWithStoredValueCards;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(convertDisplayToDetails((DisplayCard) it3.next()));
        }
        return CollectionsKt.plus(listPlus, arrayList3);
    }

    public final void clearOneClickCardData$dpay_ui_release() {
        this.oneClickCardData.setValue((Object) null);
    }

    public final void clearOneClickError$dpay_ui_release() {
        this.previewError.setValue((Object) null);
    }

    public final void clearPayWithCreditCardsList() {
        this.payWithCreditCards.clear();
    }

    public final void coverRemainingBalanceWithCreditCard(boolean runValidation) {
        DisplayCard displayCard;
        List list = (List) this.displayCreditCards.getValue();
        if (list == null || (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list)) == null) {
            Double d = (Double) this.remainingAmount.getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                if (runValidation) {
                    this._orderTotalRemainingAmount.setValue(Double.valueOf(dDoubleValue));
                }
            }
        } else {
            Double d2 = (Double) this.remainingAmount.getValue();
            displayCard.setAppliedAmount(d2 != null ? d2.doubleValue() : 0.0d);
            if (runValidation) {
                this._orderTotalRemainingAmount.setValue(Double.valueOf(0.0d));
            }
        }
        if (runValidation) {
            isReadyToPay();
        }
    }

    public final void deleteWalletCards() {
        this.payWithCreditCards.clear();
        this._walletCards.setValue(CollectionsKt.emptyList());
        this._displayCreditCards.setValue(CollectionsKt.emptyList());
        isReadyToPay();
    }

    public final void extendSessionTTL(@Nullable Integer minutes) {
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.extendSessionTTL(this.authzToken, minutes);
    }

    @NotNull
    public final m0<List<Address>> getAddressList() {
        return this.addressList;
    }

    public final double getAlertTimeInMs() {
        return this.alertTimeInMs;
    }

    @NotNull
    public final String getAuthzToken() {
        return this.authzToken;
    }

    public final boolean getCalculating() {
        return this.calculating;
    }

    @NotNull
    public final Companion getCardCountLimit() {
        Companion companion = this.cardCount;
        if (companion != null) {
            return companion;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardCount");
        return null;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final m0<Event<Boolean>> getCompactReload() {
        return this.compactReload;
    }

    @NotNull
    public final m0<Event<Throwable>> getCompactReloadError() {
        return this.compactReloadError;
    }

    @NotNull
    public final List<com.disney.wdpro.support.international_phone_numbers.e> getCountryCodes() {
        Content content;
        AddressData addressData;
        List<Country> countries;
        Session session = (Session) this.activeSession.getValue();
        if (session == null || (content = session.getContent()) == null || (addressData = content.getAddressData()) == null || (countries = addressData.getCountries()) == null) {
            return CollectionsKt.emptyList();
        }
        List<Country> list = countries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Country country : list) {
            arrayList.add(new com.disney.wdpro.support.international_phone_numbers.e(country.getName(), country.getIso2(), country.getPhonePrefix()));
        }
        return arrayList;
    }

    @NotNull
    public final List<DisplayCard> getCreditCards() {
        List<DisplayCard> list = (List) this._displayCreditCards.getValue();
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final m0<List<DisplayCard>> getDisplayCreditCards() {
        return this.displayCreditCards;
    }

    public final boolean getDisplayExpiredCard() {
        return this.displayExpiredCard;
    }

    @NotNull
    public final r0<List<DisplayCard>> getDisplayStoredValue() {
        return this.displayStoredValueCards;
    }

    @NotNull
    public final r0<List<DisplayCard>> getDisplayStoredValueCards$dpay_ui_release() {
        return this.displayStoredValueCards;
    }

    @Nullable
    public final PaymentDisplayType getDisplayStyle() {
        return this.displayStyle;
    }

    @NotNull
    public final m0<DisplayCard> getDvicCard() {
        return this.dvicCard;
    }

    @NotNull
    public final List<DisplayCard> getGiftCards() {
        return getStoredValueCardsByType(CardTypeEnum.GIFT_CARD);
    }

    @NotNull
    public final m0<Event<Unit>> getOnRemoveWalletCardProcessed() {
        return this.onRemoveWalletCardProcessed;
    }

    @NotNull
    public final m0<Event<Throwable>> getOnWalletUpdateError() {
        return this.onWalletUpdateError;
    }

    @NotNull
    public final m0<Event<Unit>> getOnWalletUpdated() {
        return this.onWalletUpdated;
    }

    @NotNull
    public final r0<CheckoutPreviewResponse> getOneClickCardData() {
        return this.oneClickCardData;
    }

    @NotNull
    public final r0<Throwable> getOneClickError() {
        return this.previewError;
    }

    /* JADX INFO: renamed from: getOrderTotal, reason: from getter */
    public final double getOrderAmount() {
        return this.orderAmount;
    }

    @NotNull
    public final m0<Double> getOrderTotalRemainingAmount() {
        return this.orderTotalRemainingAmount;
    }

    @NotNull
    public final List<DisplayCard> getPayWithCards() {
        return this.payWithCards;
    }

    @NotNull
    public final List<DisplayCard> getPayWithCcCards() {
        return this.payWithCreditCards;
    }

    @NotNull
    public final List<DisplayCard> getPayWithSvCards() {
        return this.payWithStoredValueCards;
    }

    @Nullable
    public final String getPaymentErrorCode(boolean is1405, boolean hasCreditDecline) {
        if (is1405) {
            return PaymentsAnalyticsEventKt.E1405;
        }
        List list = (List) this._displayCreditCards.getValue();
        int size = list != null ? list.size() : 0;
        int iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) this.displayStoredValueCards.getValue(), IssuerNameEnum.GC);
        int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) this.displayStoredValueCards.getValue(), IssuerNameEnum.SV);
        if (isSingleSvcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2)) {
            return PaymentsAnalyticsEventKt.E1401;
        }
        if (isSingleCcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2)) {
            return PaymentsAnalyticsEventKt.E1402;
        }
        if (isMultiSvcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2, hasCreditDecline)) {
            return PaymentsAnalyticsEventKt.E1403;
        }
        if (isMultiCcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2, hasCreditDecline)) {
            return PaymentsAnalyticsEventKt.E1404;
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getPaymentErrorCodeFromBackend, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    @NotNull
    public final r0<Throwable> getProcessError() {
        return this.processError;
    }

    @NotNull
    public final r0<Event<ProcessedCards>> getProcessedCards() {
        return this.processedCards;
    }

    @NotNull
    public final r0<Boolean> getReadyStatus() {
        return this.readyToPay;
    }

    @NotNull
    public final List<DisplayCard> getRewardsCards() {
        return getStoredValueCardsByType(CardTypeEnum.REWARDS_CARD);
    }

    @NotNull
    public final r0<Session> getSession() {
        return this.activeSession;
    }

    @NotNull
    public final r0<Throwable> getSessionError() {
        return this.sessionError;
    }

    @NotNull
    public final r0<Throwable> getSessionExtensionError() {
        return this.sessionExtensionError;
    }

    @NotNull
    public final r0<Double> getSessionTTL() {
        return this.sessionTTL;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: getShowWallet$dpay_ui_release, reason: from getter */
    public final boolean getShowWallet() {
        return this.showWallet;
    }

    @NotNull
    public final List<DisplayCard> getStoredValueCards() {
        List<DisplayCard> list = (List) this.displayStoredValueCards.getValue();
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final Double getSvTotalApplied$dpay_ui_release() {
        Iterator<T> it = this.payWithStoredValueCards.iterator();
        double appliedAmount = 0.0d;
        while (it.hasNext()) {
            appliedAmount += ((DisplayCard) it.next()).getAppliedAmount();
        }
        return Double.valueOf(appliedAmount);
    }

    @NotNull
    public final m0<List<DisplayCard>> getWalletCards() {
        return this.walletCards;
    }

    public final boolean hasCreditCardSelected() {
        Collection collection = (Collection) this._displayCreditCards.getValue();
        return !(collection == null || collection.isEmpty());
    }

    public final void invalidateCreditCard(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithCreditCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE)) {
            isReadyToPay();
        }
    }

    public final void invalidateStoredValueCard(@NotNull DisplayCard card, boolean overrideReadyToPay) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithStoredValueCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE) || overrideReadyToPay) {
            isReadyToPay();
        }
    }

    public final boolean isCardInWalletOrOrder(@NotNull String token) {
        List list;
        List mutableList;
        Intrinsics.checkNotNullParameter(token, "token");
        return token.length() > 0 && (list = (List) getDisplayStoredValue().getValue()) != null && (mutableList = CollectionsKt.toMutableList(list)) != null && CardHelperKt.isCardInList(mutableList, token);
    }

    public final boolean isCardPresentInStoredValueCards(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List list = (List) this.displayStoredValueCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), displayCard.getDetails().getCardToken())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isCardPresentInWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List list = (List) this._walletCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), displayCard.getDetails().getCardToken())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isCvvRequired, reason: from getter */
    public final boolean getCvvRequired() {
        return this.cvvRequired;
    }

    public final boolean isDrrcPresentInTheWallet() {
        List list = (List) this._walletCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public final r0<Boolean> isLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: isOrderCompleted, reason: from getter */
    public final boolean getIsOrderCompleted() {
        return this.isOrderCompleted;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    public final void isReadyToPay() {
        Object next;
        if (this.calculating) {
            return;
        }
        boolean z = true;
        this.calculating = true;
        adjustRemainingBalance();
        Iterator<T> it = this.payWithStoredValueCards.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DisplayCard) next).getIssuer() != IssuerNameEnum.SV);
        DisplayCard displayCard = (DisplayCard) next;
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getIssuer() == IssuerNameEnum.GC) {
                arrayList.add(obj);
            }
        }
        r0<Boolean> r0Var = this.readyToPay;
        if (Intrinsics.areEqual((Double) this.remainingAmount.getValue(), 0.0d) && !this.payWithStoredValueCards.isEmpty()) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (((!cardValidator.getFinancialSettingsHelper().getPayOnFulfillment() || displayCard == null || !CardValidator.isSvCardValid$dpay_ui_release$default(cardValidator, displayCard, false, 2, null) || this.payWithCreditCards.isEmpty()) && ((cardValidator.getFinancialSettingsHelper().getPayOnFulfillment() && displayCard != null) || !CardValidator.isSvCardValid$dpay_ui_release$default(cardValidator, displayCard, false, 2, null))) || ((!cardValidator.getFinancialSettingsHelper().getGiftCardBackUpRequired() || arrayList.isEmpty() || !cardValidator.isSvCardsValid$dpay_ui_release(arrayList) || this.payWithCreditCards.isEmpty()) && ((cardValidator.getFinancialSettingsHelper().getGiftCardBackUpRequired() && !arrayList.isEmpty()) || !cardValidator.isSvCardsValid$dpay_ui_release(arrayList)))) {
                if (this.payWithCreditCards.isEmpty()) {
                    z = false;
                }
            }
        } else if (this.payWithCreditCards.isEmpty()) {
            z = false;
        }
        r0Var.setValue(Boolean.valueOf(z));
        this.calculating = false;
    }

    /* JADX INFO: renamed from: isRetry, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    /* JADX INFO: renamed from: isSessionLoaded, reason: from getter */
    public final boolean getSessionLoaded() {
        return this.sessionLoaded;
    }

    /* JADX INFO: renamed from: isSessionUpdating, reason: from getter */
    public final boolean getSessionUpdateInProgress() {
        return this.sessionUpdateInProgress;
    }

    public final boolean isUserLoggedIn() {
        Guest user;
        String swid;
        Session session = (Session) this.activeSession.getValue();
        return (session == null || (user = session.getUser()) == null || (swid = user.getSwid()) == null || swid.length() <= 0) ? false : true;
    }

    public final void loadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        this.authzToken = authToken;
        CardValidator.INSTANCE.setAuthzToken(authToken);
        this.clientId = paymentClient;
        this.sessionToken = token;
        if (this.activeSession.getValue() != null) {
            Session session = (Session) this.activeSession.getValue();
            if (Intrinsics.areEqual(session != null ? session.getId() : null, token)) {
                this.sessionLoaded = true;
                return;
            }
        }
        this.sessionLoaded = false;
        removeCreditCards();
        removeStoredValueCards();
        this.sessionError.setValue((Object) null);
        this.processError.setValue((Object) null);
        this.isOrderCompleted = false;
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.loadSession(token, paymentClient, authToken, hmac, hmacVersion, this.isSessionRetry);
    }

    public final void loadSessionPreview$dpay_ui_release(@NotNull String authToken, @NotNull String clientId) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.loadCheckoutPreview(authToken, clientId);
    }

    @Subscribe
    public final void onCardRemoved(@NotNull PaymentsManager.DeleteWalletCardEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            j0 throwable = event.getThrowable();
            if (throwable instanceof j0) {
                strValueOf = String.valueOf(throwable.getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? PaymentsAnalyticsEventKt.E500 : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
        } else if (event.getPayload() != null) {
            LogInstrumentation.d("onCardRemoved", event.toString());
            if (Intrinsics.areEqual(event.getToken(), "REWARDS_CARD")) {
                removeRewardsCardFromWallet();
            } else {
                removeWalletCard$dpay_ui_release(event.getToken());
            }
        } else {
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
        }
        this.isLoading.setValue(Boolean.FALSE);
        this._onRemoveWalletCardProcessed.setValue(new Event(Unit.INSTANCE));
    }

    @Subscribe
    public final void onCardsUpdated(@NotNull PaymentsManager.UpdateWalletCardEvent event) {
        Map<String, ?> globalErrors;
        Map<String, ?> globalErrors2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            j0 throwable = event.getThrowable();
            this.errorCodeFromBackend = throwable instanceof j0 ? String.valueOf(throwable.getStatusCode()) : throwable instanceof SocketTimeoutException ? PaymentsAnalyticsEventKt.E500 : this.errorCodeFromBackend;
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
            r0<Event<Throwable>> r0Var = this._onWalletUpdateError;
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            Object obj = (contentCopyData == null || (globalErrors = contentCopyData.getGlobalErrors()) == null) ? null : globalErrors.get("walletEdit");
            Map map = obj instanceof Map ? (Map) obj : null;
            r0Var.setValue(new Event(new Throwable(map != null ? (String) map.get(PaymentsConstants.DECLINE) : null)));
        } else if (event.getPayload() != null) {
            ((ProcessedCards) event.getPayload()).getApproved();
            for (DisplayCard displayCard : event.getDisplayCardList()) {
                displayCard.getDetails().setWalletEdit(false);
                displayCard.getDetails().setSaveToProfile(false);
                addWalletCreditCard(displayCard);
                updateCreditCardIfPresent(displayCard);
            }
            LogInstrumentation.d("onCardsUpdated", event.toString());
            this._onWalletUpdated.setValue(new Event(Unit.INSTANCE));
        } else {
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
            r0<Event<Throwable>> r0Var2 = this._onWalletUpdateError;
            ContentCopyData contentCopyData2 = CardValidator.INSTANCE.getContentCopyData();
            Object obj2 = (contentCopyData2 == null || (globalErrors2 = contentCopyData2.getGlobalErrors()) == null) ? null : globalErrors2.get("walletEdit");
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            r0Var2.setValue(new Event(new Throwable(map2 != null ? (String) map2.get(PaymentsConstants.DECLINE) : null)));
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onPaymentDone(@NotNull PaymentsManager.ProcessCardEvent event) {
        String strValueOf;
        Map<String, BaseCardDetails> declined;
        Map<String, BaseCardDetails> failed;
        String paidAmount;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            j0 throwable = event.getThrowable();
            if (throwable instanceof j0) {
                strValueOf = String.valueOf(throwable.getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? PaymentsAnalyticsEventKt.E500 : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            Throwable throwable2 = event.getThrowable();
            j0 j0Var = throwable2 instanceof j0 ? (j0) throwable2 : null;
            if (j0Var == null || !DpayHighTrustErrorKt.isForbiddenHighTrust(j0Var)) {
                this.processError.setValue(event.getThrowable());
            } else {
                this.isSessionRetry = true;
                this.processError.setValue(new DpayHighTrustError(j0Var));
            }
        } else if (event.getPayload() != null) {
            double dRound = 0.0d;
            try {
                ProcessedCards processedCards = (ProcessedCards) event.getPayload();
                if (processedCards != null && (paidAmount = processedCards.getPaidAmount()) != null && (string = paidAmount.toString()) != null) {
                    dRound = DoubleExtensionsKt.round(Double.parseDouble(string), 2);
                }
            } catch (NullPointerException | NumberFormatException unused) {
            }
            if (dRound == this.orderAmount && (((declined = ((ProcessedCards) event.getPayload()).getDeclined()) == null || declined.isEmpty()) && ((failed = ((ProcessedCards) event.getPayload()).getFailed()) == null || failed.isEmpty()))) {
                this.isOrderCompleted = true;
                this.lastProcessedCards = (ProcessedCards) event.getPayload();
            }
            this.processedCards.setValue(new Event(event.getPayload()));
        } else {
            this.processedCards.postValue((Object) null);
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onPreviewLoaded(@NotNull PaymentsManager.CheckoutPreviewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload() == null) {
            j0 throwable = event.getThrowable();
            j0 j0Var = throwable instanceof j0 ? throwable : null;
            if (j0Var == null || !DpayHighTrustErrorKt.isForbiddenHighTrust(j0Var)) {
                this.previewError.setValue(event.getThrowable());
            } else {
                this.previewError.setValue(new DpayHighTrustError(j0Var));
            }
        } else {
            this.oneClickCardData.setValue(event.getPayload());
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onSessionExtended(@NotNull PaymentsManager.SessionExtensionEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            j0 throwable = event.getThrowable();
            if (throwable instanceof j0) {
                strValueOf = String.valueOf(throwable.getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? PaymentsAnalyticsEventKt.E500 : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            this.sessionExtensionError.postValue(event.getThrowable());
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
        } else if (event.getPayload() != null) {
            r0<Double> r0Var = this.sessionTTL;
            Integer num = ((MinuteBlock) event.getPayload()).minutes;
            r0Var.setValue((Double) this.sessionTTL.getValue());
            LogInstrumentation.d("onSessionExtended", event.toString());
        } else {
            LogInstrumentation.e("onSessionExtended Error", event.toString());
            this.sessionExtensionError.postValue(new Throwable("onSessionExtended error"));
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onSessionLoaded(@NotNull PaymentsManager.GetSessionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            try {
                PaymentViewModelKt.applyWalletReloadErrors(((Session) event.getPayload()).getErrors());
                this.sessionLoaded = true;
                CardValidator cardValidator = CardValidator.INSTANCE;
                cardValidator.setAuthzToken(this.authzToken);
                cardValidator.setClientId(this.clientId);
                Object payload = event.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                loadSessionInProgress((Session) payload);
            } catch (ClassCastException e) {
                this.sessionLoaded = false;
                this.sessionError.setValue(e);
            }
        } else {
            j0 throwable = event.getThrowable();
            j0 j0Var = throwable instanceof j0 ? throwable : null;
            if (j0Var == null || !DpayHighTrustErrorKt.isForbiddenHighTrust(j0Var)) {
                this.sessionError.setValue(event.getThrowable());
            } else {
                this.isSessionRetry = true;
                this.sessionError.setValue(new DpayHighTrustError(j0Var));
            }
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onWalletCardsRefreshed(@NotNull PaymentsManager.WalletRefreshEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            j0 throwable = event.getThrowable();
            if (throwable instanceof j0) {
                strValueOf = String.valueOf(throwable.getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? PaymentsAnalyticsEventKt.E500 : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            this._compactReloadError.setValue(new Event(new Throwable("FPO error")));
            LogInstrumentation.e("onWalletCardsRefreshed Error", event.toString());
        } else if (event.getPayload() != null) {
            Map<String, Boolean> errors = ((WalletRefreshResponse) event.getPayload()).getErrors();
            if (errors != null && (!errors.isEmpty())) {
                PaymentViewModelKt.applyWalletReloadErrors(((WalletRefreshResponse) event.getPayload()).getErrors());
            }
            List<DisplayCard> list = (List) this.walletCards.getValue();
            if (list != null) {
                List<CardToken> cardsOnFile = ((WalletRefreshResponse) event.getPayload()).getCardsOnFile();
                Intrinsics.checkNotNullExpressionValue(cardsOnFile, "getCardsOnFile(...)");
                reloadActiveCardData(cardsOnFile, list);
            } else {
                List<CardToken> cardsOnFile2 = ((WalletRefreshResponse) event.getPayload()).getCardsOnFile();
                Intrinsics.checkNotNullExpressionValue(cardsOnFile2, "getCardsOnFile(...)");
                reloadActiveCardData$default(this, cardsOnFile2, null, 2, null);
            }
            this._compactReload.setValue(new Event(Boolean.TRUE));
            LogInstrumentation.d("onWalletCardsRefreshed", event.toString());
        } else {
            LogInstrumentation.e("onWalletCardsRefreshed Error", event.toString());
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    public final boolean orderTotalAdjusted() {
        return Double.compare(this.previousOrderAmount, this.orderAmount) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:64:0x0197  */
    public final void processCards(@Nullable Long ttp, @NotNull FraudParameter... additionalParameters) {
        boolean z;
        DisplayCard displayCard;
        String exprDate;
        boolean z2;
        CardValidator cardValidator;
        List list;
        String exprDate2;
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        if (Intrinsics.areEqual(this.isLoading.getValue(), Boolean.FALSE)) {
            r0<Boolean> r0Var = this.isLoading;
            Boolean bool = Boolean.TRUE;
            r0Var.setValue(bool);
            if (this.isOrderCompleted && CardValidator.INSTANCE.getFinancialSettingsHelper().getCloseSessionOnSuccess()) {
                ProcessedCards processedCards = this.lastProcessedCards;
                if (processedCards != null) {
                    this.processedCards.postValue(new Event(processedCards));
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(this.readyToPay.getValue(), bool)) {
                Long l = this.firstTimePaymentSubmit ? ttp : null;
                boolean z3 = false;
                this.firstTimePaymentSubmit = false;
                this.payWithCards.clear();
                List<DisplayCard> list2 = this.payWithStoredValueCards;
                ArrayList<DisplayCard> arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((DisplayCard) obj).getAppliedAmount() > 0.0d) {
                        arrayList.add(obj);
                    }
                }
                for (DisplayCard displayCard2 : arrayList) {
                    displayCard2.getDetails().setCardDisplayNumber(StringsKt.replace$default(displayCard2.getDisplayNumber(), " ", "", false, 4, (Object) null));
                    displayCard2.getDetails().setAmount(Double.valueOf(displayCard2.getAppliedAmount()));
                }
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DisplayCard displayCard3 = (DisplayCard) it.next();
                            if (displayCard3.getIssuer() == IssuerNameEnum.SV || displayCard3.getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                this.payWithCards.addAll(arrayList);
                if (Intrinsics.areEqual((Double) this.remainingAmount.getValue(), 0.0d) && !this.payWithCards.isEmpty()) {
                    CardValidator cardValidator2 = CardValidator.INSTANCE;
                    if (Intrinsics.areEqual(cardValidator2.getFinancialSettingsHelper().getSessionType(), PaymentsConstants.VALIDATE_CARD) || (cardValidator2.getFinancialSettingsHelper().getPayOnFulfillment() && z)) {
                        if (!this.payWithCreditCards.isEmpty()) {
                            exprDate = displayCard.getDetails().getExprDate();
                            if (exprDate != null) {
                                CardDetails details = displayCard.getDetails();
                                exprDate2 = displayCard.getDetails().getExprDate();
                                if (exprDate2 == null) {
                                    exprDate2 = "";
                                }
                                details.setExprDate(CardHelperKt.formatExpiryDateTwoDigitYear(exprDate2));
                            }
                            displayCard.getDetails().setCardDisplayNumber(StringsKt.replace$default(displayCard.getDisplayNumber(), " ", "", false, 4, (Object) null));
                            displayCard.getDetails().setAmount((Double) this.remainingAmount.getValue());
                            CardDetails details2 = displayCard.getDetails();
                            if (DoubleExtensionsKt.isNotPositive((Double) this.remainingAmount.getValue())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            details2.setBackup(z2);
                            CardDetails details3 = displayCard.getDetails();
                            if (displayCard.getDetails().isSaveToProfile()) {
                                z3 = true;
                            }
                            details3.setWalletDefault(z3);
                            cardValidator = CardValidator.INSTANCE;
                            if (cardValidator.isOneClickReady()) {
                                displayCard.getDetails().setCheckoutType(PaymentsConstants.ONE_CLICK_ENUM);
                            }
                            this.payWithCards.add(displayCard);
                        }
                    }
                } else if (!this.payWithCreditCards.isEmpty() && (displayCard = (DisplayCard) CollectionsKt.firstOrNull(this.payWithCreditCards)) != null) {
                    exprDate = displayCard.getDetails().getExprDate();
                    if (exprDate != null && exprDate.length() == 6) {
                        CardDetails details4 = displayCard.getDetails();
                        exprDate2 = displayCard.getDetails().getExprDate();
                        if (exprDate2 == null) {
                            exprDate2 = "";
                        }
                        details4.setExprDate(CardHelperKt.formatExpiryDateTwoDigitYear(exprDate2));
                    }
                    displayCard.getDetails().setCardDisplayNumber(StringsKt.replace$default(displayCard.getDisplayNumber(), " ", "", false, 4, (Object) null));
                    displayCard.getDetails().setAmount((Double) this.remainingAmount.getValue());
                    CardDetails details5 = displayCard.getDetails();
                    if (DoubleExtensionsKt.isNotPositive((Double) this.remainingAmount.getValue()) || !z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    details5.setBackup(z2);
                    CardDetails details6 = displayCard.getDetails();
                    if (displayCard.getDetails().isSaveToProfile() && CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet() && (list = (List) this.walletCards.getValue()) != null && list.size() == 0) {
                        z3 = true;
                    }
                    details6.setWalletDefault(z3);
                    cardValidator = CardValidator.INSTANCE;
                    if (cardValidator.isOneClickReady() && cardValidator.isClean()) {
                        displayCard.getDetails().setCheckoutType(PaymentsConstants.ONE_CLICK_ENUM);
                    }
                    this.payWithCards.add(displayCard);
                }
                List<DisplayCard> list3 = this.payWithCards;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    DisplayCard displayCard4 = (DisplayCard) obj2;
                    if (!displayCard4.getValidated() || displayCard4.isLocked()) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((DisplayCard) it2.next()).getDetails());
                }
                if (arrayList3.size() == 1) {
                    ((CardDetails) CollectionsKt.first(arrayList3)).setAmount(null);
                }
                if (arrayList3.isEmpty()) {
                    this.processedCards.postValue((Object) null);
                    this.isLoading.setValue(Boolean.FALSE);
                    Unit unit = Unit.INSTANCE;
                } else if (isUserLoggedIn()) {
                    this.paymentsManager.processCardsLoggedIn(this.authzToken, arrayList3, this.isRetry, l, (FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
                } else {
                    this.paymentsManager.processCardsAnon(this.authzToken, arrayList3, this.isRetry, l, (FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
                }
            }
        }
    }

    public final void processRemoveRewardsCardFromWallet() {
        Guest user;
        Session session = (Session) this.activeSession.getValue();
        if (session == null || (user = session.getUser()) == null || user.getSwid() == null) {
            return;
        }
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.deleteWalletCard(this.authzToken, "REWARDS_CARD", CardValidator.INSTANCE.getFinancialSettingsHelper().getWalletApiKey(), this.env.getPaymentServiceEnvironment().name());
    }

    public final void processRemoveWalletCard(@NotNull String token) {
        Guest user;
        Intrinsics.checkNotNullParameter(token, "token");
        Session session = (Session) this.activeSession.getValue();
        if (session == null || (user = session.getUser()) == null || user.getSwid() == null) {
            return;
        }
        PaymentsManager paymentsManager = this.paymentsManager;
        CardValidator cardValidator = CardValidator.INSTANCE;
        String authzToken = cardValidator.getAuthzToken();
        if (authzToken == null) {
            authzToken = "";
        }
        paymentsManager.deleteWalletCard(authzToken, token, cardValidator.getFinancialSettingsHelper().getWalletApiKey(), this.env.getPaymentServiceEnvironment().name());
    }

    public final void refreshWalletCardsList() {
        this.isLoading.setValue(Boolean.TRUE);
        PaymentsManager paymentsManager = this.paymentsManager;
        String authzToken = CardValidator.INSTANCE.getAuthzToken();
        if (authzToken == null) {
            authzToken = "";
        }
        paymentsManager.refreshWalletCardsList(authzToken);
    }

    @NotNull
    public final r0<Double> remainingAmountToPay() {
        return this.remainingAmount;
    }

    public final void removeAllRewardsCards() {
        ArrayList arrayList;
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getIssuer() != IssuerNameEnum.SV) {
                arrayList2.add(obj);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList(arrayList2);
        r0<List<DisplayCard>> r0Var = this.displayStoredValueCards;
        List list2 = (List) r0Var.getValue();
        if (list2 != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((DisplayCard) obj2).getIssuer() != IssuerNameEnum.SV) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        r0Var.setValue(arrayList);
        isReadyToPay();
    }

    public final void removeCreditCards() {
        moveDisplayCardsToWallet();
        this.payWithCreditCards.clear();
        this._displayCreditCards.setValue(CollectionsKt.emptyList());
        isReadyToPay();
    }

    public final void removeStoredValueCard(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), token)) {
                arrayList.add(obj);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList(arrayList);
        List list2 = (List) this.displayStoredValueCards.getValue();
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().getCardToken(), token)) {
                    arrayList2.add(obj2);
                }
            }
            this.displayStoredValueCards.setValue(arrayList2);
        }
        isReadyToPay();
    }

    public final void removeStoredValueCards() {
        this.payWithStoredValueCards.clear();
        this.displayStoredValueCards.setValue(CollectionsKt.emptyList());
        isReadyToPay();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    public final void removeWalletCard$dpay_ui_release(@NotNull String token) {
        List list;
        Intrinsics.checkNotNullParameter(token, "token");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List list2 = (List) this._walletCards.getValue();
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), token)) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
            this._walletCards.postValue(CollectionsKt.toMutableList(arrayList));
        } else {
            objectRef.element = CollectionsKt.emptyList();
        }
        List list3 = (List) this._displayCreditCards.getValue();
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().getCardToken(), token)) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                Object obj3 = objectRef.element;
                List list4 = null;
                if (obj3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filteredWalletList");
                    list = null;
                } else {
                    list = (List) obj3;
                }
                if (list.isEmpty()) {
                    this._displayCreditCards.postValue(arrayList2);
                } else {
                    r0<List<DisplayCard>> r0Var = this._displayCreditCards;
                    Object obj4 = objectRef.element;
                    if (obj4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filteredWalletList");
                    } else {
                        list4 = (List) obj4;
                    }
                    r0Var.postValue(CollectionsKt.listOf(CollectionsKt.first(list4)));
                }
            } else {
                this._displayCreditCards.postValue(arrayList2);
            }
        }
        List<DisplayCard> list5 = this.payWithCreditCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : list5) {
            if (!Intrinsics.areEqual(((DisplayCard) obj5).getDetails().getCardToken(), token)) {
                arrayList3.add(obj5);
            }
        }
        this.payWithCreditCards = CollectionsKt.toMutableList(arrayList3);
        isReadyToPay();
    }

    public final void resumeListener() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public final void saveAddress(@NotNull Address address, @Nullable Address originalAddress) {
        List arrayList;
        Intrinsics.checkNotNullParameter(address, "address");
        if (isUserLoggedIn()) {
            List list = (List) this._addressList.getValue();
            if (list != null) {
                arrayList = CollectionsKt.toMutableList(list);
                if (originalAddress != null) {
                    arrayList.remove(originalAddress);
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
            } else {
                arrayList = new ArrayList();
            }
            arrayList.add(address);
            this._addressList.setValue(CollectionsKt.toList(arrayList));
        }
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayErrorLogger
    public void sendDeviceErrorLogs(@NotNull String tag, int severity, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.paymentsManager.sendLogs(tag, severity, message);
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayErrorLogger
    public void sendDeviceLogs(@NotNull String tag, int severity, @NotNull DpayDeviceIdHelper.DpayLogMessage message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.paymentsManager.sendLogs(tag, severity, message);
    }

    public final void setAlertTimeInMs(double d) {
        this.alertTimeInMs = d;
    }

    public final void setCalculating(boolean z) {
        this.calculating = z;
    }

    public final void setDisplayExpiredCard(boolean z) {
        this.displayExpiredCard = z;
    }

    public final void setDisplayStyle(@Nullable PaymentDisplayType paymentDisplayType) {
        this.displayStyle = paymentDisplayType;
    }

    public final void setOrderCompleted(boolean z) {
        this.isOrderCompleted = z;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    public final void setSessionError$dpay_ui_release(@NotNull Throwable err) {
        Intrinsics.checkNotNullParameter(err, "err");
        this.sessionError.setValue(err);
    }

    public final void setShowWallet$dpay_ui_release(boolean z) {
        this.showWallet = z;
    }

    public final boolean shouldDisplayWalletFromPaymentDetails() {
        Collection collection;
        return (!isUserLoggedIn() || (collection = (Collection) this.walletCards.getValue()) == null || collection.isEmpty()) ? false : true;
    }

    public final boolean shouldDisplayWalletFromReviewAndPurchase() {
        Collection collection;
        List list;
        return (!isUserLoggedIn() || (collection = (Collection) this.walletCards.getValue()) == null || collection.isEmpty() || (list = (List) this.displayStoredValueCards.getValue()) == null || list.size() != 0) ? false : true;
    }

    public final boolean shouldNavigateToTheWalletFromAddStoredValueCard() {
        List list;
        List list2 = (List) this._walletCards.getValue();
        if (!isUserLoggedIn() || (list = list2) == null || list.isEmpty()) {
            return false;
        }
        List<DisplayCard> list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        for (DisplayCard displayCard : list3) {
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD || DisplayCardExtensionsKt.isDvicCard(displayCard.getDetails())) {
                return true;
            }
        }
        return false;
    }

    public final void unlockGiftCard(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
        linkedHashMap.put("cardToken", cardToken);
        Map<String, String> confirmation = card.getDetails().getConfirmation();
        Intrinsics.checkNotNullExpressionValue(confirmation, "getConfirmation(...)");
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.CONFIRMATION, confirmation);
        linkedHashMap.put("issuer", String.valueOf(card.getIssuer()));
        CardTypeEnum type = card.getDetails().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        linkedHashMap.put(r.DLR_ENTITY_TYPE_KEY, type);
        Double amount = card.getDetails().getAmount();
        Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
        linkedHashMap.put("amount", amount);
        List<? extends Map<String, ? extends Object>> listListOf = CollectionsKt.listOf(linkedHashMap);
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.unlockGiftCard(listListOf);
    }

    public final void updateAddress(@NotNull Address newAddress) {
        Guest user;
        String addressLine2;
        Intrinsics.checkNotNullParameter(newAddress, "newAddress");
        Session session = (Session) this.activeSession.getValue();
        if (session == null || (user = session.getUser()) == null) {
            return;
        }
        String addressLine3 = newAddress.getAddressLine2();
        if ((addressLine3 != null && StringsKt.isBlank(addressLine3)) || ((addressLine2 = newAddress.getAddressLine2()) != null && addressLine2.length() == 0)) {
            newAddress.setAddressLine2(null);
        }
        user.getAddressList().add(newAddress);
        user.setAddress(newAddress);
    }

    public final void updateAuthzToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.authzToken = token;
        CardValidator.INSTANCE.setAuthzToken(token);
    }

    public final void updatePrice(double newPrice) {
        double dRound = DoubleExtensionsKt.round(newPrice - this.orderAmount, 2);
        if (dRound == 0.0d) {
            return;
        }
        this.previousOrderAmount = this.orderAmount;
        this.orderAmount = newPrice;
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dRound))) {
            adjustRemainingNegativeDelta(dRound);
        } else {
            adjustRemainingDelta(dRound);
        }
    }

    public final void updateWalletCard(@NotNull DisplayCard card, @Nullable Long ttp, @NotNull FraudParameter... additionalParams) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Object value = this.isLoading.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.isLoading.setValue(bool);
        if (this.firstTimeWalletEdit) {
            PaymentsManager paymentsManager = this.paymentsManager;
            CardValidator cardValidator = CardValidator.INSTANCE;
            String authzToken = cardValidator.getAuthzToken();
            if (authzToken == null) {
                authzToken = "";
            }
            String clientId = cardValidator.getClientId();
            paymentsManager.updateCards(authzToken, clientId == null ? "" : clientId, CollectionsKt.listOf(card), ttp, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
        } else {
            PaymentsManager paymentsManager2 = this.paymentsManager;
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            String authzToken2 = cardValidator2.getAuthzToken();
            String str = authzToken2 == null ? "" : authzToken2;
            String clientId2 = cardValidator2.getClientId();
            paymentsManager2.updateCards(str, clientId2 == null ? "" : clientId2, CollectionsKt.listOf(card), null, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
        }
        this.firstTimeWalletEdit = false;
    }

    public final void validateCreditCard(@NotNull DisplayCard card, boolean prepend) {
        Intrinsics.checkNotNullParameter(card, "card");
        CardValidator cardValidator = CardValidator.INSTANCE;
        boolean zValidateSecurityCode = cardValidator.validateSecurityCode(card.getDetails().getSecurityCode(), card.getIssuer());
        boolean z = !cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired() || validatePhone(card);
        boolean zValidateAddress = cardValidator.validateAddress(card.getDetails().getBillingAddress());
        if ((!(zValidateSecurityCode && z) && this.cvvRequired && ((!card.isCardOnFile() || cardValidator.getFinancialSettingsHelper().getStoredCvvRequired()) && !DisplayCardExtensionsKt.isDvicCard(card))) || CardHelperKt.isExpired(card) || !zValidateAddress) {
            invalidateCreditCard(card);
        } else {
            CardHelperKt.addUniqueCardToList(card, this.payWithCreditCards, prepend);
            isReadyToPay();
        }
    }

    public final void validateStoredValueCard(@NotNull DisplayCard card, boolean zeroAmountExcepted) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (!CardValidator.INSTANCE.isSvCardValid$dpay_ui_release(card, zeroAmountExcepted)) {
            invalidateStoredValueCard(card, true);
        } else {
            CardHelperKt.addUniqueCardToList$default(card, this.payWithStoredValueCards, false, 4, null);
            isReadyToPay();
        }
    }

    public final void activateSessionLiveData$dpay_ui_release(@NotNull Session session) {
        Intrinsics.checkNotNullParameter(session, PaymentsConstants.EXTRA_SESSION);
        this.activeSession.setValue(session);
        Object obj = session.getFinancialSettings().get(FinancialSettingsHelperKt.VISIBLE_FIELDS);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("securityCode") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        this.cvvRequired = bool != null ? bool.booleanValue() : true;
        List<CardToken> cardsOnFile = session.getUser().getCardsOnFile();
        if (cardsOnFile == null) {
            cardsOnFile = CollectionsKt.emptyList();
        }
        reloadActiveCardData$default(this, cardsOnFile, null, 2, null);
        r0<List<Address>> r0Var = this._addressList;
        List<Address> addressList = session.getUser().getAddressList();
        if (addressList == null) {
            addressList = CollectionsKt.emptyList();
        }
        r0Var.setValue(addressList);
    }
}
