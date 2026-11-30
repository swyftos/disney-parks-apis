package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.httpclient.ServerError;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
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
import com.disney.wdpro.paymentsui.utils.Event;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelper;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;
import org.jivesoftware.smackx.message_markup.element.ListElement;

/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b \u0018\u0000 \u008e\u00022\u00020\u00012\u00020\u0002:\u0002\u008e\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J5\u00103\u001a\u00020\u00122\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020$¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0012¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0012¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010=J\u0015\u0010@\u001a\u00020\u00122\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020B2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00122\u0006\u0010.\u001a\u00020$¢\u0006\u0004\bE\u0010AJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010.\u001a\u00020$H\u0000¢\u0006\u0004\bF\u0010AJ\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010=J\r\u0010I\u001a\u00020\u0012¢\u0006\u0004\bI\u0010=J)\u0010L\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f2\b\b\u0002\u0010J\u001a\u00020B2\b\b\u0002\u0010K\u001a\u00020B¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020B¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020B¢\u0006\u0004\bP\u0010OJ\u0015\u0010Q\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\bQ\u00107J\u0015\u0010S\u001a\u00020B2\u0006\u0010R\u001a\u00020\f¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020B2\u0006\u0010R\u001a\u00020\f¢\u0006\u0004\bU\u0010TJ\r\u0010V\u001a\u00020B¢\u0006\u0004\bV\u0010OJ\u0017\u0010X\u001a\u00020\u00122\b\b\u0002\u0010W\u001a\u00020B¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\bZ\u00107J\u0015\u0010[\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b[\u00107J\u0015\u0010\\\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b\\\u00107J\u0015\u0010]\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b]\u00107J\u0015\u0010^\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b^\u00107J\u0015\u0010_\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f¢\u0006\u0004\b_\u00107J\u0013\u0010b\u001a\b\u0012\u0004\u0012\u00020a0`¢\u0006\u0004\bb\u0010\u000eJA\u0010i\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010d2\u0012\u0010h\u001a\n\u0012\u0006\b\u0001\u0012\u00020g0f\"\u00020g¢\u0006\u0004\bi\u0010jJ\u001f\u0010n\u001a\u00020\u00122\u0006\u0010l\u001a\u00020k2\b\u0010m\u001a\u0004\u0018\u00010k¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020$¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020$¢\u0006\u0004\br\u0010qJ\u0013\u0010t\u001a\b\u0012\u0004\u0012\u00020B0s¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\b\u0012\u0004\u0012\u0002080s¢\u0006\u0004\bv\u0010uJ\u0013\u0010x\u001a\b\u0012\u0004\u0012\u00020w0s¢\u0006\u0004\bx\u0010uJ\u0019\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0s¢\u0006\u0004\by\u0010uJ\r\u0010z\u001a\u000208¢\u0006\u0004\bz\u0010{J\u0019\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0|0s¢\u0006\u0004\b~\u0010uJ\u0013\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020w0s¢\u0006\u0004\b\u007f\u0010uJ\u0016\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010s¢\u0006\u0005\b\u0081\u0001\u0010uJ\u000f\u0010\u0082\u0001\u001a\u00020B¢\u0006\u0005\b\u0082\u0001\u0010OJ\u0015\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u0002080s¢\u0006\u0005\b\u0083\u0001\u0010uJ\u0015\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\f0`¢\u0006\u0005\b\u0084\u0001\u0010\u000eJ\u0015\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\f0`¢\u0006\u0005\b\u0085\u0001\u0010\u000eJ\u0015\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\f0`¢\u0006\u0005\b\u0086\u0001\u0010\u000eJ\u0015\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\f0`¢\u0006\u0005\b\u0087\u0001\u0010\u000eJ\u000f\u0010\u0088\u0001\u001a\u00020B¢\u0006\u0005\b\u0088\u0001\u0010OJ\u000f\u0010\u0089\u0001\u001a\u00020B¢\u0006\u0005\b\u0089\u0001\u0010OJ\u000f\u0010\u008a\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u008a\u0001\u0010=J\u000f\u0010\u008b\u0001\u001a\u00020B¢\u0006\u0005\b\u008b\u0001\u0010OJ\u0016\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010`¢\u0006\u0005\b\u008d\u0001\u0010\u000eJ\u000f\u0010\u008e\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u008e\u0001\u0010=J\u0011\u0010\u0090\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J$\u0010\u0094\u0001\u001a\u0004\u0018\u00010$2\u0007\u0010\u0092\u0001\u001a\u00020B2\u0007\u0010\u0093\u0001\u001a\u00020B¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0015\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0005\b\u0096\u0001\u0010\u000eJ\u000f\u0010\u0097\u0001\u001a\u00020$¢\u0006\u0005\b\u0097\u0001\u0010qJ\u001c\u0010\u0099\u0001\u001a\u00020\u00122\b\u0010\u0098\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u009b\u0001\u0010=J\u0011\u0010\u009c\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u009c\u0001\u0010=J\u0019\u0010\u009d\u0001\u001a\u00020\u00122\u0006\u00105\u001a\u00020\fH\u0002¢\u0006\u0005\b\u009d\u0001\u00107J\u0019\u0010\u009e\u0001\u001a\u00020B2\u0006\u00105\u001a\u00020\fH\u0002¢\u0006\u0005\b\u009e\u0001\u0010TJ3\u0010 \u0001\u001a\u00020\u00122\u0006\u00105\u001a\u00020\f2\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010K\u001a\u00020BH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\f0`2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001c\u0010§\u0001\u001a\u00030\u008c\u00012\u0007\u0010¦\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0011\u0010©\u0001\u001a\u00020BH\u0002¢\u0006\u0005\b©\u0001\u0010OJ\u001a\u0010«\u0001\u001a\u00020\u00122\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0005\b«\u0001\u0010;J\u001a\u0010¬\u0001\u001a\u00020\u00122\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0005\b¬\u0001\u0010;J\u001a\u0010®\u0001\u001a\u00020\u00122\u0007\u0010\u00ad\u0001\u001a\u000208H\u0002¢\u0006\u0005\b®\u0001\u0010;J-\u0010²\u0001\u001a\u00020B2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J-\u0010´\u0001\u001a\u00020B2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b´\u0001\u0010³\u0001J6\u0010¶\u0001\u001a\u00020B2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020&2\u0007\u0010µ\u0001\u001a\u00020BH\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J6\u0010¸\u0001\u001a\u00020B2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020&2\u0007\u0010µ\u0001\u001a\u00020BH\u0002¢\u0006\u0006\b¸\u0001\u0010·\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010¹\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010º\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010»\u0001R'\u0010¼\u0001\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0005\b¾\u0001\u0010O\"\u0005\b¿\u0001\u0010YR'\u0010À\u0001\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÀ\u0001\u0010½\u0001\u001a\u0005\bÀ\u0001\u0010O\"\u0005\bÁ\u0001\u0010YR'\u0010Â\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010{\"\u0005\bÅ\u0001\u0010;R'\u0010Æ\u0001\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÆ\u0001\u0010½\u0001\u001a\u0005\bÇ\u0001\u0010O\"\u0005\bÈ\u0001\u0010YR\u0019\u0010É\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ã\u0001R\u0019\u0010Ê\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Ì\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Ë\u0001R\u0019\u0010Í\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Ë\u0001R#\u0010Î\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R)\u0010Ñ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R#\u0010Õ\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ï\u0001R)\u0010Ö\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bÖ\u0001\u0010Ò\u0001\u001a\u0006\b×\u0001\u0010Ô\u0001R\u001d\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\f0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ï\u0001R#\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\f0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ò\u0001\u001a\u0006\bÚ\u0001\u0010Ô\u0001R#\u0010Û\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120|0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ï\u0001R)\u0010Ü\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120|0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ò\u0001\u001a\u0006\bÝ\u0001\u0010Ô\u0001R#\u0010Þ\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0|0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ï\u0001R)\u0010ß\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0|0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bß\u0001\u0010Ò\u0001\u001a\u0006\bà\u0001\u0010Ô\u0001R#\u0010á\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120|0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ï\u0001R)\u0010â\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120|0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010Ò\u0001\u001a\u0006\bã\u0001\u0010Ô\u0001R\u001d\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u0002080s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010Ï\u0001R#\u0010å\u0001\u001a\t\u0012\u0004\u0012\u0002080Ð\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010Ò\u0001\u001a\u0006\bæ\u0001\u0010Ô\u0001R#\u0010ç\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020k0`0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010Ï\u0001R)\u0010è\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020k0`0Ð\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010Ò\u0001\u001a\u0006\bé\u0001\u0010Ô\u0001R\u0019\u0010ê\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010Ë\u0001R\u001e\u0010ë\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010Ï\u0001R*\u0010ì\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0`0s8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bì\u0001\u0010Ï\u0001\u001a\u0005\bí\u0001\u0010uR\u001d\u0010î\u0001\u001a\b\u0012\u0004\u0012\u00020B0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Ï\u0001R\u001e\u0010ð\u0001\u001a\t\u0012\u0005\u0012\u00030ï\u00010s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010Ï\u0001R\u001d\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020w0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010Ï\u0001R\u001d\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020w0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010Ï\u0001R\u001d\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u0002080s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010Ï\u0001R\u001d\u0010ô\u0001\u001a\b\u0012\u0004\u0012\u00020w0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010Ï\u0001R\u001d\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020w0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010Ï\u0001R\u001d\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u0002080s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010Ï\u0001R\u001d\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020B0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010Ï\u0001R!\u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020B0s8\u0006¢\u0006\u000f\n\u0006\bø\u0001\u0010Ï\u0001\u001a\u0005\bø\u0001\u0010uR#\u0010ù\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0|0s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010Ï\u0001R\u001b\u0010ú\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001a\u0010ü\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001d\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001f\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010ÿ\u0001R\u001f\u0010\u0081\u0002\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010ÿ\u0001R\u001f\u0010\u0082\u0002\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ÿ\u0001R\u0019\u0010\u0083\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010½\u0001R\u0019\u0010\u0084\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010½\u0001R\u0019\u0010\u0085\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010Ã\u0001R\u0019\u0010\u0086\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010Ã\u0001R\u0019\u0010\u0087\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010½\u0001R'\u0010\u0088\u0002\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0088\u0002\u0010½\u0001\u001a\u0005\b\u0088\u0002\u0010O\"\u0005\b\u0089\u0002\u0010YR\u0019\u0010\u008a\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010½\u0001R\u0019\u0010\u008b\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010½\u0001R\u0019\u0010\u008c\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010½\u0001R\u0013\u0010\u008d\u0002\u001a\u00020B8F¢\u0006\u0007\u001a\u0005\b\u008d\u0002\u0010O¨\u0006\u008f\u0002"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;Lcom/disney/wdpro/payments/models/PaymentsEnvironment;)V", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getPayWithSvCards", "()Ljava/util/List;", "getPayWithCcCards", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "event", "", "onPreviewLoaded", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "onSessionLoaded", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "onPaymentDone", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "onCardsUpdated", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "onCardRemoved", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "onSessionExtended", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;)V", "", "tag", "", "severity", "message", "sendDeviceErrorLogs", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;", "sendDeviceLogs", "(Ljava/lang/String;ILcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;)V", "token", "paymentClient", "authToken", "hmac", "hmacVersion", "loadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "card", "unlockGiftCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "newPrice", "updatePrice", "(D)V", "removeCreditCards", "()V", "removeAllRewardsCards", "removeStoredValueCards", "removeStoredValueCard", "(Ljava/lang/String;)V", "", "isCardInWalletOrOrder", "(Ljava/lang/String;)Z", "processRemoveWalletCard", "removeWalletCard$dpay_ui_release", "removeWalletCard", "processRemoveRewardsCardFromWallet", "isReadyToPay", "addToPayCards", "prepend", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)V", "hasCreditCardSelected", "()Z", "shouldNavigateToTheWalletFromAddRewardsCard", "addWalletCreditCard", "displayCard", "isCardPresentInStoredValueCards", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "isCardPresentInWallet", "isDrrcPresentInTheWallet", "runValidation", "coverRemainingBalanceWithCreditCard", "(Z)V", "addStoredValueCard", "validateCreditCard", "validateStoredValueCard", "invalidateCreditCard", "addToApprovedList", "invalidateStoredValueCard", "", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "getCountryCodes", "recapToken", "", "ttp", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParams", "updateWalletCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/payments/models/Address;", MultipleAddresses.Address.ELEMENT, "originalAddress", "saveAddress", "(Lcom/disney/wdpro/payments/models/Address;Lcom/disney/wdpro/payments/models/Address;)V", "getClientId", "()Ljava/lang/String;", "getSessionToken", "Landroidx/lifecycle/MutableLiveData;", "getReadyStatus", "()Landroidx/lifecycle/MutableLiveData;", "getSessionTTL", "", "getSessionError", "getDisplayStoredValue", "getOrderTotal", "()D", "Lcom/disney/wdpro/paymentsui/utils/Event;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "getProcessedCards", "getProcessError", "Lcom/disney/wdpro/payments/models/Session;", "getSession", "isCvvRequired", "remainingAmountToPay", "getRewardsCards", "getGiftCards", "getCreditCards", "getStoredValueCards", "shouldDisplayWalletFromReviewAndPurchase", "shouldDisplayWalletFromPaymentDetails", "resumeListener", "isSessionLoaded", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicCardDetails", "adjustRemainingBalance", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "getCardCountLimit", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "is1405", "hasCreditDecline", "getPaymentErrorCode", "(ZZ)Ljava/lang/String;", "getPayWithCards", "getPaymentErrorCodeFromBackend", "session", "loadSessionInProgress", "(Lcom/disney/wdpro/payments/models/Session;)V", "moveDisplayCardsToWallet", "removeRewardsCardFromWallet", "updateCreditCardIfPresent", "validatePhone", ListElement.ELEMENT, "addUniqueCardToList", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/util/List;Z)V", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "type", "getStoredValueCardsByType", "(Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;)Ljava/util/List;", WebConstants.ALERT_DISPLAY, "convertDisplayToDetails", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "filterCreditCardsWithSvBackup", "delta", "adjustRemainingNegativeDelta", "adjustRemainingDelta", "amount", "addFundsToCredit", "CcNum", "GcNum", "RcNum", "isSingleSvcDecline", "(III)Z", "isSingleCcDecline", "ccDecline", "isMultiSvcDecline", "(IIIZ)Z", "isMultiCcDecline", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "calculating", "Z", "getCalculating", "setCalculating", "isRetry", "setRetry", "alertTimeInMs", "D", "getAlertTimeInMs", "setAlertTimeInMs", "displayExpiredCard", "getDisplayExpiredCard", "setDisplayExpiredCard", "sessionLength", "sessionToken", "Ljava/lang/String;", "authzToken", "clientId", "_displayCreditCards", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "displayCreditCards", "Landroidx/lifecycle/LiveData;", "getDisplayCreditCards", "()Landroidx/lifecycle/LiveData;", "_walletCards", "walletCards", "getWalletCards", "_dvicCard", "dvicCard", "getDvicCard", "_onWalletUpdated", "onWalletUpdated", "getOnWalletUpdated", "_onWalletUpdateError", "onWalletUpdateError", "getOnWalletUpdateError", "_onRemoveWalletCardProcessed", "onRemoveWalletCardProcessed", "getOnRemoveWalletCardProcessed", "_orderTotalRemainingAmount", "orderTotalRemainingAmount", "getOrderTotalRemainingAmount", "_addressList", "addressList", "getAddressList", "errorCodeFromBackend", "activeSession", "displayStoredValueCards", "getDisplayStoredValueCards$dpay_ui_release", "readyToPay", "", "oneClickCardData", "sessionError", "previewError", "sessionTTL", "sessionExtensionError", "processError", "remainingAmount", "reCaptchaEnabled", "isLoading", "processedCards", "lastProcessedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "cardCount", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "payWithCards", "Ljava/util/List;", "payWithCreditCards", "payWithStoredValueCards", "previouslyApprovedSvCards", "listening", "sessionLoaded", "previousOrderAmount", "orderAmount", "isSessionRetry", "isOrderCompleted", "setOrderCompleted", "firstTimeWalletEdit", "firstTimePaymentSubmit", "cvvRequired", "isUserLoggedIn", "CardCount", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PaymentViewModel extends ViewModel implements DpayErrorLogger {

    /* JADX INFO: renamed from: CardCount, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int credit;
    private static int gift;
    private static int rewards;
    private static int svTotal;
    private static int svTotalTypes;
    private static int total;
    private final MutableLiveData<List<Address>> _addressList;
    private final MutableLiveData<List<DisplayCard>> _displayCreditCards;
    private final MutableLiveData<DisplayCard> _dvicCard;
    private final MutableLiveData<Event<Unit>> _onRemoveWalletCardProcessed;
    private final MutableLiveData<Event<Throwable>> _onWalletUpdateError;
    private final MutableLiveData<Event<Unit>> _onWalletUpdated;
    private final MutableLiveData<Double> _orderTotalRemainingAmount;
    private final MutableLiveData<List<DisplayCard>> _walletCards;
    private final MutableLiveData<Session> activeSession;
    private final LiveData<List<Address>> addressList;
    private double alertTimeInMs;
    private String authzToken;
    private final StickyEventBus bus;
    private boolean calculating;
    private Companion cardCount;
    private String clientId;
    private boolean cvvRequired;
    private final LiveData<List<DisplayCard>> displayCreditCards;
    private boolean displayExpiredCard;
    private final MutableLiveData<List<DisplayCard>> displayStoredValueCards;
    private final LiveData<DisplayCard> dvicCard;
    private final PaymentsEnvironment env;
    private String errorCodeFromBackend;
    private boolean firstTimePaymentSubmit;
    private boolean firstTimeWalletEdit;
    private final MutableLiveData<Boolean> isLoading;
    private boolean isOrderCompleted;
    private boolean isRetry;
    private boolean isSessionRetry;
    private ProcessedCards lastProcessedCards;
    private boolean listening;
    private final LiveData<Event<Unit>> onRemoveWalletCardProcessed;
    private final LiveData<Event<Throwable>> onWalletUpdateError;
    private final LiveData<Event<Unit>> onWalletUpdated;
    private final MutableLiveData<Object> oneClickCardData;
    private double orderAmount;
    private final LiveData<Double> orderTotalRemainingAmount;
    private final List<DisplayCard> payWithCards;
    private List<DisplayCard> payWithCreditCards;
    private List<DisplayCard> payWithStoredValueCards;
    private final PaymentsManager paymentsManager;
    private final MutableLiveData<Throwable> previewError;
    private double previousOrderAmount;
    private List<DisplayCard> previouslyApprovedSvCards;
    private final MutableLiveData<Throwable> processError;
    private final MutableLiveData<Event<ProcessedCards>> processedCards;
    private final MutableLiveData<Boolean> reCaptchaEnabled;
    private final MutableLiveData<Boolean> readyToPay;
    private final MutableLiveData<Double> remainingAmount;
    private final MutableLiveData<Throwable> sessionError;
    private final MutableLiveData<Throwable> sessionExtensionError;
    private double sessionLength;
    private boolean sessionLoaded;
    private final MutableLiveData<Double> sessionTTL;
    private String sessionToken;
    private final LiveData<List<DisplayCard>> walletCards;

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

    @Inject
    public PaymentViewModel(StickyEventBus bus, PaymentsManager paymentsManager, PaymentsEnvironment env) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        Intrinsics.checkNotNullParameter(env, "env");
        this.bus = bus;
        this.paymentsManager = paymentsManager;
        this.env = env;
        this.alertTimeInMs = 1000.0d;
        this.sessionLength = 30.0d;
        this.sessionToken = "";
        this.authzToken = "";
        this.clientId = "";
        MutableLiveData<List<DisplayCard>> mutableLiveData = new MutableLiveData<>();
        this._displayCreditCards = mutableLiveData;
        this.displayCreditCards = mutableLiveData;
        MutableLiveData<List<DisplayCard>> mutableLiveData2 = new MutableLiveData<>();
        this._walletCards = mutableLiveData2;
        this.walletCards = mutableLiveData2;
        MutableLiveData<DisplayCard> mutableLiveData3 = new MutableLiveData<>();
        this._dvicCard = mutableLiveData3;
        this.dvicCard = mutableLiveData3;
        MutableLiveData<Event<Unit>> mutableLiveData4 = new MutableLiveData<>();
        this._onWalletUpdated = mutableLiveData4;
        this.onWalletUpdated = mutableLiveData4;
        MutableLiveData<Event<Throwable>> mutableLiveData5 = new MutableLiveData<>();
        this._onWalletUpdateError = mutableLiveData5;
        this.onWalletUpdateError = mutableLiveData5;
        MutableLiveData<Event<Unit>> mutableLiveData6 = new MutableLiveData<>();
        this._onRemoveWalletCardProcessed = mutableLiveData6;
        this.onRemoveWalletCardProcessed = mutableLiveData6;
        MutableLiveData<Double> mutableLiveData7 = new MutableLiveData<>();
        this._orderTotalRemainingAmount = mutableLiveData7;
        this.orderTotalRemainingAmount = mutableLiveData7;
        MutableLiveData<List<Address>> mutableLiveData8 = new MutableLiveData<>();
        this._addressList = mutableLiveData8;
        this.addressList = mutableLiveData8;
        this.errorCodeFromBackend = "500";
        this.activeSession = new MutableLiveData<>();
        this.displayStoredValueCards = new MutableLiveData<>();
        this.readyToPay = new MutableLiveData<>();
        this.oneClickCardData = new MutableLiveData<>();
        this.sessionError = new MutableLiveData<>();
        this.previewError = new MutableLiveData<>();
        this.sessionTTL = new MutableLiveData<>();
        this.sessionExtensionError = new MutableLiveData<>();
        this.processError = new MutableLiveData<>();
        this.remainingAmount = new MutableLiveData<>();
        this.reCaptchaEnabled = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData9 = new MutableLiveData<>();
        mutableLiveData9.setValue(Boolean.FALSE);
        this.isLoading = mutableLiveData9;
        this.processedCards = new MutableLiveData<>();
        this.payWithCards = new ArrayList();
        this.payWithCreditCards = new ArrayList();
        this.payWithStoredValueCards = new ArrayList();
        this.previouslyApprovedSvCards = new ArrayList();
        this.firstTimeWalletEdit = true;
        this.firstTimePaymentSubmit = true;
        this.cvvRequired = true;
        bus.register(this);
        this.listening = true;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    public final double getAlertTimeInMs() {
        return this.alertTimeInMs;
    }

    public final void setDisplayExpiredCard(boolean z) {
        this.displayExpiredCard = z;
    }

    public final boolean isUserLoggedIn() {
        Session value = this.activeSession.getValue();
        if (value == null) {
            return false;
        }
        value.getUser();
        return false;
    }

    public final LiveData<List<DisplayCard>> getDisplayCreditCards() {
        return this.displayCreditCards;
    }

    public final LiveData<List<DisplayCard>> getWalletCards() {
        return this.walletCards;
    }

    public final LiveData<DisplayCard> getDvicCard() {
        return this.dvicCard;
    }

    public final LiveData<Event<Unit>> getOnWalletUpdated() {
        return this.onWalletUpdated;
    }

    public final LiveData<Event<Throwable>> getOnWalletUpdateError() {
        return this.onWalletUpdateError;
    }

    public final LiveData<Event<Unit>> getOnRemoveWalletCardProcessed() {
        return this.onRemoveWalletCardProcessed;
    }

    public final LiveData<Double> getOrderTotalRemainingAmount() {
        return this.orderTotalRemainingAmount;
    }

    public final LiveData<List<Address>> getAddressList() {
        return this.addressList;
    }

    public final MutableLiveData<List<DisplayCard>> getDisplayStoredValueCards$dpay_ui_release() {
        return this.displayStoredValueCards;
    }

    public final MutableLiveData<Boolean> isLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: isOrderCompleted, reason: from getter */
    public final boolean getIsOrderCompleted() {
        return this.isOrderCompleted;
    }

    public final List<DisplayCard> getPayWithSvCards() {
        return this.payWithStoredValueCards;
    }

    public final List<DisplayCard> getPayWithCcCards() {
        return this.payWithCreditCards;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    @Subscribe
    public final void onPreviewLoaded(PaymentsManager.CheckoutPreviewEvent event) {
        String errorMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess() && event.getPayload() != null) {
            this.oneClickCardData.setValue(event.getPayload());
        } else {
            Throwable throwable = event.getThrowable();
            Unit unit = null;
            UnSuccessStatusException unSuccessStatusException = throwable instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable : null;
            if (unSuccessStatusException != null) {
                ServerError serverError = (ServerError) unSuccessStatusException.getServiceError();
                if (serverError == null || (errorMessage = serverError.getErrorMessage()) == null) {
                    this.previewError.setValue(event.getThrowable());
                } else {
                    Intrinsics.checkNotNullExpressionValue(errorMessage, "errorMessage");
                    if (StringsKt.contains$default((CharSequence) errorMessage, (CharSequence) "FORBIDDEN_HIGH_TRUST", false, 2, (Object) null)) {
                        this.previewError.setValue(new DpayHighTrustError(unSuccessStatusException));
                    } else {
                        this.previewError.setValue(event.getThrowable());
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.previewError.setValue(event.getThrowable());
            }
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    @Subscribe
    public final void onSessionLoaded(PaymentsManager.GetSessionEvent event) {
        String errorMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this.sessionLoaded = true;
            CardValidator cardValidator = CardValidator.INSTANCE;
            cardValidator.setAuthzToken(this.authzToken);
            cardValidator.setClientId(this.clientId);
            Session payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "event.payload");
            loadSessionInProgress(payload);
        } else {
            Throwable throwable = event.getThrowable();
            Unit unit = null;
            UnSuccessStatusException unSuccessStatusException = throwable instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable : null;
            if (unSuccessStatusException != null) {
                ServerError serverError = (ServerError) unSuccessStatusException.getServiceError();
                if (serverError == null || (errorMessage = serverError.getErrorMessage()) == null) {
                    this.sessionError.setValue(event.getThrowable());
                } else {
                    Intrinsics.checkNotNullExpressionValue(errorMessage, "errorMessage");
                    if (StringsKt.contains$default((CharSequence) errorMessage, (CharSequence) "FORBIDDEN_HIGH_TRUST", false, 2, (Object) null)) {
                        this.isSessionRetry = true;
                        this.sessionError.setValue(new DpayHighTrustError(unSuccessStatusException));
                    } else {
                        this.sessionError.setValue(event.getThrowable());
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.sessionError.setValue(event.getThrowable());
            }
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    @Subscribe
    public final void onPaymentDone(PaymentsManager.ProcessCardEvent event) {
        String strValueOf;
        String errorMessage;
        Map<String, BaseCardDetails> declined;
        Map<String, BaseCardDetails> failed;
        String paidAmount;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        Unit unit = null;
        if (event.isSuccess()) {
            if (event.getPayload() != null) {
                double dRound = FolioConstants.AMOUNT_ZERO;
                try {
                    ProcessedCards payload = event.getPayload();
                    if (payload != null && (paidAmount = payload.getPaidAmount()) != null && (string = paidAmount.toString()) != null) {
                        dRound = DoubleExtensionsKt.round(Double.parseDouble(string), 2);
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
                if (dRound == this.orderAmount && (((declined = event.getPayload().getDeclined()) == null || declined.isEmpty()) && ((failed = event.getPayload().getFailed()) == null || failed.isEmpty()))) {
                    this.isOrderCompleted = true;
                    this.lastProcessedCards = event.getPayload();
                }
                this.processedCards.setValue(new Event<>(event.getPayload()));
            } else {
                this.processedCards.postValue(null);
            }
        } else {
            Throwable throwable = event.getThrowable();
            if (throwable instanceof UnSuccessStatusException) {
                strValueOf = String.valueOf(((UnSuccessStatusException) throwable).getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? "500" : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            Throwable throwable2 = event.getThrowable();
            UnSuccessStatusException unSuccessStatusException = throwable2 instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable2 : null;
            if (unSuccessStatusException != null) {
                ServerError serverError = (ServerError) unSuccessStatusException.getServiceError();
                if (serverError == null || (errorMessage = serverError.getErrorMessage()) == null) {
                    this.processError.setValue(event.getThrowable());
                } else {
                    Intrinsics.checkNotNullExpressionValue(errorMessage, "errorMessage");
                    if (StringsKt.contains$default((CharSequence) errorMessage, (CharSequence) "FORBIDDEN_HIGH_TRUST", false, 2, (Object) null)) {
                        this.isSessionRetry = true;
                        this.processError.setValue(new DpayHighTrustError(unSuccessStatusException));
                    } else {
                        this.processError.setValue(event.getThrowable());
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.processError.setValue(event.getThrowable());
            }
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onCardsUpdated(PaymentsManager.UpdateWalletCardEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (event.getPayload() != null) {
                event.getPayload().getApproved();
                for (DisplayCard displayCard : event.getDisplayCardList()) {
                    addWalletCreditCard(displayCard);
                    updateCreditCardIfPresent(displayCard);
                }
                LogInstrumentation.d("onCardsUpdated", event.toString());
                this._onWalletUpdated.setValue(new Event<>(Unit.INSTANCE));
            } else {
                LogInstrumentation.e("onCardsUpdated Error", event.toString());
                MutableLiveData<Event<Throwable>> mutableLiveData = this._onWalletUpdateError;
                Object obj = CardValidator.INSTANCE.getContentCopyData().getGlobalErrors().get("walletEdit");
                Map map = obj instanceof Map ? (Map) obj : null;
                mutableLiveData.setValue(new Event<>(new Throwable(map != null ? (String) map.get("declined") : null)));
            }
        } else {
            Throwable throwable = event.getThrowable();
            if (throwable instanceof UnSuccessStatusException) {
                strValueOf = String.valueOf(((UnSuccessStatusException) throwable).getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? "500" : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
            MutableLiveData<Event<Throwable>> mutableLiveData2 = this._onWalletUpdateError;
            Object obj2 = CardValidator.INSTANCE.getContentCopyData().getGlobalErrors().get("walletEdit");
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            mutableLiveData2.setValue(new Event<>(new Throwable(map2 != null ? (String) map2.get("declined") : null)));
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onCardRemoved(PaymentsManager.DeleteWalletCardEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (event.getPayload() != null) {
                LogInstrumentation.d("onCardRemoved", event.toString());
                if (Intrinsics.areEqual(event.getToken(), "REWARDS_CARD")) {
                    removeRewardsCardFromWallet();
                } else {
                    removeWalletCard$dpay_ui_release(event.getToken());
                }
            } else {
                LogInstrumentation.e("onCardsUpdated Error", event.toString());
            }
        } else {
            Throwable throwable = event.getThrowable();
            if (throwable instanceof UnSuccessStatusException) {
                strValueOf = String.valueOf(((UnSuccessStatusException) throwable).getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? "500" : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
        }
        this.isLoading.setValue(Boolean.FALSE);
        this._onRemoveWalletCardProcessed.setValue(new Event<>(Unit.INSTANCE));
    }

    @Subscribe
    public final void onSessionExtended(PaymentsManager.SessionExtensionEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (event.getPayload() != null) {
                MutableLiveData<Double> mutableLiveData = this.sessionTTL;
                Integer num = event.getPayload().minutes;
                mutableLiveData.setValue(this.sessionTTL.getValue());
                LogInstrumentation.d("onSessionExtended", event.toString());
            } else {
                LogInstrumentation.e("onSessionExtended Error", event.toString());
                this.sessionExtensionError.postValue(new Throwable("onSessionExtended error"));
            }
        } else {
            Throwable throwable = event.getThrowable();
            if (throwable instanceof UnSuccessStatusException) {
                strValueOf = String.valueOf(((UnSuccessStatusException) throwable).getStatusCode());
            } else {
                strValueOf = throwable instanceof SocketTimeoutException ? "500" : this.errorCodeFromBackend;
            }
            this.errorCodeFromBackend = strValueOf;
            this.sessionExtensionError.postValue(event.getThrowable());
            LogInstrumentation.e("onCardsUpdated Error", event.toString());
        }
        this.isLoading.setValue(Boolean.FALSE);
    }

    private final void loadSessionInProgress(Session session) {
        try {
            CardValidator cardValidator = CardValidator.INSTANCE;
            FinancialSettingsHelper financialSettingsHelper = cardValidator.getFinancialSettingsHelper();
            Map<String, ? extends Object> financialSettings = session.getFinancialSettings();
            Intrinsics.checkNotNullExpressionValue(financialSettings, "financialSettings");
            financialSettingsHelper.setFinancialSettings(financialSettings);
            Companion companion = INSTANCE;
            Object obj = session.getFinancialSettings().get("cardCountLimits");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Double?>");
            this.cardCount = companion.createCount(TypeIntrinsics.asMutableMap(obj));
            ClientSettingsHelper clientSettingsHelper = cardValidator.getClientSettingsHelper();
            Map<String, ? extends Object> clientSettings = session.getClientSettings();
            Intrinsics.checkNotNullExpressionValue(clientSettings, "clientSettings");
            clientSettingsHelper.setClientSettings(clientSettings);
            session.getContent();
            throw null;
        } catch (TypeCastException e) {
            this.sessionError.setValue(e);
        }
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayErrorLogger
    public void sendDeviceErrorLogs(String tag, int severity, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.paymentsManager.sendLogs(tag, severity, message);
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayErrorLogger
    public void sendDeviceLogs(String tag, int severity, DpayDeviceIdHelper.DpayLogMessage message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.paymentsManager.sendLogs(tag, severity, message);
    }

    public final void loadSession(String token, String paymentClient, String authToken, String hmac, String hmacVersion) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        this.authzToken = authToken;
        this.clientId = paymentClient;
        this.sessionToken = token;
        if (this.activeSession.getValue() != null) {
            Session value = this.activeSession.getValue();
            if (Intrinsics.areEqual(value != null ? value.getId() : null, token)) {
                this.sessionLoaded = true;
                return;
            }
        }
        this.sessionLoaded = false;
        removeCreditCards();
        removeStoredValueCards();
        this.sessionError.setValue(null);
        this.processError.setValue(null);
        this.isOrderCompleted = false;
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.loadSession(token, paymentClient, authToken, hmac, hmacVersion, this.isSessionRetry);
    }

    public final void unlockGiftCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
        linkedHashMap.put("cardToken", cardToken);
        Map<String, String> confirmation = card.getDetails().getConfirmation();
        Intrinsics.checkNotNullExpressionValue(confirmation, "card.details.confirmation");
        linkedHashMap.put("confirmation", confirmation);
        linkedHashMap.put("issuer", String.valueOf(card.getIssuer()));
        CardTypeEnum type = card.getDetails().getType();
        Intrinsics.checkNotNullExpressionValue(type, "card.details.type");
        linkedHashMap.put("type", type);
        Double amount = card.getDetails().getAmount();
        Intrinsics.checkNotNullExpressionValue(amount, "card.details.amount");
        linkedHashMap.put("amount", amount);
        List<? extends Map<String, ? extends Object>> listListOf = CollectionsKt.listOf(linkedHashMap);
        this.isLoading.setValue(Boolean.TRUE);
        this.paymentsManager.unlockGiftCard(listListOf);
    }

    public final void updatePrice(double newPrice) {
        double dRound = DoubleExtensionsKt.round(newPrice - this.orderAmount, 2);
        if (dRound == FolioConstants.AMOUNT_ZERO) {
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

    public final void removeCreditCards() {
        moveDisplayCardsToWallet();
        this._displayCreditCards.setValue(CollectionsKt.emptyList());
        this.payWithCreditCards.clear();
        isReadyToPay();
    }

    private final void moveDisplayCardsToWallet() {
        List<DisplayCard> value = this.displayCreditCards.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                addWalletCreditCard((DisplayCard) it.next());
            }
        }
    }

    public final void removeAllRewardsCards() {
        ArrayList arrayList;
        MutableLiveData<List<DisplayCard>> mutableLiveData = this.displayStoredValueCards;
        List<DisplayCard> value = mutableLiveData.getValue();
        if (value != null) {
            arrayList = new ArrayList();
            for (Object obj : value) {
                if (((DisplayCard) obj).getIssuer() != IssuerNameEnum.SV) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        mutableLiveData.setValue(arrayList);
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((DisplayCard) obj2).getIssuer() != IssuerNameEnum.SV) {
                arrayList2.add(obj2);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList((Collection) arrayList2);
        isReadyToPay();
    }

    public final void removeStoredValueCards() {
        this.displayStoredValueCards.setValue(CollectionsKt.emptyList());
        this.payWithStoredValueCards.clear();
        isReadyToPay();
    }

    public final void removeStoredValueCard(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), token)) {
                arrayList.add(obj);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList((Collection) arrayList);
        List<DisplayCard> value = this.displayStoredValueCards.getValue();
        if (value != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().getCardToken(), token)) {
                    arrayList2.add(obj2);
                }
            }
            this.displayStoredValueCards.postValue(arrayList2);
        }
        isReadyToPay();
    }

    public final boolean isCardInWalletOrOrder(String token) {
        List<DisplayCard> value;
        List mutableList;
        Intrinsics.checkNotNullParameter(token, "token");
        return token.length() > 0 && (value = getDisplayStoredValue().getValue()) != null && (mutableList = CollectionsKt.toMutableList((Collection) value)) != null && CardHelperKt.isCardInList(mutableList, token);
    }

    public final void processRemoveWalletCard(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Session value = this.activeSession.getValue();
        if (value != null) {
            value.getUser();
        }
    }

    public final void removeWalletCard$dpay_ui_release(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        List<DisplayCard> value = this._walletCards.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), token)) {
                    arrayList.add(obj);
                }
            }
            this._walletCards.postValue(CollectionsKt.toMutableList((Collection) arrayList));
        }
        List<DisplayCard> value2 = this._displayCreditCards.getValue();
        if (value2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value2) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().getCardToken(), token)) {
                    arrayList2.add(obj2);
                }
            }
            this._displayCreditCards.postValue(arrayList2);
        }
        List<DisplayCard> list = this.payWithCreditCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj3).getDetails().getCardToken(), token)) {
                arrayList3.add(obj3);
            }
        }
        this.payWithCreditCards = CollectionsKt.toMutableList((Collection) arrayList3);
        isReadyToPay();
    }

    public final void processRemoveRewardsCardFromWallet() {
        Session value = this.activeSession.getValue();
        if (value != null) {
            value.getUser();
        }
    }

    private final void removeRewardsCardFromWallet() {
        PaymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1 paymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1 = new Function1<DisplayCard, Boolean>() { // from class: com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return Boolean.valueOf(card.getDetails().getType() != CardTypeEnum.REWARDS_CARD);
            }
        };
        List<DisplayCard> value = this._walletCards.getValue();
        if (value != null) {
            MutableLiveData<List<DisplayCard>> mutableLiveData = this._walletCards;
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (paymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1.invoke(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            mutableLiveData.postValue(CollectionsKt.toMutableList((Collection) arrayList));
        }
        List<DisplayCard> value2 = this.displayStoredValueCards.getValue();
        if (value2 != null) {
            MutableLiveData<List<DisplayCard>> mutableLiveData2 = this.displayStoredValueCards;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value2) {
                if (paymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1.invoke(obj2).booleanValue()) {
                    arrayList2.add(obj2);
                }
            }
            mutableLiveData2.postValue(arrayList2);
        }
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (paymentViewModel$removeRewardsCardFromWallet$rewardsCardFilter$1.invoke(obj3).booleanValue()) {
                arrayList3.add(obj3);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList((Collection) arrayList3);
        isReadyToPay();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    public final void isReadyToPay() {
        boolean z;
        boolean z2;
        if (this.calculating) {
            return;
        }
        boolean z3 = true;
        this.calculating = true;
        adjustRemainingBalance();
        List<DisplayCard> list = this.payWithStoredValueCards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List<DisplayCard> list2 = this.payWithStoredValueCards;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.GC) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        MutableLiveData<Boolean> mutableLiveData = this.readyToPay;
        if (Intrinsics.areEqual(this.remainingAmount.getValue(), FolioConstants.AMOUNT_ZERO) && !this.payWithStoredValueCards.isEmpty()) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (((!cardValidator.getFinancialSettingsHelper().getPayOnFulfillment() || !z || this.payWithCreditCards.isEmpty()) && z && cardValidator.getFinancialSettingsHelper().getPayOnFulfillment()) || ((!cardValidator.getFinancialSettingsHelper().getGiftCardBackUpRequired() || !z2 || this.payWithCreditCards.isEmpty()) && z2 && cardValidator.getFinancialSettingsHelper().getGiftCardBackUpRequired())) {
                if (this.payWithCreditCards.isEmpty()) {
                    z3 = false;
                }
            }
        } else if (this.payWithCreditCards.isEmpty()) {
            z3 = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z3));
        this.calculating = false;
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

    public final void addCreditCard(DisplayCard card, boolean addToPayCards, boolean prepend) {
        List<DisplayCard> arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List<DisplayCard> value = this._displayCreditCards.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        addUniqueCardToList(card, arrayList, prepend);
        this._displayCreditCards.setValue(CollectionsKt.toList(arrayList));
        if (addToPayCards) {
            addUniqueCardToList(card, this.payWithCreditCards, prepend);
        }
        isReadyToPay();
    }

    private final void updateCreditCardIfPresent(DisplayCard card) {
        List<DisplayCard> value = this._displayCreditCards.getValue();
        if (value != null) {
            for (Object obj : value) {
                if (Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), card.getDetails().getCardToken())) {
                    List mutableList = CollectionsKt.toMutableList((Collection) value);
                    TypeIntrinsics.asMutableCollection(mutableList).remove((DisplayCard) obj);
                    mutableList.add(card);
                    this._displayCreditCards.setValue(CollectionsKt.toList(mutableList));
                }
            }
            obj = null;
            List mutableList2 = CollectionsKt.toMutableList((Collection) value);
            TypeIntrinsics.asMutableCollection(mutableList2).remove((DisplayCard) obj);
            mutableList2.add(card);
            this._displayCreditCards.setValue(CollectionsKt.toList(mutableList2));
        }
    }

    public final boolean hasCreditCardSelected() {
        List<DisplayCard> value = this._displayCreditCards.getValue();
        return !(value == null || value.isEmpty());
    }

    public final boolean shouldNavigateToTheWalletFromAddRewardsCard() {
        List<DisplayCard> list;
        List<DisplayCard> value = this._walletCards.getValue();
        if (!isUserLoggedIn() || (list = value) == null || list.isEmpty()) {
            return false;
        }
        List<DisplayCard> list2 = value;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (DisplayCard displayCard : list2) {
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD || displayCard.getDetails().getType() == CardTypeEnum.DVIC) {
                return true;
            }
        }
        return false;
    }

    public final void addWalletCreditCard(DisplayCard card) {
        List<DisplayCard> arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List<DisplayCard> value = this._walletCards.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        addUniqueCardToList(card, arrayList, true);
        this._walletCards.setValue(CollectionsKt.toList(arrayList));
    }

    public final boolean isCardPresentInStoredValueCards(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List<DisplayCard> value = this.displayStoredValueCards.getValue();
        if (value != null) {
            List<DisplayCard> list = value;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), displayCard.getDetails().getCardToken())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isCardPresentInWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List<DisplayCard> value = this._walletCards.getValue();
        if (value != null) {
            List<DisplayCard> list = value;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), displayCard.getDetails().getCardToken())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isDrrcPresentInTheWallet() {
        List<DisplayCard> value = this._walletCards.getValue();
        if (value != null) {
            List<DisplayCard> list = value;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void coverRemainingBalanceWithCreditCard$default(PaymentViewModel paymentViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        paymentViewModel.coverRemainingBalanceWithCreditCard(z);
    }

    public final void coverRemainingBalanceWithCreditCard(boolean runValidation) {
        DisplayCard displayCard;
        double dDoubleValue;
        List<DisplayCard> value = this.displayCreditCards.getValue();
        if (value != null && (displayCard = (DisplayCard) CollectionsKt.firstOrNull((List) value)) != null) {
            Double value2 = this.remainingAmount.getValue();
            if (value2 == null) {
                dDoubleValue = 0.0d;
            } else {
                Intrinsics.checkNotNullExpressionValue(value2, "remainingAmount.value ?: 0.0");
                dDoubleValue = value2.doubleValue();
            }
            displayCard.setAppliedAmount(dDoubleValue);
            this._orderTotalRemainingAmount.setValue(Double.valueOf(FolioConstants.AMOUNT_ZERO));
        } else {
            Double value3 = this.remainingAmount.getValue();
            if (value3 != null) {
                this._orderTotalRemainingAmount.setValue(value3);
            }
        }
        if (runValidation) {
            isReadyToPay();
        }
    }

    public final void addStoredValueCard(DisplayCard card) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List<DisplayCard> value = this.displayStoredValueCards.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        addUniqueCardToList$default(this, card, list, false, 4, null);
        this.displayStoredValueCards.setValue(CollectionsKt.toList(list));
        addUniqueCardToList$default(this, card, this.payWithStoredValueCards, false, 4, null);
        isReadyToPay();
    }

    public final void validateCreditCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        CardValidator cardValidator = CardValidator.INSTANCE;
        boolean zValidateSecurityCode = cardValidator.validateSecurityCode(card.getDetails().getSecurityCode(), card.getIssuer());
        boolean z = !cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired() || validatePhone(card);
        if ((zValidateSecurityCode && z) || !this.cvvRequired || ((card.getIsCardOnFile() && !cardValidator.getFinancialSettingsHelper().getStoredCvvRequired()) || card.getDetails().getType() == CardTypeEnum.DVIC)) {
            addUniqueCardToList$default(this, card, this.payWithCreditCards, false, 4, null);
            isReadyToPay();
        } else {
            invalidateCreditCard(card);
        }
    }

    public final void validateStoredValueCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (!cardValidator.isOrderAmountExceeded(card) && !cardValidator.isBalanceExceeded(card) && !cardValidator.isAppliedAmountZero(card)) {
            addUniqueCardToList$default(this, card, this.payWithStoredValueCards, false, 4, null);
            isReadyToPay();
        } else {
            invalidateStoredValueCard(card);
        }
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

    public final void invalidateCreditCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithCreditCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE)) {
            isReadyToPay();
        }
    }

    public final void addToApprovedList(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        addUniqueCardToList$default(this, card, this.previouslyApprovedSvCards, false, 4, null);
    }

    public final void invalidateStoredValueCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithStoredValueCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE)) {
            isReadyToPay();
        }
    }

    public final List<UICountry> getCountryCodes() {
        Session value = this.activeSession.getValue();
        if (value != null) {
            value.getContent();
        }
        return CollectionsKt.emptyList();
    }

    static /* synthetic */ void addUniqueCardToList$default(PaymentViewModel paymentViewModel, DisplayCard displayCard, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        paymentViewModel.addUniqueCardToList(displayCard, list, z);
    }

    private final void addUniqueCardToList(DisplayCard card, List<DisplayCard> list, boolean prepend) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DisplayCard) next).getDetails().getCardToken(), card.getDetails().getCardToken()));
        DisplayCard displayCard = (DisplayCard) next;
        if (displayCard == null) {
            if (prepend) {
                list.add(0, card);
                return;
            } else {
                list.add(card);
                return;
            }
        }
        if (prepend) {
            list.remove(list.indexOf(displayCard));
            list.add(0, card);
        } else {
            list.set(list.indexOf(displayCard), card);
        }
    }

    public final void updateWalletCard(DisplayCard card, String recapToken, Long ttp, FraudParameter... additionalParams) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Boolean value = this.isLoading.getValue();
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
            paymentsManager.updateCards(authzToken, clientId == null ? "" : clientId, CollectionsKt.listOf(card), recapToken, ttp, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
        } else {
            PaymentsManager paymentsManager2 = this.paymentsManager;
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            String authzToken2 = cardValidator2.getAuthzToken();
            String str = authzToken2 == null ? "" : authzToken2;
            String clientId2 = cardValidator2.getClientId();
            paymentsManager2.updateCards(str, clientId2 == null ? "" : clientId2, CollectionsKt.listOf(card), recapToken, null, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
        }
        this.firstTimeWalletEdit = false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public final void saveAddress(Address address, Address originalAddress) {
        List arrayList;
        Intrinsics.checkNotNullParameter(address, "address");
        if (isUserLoggedIn()) {
            List<Address> value = this._addressList.getValue();
            if (value != null) {
                arrayList = CollectionsKt.toMutableList((Collection) value);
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

    public final String getClientId() {
        return this.clientId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final MutableLiveData<Boolean> getReadyStatus() {
        return this.readyToPay;
    }

    public final MutableLiveData<Double> getSessionTTL() {
        return this.sessionTTL;
    }

    public final MutableLiveData<Throwable> getSessionError() {
        return this.sessionError;
    }

    public final MutableLiveData<List<DisplayCard>> getDisplayStoredValue() {
        return this.displayStoredValueCards;
    }

    /* JADX INFO: renamed from: getOrderTotal, reason: from getter */
    public final double getOrderAmount() {
        return this.orderAmount;
    }

    public final MutableLiveData<Event<ProcessedCards>> getProcessedCards() {
        return this.processedCards;
    }

    public final MutableLiveData<Throwable> getProcessError() {
        return this.processError;
    }

    public final MutableLiveData<Session> getSession() {
        return this.activeSession;
    }

    /* JADX INFO: renamed from: isCvvRequired, reason: from getter */
    public final boolean getCvvRequired() {
        return this.cvvRequired;
    }

    public final MutableLiveData<Double> remainingAmountToPay() {
        return this.remainingAmount;
    }

    public final List<DisplayCard> getRewardsCards() {
        return getStoredValueCardsByType(CardTypeEnum.REWARDS_CARD);
    }

    public final List<DisplayCard> getGiftCards() {
        return getStoredValueCardsByType(CardTypeEnum.GIFT_CARD);
    }

    public final List<DisplayCard> getCreditCards() {
        List<DisplayCard> value = this._displayCreditCards.getValue();
        return value == null ? CollectionsKt.emptyList() : value;
    }

    public final List<DisplayCard> getStoredValueCards() {
        List<DisplayCard> value = this.displayStoredValueCards.getValue();
        return value == null ? CollectionsKt.emptyList() : value;
    }

    public final boolean shouldDisplayWalletFromReviewAndPurchase() {
        List<DisplayCard> value;
        List<DisplayCard> value2;
        return (!isUserLoggedIn() || (value = this.walletCards.getValue()) == null || value.isEmpty() || (value2 = this.displayStoredValueCards.getValue()) == null || value2.size() != 0) ? false : true;
    }

    public final boolean shouldDisplayWalletFromPaymentDetails() {
        List<DisplayCard> value;
        return (!isUserLoggedIn() || (value = this.walletCards.getValue()) == null || value.isEmpty()) ? false : true;
    }

    private final List<DisplayCard> getStoredValueCardsByType(CardTypeEnum type) {
        List<DisplayCard> value = this.displayStoredValueCards.getValue();
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((DisplayCard) obj).getDetails().getType() == type) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void resumeListener() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    /* JADX INFO: renamed from: isSessionLoaded, reason: from getter */
    public final boolean getSessionLoaded() {
        return this.sessionLoaded;
    }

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
            Intrinsics.checkNotNullExpressionValue(type, "display.details.type");
            IssuerNameEnum issuer = displayCard.getIssuer();
            Double value = this.remainingAmount.getValue();
            if (value == null) {
                value = Double.valueOf(displayCard.getAppliedAmount());
            }
            Intrinsics.checkNotNullExpressionValue(value, "remainingAmount.value ?: display.appliedAmount");
            double dDoubleValue = value.doubleValue();
            String cardProductName = displayCard.getDetails().getCardProductName();
            Intrinsics.checkNotNullExpressionValue(cardProductName, "display.details.cardProductName");
            arrayList.add(new BasicCardDetails(displayNumber, cardholderName, profilePhone, billingAddress, exprDate, type, issuer, FolioConstants.AMOUNT_ZERO, dDoubleValue, cardProductName, displayCard.getDetails().isStoredCard(), 128, null));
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
        List listPlus = CollectionsKt.plus((Collection) list2, (Iterable) arrayList2);
        List<DisplayCard> list4 = this.payWithStoredValueCards;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(convertDisplayToDetails((DisplayCard) it3.next()));
        }
        return CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList3);
    }

    private final BasicCardDetails convertDisplayToDetails(DisplayCard display) {
        String displayNumber = display.getDisplayNumber();
        Phone profilePhone = display.getDetails().getProfilePhone();
        Address billingAddress = display.getDetails().getBillingAddress();
        String exprDate = display.getDetails().getExprDate();
        CardTypeEnum type = display.getDetails().getType();
        Intrinsics.checkNotNullExpressionValue(type, "display.details.type");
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

    private final boolean filterCreditCardsWithSvBackup() {
        List<DisplayCard> list = this.payWithStoredValueCards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.GC) {
                    return !DoubleExtensionsKt.isNotPositive(this.remainingAmount.getValue()) || CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired();
                }
            }
        }
        List<DisplayCard> list2 = this.payWithStoredValueCards;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.SV) {
                    if (!DoubleExtensionsKt.isNotPositive(this.remainingAmount.getValue()) || CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                        break;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private final void adjustRemainingNegativeDelta(double delta) {
        Double dValueOf;
        double d = FolioConstants.AMOUNT_ZERO;
        Double dValueOf2 = Double.valueOf(FolioConstants.AMOUNT_ZERO);
        double dRound = DoubleExtensionsKt.round(FolioConstants.AMOUNT_ZERO - delta, 2);
        List<DisplayCard> value = this.displayCreditCards.getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
        }
        if (!this.payWithStoredValueCards.isEmpty()) {
            Iterator<T> it = this.payWithStoredValueCards.iterator();
            double dRound2 = 0.0d;
            while (it.hasNext()) {
                dRound2 = DoubleExtensionsKt.round(dRound2 + ((DisplayCard) it.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard : CollectionsKt.asReversed(value)) {
                double appliedAmount = displayCard.getAppliedAmount();
                if (dRound >= displayCard.getAppliedAmount()) {
                    displayCard.getDetails().setAmount(dValueOf2);
                    displayCard.setAppliedAmount(d);
                } else {
                    displayCard.getDetails().setAmount(Double.valueOf(DoubleExtensionsKt.round(displayCard.getAppliedAmount() - dRound, 2)));
                    displayCard.setAppliedAmount(DoubleExtensionsKt.round(displayCard.getAppliedAmount() - dRound, 2));
                }
                dRound = DoubleExtensionsKt.round(dRound - DoubleExtensionsKt.round(appliedAmount - displayCard.getAppliedAmount(), 2), 2);
                d = FolioConstants.AMOUNT_ZERO;
            }
            Iterator<T> it2 = value.iterator();
            while (it2.hasNext()) {
                dRound2 = DoubleExtensionsKt.round(dRound2 + ((DisplayCard) it2.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard2 : CollectionsKt.asReversedMutable(this.payWithStoredValueCards)) {
                double dRound3 = DoubleExtensionsKt.round(displayCard2.getAppliedAmount() - dRound, 2);
                double appliedAmount2 = displayCard2.getAppliedAmount();
                CardDetails details = displayCard2.getDetails();
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dRound3))) {
                    displayCard2.setAppliedAmount(FolioConstants.AMOUNT_ZERO);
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
            double appliedAmount3 = FolioConstants.AMOUNT_ZERO;
            Iterator<T> it3 = this.payWithStoredValueCards.iterator();
            while (it3.hasNext()) {
                appliedAmount3 += ((DisplayCard) it3.next()).getAppliedAmount();
            }
            d = appliedAmount3;
        }
        MutableLiveData<Double> mutableLiveData = this.remainingAmount;
        double d2 = this.orderAmount;
        if (d != d2 && d <= d2) {
            dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(d2 - d, 2));
        }
        mutableLiveData.setValue(dValueOf2);
        coverRemainingBalanceWithCreditCard$default(this, false, 1, null);
    }

    private final void adjustRemainingDelta(double delta) {
        Double dValueOf;
        DisplayCard displayCard;
        double dRound = FolioConstants.AMOUNT_ZERO;
        Double dValueOf2 = Double.valueOf(FolioConstants.AMOUNT_ZERO);
        if (!this.payWithStoredValueCards.isEmpty()) {
            List<DisplayCard> value = this.displayCreditCards.getValue();
            if (value != null && (displayCard = (DisplayCard) CollectionsKt.firstOrNull((List) value)) != null) {
                delta = DoubleExtensionsKt.round(delta + displayCard.getAppliedAmount(), 2);
                displayCard.setAppliedAmount(FolioConstants.AMOUNT_ZERO);
            }
            for (DisplayCard displayCard2 : this.payWithStoredValueCards) {
                double dRound2 = DoubleExtensionsKt.round(delta + displayCard2.getAppliedAmount(), 2);
                CardDetails details = displayCard2.getDetails();
                if (displayCard2.getAppliedAmount() <= displayCard2.getBalance() && (displayCard2.getBalance() >= dRound2 || displayCard2.getAppliedAmount() >= dRound2)) {
                    displayCard2.setAppliedAmount(dRound2);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else {
                    displayCard2.setAppliedAmount(displayCard2.getBalance());
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                }
                details.setAmount(dValueOf);
                delta = dRound2 - displayCard2.getAppliedAmount();
                dRound += DoubleExtensionsKt.round(displayCard2.getAppliedAmount(), 2);
            }
        }
        MutableLiveData<Double> mutableLiveData = this.remainingAmount;
        double d = this.orderAmount;
        if (dRound != d) {
            if (dRound > d) {
                adjustRemainingNegativeDelta(DoubleExtensionsKt.round(dRound - d, 2));
            } else {
                dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(d - dRound, 2));
            }
        }
        mutableLiveData.setValue(dValueOf2);
        coverRemainingBalanceWithCreditCard$default(this, false, 1, null);
    }

    public final void adjustRemainingBalance() {
        double dRound;
        double appliedAmount;
        Double dValueOf;
        Double dValueOf2 = Double.valueOf(FolioConstants.AMOUNT_ZERO);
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
                double dRound2 = DoubleExtensionsKt.round(this.orderAmount - dRound, 2);
                CardDetails details = displayCard.getDetails();
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dRound2))) {
                    displayCard.setAppliedAmount(FolioConstants.AMOUNT_ZERO);
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                } else if (DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount())) || !displayCard.getTouched()) {
                    if (displayCard.getBalance() >= dRound2) {
                        displayCard.setAppliedAmount(dRound2);
                        appliedAmount = displayCard.getAppliedAmount();
                    } else {
                        displayCard.setAppliedAmount(displayCard.getBalance());
                        appliedAmount = displayCard.getAppliedAmount();
                    }
                    dValueOf = Double.valueOf(appliedAmount);
                } else {
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                }
                details.setAmount(dValueOf);
                dRound += DoubleExtensionsKt.round(displayCard.getAppliedAmount(), 2);
            }
        }
        MutableLiveData<Double> mutableLiveData = this.remainingAmount;
        double d = this.orderAmount;
        if (dRound == d) {
            addFundsToCredit(FolioConstants.AMOUNT_ZERO);
        } else if (dRound > d) {
            adjustRemainingNegativeDelta(DoubleExtensionsKt.round(dRound - d, 2));
            addFundsToCredit(FolioConstants.AMOUNT_ZERO);
        } else {
            addFundsToCredit(DoubleExtensionsKt.round(d - dRound, 2));
            dValueOf2 = Double.valueOf(DoubleExtensionsKt.round(this.orderAmount - dRound, 2));
        }
        mutableLiveData.setValue(dValueOf2);
    }

    private final void addFundsToCredit(double amount) {
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull((List) this.payWithCreditCards);
        if (displayCard != null) {
            displayCard.getDetails().setAmount(Double.valueOf(amount));
        }
    }

    public final Companion getCardCountLimit() {
        Companion companion = this.cardCount;
        if (companion != null) {
            return companion;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardCount");
        return null;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel$CardCount, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0018\u001a\u00020\u00002\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001aR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "", "()V", "credit", "", "getCredit", "()I", "setCredit", "(I)V", "gift", "getGift", "setGift", "rewards", "getRewards", "setRewards", "svTotal", "getSvTotal", "setSvTotal", "svTotalTypes", "getSvTotalTypes", "setSvTotalTypes", "total", "getTotal", "setTotal", "createCount", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCredit() {
            return PaymentViewModel.credit;
        }

        public final void setCredit(int i) {
            PaymentViewModel.credit = i;
        }

        public final int getGift() {
            return PaymentViewModel.gift;
        }

        public final void setGift(int i) {
            PaymentViewModel.gift = i;
        }

        public final int getRewards() {
            return PaymentViewModel.rewards;
        }

        public final void setRewards(int i) {
            PaymentViewModel.rewards = i;
        }

        public final int getSvTotal() {
            return PaymentViewModel.svTotal;
        }

        public final void setSvTotal(int i) {
            PaymentViewModel.svTotal = i;
        }

        public final int getSvTotalTypes() {
            return PaymentViewModel.svTotalTypes;
        }

        public final void setSvTotalTypes(int i) {
            PaymentViewModel.svTotalTypes = i;
        }

        public final int getTotal() {
            return PaymentViewModel.total;
        }

        public final void setTotal(int i) {
            PaymentViewModel.total = i;
        }

        public final Companion createCount(Map<String, Double> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Double d = map.get("CREDIT_CARD");
            if (d != null) {
                setCredit(MathKt.roundToInt(d.doubleValue()));
            }
            Double d2 = map.get("GIFT_CARD");
            if (d2 != null) {
                setGift(MathKt.roundToInt(d2.doubleValue()));
            }
            Double d3 = map.get("REWARDS_CARD");
            if (d3 != null) {
                setRewards(MathKt.roundToInt(d3.doubleValue()));
            }
            Double d4 = map.get("svTotal");
            if (d4 != null) {
                setSvTotal(MathKt.roundToInt(d4.doubleValue()));
            }
            Double d5 = map.get("svTotalTypes");
            if (d5 != null) {
                setSvTotalTypes(MathKt.roundToInt(d5.doubleValue()));
            }
            Double d6 = map.get("total");
            if (d6 != null) {
                setTotal(MathKt.roundToInt(d6.doubleValue()));
            }
            return this;
        }
    }

    public final String getPaymentErrorCode(boolean is1405, boolean hasCreditDecline) {
        if (is1405) {
            return "1405";
        }
        List<DisplayCard> value = this._displayCreditCards.getValue();
        int size = value != null ? value.size() : 0;
        int iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType(this.displayStoredValueCards.getValue(), IssuerNameEnum.GC);
        int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType(this.displayStoredValueCards.getValue(), IssuerNameEnum.SV);
        if (isSingleSvcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2)) {
            return "1401";
        }
        if (isSingleCcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2)) {
            return "1402";
        }
        if (isMultiSvcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2, hasCreditDecline)) {
            return "1403";
        }
        if (isMultiCcDecline(size, iHowManyOfWhatType, iHowManyOfWhatType2, hasCreditDecline)) {
            return "1404";
        }
        return null;
    }

    public final List<DisplayCard> getPayWithCards() {
        return this.payWithCards;
    }

    /* JADX INFO: renamed from: getPaymentErrorCodeFromBackend, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }
}
