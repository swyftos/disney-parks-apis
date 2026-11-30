package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.payments.models.enums.SessionTypeEnum;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtil;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CreditCardSummaryView;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.WalletCardSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\t*\b¬\u0001¯\u0001²\u0001µ\u0001\u0018\u0000 »\u00012\u00020\u00012\u00020\u0002:\u0004¼\u0001»\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010!\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"2\b\b\u0002\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u0010\u0004J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u0010\u001eJ\u0017\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u0010\u001eJ\u0017\u00109\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010\u001eJ\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b>\u0010%J\u000f\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\b?\u0010*J\u0017\u0010@\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J\u0017\u0010C\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020:H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u0019\u0010J\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\u00052\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0005H\u0016¢\u0006\u0004\bW\u0010\u0004J)\u0010]\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u00020\u00052\u0006\u0010_\u001a\u00020\u00162\b\b\u0002\u0010`\u001a\u00020\u0018¢\u0006\u0004\ba\u0010\u001bJ\u0015\u0010b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bb\u0010\u000eJ\u0015\u0010b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020X¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\u0005¢\u0006\u0004\bd\u0010\u0004J\u0019\u0010g\u001a\u00020\u00052\b\b\u0002\u0010e\u001a\u00020\u0018H\u0000¢\u0006\u0004\bf\u0010\u001eJ!\u0010m\u001a\u00020\u00052\u0006\u0010i\u001a\u00020h2\b\b\u0002\u0010j\u001a\u00020\u0018H\u0000¢\u0006\u0004\bk\u0010lJ+\u0010r\u001a\u00020\u00052\u0006\u0010o\u001a\u00020n2\u0012\u0010q\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0pH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0005H\u0016¢\u0006\u0004\bt\u0010\u0004J\u000f\u0010u\u001a\u00020\u0005H\u0016¢\u0006\u0004\bu\u0010\u0004R\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010}R\u0016\u0010\u007f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R \u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R%\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0p8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b0\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R#\u0010\u0091\u0001\u001a\f\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010 \u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010}R\u0018\u0010¡\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010}R\u0018\u0010¢\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010}R\u0018\u0010£\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010}R\u0018\u0010¤\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010}R&\u0010¦\u0001\u001a\u000f\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0087\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010°\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¶\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010º\u0001\u001a\u0004\u0018\u00010v8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001¨\u0006½\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$OnWalletConsentNavigationListener;", "<init>", "()V", "", "applyCheckoutPaymentCopy", "launchWalletConsent", "canUseNavLink", "updateCreditCardIcons", "maxLimitAnalytics", "", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRICE, "internalUpdatePrice", "(D)V", "removeFocusFromPayments", "validateStoredValueCards", "clearStoredValueAmountMods", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "lockStoredValueDeclines", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "loadDvic", "loadInstantCardData", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Z)V", "isChecked", "saveDvicToProfile", "(Z)V", "populateCmsContentSaveToProfile", "reloadCards", "toggleDvicSelection", "", "cards", "loadCreditCardData", "(Ljava/util/List;)V", "shouldRerunPrice", "loadStoredValueData", "(Ljava/util/List;Z)V", "anyStoredValueRequiresCvv", "()Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "cardCount", "toggleAddingMoreSV", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;Ljava/util/List;)V", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;)V", "adjustRemainingBalanceHeader", "selectivelyDisableSV", "showUnsupportedState", "shouldEnable", "toggleCreditCardSection", "toggleStoredValueSection", "enableCheckoutPageOnError", "", "token", "resetRewardsCardEntry", "(Ljava/lang/String;)V", "loadWalletCardData", "showAddCreditButton", "removeWalletCardByToken", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "openAddCreditCard", "openEditCreditCard", "openAddStoredValueCard", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "displayCard", com.disney.wdpro.park.dashboard.utils.e.INITIAL_LOAD, "updateView", "updatePrice", "(I)V", "hideKeyboard", com.disney.wdpro.park.dashboard.utils.e.OPEN, "openWallet$dpay_ui_release", "openWallet", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "lock", "openPreSelectedStoredValueCard$dpay_ui_release", "(Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Z)V", "openPreSelectedStoredValueCard", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "onLaunchWalletMergeCompleted", "onRejectConsent", "Lrm/l;", "_binding", "Lrm/l;", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "stagedCardView", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "shouldLoadDvic", "Z", "dvicRadioSelected", "prevReadyState", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "previousCards", "Ljava/util/List;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "images", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/payments/models/Session;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/support/util/u;", "keyboardUtil", "Lcom/disney/wdpro/support/util/u;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "canModifyPrice", "wasPriceUpdated", "wasCreditDeclined", "isNestedFlow", "isRetry", "", "analyticsContextMap", "lastStagedCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment;", "walletConsentFragment", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$blankCreditSummaryViewListener$1", "blankCreditSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$blankCreditSummaryViewListener$1;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$creditSummaryViewListener$1", "creditSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$creditSummaryViewListener$1;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$walletSummaryViewListener$1", "walletSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$walletSummaryViewListener$1;", "com/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$storedValueSummaryViewListener$1", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$storedValueSummaryViewListener$1;", "getBinding", "()Lrm/l;", "binding", "Companion", "OnPaymentCheckoutNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentCheckoutFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1544:1\n1#2:1545\n1869#3,2:1546\n774#3:1548\n865#3,2:1549\n774#3:1551\n865#3,2:1552\n1761#3,3:1554\n1761#3,3:1557\n1056#3:1560\n774#3:1561\n865#3,2:1562\n1869#3,2:1564\n774#3:1566\n865#3,2:1567\n*S KotlinDebug\n*F\n+ 1 PaymentCheckoutFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment\n*L\n954#1:1546,2\n1037#1:1548\n1037#1:1549,2\n1038#1:1551\n1038#1:1552,2\n1118#1:1554,3\n1119#1:1557,3\n1235#1:1560\n1235#1:1561\n1235#1:1562,2\n1244#1:1564,2\n391#1:1566\n391#1:1567,2\n*E\n"})
public final class PaymentCheckoutFragment extends com.disney.wdpro.commons.f implements WalletConsentFragment.OnWalletConsentNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.l _binding;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private boolean canModifyPrice;
    private DpayAlertDialog deleteWarning;
    private boolean dvicRadioSelected;
    private Map<String, String> images;
    private boolean isNestedFlow;
    private boolean isRetry;
    private com.disney.wdpro.support.util.u keyboardUtil;

    @Nullable
    private DisplayCard lastStagedCard;
    private OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
    private Session session;

    @Nullable
    private CreditCardSummaryView stagedCardView;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @Nullable
    private WalletConsentFragment walletConsentFragment;
    private boolean wasCreditDeclined;
    private boolean wasPriceUpdated;
    private boolean shouldLoadDvic = true;
    private boolean prevReadyState = true;

    @NotNull
    private List<BasicCardDetails> previousCards = CollectionsKt.emptyList();

    @NotNull
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @NotNull
    private final PaymentCheckoutFragment$blankCreditSummaryViewListener$1 blankCreditSummaryViewListener = new CreditCardSummaryView.SummaryViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$blankCreditSummaryViewListener$1
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCardSummaryClicked(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvEntered(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvValidated() {
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onPhoneUpdated(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }
    };

    @NotNull
    private final PaymentCheckoutFragment$creditSummaryViewListener$1 creditSummaryViewListener = new CreditCardSummaryView.SummaryViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$creditSummaryViewListener$1
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCardSummaryClicked(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentCheckoutFragment.openWallet$dpay_ui_release$default(this.this$0, false, 1, null);
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvEntered(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            PaymentViewModel.validateCreditCard$default(paymentViewModel, card, false, 2, null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onCvvValidated() throws NoWhenBranchMatchedException, IOException {
            this.this$0.hideKeyboard();
            this.this$0.adjustRemainingBalanceHeader();
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.SummaryViewListener
        public void onPhoneUpdated(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            PaymentViewModel.validateCreditCard$default(paymentViewModel, card, false, 2, null);
        }
    };

    @NotNull
    private final PaymentCheckoutFragment$walletSummaryViewListener$1 walletSummaryViewListener = new WalletCardSummaryView.WalletSummaryViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$walletSummaryViewListener$1
        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.WalletSummaryViewListener
        public void onCardSummaryDeleteClicked(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.this$0.removeWalletCardByToken(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.WalletSummaryViewListener
        public void onCardSummaryEditClicked(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.CheckoutPaymentWalletEdit);
            this.this$0.openEditCreditCard(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.WalletSummaryViewListener
        public void onWalletCardSummaryClicked(DisplayCard card) {
            PaymentViewModel paymentViewModel;
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel2 = this.this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.removeCreditCards();
            PaymentViewModel paymentViewModel3 = this.this$0.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel3;
            }
            PaymentViewModel.addCreditCard$default(paymentViewModel, card, false, false, 6, null);
            this.this$0.openWallet$dpay_ui_release(false);
        }
    };

    @NotNull
    private final PaymentCheckoutFragment$storedValueSummaryViewListener$1 storedValueSummaryViewListener = new StoredValueSummaryView.StoredValueViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$storedValueSummaryViewListener$1
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onAppliedAmountEntered(DisplayCard card, boolean zeroAmountExcepted) throws NoWhenBranchMatchedException, IOException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            PaymentViewModel paymentViewModel2 = null;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.adjustRemainingBalance();
            PaymentViewModel paymentViewModel3 = this.this$0.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            paymentViewModel2.validateStoredValueCard(card, zeroAmountExcepted);
            this.this$0.adjustRemainingBalanceHeader();
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onAppliedAmountError(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onReadyToProcess(false, CollectionsKt.emptyList());
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onAppliedAmountValidated(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onAppliedAmountChange(card);
            this.this$0.wasPriceUpdated = true;
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onCheckBoxSelected(DisplayCard card, boolean isChecked) {
            Intrinsics.checkNotNullParameter(card, "card");
            if (isChecked) {
                PaymentViewModel paymentViewModel = this.this$0.viewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel, card, false, 2, null);
                return;
            }
            PaymentViewModel paymentViewModel2 = this.this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            PaymentViewModel.invalidateStoredValueCard$default(paymentViewModel2, card, false, 2, null);
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onCvvEntered(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentViewModel paymentViewModel = this.this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            PaymentViewModel.validateStoredValueCard$default(paymentViewModel, card, false, 2, null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.StoredValueViewListener
        public void onCvvValidated(DisplayCard card) throws NoWhenBranchMatchedException, IOException {
            this.this$0.adjustRemainingBalanceHeader();
        }
    };

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PaymentCheckoutFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, String str5, Class cls, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            return companion.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5, cls);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCheckoutFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5, @Nullable Class<DpayAnalyticsService> cls) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, false, false, paymentDisplayType, str5, cls, 48, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCheckoutFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5, @Nullable Class<DpayAnalyticsService> cls) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, z, false, paymentDisplayType, str5, cls, 32, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentCheckoutFragment newInstance(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, boolean useLoader, boolean displayAsNested, @NotNull PaymentDisplayType displayStyle, @NotNull String hmacVersion, @Nullable Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentCheckoutFragment paymentCheckoutFragment = new PaymentCheckoutFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            bundle.putSerializable(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            paymentCheckoutFragment.setArguments(bundle);
            return paymentCheckoutFragment;
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000bH&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H&J\u001a\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J,\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\u0011H&J\u001a\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H\u0016J$\u0010'\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onLaunchCreditFragmentFromCheckOut", "", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/payments/models/Session;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onLaunchStoredValueFragment", "images", "", "", "navigateToWalletFragment", "updatePaymentHeader", "header", "onReadyToProcess", "ready", "", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCanModifyAmount", "onAppliedAmountChange", "card", "onSessionLoaded", "loaded", "error", "", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "canUseNavLink", "isAvailable", "cardTypeToPreSelect", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "launchWalletConsentFlow", "onRejectConsent", "onLaunchWalletMergeCompleted", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentCheckoutNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentCheckoutNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onUserEvent(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                OnPaymentCheckoutNavigationListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void trackAction(@NotNull OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                Intrinsics.checkNotNullParameter(map, "contextMap");
                OnPaymentCheckoutNavigationListener.super.trackAction(paymentsAnalyticsEvent, map);
            }
        }

        static /* synthetic */ void onLaunchCreditFragmentFromCheckOut$default(OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener, Session session, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromCheckOut");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            onPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCheckOut(session, displayCard);
        }

        void canUseNavLink(boolean isAvailable, @Nullable CardTypeEnum cardTypeToPreSelect);

        void launchWalletConsentFlow();

        void navigateToWalletFragment();

        void onAppliedAmountChange(@NotNull DisplayCard card);

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry);

        void onLaunchCreditFragmentFromCheckOut(@NotNull Session session, @Nullable DisplayCard displayCard);

        void onLaunchStoredValueFragment(@NotNull Map<String, String> images);

        void onLaunchWalletMergeCompleted();

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards);

        void onRejectConsent();

        void onSessionLoaded(boolean loaded, @Nullable Throwable error);

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        void updatePaymentHeader(@NotNull String header);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.GC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$hideKeyboard$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$hideKeyboard$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentCheckoutFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object systemService = PaymentCheckoutFragment.this.requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isAcceptingText()) {
                View view = PaymentCheckoutFragment.this.getView();
                inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01de  */
    /* JADX WARN: Code duplicated, block: B:124:0x0207  */
    /* JADX WARN: Code duplicated, block: B:127:0x0215  */
    /* JADX WARN: Code duplicated, block: B:128:0x0223  */
    /* JADX WARN: Code duplicated, block: B:138:0x024b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0258  */
    /* JADX WARN: Code duplicated, block: B:148:0x0270  */
    /* JADX WARN: Code duplicated, block: B:166:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[LOOP:1: B:109:0x01d8->B:168:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01af  */
    public final void adjustRemainingBalanceHeader() throws NoWhenBranchMatchedException, IOException {
        LinearLayout linearLayout;
        rm.l lVar;
        rm.l lVar2;
        rm.l lVar3;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2;
        PaymentViewModel paymentViewModel;
        List list;
        List list2;
        Iterator it;
        rm.l lVar4;
        rm.l lVar5;
        rm.l lVar6;
        TextView textView3;
        TextView textView4;
        PaymentViewModel paymentViewModel2;
        String strPaymentCopy;
        LinearLayout linearLayout3;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        LinearLayout linearLayout4;
        TextView textView8;
        LinearLayout linearLayout5;
        LinearLayout linearLayout6;
        LinearLayout linearLayout7;
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel3.getCardCountLimit();
        if (cardCountLimit.getGift() > 0 || cardCountLimit.getRewards() > 0) {
            rm.l lVar7 = get_binding();
            if (lVar7 != null && (linearLayout5 = lVar7.appliedBalanceSummaryLayout) != null) {
                linearLayout5.setVisibility(0);
            }
            rm.l lVar8 = get_binding();
            if (lVar8 != null && (textView8 = lVar8.appliedBalanceAmountText) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                Double svTotalApplied$dpay_ui_release = paymentViewModel4.getSvTotalApplied$dpay_ui_release();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(svTotalApplied$dpay_ui_release != null ? svTotalApplied$dpay_ui_release.doubleValue() : 0.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView8.setText("$" + str);
            }
            PaymentViewModel paymentViewModel5 = this.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            List<DisplayCard> listEmptyList = (List) paymentViewModel5.getDisplayStoredValue().getValue();
            PaymentViewModel paymentViewModel6 = this.viewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel6 = null;
            }
            double orderAmount = paymentViewModel6.getOrderAmount();
            PaymentViewModel paymentViewModel7 = this.viewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel7 = null;
            }
            Double svTotalApplied$dpay_ui_release2 = paymentViewModel7.getSvTotalApplied$dpay_ui_release();
            double dRound = DoubleExtensionsKt.round(orderAmount - (svTotalApplied$dpay_ui_release2 != null ? svTotalApplied$dpay_ui_release2.doubleValue() : 0.0d), 2);
            List<DisplayCard> list3 = listEmptyList;
            if (list3 == null || list3.isEmpty()) {
                rm.l lVar9 = get_binding();
                if (lVar9 != null && (linearLayout = lVar9.remainingBalanceSummaryLayout) != null) {
                    linearLayout.setVisibility(8);
                }
                toggleCreditCardSection(true);
                toggleDvicSelection$default(this, false, 1, null);
            } else if (DoubleExtensionsKt.isMoreThanZero(Double.valueOf(dRound))) {
                rm.l lVar10 = get_binding();
                if (lVar10 != null && (linearLayout4 = lVar10.remainingBalanceSummaryLayout) != null) {
                    linearLayout4.setVisibility(0);
                }
                rm.l lVar11 = get_binding();
                if (lVar11 != null && (textView7 = lVar11.remainingBalanceSummaryText) != null) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    textView7.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_remaining_balance_required"));
                }
                rm.l lVar12 = get_binding();
                if (lVar12 != null && (textView6 = lVar12.remainingBalanceAmountText) != null) {
                    textView6.setVisibility(0);
                }
                rm.l lVar13 = get_binding();
                if (lVar13 != null && (textView5 = lVar13.remainingBalanceAmountText) != null) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dRound)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView5.setText("$" + str2);
                }
                toggleCreditCardSection(true);
                toggleDvicSelection$default(this, false, 1, null);
            } else if (CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
                PaymentViewModel paymentViewModel8 = this.viewModel;
                if (paymentViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel8 = null;
                }
                List list4 = (List) paymentViewModel8.getDisplayStoredValue().getValue();
                if (list4 != null) {
                    List list5 = list4;
                    if ((list5 instanceof Collection) && list5.isEmpty()) {
                        if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                            paymentViewModel = this.viewModel;
                            if (paymentViewModel == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel = null;
                            }
                            list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                            if (list != null) {
                                list2 = list;
                                if (list2 instanceof Collection) {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                            }
                                        }
                                    }
                                } else {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        lVar = get_binding();
                        if (lVar != null) {
                            linearLayout2.setVisibility(0);
                        }
                        lVar2 = get_binding();
                        if (lVar2 != null) {
                            Context contextRequireContext2 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                            textView2.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_remaining_balance_none_required"));
                        }
                        lVar3 = get_binding();
                        if (lVar3 != null) {
                            textView.setVisibility(8);
                        }
                        toggleCreditCardSection(false);
                    } else {
                        Iterator it2 = list5.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                                    paymentViewModel = this.viewModel;
                                    if (paymentViewModel == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        paymentViewModel = null;
                                    }
                                    list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                                    if (list != null) {
                                        list2 = list;
                                        if (list2 instanceof Collection) {
                                            it = list2.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it = list2.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                lVar = get_binding();
                                if (lVar != null) {
                                    linearLayout2.setVisibility(0);
                                }
                                lVar2 = get_binding();
                                if (lVar2 != null) {
                                    Context contextRequireContext3 = requireContext();
                                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                                    textView2.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext3, "payment_remaining_balance_none_required"));
                                }
                                lVar3 = get_binding();
                                if (lVar3 != null) {
                                    textView.setVisibility(8);
                                }
                                toggleCreditCardSection(false);
                            } else if (((DisplayCard) it2.next()).getIssuer() == IssuerNameEnum.GC) {
                            }
                        }
                    }
                }
                lVar4 = get_binding();
                if (lVar4 != null) {
                    linearLayout3.setVisibility(0);
                }
                lVar5 = get_binding();
                if (lVar5 != null) {
                    paymentViewModel2 = this.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    if (paymentViewModel2.getPayWithCcCards().isEmpty()) {
                        Context contextRequireContext4 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext4, "payment_remaining_balance_backup_required");
                    } else {
                        Context contextRequireContext5 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext5, "payment_remaining_balance_none_required");
                    }
                    textView4.setText(strPaymentCopy);
                }
                lVar6 = get_binding();
                if (lVar6 != null) {
                    textView3.setVisibility(8);
                }
                toggleCreditCardSection(true);
                toggleDvicSelection$default(this, false, 1, null);
            } else {
                if (CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                    paymentViewModel = this.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                    if (list != null) {
                        list2 = list;
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((DisplayCard) it.next()).getIssuer() == IssuerNameEnum.SV) {
                                    }
                                }
                            }
                        }
                    }
                    lVar4 = get_binding();
                    if (lVar4 != null && (linearLayout3 = lVar4.remainingBalanceSummaryLayout) != null) {
                        linearLayout3.setVisibility(0);
                    }
                    lVar5 = get_binding();
                    if (lVar5 != null && (textView4 = lVar5.remainingBalanceSummaryText) != null) {
                        paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        if (paymentViewModel2.getPayWithCcCards().isEmpty()) {
                            Context contextRequireContext6 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                            strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext6, "payment_remaining_balance_backup_required");
                        } else {
                            Context contextRequireContext7 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
                            strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext7, "payment_remaining_balance_none_required");
                        }
                        textView4.setText(strPaymentCopy);
                    }
                    lVar6 = get_binding();
                    if (lVar6 != null && (textView3 = lVar6.remainingBalanceAmountText) != null) {
                        textView3.setVisibility(8);
                    }
                    toggleCreditCardSection(true);
                    toggleDvicSelection$default(this, false, 1, null);
                }
                lVar = get_binding();
                if (lVar != null && (linearLayout2 = lVar.remainingBalanceSummaryLayout) != null) {
                    linearLayout2.setVisibility(0);
                }
                lVar2 = get_binding();
                if (lVar2 != null && (textView2 = lVar2.remainingBalanceSummaryText) != null) {
                    Context contextRequireContext8 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                    textView2.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext8, "payment_remaining_balance_none_required"));
                }
                lVar3 = get_binding();
                if (lVar3 != null && (textView = lVar3.remainingBalanceAmountText) != null) {
                    textView.setVisibility(8);
                }
                toggleCreditCardSection(false);
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            loadStoredValueData(listEmptyList, false);
            selectivelyDisableSV();
        } else {
            rm.l lVar14 = get_binding();
            if (lVar14 != null && (linearLayout7 = lVar14.appliedBalanceSummaryLayout) != null) {
                linearLayout7.setVisibility(8);
            }
            rm.l lVar15 = get_binding();
            if (lVar15 != null && (linearLayout6 = lVar15.remainingBalanceSummaryLayout) != null) {
                linearLayout6.setVisibility(8);
            }
            toggleCreditCardSection(true);
            toggleDvicSelection$default(this, false, 1, null);
        }
        canUseNavLink();
    }

    private final boolean anyStoredValueRequiresCvv() {
        LinearLayout linearLayout;
        rm.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return false;
        }
        int childCount = linearLayout.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null && storedValueSummaryView.getShouldFocusOnCVV()) {
                z = true;
            }
        }
        return z;
    }

    private final void applyCheckoutPaymentCopy() {
        rm.l lVar = get_binding();
        if (lVar != null) {
            lVar.storedValueSummaryDescription.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_value_summary_description"));
            lVar.appliedBalanceSummaryText.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_applied_balance_label"));
            lVar.appliedBalanceAmountText.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remaining_balance_amount"));
            lVar.addStoredValueCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_value_add_a_card"));
            lVar.remainingBalanceSummaryText.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remaining_balance_required"));
            lVar.remainingBalanceAmountText.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remaining_balance_amount"));
            lVar.dvicRadioButton.setText(PaymentCopyTextKt.paymentCopyAsHtml((Fragment) this, "payment_save_dvic_hmtl_header", new Object[0]));
            lVar.dvicSaveToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile"));
            lVar.dvicSaveCardToProfileHint.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info"));
            lVar.walletLimitPrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_limit_error"));
            lVar.creditRadioButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_header"));
            lVar.creditCardSummaryDescription.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_header"));
            lVar.walletErrorMessage.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_merge_error"));
            lVar.walletPartialFailureLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_error_card_label"));
            lVar.walletReloadConfirmLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_card_label"));
            lVar.selectWalletCardLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_wallet_card_label"));
            lVar.addCreditCardToWalletButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_header"));
            lVar.storedValueSummaryHeader.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_value_summary_description"));
            lVar.disneyGiftCardIcon.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_disney_gift_card"));
            lVar.disneyRewardsCardIcon.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_rewards_card"));
            lVar.dvicRadioButton.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_radio_content_group"));
            lVar.creditRadioButton.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cc_radio_content_group"));
            lVar.disVisaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_disney_visa_card"));
            lVar.visaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_visa_card"));
            lVar.masCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_master_card"));
            lVar.discoverCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_discover_card"));
            lVar.amxCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_amex_card"));
            lVar.dinersCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_diners_club_card"));
            lVar.jpCtyBnkCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_jcb_card"));
            lVar.chnaUnPyCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_china_union_pay"));
            lVar.creditDvicMatchWarning.setText(Html.fromHtml(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_wallet_match_warning_text"), 0));
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_header"));
        }
    }

    private final void canUseNavLink() {
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSession().getValue() != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            List list = (List) paymentViewModel2.getDisplayStoredValue().getValue();
            if (list == null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getCardCountLimits().getGift() > 0) {
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.GIFT_CARD);
                    return;
                }
                if (cardValidator.getCardCountLimits().getRewards() > 0) {
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
                    }
                    onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.REWARDS_CARD);
                    return;
                }
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener4 = null;
                }
                onPaymentCheckoutNavigationListener4.canUseNavLink(false, null);
                return;
            }
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfGifCards(paymentViewModel3, list, paymentViewModel4.getCardCountLimit())) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener5;
                }
                onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.GIFT_CARD);
                return;
            }
            PaymentViewModel paymentViewModel5 = this.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            PaymentViewModel paymentViewModel6 = this.viewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel6 = null;
            }
            if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfRewardsCards(paymentViewModel5, list, paymentViewModel6.getCardCountLimit())) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener6;
                }
                onPaymentCheckoutNavigationListener.canUseNavLink(true, CardTypeEnum.REWARDS_CARD);
                return;
            }
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener7 = null;
            }
            onPaymentCheckoutNavigationListener7.canUseNavLink(false, null);
        }
    }

    private final void clearStoredValueAmountMods() {
        LinearLayout linearLayout;
        rm.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null) {
                StoredValueSummaryView.clearAmountModsIfNeeded$dpay_ui_release$default(storedValueSummaryView, null, 1, null);
            }
        }
    }

    private final void enableCheckoutPageOnError(boolean shouldEnable) {
        toggleCreditCardSection(shouldEnable);
        toggleStoredValueSection(shouldEnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final rm.l get_binding() {
        return this._binding;
    }

    private final void internalUpdatePrice(double price) {
        this.wasPriceUpdated = true;
        CardValidator.INSTANCE.setOrderTotal(DoubleExtensionsKt.round(price, 2));
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updatePrice(price);
        validateStoredValueCards();
    }

    private final void launchWalletConsent() {
        Button button;
        FrameLayout frameLayout;
        TextView textView;
        String strPaymentCopy;
        this.shouldLoadDvic = false;
        rm.l lVar = get_binding();
        if (lVar != null && (textView = lVar.walletReloadConfirmLabel) != null) {
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData, PaymentsConstants.WALLET_RELOAD_CONFIRMATION)) == null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_card_label");
            }
            textView.setText(strPaymentCopy);
        }
        rm.l lVar2 = get_binding();
        if (lVar2 != null && (frameLayout = lVar2.walletConsentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        rm.l lVar3 = get_binding();
        if (lVar3 != null && (button = lVar3.addCreditCardToWalletButton) != null) {
            button.setVisibility(8);
        }
        this.walletConsentFragment = WalletConsentFragment.INSTANCE.newInstance(this.displayStyle, this.analyticsService);
        int iX0 = getChildFragmentManager().x0();
        for (int i = 0; i < iX0; i++) {
            getChildFragmentManager().h1();
        }
        WalletConsentFragment walletConsentFragment = this.walletConsentFragment;
        if (walletConsentFragment != null) {
            androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
            n0VarR.w(com.disney.wdpro.f.walletConsentContainer, walletConsentFragment, WalletConsentFragment.class.getSimpleName());
            n0VarR.k();
        }
    }

    private final void loadClientConfig(Session session) {
        Button button;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ImageView imageView;
        ImageView imageView2;
        Loader loader;
        TextView textView;
        TextView textView2;
        String walletLogo;
        rm.l lVar;
        ImageView imageView3;
        Guest user;
        LinkedHashMap<String, Integer> walletCardCount;
        Integer num;
        this.session = session;
        PaymentViewModel paymentViewModel = this.viewModel;
        Map<String, String> map = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        if (session != null && (user = session.getUser()) != null && (walletCardCount = user.getWalletCardCount()) != null && (num = walletCardCount.get(PaymentsConstants.CC)) != null) {
            int iIntValue = num.intValue();
            Map<String, String> map2 = this.analyticsContextMap;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsWalletLoadSuccess(map2, iIntValue, onPaymentCheckoutNavigationListener);
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        if (contentCopyData != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (lVar = get_binding()) != null && (imageView3 = lVar.walletLogo) != null) {
            ImageDownloaderUtilKt.getIcon(imageView3, walletLogo);
        }
        rm.l lVar2 = get_binding();
        if (lVar2 != null && (textView2 = lVar2.walletErrorMessage) != null) {
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            textView2.setText(contentCopyData2 != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData2, PaymentsConstants.WALLET_INLINE_ERROR) : null);
        }
        if (cardCountLimit.getGift() >= 1 || cardCountLimit.getRewards() >= 1) {
            try {
                this.images = cardValidator.getCardImages("m");
                rm.l lVar3 = get_binding();
                if (lVar3 != null && (imageView2 = lVar3.disneyGiftCardIcon) != null) {
                    ImageDownloaderUtil imageDownloaderUtil = new ImageDownloaderUtil(imageView2);
                    String[] strArr = new String[1];
                    Map<String, String> map3 = this.images;
                    if (map3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map3 = null;
                    }
                    strArr[0] = map3.get(PaymentsConstants.GC);
                    AsyncTaskInstrumentation.execute(imageDownloaderUtil, strArr);
                }
                rm.l lVar4 = get_binding();
                if (lVar4 != null && (imageView = lVar4.disneyRewardsCardIcon) != null) {
                    ImageDownloaderUtil imageDownloaderUtil2 = new ImageDownloaderUtil(imageView);
                    String[] strArr2 = new String[1];
                    Map<String, String> map4 = this.images;
                    if (map4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                    } else {
                        map = map4;
                    }
                    strArr2[0] = map.get("REWARDS_CARD");
                    AsyncTaskInstrumentation.execute(imageDownloaderUtil2, strArr2);
                }
            } catch (NullPointerException e) {
                ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(e);
            }
            rm.l lVar5 = get_binding();
            if (lVar5 != null && (linearLayout2 = lVar5.storedValueLayout) != null) {
                linearLayout2.setVisibility(0);
            }
            rm.l lVar6 = get_binding();
            if (lVar6 != null && (linearLayout = lVar6.storedValueCardContainer) != null) {
                linearLayout.setVisibility(0);
            }
            rm.l lVar7 = get_binding();
            if (lVar7 != null && (button = lVar7.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        }
        rm.l lVar8 = get_binding();
        if (lVar8 != null && (textView = lVar8.creditCardSummaryDescription) != null) {
            textView.setVisibility(0);
        }
        rm.l lVar9 = get_binding();
        if (lVar9 == null || (loader = lVar9.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    private final void loadCreditCardData(List<DisplayCard> cards) throws ParseException {
        Button button;
        final CreditCardSummaryView creditCardSummaryView;
        boolean cvvRequired;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        try {
            rm.l lVar = get_binding();
            if (lVar != null && (linearLayout2 = lVar.creditCardContainer) != null) {
                linearLayout2.removeAllViews();
            }
        } catch (Exception unused) {
        }
        List<DisplayCard> list = cards;
        PaymentViewModel paymentViewModel = null;
        if (list == null || list.isEmpty()) {
            openWallet$dpay_ui_release(false);
        } else {
            DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(cards);
            if (displayCard != null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired()) {
                    Phone profilePhone = displayCard.getDetails().getProfilePhone();
                    String phoneNumber = profilePhone != null ? profilePhone.getPhoneNumber() : null;
                    if (phoneNumber == null || phoneNumber.length() == 0) {
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        PaymentViewModel paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null, paymentViewModel2.getCountryCodes());
                    } else {
                        Context contextRequireContext2 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        creditCardSummaryView = new CreditCardSummaryView(contextRequireContext2, null);
                    }
                } else {
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    creditCardSummaryView = new CreditCardSummaryView(contextRequireContext3, null);
                }
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.s6
                    public final Object invoke(Object obj) {
                        return PaymentCheckoutFragment.loadCreditCardData$lambda$0$0(creditCardSummaryView, (View) obj);
                    }
                };
                creditCardSummaryView.setCvvClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.t6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        function1.invoke(view);
                    }
                });
                creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                if (displayCard.isCardOnFile()) {
                    cvvRequired = cardValidator.getFinancialSettingsHelper().getStoredCvvRequired();
                } else {
                    PaymentViewModel paymentViewModel3 = this.viewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel3 = null;
                    }
                    cvvRequired = paymentViewModel3.getCvvRequired();
                }
                creditCardSummaryView.updateView(displayCard, cvvRequired);
                creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                creditCardSummaryView.disableAddCardButton(paymentViewModel4.getIsOrderCompleted());
                this.stagedCardView = creditCardSummaryView;
                rm.l lVar2 = get_binding();
                if (lVar2 != null && (linearLayout = lVar2.creditCardContainer) != null) {
                    linearLayout.addView(creditCardSummaryView);
                }
            }
            rm.l lVar3 = get_binding();
            if (lVar3 != null && (button = lVar3.addCreditCardToWalletButton) != null) {
                button.setVisibility(8);
            }
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel5;
        }
        paymentViewModel.isReadyToPay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadCreditCardData$lambda$0$0(CreditCardSummaryView creditCardSummaryView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        creditCardSummaryView.focusOnCvvInput();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    private final void loadInstantCardData(DisplayCard card, boolean loadDvic) throws ParseException {
        rm.l lVar;
        ImageView imageView;
        rm.l lVar2;
        FrameLayout frameLayout;
        String dvicExplainLabel;
        rm.l lVar3;
        TextView textView;
        String dvicCongratsLabel;
        rm.l lVar4;
        TextView textView2;
        ImageView imageView2;
        List mutableList;
        DpayHyperionCheckBox dpayHyperionCheckBox;
        final RadioButton radioButton;
        LinearLayout linearLayout;
        final RadioButton radioButton2;
        LinearLayout linearLayout2;
        RadioButton radioButton3;
        TextView textView3;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        this.shouldLoadDvic = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Unit unit = null;
        CreditCardSummaryView creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null);
        creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        creditCardSummaryView.updateViewWithDvic(card);
        creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
        rm.l lVar5 = get_binding();
        if (lVar5 != null && (linearLayout5 = lVar5.dvicCardContainer) != null) {
            linearLayout5.removeAllViews();
        }
        rm.l lVar6 = get_binding();
        if (lVar6 != null && (linearLayout4 = lVar6.dvicCardContainer) != null) {
            linearLayout4.addView(creditCardSummaryView);
        }
        rm.l lVar7 = get_binding();
        boolean z = false;
        if (lVar7 != null && (linearLayout3 = lVar7.dvicGraySpace) != null) {
            linearLayout3.setVisibility(0);
        }
        rm.l lVar8 = get_binding();
        int i = 8;
        if (lVar8 != null && (textView3 = lVar8.creditCardSummaryDescription) != null) {
            textView3.setVisibility(8);
        }
        rm.l lVar9 = get_binding();
        if (lVar9 != null && (radioButton3 = lVar9.dvicRadioButton) != null) {
            radioButton3.setText(PaymentCopyTextKt.paymentCopyAsHtml((Fragment) this, "payment_save_dvic_header", new Object[0]));
            radioButton3.setVisibility(0);
        }
        rm.l lVar10 = get_binding();
        if (lVar10 != null && (linearLayout2 = lVar10.dvicCardOuterLayout) != null) {
            linearLayout2.setVisibility(0);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.k6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.loadInstantCardData$lambda$1$0(this.a, view);
                }
            });
        }
        rm.l lVar11 = get_binding();
        if (lVar11 != null && (radioButton2 = lVar11.creditRadioButton) != null) {
            radioButton2.setVisibility(0);
            radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.l6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.loadInstantCardData$lambda$2$0(radioButton2, this, view);
                }
            });
        }
        rm.l lVar12 = get_binding();
        if (lVar12 != null && (linearLayout = lVar12.creditCardOuterLayout) != null) {
            linearLayout.setVisibility(0);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.m6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.loadInstantCardData$lambda$3$0(this.a, view);
                }
            });
        }
        rm.l lVar13 = get_binding();
        if (lVar13 != null && (radioButton = lVar13.dvicRadioButton) != null) {
            radioButton.setVisibility(0);
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.n6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.loadInstantCardData$lambda$4$0(radioButton, this, view);
                }
            });
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            rm.l lVar14 = get_binding();
            if (lVar14 != null && (dpayHyperionCheckBox = lVar14.dvicSaveToProfile) != null) {
                dpayHyperionCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.o6
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        PaymentCheckoutFragment.loadInstantCardData$lambda$5(this.a, compoundButton, z2);
                    }
                });
            }
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            List list = (List) paymentViewModel.getWalletCards().getValue();
            if (list != null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String cardToken = card.getDetails().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
                boolean zIsCardInList = CardHelperKt.isCardInList(mutableList, cardToken);
                rm.l lVar15 = get_binding();
                if (lVar15 != null) {
                    LinearLayout linearLayout6 = lVar15.saveToProfileLayout;
                    if (!zIsCardInList) {
                        PaymentViewModel paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        if (CardHelperKt.cannotAddCCToWallet(paymentViewModel2)) {
                            TextView textView4 = lVar15.walletLimitPrompt;
                            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                            textView4.setText(contentCopyData != null ? ContentCopyHelperKt.getWalletLimitLabel(contentCopyData) : null);
                            textView4.setVisibility(0);
                            lVar15.dvicSaveCardToProfileHint.setVisibility(8);
                            lVar15.dvicSaveCardToProfileDisclaimer.setVisibility(8);
                        } else {
                            lVar15.walletLimitPrompt.setVisibility(8);
                            lVar15.dvicSaveCardToProfileHint.setVisibility(0);
                            lVar15.dvicSaveCardToProfileDisclaimer.setVisibility(0);
                            populateCmsContentSaveToProfile();
                        }
                        i = 0;
                    }
                    linearLayout6.setVisibility(i);
                }
            }
        }
        String cardArtName = card.getCardArtName();
        if (cardArtName == null) {
            lVar = get_binding();
            if (lVar != null && (imageView = lVar.dvicIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView, cardValidator.getCardImages("m").get(PaymentsConstants.DVIS));
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            rm.l lVar16 = get_binding();
            if (lVar16 != null && (imageView2 = lVar16.dvicIconView) != null) {
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = cardValidator.getCardImages("m").get(PaymentsConstants.DVIS);
                }
                ImageDownloaderUtilKt.getIcon(imageView2, creditCardImageUrlForDvicCard);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                lVar = get_binding();
                if (lVar != null) {
                    ImageDownloaderUtilKt.getIcon(imageView, cardValidator.getCardImages("m").get(PaymentsConstants.DVIS));
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 != null && (dvicCongratsLabel = ContentCopyHelperKt.getDvicCongratsLabel(contentCopyData2)) != null && (lVar4 = get_binding()) != null && (textView2 = lVar4.dvicUsageHeader) != null && dvicCongratsLabel.length() > 0) {
            textView2.setVisibility(0);
            textView2.setText(dvicCongratsLabel);
        }
        ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
        if (contentCopyData3 != null && (dvicExplainLabel = ContentCopyHelperKt.getDvicExplainLabel(contentCopyData3)) != null && dvicExplainLabel.length() > 0 && (lVar3 = get_binding()) != null && (textView = lVar3.dvicExplanationLabel) != null) {
            textView.setVisibility(0);
            textView.setText(dvicExplainLabel);
        }
        if ((cardValidator.getWalletLookupError() || cardValidator.getWalletMergeFlowCompleted() || loadDvic) && ((lVar2 = get_binding()) == null || (frameLayout = lVar2.walletConsentContainer) == null || frameLayout.getVisibility() != 0 || cardValidator.isClean())) {
            z = true;
        }
        this.dvicRadioSelected = z;
        toggleDvicSelection(true);
    }

    static /* synthetic */ void loadInstantCardData$default(PaymentCheckoutFragment paymentCheckoutFragment, DisplayCard displayCard, boolean z, int i, Object obj) throws ParseException {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentCheckoutFragment.loadInstantCardData(displayCard, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInstantCardData$lambda$1$0(PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        RadioButton radioButton;
        rm.l lVar = paymentCheckoutFragment.get_binding();
        if (lVar == null || (radioButton = lVar.dvicRadioButton) == null || !radioButton.isSelected()) {
            CardValidator.INSTANCE.markNoLongerClean();
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.DvicSelected, MapsKt.emptyMap());
            paymentCheckoutFragment.dvicRadioSelected = true;
            PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.setShowWallet$dpay_ui_release(false);
            paymentCheckoutFragment.toggleDvicSelection(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInstantCardData$lambda$2$0(RadioButton radioButton, PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        if (radioButton.isSelected()) {
            return;
        }
        CardValidator.INSTANCE.markNoLongerClean();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CreditCardSelected, MapsKt.emptyMap());
        paymentCheckoutFragment.dvicRadioSelected = false;
        paymentCheckoutFragment.toggleDvicSelection(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInstantCardData$lambda$3$0(PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        RadioButton radioButton;
        rm.l lVar = paymentCheckoutFragment.get_binding();
        if (lVar == null || (radioButton = lVar.creditRadioButton) == null || !radioButton.isSelected()) {
            CardValidator.INSTANCE.markNoLongerClean();
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.CreditCardSelected, MapsKt.emptyMap());
            paymentCheckoutFragment.dvicRadioSelected = false;
            paymentCheckoutFragment.toggleDvicSelection(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInstantCardData$lambda$4$0(RadioButton radioButton, PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        if (radioButton.isSelected()) {
            return;
        }
        CardValidator.INSTANCE.markNoLongerClean();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.DvicSelected, MapsKt.emptyMap());
        paymentCheckoutFragment.dvicRadioSelected = true;
        paymentCheckoutFragment.toggleDvicSelection(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInstantCardData$lambda$5(PaymentCheckoutFragment paymentCheckoutFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "v");
        paymentCheckoutFragment.saveDvicToProfile(compoundButton.isEnabled() && z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void loadStoredValueData(List<DisplayCard> cards, boolean shouldRerunPrice) throws NoWhenBranchMatchedException, IOException {
        Button button;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        try {
            rm.l lVar = get_binding();
            if (lVar != null && (linearLayout4 = lVar.storedValueCardContainer) != null) {
                linearLayout4.removeAllViews();
            }
        } catch (Exception unused) {
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        List<DisplayCard> list = cards;
        if (list == null || list.isEmpty()) {
            rm.l lVar2 = get_binding();
            if (lVar2 != null && (button = lVar2.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        } else {
            for (final DisplayCard displayCard : CollectionsKt.sortedWith(cards, new DisplayCardComparator(false))) {
                IssuerNameEnum issuer = displayCard.getIssuer();
                IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
                if (issuer == issuerNameEnum) {
                    boolean storedGcEanRequired = CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredGcEanRequired();
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    final StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
                    storedValueSummaryView.setAppliedAmountListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.u6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$0(storedValueSummaryView);
                        }
                    });
                    storedValueSummaryView.setAppliedAmountListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.v6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$1(storedValueSummaryView);
                        }
                    });
                    storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    storedValueSummaryView.setSummaryViewListener(this.storedValueSummaryViewListener);
                    Map<String, String> map = this.images;
                    if (map == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map = null;
                    }
                    String str = map.get(PaymentsConstants.GC);
                    if (str != null) {
                        StoredValueSummaryView.updateView$default(storedValueSummaryView, displayCard, str, storedGcEanRequired, false, 8, null);
                    }
                    storedValueSummaryView.showGiftTokenLabel();
                    if (displayCard.isDeclined()) {
                        storedValueSummaryView.showDeclineState(issuerNameEnum);
                    }
                    storedValueSummaryView.handleDeleteButton(!displayCard.getValidated(), new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.w6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$3(displayCard, this);
                        }
                    });
                    rm.l lVar3 = get_binding();
                    if (lVar3 != null && (linearLayout2 = lVar3.storedValueCardContainer) != null) {
                        linearLayout2.addView(storedValueSummaryView);
                    }
                    if (storedValueSummaryView.getShouldFocusOnCVV()) {
                        DisneyEditText disneyEditText = storedValueSummaryView.getBinding().cvvInputTxt;
                        if (disneyEditText != null && disneyEditText.isAttachedToWindow()) {
                            disneyEditText.requestFocus();
                        }
                        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PaymentCheckoutFragment$loadStoredValueData$1$6(this, storedValueSummaryView, null), 3, (Object) null);
                    }
                } else {
                    boolean storedSvCodeRequired = CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredSvCodeRequired();
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    final StoredValueSummaryView storedValueSummaryView2 = new StoredValueSummaryView(contextRequireContext2, null);
                    storedValueSummaryView2.setAppliedAmountListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.x6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$5(storedValueSummaryView2);
                        }
                    });
                    storedValueSummaryView2.setAppliedAmountListener(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.y6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$6(storedValueSummaryView2);
                        }
                    });
                    storedValueSummaryView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    storedValueSummaryView2.setSummaryViewListener(this.storedValueSummaryViewListener);
                    Map<String, String> map2 = this.images;
                    if (map2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map2 = null;
                    }
                    String str2 = map2.get("REWARDS_CARD");
                    if (str2 != null) {
                        StoredValueSummaryView.updateView$default(storedValueSummaryView2, displayCard, str2, storedSvCodeRequired, false, 8, null);
                    }
                    storedValueSummaryView2.showRewardTokenLabel();
                    if (displayCard.isDeclined()) {
                        storedValueSummaryView2.showDeclineState(IssuerNameEnum.SV);
                    }
                    storedValueSummaryView2.handleDeleteButton(!displayCard.getValidated(), new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.z6
                        public final Object invoke() {
                            return PaymentCheckoutFragment.loadStoredValueData$lambda$0$8(displayCard, this);
                        }
                    });
                    rm.l lVar4 = get_binding();
                    if (lVar4 != null && (linearLayout3 = lVar4.storedValueCardContainer) != null) {
                        linearLayout3.addView(storedValueSummaryView2);
                    }
                }
            }
            rm.l lVar5 = get_binding();
            if (lVar5 != null && (linearLayout = lVar5.svCardImageLayout) != null) {
                linearLayout.setVisibility(8);
            }
            toggleAddingMoreSV(cardCountLimit, cards);
        }
        if (shouldRerunPrice) {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            paymentViewModel2.isReadyToPay();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void loadStoredValueData$default(PaymentCheckoutFragment paymentCheckoutFragment, List list, boolean z, int i, Object obj) throws NoWhenBranchMatchedException, IOException {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentCheckoutFragment.loadStoredValueData(list, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$0(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.focusOnAmountInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$1(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.focusOnAmountInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$3(DisplayCard displayCard, PaymentCheckoutFragment paymentCheckoutFragment) {
        CardValidator.INSTANCE.markNoLongerClean();
        displayCard.setWasRemoved(true);
        paymentCheckoutFragment.removeWalletCardByToken(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$5(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.focusOnAmountInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$6(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.focusOnAmountInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStoredValueData$lambda$0$8(DisplayCard displayCard, PaymentCheckoutFragment paymentCheckoutFragment) {
        CardValidator.INSTANCE.markNoLongerClean();
        displayCard.setWasRemoved(true);
        String cardToken = displayCard.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
        paymentCheckoutFragment.resetRewardsCardEntry(cardToken);
        return Unit.INSTANCE;
    }

    private final void loadWalletCardData(List<DisplayCard> cards) {
        int i;
        LinearLayout linearLayout;
        TextView textView;
        String strPaymentCopy;
        LinearLayout linearLayout2;
        rm.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.walletCardDisplayContainer) != null) {
            linearLayout2.removeAllViews();
        }
        rm.l lVar2 = get_binding();
        if (lVar2 != null && (textView = lVar2.selectWalletCardLabel) != null) {
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getGlobalByKey(contentCopyData, "selectFromWallet")) == null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_wallet_card_label");
            }
            textView.setText(strPaymentCopy);
        }
        List<DisplayCard> list = cards;
        if (list == null || list.isEmpty()) {
            return;
        }
        List listSortedWith = CollectionsKt.sortedWith(cards, new Comparator() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadWalletCardData$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                IssuerNameEnum issuer = ((DisplayCard) t).getIssuer();
                IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
                return ComparisonsKt.compareValues(Boolean.valueOf(issuer != issuerNameEnum), Boolean.valueOf(((DisplayCard) t2).getIssuer() != issuerNameEnum));
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator it = listSortedWith.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DisplayCard displayCard = (DisplayCard) next;
            if (displayCard.getIssuer() != IssuerNameEnum.SV && displayCard.getIssuer() != IssuerNameEnum.GC) {
                arrayList.add(next);
            } else if (!displayCard.getWasRemoved()) {
                updateView(displayCard, true);
            }
        }
        for (DisplayCard displayCard2 : CollectionsKt.sortedWith(arrayList, new DisplayCardComparator(false, i, null))) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            WalletCardSummaryView walletCardSummaryView = new WalletCardSummaryView(contextRequireContext, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = 20;
            walletCardSummaryView.setLayoutParams(layoutParams);
            walletCardSummaryView.updateView(displayCard2);
            walletCardSummaryView.setSummaryViewListener(this.walletSummaryViewListener);
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            walletCardSummaryView.handleWalletCardButton(paymentViewModel.getIsOrderCompleted());
            rm.l lVar3 = get_binding();
            if (lVar3 != null && (linearLayout = lVar3.walletCardDisplayContainer) != null) {
                linearLayout.addView(walletCardSummaryView);
            }
        }
        if (CardValidator.INSTANCE.getWalletPartialError()) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            List list2 = (List) paymentViewModel2.getDisplayCreditCards().getValue();
            if (list2 == null || !list2.isEmpty()) {
                return;
            }
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            List list3 = (List) paymentViewModel3.getDisplayStoredValueCards$dpay_ui_release().getValue();
            if (list3 == null || !list3.isEmpty()) {
                return;
            }
            openWallet$dpay_ui_release$default(this, false, 1, null);
        }
    }

    private final void lockStoredValueDeclines(ProcessedCards processedCards) {
        DisplayCard card;
        Map<String, BaseCardDetails> declined;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        DisplayCard card2;
        Map<String, BaseCardDetails> failed;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        double orderAmount = paymentViewModel.getOrderAmount();
        rm.l lVar = get_binding();
        int childCount = (lVar == null || (linearLayout4 = lVar.storedValueCardContainer) == null) ? 0 : linearLayout4.getChildCount();
        for (int i = 0; i < childCount; i++) {
            rm.l lVar2 = get_binding();
            View childAt = (lVar2 == null || (linearLayout3 = lVar2.storedValueCardContainer) == null) ? null : linearLayout3.getChildAt(i);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (processedCards != null) {
                if (storedValueSummaryView != null && (card2 = storedValueSummaryView.getCard()) != null) {
                    Map<String, BaseCardDetails> approved = processedCards.getApproved();
                    if (approved == null || !approved.containsKey(card2.getDetails().getCardToken())) {
                        Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                        if ((declined2 != null && declined2.containsKey(card2.getDetails().getCardToken())) || ((failed = processedCards.getFailed()) != null && failed.containsKey(card2.getDetails().getCardToken()))) {
                            card2.setDeclined(true);
                            storedValueSummaryView.showDeclineState(card2.getIssuer());
                        }
                    } else {
                        orderAmount = DoubleExtensionsKt.round(orderAmount - card2.getAppliedAmount(), 2);
                        storedValueSummaryView.lockCard();
                        card2.setDeclined(false);
                        PaymentViewModel paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        PaymentViewModel.invalidateStoredValueCard$default(paymentViewModel2, card2, false, 2, null);
                        PaymentViewModel paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        paymentViewModel3.addToApprovedList(card2);
                        this.canModifyPrice = false;
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        onPaymentCheckoutNavigationListener.onCanModifyAmount(this.canModifyPrice);
                        this.wasCreditDeclined = false;
                    }
                }
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                PaymentViewModel.Companion cardCountLimit = paymentViewModel4.getCardCountLimit();
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel5 = null;
                }
                toggleAddingMoreSV(cardCountLimit, (List) paymentViewModel5.getDisplayStoredValue().getValue());
            }
        }
        rm.l lVar3 = get_binding();
        int childCount2 = (lVar3 == null || (linearLayout2 = lVar3.creditCardContainer) == null) ? 0 : linearLayout2.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            if (processedCards != null) {
                rm.l lVar4 = get_binding();
                View childAt2 = (lVar4 == null || (linearLayout = lVar4.creditCardContainer) == null) ? null : linearLayout.getChildAt(i2);
                CreditCardSummaryView creditCardSummaryView = childAt2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) childAt2 : null;
                if (creditCardSummaryView != null && (card = creditCardSummaryView.getCard()) != null && (declined = processedCards.getDeclined()) != null && declined.containsKey(card.getDetails().getCardToken())) {
                    card.setDeclined(true);
                    this.wasCreditDeclined = true;
                }
            }
        }
        internalUpdatePrice(orderAmount);
    }

    private final void maxLimitAnalytics() {
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSession().getValue() != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            if (((List) paymentViewModel2.getDisplayStoredValue().getValue()) != null) {
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel3 = null;
                }
                if (!PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel3)) {
                    Map<String, String> map = this.analyticsContextMap;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener2 = null;
                    }
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsStoredValueLimit(map, onPaymentCheckoutNavigationListener2, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE);
                }
                PaymentViewModel paymentViewModel4 = this.viewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel4 = null;
                }
                if (PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel4)) {
                    return;
                }
                Map<String, String> map2 = this.analyticsContextMap;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsStoredValueLimit(map2, onPaymentCheckoutNavigationListener, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE);
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCheckoutFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.newInstance(str, str2, str3, str4, paymentDisplayType, str5, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(PaymentCheckoutFragment paymentCheckoutFragment, boolean z) {
        if (z) {
            return;
        }
        paymentCheckoutFragment.removeFocusFromPayments();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10(PaymentCheckoutFragment paymentCheckoutFragment, DisplayCard displayCard) throws ParseException {
        if (displayCard != null) {
            PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.getSessionLoaded() && CardValidator.INSTANCE.getFinancialSettingsHelper().getDvicEnabled()) {
                loadInstantCardData$default(paymentCheckoutFragment, displayCard, false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11(PaymentCheckoutFragment paymentCheckoutFragment, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            rm.l lVar = paymentCheckoutFragment.get_binding();
            if (lVar != null && (loader = lVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = paymentCheckoutFragment.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = paymentCheckoutFragment.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) paymentCheckoutFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0083 A[SYNTHETIC] */
    public static final Unit onCreateView$lambda$12(PaymentCheckoutFragment paymentCheckoutFragment, Boolean bool) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
        ArrayList arrayList;
        PaymentViewModel paymentViewModel;
        Session session;
        SessionTypeEnum type;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = null;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            List<BasicCardDetails> listBasicCardDetails = paymentViewModel2.basicCardDetails();
            if (!Intrinsics.areEqual(bool, Boolean.valueOf(paymentCheckoutFragment.prevReadyState)) || !Intrinsics.areEqual(listBasicCardDetails, paymentCheckoutFragment.previousCards) || paymentCheckoutFragment.wasPriceUpdated) {
                paymentCheckoutFragment.wasPriceUpdated = false;
                PaymentViewModel paymentViewModel3 = paymentCheckoutFragment.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel3 = null;
                }
                if (paymentViewModel3.getShowWallet()) {
                    PaymentViewModel paymentViewModel4 = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel4 = null;
                    }
                    if (!paymentViewModel4.getPayWithCcCards().isEmpty()) {
                        onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener3 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener3.onReadyToProcess(false, CollectionsKt.emptyList());
                    } else if (paymentCheckoutFragment.anyStoredValueRequiresCvv()) {
                        onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener3 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener3.onReadyToProcess(false, CollectionsKt.emptyList());
                    } else {
                        onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        boolean zBooleanValue2 = bool.booleanValue();
                        arrayList = new ArrayList();
                        for (Object obj : listBasicCardDetails) {
                            if (DoubleExtensionsKt.isMoreThanZero(Double.valueOf(((BasicCardDetails) obj).getAppliedAmount()))) {
                                paymentViewModel = paymentCheckoutFragment.viewModel;
                                if (paymentViewModel == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel = null;
                                }
                                session = (Session) paymentViewModel.getSession().getValue();
                                if (session != null) {
                                    type = session.getType();
                                } else {
                                    type = null;
                                }
                                if (type == SessionTypeEnum.VALIDATE_CARD) {
                                }
                            }
                            arrayList.add(obj);
                        }
                        onPaymentCheckoutNavigationListener.onReadyToProcess(zBooleanValue2, arrayList);
                    }
                } else if (paymentCheckoutFragment.anyStoredValueRequiresCvv()) {
                    onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener3 = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener3.onReadyToProcess(false, CollectionsKt.emptyList());
                } else {
                    onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    boolean zBooleanValue3 = bool.booleanValue();
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        if (DoubleExtensionsKt.isMoreThanZero(Double.valueOf(((BasicCardDetails) obj).getAppliedAmount()))) {
                            paymentViewModel = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel = null;
                            }
                            session = (Session) paymentViewModel.getSession().getValue();
                            if (session != null) {
                                type = session.getType();
                            } else {
                                type = null;
                            }
                            if (type == SessionTypeEnum.VALIDATE_CARD) {
                            }
                        }
                        arrayList.add(obj);
                    }
                    onPaymentCheckoutNavigationListener.onReadyToProcess(zBooleanValue3, arrayList);
                }
            }
            paymentCheckoutFragment.prevReadyState = bool.booleanValue();
            paymentCheckoutFragment.previousCards = listBasicCardDetails;
            if (zBooleanValue) {
                paymentCheckoutFragment.hideKeyboard();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$13(PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.AddCardManually);
        CardValidator.INSTANCE.markNoLongerClean();
        paymentCheckoutFragment.dvicRadioSelected = false;
        PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.setShowWallet$dpay_ui_release(false);
        paymentCheckoutFragment.toggleDvicSelection(true);
        paymentCheckoutFragment.openAddCreditCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$14(PaymentCheckoutFragment paymentCheckoutFragment, View view) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.AddDisneyCard);
        CardValidator.INSTANCE.markNoLongerClean();
        paymentCheckoutFragment.openWallet$dpay_ui_release(false);
        PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        if (!PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel2)) {
            paymentCheckoutFragment.openPreSelectedStoredValueCard$dpay_ui_release(CardTypeEnum.REWARDS_CARD, true);
            return;
        }
        PaymentViewModel paymentViewModel3 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel3;
        }
        if (PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
            paymentCheckoutFragment.openAddStoredValueCard();
        } else {
            paymentCheckoutFragment.openPreSelectedStoredValueCard$dpay_ui_release(CardTypeEnum.GIFT_CARD, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$16(PaymentCheckoutFragment paymentCheckoutFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        view.clearFocus();
        paymentCheckoutFragment.clearStoredValueAmountMods();
        androidx.fragment.app.r activity = paymentCheckoutFragment.getActivity();
        if (activity == null || !(view instanceof EditText)) {
            return true;
        }
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((EditText) view).getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0104  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0150  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:87:0x015c  */
    public static final Unit onCreateView$lambda$3(PaymentCheckoutFragment paymentCheckoutFragment, ProcessedCards processedCards) {
        Map<String, BaseCardDetails> failed;
        Error suggestedErrorMessage;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
        String message;
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        String paymentErrorCode;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2;
        PaymentViewModel paymentViewModel3;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3;
        Map<String, BaseCardDetails> failed2;
        Error suggestedErrorMessage2;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4;
        String message2;
        PaymentViewModel paymentViewModel4;
        PaymentViewModel paymentViewModel5;
        String paymentErrorCode2;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5;
        PaymentViewModel paymentViewModel6;
        Map<String, BaseCardDetails> declined;
        if (processedCards != null) {
            Object obj = processedCards.getErrors().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
            paymentCheckoutFragment.enableCheckoutPageOnError(true);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = null;
            if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                CreditCardSummaryView creditCardSummaryView = paymentCheckoutFragment.stagedCardView;
                if (creditCardSummaryView != null) {
                    CreditCardSummaryView.disableAddCardButton$default(creditCardSummaryView, false, 1, null);
                }
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener7 = null;
                }
                onPaymentCheckoutNavigationListener7.onCardsProcessed(true, processedCards, null, !zAreEqual);
                Map<String, String> map = paymentCheckoutFragment.analyticsContextMap;
                PaymentViewModel paymentViewModel7 = paymentCheckoutFragment.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                int size = paymentViewModel7.getPayWithCards().size();
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener8 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener8;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase(map, size, onPaymentCheckoutNavigationListener6);
            } else {
                Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                String str = PaymentsAnalyticsEventKt.E500;
                if (declined2 != null) {
                    Map<String, BaseCardDetails> declined3 = processedCards.getDeclined();
                    Intrinsics.checkNotNullExpressionValue(declined3, "getDeclined(...)");
                    if (declined3.isEmpty()) {
                        if (processedCards.getFailed() != null) {
                            failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                            if (!failed2.isEmpty()) {
                                paymentCheckoutFragment.lockStoredValueDeclines(processedCards);
                                suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                                if (suggestedErrorMessage2 == null) {
                                    DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                                    Context context = paymentCheckoutFragment.getContext();
                                    paymentViewModel6 = paymentCheckoutFragment.viewModel;
                                    if (paymentViewModel6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        paymentViewModel6 = null;
                                    }
                                    suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel6.getPayWithCards(), null);
                                }
                                Map<String, String> map2 = paymentCheckoutFragment.analyticsContextMap;
                                onPaymentCheckoutNavigationListener4 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                                if (onPaymentCheckoutNavigationListener4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                    onPaymentCheckoutNavigationListener4 = null;
                                }
                                if (suggestedErrorMessage2 != null) {
                                    message2 = suggestedErrorMessage2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                paymentViewModel4 = paymentCheckoutFragment.viewModel;
                                if (paymentViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel4 = null;
                                }
                                int size2 = paymentViewModel4.getPayWithCards().size();
                                paymentViewModel5 = paymentCheckoutFragment.viewModel;
                                if (paymentViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel5 = null;
                                }
                                paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                                if (paymentErrorCode2 != null) {
                                    str = paymentErrorCode2;
                                }
                                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map2, onPaymentCheckoutNavigationListener4, message2, size2, str);
                                onPaymentCheckoutNavigationListener5 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                                if (onPaymentCheckoutNavigationListener5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                } else {
                                    onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                                }
                                onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && processedCards.getErrors() != null) {
                            paymentCheckoutFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentCheckoutFragment.getContext();
                            paymentViewModel3 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel3 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel3.getPayWithCards(), null);
                        }
                        Map<String, String> map3 = paymentCheckoutFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel = null;
                        }
                        int size3 = paymentViewModel.getPayWithCards().size();
                        paymentViewModel2 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                        if (paymentErrorCode != null) {
                            str = paymentErrorCode;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map3, onPaymentCheckoutNavigationListener, message, size3, str);
                        onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                    } else {
                        paymentCheckoutFragment.lockStoredValueDeclines(processedCards);
                        suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage2 == null) {
                            DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                            Context context3 = paymentCheckoutFragment.getContext();
                            paymentViewModel6 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel6 = null;
                            }
                            suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel6.getPayWithCards(), null);
                        }
                        Map<String, String> map4 = paymentCheckoutFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener4 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener4 = null;
                        }
                        if (suggestedErrorMessage2 != null) {
                            message2 = suggestedErrorMessage2.getMessage();
                        } else {
                            message2 = null;
                        }
                        paymentViewModel4 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        int size4 = paymentViewModel4.getPayWithCards().size();
                        paymentViewModel5 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel5 = null;
                        }
                        paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                        if (paymentErrorCode2 != null) {
                            str = paymentErrorCode2;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map4, onPaymentCheckoutNavigationListener4, message2, size4, str);
                        onPaymentCheckoutNavigationListener5 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                        }
                        onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                    }
                } else {
                    if (processedCards.getFailed() != null) {
                        failed2 = processedCards.getFailed();
                        Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                        if (!failed2.isEmpty()) {
                            paymentCheckoutFragment.lockStoredValueDeclines(processedCards);
                            suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                            if (suggestedErrorMessage2 == null) {
                                DpayDeclineError dpayDeclineError4 = new DpayDeclineError(null, null, 3, null);
                                Context context4 = paymentCheckoutFragment.getContext();
                                paymentViewModel6 = paymentCheckoutFragment.viewModel;
                                if (paymentViewModel6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel6 = null;
                                }
                                suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError4, context4, processedCards, paymentViewModel6.getPayWithCards(), null);
                            }
                            Map<String, String> map5 = paymentCheckoutFragment.analyticsContextMap;
                            onPaymentCheckoutNavigationListener4 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener4 = null;
                            }
                            if (suggestedErrorMessage2 != null) {
                                message2 = suggestedErrorMessage2.getMessage();
                            } else {
                                message2 = null;
                            }
                            paymentViewModel4 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            int size5 = paymentViewModel4.getPayWithCards().size();
                            paymentViewModel5 = paymentCheckoutFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                            if (paymentErrorCode2 != null) {
                                str = paymentErrorCode2;
                            }
                            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map5, onPaymentCheckoutNavigationListener4, message2, size5, str);
                            onPaymentCheckoutNavigationListener5 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            } else {
                                onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener5;
                            }
                            onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        paymentCheckoutFragment.canModifyPrice = false;
                        onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener3 = null;
                        }
                        onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                    }
                    suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage == null) {
                        DpayDeclineError dpayDeclineError5 = new DpayDeclineError(null, null, 3, null);
                        Context context5 = paymentCheckoutFragment.getContext();
                        paymentViewModel3 = paymentCheckoutFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError5, context5, processedCards, paymentViewModel3.getPayWithCards(), null);
                    }
                    Map<String, String> map6 = paymentCheckoutFragment.analyticsContextMap;
                    onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    if (suggestedErrorMessage != null) {
                        message = suggestedErrorMessage.getMessage();
                    } else {
                        message = null;
                    }
                    paymentViewModel = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    int size6 = paymentViewModel.getPayWithCards().size();
                    paymentViewModel2 = paymentCheckoutFragment.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentCheckoutFragment.wasCreditDeclined);
                    if (paymentErrorCode != null) {
                        str = paymentErrorCode;
                    }
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map6, onPaymentCheckoutNavigationListener, message, size6, str);
                    onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener6 = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(PaymentCheckoutFragment paymentCheckoutFragment, Throwable th) {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (!paymentViewModel.getSessionLoaded() || th == null) {
            return;
        }
        PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.setRetry(true);
        paymentCheckoutFragment.enableCheckoutPageOnError(false);
        paymentCheckoutFragment.canModifyPrice = false;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onCanModifyAmount(false);
        Map<String, String> map = paymentCheckoutFragment.analyticsContextMap;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener2 = null;
        }
        Error error = new Error();
        Context context = paymentCheckoutFragment.getContext();
        ProcessedCards processedCards = (ProcessedCards) new androidx.lifecycle.r0().getValue();
        PaymentViewModel paymentViewModel3 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        Error declinedCardError = ErrorExentionsKt.getDeclinedCardError(error, context, processedCards, paymentViewModel3.getPayWithCards(), th);
        String message = declinedCardError != null ? declinedCardError.getMessage() : null;
        PaymentViewModel paymentViewModel4 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        int size = paymentViewModel4.getPayWithCards().size();
        PaymentViewModel paymentViewModel5 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentCheckoutNavigationListener2, message, size, paymentViewModel5.getErrorCodeFromBackend());
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener3 = null;
        }
        Error error2 = new Error();
        Context context2 = paymentCheckoutFragment.getContext();
        ProcessedCards processedCards2 = (ProcessedCards) new androidx.lifecycle.r0().getValue();
        PaymentViewModel paymentViewModel6 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        onPaymentCheckoutNavigationListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel6.getPayWithCards(), th), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(PaymentCheckoutFragment paymentCheckoutFragment, Session session) {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (!paymentViewModel.getSessionLoaded()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = paymentCheckoutFragment.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = paymentCheckoutFragment.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) paymentCheckoutFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
            return;
        }
        Intrinsics.checkNotNull(session);
        paymentCheckoutFragment.loadClientConfig(session);
        paymentCheckoutFragment.applyCheckoutPaymentCopy();
        paymentCheckoutFragment.updateCreditCardIcons();
        paymentCheckoutFragment.canModifyPrice = true;
        if (CardValidator.INSTANCE.getShouldShowWalletMerge()) {
            paymentCheckoutFragment.launchWalletConsent();
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener2 = null;
        }
        onPaymentCheckoutNavigationListener2.onSessionLoaded(true, null);
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
        }
        onPaymentCheckoutNavigationListener.onCanModifyAmount(paymentCheckoutFragment.canModifyPrice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$6(PaymentCheckoutFragment paymentCheckoutFragment, Double d) throws NoWhenBranchMatchedException, IOException {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            PaymentViewModel paymentViewModel3 = paymentCheckoutFragment.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            if (paymentViewModel2.getReadyStatus().getValue() != null) {
                paymentCheckoutFragment.wasPriceUpdated = true;
                paymentCheckoutFragment.adjustRemainingBalanceHeader();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7(PaymentCheckoutFragment paymentCheckoutFragment, List list) throws ParseException {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentCheckoutFragment.loadCreditCardData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$8(PaymentCheckoutFragment paymentCheckoutFragment, List list) {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentCheckoutFragment.loadWalletCardData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$9(PaymentCheckoutFragment paymentCheckoutFragment, List list) throws NoWhenBranchMatchedException, IOException {
        PaymentViewModel paymentViewModel = paymentCheckoutFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            loadStoredValueData$default(paymentCheckoutFragment, list, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    private final void openAddCreditCard() {
        if (!this.isNestedFlow) {
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            Session session = (Session) paymentViewModel.getSession().getValue();
            if (session != null) {
                AddCreditCardActivity.Companion companion = AddCreditCardActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                startActivityForResult(companion.createAddCreditCardIntent(contextRequireContext, session), PaymentsConstants.ACTION_ADD_CREDIT_CARD, (Bundle) null);
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        Session session2 = (Session) paymentViewModel2.getSession().getValue();
        if (session2 != null) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            OnPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCheckOut$default(onPaymentCheckoutNavigationListener, session2, null, 2, null);
        }
    }

    private final void openAddStoredValueCard() {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (!this.isNestedFlow) {
            Map<String, String> map = this.analyticsContextMap;
            PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.disneycardadd;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map, paymentsAnalyticsEvent, onPaymentCheckoutNavigationListener2);
            AddStoredValueActivity.Companion companion = AddStoredValueActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map2 = null;
            }
            startActivityForResult(companion.createAddStoredValueIntent(contextRequireContext, map2, this.analyticsService), PaymentsConstants.ACTION_ADD_STORED_VALUE, (Bundle) null);
            return;
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener3 = null;
        }
        Map<String, String> map3 = this.images;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map3 = null;
        }
        onPaymentCheckoutNavigationListener3.onLaunchStoredValueFragment(map3);
        Map<String, String> map4 = this.analyticsContextMap;
        PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.disneycardadd;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener4;
        }
        PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map4, paymentsAnalyticsEvent2, onPaymentCheckoutNavigationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openEditCreditCard(DisplayCard card) {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (!this.isNestedFlow) {
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            if (((Session) paymentViewModel.getSession().getValue()) != null) {
                card.getDetails().setSaveToProfile(card.isCardOnFile() || card.getDetails().isSaveToProfile());
                AddCreditCardActivity.Companion companion = AddCreditCardActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                startActivityForResult(companion.createEditCardIntent(contextRequireContext, card, true), PaymentsConstants.ACTION_ADD_CREDIT_CARD, (Bundle) null);
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        Session session = (Session) paymentViewModel2.getSession().getValue();
        if (session != null) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
            }
            onPaymentCheckoutNavigationListener.onLaunchCreditFragmentFromCheckOut(session, card);
        }
    }

    public static /* synthetic */ void openPreSelectedStoredValueCard$dpay_ui_release$default(PaymentCheckoutFragment paymentCheckoutFragment, CardTypeEnum cardTypeEnum, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentCheckoutFragment.openPreSelectedStoredValueCard$dpay_ui_release(cardTypeEnum, z);
    }

    public static /* synthetic */ void openWallet$dpay_ui_release$default(PaymentCheckoutFragment paymentCheckoutFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        paymentCheckoutFragment.openWallet$dpay_ui_release(z);
    }

    private final void populateCmsContentSaveToProfile() {
        rm.l lVar;
        TextView textView;
        TextView textView2;
        TextView textView3;
        DpayHyperionCheckBox dpayHyperionCheckBox;
        rm.l lVar2 = get_binding();
        if (lVar2 != null && (dpayHyperionCheckBox = lVar2.dvicSaveToProfile) != null) {
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            dpayHyperionCheckBox.setText(contentCopyData != null ? ContentCopyHelperKt.getDvicSaveLabel(contentCopyData) : null);
        }
        rm.l lVar3 = get_binding();
        if (lVar3 != null && (textView3 = lVar3.dvicSaveCardToProfileHint) != null) {
            ContentCopyData contentCopyData2 = CardValidator.INSTANCE.getContentCopyData();
            textView3.setText(contentCopyData2 != null ? ContentCopyHelperKt.getDvicSaveHint(contentCopyData2) : null);
        }
        rm.l lVar4 = get_binding();
        if (lVar4 != null && (textView2 = lVar4.dvicSaveCardToProfileDisclaimer) != null) {
            ContentCopyData contentCopyData3 = CardValidator.INSTANCE.getContentCopyData();
            textView2.setText(contentCopyData3 != null ? ContentCopyHelperKt.getDvicSaveDisclaimer(contentCopyData3) : null);
        }
        String saveToProfileTnC = CardValidator.INSTANCE.getSaveToProfileTnC();
        if (saveToProfileTnC == null || (lVar = get_binding()) == null || (textView = lVar.dvicSaveCardToProfileTnC) == null) {
            return;
        }
        textView.setText(Html.fromHtml(saveToProfileTnC, 0));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setVisibility(0);
    }

    private final void removeFocusFromPayments() {
        LinearLayout linearLayout;
        View focusedChild;
        LinearLayout linearLayout2;
        View focusedChild2;
        rm.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.creditCardContainer) != null && (focusedChild2 = linearLayout2.getFocusedChild()) != null) {
            CreditCardSummaryView creditCardSummaryView = focusedChild2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) focusedChild2 : null;
            if (creditCardSummaryView != null) {
                creditCardSummaryView.removeFocus();
            }
        }
        rm.l lVar2 = get_binding();
        if (lVar2 == null || (linearLayout = lVar2.storedValueCardContainer) == null || (focusedChild = linearLayout.getFocusedChild()) == null) {
            return;
        }
        StoredValueSummaryView storedValueSummaryView = focusedChild instanceof StoredValueSummaryView ? (StoredValueSummaryView) focusedChild : null;
        if (storedValueSummaryView != null) {
            storedValueSummaryView.removeFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeWalletCardByToken(final DisplayCard card) {
        rm.l lVar;
        LinearLayout linearLayout;
        ContentCopyData contentCopyData;
        CardValidator cardValidator = CardValidator.INSTANCE;
        PaymentViewModel paymentViewModel = null;
        if (cardValidator.getShouldShowDeleteConfirmation()) {
            DpayAlertDialog dpayAlertDialog = this.deleteWarning;
            if (dpayAlertDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
                dpayAlertDialog = null;
            }
            IssuerNameEnum issuer = card.getIssuer();
            IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
            String strPaymentCopy = issuer == issuerNameEnum ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_gift_card_confirmation_message") : cardValidator.getDeleteConfirmationMessage();
            IssuerNameEnum issuer2 = card.getIssuer();
            String cardNameFromIssuer$default = (issuer2 == null || (contentCopyData = cardValidator.getContentCopyData()) == null) ? null : ContentCopyHelperKt.getCardNameFromIssuer$default(contentCopyData, issuer2, false, 2, null);
            if (strPaymentCopy == null) {
                strPaymentCopy = null;
            } else if (card.getIssuer() != issuerNameEnum) {
                if (cardNameFromIssuer$default == null) {
                    cardNameFromIssuer$default = card.getDetails().getCardProductName();
                }
                String str = cardNameFromIssuer$default;
                Intrinsics.checkNotNull(str);
                strPaymentCopy = StringsKt.replaceFirst$default(StringsKt.replaceFirst$default(strPaymentCopy, PaymentsConstants.ARG_TWO_REPLACE, str, false, 4, (Object) null), PaymentsConstants.ARG_TWO_REPLACE, StringsKt.replace$default(card.getDisplayNumber(), "*", "", false, 4, (Object) null), false, 4, (Object) null);
            }
            String deleteConfirmationTitle = cardValidator.getDeleteConfirmationTitle();
            if (deleteConfirmationTitle == null) {
                androidx.fragment.app.r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                deleteConfirmationTitle = PaymentCopyTextKt.paymentCopy((Context) rVarRequireActivity, "payment_delete_sv_alert_title");
            }
            dpayAlertDialog.setTitle(deleteConfirmationTitle);
            if (strPaymentCopy == null) {
                androidx.fragment.app.r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Context) rVarRequireActivity2, "payment_delete_sv_alert_message");
            }
            dpayAlertDialog.setMessage(strPaymentCopy);
            dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.p6
                public final Object invoke() {
                    return PaymentCheckoutFragment.removeWalletCardByToken$lambda$0$2(card, this);
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            dpayAlertDialog.show();
            return;
        }
        if (card.isCardOnFile()) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            String cardToken = card.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
            paymentViewModel2.processRemoveWalletCard(cardToken);
        }
        if (card.getIssuer() != IssuerNameEnum.GC) {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            String cardToken2 = card.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken2, "getCardToken(...)");
            paymentViewModel3.removeWalletCard$dpay_ui_release(cardToken2);
        } else {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            String cardToken3 = card.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken3, "getCardToken(...)");
            paymentViewModel4.removeStoredValueCard(cardToken3);
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel5;
        }
        List list = (List) paymentViewModel.getDisplayStoredValueCards$dpay_ui_release().getValue();
        if (list == null || !list.isEmpty() || (lVar = get_binding()) == null || (linearLayout = lVar.svCardImageLayout) == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeWalletCardByToken$lambda$0$2(DisplayCard displayCard, PaymentCheckoutFragment paymentCheckoutFragment) {
        rm.l lVar;
        LinearLayout linearLayout;
        PaymentViewModel paymentViewModel = null;
        if (displayCard.isCardOnFile()) {
            PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            String cardToken = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
            paymentViewModel2.processRemoveWalletCard(cardToken);
        }
        if (displayCard.getIssuer() != IssuerNameEnum.GC) {
            PaymentViewModel paymentViewModel3 = paymentCheckoutFragment.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            String cardToken2 = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken2, "getCardToken(...)");
            paymentViewModel3.removeWalletCard$dpay_ui_release(cardToken2);
        } else {
            PaymentViewModel paymentViewModel4 = paymentCheckoutFragment.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            String cardToken3 = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken3, "getCardToken(...)");
            paymentViewModel4.removeStoredValueCard(cardToken3);
        }
        PaymentViewModel paymentViewModel5 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel5;
        }
        List list = (List) paymentViewModel.getDisplayStoredValueCards$dpay_ui_release().getValue();
        if (list != null && list.isEmpty() && (lVar = paymentCheckoutFragment.get_binding()) != null && (linearLayout = lVar.svCardImageLayout) != null) {
            linearLayout.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    private final void resetRewardsCardEntry(final String token) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            DpayAlertDialog dpayAlertDialog = this.deleteWarning;
            if (dpayAlertDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
                dpayAlertDialog = null;
            }
            dpayAlertDialog.setTitle(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_title"));
            dpayAlertDialog.setMessage(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_message"));
            dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.r6
                public final Object invoke() {
                    return PaymentCheckoutFragment.resetRewardsCardEntry$lambda$0$0$0(this.a, token);
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            dpayAlertDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetRewardsCardEntry$lambda$0$0$0(PaymentCheckoutFragment paymentCheckoutFragment, String str) {
        Button button;
        LinearLayout linearLayout;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = paymentCheckoutFragment.onPaymentCheckoutNavigationListener;
        PaymentViewModel paymentViewModel = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onUserEvent(PaymentsAnalyticsEvent.UseDifferentPaymentMethod);
        PaymentViewModel paymentViewModel2 = paymentCheckoutFragment.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.removeStoredValueCard(str);
        rm.l lVar = paymentCheckoutFragment.get_binding();
        if (lVar != null && (linearLayout = lVar.svCardImageLayout) != null) {
            linearLayout.setVisibility(0);
        }
        rm.l lVar2 = paymentCheckoutFragment.get_binding();
        if (lVar2 != null && (button = lVar2.addStoredValueCardButton) != null) {
            button.setVisibility(0);
        }
        paymentCheckoutFragment.wasPriceUpdated = true;
        return Unit.INSTANCE;
    }

    private final void saveDvicToProfile(boolean isChecked) {
        CardDetails details;
        CardDetails details2;
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard != null && (details2 = displayCard.getDetails()) != null) {
            details2.setSaveToProfile(isChecked);
        }
        if (isChecked) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            DisplayCard displayCard2 = (DisplayCard) paymentViewModel2.getDvicCard().getValue();
            if (displayCard2 != null) {
                CardHelperKt.applyFlagsForProcessing(displayCard2);
            }
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
            }
            onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.SaveDvicToProfileCheck, MapsKt.emptyMap());
            return;
        }
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        DisplayCard displayCard3 = (DisplayCard) paymentViewModel3.getDvicCard().getValue();
        if (displayCard3 != null && (details = displayCard3.getDetails()) != null) {
            details.setTerms(CollectionsKt.emptyList());
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.SaveDvicToProfileUncheck, MapsKt.emptyMap());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:104:0x0178  */
    /* JADX WARN: Code duplicated, block: B:121:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0146  */
    /* JADX WARN: Code duplicated, block: B:91:0x014a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0152  */
    /* JADX WARN: Code duplicated, block: B:95:0x0158  */
    /* JADX WARN: Code duplicated, block: B:97:0x0166  */
    /* JADX WARN: Code duplicated, block: B:99:0x016a  */
    private final void selectivelyDisableSV() {
        LinearLayout linearLayout;
        DisplayCard card;
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        PaymentViewModel paymentViewModel3;
        PaymentViewModel paymentViewModel4;
        LinearLayout linearLayout2;
        DisplayCard card2;
        rm.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.storedValueCardContainer) != null) {
            int childCount = linearLayout2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout2.getChildAt(i);
                StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
                if (storedValueSummaryView != null && (card2 = storedValueSummaryView.getCard()) != null && (DoubleExtensionsKt.isNotPositive(Double.valueOf(card2.getBalance())) || card2.getDetails().getBalanceFailure().booleanValue())) {
                    DisplayCardExtensionsKt.disableViewAndChildren(storedValueSummaryView);
                    showUnsupportedState();
                }
            }
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        if (!DoubleExtensionsKt.isNotPositive((Double) paymentViewModel5.remainingAmountToPay().getValue())) {
            PaymentViewModel paymentViewModel6 = this.viewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel6 = null;
            }
            double orderAmount = paymentViewModel6.getOrderAmount();
            PaymentViewModel paymentViewModel7 = this.viewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel7 = null;
            }
            Double svTotalApplied$dpay_ui_release = paymentViewModel7.getSvTotalApplied$dpay_ui_release();
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(DoubleExtensionsKt.round(orderAmount - (svTotalApplied$dpay_ui_release != null ? svTotalApplied$dpay_ui_release.doubleValue() : 0.0d), 2)))) {
                PaymentViewModel paymentViewModel8 = this.viewModel;
                if (paymentViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel8 = null;
                }
                if (!PaymentViewModelKt.needToRestrictStoredValueCards(paymentViewModel8)) {
                    return;
                }
            }
        }
        rm.l lVar2 = get_binding();
        if (lVar2 == null || (linearLayout = lVar2.storedValueCardContainer) == null) {
            return;
        }
        int childCount2 = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = linearLayout.getChildAt(i2);
            StoredValueSummaryView storedValueSummaryView2 = childAt2 instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt2 : null;
            if (storedValueSummaryView2 != null && (card = storedValueSummaryView2.getCard()) != null) {
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()))) {
                    PaymentViewModel paymentViewModel9 = this.viewModel;
                    if (paymentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel9 = null;
                    }
                    DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel9, storedValueSummaryView2, card);
                } else if ((card.getWasRemoved() || DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()))) && card.getIssuer() == IssuerNameEnum.GC) {
                    PaymentViewModel paymentViewModel10 = this.viewModel;
                    if (paymentViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel10 = null;
                    }
                    if (!PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel10)) {
                        PaymentViewModel paymentViewModel11 = this.viewModel;
                        if (paymentViewModel11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel11 = null;
                        }
                        DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel11, storedValueSummaryView2, card);
                    } else if ((!card.getWasRemoved() || DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()))) && card.getIssuer() == IssuerNameEnum.SV) {
                        paymentViewModel = this.viewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel = null;
                        }
                        if (!PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
                            paymentViewModel2 = this.viewModel;
                            if (paymentViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel2 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel2, storedValueSummaryView2, card);
                        } else if (card.getWasRemoved() || DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()))) {
                            paymentViewModel3 = this.viewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel3 = null;
                            }
                            if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                                paymentViewModel4 = this.viewModel;
                                if (paymentViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel4 = null;
                                }
                                DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                            }
                        }
                    } else if (card.getWasRemoved()) {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    } else {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    }
                } else if (card.getWasRemoved()) {
                    paymentViewModel = this.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    if (!PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
                        paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel2, storedValueSummaryView2, card);
                    } else if (card.getWasRemoved()) {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    } else {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    }
                } else {
                    paymentViewModel = this.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    if (!PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
                        paymentViewModel2 = this.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel2, storedValueSummaryView2, card);
                    } else if (card.getWasRemoved()) {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    } else {
                        paymentViewModel3 = this.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        if (!PaymentViewModelKt.canMixTypesOfStoredValue(paymentViewModel3)) {
                            paymentViewModel4 = this.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            DisplayCardExtensionsKt.disableViewIfCardsCannotBeUsed(paymentViewModel4, storedValueSummaryView2, card);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean showAddCreditButton() {
        FrameLayout frameLayout;
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getIsOrderCompleted()) {
            return false;
        }
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        if (!paymentViewModel3.getShowWallet()) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            List list = (List) paymentViewModel2.getDisplayCreditCards().getValue();
            if (list == null || !list.isEmpty()) {
                return false;
            }
        }
        if (this.dvicRadioSelected) {
            return false;
        }
        rm.l lVar = get_binding();
        return lVar == null || (frameLayout = lVar.walletConsentContainer) == null || frameLayout.getVisibility() != 0;
    }

    private final void showUnsupportedState() {
        TextView textView;
        rm.l lVar = get_binding();
        if (lVar == null || (textView = lVar.unsupportedSvCardMessage) == null) {
            return;
        }
        textView.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_sv_unsupported_banner_error"));
        textView.setVisibility(0);
    }

    private final void toggleAddingMoreSV(PaymentViewModel.Companion cardCount, List<DisplayCard> cards) {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        if (cards != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((DisplayCard) obj2).getValidated()) {
                    arrayList2.add(obj2);
                }
            }
            int size = arrayList2.size();
            if (cardCount.getSvTotal() == 1 && size == 0 && !cards.isEmpty()) {
                rm.l lVar = get_binding();
                if (lVar != null && (button4 = lVar.addStoredValueCardButton) != null) {
                    button4.setVisibility(8);
                }
            } else {
                PaymentViewModel paymentViewModel = this.viewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel = null;
                }
                if (DisplayCardExtensionsKt.hasNotExceededMaxNumberOfSVCards(paymentViewModel, arrayList, cardCount)) {
                    rm.l lVar2 = get_binding();
                    if (lVar2 != null && (button3 = lVar2.addStoredValueCardButton) != null) {
                        button3.setVisibility(0);
                    }
                } else {
                    rm.l lVar3 = get_binding();
                    if (lVar3 != null && (button2 = lVar3.addStoredValueCardButton) != null) {
                        button2.setVisibility(8);
                    }
                }
            }
        } else {
            rm.l lVar4 = get_binding();
            if (lVar4 != null && (button = lVar4.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        }
        canUseNavLink();
    }

    private final void toggleCreditCardSection(boolean shouldEnable) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        rm.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.dvicCardOuterLayout) != null) {
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, shouldEnable, false, 2, (Object) null);
        }
        rm.l lVar2 = get_binding();
        if (lVar2 != null && (linearLayout = lVar2.creditCardOuterLayout) != null) {
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, shouldEnable, false, 2, (Object) null);
        }
        rm.l lVar3 = get_binding();
        if (lVar3 == null || (frameLayout = lVar3.walletConsentContainer) == null) {
            return;
        }
        frameLayout.setVisibility((shouldEnable && CardValidator.INSTANCE.getShouldShowWalletMerge()) ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    private final void toggleDvicSelection(boolean reloadCards) {
        Boolean boolValueOf;
        DisplayCard displayCard;
        DisplayCard displayCard2;
        RadioButton radioButton;
        RadioButton radioButton2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        DpayHyperionCheckBox dpayHyperionCheckBox;
        LinearLayout linearLayout3;
        TextView textView;
        DisplayCard displayCard3;
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard4 = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard4 == null) {
            boolValueOf = null;
        } else {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            List list = (List) paymentViewModel2.getDisplayCreditCards().getValue();
            if (list == null || (displayCard3 = (DisplayCard) CollectionsKt.firstOrNull(list)) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(displayCard4.getDetails().getCardToken(), displayCard3.getDetails().getCardToken()));
            }
        }
        rm.l lVar = get_binding();
        if (lVar != null && (textView = lVar.creditDvicMatchWarning) != null) {
            textView.setText(Html.fromHtml(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_wallet_match_warning_text"), 0));
            textView.setVisibility((this.dvicRadioSelected || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) ? 0 : 8);
        }
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        if (CardHelperKt.cannotAddCCToWallet(paymentViewModel3)) {
            rm.l lVar2 = get_binding();
            if (lVar2 != null && (linearLayout3 = lVar2.saveToProfileLayout) != null) {
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout3, false, false, 2, (Object) null);
            }
            rm.l lVar3 = get_binding();
            if (lVar3 != null && (dpayHyperionCheckBox = lVar3.dvicSaveToProfile) != null) {
                dpayHyperionCheckBox.enableCheckBox(Boolean.FALSE);
            }
        }
        if (this.dvicRadioSelected) {
            openWallet$dpay_ui_release(false);
            rm.l lVar4 = get_binding();
            if (lVar4 != null && (linearLayout2 = lVar4.displayCreditCardLayout) != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            openWallet$dpay_ui_release(paymentViewModel4.getShowWallet());
        }
        rm.l lVar5 = get_binding();
        if (lVar5 != null && (linearLayout = lVar5.dvicDisplayLayout) != null) {
            linearLayout.setVisibility(this.dvicRadioSelected ? 0 : 8);
        }
        rm.l lVar6 = get_binding();
        if (lVar6 != null && (radioButton2 = lVar6.creditRadioButton) != null) {
            radioButton2.setChecked(!this.dvicRadioSelected);
        }
        rm.l lVar7 = get_binding();
        if (lVar7 != null && (radioButton = lVar7.dvicRadioButton) != null) {
            radioButton.setChecked(this.dvicRadioSelected);
        }
        if (reloadCards) {
            if (this.dvicRadioSelected) {
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel5 = null;
                }
                List list2 = (List) paymentViewModel5.getDisplayCreditCards().getValue();
                if (list2 != null && (displayCard2 = (DisplayCard) CollectionsKt.firstOrNull(list2)) != null) {
                    PaymentViewModel paymentViewModel6 = this.viewModel;
                    if (paymentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel6 = null;
                    }
                    paymentViewModel6.invalidateCreditCard(displayCard2);
                }
                PaymentViewModel paymentViewModel7 = this.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                DisplayCard displayCard5 = (DisplayCard) paymentViewModel7.getDvicCard().getValue();
                if (displayCard5 != null) {
                    PaymentViewModel paymentViewModel8 = this.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel8 = null;
                    }
                    PaymentViewModel.validateCreditCard$default(paymentViewModel8, displayCard5, false, 2, null);
                    return;
                }
                return;
            }
            PaymentViewModel paymentViewModel9 = this.viewModel;
            if (paymentViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel9 = null;
            }
            DisplayCard displayCard6 = (DisplayCard) paymentViewModel9.getDvicCard().getValue();
            if (displayCard6 != null) {
                PaymentViewModel paymentViewModel10 = this.viewModel;
                if (paymentViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel10 = null;
                }
                paymentViewModel10.invalidateCreditCard(displayCard6);
            }
            PaymentViewModel paymentViewModel11 = this.viewModel;
            if (paymentViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel11 = null;
            }
            List list3 = (List) paymentViewModel11.getDisplayCreditCards().getValue();
            if (list3 == null || (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list3)) == null) {
                return;
            }
            PaymentViewModel paymentViewModel12 = this.viewModel;
            if (paymentViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel12 = null;
            }
            PaymentViewModel.validateCreditCard$default(paymentViewModel12, displayCard, false, 2, null);
        }
    }

    static /* synthetic */ void toggleDvicSelection$default(PaymentCheckoutFragment paymentCheckoutFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        paymentCheckoutFragment.toggleDvicSelection(z);
    }

    private final void toggleStoredValueSection(boolean shouldEnable) {
        LinearLayout linearLayout;
        rm.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueLayout) == null) {
            return;
        }
        DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, shouldEnable, false, 2, (Object) null);
    }

    private final void updateCreditCardIcons() {
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (!cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            rm.l lVar = get_binding();
            if (lVar != null) {
                ImageView imageView = lVar.disVisaCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView, "disVisaCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView, cardValidator.getCardImages("m").get(PaymentsConstants.DVIS));
                ImageView imageView2 = lVar.visaCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView2, "visaCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView2, cardValidator.getCardImages("m").get(PaymentsConstants.VIS));
                ImageView imageView3 = lVar.amxCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView3, "amxCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView3, cardValidator.getCardImages("m").get(PaymentsConstants.AMX));
                ImageView imageView4 = lVar.masCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView4, "masCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView4, cardValidator.getCardImages("m").get(PaymentsConstants.MAS));
                ImageView imageView5 = lVar.discoverCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView5, "discoverCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView5, cardValidator.getCardImages("m").get(PaymentsConstants.DNN));
                ImageView imageView6 = lVar.dinersCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView6, "dinersCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView6, cardValidator.getCardImages("m").get(PaymentsConstants.DIN));
                ImageView imageView7 = lVar.jpCtyBnkCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView7, "jpCtyBnkCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView7, cardValidator.getCardImages("m").get(PaymentsConstants.JCB));
                ImageView imageView8 = lVar.chnaUnPyCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView8, "chnaUnPyCardIconView");
                ImageDownloaderUtilKt.getIcon(imageView8, cardValidator.getCardImages("m").get(PaymentsConstants.CUP));
                return;
            }
            return;
        }
        rm.l lVar2 = get_binding();
        LinearLayout linearLayout = lVar2 != null ? lVar2.issuerIconLayout : null;
        int childCount = linearLayout != null ? linearLayout.getChildCount() : 0;
        List<String> acceptedIssuers = cardValidator.getClientSettingsHelper().getAcceptedIssuers();
        if (childCount < 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (i < acceptedIssuers.size()) {
                View childAt = linearLayout != null ? linearLayout.getChildAt(i) : null;
                ImageView imageView9 = childAt instanceof ImageView ? (ImageView) childAt : null;
                if (imageView9 != null) {
                    ImageDownloaderUtilKt.getIcon(imageView9, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(i)));
                }
            } else {
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(i) : null;
                ImageView imageView10 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                if (imageView10 != null) {
                    ImageDownloaderUtilKt.getIcon(imageView10, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(0)));
                }
                View childAt3 = linearLayout != null ? linearLayout.getChildAt(i) : null;
                ImageView imageView11 = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                if (imageView11 != null) {
                    imageView11.setVisibility(4);
                }
            }
            if (i == childCount) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void updateView$default(PaymentCheckoutFragment paymentCheckoutFragment, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        paymentCheckoutFragment.updateView(displayCard, z);
    }

    private final void validateStoredValueCards() {
        LinearLayout linearLayout;
        rm.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null) {
                storedValueSummaryView.validate();
            }
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hideKeyboard() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        PaymentViewModel paymentViewModel = null;
        if (requestCode != 626) {
            if (requestCode == 828) {
                this.shouldLoadDvic = false;
                return;
            }
            if (requestCode == 929) {
                this.shouldLoadDvic = false;
                return;
            }
            if (requestCode == 2319 && data != null) {
                Serializable serializableExtra = data.getSerializableExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                DisplayCard displayCard = serializableExtra instanceof DisplayCard ? (DisplayCard) serializableExtra : null;
                if (displayCard != null) {
                    updateView$default(this, displayCard, false, 2, null);
                    return;
                }
                return;
            }
            return;
        }
        if (data == null || resultCode == 1971) {
            return;
        }
        Serializable serializableExtra2 = data.getSerializableExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        DisplayCard displayCard2 = serializableExtra2 instanceof DisplayCard ? (DisplayCard) serializableExtra2 : null;
        if (displayCard2 != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.removeCreditCards();
            this.shouldLoadDvic = false;
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            paymentViewModel3.addCreditCard(displayCard2, true, true);
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel4;
            }
            paymentViewModel.addWalletCreditCard(displayCard2);
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentCheckoutNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentCheckoutNavigationListener) {
                this.onPaymentCheckoutNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentCheckoutNavigationListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        PaymentViewModel paymentViewModel;
        super.onCreate(savedInstanceState);
        this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.setDisplayExpiredCard(true);
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel3;
            }
            String string = arguments.getString("token");
            String str = string == null ? "" : string;
            String string2 = arguments.getString("clientId");
            String str2 = string2 == null ? "" : string2;
            String string3 = arguments.getString("authToken");
            String str3 = string3 == null ? "" : string3;
            String string4 = arguments.getString("hmacToken");
            String str4 = string4 == null ? "" : string4;
            String string5 = arguments.getString("hmacVersion");
            if (string5 == null) {
                string5 = "1";
            }
            paymentViewModel.loadSession(str, str2, str3, str4, string5);
            Serializable serializable = arguments.getSerializable(PaymentsConstants.CLIENT_INTERFACE);
            Class<DpayAnalyticsService> cls = serializable instanceof Class ? (Class) serializable : null;
            if (cls != null) {
                this.analyticsService = cls;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Button button;
        Button button2;
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        PaymentViewModel paymentViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(PaymentsConstants.DISPLAY_STYLE) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (PaymentDisplayType) serializable;
        this._binding = rm.l.c(inflater, container, false);
        rm.l lVar = get_binding();
        LinearLayout linearLayoutB = lVar != null ? lVar.b() : null;
        this.keyboardUtil = new com.disney.wdpro.support.util.u(requireActivity(), new com.disney.wdpro.support.util.u.a() { // from class: com.disney.wdpro.paymentsui.fragments.f6
            public final void onKeyboardVisibilityChanged(boolean z) {
                PaymentCheckoutFragment.onCreateView$lambda$1(this.a, z);
            }
        });
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                rm.l lVar2 = get_binding();
                if (lVar2 != null && (loader2 = lVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                rm.l lVar3 = get_binding();
                if (lVar3 != null && (loader = lVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.d7
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$3(this.a, (ProcessedCards) obj);
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.e7
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$4(this.a, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.f7
            public final void onChanged(Object obj) {
                PaymentCheckoutFragment.onCreateView$lambda$5(this.a, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.remainingAmountToPay().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g7
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$6(this.a, (Double) obj);
            }
        }));
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getDisplayCreditCards().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h7
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$7(this.a, (List) obj);
            }
        }));
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getWalletCards().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g6
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$8(this.a, (List) obj);
            }
        }));
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel8 = null;
        }
        paymentViewModel8.getDisplayStoredValue().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h6
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$9(this.a, (List) obj);
            }
        }));
        PaymentViewModel paymentViewModel9 = this.viewModel;
        if (paymentViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel9 = null;
        }
        paymentViewModel9.getDvicCard().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.i6
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$10(this.a, (DisplayCard) obj);
            }
        }));
        PaymentViewModel paymentViewModel10 = this.viewModel;
        if (paymentViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel10 = null;
        }
        paymentViewModel10.getSessionError().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.j6
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$11(this.a, (Throwable) obj);
            }
        }));
        PaymentViewModel paymentViewModel11 = this.viewModel;
        if (paymentViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel11;
        }
        paymentViewModel.getReadyStatus().observe(getViewLifecycleOwner(), new PaymentCheckoutFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.q6
            public final Object invoke(Object obj) {
                return PaymentCheckoutFragment.onCreateView$lambda$12(this.a, (Boolean) obj);
            }
        }));
        rm.l lVar4 = get_binding();
        if (lVar4 != null && (button2 = lVar4.addCreditCardToWalletButton) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.a7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.onCreateView$lambda$13(this.a, view);
                }
            });
        }
        rm.l lVar5 = get_binding();
        if (lVar5 != null && (button = lVar5.addStoredValueCardButton) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.b7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentCheckoutFragment.onCreateView$lambda$14(this.a, view);
                }
            });
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.deleteWarning = new DpayAlertDialog(activity);
        }
        if (linearLayoutB != null) {
            linearLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.fragments.c7
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return PaymentCheckoutFragment.onCreateView$lambda$16(this.a, view, motionEvent);
                }
            });
        }
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super.onError(str, str2, th);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void onLaunchWalletMergeCompleted() {
        FrameLayout frameLayout;
        rm.l lVar = get_binding();
        if (lVar != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        CardValidator.INSTANCE.setShouldShowWalletMerge(false);
        this.shouldLoadDvic = false;
        getChildFragmentManager().h1();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onLaunchWalletMergeCompleted();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void onRejectConsent() {
        FrameLayout frameLayout;
        rm.l lVar = get_binding();
        if (lVar != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        this.shouldLoadDvic = false;
        getChildFragmentManager().h1();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.onRejectConsent();
    }

    public void onResume() throws ParseException {
        super.onResume();
        com.disney.wdpro.support.util.u uVar = this.keyboardUtil;
        PaymentViewModel paymentViewModel = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            uVar = null;
        }
        uVar.f();
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.resumeListener();
        canUseNavLink();
        maxLimitAnalytics();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel3.getDvicCard().getValue();
        if (displayCard != null) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel4;
            }
            if (paymentViewModel.getSessionLoaded()) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (!cardValidator.getFinancialSettingsHelper().getDvicEnabled() || cardValidator.getWalletMergeFlowCompleted() || cardValidator.getWalletLookupError()) {
                    return;
                }
                loadInstantCardData(displayCard, this.shouldLoadDvic);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public /* bridge */ void onUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        super.onUserEvent(paymentsAnalyticsEvent);
    }

    public final void openPreSelectedStoredValueCard$dpay_ui_release(@NotNull CardTypeEnum cardType, boolean lock) {
        CardTypeEnum cardTypeEnum;
        boolean z;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list == null) {
            return;
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        if (!DisplayCardExtensionsKt.hasNotExceededMaxNumberOfSVCards(paymentViewModel2, list, paymentViewModel3.getCardCountLimit())) {
            return;
        }
        if (this.isNestedFlow) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map2 = null;
            }
            onPaymentCheckoutNavigationListener2.onLaunchStoredValueFragment(map2);
            Map<String, String> map3 = this.analyticsContextMap;
            PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.disneycardadd;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
            }
            PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map3, paymentsAnalyticsEvent, onPaymentCheckoutNavigationListener);
            return;
        }
        Map<String, String> map4 = this.analyticsContextMap;
        PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.disneycardadd;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener4 = null;
        }
        PaymentsAnalyticsExtensionsKt.trackActionPaymentFragment(map4, paymentsAnalyticsEvent2, onPaymentCheckoutNavigationListener4);
        try {
            AddStoredValueActivity.Companion companion = AddStoredValueActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Map<String, String> map5 = this.images;
            if (map5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map5 = null;
            }
            cardTypeEnum = cardType;
            z = lock;
            try {
                startActivityForResult(companion.createPreSelectedStoredValueIntent(contextRequireContext, map5, this.analyticsService, cardTypeEnum, z), PaymentsConstants.ACTION_ADD_STORED_VALUE, (Bundle) null);
            } catch (Exception unused) {
                AddStoredValueActivity.Companion companion2 = AddStoredValueActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                Map<String, String> map6 = this.images;
                if (map6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("images");
                    map = null;
                } else {
                    map = map6;
                }
                startActivityForResult(companion2.createPreSelectedStoredValueIntent(contextRequireContext2, map, null, cardTypeEnum, z), PaymentsConstants.ACTION_ADD_STORED_VALUE, (Bundle) null);
            }
        } catch (Exception unused2) {
            cardTypeEnum = cardType;
            z = lock;
        }
    }

    public final void openWallet$dpay_ui_release(boolean open) {
        rm.l lVar;
        FrameLayout frameLayout;
        hideKeyboard();
        if (!CardValidator.INSTANCE.getShouldShowWalletMerge() && (lVar = get_binding()) != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.setShowWallet$dpay_ui_release(open);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PaymentCheckoutFragment$openWallet$1(this, open, null), 3, (Object) null);
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(event, contextMap);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public /* bridge */ void updatePaymentHeader(@NotNull String str) {
        super.updatePaymentHeader(str);
    }

    public final void updatePrice(double price) {
        if (this.canModifyPrice) {
            internalUpdatePrice(price);
        }
    }

    public final void updateView(@NotNull DisplayCard displayCard, boolean initialLoad) {
        PaymentViewModel paymentViewModel;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        IssuerNameEnum issuer = displayCard.getIssuer();
        int i = issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
        PaymentViewModel paymentViewModel2 = null;
        if (i == 1) {
            if (initialLoad) {
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel3 = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel3, displayCard, false, 2, null);
            }
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
            return;
        }
        if (i != 2) {
            PaymentViewModel paymentViewModel5 = this.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel5;
            }
            PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
            return;
        }
        if (initialLoad) {
            PaymentViewModel paymentViewModel6 = this.viewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel6 = null;
            }
            PaymentViewModel.validateStoredValueCard$default(paymentViewModel6, displayCard, false, 2, null);
        }
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel2 = paymentViewModel7;
        }
        paymentViewModel2.addStoredValueCard(displayCard);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCheckoutFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, paymentDisplayType, str5, cls);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentCheckoutFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5, cls);
    }

    public final void updatePrice(int price) {
        updatePrice(DoubleExtensionsKt.toDoubleAndShift(price));
    }
}
